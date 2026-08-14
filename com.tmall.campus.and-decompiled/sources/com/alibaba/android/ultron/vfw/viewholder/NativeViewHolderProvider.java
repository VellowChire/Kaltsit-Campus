package com.alibaba.android.ultron.vfw.viewholder;

import android.util.Pair;
import android.view.ViewGroup;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.util.ViewUtil;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class NativeViewHolderProvider implements IViewHolderProvider {
    public ViewEngine mEngine;
    public int mViewTypeCount = 0;
    public Map<String, Pair<IViewHolderCreator, Integer>> mType2ViewType = new HashMap();
    public Map<Integer, String> mViewType2Type = new HashMap();

    public NativeViewHolderProvider(ViewEngine viewEngine) {
        this.mEngine = viewEngine;
    }

    public void register(String str, IViewHolderCreator iViewHolderCreator) {
        int iIntValue;
        if (!this.mType2ViewType.containsKey(str)) {
            iIntValue = this.mViewTypeCount;
            this.mViewTypeCount = iIntValue + 1;
            this.mType2ViewType.put(str, new Pair<>(iViewHolderCreator, Integer.valueOf(iIntValue)));
        } else {
            iIntValue = ((Integer) this.mType2ViewType.get(str).second).intValue();
        }
        this.mViewType2Type.put(Integer.valueOf(iIntValue), str);
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public int getItemViewType(IDMComponent iDMComponent) {
        if (this.mType2ViewType.containsKey(iDMComponent.getType())) {
            return ((Integer) this.mType2ViewType.get(iDMComponent.getType()).second).intValue();
        }
        return -1;
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public RecyclerViewHolder createViewHolder(ViewGroup viewGroup, int i) {
        return createViewHolderInternal(viewGroup, this.mViewType2Type.get(Integer.valueOf(i)));
    }

    public final RecyclerViewHolder createViewHolderInternal(ViewGroup viewGroup, String str) {
        if (str == null) {
            return new RecyclerViewHolder(ViewUtil.createZeroHeightView(this.mEngine.getContext()), null);
        }
        AbsViewHolder absViewHolderCreate = ((IViewHolderCreator) this.mType2ViewType.get(str).first).create(this.mEngine);
        absViewHolderCreate.createView(viewGroup);
        return new RecyclerViewHolder(absViewHolderCreate.getRootView(), absViewHolderCreate);
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public void bindData(RecyclerViewHolder recyclerViewHolder, IDMComponent iDMComponent) {
        AbsViewHolder innerViewHolder = recyclerViewHolder.getInnerViewHolder();
        if (innerViewHolder != null) {
            innerViewHolder.bindData(iDMComponent);
        }
    }
}
