package com.autonavi.base.p230ae.gmap;

import com.autonavi.base.amap.mapcore.jbinding.JBindingExclude;
import com.autonavi.base.amap.mapcore.jbinding.JBindingInclude;

/* JADX INFO: loaded from: classes2.dex */
@JBindingInclude
public class ResourceCallback {
    private long instance;

    @JBindingExclude
    private static native void nativeCallCancel();

    @JBindingExclude
    private static native void nativeCallFailed(long j, String str);

    @JBindingExclude
    private static native void nativeCallSuccess(long j, AMapAppResourceItem aMapAppResourceItem);

    public ResourceCallback() {
        this.instance = 0L;
    }

    public ResourceCallback(long j) {
        this.instance = j;
    }

    @JBindingExclude
    public long getInstance() {
        return this.instance;
    }

    @JBindingExclude
    public void setInstance(long j) {
        this.instance = j;
    }

    @JBindingExclude
    public void callSuccess(AMapAppResourceItem aMapAppResourceItem) {
        nativeCallSuccess(this.instance, aMapAppResourceItem);
    }

    @JBindingExclude
    public void callFailed(String str) {
        nativeCallFailed(this.instance, str);
    }

    @JBindingExclude
    public void callCancel() {
        nativeCallCancel();
    }
}
