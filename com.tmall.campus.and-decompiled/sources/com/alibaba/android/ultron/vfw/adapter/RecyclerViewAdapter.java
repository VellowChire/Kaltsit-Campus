package com.alibaba.android.ultron.vfw.adapter;

import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.util.ViewUtil;
import com.alibaba.android.ultron.vfw.viewholder.RecyclerViewHolder;
import com.alibaba.android.ultron.vfw.viewholder.ViewHolderProviderManager;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.android.ultron.common.utils.TimeProfileUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class RecyclerViewAdapter extends RecyclerView.Adapter<RecyclerViewHolder> {
    public List<IDMComponent> mComponentList = new ArrayList();
    public ViewEngine mEngine;
    public ViewHolderProviderManager mVHProviderManager;

    public RecyclerViewAdapter(ViewEngine viewEngine) {
        this.mEngine = viewEngine;
        this.mVHProviderManager = (ViewHolderProviderManager) viewEngine.getService(ViewHolderProviderManager.class);
    }

    public void setData(List<IDMComponent> list) {
        if (list != null) {
            this.mComponentList.clear();
            this.mComponentList.addAll(list);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (-1 == i) {
            return new RecyclerViewHolder(ViewUtil.createZeroHeightView(this.mEngine.getContext()));
        }
        TimeProfileUtil.start("RecyclerViewCreateView", "createView start");
        RecyclerViewHolder recyclerViewHolderCreateViewHolder = this.mVHProviderManager.createViewHolder(viewGroup, i);
        TimeProfileUtil.end("RecyclerViewCreateView", "createView end, viewtype: " + i);
        return recyclerViewHolderCreateViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerViewHolder recyclerViewHolder, int i) {
        String string;
        TimeProfileUtil.start("RecyclerViewBindView", "onBind start");
        IDMComponent iDMComponent = this.mComponentList.get(i);
        this.mVHProviderManager.bindData(recyclerViewHolder, iDMComponent);
        if (iDMComponent == null) {
            string = "";
        } else {
            JSONObject containerInfo = iDMComponent.getContainerInfo();
            String simpleName = recyclerViewHolder.getInnerViewHolder() != null ? recyclerViewHolder.getInnerViewHolder().getClass().getSimpleName() : "null";
            if (containerInfo != null) {
                string = containerInfo.getString("name");
            } else {
                string = "native-" + simpleName;
            }
        }
        TimeProfileUtil.end("RecyclerViewBindView", "onBind end, " + string);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<IDMComponent> list = this.mComponentList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.mVHProviderManager.getItemViewType(this.mComponentList.get(i));
    }
}
