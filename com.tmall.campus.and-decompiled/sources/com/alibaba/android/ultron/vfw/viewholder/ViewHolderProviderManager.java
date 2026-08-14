package com.alibaba.android.ultron.vfw.viewholder;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.collection.ArrayMap;
import com.alibaba.android.ultron.vfw.R$id;
import com.alibaba.android.ultron.vfw.convert.TemplateEntityConvert;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.downgrade.IDowngradeSupport;
import com.alibaba.android.ultron.vfw.event.ComponentLifecycleCallback;
import com.alibaba.android.ultron.vfw.util.ViewUtil;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class ViewHolderProviderManager {
    public ComponentLifecycleCallback mComponentLifecycleCallback;
    public ViewEngine mEngine;
    public NativeViewHolderProvider mNativeViewHolderProvider;
    public HashMap<String, IViewHolderProvider> mViewHolderProviderMap = new HashMap<>();
    public Map<IViewHolderProvider, Set<Integer>> mViewHolderProvider2ViewTypeMap = new HashMap();
    public Map<IViewHolderProvider, Integer> mOffsetMap = new HashMap();
    public Set<Integer> mDowngradeSet = new HashSet();

    public ViewHolderProviderManager(ViewEngine viewEngine) {
        this.mEngine = viewEngine;
        init();
    }

    public final void init() {
        addViewHolderProvider("dinamicx", new DinamicXViewHolderProvider(this.mEngine));
        addViewHolderProvider("dinamic", new DinamicXViewHolderProvider(this.mEngine));
        NativeViewHolderProvider nativeViewHolderProvider = new NativeViewHolderProvider(this.mEngine);
        this.mNativeViewHolderProvider = nativeViewHolderProvider;
        addViewHolderProvider("native", nativeViewHolderProvider);
        IViewHolderProvider webViewHolderProvider = new WebViewHolderProvider(this.mEngine);
        addViewHolderProvider("weex", webViewHolderProvider);
        addViewHolderProvider("h5", webViewHolderProvider);
    }

    public void setComponentLifecycleCallback(ComponentLifecycleCallback componentLifecycleCallback) {
        this.mComponentLifecycleCallback = componentLifecycleCallback;
    }

    public void registerNativeViewHolder(String str, IViewHolderCreator iViewHolderCreator) {
        this.mNativeViewHolderProvider.register(str, iViewHolderCreator);
    }

    public void addViewHolderProvider(String str, IViewHolderProvider iViewHolderProvider) {
        this.mViewHolderProviderMap.put(str, iViewHolderProvider);
        Map<IViewHolderProvider, Integer> map = this.mOffsetMap;
        map.put(iViewHolderProvider, Integer.valueOf(map.size() * 1000));
    }

    public RecyclerViewHolder createViewHolder(ViewGroup viewGroup, int i) {
        DXTemplateItem dinamicTemplateByViewType;
        DXTemplateItem dinamicTemplateByViewType2;
        IDowngradeSupport iDowngradeSupport = (IDowngradeSupport) this.mEngine.getService(IDowngradeSupport.class);
        IViewHolderProvider viewHolderProviderByViewType = getViewHolderProviderByViewType(i);
        int iIntValue = i - this.mOffsetMap.get(viewHolderProviderByViewType).intValue();
        if (viewHolderProviderByViewType != null) {
            if (this.mDowngradeSet.contains(Integer.valueOf(i)) && iDowngradeSupport != null && (dinamicTemplateByViewType2 = ((DinamicXViewHolderProvider) viewHolderProviderByViewType).getDinamicTemplateByViewType(iIntValue)) != null) {
                return iDowngradeSupport.downgradeViewHolder(viewGroup, TemplateEntityConvert.convertToDynamicTemplate(dinamicTemplateByViewType2));
            }
            RecyclerViewHolder recyclerViewHolderCreateViewHolder = viewHolderProviderByViewType.createViewHolder(viewGroup, iIntValue);
            if (recyclerViewHolderCreateViewHolder.getDowngradeState()) {
                this.mDowngradeSet.add(Integer.valueOf(i));
                if (iDowngradeSupport != null && (dinamicTemplateByViewType = ((DinamicXViewHolderProvider) viewHolderProviderByViewType).getDinamicTemplateByViewType(iIntValue)) != null) {
                    return iDowngradeSupport.downgradeViewHolder(viewGroup, TemplateEntityConvert.convertToDynamicTemplate(dinamicTemplateByViewType));
                }
            }
            return recyclerViewHolderCreateViewHolder;
        }
        View viewCreateZeroHeightView = ViewUtil.createZeroHeightView(this.mEngine.getContext());
        ComponentLifecycleCallback componentLifecycleCallback = this.mComponentLifecycleCallback;
        if (componentLifecycleCallback != null) {
            componentLifecycleCallback.onCreateViewHolder(viewGroup, i, null);
        }
        return new RecyclerViewHolder(viewCreateZeroHeightView);
    }

    public void bindData(RecyclerViewHolder recyclerViewHolder, IDMComponent iDMComponent) {
        if (iDMComponent == null) {
            return;
        }
        if (iDMComponent.getStatus() == 0) {
            recyclerViewHolder.itemView.setVisibility(8);
            if (recyclerViewHolder.itemView.getTag(R$id.view_holder_origin_height) == null) {
                if (recyclerViewHolder.itemView.getLayoutParams() != null) {
                    View view = recyclerViewHolder.itemView;
                    view.setTag(R$id.view_holder_origin_height, Integer.valueOf(view.getLayoutParams().height));
                } else {
                    recyclerViewHolder.itemView.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
                    recyclerViewHolder.itemView.setTag(R$id.view_holder_origin_height, -2);
                }
            }
            recyclerViewHolder.itemView.getLayoutParams().height = 0;
            return;
        }
        recyclerViewHolder.itemView.setVisibility(0);
        Object tag = recyclerViewHolder.itemView.getTag(R$id.view_holder_origin_height);
        if (recyclerViewHolder.itemView.getLayoutParams() != null && (tag instanceof Integer)) {
            recyclerViewHolder.itemView.getLayoutParams().height = ((Integer) tag).intValue();
        }
        if (getDowngradeState(iDMComponent).booleanValue()) {
            this.mNativeViewHolderProvider.bindData(recyclerViewHolder, iDMComponent);
        } else {
            IViewHolderProvider iViewHolderProvider = this.mViewHolderProviderMap.get(iDMComponent.getContainerType());
            if (iViewHolderProvider != null) {
                iViewHolderProvider.bindData(recyclerViewHolder, iDMComponent);
            }
        }
        ComponentLifecycleCallback componentLifecycleCallback = this.mComponentLifecycleCallback;
        if (componentLifecycleCallback != null) {
            componentLifecycleCallback.onBindData(recyclerViewHolder, iDMComponent, recyclerViewHolder.getComponentDataMap());
        }
    }

    public final Boolean getDowngradeState(IDMComponent iDMComponent) {
        ArrayMap<String, Object> extMap = iDMComponent.getExtMap();
        if (extMap == null) {
            return Boolean.FALSE;
        }
        Object obj = extMap.get("downgrade_state");
        if (obj != null && (obj instanceof Boolean)) {
            return (Boolean) obj;
        }
        return Boolean.FALSE;
    }

    public int getItemViewType(IDMComponent iDMComponent) {
        if (iDMComponent == null || TextUtils.isEmpty(iDMComponent.getType()) || TextUtils.isEmpty(iDMComponent.getContainerType())) {
            return -1;
        }
        IViewHolderProvider iViewHolderProvider = this.mViewHolderProviderMap.get(iDMComponent.getContainerType());
        if (iViewHolderProvider == null) {
            return -1;
        }
        int itemViewType = iViewHolderProvider.getItemViewType(iDMComponent) + this.mOffsetMap.get(iViewHolderProvider).intValue();
        saveViewTypeForViewHolderProvider(iViewHolderProvider, itemViewType);
        return itemViewType;
    }

    public final void saveViewTypeForViewHolderProvider(IViewHolderProvider iViewHolderProvider, int i) {
        Set<Integer> set = this.mViewHolderProvider2ViewTypeMap.get(iViewHolderProvider);
        if (set == null) {
            HashSet hashSet = new HashSet();
            hashSet.add(Integer.valueOf(i));
            this.mViewHolderProvider2ViewTypeMap.put(iViewHolderProvider, hashSet);
            return;
        }
        set.add(Integer.valueOf(i));
    }

    public final IViewHolderProvider getViewHolderProviderByViewType(int i) {
        for (IViewHolderProvider iViewHolderProvider : this.mViewHolderProvider2ViewTypeMap.keySet()) {
            if (this.mViewHolderProvider2ViewTypeMap.get(iViewHolderProvider).contains(Integer.valueOf(i))) {
                return iViewHolderProvider;
            }
        }
        return null;
    }
}
