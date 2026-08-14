package com.alibaba.android.ultron.vfw.web;

import com.alibaba.android.ultron.vfw.core.ViewEngine;
import com.taobao.android.ultron.common.model.IDMComponent;
import com.taobao.vessel.callback.VesselViewCallback;

/* JADX INFO: loaded from: classes2.dex */
public class WebEventCallback implements VesselViewCallback {
    public IDMComponent mCurrComponent;
    public ViewEngine mViewEngine;

    public WebEventCallback(ViewEngine viewEngine) {
        this.mViewEngine = viewEngine;
    }

    public void setCurrComponent(IDMComponent iDMComponent) {
        this.mCurrComponent = iDMComponent;
    }
}
