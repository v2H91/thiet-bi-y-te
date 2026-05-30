package com.example.hongtham;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hongtham.adapter.ThietBiAdapter;
import com.example.hongtham.dao.LoaiThietBiDAO;
import com.example.hongtham.dao.ThietBiDAO;
import com.example.hongtham.model.LoaiThietBi;
import com.example.hongtham.model.ThietBi;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvThietBi;
    private ThietBiAdapter adapter;
    private ThietBiDAO thietBiDAO;
    private LoaiThietBiDAO loaiThietBiDAO;
    
    private Spinner spnOperator, spnNamSearch, spnTinhTrangSearch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Khởi tạo DAO
        thietBiDAO = new ThietBiDAO(this);
        loaiThietBiDAO = new LoaiThietBiDAO(this);

        // Khởi tạo Views
        spnOperator = findViewById(R.id.spnOperator);
        spnNamSearch = findViewById(R.id.spnNamSearch);
        spnTinhTrangSearch = findViewById(R.id.spnTinhTrangSearch);
        rvThietBi = findViewById(R.id.rvThietBi);

        // Setup RecyclerView
        rvThietBi.setLayoutManager(new LinearLayoutManager(this));
        
        // Cài đặt Adapter với xử lý Sửa/Xóa
        adapter = new ThietBiAdapter(new ArrayList<>(), new ThietBiAdapter.OnThietBiClickListener() {
            @Override
            public void onEdit(ThietBi tb) {
                Intent intent = new Intent(MainActivity.this, AddEditThietBiActivity.class);
                intent.putExtra("THIET_BI", tb);
                startActivity(intent);
            }

            @Override
            public void onDelete(ThietBi tb) {
                confirmDelete(tb);
            }
        });
        rvThietBi.setAdapter(adapter);

        // Setup Spinners cho tìm kiếm
        setupSearchSpinners();

        // Thêm dữ liệu mẫu nếu chưa có
        prepareData();

        // Xử lý nút bấm
        findViewById(R.id.btnManageLoai).setOnClickListener(v -> {
            startActivity(new Intent(this, LoaiThietBiActivity.class));
        });

        findViewById(R.id.btnAddThietBi).setOnClickListener(v -> {
            startActivity(new Intent(this, AddEditThietBiActivity.class));
        });

        findViewById(R.id.btnLoadAll).setOnClickListener(v -> {
            // Xóa filter cũ nếu có khi xem tất cả
            getIntent().removeExtra("FILTER_MA_LOAI");
            loadAllThietBi();
        });

        findViewById(R.id.btnSearchAdvanced).setOnClickListener(v -> {
            // Xóa filter cũ nếu có khi thực hiện tìm kiếm nâng cao
            getIntent().removeExtra("FILTER_MA_LOAI");
            searchThietBiAdvanced();
        });

        // Xử lý Intent nếu được gọi từ màn hình Loại thiết bị (Liệt kê theo loại)
        handleIntent(getIntent());
    }

    // Xử lý khi Activity đang chạy mà nhận Intent mới (từ LoaiThietBiActivity)
    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        handleIntent(intent);
    }

    private void handleIntent(Intent intent) {
        if (intent != null && intent.hasExtra("FILTER_MA_LOAI")) {
            int maLoai = intent.getIntExtra("FILTER_MA_LOAI", -1);
            String tenLoai = intent.getStringExtra("FILTER_TEN_LOAI");
            loadThietBiByLoai(maLoai, tenLoai);
        } else {
            loadAllThietBi();
        }
    }

    private void loadThietBiByLoai(int maLoai, String tenLoai) {
        List<ThietBi> list = thietBiDAO.getThietBiByLoai(maLoai);
        adapter.setData(list);
        Toast.makeText(this, "Đang xem loại: " + tenLoai, Toast.LENGTH_SHORT).show();
    }

    private void confirmDelete(ThietBi tb) {
        new AlertDialog.Builder(this)
                .setTitle("Xác nhận xóa")
                .setMessage("Bạn có chắc chắn muốn xóa thiết bị: " + tb.getTenThietBi() + "?")
                .setPositiveButton("Xóa", (dialog, which) -> {
                    if (thietBiDAO.delete(tb.getMaThietBi()) > 0) {
                        Toast.makeText(this, "Đã xóa thành công", Toast.LENGTH_SHORT).show();
                        loadAllThietBi();
                    }
                })
                .setNegativeButton("Hủy", null)
                .show();
    }

    private void setupSearchSpinners() {
        // Toán tử
        String[] operators = {">", "<", "=", ">=", "<="};
        spnOperator.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, operators));

        // Năm (từ 2010 đến 2025)
        List<String> years = new ArrayList<>();
        for (int i = 2010; i <= 2025; i++) years.add(String.valueOf(i));
        spnNamSearch.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, years));
        spnNamSearch.setSelection(years.indexOf("2020"));

        // Tình trạng
        String[] status = {"Hoạt động", "Hỏng", "Bảo trì"};
        spnTinhTrangSearch.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, status));
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Chỉ tự động load tất cả nếu KHÔNG ở chế độ lọc theo loại
        if (!getIntent().hasExtra("FILTER_MA_LOAI")) {
            loadAllThietBi();
        }
    }

    private void prepareData() {
        List<LoaiThietBi> loais = loaiThietBiDAO.getAll();
        if (loais.isEmpty()) {
            loais = loaiThietBiDAO.getAll();
        }

        List<ThietBi> tbs = thietBiDAO.getAll();
        if (tbs.isEmpty() && loais.size() >= 5) {
            // Máy siêu âm (Loai 0)
            thietBiDAO.insert(new ThietBi(0, "Máy siêu âm 4D Voluson", "GE Healthcare", 2022, "Hoạt động", loais.get(0).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy siêu âm xách tay", "Mindray", 2021, "Hoạt động", loais.get(0).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy siêu âm cũ", "Samsung", 2015, "Hỏng", loais.get(0).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy siêu âm Doppler", "Philips", 2018, "Bảo trì", loais.get(0).getMaLoai()));

            // Máy X-quang (Loai 1)
            thietBiDAO.insert(new ThietBi(0, "Máy X-quang Kỹ thuật số", "Siemens", 2019, "Hoạt động", loais.get(1).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy X-quang di động", "Fujifilm", 2023, "Hoạt động", loais.get(1).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy X-quang cao tần", "Toshiba", 2017, "Hỏng", loais.get(1).getMaLoai()));

            // Máy đo huyết áp / Thiết bị khác (Loai 2)
            thietBiDAO.insert(new ThietBi(0, "Máy đo huyết áp Omron HBP", "Omron", 2023, "Hoạt động", loais.get(2).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy đo huyết áp Microlife", "Microlife", 2020, "Hoạt động", loais.get(2).getMaLoai()));

            // Máy xét nghiệm (Loai 3)
            thietBiDAO.insert(new ThietBi(0, "Máy xét nghiệm sinh hóa", "Roche", 2021, "Hoạt động", loais.get(3).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy xét nghiệm huyết học", "Sysmex", 2020, "Hoạt động", loais.get(3).getMaLoai()));

            // Thiết bị hỗ trợ thở (Loai 4)
            thietBiDAO.insert(new ThietBi(0, "Máy tạo oxy 5 lít", "Yuwell", 2021, "Hoạt động", loais.get(4).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy giúp thở CPAP", "ResMed", 2022, "Hoạt động", loais.get(4).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Máy hút dịch", "Kaneko", 2019, "Bảo trì", loais.get(4).getMaLoai()));
            thietBiDAO.insert(new ThietBi(0, "Nhiệt kế hồng ngoại", "Microlife", 2021, "Hoạt động", loais.get(4).getMaLoai()));
        }
    }

    private void loadAllThietBi() {
        List<ThietBi> list = thietBiDAO.getAll();
        adapter.setData(list);
    }

    private void searchThietBiAdvanced() {
        String operator = spnOperator.getSelectedItem().toString();
        int nam = Integer.parseInt(spnNamSearch.getSelectedItem().toString());
        String tinhTrang = spnTinhTrangSearch.getSelectedItem().toString();

        List<ThietBi> list = thietBiDAO.searchThietBiAdvanced(nam, operator, tinhTrang);
        adapter.setData(list);
        Toast.makeText(this, "Tìm thấy " + list.size() + " thiết bị", Toast.LENGTH_SHORT).show();
    }
}
