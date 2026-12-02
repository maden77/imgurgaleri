package com.imgurgallery.app;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.squareup.picasso.Picasso;
import java.util.List;
public class GalleryAdapter extends RecyclerView.Adapter<GalleryAdapter.ViewHolder> {
    public interface OnItemClickListener {
        void onItemClick(String imageUrl, String imageName);
    }
    private final List<String> imageUrls;
    private final OnItemClickListener listener;
    public GalleryAdapter(List<String> imageUrls, OnItemClickListener listener) {
        this.imageUrls = imageUrls;
        this.listener = listener;
    }
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_gallery, parent, false);
        return new ViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        String url = imageUrls.get(position);
        String namaGambar = "Gambar " + (position + 1);
        holder.tvName.setText(namaGambar);
        Picasso.get().load(url).placeholder(android.R.drawable.ic_menu_gallery).error(android.R.drawable.ic_dialog_alert).fit().centerCrop().into(holder.imageView);
        holder.itemView.setOnClickListener(v -> listener.onItemClick(url, namaGambar));
    }
    @Override
    public int getItemCount() {
        return imageUrls.size();
    }
    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView tvName;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.ivGallery);
            tvName = itemView.findViewById(R.id.tvNamaGambar);
        }
    }
}
