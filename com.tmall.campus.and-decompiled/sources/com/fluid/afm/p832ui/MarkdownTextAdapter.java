package com.fluid.afm.p832ui;

import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.fluid.afm.C11538R;
import com.fluid.afm.markdown.widget.PrinterMarkDownTextView;
import com.fluid.afm.utils.Utils;
import io.noties.markwon.Markwon;
import org.commonmark.ext.gfm.tables.TableBlock;

/* JADX INFO: loaded from: classes4.dex */
public class MarkdownTextAdapter extends RecyclerView.Adapter<ViewHolder> {
    private final int columnCount;
    private String content;
    private final boolean isTable;
    private final TextView mTextView;
    private final Markwon markwon;
    private Spanned spanned;
    private int tableWidth;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return 1;
    }

    public MarkdownTextAdapter(Markwon markwon, boolean z, int i, TextView textView) {
        this.markwon = markwon;
        this.isTable = z;
        this.columnCount = i;
        this.mTextView = textView;
        if (textView != null) {
            textView.setTextSize(2, 14.0f);
            int iDpToPx = Utils.dpToPx(16.0f);
            textView.setPadding(iDpToPx, iDpToPx, iDpToPx, iDpToPx);
        }
    }

    public void setContent(String str) {
        this.content = str;
        notifyDataSetChanged();
    }

    public void setTableBlockNode(TableBlock tableBlock) {
        this.spanned = this.markwon.render(tableBlock);
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View viewInflate = this.mTextView;
        if (viewInflate == null) {
            viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C11538R.layout.item_markdown_text, viewGroup, false);
        }
        ViewHolder viewHolder = new ViewHolder(viewInflate);
        if (this.isTable) {
            if (this.tableWidth == 0) {
                if (this.columnCount >= 6) {
                    this.tableWidth = ((int) (viewGroup.getContext().getResources().getDisplayMetrics().widthPixels / 5.5f)) * this.columnCount;
                } else {
                    this.tableWidth = -1;
                }
            }
            ViewGroup.LayoutParams layoutParams = viewHolder.textView.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(this.tableWidth, -2);
            }
            int measuredWidth = this.tableWidth;
            layoutParams.width = measuredWidth;
            PrinterMarkDownTextView printerMarkDownTextView = viewHolder.textView;
            if (measuredWidth <= 0) {
                measuredWidth = viewGroup.getMeasuredWidth();
            }
            printerMarkDownTextView.setMaxWidthForMeasure(measuredWidth);
            viewHolder.textView.setLayoutParams(layoutParams);
        }
        return viewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder viewHolder, int i) {
        Spanned spanned = this.spanned;
        if (spanned != null) {
            this.markwon.setParsedMarkdown(viewHolder.textView, spanned);
            return;
        }
        String str = this.content;
        if (str != null) {
            this.markwon.setMarkdown(viewHolder.textView, str);
        }
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final PrinterMarkDownTextView textView;

        public ViewHolder(View view) {
            super(view);
            if (view instanceof TextView) {
                this.textView = (PrinterMarkDownTextView) view;
            } else {
                this.textView = (PrinterMarkDownTextView) view.findViewById(C11538R.id.mk_textView);
            }
        }
    }
}
