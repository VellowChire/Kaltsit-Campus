package com.alibaba.android.ultron.event.base;

import android.view.View;
import com.alibaba.android.ultron.vfw.instance.IUltronInstance;
import com.taobao.android.ultron.common.model.IDMComponent;

/* JADX INFO: loaded from: classes2.dex */
public interface CustomLoadRenderParser {

    public enum LoadState {
        STATE_LOADING,
        STATE_SUCCESS,
        SATAE_FAILED
    }

    void onCustomLoadRender(LoadState loadState, View view, IDMComponent iDMComponent, IUltronInstance iUltronInstance);
}
