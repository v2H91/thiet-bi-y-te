package com.example.hongtham.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.hongtham.R;
import com.example.hongtham.model.LoaiThietBi;
import java.util.List;

public class LoaiThietBiAdapter extends RecyclerView.Adapter<LoaiThietBiAdapter.ViewHolder> {
    private List<LoaiThietBi> list;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onEdit(LoaiThietBi loai);
        void onDelete(LoaiThietBi loai);
        void onItemClick(LoaiThietBi loai);
    }

    public LoaiThietBiAdapter(List<LoaiThietBi> list, OnItemClickListener listener) {
        this.list = list;
        this.listener = listener;
    }

    public void setData(List<LoaiThietBi> newList) {
        this.list = newList;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_loai_thiet_bi, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LoaiThietBi loai = list.get(position);
        holder.tvTenLoai.setText(loai.getTenLoai());
        holder.btnEdit.setOnClickListener(v -> listener.onEdit(loai));
        holder.btnDelete.setOnClickListener(v -> listener.onDelete(loai));
        holder.itemView.setOnClickListener(v -> listener.onItemClick(loai));
    }

    @Override
    public int getItemCount() {
        return list != null ? list.size() : 0;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTenLoai;
        ImageButton btnEdit, btnDelete;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTenLoai = itemView.findViewById(R.id.tvTenLoai);
            btnEdit = itemView.findViewById(R.id.btnEditLoai);
            btnDelete = itemView.findViewById(R.id.btnDeleteLoai);
        }
    }
}
