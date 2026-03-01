package com.example.whoyouare;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List; // Eh import zaroori hai

// viewpager nu data (images/layouts) adapter denda
// adapter da km data nu view ch convert krna

//viewpager2 internally recyclerview te based aa iss krke adapter extend krna penda
//viewpager2 swipe krega te adapter page bnayega
public class SliderAdapter extends RecyclerView.Adapter<SliderAdapter.SliderViewHolder> {

    //hr page te ek image show krna
    private List<Integer> images;
// image resource id store ho rhi h java ch screen3 ch is krke int v leya
    public SliderAdapter(List<Integer> images) {
        this.images = images;
    }

    @NonNull
    @Override
    //hr swipe te jo nva page aa rea oh item_slider toh aa rea
    public SliderViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_slider, parent, false);
        return new SliderViewHolder(view);  // layout hold krda
    }

    @Override
    // swipe-> position change-> image change
    public void onBindViewHolder(@NonNull SliderViewHolder holder, int position) {
        holder.imageView.setImageResource(images.get(position));
    }

    @Override
    //total pages kinne? jinni image list
    public int getItemCount() {
        return images.size();
    }

    //item_slider ch jo image view a ohnu java ch connect krna
    public static class SliderViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        public SliderViewHolder(@NonNull View itemView) {
            super(itemView);
            imageView = itemView.findViewById(R.id.imageView);
        }
    }
}