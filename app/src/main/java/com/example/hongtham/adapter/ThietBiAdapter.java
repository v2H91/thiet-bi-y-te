package com.example.hongtham.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hongtham.R;
import com.example.hongtham.model.ThietBi;
import java.util.List;

public class ThietBiAdapter extends RecyclerView.Adapter<ThietBiAdapter.ViewHolder> {
    private List<ThietBi> list;
    private OnThietBiClickListener listener;

    public interface OnThietBiClickListener {
        void onEdit(ThietBi tb);
        void onDelete(ThietBi tb);
    }

    public ThietBiAdapter(List<ThietBi> list, OnThietBiClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public void setData(List<ThietBi> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_thiet_bi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ThietBi tb = list.get(position);
        holder.tvTenTB.setText(tb.getTenThietBi());
        holder.tvHangSX.setText("Hãng: " + tb.getHang());
        holder.tvLoaiTB.setText("Loại: " + tb.getTenLoai());
        holder.tvNamSX.setText("Năm SX: " + tb.getNamSanXuat());
        holder.tvTinhTrang.setText("Tình trạng: " + tb.getTinhTrang());

        holder.btnEdit.setOnClickListener(v -> listener.onEdit(tb));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(tb));
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenTB, tvHangSX, tvLoaiTB, tvNamSX, tvTinhTrang;
        ImageButton btnEdit, btnDelete;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenTB = itemView.findViewById(R.id.tvTenTB);
            tvHangSX = itemView.findViewById(R.id.tvHangSX);
            tvLoaiTB = itemView.findViewById(R.id.tvLoaiTB);
            tvNamSX = itemView.findViewById(R.id.tvNamSX);
            tvTinhTrang = itemView.findViewById(R.id.tvTinhTrang);
            btnEdit = itemView.findViewById(R.id.btnEditTB);
            btnDelete = itemView.findViewById(R.id.btnDeleteTB);
        }
    }
}
