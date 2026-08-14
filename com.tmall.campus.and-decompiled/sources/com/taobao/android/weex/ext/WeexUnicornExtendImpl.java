package com.taobao.android.weex.ext;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.weex.WeexEngineConfig;
import com.taobao.android.weex.WeexErrorType;
import com.taobao.android.weex.WeexExternalEvent;
import com.taobao.android.weex.WeexExternalEventCheckException;
import com.taobao.android.weex.WeexInstance;
import com.taobao.android.weex.WeexInstanceImpl;
import com.taobao.android.weex.WeexInstanceInit;
import com.taobao.android.weex.WeexInstanceInternalMode;
import com.taobao.android.weex.WeexInstanceListener;
import com.taobao.android.weex.WeexRenderType;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.config.WeexUnicornConfig;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.instance.WeexDOMInstance;
import com.taobao.android.weex.util.WeexUrlUtil;
import com.taobao.android.weex_framework.MUSDKInstance;
import com.taobao.android.weex_framework.common.expection.WXExceptionManager;
import com.taobao.android.weex_framework.listeners.IWeexGestureEventListener;
import com.taobao.android.weex_framework.listeners.IWeexReportInfoListener;
import com.taobao.android.weex_framework.listeners.IWeexScrollListener;
import com.taobao.android.weex_framework.listeners.IWeexUiDisplayListener;
import com.taobao.android.weex_framework.listeners.IWeexUnicornListener;
import com.taobao.android.weex_framework.p1469ui.GestureConsumptionTouchListener;
import com.taobao.android.weex_framework.p1469ui.GestureStateListener;
import com.taobao.android.weex_framework.p1469ui.IRenderCompController;
import com.taobao.android.weex_framework.p1469ui.IRenderComponent;
import com.taobao.android.weex_framework.p1469ui.ISplashView;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.MUSViewUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import com.taobao.android.weex_framework.util.WeexConfigUtil;
import com.taobao.android.weex_framework.util.WeexLog;
import com.taobao.android.weex_framework.util.WeexTracing;
import com.taobao.android.weex_framework.util.WeexWatchUtil;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicInteger;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexUnicornExtendImpl implements WeexInstanceUnicornExt, WeexInstanceListener {
    private ArrayList<RunnableEx> mComponentTasks;
    private WeakReference<View> mConsumedView;
    private final ConcurrentHashMap<Integer, WeexInstance> mEmbedInstance;
    private final int mEmbedNodeId;
    private final WeexInstance mEmbedParent;
    private GestureStateListener mGestureStateListener;
    private boolean mHasAttached;
    private boolean mIgnoreWhiteScreenReport;
    private final WeexInstanceImpl mInstance;
    public HashMap<String, String> mPerformanceInfo;
    private int[] mPreRenderSize;
    private final AtomicInteger mSnapShotCallbackId;
    private Map<Integer, WeexInstanceUnicornExt.ISnapshotCallback> mSnapshotCallbackMap;
    private ISplashView mSplashView;

    @NonNull
    private WeexUnicornConfig mUnicornConfig;
    private final ArrayList<String> mUnicornConfigStrings;
    private View mUnicornRenderView;
    private volatile IWeexReportInfoListener mWeexReportInfoListener;
    private IWeexScrollListener mWeexScrollListener;
    private GestureConsumptionTouchListener mGestureConsumptionTouchListener = new GestureConsumptionTouchListener();

    @Nullable
    private IRenderComponent mUnicornRenderComp = null;

    @Nullable
    private IRenderCompController mRenderCompController = null;

    public static void preloadClass() {
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void forceBeginFrame() {
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void offScreenRendering() {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onDestroyed(WeexInstance weexInstance) {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onEngineException(WeexInstance weexInstance, WeexErrorType weexErrorType, String str) {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onExecuteFailed(WeexInstance weexInstance, WeexErrorType weexErrorType, String str) {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onExecuteSuccess(WeexInstance weexInstance) {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onInitFailed(WeexInstance weexInstance, boolean z, WeexErrorType weexErrorType, String str) {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onInitSuccess(WeexInstance weexInstance, boolean z) {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onRenderFailed(WeexInstance weexInstance, boolean z, WeexErrorType weexErrorType, String str) {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onRenderSuccess(WeexInstance weexInstance, boolean z) {
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void onScreenRendering() {
    }

    @Override // com.taobao.android.weex.WeexInstanceListener
    public void onScriptException(WeexInstance weexInstance, WeexErrorType weexErrorType, String str) {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WeexUnicornExtendImpl(WeexInstanceImpl weexInstanceImpl, WeexInstance weexInstance, int i, WeexInstanceConfig weexInstanceConfig) {
        this.mSplashView = null;
        ArrayList<String> arrayList = new ArrayList<>();
        this.mUnicornConfigStrings = arrayList;
        this.mEmbedInstance = new ConcurrentHashMap<>();
        boolean z = false;
        this.mIgnoreWhiteScreenReport = false;
        this.mComponentTasks = null;
        this.mPerformanceInfo = new HashMap<>();
        this.mSnapShotCallbackId = new AtomicInteger();
        this.mSnapshotCallbackMap = new ConcurrentHashMap();
        this.mPreRenderSize = null;
        this.mHasAttached = false;
        this.mInstance = weexInstanceImpl;
        this.mEmbedParent = weexInstance;
        this.mEmbedNodeId = i;
        if (weexInstanceConfig != null && weexInstanceConfig.getUnicornConfig() != null) {
            this.mUnicornConfig = weexInstanceConfig.getUnicornConfig();
        } else {
            this.mUnicornConfig = new WeexUnicornConfig();
        }
        initUnicornConfigsStrings(arrayList, this.mUnicornConfig.getEngineParams(), weexInstanceImpl.getInstanceId() + "");
        arrayList.addAll(weexInstanceImpl.getRenderEngineOptions());
        if (this.mUnicornConfig.isPreLayout()) {
            arrayList.add("--enable-earlier-ready=true");
        }
        this.mSplashView = this.mUnicornConfig.getSplashView();
        try {
            String imageModeWhiteUrlList = WeexConfigUtil.getImageModeWhiteUrlList();
            if (!TextUtils.isEmpty(imageModeWhiteUrlList)) {
                String[] strArrSplit = imageModeWhiteUrlList.split(SymbolExpUtil.SYMBOL_COMMA);
                String bundleUrl = weexInstanceImpl.getBundleUrl();
                if (!TextUtils.isEmpty(bundleUrl)) {
                    for (String str : strArrSplit) {
                        if (bundleUrl.contains(str)) {
                            break;
                        }
                    }
                    z = true;
                    if (this.mUnicornConfig.getRenderMode() == WeexUnicornConfig.RenderMode.image && z) {
                        this.mUnicornConfig.setRenderMode(WeexUnicornConfig.RenderMode.texture);
                    }
                } else {
                    z = true;
                    if (this.mUnicornConfig.getRenderMode() == WeexUnicornConfig.RenderMode.image) {
                        this.mUnicornConfig.setRenderMode(WeexUnicornConfig.RenderMode.texture);
                    }
                }
            }
        } catch (Exception unused) {
        }
        weexInstanceImpl.addInstanceListener(this);
    }

    public static void initUnicornConfigsStrings(@NonNull ArrayList<String> arrayList, @NonNull HashMap<String, String> map, String str) {
        arrayList.addAll(WeexConfigUtil.getRenderEngineOrangeList(null));
        arrayList.add("--instance-id=" + str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add("--" + entry.getKey() + "=" + entry.getValue());
        }
    }

    public List<String> getUnicornConfigs() {
        return this.mUnicornConfigStrings;
    }

    public ISplashView getSplashView() {
        return this.mSplashView;
    }

    private void setSplashView(ISplashView iSplashView) {
        this.mSplashView = iSplashView;
    }

    public View bindRenderComponentInternal(IRenderComponent iRenderComponent) {
        this.mUnicornRenderComp = iRenderComponent;
        iRenderComponent.onAttach(this.mInstance.getContext(), this.mInstance);
        this.mUnicornRenderComp.onActivityCreated();
        if (WeexConfigUtil.enableExtendFont()) {
            Map<String, String> map = WeexEngineConfig.builtinFontMaps;
            if (!map.isEmpty()) {
                this.mUnicornRenderComp.regsiterFonts(new HashMap<>(map));
            }
        }
        int[] iArr = this.mPreRenderSize;
        if (iArr != null) {
            this.mUnicornRenderComp.onPreRendering(iArr[0], iArr[1]);
        }
        this.mUnicornRenderView = this.mUnicornRenderComp.onCreateView();
        WeexWatchUtil.recordInput(this.mInstance.getInstanceId(), "bindView", this.mUnicornRenderView);
        consumeUnicornComponentTask();
        parseUrlForEngine();
        if (!this.mHasAttached && this.mPreRenderSize != null) {
            this.mUnicornRenderComp.onViewDisappear();
        }
        setWeexUnicornListener();
        return this.mUnicornRenderView;
    }

    private void setWeexUnicornListener() {
        String eventLogReportUrls = WeexConfigUtil.getEventLogReportUrls();
        if (TextUtils.isEmpty(eventLogReportUrls) || this.mInstance == null || this.mUnicornRenderComp == null) {
            return;
        }
        String[] strArrSplit = eventLogReportUrls.split(SymbolExpUtil.SYMBOL_COMMA);
        String bundleUrl = this.mInstance.getBundleUrl();
        if (TextUtils.isEmpty(bundleUrl)) {
            return;
        }
        for (String str : strArrSplit) {
            if (bundleUrl.contains(str)) {
                this.mUnicornRenderComp.setWeexUnicornListener(new IWeexUnicornListener() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.1
                    @Override // com.taobao.android.weex_framework.listeners.IWeexUnicornListener
                    public void onWeexLog(String str2) {
                        WeexLog.m78539i(WeexUnicornExtendImpl.this.mInstance.getInstanceId(), "Unicorn", "当前页面:" + WeexUnicornExtendImpl.this.mInstance.getContext() + ",msg:" + str2).done();
                    }
                });
                return;
            }
        }
    }

    private void parseUrlForEngine() {
        if (TextUtils.isEmpty(this.mInstance.getBundleUrl())) {
            return;
        }
        Uri uri = Uri.parse(this.mInstance.getBundleUrl());
        if (uri.isHierarchical() && "true".equals(uri.getQueryParameter("wx_limit_raster_cache"))) {
            setRasterCache();
        }
    }

    private void setRasterCache() {
        if (this.mUnicornRenderComp == null || this.mInstance.getContext() == null) {
            return;
        }
        this.mUnicornRenderComp.invokeMethod("setRasterCacheLimitSize", Float.valueOf(MUSViewUtil.getScreenHeight(this.mInstance.getContext()) * MUSViewUtil.getScreenWidth(this.mInstance.getContext()) * MUSViewUtil.getScreenDensity(this.mInstance.getContext())));
    }

    public boolean isIgnoreWhiteScreenReport() {
        return this.mIgnoreWhiteScreenReport;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void setIgnoreWhiteScreenReport(boolean z) {
        this.mIgnoreWhiteScreenReport = z;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void onPreRendering(int i, int i2) {
        this.mPreRenderSize = new int[]{i, i2};
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null) {
            iRenderComponent.onPreRendering(i, i2);
        }
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void updateViewport() {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null) {
            iRenderComponent.updateViewport();
        }
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void setGestureConsumptionView(View view) {
        if (view == null) {
            return;
        }
        WeakReference<View> weakReference = new WeakReference<>(view);
        this.mConsumedView = weakReference;
        this.mGestureConsumptionTouchListener.setGestureConsumptionView(weakReference);
        if (this.mUnicornRenderComp == null || this.mInstance.getRootView() == null) {
            return;
        }
        this.mUnicornRenderComp.setEventConsumptionMode(true, this.mGestureConsumptionTouchListener, null);
        this.mInstance.getRootView().setOnTouchListener(this.mGestureConsumptionTouchListener);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void setWeexScrollListener(IWeexScrollListener iWeexScrollListener) {
        this.mWeexScrollListener = iWeexScrollListener;
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.2
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexUnicornExtendImpl.this.setEngineOnOverScrollListener();
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void setGestureStateListener(GestureStateListener gestureStateListener) {
        this.mGestureStateListener = gestureStateListener;
        if (this.mGestureConsumptionTouchListener == null) {
            this.mGestureConsumptionTouchListener = new GestureConsumptionTouchListener();
        }
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.3
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexUnicornExtendImpl.this.mGestureConsumptionTouchListener.setGestureStateListener(WeexUnicornExtendImpl.this.mGestureStateListener);
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp != null) {
                    WeexUnicornExtendImpl.this.mUnicornRenderComp.setEventConsumptionMode(true, WeexUnicornExtendImpl.this.mGestureConsumptionTouchListener, null);
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void setGestureEventListener(final IWeexGestureEventListener iWeexGestureEventListener) {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.4
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                WeexUnicornExtendImpl.this.mUnicornRenderComp.setEventConsumptionMode(true, null, new IRenderComponent.GestureEventListener() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.4.1
                    @Override // com.taobao.android.weex_framework.ui.IRenderComponent.GestureEventListener
                    public void gestureResult(boolean z, String str) {
                        HashMap map = new HashMap();
                        map.put("state", Boolean.valueOf(z));
                        map.put("acceptGestureType", str);
                        iWeexGestureEventListener.onGestureEvent(map);
                    }
                });
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void setScrollEnabled(final boolean z) {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.5
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp != null) {
                    WeexUnicornExtendImpl.this.mUnicornRenderComp.invokeMethod("scrollable.enableScroll", Boolean.valueOf(z));
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void scrollToDecelerate(final int i) {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.6
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp != null) {
                    HashMap map = new HashMap();
                    map.put("velocity", Integer.valueOf(i));
                    map.put("velocityX", Integer.valueOf(i));
                    map.put("velocityY", Integer.valueOf(i));
                    WeexUnicornExtendImpl.this.mUnicornRenderComp.invokeMethod("scrollable.goBallistic", map);
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public View getRenderView() {
        View view = this.mUnicornRenderView;
        if (view instanceof ViewGroup) {
            return ((ViewGroup) view).getChildAt(0);
        }
        return null;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void registerReportInfoListener(IWeexReportInfoListener iWeexReportInfoListener) {
        this.mWeexReportInfoListener = iWeexReportInfoListener;
    }

    public WeexInstance createEmbedInstance(Context context, String str, int i, float f, float f2) {
        int iIncrementAndGet = MUSDKInstance.INSTANCE_ID_COUNTER.incrementAndGet();
        WeexLog.m78539i(iIncrementAndGet, "Page", "CreateInstanceInPlatform").done();
        long jUptimeMillis = SystemClock.uptimeMillis();
        WeexTracing.begin("WeexCreateEmbed");
        Pair<String, String> url = WeexUrlUtil.parseUrl(str);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("width", (Object) Float.valueOf(f));
        jSONObject2.put("height", (Object) Float.valueOf(f2));
        jSONObject.put("render_param", (Object) jSONObject2);
        WeexInstanceInit weexInstanceInit = new WeexInstanceInit(iIncrementAndGet, jUptimeMillis, context, (String) url.first, (String) url.second, WeexInstanceInternalMode.DOM, WeexRenderType.UNICORN);
        weexInstanceInit.embedParent = this.mInstance;
        weexInstanceInit.nodeId = i;
        weexInstanceInit.option = jSONObject;
        WeexDOMInstance weexDOMInstanceCreateEmbed = WeexDOMInstance.createEmbed(weexInstanceInit);
        this.mEmbedInstance.put(Integer.valueOf(i), weexDOMInstanceCreateEmbed);
        WeexTracing.end("WeexCreateEmbed");
        return weexDOMInstanceCreateEmbed;
    }

    public WeexInstance createEmbedInstanceAsync(Context context, String str, int i, float f, float f2) {
        int iIncrementAndGet = MUSDKInstance.INSTANCE_ID_COUNTER.incrementAndGet();
        WeexLog.m78539i(iIncrementAndGet, "Page", "CreateInstanceInPlatform").done();
        long jUptimeMillis = SystemClock.uptimeMillis();
        WeexTracing.begin("WeexCreateEmbedAsync");
        Pair<String, String> url = WeexUrlUtil.parseUrl(str);
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("width", (Object) Float.valueOf(f));
        jSONObject2.put("height", (Object) Float.valueOf(f2));
        jSONObject.put("render_param", (Object) jSONObject2);
        WeexInstanceInit weexInstanceInit = new WeexInstanceInit(iIncrementAndGet, jUptimeMillis, context, (String) url.first, (String) url.second, WeexInstanceInternalMode.DOM, WeexRenderType.UNICORN);
        weexInstanceInit.embedParent = this.mInstance;
        weexInstanceInit.nodeId = i;
        weexInstanceInit.option = jSONObject;
        weexInstanceInit.isAsyncCreate = true;
        WeexDOMInstance weexDOMInstanceCreateEmbed = WeexDOMInstance.createEmbed(weexInstanceInit);
        this.mEmbedInstance.put(Integer.valueOf(i), weexDOMInstanceCreateEmbed);
        WeexTracing.end("WeexCreateEmbedAsync");
        return weexDOMInstanceCreateEmbed;
    }

    public WeexInstance getEmbedInstance(int i) {
        return this.mEmbedInstance.get(Integer.valueOf(i));
    }

    public void removeEmbedInstance(int i) {
        this.mEmbedInstance.remove(Integer.valueOf(i));
    }

    public void setWidgetInstance(int i, WeexInstance weexInstance) {
        this.mEmbedInstance.put(Integer.valueOf(i), weexInstance);
    }

    public Map<Integer, WeexInstance> getEmbedInstances() {
        return this.mEmbedInstance;
    }

    public boolean isEmbedChild() {
        return this.mEmbedParent != null;
    }

    public WeexInstance getEmbedParent() {
        return this.mEmbedParent;
    }

    public void onDestroy() {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent == null) {
            return;
        }
        iRenderComponent.onDestroyView();
        this.mUnicornRenderComp.onDetach();
    }

    public void bindRenderCompController(IRenderCompController iRenderCompController) {
        this.mRenderCompController = iRenderCompController;
    }

    public void ensureDelayedRenderComponent() {
        IRenderCompController iRenderCompController;
        WeexTracing.begin("ensureDelayedRenderComponent");
        if (this.mUnicornRenderComp == null && (iRenderCompController = this.mRenderCompController) != null) {
            iRenderCompController.createDelayedRenderComponent(this.mInstance);
            this.mRenderCompController = null;
        }
        WeexTracing.end("ensureDelayedRenderComponent");
    }

    public void bindRenderComponent(IRenderComponent iRenderComponent) {
        WeexTracing.begin("bindRenderComponent");
        ((ViewGroup) this.mInstance.getRootView()).addView(bindRenderComponentInternal(iRenderComponent), -1, -1);
        WeexTracing.end("bindRenderComponent");
    }

    private Map<String, String> getPlatformViewWhiteScreen(int i) {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null) {
            return iRenderComponent.checkPlatformViewWhiteScreen(i);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setEngineOnOverScrollListener() {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent == null || this.mWeexScrollListener == null) {
            return;
        }
        iRenderComponent.setOnOverscrollListener(new IRenderComponent.OverscrollListener() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.7
            @Override // com.taobao.android.weex_framework.ui.IRenderComponent.OverscrollListener
            public void onOverscroll(double d, double d2, String str, org.json.JSONObject jSONObject) {
                if (WeexUnicornExtendImpl.this.mWeexScrollListener != null) {
                    HashMap map = new HashMap();
                    map.put("pixels", Double.valueOf(d));
                    map.put("velocity", Double.valueOf(d2));
                    map.put("contentOffset", jSONObject);
                    map.put("axis", str);
                    WeexUnicornExtendImpl.this.mWeexScrollListener.onOverScrolling(map);
                }
            }
        });
    }

    public void reportUnicornScreenInfo(WeexApmExtendImpl weexApmExtendImpl, HashMap<String, String> map, String str) {
        reportScreenInfoInternal(map, weexApmExtendImpl, str);
    }

    private void reportScreenInfoInternal(HashMap<String, String> map, final WeexApmExtendImpl weexApmExtendImpl, final String str) {
        Long lValueOf;
        if (this.mUnicornRenderComp == null) {
            return;
        }
        final String str2 = map.get("area_coverage");
        final String str3 = map.get("end_time_stamp");
        final String str4 = map.get("end_time_stamp_opt");
        final String str5 = map.get("raster_end_time_stamp_opt");
        if (TextUtils.isEmpty(str2)) {
            lValueOf = null;
        } else {
            try {
                lValueOf = Long.valueOf(str2);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                lValueOf = null;
            }
        }
        final Long l = lValueOf;
        double dUptimeMillis = SystemClock.uptimeMillis();
        final String screenshotPixelCheckInfo = this.mUnicornRenderComp.getScreenshotPixelCheckInfo();
        if (SystemClock.uptimeMillis() - dUptimeMillis > 3000.0d) {
            WeexPlatformCommonBridge.reportException(false, this.mInstance.getInstanceId(), WeexErrorType.WEEX_FRAMEWORK.errCode, "GET_SCREEN_PIXEL_TIMEOUT", "java getScreenshotPixelCheckInfo() over 3s");
        }
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.8
            @Override // java.lang.Runnable
            public void run() {
                Pair pairReportScreenshotInfo = WeexUnicornExtendImpl.this.reportScreenshotInfo(weexApmExtendImpl, screenshotPixelCheckInfo, l, str);
                Double d = (Double) pairReportScreenshotInfo.first;
                double dDoubleValue = d.doubleValue();
                boolean zBooleanValue = ((Boolean) pairReportScreenshotInfo.second).booleanValue();
                String rawStringByKey = WeexConfigUtil.getRawStringByKey("enable_weex_scene_white_screen");
                boolean z = TextUtils.isEmpty(rawStringByKey) || "true".equals(rawStringByKey);
                if (zBooleanValue && z) {
                    WeexUnicornExtendImpl.this.sendWeexSceneWhiteScreenInfo(dDoubleValue, str);
                }
                if (WeexUnicornExtendImpl.this.mWeexReportInfoListener != null) {
                    HashMap map2 = new HashMap();
                    map2.put(WMInstanceApm.KEY_PAGE_STAGES_AREA_COVERAGE, str2);
                    map2.put(WMInstanceApm.KEY_PAGE_STAGES_INTERACTION, str3);
                    map2.put(WMInstanceApm.KEY_PAGE_STAGES_INTERACTION_OPT, str4);
                    map2.put(WMInstanceApm.KEY_PAGE_STAGES_RASTER_INTERACTION_OPT, str5);
                    map2.put(WMInstanceApm.KEY_PAGE_STAGES_SAME_PIXEL_MAX_COUNT, d);
                    WeexUnicornExtendImpl.this.mWeexReportInfoListener.reportInfo(map2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendWeexSceneWhiteScreenInfo(double d, String str) {
        Context context = this.mInstance.getContext();
        if (context == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setAction("com.taobao.android.abnormal.action.weex.white");
        intent.putExtra("accountFor", d);
        intent.putExtra("bundleUrl", str);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Pair<Double, Boolean> reportScreenshotInfo(WeexApmExtendImpl weexApmExtendImpl, String str, Long l, String str2) {
        boolean z;
        JSONObject object;
        String string;
        String str3;
        double d;
        double d2;
        boolean z2;
        String str4;
        double d3;
        JSONArray jSONArray;
        boolean z3;
        int instanceId = this.mInstance.getInstanceId();
        double d4 = 0.0d;
        if (!TextUtils.isEmpty(str)) {
            try {
                object = JSON.parseObject(str);
                double dDoubleValue = object.getDouble("account_for").doubleValue();
                string = object.getString("pic_cull_rect");
                JSONArray jSONArray2 = object.getJSONArray("platform_view_rects");
                double dDoubleValue2 = object.getDouble("frame_size").doubleValue();
                String str5 = "";
                if (dDoubleValue2 > 0.0d) {
                    if (jSONArray2 != null) {
                        d3 = 0.0d;
                        d2 = 0.0d;
                        String str6 = "";
                        int i = 0;
                        while (i < jSONArray2.size()) {
                            try {
                                JSONObject jSONObject = jSONArray2.getJSONObject(i);
                                int iIntValue = jSONObject.getInteger("view_id").intValue();
                                Map<String, String> platformViewWhiteScreen = getPlatformViewWhiteScreen(iIntValue);
                                if (platformViewWhiteScreen != null) {
                                    z3 = Boolean.parseBoolean(platformViewWhiteScreen.get("isWhiteScreen"));
                                    jSONArray = jSONArray2;
                                    str6 = str6 + iIntValue + "_" + platformViewWhiteScreen.get("message") + SymbolExpUtil.SYMBOL_COMMA;
                                } else {
                                    jSONArray = jSONArray2;
                                    z3 = false;
                                }
                                double dDoubleValue3 = jSONObject.getDouble("area").doubleValue();
                                d2 += z3 ? dDoubleValue3 / dDoubleValue2 : 0.0d;
                                d3 += dDoubleValue3;
                                i++;
                                jSONArray2 = jSONArray;
                            } catch (Throwable th) {
                                th = th;
                                z = false;
                                d4 = 0.0d;
                                th.printStackTrace();
                                z2 = z;
                                return new Pair<>(Double.valueOf(d4), Boolean.valueOf(z2));
                            }
                        }
                        str5 = str6;
                    } else {
                        d3 = 0.0d;
                        d2 = 0.0d;
                    }
                    d4 = (((dDoubleValue2 - d3) * dDoubleValue) / dDoubleValue2) + (d2 * 100.0d);
                    str3 = str5;
                    d = 0.0d;
                } else {
                    str3 = "";
                    d4 = 0.0d;
                    d = 0.0d;
                    d2 = 0.0d;
                }
                if (d4 > d) {
                    try {
                        weexApmExtendImpl.getApm().addStageNew(WMInstanceApm.KEY_PAGE_STAGES_SAME_PIXEL_MAX_COUNT, Double.valueOf(d4).longValue());
                        WeexLog.m78541v(instanceId, "Page", "samePixelMaxCount").append("screenshotAccountFor", Double.valueOf(d4)).done();
                    } catch (Throwable th2) {
                        th = th2;
                        z = false;
                        th.printStackTrace();
                        z2 = z;
                        return new Pair<>(Double.valueOf(d4), Boolean.valueOf(z2));
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (d4 >= WeexConfigUtil.getFirstScreenSamePixelsMaxCountThreshold(str2) && !this.mIgnoreWhiteScreenReport) {
                if (l != null) {
                    if (l.longValue() == -1) {
                        str4 = "001";
                    } else {
                        str4 = (l.longValue() < 0 || l.longValue() > 10) ? null : "000";
                    }
                    if (str4 != null) {
                        WeexPlatformCommonBridge.reportExceptionInnerInfo(this.mInstance.getInstanceId(), WeexErrorType.AREA_COVERAGE.errCode, "AREA_COVERAGE_" + str4, "area coverage:" + l);
                    }
                }
                double d5 = d2 * 100.0d;
                if (d5 > d4 - d5) {
                    WeexPlatformCommonBridge.reportExceptionInnerInfo(this.mInstance.getInstanceId(), WeexErrorType.WHITE_SCREEN_PLATFORM_VIEW.errCode, "WHITE_SCREEN_PLATFORM_VIEW_000", str3);
                }
                if (object.getBooleanValue("empty_root_layer_paint_bounds")) {
                    WeexPlatformCommonBridge.reportExceptionInnerInfo(this.mInstance.getInstanceId(), WeexErrorType.UNICORN.errCode, "EMPTY_ROOT_LAYER_PAINT_BOUNDS_000", "root layer paint bounds was empty");
                }
                if (object.getLongValue("duration") >= 5000.0d) {
                    WeexPlatformCommonBridge.reportException(false, this.mInstance.getInstanceId(), WeexErrorType.WHITE_SCREEN_GE_5S.errCode, "WHITE_DEFAULT", "white screen pixel check\n account for:" + d4 + "  pic cull rect:" + string);
                }
                z = false;
                try {
                    WeexPlatformCommonBridge.reportException(false, this.mInstance.getInstanceId(), WeexErrorType.WHITE_SCREEN.errCode, "WHITE_DEFAULT", "white screen pixel check\n account for:" + d4 + "  pic cull rect:" + string);
                    z2 = true;
                } catch (Throwable th4) {
                    th = th4;
                    th.printStackTrace();
                    z2 = z;
                }
                return new Pair<>(Double.valueOf(d4), Boolean.valueOf(z2));
            }
        }
        z = false;
        z2 = z;
        return new Pair<>(Double.valueOf(d4), Boolean.valueOf(z2));
    }

    private void postUnicornComponentConsumeTask(RunnableEx runnableEx) {
        if (this.mUnicornRenderComp != null) {
            runnableEx.run();
            return;
        }
        if (this.mComponentTasks == null) {
            this.mComponentTasks = new ArrayList<>();
        }
        this.mComponentTasks.add(runnableEx);
    }

    private void consumeUnicornComponentTask() {
        ArrayList<RunnableEx> arrayList = this.mComponentTasks;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Iterator<RunnableEx> it = this.mComponentTasks.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.mComponentTasks = null;
    }

    public void onActivityStart() {
        WeexLog.m78539i(this.mInstance.getInstanceId(), "Page", "onActivityStart").done();
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.9
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp == null) {
                    return;
                }
                WeexUnicornExtendImpl.this.mUnicornRenderComp.onViewAppear();
                WeexUnicornExtendImpl.this.mUnicornRenderComp.onStart();
                WeexUnicornExtendImpl.this.recoverImageCache();
            }
        });
    }

    public void onActivityResume() {
        WeexLog.m78539i(this.mInstance.getInstanceId(), "Page", "onActivityResume").done();
        WeexValue weexValue = this.mInstance.getInstanceInfo().get("js_version_info");
        WXExceptionManager.setCrashInfo(this.mInstance.getBundleUrl(), weexValue == null ? "" : weexValue.toStringValue(), "true");
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.10
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp == null) {
                    return;
                }
                WeexUnicornExtendImpl.this.mUnicornRenderComp.onResume();
            }
        });
    }

    public void onActivityPause() {
        WeexLog.m78539i(this.mInstance.getInstanceId(), "Page", "onActivityPause").done();
        WXExceptionManager.setCrashInfo("", "", "");
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.11
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp == null) {
                    return;
                }
                WeexUnicornExtendImpl.this.mUnicornRenderComp.onPause();
            }
        });
    }

    public void onActivityStop() {
        WeexLog.m78539i(this.mInstance.getInstanceId(), "Page", "onActivityStop").done();
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.12
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp == null) {
                    return;
                }
                WeexUnicornExtendImpl.this.mUnicornRenderComp.onStop();
                WeexUnicornExtendImpl.this.clearImageCache();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearImageCache() {
        IRenderComponent iRenderComponent;
        if (Process.is64Bit() || (iRenderComponent = this.mUnicornRenderComp) == null) {
            return;
        }
        iRenderComponent.clearImageCache();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void recoverImageCache() {
        IRenderComponent iRenderComponent;
        if (Process.is64Bit() || (iRenderComponent = this.mUnicornRenderComp) == null) {
            return;
        }
        iRenderComponent.recoverImages();
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public IRenderComponent getUnicornRenderComp() {
        return this.mUnicornRenderComp;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public HashMap<String, String> getFirstScreenInfo() {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null) {
            return iRenderComponent.getFirstScreenInfo(this.mInstance.getInstanceId());
        }
        return null;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public Future<JSONObject> getFirstScreenInfoAsync() {
        final JSONObject jSONObject = new JSONObject();
        final FutureTask futureTask = new FutureTask(new Callable<JSONObject>() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.13
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public JSONObject call() throws Exception {
                return jSONObject;
            }
        });
        this.mInstance.getEngineInfoAsync(0, new WeexInstanceImpl.EngineInfoCallback() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.14
            @Override // com.taobao.android.weex.WeexInstanceImpl.EngineInfoCallback
            public void onInfo(WeexValue weexValue) {
                if (weexValue.isObject()) {
                    jSONObject.putAll(weexValue.getObject());
                }
                WeexLog.m78539i(WeexUnicornExtendImpl.this.mInstance.getInstanceId(), "GetEngineInfoAsync", "ret").append(ApiConstants.ApiField.INFO, jSONObject).done();
                futureTask.run();
            }
        });
        return futureTask;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void refreshPixelCheckTime() {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null) {
            iRenderComponent.refreshPixelCheckTime();
        }
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void stopPixelCheck() {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null) {
            iRenderComponent.stopPixelCheck();
        }
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public HashMap<String, String> getPerformanceInfo() {
        HashMap<String, String> performanceInfo;
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null && (performanceInfo = iRenderComponent.getPerformanceInfo(this.mInstance.getInstanceId())) != null) {
            this.mPerformanceInfo.putAll(performanceInfo);
        }
        return this.mPerformanceInfo;
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void dispatchExternalEvent(@NonNull WeexExternalEvent weexExternalEvent) throws WeexExternalEventCheckException {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null) {
            iRenderComponent.dispatchExternalEvent(weexExternalEvent);
        }
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void updateScreenSize(float f, float f2) {
        IRenderComponent iRenderComponent = this.mUnicornRenderComp;
        if (iRenderComponent != null) {
            iRenderComponent.updateScreenSize(f, f2);
        }
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void addOnFirstFrameRenderedListener(final IWeexUiDisplayListener iWeexUiDisplayListener) {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.15
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp != null) {
                    WeexUnicornExtendImpl.this.mUnicornRenderComp.addOnFirstFrameRenderedListener(iWeexUiDisplayListener);
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void removeOnFirstFrameRenderedListener(@NonNull final IWeexUiDisplayListener iWeexUiDisplayListener) {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.16
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp != null) {
                    WeexUnicornExtendImpl.this.mUnicornRenderComp.removeOnFirstFrameRenderedListener(iWeexUiDisplayListener);
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void clearEngineCache() {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.17
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp != null) {
                    WeexUnicornExtendImpl.this.mUnicornRenderComp.clearEngineCache();
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void recoverEngineCache() {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.18
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp != null) {
                    WeexUnicornExtendImpl.this.mUnicornRenderComp.recoverEngineCache();
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void showRecoverSurface() {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.19
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                if (WeexUnicornExtendImpl.this.mUnicornRenderComp != null) {
                    WeexUnicornExtendImpl.this.mUnicornRenderComp.showRecoverSurface();
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void forcePreRender(final WeexInstanceUnicornExt.IPreRenderCallback iPreRenderCallback) {
        postUnicornComponentConsumeTask(new RunnableEx() { // from class: com.taobao.android.weex.ext.WeexUnicornExtendImpl.20
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                int iForcePreRender = WeexUnicornExtendImpl.this.mUnicornRenderComp != null ? WeexUnicornExtendImpl.this.mUnicornRenderComp.forcePreRender() : -1;
                WeexInstanceUnicornExt.IPreRenderCallback iPreRenderCallback2 = iPreRenderCallback;
                if (iPreRenderCallback2 != null) {
                    iPreRenderCallback2.preRenderResult(iForcePreRender);
                }
            }
        });
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceUnicornExt
    public void getSnapshotById(String str, Map<String, Object> map, WeexInstanceUnicornExt.ISnapshotCallback iSnapshotCallback) {
        int iIncrementAndGet = this.mSnapShotCallbackId.incrementAndGet();
        this.mSnapshotCallbackMap.put(Integer.valueOf(iIncrementAndGet), iSnapshotCallback);
        this.mInstance.getSnapshot(str, iIncrementAndGet, map != null && "true".equals(map.get("isLongScreenShot")));
    }

    public void callSnapshot(Bitmap bitmap, int i, int i2, int i3, double d, double d2, double d3, double d4) {
        if (this.mSnapshotCallbackMap.get(Integer.valueOf(i)) != null) {
            this.mSnapshotCallbackMap.get(Integer.valueOf(i)).onSnapshot(bitmap, i2, i3, d, d2, d3, d4);
            this.mSnapshotCallbackMap.remove(Integer.valueOf(i));
        }
    }

    public void onViewAppear() {
        if (this.mUnicornRenderComp != null) {
            WeexLog.m78539i(this.mInstance.getInstanceId(), "Page", "onViewAppear").done();
            this.mUnicornRenderComp.onViewAppear();
        }
    }

    public void onViewDisappear() {
        if (this.mUnicornRenderComp != null) {
            WeexLog.m78539i(this.mInstance.getInstanceId(), "Page", "onViewDisappear").done();
            this.mUnicornRenderComp.onViewDisappear();
        }
    }

    public void trackCrashBundleUrl() {
        String bundleUrl = this.mInstance.getBundleUrl();
        WeexValue weexValue = this.mInstance.getInstanceInfo().get("js_version_info");
        WXExceptionManager.setCrashInfo(bundleUrl, weexValue == null ? "" : weexValue.toStringValue(), "true");
    }

    public void onRootAttachToWindow() {
        IRenderComponent iRenderComponent;
        if (this.mPreRenderSize != null && (iRenderComponent = this.mUnicornRenderComp) != null) {
            iRenderComponent.onViewAppear();
            this.mPreRenderSize = null;
        }
        this.mHasAttached = true;
    }
}
