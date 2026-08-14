package com.taobao.android.weex.ext;

import android.app.Activity;
import android.view.View;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexAdapterFactory;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.config.IWeexInjectPerformance;
import com.taobao.android.weex_framework.performance.IWeexApmCalculateListener;
import com.taobao.android.weex_framework.performance.WMInstanceApm;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexApmExtendImpl implements WeexInstanceApmExt {
    private final WMInstanceApm mApm;
    private final WeexInstanceImpl mInstance;

    public static void preloadClass() {
    }

    public WeexApmExtendImpl(WeexInstanceImpl weexInstanceImpl) {
        this.mInstance = weexInstanceImpl;
        WMInstanceApm wMInstanceApm = new WMInstanceApm(weexInstanceImpl, WeexAdapterFactory.getApmAdapter());
        this.mApm = wMInstanceApm;
        wMInstanceApm.addStage(WMInstanceApm.KEY_PAGE_METRIC_SDK_INIT_TIME, weexInstanceImpl.getSDKInitTime());
        updateContainerName();
    }

    public void updateContainerName() {
        this.mApm.addProperty(WMInstanceApm.KEY_PAGE_PROPERTIES_CONTAINER_NAME, this.mInstance.getContext() instanceof Activity ? this.mInstance.getContext().getClass().getSimpleName() : "unKnowContainer");
    }

    public WMInstanceApm getApm() {
        return this.mApm;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceApmExt
    public void addProperty(String str, String str2) {
        getApm().addProperty(str, str2);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceApmExt
    public void addStage(String str, long j) {
        getApm().addStage(str, j);
    }

    public void onWindowAttached(int i, View view, JSONObject jSONObject, IWeexInjectPerformance iWeexInjectPerformance, IWeexApmCalculateListener iWeexApmCalculateListener) {
        getApm().onWindowAttached(i, view, jSONObject, iWeexInjectPerformance, iWeexApmCalculateListener);
    }

    public void pageApmOnStage(int i, String str, long j) {
        getApm().pageApmOnStage(i, str, j);
    }
}
