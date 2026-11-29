package com.example.studygalaxy;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class MissionAdapter extends RecyclerView.Adapter<MissionAdapter.MissionViewHolder> {

    private final Context context;
    private final List<MissionItem> items;

    // Planet colours cycle through the rows
    private static final int[] PLANET_COLORS = {
            R.color.neon_cyan, R.color.neon_violet, R.color.neon_pink, R.color.neon_amber
    };

    public MissionAdapter(Context context, List<MissionItem> items) {
        this.context = context;
        this.items = items;
    }

    static class MissionViewHolder extends RecyclerView.ViewHolder {
        final TextView badge, title, detail, chip;

        MissionViewHolder(@NonNull View itemView) {
            super(itemView);
            badge  = itemView.findViewById(R.id.tvBadge);
            title  = itemView.findViewById(R.id.tvTitle);
            detail = itemView.findViewById(R.id.tvDetail);
            chip   = itemView.findViewById(R.id.tvChip);
        }
    }

    @NonNull
    @Override
    public MissionViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_row, parent, false);
        return new MissionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MissionViewHolder holder, int position) {
        MissionItem item = items.get(position);

        holder.title.setText(item.getTitle());
        holder.detail.setText(item.getDetail());
        holder.chip.setText(item.getTag());
        holder.badge.setText(item.getTitle().substring(0, 1).toUpperCase());

        int color = ContextCompat.getColor(context, PLANET_COLORS[position % PLANET_COLORS.length]);
        holder.badge.getBackground().mutate().setTint(color);

        holder.itemView.setOnClickListener(v -> {
            int pos = holder.getBindingAdapterPosition();
            if (pos == RecyclerView.NO_POSITION) return;
            MissionItem clicked = items.get(pos);
            Toast.makeText(context,
                    "#" + (pos + 1) + " (position " + pos + ")\n"
                            + clicked.getTitle() + " — " + clicked.getDetail(),
                    Toast.LENGTH_SHORT).show();
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }
}
