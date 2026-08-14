package com.taobao.android.weex_framework;

import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.config.IWeexComputeScreenAdapter;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.p1469ui.ISplashView;
import com.taobao.android.weex_framework.performance.IApmGenerator;
import com.taobao.android.weex_framework.pool.thread.IMUSHandler;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
@Deprecated
public class MUSInstanceConfig {
    public static final int UNICORN_TRACE_METHODS_COUNT = 9;
    private IApmGenerator apmGenerater;
    private IWeexComputeScreenAdapter computeScreenAdapter;
    private String mBundleUrl;
    private String mDebugIdentity;
    private EmbedConfig mEmbedConfig;
    private boolean mIncremental;
    private boolean mRecycleWhenDetached;
    private Float mRpxPerFrame;
    private ISplashView mSplashView;
    private boolean mUseDomAPI;
    private boolean mUseScriptOnly;
    private boolean mUseXRAPI;
    private WidgetConfig.AppContext mWidgetAppConfig;
    private WidgetConfig.MainContext mWidgetMainConfig;
    private IMUSOnCreateViewListener onCreateViewListener;
    private WeexInstanceConfig.WeexEmbedPresentMode weexEmbedPresentMode;
    private Map<String, Boolean> widgetOrangeConfig;
    private IMUSHandler workHandler;
    private boolean mOpaque = true;
    private boolean mIsForceLayoutInBatch = true;
    private MUSRenderType mMusRenderType = MUSRenderType.MUSRenderTypeUnspecific;
    private RenderMode mRenderMode = RenderMode.surface;
    private Map<String, Long> apmStandardMap = new HashMap();
    private ArrayList<String> mUnicornConfigs = new ArrayList<>();
    private boolean allowInspectorEdit = true;
    private HashMap<String, String> engineParamMap = new HashMap<>();
    private boolean isPreInit = false;
    private boolean mPreciseExpose = true;

    public static class EmbedConfig {
        public int embedNodeId;
        public double height;
        public int mainInstanceId;
        public double width;
        public IMUSHandler workHandler;
    }

    public enum PlatformViewMode {
        TextureDisplay,
        HybridComposition,
        PunchingDisplay
    }

    public enum RenderMode {
        surface,
        texture,
        image,
        offscreen;

        public static void preloadClass() {
        }
    }

    public static void preloadClass() {
    }

    @Deprecated
    public void setForceNewWXF(boolean z) {
    }

    public void setIsABTestWMCore(boolean z) {
    }

    @Deprecated
    public void setUnicornTraceMethods(long[] jArr) {
    }

    public IWeexComputeScreenAdapter getComputeScreenAdapter() {
        return this.computeScreenAdapter;
    }

    public void setComputeScreenAdapter(IWeexComputeScreenAdapter iWeexComputeScreenAdapter) {
        this.computeScreenAdapter = iWeexComputeScreenAdapter;
    }

    public IMUSHandler getWorkHandler() {
        return this.workHandler;
    }

    public void setWorkHandler(IMUSHandler iMUSHandler) {
        this.workHandler = iMUSHandler;
    }

    public boolean isPreInit() {
        return this.isPreInit;
    }

    public void setPreInit(boolean z) {
        this.isPreInit = z;
    }

    public boolean useDomAPI() {
        return this.mUseDomAPI;
    }

    public boolean useXRAPI() {
        return this.mUseXRAPI;
    }

    public boolean isUseScriptOnly() {
        return this.mUseScriptOnly;
    }

    public void setUseScriptOnly(boolean z) {
        this.mUseScriptOnly = z;
    }

    public void setForceLayoutInBatch(boolean z) {
        this.mIsForceLayoutInBatch = z;
    }

    public boolean isForceLayoutInBatch() {
        return this.mIsForceLayoutInBatch;
    }

    public void setUseDomAPI(boolean z) {
        this.mUseDomAPI = z;
    }

    public void setUseXRAPI(boolean z) {
        this.mUseXRAPI = z;
    }

    public void setOpaque(boolean z) {
        this.mOpaque = z;
    }

    @Deprecated
    public Boolean isForceNewWXF() {
        return Boolean.TRUE;
    }

    public boolean isOpaque() {
        return this.mOpaque;
    }

    public MUSRenderType getMusRenderType() {
        return this.mMusRenderType;
    }

    public void setMusRenderType(MUSRenderType mUSRenderType) {
        this.mMusRenderType = mUSRenderType;
    }

    public Map<String, Boolean> getWidgetOrangeConfig() {
        return this.widgetOrangeConfig;
    }

    public void setWidgetOrangeConfig(Map<String, Boolean> map) {
        this.widgetOrangeConfig = map;
    }

    public RenderMode getRenderMode() {
        return this.mRenderMode;
    }

    public void setRenderMode(RenderMode renderMode) {
        this.mRenderMode = renderMode;
    }

    public ISplashView getSplashView() {
        return this.mSplashView;
    }

    public void setSplashView(ISplashView iSplashView) {
        this.mSplashView = iSplashView;
    }

    public boolean isIncremental() {
        return this.mIncremental;
    }

    public void setRecycledWhenDetached(boolean z) {
        this.mRecycleWhenDetached = z;
    }

    public void setRpxPerFrame(float f) {
        this.mRpxPerFrame = Float.valueOf(f);
    }

    public void setPreciseExpose(boolean z) {
        this.mPreciseExpose = z;
    }

    public void setOnCreateViewListener(IMUSOnCreateViewListener iMUSOnCreateViewListener) {
        this.onCreateViewListener = iMUSOnCreateViewListener;
    }

    public IMUSOnCreateViewListener getOnCreateViewListener() {
        return this.onCreateViewListener;
    }

    public boolean isPreciseExpose() {
        return this.mPreciseExpose;
    }

    public Float getRpxPerFrame() {
        return this.mRpxPerFrame;
    }

    public boolean isRecycledWhenDetached() {
        return this.mRecycleWhenDetached;
    }

    public MUSInstanceConfig setIncremental(boolean z) {
        this.mIncremental = z;
        return this;
    }

    public String getDebugIdentity() {
        return this.mDebugIdentity;
    }

    public void setDebugIdentity(String str) {
        this.mDebugIdentity = str;
    }

    public IApmGenerator getApmGenerater() {
        return this.apmGenerater;
    }

    public void setApmGenerater(IApmGenerator iApmGenerator) {
        this.apmGenerater = iApmGenerator;
    }

    public Map<String, Long> getApmStandardMap() {
        return this.apmStandardMap;
    }

    public void setApmStandardMap(Map<String, Long> map) {
        this.apmStandardMap = map;
    }

    public String getBundleUrl() {
        return this.mBundleUrl;
    }

    public void setBundleUrl(String str) {
        this.mBundleUrl = str;
    }

    public boolean getAllowInspectorEdit() {
        return this.allowInspectorEdit;
    }

    public void setAllowInspectorEdit(boolean z) {
        this.allowInspectorEdit = z;
    }

    public enum MUSRenderType {
        MUSRenderTypeUnspecific(0),
        MUSRenderTypePlatform(1),
        MUSRenderTypeUnicorn(2);

        private int value;

        public static void preloadClass() {
        }

        MUSRenderType(int i) {
            this.value = i;
        }

        public int value() {
            return this.value;
        }
    }

    public List<String> getUnicornConfigs() {
        return this.mUnicornConfigs;
    }

    public void addUnicornConfig(String str) {
        this.mUnicornConfigs.add(str);
    }

    public void addUnicornConfig(int i, String str) {
        if (i > this.mUnicornConfigs.size() || i < 0) {
            return;
        }
        this.mUnicornConfigs.add(i, str);
    }

    public void setPlatformViewRenderingMode(PlatformViewMode platformViewMode) {
        this.mUnicornConfigs.add("--platform-view-mode=" + platformViewMode.ordinal());
    }

    public WidgetConfig.MainContext getWidgetMainConfig() {
        return this.mWidgetMainConfig;
    }

    public void setWidgetMainConfig(WidgetConfig.MainContext mainContext) {
        this.mWidgetMainConfig = mainContext;
    }

    public WidgetConfig.AppContext getWidgetAppConfig() {
        return this.mWidgetAppConfig;
    }

    public void setWidgetAppConfig(WidgetConfig.AppContext appContext) {
        this.mWidgetAppConfig = appContext;
    }

    public HashMap<String, String> getEngineParamMap() {
        return this.engineParamMap;
    }

    public void setEngineParamMap(HashMap<String, String> map) {
        this.engineParamMap = map;
    }

    public EmbedConfig getEmbedConfig() {
        return this.mEmbedConfig;
    }

    public void setEmbedConfig(EmbedConfig embedConfig) {
        this.mEmbedConfig = embedConfig;
    }

    public WeexInstanceConfig.WeexEmbedPresentMode getWeexEmbedPresentMode() {
        return this.weexEmbedPresentMode;
    }

    public void setWeexEmbedPresentMode(WeexInstanceConfig.WeexEmbedPresentMode weexEmbedPresentMode) {
        this.weexEmbedPresentMode = weexEmbedPresentMode;
    }

    public static class WidgetConfig {

        public static class MainContext {
            public HashMap<String, String> envOptions;
        }

        public static class AppContext {
            public int contextId;
            public String initJsonData;
            public HashMap<String, String> options;
            public long parentNativePtr = 0;
            public IMUSHandler workHandler;

            public HashMap<String, Object> toMap() {
                HashMap<String, Object> map = new HashMap<>();
                map.put("contextId", Integer.valueOf(this.contextId));
                HashMap<String, String> map2 = this.options;
                if (map2 != null && !map2.isEmpty()) {
                    map.put(WeexContainerFragment.KEY_OPTIONS, this.options);
                }
                if (!TextUtils.isEmpty(this.initJsonData)) {
                    map.put("initJsonData", this.initJsonData);
                }
                return map;
            }
        }
    }
}
