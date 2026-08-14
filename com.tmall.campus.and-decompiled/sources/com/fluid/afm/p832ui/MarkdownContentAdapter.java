package com.fluid.afm.p832ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fluid.afm.C11538R;
import io.noties.markwon.Markwon;
import org.commonmark.ext.gfm.tables.TableBlock;

/* JADX INFO: loaded from: classes4.dex */
public class MarkdownContentAdapter extends RecyclerView.Adapter<ViewHolder> {
    private final MarkdownTextAdapter textAdapter;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    public MarkdownContentAdapter(Markwon markwon, boolean z, int i, TextView textView) {
        this.textAdapter = new MarkdownTextAdapter(markwon, z, i, textView);
    }

    public void setContent(String str) {
        this.textAdapter.setContent(str);
        notifyDataSetChanged();
    }

    public void setTableBlockNode(TableBlock tableBlock) {
        this.textAdapter.setTableBlockNode(tableBlock);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(C11538R.layout.item_markdown_content, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        viewHolder.horizontalRecyclerView.setLayoutManager(new LinearLayoutManager(viewHolder.itemView.getContext(), 0, false));
        viewHolder.horizontalRecyclerView.setHasFixedSize(true);
        viewHolder.horizontalRecyclerView.setItemViewCacheSize(1);
        viewHolder.horizontalRecyclerView.setAdapter(this.textAdapter);
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final RecyclerView horizontalRecyclerView;

        public ViewHolder(View view) {
            super(view);
            this.horizontalRecyclerView = (RecyclerView) view.findViewById(C11538R.id.horizontalRecyclerView);
        }
    }
}
