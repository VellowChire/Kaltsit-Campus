package com.alibaba.android.ultron.vfw.viewholder;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AbsViewHolder {
    public ViewEngine mEngine;
    public View mRootView;

    public abstract void onBindData(@NonNull IDMComponent iDMComponent);

    public abstract View onCreateView(@Nullable ViewGroup viewGroup);

    public AbsViewHolder(ViewEngine viewEngine) {
        this.mEngine = viewEngine;
    }

    public final View createView(@Nullable ViewGroup viewGroup) {
        View viewOnCreateView = onCreateView(viewGroup);
        this.mRootView = viewOnCreateView;
        return viewOnCreateView;
    }

    public final void bindData(IDMComponent iDMComponent) {
        onBindData(iDMComponent);
    }

    public final View getRootView() {
        return this.mRootView;
    }
}
