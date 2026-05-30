package com.example.hongtham;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.example.hongtham.dao.LoaiThietBiDAO;
import com.example.hongtham.dao.ThietBiDAO;
import com.example.hongtham.model.LoaiThietBi;
import com.example.hongtham.model.ThietBi;
import java.util.List;

public class AddEditThietBiActivity extends AppCompatActivity {
    private EditText etTen, etHang, etNam;
    private Spinner spnTinhTrang, spnLoai;
    private ThietBiDAO thietBiDAO;
    private List<LoaiThietBi> loaiList;
    private ThietBi currentTB;
    private boolean isEditMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_thiet_bi);

        thietBiDAO = new ThietBiDAO(this);
        etTen = findViewById(R.id.etTenTB);
        etHang = findViewById(R.id.etHang);
        etNam = findViewById(R.id.etNamSX);
        spnTinhTrang = findViewById(R.id.spnTinhTrang);
        spnLoai = findViewById(R.id.spnLoaiTB);
        TextView tvTitle = findViewById(R.id.tvTitle);
        Button btnSave = findViewById(R.id.btnSave);

        // Setup Spinner Tình trạng
        String[] dsTinhTrang = {"Hoạt động", "Hỏng", "Bảo trì"};
        spnTinhTrang.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, dsTinhTrang));

        // Setup Spinner Loại
        loaiList = new LoaiThietBiDAO(this).getAll();
        String[] tenLoaiArr = new String[loaiList.size()];
        for (int i = 0; i < loaiList.size(); i++) {
            tenLoaiArr[i] = loaiList.get(i).getTenLoai();
        }
        spnLoai.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, tenLoaiArr));

        // Kiểm tra xem là thêm hay sửa
        if (getIntent().hasExtra("THIET_BI")) {
            isEditMode = true;
            currentTB = (ThietBi) getIntent().getSerializableExtra("THIET_BI");
            tvTitle.setText("Sửa Thiết Bị");
            btnSave.setText("Cập nhật");
            
            // Đổ dữ liệu vào view
            etTen.setText(currentTB.getTenThietBi());
            etHang.setText(currentTB.getHang());
            etNam.setText(String.valueOf(currentTB.getNamSanXuat()));
            
            // Set selection cho Spinners
            for (int i = 0; i < dsTinhTrang.length; i++) {
                if (dsTinhTrang[i].equals(currentTB.getTinhTrang())) {
                    spnTinhTrang.setSelection(i);
                    break;
                }
            }
            
            for (int i = 0; i < loaiList.size(); i++) {
                if (loaiList.get(i).getMaLoai() == currentTB.getMaLoai()) {
                    spnLoai.setSelection(i);
                    break;
                }
            }
        }

        btnSave.setOnClickListener(v -> {
            String ten = etTen.getText().toString();
            String hang = etHang.getText().toString();
            String namStr = etNam.getText().toString();
            
            if (ten.isEmpty() || hang.isEmpty() || namStr.isEmpty()) {
                Toast.makeText(this, "Vui lòng nhập đầy đủ thông tin", Toast.LENGTH_SHORT).show();
                return;
            }

            int nam = Integer.parseInt(namStr);
            String tinhTrang = spnTinhTrang.getSelectedItem().toString();
            int maLoai = loaiList.get(spnLoai.getSelectedItemPosition()).getMaLoai();

            if (isEditMode) {
                currentTB.setTenThietBi(ten);
                currentTB.setHang(hang);
                currentTB.setNamSanXuat(nam);
                currentTB.setTinhTrang(tinhTrang);
                currentTB.setMaLoai(maLoai);
                
                if (thietBiDAO.update(currentTB) > 0) {
                    Toast.makeText(this, "Cập nhật thành công", Toast.LENGTH_SHORT).show();
                    finish();
                }
            } else {
                ThietBi tb = new ThietBi(0, ten, hang, nam, tinhTrang, maLoai);
                if (thietBiDAO.insert(tb) > 0) {
                    Toast.makeText(this, "Thêm thành công", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });
    }
}
