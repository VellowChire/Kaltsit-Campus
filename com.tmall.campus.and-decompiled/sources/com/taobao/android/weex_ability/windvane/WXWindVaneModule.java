package com.taobao.android.weex_ability.windvane;

import android.content.Intent;
import android.taobao.windvane.jsbridge.WVCallMethodContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVPluginEntryManager;
import android.taobao.windvane.service.WVEventService;
import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.taobao.android.weex.WeexActivityLifecycleListener;
import com.taobao.android.weex.WeexCallback;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexModuleInterface;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_framework.p1469ui.MUSMethod;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.RunnableEx;

/* JADX INFO: loaded from: classes6.dex */
public final class WXWindVaneModule extends WeexInnerModule {
    public static final String[] METHODS = {"call", "call2"};
    public static final String NAME = "windvane";
    private WVPluginEntryManager mEntryManager;
    private final WXWVEventListener mEventListener;
    private WXWindVaneWebView mIWVWebView;

    @Override // com.taobao.android.weex.module.WeexInnerModule
    public WeexValue callModuleMethod(WeexInstanceImpl weexInstanceImpl, String str, String str2, WeexValue[] weexValueArr) throws Exception {
        str2.hashCode();
        if (str2.equals("call")) {
            argCount(weexValueArr, 2);
            final String stringValueOrNull = getArg(weexValueArr, 0).toStringValueOrNull();
            final WeexCallback callback = getCallback(weexValueArr, 1);
            executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.windvane.WXWindVaneModule.1
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WXWindVaneModule.this.call(stringValueOrNull, callback);
                }
            });
            return null;
        }
        if (!str2.equals("call2")) {
            return null;
        }
        argCount(weexValueArr, 4);
        final String stringValueOrNull2 = getArg(weexValueArr, 0).toStringValueOrNull();
        final String stringValueOrNull3 = getArg(weexValueArr, 1).toStringValueOrNull();
        final WeexCallback callback2 = getCallback(weexValueArr, 2);
        final WeexCallback callback3 = getCallback(weexValueArr, 3);
        executeInMain(new RunnableEx() { // from class: com.taobao.android.weex_ability.windvane.WXWindVaneModule.2
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WXWindVaneModule.this.call2(stringValueOrNull2, stringValueOrNull3, callback2, callback3);
            }
        });
        return null;
    }

    public WXWindVaneModule() {
        WXWVEventListener wXWVEventListener = new WXWVEventListener();
        this.mEventListener = wXWVEventListener;
        WVEventService.getInstance().addEventListener(wXWVEventListener);
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onInit(String str, WeexModuleInterface weexModuleInterface) {
        super.onInit(str, weexModuleInterface);
        weexModuleInterface.addActivityLifecycleListener(new WeexActivityLifecycleListener() { // from class: com.taobao.android.weex_ability.windvane.WXWindVaneModule.3
            @Override // com.taobao.android.weex.WeexActivityLifecycleListener
            public void onActivityPause() {
            }

            @Override // com.taobao.android.weex.WeexActivityLifecycleListener
            public void onActivityResume() {
            }

            @Override // com.taobao.android.weex.WeexActivityLifecycleListener
            public void onActivityStart() {
            }

            @Override // com.taobao.android.weex.WeexActivityLifecycleListener
            public void onActivityStop() {
            }

            @Override // com.taobao.android.weex.WeexActivityLifecycleListener
            public void onActivityResult(int i, int i2, Intent intent) {
                if (WXWindVaneModule.this.mEntryManager != null) {
                    WXWindVaneModule.this.mEntryManager.onActivityResult(i, i2, intent);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void call(String str, WeexCallback weexCallback) {
        MUSDKAdapterInstance adapterMUSInstance = ((WeexInstanceImpl) getWeexInstance()).getAdapterMUSInstance();
        if (adapterMUSInstance == null || adapterMUSInstance.getUIContext() == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mEntryManager == null) {
            this.mIWVWebView = new WXWindVaneWebView(adapterMUSInstance);
            this.mEntryManager = new WVPluginEntryManager(adapterMUSInstance.getUIContext(), this.mIWVWebView);
        }
        WXWVEventListener wXWVEventListener = this.mEventListener;
        if (wXWVEventListener != null) {
            wXWVEventListener.setMUSInstance(adapterMUSInstance);
        }
        WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
        JSONObject object = JSON.parseObject(str);
        if (object != null) {
            wVCallMethodContext.webview = this.mIWVWebView;
            wVCallMethodContext.objectName = object.getString(AtomString.ATOM_class);
            wVCallMethodContext.methodName = object.getString("method");
            wVCallMethodContext.params = object.getString("data");
        }
        WVJsBridge.getInstance().exCallMethod(this.mEntryManager, wVCallMethodContext, new WXWindVaneCallback(weexCallback, false, null), new WXWindVaneCallback(weexCallback, false, null));
    }

    @MUSMethod
    public void call2(String str, String str2, WeexCallback weexCallback, WeexCallback weexCallback2) {
        MUSDKAdapterInstance adapterMUSInstance = ((WeexInstanceImpl) getWeexInstance()).getAdapterMUSInstance();
        if (adapterMUSInstance == null || adapterMUSInstance.getUIContext() == null || TextUtils.isEmpty(str2)) {
            return;
        }
        if (this.mEntryManager == null) {
            this.mIWVWebView = new WXWindVaneWebView(adapterMUSInstance);
            this.mEntryManager = new WVPluginEntryManager(adapterMUSInstance.getUIContext(), this.mIWVWebView);
        }
        WXWVEventListener wXWVEventListener = this.mEventListener;
        if (wXWVEventListener != null) {
            wXWVEventListener.setMUSInstance(adapterMUSInstance);
        }
        WVCallMethodContext wVCallMethodContext = new WVCallMethodContext();
        if (!isLegalJsonObject(str2)) {
            if (weexCallback2 != null) {
                weexCallback2.invoke(new Object[0]);
            }
            if (weexCallback != null) {
                weexCallback.release();
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            if (weexCallback2 != null) {
                weexCallback2.invoke(new Object[0]);
            }
            if (weexCallback != null) {
                weexCallback.release();
                return;
            }
            return;
        }
        if (str.indexOf(".") == -1) {
            if (weexCallback2 != null) {
                weexCallback2.invoke(new Object[0]);
            }
            if (weexCallback != null) {
                weexCallback.release();
                return;
            }
            return;
        }
        wVCallMethodContext.webview = this.mIWVWebView;
        wVCallMethodContext.objectName = str.substring(0, str.indexOf("."));
        wVCallMethodContext.methodName = str.substring(str.indexOf(".") + 1);
        wVCallMethodContext.params = str2;
        WVJsBridge.getInstance().exCallMethod(this.mEntryManager, wVCallMethodContext, new WXWindVaneCallback(weexCallback2, true, weexCallback), new WXWindVaneCallback(weexCallback, true, weexCallback2));
    }

    private boolean isLegalJsonObject(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 1000) {
            return str.startsWith("{") && str.endsWith(C3781i.f5608d);
        }
        try {
            return JSON.parseObject(str) != null;
        } catch (Throwable th) {
            MUSLog.m78536w("Invalid param", th);
            return false;
        }
    }

    @Override // com.taobao.android.weex.module.WeexInnerModule, com.taobao.android.weex.WeexModule
    public void onMainThreadDestroy() {
        super.onMainThreadDestroy();
        WXWVEventListener wXWVEventListener = this.mEventListener;
        if (wXWVEventListener != null) {
            wXWVEventListener.destroy();
            WVEventService.getInstance().removeEventListener(this.mEventListener);
        }
        WXWindVaneWebView wXWindVaneWebView = this.mIWVWebView;
        if (wXWindVaneWebView != null) {
            wXWindVaneWebView.destroy();
        }
        WVPluginEntryManager wVPluginEntryManager = this.mEntryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onDestroy();
        }
    }
}
