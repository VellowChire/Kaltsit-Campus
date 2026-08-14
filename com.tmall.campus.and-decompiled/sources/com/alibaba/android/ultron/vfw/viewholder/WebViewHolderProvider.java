package com.alibaba.android.ultron.vfw.viewholder;

import android.text.TextUtils;
import android.view.ViewGroup;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.alibaba.android.ultron.vfw.web.WebViewHolder;
import com.taobao.android.ultron.common.model.IDMComponent;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class WebViewHolderProvider implements IViewHolderProvider {
    public ViewEngine mEngine;
    public int mViewTypeCount = 0;
    public HashMap<String, Integer> mUrl2ViewType = new HashMap<>();
    public HashMap<Integer, String> mViewType2Url = new HashMap<>();
    public List<WeakReference<WebViewHolder>> webHolders = new ArrayList();

    public WebViewHolderProvider(ViewEngine viewEngine) {
        this.mEngine = viewEngine;
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public int getItemViewType(IDMComponent iDMComponent) {
        if (iDMComponent == null || iDMComponent.getContainerInfo() == null) {
            return -1;
        }
        String string = iDMComponent.getContainerInfo().getString("url");
        if (TextUtils.isEmpty(string)) {
            return -1;
        }
        if (this.mUrl2ViewType.containsKey(string)) {
            return this.mUrl2ViewType.get(string).intValue();
        }
        int i = this.mViewTypeCount + 1;
        this.mViewTypeCount = i;
        this.mUrl2ViewType.put(string, Integer.valueOf(i));
        this.mViewType2Url.put(Integer.valueOf(this.mViewTypeCount), string);
        return this.mViewTypeCount;
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public RecyclerViewHolder createViewHolder(ViewGroup viewGroup, int i) {
        WebViewHolder webViewHolder = new WebViewHolder(this.mEngine, this.mViewType2Url.get(Integer.valueOf(i)));
        webViewHolder.createView(viewGroup);
        this.webHolders.add(new WeakReference<>(webViewHolder));
        return new RecyclerViewHolder(webViewHolder.getRootView(), webViewHolder);
    }

    @Override // com.alibaba.android.ultron.vfw.viewholder.IViewHolderProvider
    public void bindData(RecyclerViewHolder recyclerViewHolder, IDMComponent iDMComponent) {
        AbsViewHolder innerViewHolder = recyclerViewHolder.getInnerViewHolder();
        if (innerViewHolder != null) {
            innerViewHolder.bindData(iDMComponent);
        }
    }
}
