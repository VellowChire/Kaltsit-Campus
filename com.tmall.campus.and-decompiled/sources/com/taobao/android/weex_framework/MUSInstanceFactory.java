package com.taobao.android.weex_framework;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex.WeexInstanceMode;
import com.taobao.android.weex.WeexRenderType;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.config.WeexUIKitConfig;
import com.taobao.android.weex.config.WeexUnicornConfig;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.MUSInstanceConfig;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.p1469ui.CGSize;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.MUSLog;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* JADX INFO: loaded from: classes6.dex */
@Deprecated
public class MUSInstanceFactory {
    private static final int mMaxInstancePoolSize = 1;
    private volatile ConcurrentHashMap<String, ConcurrentLinkedQueue<MUSDKInstance>> mInstanceReadyQueuesMap;

    public static class Holder {
        private static MUSInstanceFactory INST = new MUSInstanceFactory();

        private Holder() {
        }
    }

    private MUSInstanceFactory() {
        this.mInstanceReadyQueuesMap = new ConcurrentHashMap<>();
    }

    public static MUSInstanceFactory getInstance() {
        return Holder.INST;
    }

    @MainThread
    public MUSInstance createInstance(Context context, @Nullable MUSInstanceConfig mUSInstanceConfig) {
        return createWeexAdapterInstance(context, mUSInstanceConfig);
    }

    private MUSInstance createWeexAdapterInstance(Context context, @Nullable MUSInstanceConfig mUSInstanceConfig) {
        boolean zUseDomAPI;
        boolean zUseXRAPI;
        boolean zIsUseScriptOnly;
        WeexInstanceMode weexInstanceMode;
        WeexRenderType weexRenderType;
        String str;
        WeexInstanceConfig weexInstanceConfig;
        MUSDKAdapterInstance mUSDKAdapterInstance = new MUSDKAdapterInstance(context, mUSInstanceConfig);
        WeexInstanceMode weexInstanceMode2 = WeexInstanceMode.DOM;
        WeexRenderType weexRenderType2 = WeexRenderType.UNICORN;
        MUSInstanceConfig.MUSRenderType mUSRenderType = MUSInstanceConfig.MUSRenderType.MUSRenderTypeUnspecific;
        if (mUSInstanceConfig != null) {
            mUSInstanceConfig.getMusRenderType();
            zUseDomAPI = mUSInstanceConfig.useDomAPI();
            zUseXRAPI = mUSInstanceConfig.useXRAPI();
            zIsUseScriptOnly = mUSInstanceConfig.isUseScriptOnly();
        } else {
            zUseDomAPI = false;
            zUseXRAPI = false;
            zIsUseScriptOnly = false;
        }
        if (zIsUseScriptOnly) {
            weexInstanceMode = WeexInstanceMode.SCRIPT;
            weexRenderType = WeexRenderType.NONE;
        } else if (zUseXRAPI) {
            weexInstanceMode = WeexInstanceMode.XR;
            weexRenderType = WeexRenderType.UNICORN;
        } else if (zUseDomAPI) {
            weexInstanceMode = WeexInstanceMode.DOM;
            weexRenderType = WeexRenderType.UNICORN;
        } else {
            weexInstanceMode = WeexInstanceMode.MUS;
            weexRenderType = WeexRenderType.UIKIT;
        }
        WeexInstanceMode weexInstanceMode3 = weexInstanceMode;
        WeexRenderType weexRenderType3 = weexRenderType;
        WeexInstanceConfig weexInstanceConfig2 = null;
        if (mUSInstanceConfig != null) {
            String bundleUrl = mUSInstanceConfig.getBundleUrl();
            if (weexRenderType3 == WeexRenderType.UNICORN) {
                weexInstanceConfig2 = new WeexInstanceConfig();
                WeexUnicornConfig weexUnicornConfig = new WeexUnicornConfig();
                weexInstanceConfig2.setUnicornConfig(weexUnicornConfig);
                weexInstanceConfig2.setComputeScreenAdapter(mUSInstanceConfig.getComputeScreenAdapter());
                weexInstanceConfig2.setWeexEmbedPresentMode(mUSInstanceConfig.getWeexEmbedPresentMode());
                HashMap<String, String> engineParamMap = mUSInstanceConfig.getEngineParamMap();
                if (engineParamMap != null) {
                    weexUnicornConfig.getEngineParams().putAll(engineParamMap);
                }
                weexUnicornConfig.setSplashView(mUSInstanceConfig.getSplashView());
                weexUnicornConfig.setTransparent(!mUSInstanceConfig.isOpaque());
                weexUnicornConfig.setRenderMode(WeexUnicornConfig.RenderMode.values()[mUSInstanceConfig.getRenderMode().ordinal()]);
            } else if (weexInstanceMode3 == WeexInstanceMode.MUS) {
                weexInstanceConfig2 = new WeexInstanceConfig();
                WeexUIKitConfig weexUIKitConfig = new WeexUIKitConfig();
                weexInstanceConfig2.setUIKitConfig(weexUIKitConfig);
                weexInstanceConfig2.setComputeScreenAdapter(weexInstanceConfig2.getComputeScreenAdapter());
                weexUIKitConfig.setIncremental(mUSInstanceConfig.isIncremental());
                weexUIKitConfig.setPreciseExpose(mUSInstanceConfig.isPreciseExpose());
            }
            weexInstanceConfig = weexInstanceConfig2;
            str = bundleUrl;
        } else {
            str = null;
            weexInstanceConfig = null;
        }
        return mUSDKAdapterInstance;
    }

    public MUSInstance createInstance(Context context) {
        return createWeexAdapterInstance(context, null);
    }

    @MainThread
    public void preInitWithUrl(Context context, @Nullable MUSInstanceConfig mUSInstanceConfig, @NonNull JSONObject jSONObject, int i, int i2) {
        Uri uri;
        if (context == null) {
            return;
        }
        String string = jSONObject.getString(ProtocolConst.KEY_BIZNAME);
        if (TextUtils.isEmpty(string)) {
            MUSLog.m78524e("preLoadWeexInstance failed, bizName is null");
            return;
        }
        if (this.mInstanceReadyQueuesMap.get(string) == null) {
            this.mInstanceReadyQueuesMap.put(string, new ConcurrentLinkedQueue<>());
        }
        jSONObject.getString(WeexContainerFragment.KEY_WLM_URL);
        String string2 = jSONObject.getString("bundleUrl");
        JSONObject jSONObject2 = jSONObject.getJSONObject(WeexContainerFragment.KEY_INIT_DATA);
        JSONObject jSONObject3 = jSONObject.getJSONObject(WeexContainerFragment.KEY_OPTIONS);
        boolean z = jSONObject.containsKey("preRender") && jSONObject.getBoolean("preRender").booleanValue();
        boolean z2 = jSONObject.containsKey("onlyInit") && jSONObject.getBoolean("onlyInit").booleanValue();
        if (!TextUtils.isEmpty(string2) && (uri = Uri.parse(string2)) != null && uri.isHierarchical()) {
            string2 = uri.buildUpon().appendQueryParameter("isPreload", "true").build().toString();
        }
        ConcurrentLinkedQueue<MUSDKInstance> concurrentLinkedQueue = this.mInstanceReadyQueuesMap.get(string);
        if (concurrentLinkedQueue != null) {
            MUSLog.m78530i("preInitWithUrl size---->" + concurrentLinkedQueue.size());
            if (concurrentLinkedQueue.size() >= 1) {
                return;
            }
            if (mUSInstanceConfig == null) {
                mUSInstanceConfig = new MUSInstanceConfig();
            }
            if (TextUtils.isEmpty(mUSInstanceConfig.getBundleUrl())) {
                mUSInstanceConfig.setBundleUrl(string2);
            }
            mUSInstanceConfig.setPreInit(true);
            MUSDKInstance mUSDKInstance = (MUSDKInstance) createInstance(context, mUSInstanceConfig);
            if (z) {
                mUSDKInstance.onPreRendering(i, i2);
            }
            if (i != 0 && i2 != 0) {
                mUSDKInstance.setConstrainedSize(new CGSize(i, i2));
            }
            mUSDKInstance.initWithURL(Uri.parse(string2));
            if (z || !z2) {
                mUSDKInstance.render(jSONObject2, jSONObject3);
                mUSDKInstance.fireGlobalEvent("WXApplicationDidBecomeActiveEvent", new Object[0]);
                if (mUSDKInstance.getWeexInstanceApm() != null) {
                    mUSDKInstance.getWeexInstanceApm().addProperty(WMInstanceApm.KEY_PAGE_PROPERTIES_INSTANCE_PRE_RENDER, "true");
                }
            }
            WeexPlatformCommonBridge.addEngineInfoTag(mUSDKInstance.getInstanceId(), "preCreateLegacy");
            MUSLog.m78530i("preInitWithUrl 创建---->" + mUSDKInstance.getInstanceId());
            concurrentLinkedQueue.add(mUSDKInstance);
        }
    }

    @MainThread
    public MUSDKInstance getCacheInstanceWithURL(String str, @NonNull JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            MUSLog.m78524e("getReadyInstance failed, bizName is null");
            return null;
        }
        boolean z = jSONObject.containsKey("preRender") && jSONObject.getBoolean("preRender").booleanValue();
        ConcurrentLinkedQueue<MUSDKInstance> concurrentLinkedQueue = this.mInstanceReadyQueuesMap.get(str);
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        MUSLog.m78530i("getCacheInstanceWithURL size---->" + concurrentLinkedQueue.size());
        MUSDKInstance mUSDKInstancePoll = concurrentLinkedQueue.poll();
        if (mUSDKInstancePoll != null) {
            if (mUSDKInstancePoll.isInvalid()) {
                mUSDKInstancePoll.destroy();
                return null;
            }
            mUSDKInstancePoll.fireGlobalEvent("onPageOpen", jSONObject);
        }
        if (z && mUSDKInstancePoll != null) {
            MUSLog.m78530i("getCacheInstanceWithURL 获取---->" + mUSDKInstancePoll.getInstanceId());
            mUSDKInstancePoll.fireEvent(0, MUSEvent.ON_LOAD, new JSONObject());
            mUSDKInstancePoll.onScreenRendering();
        }
        return mUSDKInstancePoll;
    }

    @MainThread
    public MUSDKInstance peekCacheInstanceWithURL(String str) {
        if (TextUtils.isEmpty(str)) {
            MUSLog.m78524e("peekCacheInstanceWithURL failed, bizName is null");
            return null;
        }
        ConcurrentLinkedQueue<MUSDKInstance> concurrentLinkedQueue = this.mInstanceReadyQueuesMap.get(str);
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return concurrentLinkedQueue.peek();
    }

    @MainThread
    public MUSDKInstance pollCacheInstanceWithURL(String str) {
        if (TextUtils.isEmpty(str)) {
            MUSLog.m78524e("peekCacheInstanceWithURL failed, bizName is null");
            return null;
        }
        ConcurrentLinkedQueue<MUSDKInstance> concurrentLinkedQueue = this.mInstanceReadyQueuesMap.get(str);
        if (concurrentLinkedQueue == null || concurrentLinkedQueue.isEmpty()) {
            return null;
        }
        return concurrentLinkedQueue.poll();
    }

    @MainThread
    public void clearCacheInstance() {
        if (this.mInstanceReadyQueuesMap != null) {
            Iterator<String> it = this.mInstanceReadyQueuesMap.keySet().iterator();
            while (it.hasNext()) {
                ConcurrentLinkedQueue<MUSDKInstance> concurrentLinkedQueue = this.mInstanceReadyQueuesMap.get(it.next());
                if (concurrentLinkedQueue != null) {
                    while (!concurrentLinkedQueue.isEmpty()) {
                        MUSDKInstance mUSDKInstancePoll = concurrentLinkedQueue.poll();
                        if (mUSDKInstancePoll != null) {
                            mUSDKInstancePoll.destroy();
                        }
                    }
                }
            }
        }
    }
}
