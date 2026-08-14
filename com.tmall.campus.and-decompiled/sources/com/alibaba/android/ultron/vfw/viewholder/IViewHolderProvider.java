package com.alibaba.android.ultron.vfw.viewholder;

import android.view.ViewGroup;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: classes2.dex */
public interface IViewHolderProvider {
    void bindData(RecyclerViewHolder recyclerViewHolder, IDMComponent iDMComponent);

    RecyclerViewHolder createViewHolder(ViewGroup viewGroup, int i);

    int getItemViewType(IDMComponent iDMComponent);
}
