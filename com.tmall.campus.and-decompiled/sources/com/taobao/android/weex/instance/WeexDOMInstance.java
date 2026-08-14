package com.taobao.android.weex.instance;

import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexInstanceInit;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.bridge.WeexPlatformInstanceBridge;
import com.taobao.android.weex.config.WeexApmCustomData;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.ext.WeexInstanceWidgetExt;
import com.taobao.android.weex.ext.WeexUnicornExtendImpl;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.performance.IWeexApmCalculateListener;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexDOMInstance extends WeexInstanceImpl implements WeexInstanceWidgetExt {
    private static final String KEY_WEEX_PERFORMANCE_BIZ_DATA_SPAN = "key_weex_performance_biz_data_span";
    private static final String KEY_WEEX_PERFORMANCE_STANDARD_DATA_SPAN = "key_weex_performance_standard_data_span";
    private WeexInstanceWidgetExt.ICreateWidgetComponentListener mCreateWidgetComponentListener;
    private boolean mDisableAPMCallback;
    private boolean mIsRegisterAPMTrack;
    private View.OnAttachStateChangeListener mOnAttachStateChangeListener;

    @NonNull
    private final WeexUnicornExtendImpl mUnicornExtend;

    private void loadRecordView() {
    }

    public static void preloadClass() {
    }

    public WeexDOMInstance(WeexInstanceInit weexInstanceInit) {
        Boolean bool;
        super(weexInstanceInit);
        this.mDisableAPMCallback = false;
        this.mUnicornExtend = new WeexUnicornExtendImpl(this, weexInstanceInit.embedParent, weexInstanceInit.nodeId, weexInstanceInit.config);
        try {
            JSONObject jSONObject = weexInstanceInit.option;
            if (jSONObject == null || !jSONObject.containsKey(C3770a.f5520v) || (bool = weexInstanceInit.option.getJSONObject(C3770a.f5520v).getBoolean("enable-no-rum-finish-in-disappear")) == null || !bool.booleanValue()) {
                return;
            }
            this.mDisableAPMCallback = true;
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public static WeexDOMInstance create(@NonNull WeexInstanceInit weexInstanceInit) {
        WeexDOMInstance weexDOMInstance = new WeexDOMInstance(weexInstanceInit);
        WeexInstanceImpl.postInstanceCreate(weexDOMInstance, weexInstanceInit.adapterInstance);
        return weexDOMInstance;
    }

    public static WeexDOMInstance createEmbed(WeexInstanceInit weexInstanceInit) {
        WeexDOMInstance weexDOMInstance = new WeexDOMInstance(weexInstanceInit);
        WeexInstanceImpl.postInstanceCreate(weexDOMInstance, new MUSDKAdapterInstance(weexInstanceInit.context, null));
        return weexDOMInstance;
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void onInitCalled() {
        super.onInitCalled();
        if (getRootViewWithoutCreate() == null || !getRootViewWithoutCreate().isAttachedToWindow()) {
            return;
        }
        this.mUnicornExtend.trackCrashBundleUrl();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public View getRootView() {
        View rootView = super.getRootView();
        if (this.mOnAttachStateChangeListener == null) {
            WeexTracing.begin("WeexFirstGetRootView");
            if (rootView.isAttachedToWindow()) {
                WeexTracing.begin("WeexFirstAttachRootView");
                registerCrashTrack();
                onWindowAttached();
                WeexTracing.end("WeexFirstAttachRootView");
            }
            View.OnAttachStateChangeListener onAttachStateChangeListener = new View.OnAttachStateChangeListener() { // from class: com.taobao.android.weex.instance.WeexDOMInstance.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    WeexTracing.begin("WeexFirstAttachRootView");
                    WeexDOMInstance.this.registerCrashTrack();
                    WeexDOMInstance.this.onWindowAttached();
                    WeexDOMInstance.this.mUnicornExtend.onRootAttachToWindow();
                    WeexTracing.end("WeexFirstAttachRootView");
                }
            };
            this.mOnAttachStateChangeListener = onAttachStateChangeListener;
            rootView.addOnAttachStateChangeListener(onAttachStateChangeListener);
            WeexTracing.end("WeexFirstGetRootView");
        }
        return rootView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerCrashTrack() {
        this.mUnicornExtend.trackCrashBundleUrl();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onWindowAttached() {
        if (this.mIsRegisterAPMTrack || this.mApmExtend == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        Object weexEmbedPresentMode = getInstanceConfig().getWeexEmbedPresentMode();
        if (weexEmbedPresentMode == null) {
            weexEmbedPresentMode = "";
        }
        jSONObject.put("embedMode", weexEmbedPresentMode);
        jSONObject.put("bundleUrl", (Object) getBundleUrl());
        this.mApmExtend.onWindowAttached(getInstanceId(), getRootView(), jSONObject, getInstanceConfig().getInjectPerformance(), new IWeexApmCalculateListener() { // from class: com.taobao.android.weex.instance.WeexDOMInstance.2
            @Override // com.taobao.android.weex_framework.performance.IWeexApmCalculateListener
            public HashMap<String, String> getWeexFirstScreenInfo() {
                if (WeexDOMInstance.this.mDisableAPMCallback) {
                    MUSLog.m78524e("WeexFirstScreenInfoAsync disabled, no first-screen");
                    return new HashMap<>();
                }
                MUSLog.m78524e("WeexFirstScreenInfoAsync start");
                try {
                    JSONObject jSONObject2 = WeexDOMInstance.this.mUnicornExtend.getFirstScreenInfoAsync().get(5L, TimeUnit.SECONDS).getJSONObject("first-screen");
                    if (jSONObject2 != null) {
                        HashMap<String, String> map = new HashMap<>();
                        for (Map.Entry<String, Object> entry : jSONObject2.entrySet()) {
                            map.put(entry.getKey(), jSONObject2.getString(entry.getKey()));
                        }
                        return map;
                    }
                    MUSLog.m78533w("WeexFirstScreenInfoAsync fail, no first-screen");
                    return new HashMap<>();
                } catch (Throwable unused) {
                    MUSLog.m78533w("WeexFirstScreenInfoAsync fail, return empty map");
                    return new HashMap<>();
                }
            }
        });
        this.mIsRegisterAPMTrack = true;
        loadRecordView();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public <T> T getExtend(Class<T> cls) {
        if (cls == WeexInstanceUnicornExt.class) {
            return (T) this.mUnicornExtend;
        }
        return cls == WeexInstanceWidgetExt.class ? this : (T) super.getExtend(cls);
    }

    public void registerCSSRuleInJSThread(String str, WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        WeexUtils.ASSERT(Looper.myLooper() == getJSThreadHandler().getLooper());
        WeexPlatformInstanceBridge.registerCSSRuleInJSThread(this.mNativePtr, str, weexValue);
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void onDestroyStart() {
        super.onDestroyStart();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void reportUnicornScreenInfo(@Nullable JSONObject jSONObject) {
        super.reportUnicornScreenInfo(jSONObject);
        if (jSONObject == null) {
            return;
        }
        HashMap<String, String> map = new HashMap<>();
        for (String str : jSONObject.keySet()) {
            map.put(str, jSONObject.getString(str));
        }
        this.mUnicornExtend.reportUnicornScreenInfo(this.mApmExtend, map, getBundleUrl());
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void onDestroy() {
        super.onDestroy();
        this.mUnicornExtend.onDestroy();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void onActivityStart() {
        super.onActivityStart();
        this.mUnicornExtend.onActivityStart();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void onActivityResume() {
        super.onActivityResume();
        this.mUnicornExtend.onActivityResume();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void onActivityPause() {
        super.onActivityPause();
        this.mUnicornExtend.onActivityPause();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void onActivityStop() {
        super.onActivityStop();
        this.mUnicornExtend.onActivityStop();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void onViewAppear() {
        super.onViewAppear();
        this.mUnicornExtend.onViewAppear();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void onViewDisappear() {
        super.onViewDisappear();
        this.mUnicornExtend.onViewDisappear();
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl
    public void updateScreenSize(float f, float f2, float f3) {
        super.updateScreenSize(f, f2, f3);
        this.mUnicornExtend.updateScreenSize(f, f2);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceWidgetExt
    public void setCreateWidgetComponentListener(WeexInstanceWidgetExt.ICreateWidgetComponentListener iCreateWidgetComponentListener) {
        this.mCreateWidgetComponentListener = iCreateWidgetComponentListener;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceWidgetExt
    public void createWidgetComponent(int i, HashMap<String, String> map) {
        WeexInstanceWidgetExt.ICreateWidgetComponentListener iCreateWidgetComponentListener;
        if (isDestroyed() || (iCreateWidgetComponentListener = this.mCreateWidgetComponentListener) == null) {
            return;
        }
        iCreateWidgetComponentListener.createWidgetComponent(i, map);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceWidgetExt
    public void destroyWidgetComponent(int i) {
        WeexInstanceWidgetExt.ICreateWidgetComponentListener iCreateWidgetComponentListener = this.mCreateWidgetComponentListener;
        if (iCreateWidgetComponentListener != null) {
            iCreateWidgetComponentListener.destroyWidgetComponent(i);
        }
    }

    @Override // com.taobao.android.weex.WeexInstanceImpl, com.taobao.android.weex.WeexInstance
    public void setWeexApmCustomData(WeexApmCustomData weexApmCustomData) {
        if (this.mApmExtend == null || weexApmCustomData == null) {
            return;
        }
        if (weexApmCustomData.getWxCustomStartTimeStamp() > 0) {
            this.mApmExtend.addStage(WMInstanceApm.KEY_PAGE_STAGES_CUSTOM_START_TIME, weexApmCustomData.getWxCustomStartTimeStamp());
            this.mApmExtend.pageApmOnStage(getInstanceId(), WMInstanceApm.KEY_PAGE_STAGES_CUSTOM_START_TIME, generateUptimeFromCurrentTime(weexApmCustomData.getWxCustomStartTimeStamp()));
        }
        if (weexApmCustomData.getWxCustomContainerStartTimeStamp() > 0) {
            this.mApmExtend.addStage(WMInstanceApm.KEY_PAGE_STAGES_STANDARD_CONTAINER_START, weexApmCustomData.getWxCustomContainerStartTimeStamp());
        }
        if (TextUtils.isEmpty(weexApmCustomData.getWxRumPageType())) {
            return;
        }
        this.mApmExtend.addProperty(WMInstanceApm.KEY_PAGE_PROPERTIES_RUM_PAGE_TYPE, weexApmCustomData.getWxRumPageType());
    }

    private long generateUptimeFromCurrentTime(long j) {
        if (j > 0) {
            return (SystemClock.uptimeMillis() - System.currentTimeMillis()) + j;
        }
        return 0L;
    }
}
