package com.taobao.android.preview;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.dinamic.tempate.DinamicTemplate;

/* JADX INFO: loaded from: classes6.dex */
public class PreviewViewHolder extends RecyclerView.ViewHolder {
    public DinamicTemplate template;

    public PreviewViewHolder(View view, DinamicTemplate dinamicTemplate) {
        super(view);
        this.template = dinamicTemplate;
    }
}
