package com.taobao.android.weex;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexFactory;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.ext.WeexApmExtendImpl;
import com.taobao.android.weex.instance.WeexCanalMainInstance;
import com.taobao.android.weex.instance.WeexDOMInstance;
import com.taobao.android.weex.instance.WeexMUSInstance;
import com.taobao.android.weex.instance.WeexScriptOnlyInstance;
import com.taobao.android.weex.instance.WeexXRInstance;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex.util.WeexUrlUtil;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.WeexLog;
import com.taobao.android.weex_framework.util.WeexTracing;
import java.io.Serializable;
import java.util.HashMap;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexFactoryImpl extends WeexAbstractFactory implements Serializable {
    private static final int mMaxSingleUrlInstanceQueueSize = 1;
    private HashMap<String, LinkedList<WeexInstance>> mWeexInstanceQueuesMap = new HashMap<>();

    public WeexInstance createInstanceInternal(Context context, String str, WeexInstanceMode weexInstanceMode, WeexRenderType weexRenderType, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig, MUSDKAdapterInstance mUSDKAdapterInstance, boolean z) {
        int iIncrementAndGet = MUSDKInstance.INSTANCE_ID_COUNTER.incrementAndGet();
        WeexLog.m78539i(iIncrementAndGet, "Page", "CreateInstanceInPlatform").done();
        long jUptimeMillis = SystemClock.uptimeMillis();
        WeexLoader.isInitDone(WeexInstanceMode.SCRIPT);
        try {
            WeexTracing.releaseTraceBegin("WXCreateInstance");
            MUSDKAdapterInstance mUSDKAdapterInstance2 = mUSDKAdapterInstance == null ? new MUSDKAdapterInstance(context, null) : mUSDKAdapterInstance;
            Pair<String, String> url = WeexUrlUtil.parseUrl(str);
            WeexInstanceInit weexInstanceInit = new WeexInstanceInit(iIncrementAndGet, jUptimeMillis, context, (String) url.first, (String) url.second, null, null);
            weexInstanceInit.option = jSONObject;
            weexInstanceInit.config = weexInstanceConfig;
            weexInstanceInit.adapterInstance = mUSDKAdapterInstance2;
            weexInstanceInit.isAsyncCreate = z;
            int i = C202651.$SwitchMap$com$taobao$android$weex$WeexInstanceMode[weexInstanceMode.ordinal()];
            if (i == 1) {
                weexInstanceInit.mode = WeexInstanceInternalMode.DOM;
                weexInstanceInit.renderType = WeexRenderType.UNICORN;
                WeexDOMInstance weexDOMInstanceCreate = WeexDOMInstance.create(weexInstanceInit);
                WeexTracing.releaseTraceEnd();
                return weexDOMInstanceCreate;
            }
            if (i == 2) {
                weexInstanceInit.mode = WeexInstanceInternalMode.MUS;
                weexInstanceInit.renderType = WeexRenderType.UIKIT;
                WeexMUSInstance weexMUSInstanceCreate = WeexMUSInstance.create(weexInstanceInit);
                WeexTracing.releaseTraceEnd();
                return weexMUSInstanceCreate;
            }
            if (i == 3) {
                weexInstanceInit.mode = WeexInstanceInternalMode.f71268XR;
                weexInstanceInit.renderType = WeexRenderType.UNICORN;
                WeexXRInstance weexXRInstanceCreate = WeexXRInstance.create(weexInstanceInit);
                WeexTracing.releaseTraceEnd();
                return weexXRInstanceCreate;
            }
            if (i == 4) {
                weexInstanceInit.mode = WeexInstanceInternalMode.CANAL_MAIN;
                weexInstanceInit.renderType = WeexRenderType.NONE;
                WeexCanalMainInstance weexCanalMainInstanceCreate = WeexCanalMainInstance.create(weexInstanceInit);
                WeexTracing.releaseTraceEnd();
                return weexCanalMainInstanceCreate;
            }
            if (i != 5) {
                WeexTracing.releaseTraceEnd();
                return null;
            }
            weexInstanceInit.mode = WeexInstanceInternalMode.SCRIPT;
            weexInstanceInit.renderType = WeexRenderType.NONE;
            WeexScriptOnlyInstance weexScriptOnlyInstanceCreate = WeexScriptOnlyInstance.create(weexInstanceInit);
            WeexTracing.releaseTraceEnd();
            return weexScriptOnlyInstanceCreate;
        } catch (Throwable th) {
            WeexTracing.releaseTraceEnd();
            throw th;
        }
    }

    /* JADX INFO: renamed from: com.taobao.android.weex.WeexFactoryImpl$1 */
    public static /* synthetic */ class C202651 {
        static final /* synthetic */ int[] $SwitchMap$com$taobao$android$weex$WeexInstanceMode;

        static {
            int[] iArr = new int[WeexInstanceMode.values().length];
            $SwitchMap$com$taobao$android$weex$WeexInstanceMode = iArr;
            try {
                iArr[WeexInstanceMode.DOM.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexInstanceMode[WeexInstanceMode.MUS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexInstanceMode[WeexInstanceMode.XR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexInstanceMode[WeexInstanceMode.CANAL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$taobao$android$weex$WeexInstanceMode[WeexInstanceMode.SCRIPT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    @Override // com.taobao.android.weex.WeexAbstractFactory
    public WeexInstance createInstance(Context context, String str, WeexInstanceMode weexInstanceMode, WeexRenderType weexRenderType, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig) {
        return createInstanceInternal(context, str, weexInstanceMode, weexRenderType, jSONObject, weexInstanceConfig, null, false);
    }

    @Override // com.taobao.android.weex.WeexAbstractFactory
    public WeexInstanceAsyncBuilder createInstanceAsync(Context context, String str, WeexInstanceMode weexInstanceMode, WeexRenderType weexRenderType, @Nullable JSONObject jSONObject, WeexInstanceConfig weexInstanceConfig) {
        return new WeexInstanceAsyncBuilderImpl(context, str, weexInstanceMode, weexRenderType, jSONObject, weexInstanceConfig);
    }

    @Override // com.taobao.android.weex.WeexAbstractFactory
    public WeexScriptDownloader getDownloader() {
        return WeexScriptDownloaderImpl.getInstance();
    }

    @Override // com.taobao.android.weex.WeexAbstractFactory
    public WeexValueFactory getValueFactory() {
        return WeexValueFactoryImpl.getInstance();
    }

    @Override // com.taobao.android.weex.WeexAbstractFactory
    public WeexEngine getEngine() {
        return WeexEngineImpl.getInstance();
    }

    @Override // com.taobao.android.weex.WeexAbstractFactory
    public WeexFactory.Result preCreateInstance(@NonNull Context context, @NonNull String str, @Nullable JSONObject jSONObject, JSONObject jSONObject2, WeexInstanceConfig weexInstanceConfig, WeexInstanceListener weexInstanceListener) {
        int iIncrementAndGet = MUSDKInstance.INSTANCE_ID_COUNTER.incrementAndGet();
        WeexLog.m78539i(iIncrementAndGet, "Page", "CreateInstanceInPlatform").done();
        long jUptimeMillis = SystemClock.uptimeMillis();
        if (TextUtils.isEmpty(str)) {
            MUSLog.m78524e("preCreateInstance failed, url is null");
            return new WeexFactory.Result(false, "preCreateInstance failed, url is null");
        }
        Pair<String, String> url = WeexUrlUtil.parseUrl(str);
        String host = WeexUrlUtil.getHost(str);
        LinkedList<WeexInstance> linkedList = this.mWeexInstanceQueuesMap.get(host);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            this.mWeexInstanceQueuesMap.put(host, linkedList);
        } else if (linkedList.size() >= 1) {
            MUSLog.m78530i("queue is full , size = 1");
            return new WeexFactory.Result(false, "queue is full , size = 1");
        }
        LinkedList<WeexInstance> linkedList2 = linkedList;
        WeexInstanceInit weexInstanceInit = new WeexInstanceInit(iIncrementAndGet, jUptimeMillis, context, (String) url.first, (String) url.second, WeexInstanceInternalMode.DOM, WeexRenderType.UNICORN);
        weexInstanceInit.option = jSONObject;
        weexInstanceInit.config = weexInstanceConfig;
        weexInstanceInit.adapterInstance = new MUSDKAdapterInstance(context, null);
        WeexDOMInstance weexDOMInstanceCreate = WeexDOMInstance.create(weexInstanceInit);
        weexDOMInstanceCreate.initWithURL(str);
        weexDOMInstanceCreate.render(WeexFactory.value().ofObject(jSONObject2));
        if (weexInstanceListener != null) {
            weexDOMInstanceCreate.addInstanceListener(weexInstanceListener);
        }
        WeexApmExtendImpl weexApmExtendImpl = (WeexApmExtendImpl) weexDOMInstanceCreate.getExtend(WeexApmExtendImpl.class);
        if (weexApmExtendImpl != null) {
            weexApmExtendImpl.addProperty(WMInstanceApm.KEY_PAGE_PROPERTIES_INSTANCE_PRE_RENDER, "true");
        }
        MUSLog.m78530i("preCreateInstance 创建完毕:" + weexDOMInstanceCreate.getInstanceId());
        linkedList2.add(weexDOMInstanceCreate);
        return new WeexFactory.Result(true, "");
    }

    @Override // com.taobao.android.weex.WeexAbstractFactory
    public WeexInstance getPreInstance(@NonNull Context context, @NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            MUSLog.m78524e("getPreInstance failed, bundleUrl is null");
            return null;
        }
        LinkedList<WeexInstance> linkedList = this.mWeexInstanceQueuesMap.get(str);
        if (linkedList == null || linkedList.size() < 1) {
            return null;
        }
        MUSLog.m78530i("getPreInstance size---->" + linkedList.size());
        WeexInstance weexInstancePoll = linkedList.poll();
        if (weexInstancePoll != null) {
            WeexInstanceStatus instanceStatus = weexInstancePoll.getInstanceStatus();
            if (instanceStatus == WeexInstanceStatus.INVALID || instanceStatus == WeexInstanceStatus.DESTROYED) {
                weexInstancePoll.destroy();
            } else {
                weexInstancePoll.resetContext(context);
            }
        }
        return weexInstancePoll;
    }

    @Override // com.taobao.android.weex.WeexAbstractFactory
    public void destroyPreInstanceWithUrl(@NonNull String str) {
        if (TextUtils.isEmpty(str)) {
            MUSLog.m78524e("clearPreInstanceWithUrl failed, bundleUrl is null");
        }
        LinkedList<WeexInstance> linkedList = this.mWeexInstanceQueuesMap.get(str);
        if (linkedList != null) {
            while (!linkedList.isEmpty()) {
                WeexInstance weexInstancePoll = linkedList.poll();
                if (weexInstancePoll != null) {
                    weexInstancePoll.destroy();
                }
            }
        }
    }
}
