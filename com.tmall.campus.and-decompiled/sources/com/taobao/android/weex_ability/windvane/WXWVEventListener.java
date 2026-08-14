package com.taobao.android.weex_ability.windvane;

import android.taobao.windvane.service.WVEventContext;
import android.taobao.windvane.service.WVEventListener;
import android.taobao.windvane.service.WVEventResult;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_framework.MUSInstance;

/* JADX INFO: loaded from: classes6.dex */
class WXWVEventListener implements WVEventListener {
    private MUSInstance mMUSInstance;

    @Override // android.taobao.windvane.service.WVEventListener
    public WVEventResult onEvent(int i, WVEventContext wVEventContext, Object... objArr) {
        if (i == 3013 && objArr != null) {
            try {
                if (this.mMUSInstance != null) {
                    JSONObject jSONObject = new JSONObject();
                    if (objArr.length >= 3) {
                        JSONObject object = JSON.parseObject(objArr[2].toString());
                        for (String str : object.keySet()) {
                            jSONObject.put(str, object.get(str));
                        }
                    }
                    String string = objArr[1].toString();
                    if ("PerformanceMetric.onLowMemory".equals(string)) {
                        return null;
                    }
                    WeexInstanceImpl weexInstanceImpl = (WeexInstanceImpl) ((MUSDKAdapterInstance) this.mMUSInstance).getWeexInstance();
                    if (objArr[1] == null) {
                        string = "";
                    }
                    weexInstanceImpl.legacyDispatchWindVaneEvent(string, WeexFactory.value().ofObject(jSONObject));
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void setMUSInstance(MUSInstance mUSInstance) {
        this.mMUSInstance = mUSInstance;
    }

    public void destroy() {
        this.mMUSInstance = null;
    }
}
