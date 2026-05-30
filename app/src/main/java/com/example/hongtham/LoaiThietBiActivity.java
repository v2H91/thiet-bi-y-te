package com.example.hongtham;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hongtham.adapter.LoaiThietBiAdapter;
import com.example.hongtham.dao.LoaiThietBiDAO;
import com.example.hongtham.model.LoaiThietBi;
import java.util.List;

public class LoaiThietBiActivity extends AppCompatActivity {
    private LoaiThietBiDAO loaiDAO;
    private LoaiThietBiAdapter adapter;
    private EditText etTenLoai;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_loai_thiet_bi);

        loaiDAO = new LoaiThietBiDAO(this);
        etTenLoai = findViewById(R.id.etTenLoai);
        RecyclerView rv = findViewById(R.id.rvLoaiThietBi);
        rv.setLayoutManager(new LinearLayoutManager(this));

        adapter = new LoaiThietBiAdapter(loaiDAO.getAll(), new LoaiThietBiAdapter.OnItemClickListener() {
            @Override
            public void onEdit(LoaiThietBi loai) {
                String newName = etTenLoai.getText().toString();
                if (!newName.isEmpty()) {
                    loai.setTenLoai(newName);
                    loaiDAO.update(loai);
                    refreshData();
                    Toast.makeText(LoaiThietBiActivity.this, "Đã cập nhật", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(LoaiThietBiActivity.this, "Nhập tên mới vào ô text để sửa", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onDelete(LoaiThietBi loai) {
                loaiDAO.delete(loai.getMaLoai());
                refreshData();
            }

            @Override
            public void onItemClick(LoaiThietBi loai) {
                // Khi click vào một loại, quay lại màn hình chính và lọc theo loại đó
                Intent intent = new Intent(LoaiThietBiActivity.this, MainActivity.class);
                intent.putExtra("FILTER_MA_LOAI", loai.getMaLoai());
                intent.putExtra("FILTER_TEN_LOAI", loai.getTenLoai());
                // Sử dụng FLAG_ACTIVITY_CLEAR_TOP để quay lại MainActivity hiện có
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
                startActivity(intent);
                finish();
            }
        });
        rv.setAdapter(adapter);

        findViewById(R.id.btnAddLoai).setOnClickListener(v -> {
            String ten = etTenLoai.getText().toString();
            if (!ten.isEmpty()) {
                loaiDAO.insert(new LoaiThietBi(ten));
                etTenLoai.setText("");
                refreshData();
            }
        });
    }

    private void refreshData() {
        adapter.setData(loaiDAO.getAll());
    }
}
