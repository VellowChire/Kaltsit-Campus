package com.alibaba.android.ultron.vfw.viewholder;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerViewHolder extends RecyclerView.ViewHolder {
    public Map<String, Object> dataMap;
    public AbsViewHolder mInnerHolder;
    public int mModifiedCount;
    public boolean mShouldDowngrade;

    public RecyclerViewHolder(View view) {
        this(view, null);
    }

    public RecyclerViewHolder(View view, AbsViewHolder absViewHolder) {
        super(view);
        this.mModifiedCount = -1;
        this.dataMap = new HashMap();
        this.mInnerHolder = absViewHolder;
    }

    public boolean getDowngradeState() {
        return this.mShouldDowngrade;
    }

    public void setDowngradeState(boolean z) {
        this.mShouldDowngrade = z;
    }

    public AbsViewHolder getInnerViewHolder() {
        return this.mInnerHolder;
    }

    public void setModifiedCount(int i) {
        this.mModifiedCount = i;
    }

    public View getRootView() {
        return this.itemView;
    }

    public Map<String, Object> rebindComponentDataMap(IDMComponent iDMComponent) {
        this.dataMap.clear();
        this.dataMap.put("DinamicXComponent", iDMComponent);
        this.dataMap.put("triggerViewHolder", this);
        return this.dataMap;
    }

    public Map<String, Object> getComponentDataMap() {
        return this.dataMap;
    }
}
