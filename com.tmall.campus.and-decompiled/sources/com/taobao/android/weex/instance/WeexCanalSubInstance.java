package com.taobao.android.weex.instance;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexInstanceInit;
import com.taobao.android.weex.WeexInstanceInternalMode;
import com.taobao.android.weex.WeexRenderType;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.bridge.WeexPlatformInstanceBridge;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.config.WeexUnicornConfig;
import com.taobao.android.weex.ext.WeexInstanceCanalChildExt;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.util.WeexLog;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexCanalSubInstance extends WeexDOMInstance implements WeexInstanceCanalChildExt {
    private final WeexCanalMainInstance mParent;

    public static WeexCanalSubInstance create(Context context, String str, String str2, WeexCanalMainInstance weexCanalMainInstance, JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig, MUSDKAdapterInstance mUSDKAdapterInstance, WeexInstanceImpl weexInstanceImpl, int i) {
        int iIncrementAndGet = MUSDKInstance.INSTANCE_ID_COUNTER.incrementAndGet();
        WeexLog.m78539i(iIncrementAndGet, "Page", "CreateInstanceInPlatform").done();
        WeexInstanceInit weexInstanceInit = new WeexInstanceInit(iIncrementAndGet, SystemClock.uptimeMillis(), context, str, str2, WeexInstanceInternalMode.CANAL_SUB, WeexRenderType.UNICORN);
        weexInstanceInit.parent = weexCanalMainInstance;
        weexInstanceInit.option = jSONObject;
        weexInstanceInit.config = weexInstanceConfig;
        weexInstanceInit.embedParent = weexInstanceImpl;
        weexInstanceInit.nodeId = i;
        if (weexInstanceConfig == null) {
            weexInstanceInit.config = new WeexInstanceConfig();
        }
        if (weexInstanceInit.config.getUnicornConfig() == null) {
            weexInstanceInit.config.setUnicornConfig(new WeexUnicornConfig());
        }
        weexInstanceInit.config.getUnicornConfig().getEngineParams().put("enable-share-thread", "false");
        WeexCanalSubInstance weexCanalSubInstance = new WeexCanalSubInstance(weexInstanceInit);
        weexCanalSubInstance.bindJSThread(weexCanalMainInstance.getJSThreadHandler());
        WeexInstanceImpl.postInstanceCreate(weexCanalSubInstance, mUSDKAdapterInstance);
        return weexCanalSubInstance;
    }

    private WeexCanalSubInstance(WeexInstanceInit weexInstanceInit) {
        super(weexInstanceInit);
        this.mParent = (WeexCanalMainInstance) weexInstanceInit.parent;
    }

    public String createEngine(String[] strArr) {
        return this.mParent.getEngineGroup().createEngine(getAdapterMUSInstance(), strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.weex.instance.WeexDOMInstance, com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public <T> T getExtend(Class<T> cls) {
        return cls == WeexInstanceCanalChildExt.class ? this : (T) super.getExtend(cls);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceCanalChildExt
    public void createAppContext() {
        createAppContext(null);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceCanalChildExt
    public void createAppContext(WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.createAppContext(this.mNativePtr, weexValue);
    }
}
