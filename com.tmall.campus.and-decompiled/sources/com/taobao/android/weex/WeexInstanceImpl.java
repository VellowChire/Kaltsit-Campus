package com.taobao.android.weex;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.annotation.AnyThread;
import androidx.annotation.Keep;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.WorkerThread;
import com.alibaba.fastjson.JSONObject;
import com.beizi.fusion.asnp.adn.p237ad.model.impl.resp.ad3.p242ad.nativ.NativeModel;
import com.taobao.android.nav.Nav;
import com.taobao.android.weex.bridge.WeexPlatformCommonBridge;
import com.taobao.android.weex.bridge.WeexPlatformInstanceBridge;
import com.taobao.android.weex.config.WeexApmCustomData;
import com.taobao.android.weex.config.WeexDarkMode;
import com.taobao.android.weex.config.WeexInstanceConfig;
import com.taobao.android.weex.ext.WeexApmExtendImpl;
import com.taobao.android.weex.ext.WeexInstanceApmExt;
import com.taobao.android.weex.ext.WeexInstanceLegacyExt;
import com.taobao.android.weex.ext.WeexInstanceUnicornExt;
import com.taobao.android.weex.mega.MegaModule;
import com.taobao.android.weex.module.WeexInnerModule;
import com.taobao.android.weex.module.WeexInnerModuleFactory;
import com.taobao.android.weex.module.WeexInvokable;
import com.taobao.android.weex.module.WeexModuleFactory;
import com.taobao.android.weex.module.WeexModuleInterfaceImpl;
import com.taobao.android.weex.module.WeexModuleManager;
import com.taobao.android.weex.module.WeexSimpleModuleFactory;
import com.taobao.android.weex.musadapter.MUSDKAdapterInstance;
import com.taobao.android.weex.util.WeexInstanceChecker;
import com.taobao.android.weex.util.WeexUrlUtil;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex.west.WeexRecordManager;
import com.taobao.android.weex_ability.modules.WeexMegaBridgeModule;
import com.taobao.android.weex_framework.MUSDKManager;
import com.taobao.android.weex_framework.MUSEnvironment;
import com.taobao.android.weex_framework.adapter.IMUSWeexWatchAdapter;
import com.taobao.android.weex_framework.bridge.MUSThreadStrategy;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.devtool.TagDrawable;
import com.taobao.android.weex_framework.module.MUSModule;
import com.taobao.android.weex_framework.module.MUSModuleManager;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.performance.WMInstanceApm;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSSizeUtil;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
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
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
@Keep
@RestrictTo({RestrictTo.Scope.LIBRARY})
public abstract class WeexInstanceImpl implements WeexInstance, WeexInstanceLegacyExt {
    private static Map<Integer, WeakReference<WeexInstanceImpl>> id2InstanceRef = new ConcurrentHashMap();
    private static final AtomicInteger sEngineInfoCallbackId = new AtomicInteger();
    private static Map<Integer, EngineInfoCallback> sEngineInfoCallbacks = new ConcurrentHashMap();
    protected MUSDKAdapterInstance mAdapterMUSInstance;
    protected final WeexApmExtendImpl mApmExtend;
    private BroadcastReceiver mBroadcastDarkModeReceiver;
    private String mBundleUrl;
    private String mBusinessId;
    private Context mContext;
    private final long mCreateStartUpTime;
    private Throwable mException;
    private Handler mHandler;

    @NonNull
    private final WeexInstanceConfig mInstanceConfig;
    private final int mInstanceID;
    private final boolean mIsAsyncCreate;
    private int mLastInnerHeight;
    private int mLastInnerWidth;
    private int mLastScreenHeight;
    private int mLastScreenWidth;
    private final WeexInstanceInternalMode mMode;
    protected final long mNativePtr;
    private View.OnLayoutChangeListener mOnLayoutChangeListener;
    private String mOriginUrl;
    protected WeexRecordManager mRecordManager;
    private final WeexRenderType mRenderType;

    @Nullable
    private View mRootView;
    private String mSimplifyUrl;
    private final List<WeexInstanceListener> mWeexInstanceListeners = new ArrayList();
    private final Map<String, WeexValue> mInstanceEnv = new ConcurrentHashMap();
    private volatile boolean mDestroyed = false;
    protected boolean mInitDoneSuccess = false;
    protected boolean mRenderDoneSuccess = false;
    private final Map<String, Object> mExtraObject = new ConcurrentHashMap();
    private final Map<String, Pair<WeexModule, WeexModuleFactory>> mWeexModules = new HashMap();
    private final ArrayList<Runnable> mGoBackEventCallbacks = new ArrayList<>();
    private MegaModule mMegaModule = null;
    private boolean mRootViewAdded = false;
    private final ConcurrentMap<String, WeexModuleFactory> mModuleFactoryMap = new ConcurrentHashMap();
    private final WeexModuleInterface mWeexModuleInterface = new WeexModuleInterfaceImpl(this);
    private WeexInstanceStatus mMainThreadStatus = WeexInstanceStatus.NOT_INITED;
    private final ConcurrentHashMap<String, WeexValue> mInstanceInfo = new ConcurrentHashMap<>();
    private long mSDKInitTime = 0;
    private boolean mBackground = false;

    public interface EngineInfoCallback {
        void onInfo(WeexValue weexValue);
    }

    private boolean executeInstruction(String str) {
        return false;
    }

    private void recordViewFrame() {
    }

    public void reportUnicornScreenInfo(@Nullable JSONObject jSONObject) {
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void setWeexApmCustomData(WeexApmCustomData weexApmCustomData) {
    }

    @Nullable
    @AnyThread
    public static WeexInstanceImpl queryInstance(int i) {
        WeakReference<WeexInstanceImpl> weakReference = id2InstanceRef.get(Integer.valueOf(i));
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public WeexInstanceImpl(@NonNull WeexInstanceInit weexInstanceInit) {
        int i = weexInstanceInit.instanceId;
        this.mInstanceID = i;
        WeexInstanceConfig weexInstanceConfig = weexInstanceInit.config;
        if (weexInstanceConfig == null) {
            WeexInstanceConfig weexInstanceConfig2 = new WeexInstanceConfig();
            this.mInstanceConfig = weexInstanceConfig2;
            weexInstanceInit.config = weexInstanceConfig2;
        } else {
            this.mInstanceConfig = weexInstanceConfig;
        }
        InitBeforeInstanceCreate(weexInstanceInit, weexInstanceInit.context);
        boolean z = weexInstanceInit.isAsyncCreate;
        this.mIsAsyncCreate = z;
        weexInstanceInit.option = createInitOptions(weexInstanceInit.context, weexInstanceInit.option, weexInstanceInit.config, z);
        WeexInstanceImpl weexInstanceImpl = weexInstanceInit.parent;
        if (weexInstanceImpl != null && weexInstanceImpl.isDestroyed()) {
            throw new IllegalStateException("Create Instance when parent isDestroyed()");
        }
        WeexInstanceImpl weexInstanceImpl2 = weexInstanceInit.embedParent;
        if (weexInstanceImpl2 != null && weexInstanceImpl2.isDestroyed()) {
            throw new IllegalStateException("Create Instance when embedParent isDestroyed()");
        }
        WeexInstanceInternalMode weexInstanceInternalMode = weexInstanceInit.mode;
        this.mMode = weexInstanceInternalMode;
        this.mRenderType = weexInstanceInit.renderType;
        String str = weexInstanceInit.bundleUrl;
        this.mBundleUrl = str;
        this.mContext = weexInstanceInit.context;
        this.mCreateStartUpTime = weexInstanceInit.createStartUpTime;
        checkUrl(str, "createInstanceBundleUrl");
        WeexTracing.begin("CreateCInstance");
        if (weexInstanceInit.parent != null) {
            WeexUtils.ASSERT(!z);
            String str2 = weexInstanceInit.bundleUrl;
            String str3 = weexInstanceInit.scriptUrl;
            int iOrdinal = weexInstanceInternalMode.ordinal();
            long j = weexInstanceInit.parent.mNativePtr;
            WeexValueImpl weexValueImplOfJSON = WeexValueImpl.ofJSON(weexInstanceInit.option);
            WeexInstanceImpl weexInstanceImpl3 = weexInstanceInit.embedParent;
            this.mNativePtr = WeexPlatformInstanceBridge.createInstanceChild(this, str2, str3, iOrdinal, j, weexValueImplOfJSON, weexInstanceImpl3 == null ? 0L : weexInstanceImpl3.mNativePtr, weexInstanceInit.nodeId);
        } else {
            WeexInstanceImpl weexInstanceImpl4 = weexInstanceInit.embedParent;
            if (weexInstanceImpl4 != null) {
                this.mNativePtr = WeexPlatformInstanceBridge.createInstanceEmbed(this, weexInstanceInit.bundleUrl, weexInstanceInit.scriptUrl, weexInstanceImpl4.mNativePtr, weexInstanceInit.nodeId, WeexValueImpl.ofJSON(weexInstanceInit.option));
            } else {
                this.mNativePtr = WeexPlatformInstanceBridge.createInstance(this, weexInstanceInit.bundleUrl, weexInstanceInit.scriptUrl, weexInstanceInit.mode.ordinal(), weexInstanceInit.renderType.getCppIndex(), WeexValueImpl.ofJSON(weexInstanceInit.option));
            }
        }
        WeexTracing.end("CreateCInstance");
        WeexInstanceChecker.getInstance().onInstanceCreated(this, z);
        id2InstanceRef.put(Integer.valueOf(i), new WeakReference<>(this));
        this.mApmExtend = new WeexApmExtendImpl(this);
        if (WeexConfigUtil.enableSwitchPrintThrowable() && WeexLoader.getSPEnablePrintThrowable()) {
            this.mException = new Exception().fillInStackTrace();
        }
        registerDarkModeReceiver();
    }

    private void registerDarkModeReceiver() {
        if (WeexEngineConfig.isOpenDarkMode()) {
            this.mBroadcastDarkModeReceiver = new BroadcastReceiver() { // from class: com.taobao.android.weex.WeexInstanceImpl.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    int intExtra;
                    if (intent == null || (intExtra = intent.getIntExtra(WeexEngineImpl.KEY_DARK_MODE_EXTRA, -1)) == -1) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(NativeModel.JSON_KEY_SCHEME, (Object) (intExtra == 1 ? "dark" : AtomString.ATOM_EXT_light));
                    WeexPlatformInstanceBridge.updateEnvironments(WeexInstanceImpl.this.mNativePtr, WeexEventTarget.DOCUMENT_TARGET.ordinal(), WeexFactory.value().ofObject(jSONObject), 2);
                }
            };
            getContext().getApplicationContext().registerReceiver(this.mBroadcastDarkModeReceiver, new IntentFilter(WeexEngineImpl.KEY_DARK_MODE_ACTION));
        }
    }

    private void checkUrl(String str, String str2) {
        try {
            Uri uri = Uri.parse(str);
            if (WeexConfigUtil.enableSwitchPrintThrowable() && uri != null && uri.isHierarchical()) {
                this.mSimplifyUrl = uri.buildUpon().clearQuery().build().toString();
            }
        } catch (Exception e) {
            MUSLog.m78526e("InvalidUrl", "type: " + str2, e);
        }
    }

    public void initAfterCreate() {
        WeexUtils.ASSERT(getAdapterMUSInstance() != null);
        WeexPlatformInstanceBridge.initAfterCreate(this.mNativePtr, this);
    }

    public static void postInstanceCreate(WeexInstanceImpl weexInstanceImpl, MUSDKAdapterInstance mUSDKAdapterInstance) {
        mUSDKAdapterInstance.bindWeexInstance(weexInstanceImpl);
        weexInstanceImpl.bindMUSAdapterInstance(mUSDKAdapterInstance);
        weexInstanceImpl.initAfterCreate();
        mUSDKAdapterInstance.afterInstanceCreate();
        weexInstanceImpl.updateApmTime(WMInstanceApm.Stages.CREATE_PLATFORM_INSTANCE_START, weexInstanceImpl.mCreateStartUpTime);
    }

    public boolean isSettingEnable(String str, boolean z) {
        return isDestroyed() ? z : WeexPlatformInstanceBridge.isSettingEnable(this.mNativePtr, str, z);
    }

    public boolean isAsyncCreate() {
        return this.mIsAsyncCreate;
    }

    @NonNull
    public ArrayList<String> getRenderEngineOptions() {
        if (isDestroyed()) {
            return new ArrayList<>();
        }
        return WeexPlatformInstanceBridge.getRenderEngineOptions(this.mNativePtr);
    }

    public void reportTaskLog(String str) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.reportTaskLog(this.mNativePtr, 0, str);
    }

    private void InitBeforeInstanceCreate(@NonNull WeexInstanceInit weexInstanceInit, Context context) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean zMakeSureInit = WeexEngineImpl.makeSureInit(weexInstanceInit.mode.instanceMode, (Application) context.getApplicationContext());
        long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
        if (zMakeSureInit) {
            this.mSDKInitTime = jUptimeMillis2;
            WeexLog.m78539i(this.mInstanceID, "Page", "WaitForSDKInitFinish").append(WMInstanceApm.KEY_PAGE_METRIC_SDK_INIT_TIME, Long.valueOf(this.mSDKInitTime)).done();
        }
        if (WeexEngineConfig.application == null || !WeexLoader.isInitDone(weexInstanceInit.mode.instanceMode)) {
            throw new IllegalStateException("Init not done when create WeexInstance");
        }
        WeexEngineInit.registerZCacheAccessApi();
    }

    public JSONObject createInitOptions(Context context, @Nullable JSONObject jSONObject, @NonNull WeexInstanceConfig weexInstanceConfig, boolean z) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject != null) {
            jSONObject2.putAll(jSONObject);
        }
        if (weexInstanceConfig.getUnicornConfig() != null) {
            jSONObject2.put(AtomString.ATOM_EXT_transparent, (Object) Boolean.valueOf(weexInstanceConfig.getUnicornConfig().isTransparent()));
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("devicePixelRatio", (Object) Float.valueOf(MUSEnvironment.getWXScale()));
        updateInstanceScreenSize(context, false);
        float fPxf2dipf = MUSSizeUtil.pxf2dipf(context, this.mLastScreenWidth);
        float fPxf2dipf2 = MUSSizeUtil.pxf2dipf(context, this.mLastScreenHeight);
        jSONObject3.put("deviceWidth", (Object) Float.valueOf(fPxf2dipf));
        jSONObject3.put("deviceHeight", (Object) Float.valueOf(fPxf2dipf2));
        if (WeexEngineConfig.isOpenDarkMode()) {
            jSONObject3.put(NativeModel.JSON_KEY_SCHEME, (Object) (WeexFactory.engine().getDarkMode() == WeexDarkMode.DARK ? "dark" : AtomString.ATOM_EXT_light));
        }
        jSONObject3.put("statusBarHeight", (Object) Float.valueOf(MUSSizeUtil.pxf2dipf(context, MUSViewUtil.getStatusBarHeight(context) >= 0 ? r2 : 0)));
        jSONObject3.put(MUSConfig.NAV_BAR_HEIGHT, (Object) Float.valueOf(MUSSizeUtil.pxf2dipf(context, MUSViewUtil.getNavigationBarHeight(context))));
        if (jSONObject2.getJSONObject("render_param") != null) {
            jSONObject3.putAll(jSONObject2.getJSONObject("render_param"));
        }
        jSONObject2.put("render_param", (Object) jSONObject3);
        jSONObject2.put("async_create", (Object) Boolean.valueOf(z));
        jSONObject2.put("new_life_cycle", (Object) Boolean.TRUE);
        jSONObject2.put("long_live", (Object) Boolean.valueOf(weexInstanceConfig.isLongLiveInstance()));
        jSONObject2.put("apm_on_page_hide", (Object) Boolean.valueOf(weexInstanceConfig.isFinishApmOnStop()));
        return jSONObject2;
    }

    public boolean isDestroyed() {
        return this.mDestroyed;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void setTag(String str, Object obj) {
        this.mExtraObject.put(str, obj);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public Object getTag(String str) {
        return this.mExtraObject.get(str);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public Map<String, Object> getInstanceTags() {
        return this.mExtraObject;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public synchronized void destroy() {
        try {
            if (isDestroyed()) {
                return;
            }
            this.mDestroyed = true;
            if (this.mBroadcastDarkModeReceiver != null && getContext() != null && getContext().getApplicationContext() != null) {
                getContext().getApplicationContext().unregisterReceiver(this.mBroadcastDarkModeReceiver);
            }
            WeexLog.m78539i(getInstanceId(), "Page", "destroyStartInJava").done();
            WeexPlatformInstanceBridge.destroy(this.mNativePtr);
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.taobao.android.weex.WeexInstance
    public Context getContext() {
        return this.mContext;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public int getInstanceId() {
        return this.mInstanceID;
    }

    public long getSDKInitTime() {
        return this.mSDKInitTime;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void onActivityStart() {
        WeexInstanceChecker.getInstance().onInstanceActivityStart(this);
        ((WeexModuleInterfaceImpl) this.mWeexModuleInterface).onActivityStart();
        this.mBackground = false;
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.pageShow(this.mNativePtr);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void onActivityResume() {
        WeexInstanceChecker.getInstance().onInstanceActivityResume(this);
        if (MUSDKManager.getInstance().getWeexWatchAdapter() != null) {
            MUSDKManager.getInstance().getWeexWatchAdapter().onInstanceResume(getInstanceId());
        }
        ((WeexModuleInterfaceImpl) this.mWeexModuleInterface).onActivityResume();
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.viewAppear(this.mNativePtr);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void onActivityPause() {
        WeexInstanceChecker.getInstance().onInstanceActivityPause(this);
        ((WeexModuleInterfaceImpl) this.mWeexModuleInterface).onActivityPause();
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.viewDisappear(this.mNativePtr);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void onActivityStop() {
        WeexInstanceChecker.getInstance().onInstanceActivityStop(this);
        ((WeexModuleInterfaceImpl) this.mWeexModuleInterface).onActivityStop();
        this.mBackground = true;
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.pageHide(this.mNativePtr);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void onActivityResult(final int i, final int i2, final Intent intent) {
        ((WeexModuleInterfaceImpl) this.mWeexModuleInterface).onActivityResult(i, i2, intent);
        this.mHandler.post(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.2
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() {
                if (WeexInstanceImpl.this.isDestroyed()) {
                    return;
                }
                for (final MUSModule mUSModule : WeexInstanceImpl.this.getAdapterMUSInstance().getModules().values()) {
                    MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.2.1
                        @Override // com.taobao.android.weex_framework.util.RunnableEx
                        public void safeRun() {
                            if (WeexInstanceImpl.this.isDestroyed()) {
                                return;
                            }
                            MUSModule mUSModule2 = mUSModule;
                            C202822 c202822 = C202822.this;
                            mUSModule2.onActivityResult(i, i2, intent);
                        }
                    });
                }
            }
        });
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void onViewAppear() {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.viewAppear(this.mNativePtr);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void onViewDisappear() {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.viewDisappear(this.mNativePtr);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void resetContext(Context context) {
        if (this.mContext == context) {
            return;
        }
        WeexInstanceChecker.getInstance().onInstanceResetContext(this.mContext, context, this);
        this.mContext = context;
        if (getAdapterMUSInstance().getContext().getUIContext() != context) {
            getAdapterMUSInstance().getContext().setContainerContext(context);
        }
        WeexApmExtendImpl weexApmExtendImpl = (WeexApmExtendImpl) getExtend(WeexApmExtendImpl.class);
        if (weexApmExtendImpl != null) {
            weexApmExtendImpl.updateContainerName();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.weex.WeexInstance
    public <T> T getExtend(Class<T> cls) {
        if (cls == WeexInstanceLegacyExt.class) {
            return this;
        }
        if (cls == WeexApmExtendImpl.class) {
            return (T) this.mApmExtend;
        }
        if (cls == WeexInstanceApmExt.class) {
            return (T) this.mApmExtend;
        }
        return null;
    }

    @Nullable
    @WorkerThread
    public WeexModule buildModuleWithCache(String str, @NonNull WeexModuleFactory weexModuleFactory) {
        try {
            WeexModule weexModuleBuildModule = weexModuleFactory.buildModule(str, this);
            weexModuleBuildModule.onInit(str, getWeexModuleInterface());
            addModule(str, weexModuleBuildModule, weexModuleFactory);
            return weexModuleBuildModule;
        } catch (Exception e) {
            MUSLog.eInternal("module", str + " module build instance failed.", e, "Module: " + str + " 构造报错, 查看adb log修复");
            return null;
        }
    }

    @Nullable
    @WorkerThread
    public final Pair<WeexModule, WeexModuleFactory> ensureModuleAndFactory(String str) {
        WeexModule weexModuleBuildModuleWithCache;
        Pair<WeexModule, WeexModuleFactory> pair = this.mWeexModules.get(str);
        if (pair != null) {
            return pair;
        }
        WeexModuleFactory<?> weexModuleFactoryRequireModuleFactory = this.mModuleFactoryMap.get(str);
        if (weexModuleFactoryRequireModuleFactory == null) {
            weexModuleFactoryRequireModuleFactory = WeexModuleManager.requireModuleFactory(str);
        }
        if (weexModuleFactoryRequireModuleFactory == null || (weexModuleBuildModuleWithCache = buildModuleWithCache(str, weexModuleFactoryRequireModuleFactory)) == null) {
            return null;
        }
        Pair<WeexModule, WeexModuleFactory> pairCreate = Pair.create(weexModuleBuildModuleWithCache, weexModuleFactoryRequireModuleFactory);
        this.mWeexModules.put(str, pairCreate);
        if (WeexMegaBridgeModule.NAME.equals(str) && (weexModuleBuildModuleWithCache instanceof MegaModule)) {
            this.mMegaModule = (MegaModule) weexModuleBuildModuleWithCache;
        }
        return pairCreate;
    }

    @Override // com.taobao.android.weex.WeexInstance
    @WorkerThread
    public WeexValue requireModule(String str) {
        Pair<WeexModule, WeexModuleFactory> pairEnsureModuleAndFactory = ensureModuleAndFactory(str);
        if (pairEnsureModuleAndFactory != null) {
            return WeexValueImpl.ofJSONArray(((WeexModuleFactory) pairEnsureModuleAndFactory.second).getMethods());
        }
        return MUSModuleManager.getModuleMethodsAdapter(str);
    }

    @WorkerThread
    public WeexValue callModule(final String str, final String str2, final WeexValue[] weexValueArr) {
        MUSMonitor.reportModuleInvoke(str, str2, getBundleUrl());
        Pair<WeexModule, WeexModuleFactory> pairEnsureModuleAndFactory = ensureModuleAndFactory(str);
        if (pairEnsureModuleAndFactory != null) {
            final WeexModule weexModule = (WeexModule) pairEnsureModuleAndFactory.first;
            if (weexModule instanceof WeexInnerModule) {
                try {
                    return ((WeexInnerModule) weexModule).callModuleMethod(this, str, str2, weexValueArr);
                } catch (Throwable th) {
                    MUSLog.eInternal("[Module]", "callModuleMethod " + str + "#" + str2 + "() error", th, "Module: " + str + "<" + weexModule.getClass().getSimpleName() + "> 调用报错, 查看adb log修复");
                    return null;
                }
            }
            final WeexInvokable<T> methodInvoker = ((WeexModuleFactory) pairEnsureModuleAndFactory.second).getMethodInvoker(str2);
            if (methodInvoker == 0) {
                MUSLog.m78533w("[Module] callModuleMethod " + str + "#" + str2 + "() is not defined");
                return null;
            }
            if (methodInvoker.getStrategy() == MUSThreadStrategy.JS) {
                try {
                    return WeexValueImpl.convert(methodInvoker.invoke(this, weexModule, weexValueArr));
                } catch (Throwable th2) {
                    MUSLog.eInternal("[Module]", "callModuleMethod " + str + "#" + str2 + "() error", th2, "Module: " + str + "<" + weexModule.getClass().getSimpleName() + "> 调用报错, 查看adb log修复");
                    return null;
                }
            }
            MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.3
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        methodInvoker.invoke(WeexInstanceImpl.this, weexModule, weexValueArr);
                        WeexUtils.reportLongTask(jCurrentTimeMillis, str, str2, WeexInstanceImpl.this);
                    } catch (Throwable th3) {
                        MUSLog.eInternal("[Module]", "callModuleMethod " + str + "#" + str2 + "() error", th3, "Module: " + str + "<" + weexModule.getClass().getSimpleName() + "> 调用报错, 查看adb log修复");
                    }
                }
            });
            return null;
        }
        return getAdapterMUSInstance().callMUSModuleMethodAdapter(str, str2, weexValueArr);
    }

    @WorkerThread
    public WeexValue callMega(boolean z, String str, String str2, WeexValue[] weexValueArr) {
        try {
            if (this.mMegaModule == null) {
                ensureModuleAndFactory(WeexMegaBridgeModule.NAME);
            }
            if (this.mMegaModule == null) {
                MUSLog.m78524e("call Mega error");
                return null;
            }
            JSONObject jSONObjectOrNull = weexValueArr.length > 0 ? weexValueArr[0].toJSONObjectOrNull() : null;
            if (z) {
                return this.mMegaModule.syncCall(str, str2, jSONObjectOrNull);
            }
            this.mMegaModule.asyncCall(str, str2, jSONObjectOrNull, weexValueArr.length > 1 ? weexValueArr[1].toFunctionOrNull(this) : null);
            return null;
        } catch (Throwable th) {
            MUSLog.m78536w("callMega error", th);
            return null;
        }
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void registerModule(String str, Class<? extends WeexModule> cls) {
        if (TextUtils.isEmpty(str) || cls == null) {
            MUSLog.m78524e("register module illegal");
            return;
        }
        if (this.mModuleFactoryMap.containsKey(str)) {
            MUSLog.m78533w("register module twice,Module name is  " + str);
        }
        if (WeexInnerModule.class.isAssignableFrom(cls)) {
            WeexUtils.ASSERT(false, "Subclass of WeexInnerModule should use registerInnerModule to register");
        } else {
            this.mModuleFactoryMap.put(str, new WeexSimpleModuleFactory(cls));
        }
    }

    public void registerInnerModule(String str, Class<? extends WeexInnerModule> cls, @NonNull String[] strArr) {
        if (TextUtils.isEmpty(str) || cls == null) {
            MUSLog.m78524e("register module illegal");
            return;
        }
        if (this.mModuleFactoryMap.containsKey(str)) {
            MUSLog.m78533w("register module twice,Module name is  " + str);
        }
        WeexUtils.ASSERT(WeexInnerModule.class.isAssignableFrom(cls), "registerInnerModule only support WeexInnerModule");
        this.mModuleFactoryMap.put(str, new WeexInnerModuleFactory(cls, strArr));
    }

    public void onInitCalled() {
        this.mMainThreadStatus = WeexInstanceStatus.INITED;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void initWithEmpty() {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.initWithEmpty(this.mNativePtr);
        onInitCalled();
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void initWithData(@Nullable byte[] bArr, String str) {
        if (isDestroyed()) {
            return;
        }
        WeexWatchUtil.recordInput(getInstanceId(), IMUSWeexWatchAdapter.RECORD_INIT_WITH_DATA, bArr, str, this);
        WeexPlatformInstanceBridge.initWithData(this.mNativePtr, bArr, str);
        onInitCalled();
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void initWithURL(String str) {
        if (isDestroyed()) {
            return;
        }
        checkUrl(this.mBundleUrl, "initWithURL");
        WeexWatchUtil.recordInput(getInstanceId(), IMUSWeexWatchAdapter.RECORD_ENVIRONMENT, str, this.mInstanceEnv, MUSEnvironment.getWXConfig(), this);
        if (WeexLoader.isInitError(this.mMode.instanceMode)) {
            MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.4
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WeexInstanceImpl.this.initFailed(false, WeexErrorType.FATAL.errCode, "LoadSoFailed");
                }
            });
        } else {
            long j = this.mNativePtr;
            if (j == 0) {
                MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.5
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WeexInstanceImpl.this.initFailed(false, WeexErrorType.FATAL.errCode, "Instance create failed, may not have render engine!");
                    }
                });
            } else {
                WeexPlatformInstanceBridge.initWithURL(j, str);
            }
        }
        onInitCalled();
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void render(@Nullable WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        WeexWatchUtil.recordInput(getInstanceId(), "render", weexValue);
        if (WeexLoader.isInitError(this.mMode.instanceMode)) {
            MUSThreadUtil.postMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.6
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WeexInstanceImpl.this.initFailed(false, WeexErrorType.FATAL.errCode, "LoadSoFailed");
                }
            });
        } else {
            WeexPlatformInstanceBridge.render(this.mNativePtr, weexValue);
        }
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void execute(byte[] bArr, String str) {
        if (isDestroyed()) {
            return;
        }
        WeexWatchUtil.recordInput(getInstanceId(), IMUSWeexWatchAdapter.RECORD_EXECUTE, bArr, str);
        WeexPlatformInstanceBridge.execute(this.mNativePtr, bArr, str);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void dispatchEvent(WeexEventTarget weexEventTarget, String str, @Nullable WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.dispatchEvent(this.mNativePtr, weexEventTarget.getEventTarget(), str, weexValue);
    }

    public void fireEvent(int i, String str, WeexValue weexValue) {
        dispatchNodeEvent(i, str, weexValue);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void dispatchNodeEvent(int i, String str, WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.fireEvent(this.mNativePtr, i, str, weexValue);
    }

    public void invokeCallback(int i, WeexValue[] weexValueArr, boolean z) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.invokeCallback(this.mNativePtr, i, weexValueArr, z);
    }

    public void legacyDispatchWindVaneEvent(String str, @Nullable WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.legacyDispatchWindVaneEvent(this.mNativePtr, str, weexValue);
    }

    @Override // com.taobao.android.weex.ext.WeexInstanceLegacyExt
    public void fireGlobalEvent(String str, Object... objArr) {
        int length = objArr != null ? objArr.length : 0;
        WeexValue[] weexValueArr = new WeexValue[length];
        for (int i = 0; i < length; i++) {
            weexValueArr[i] = WeexValueImpl.convert(objArr[i]);
        }
        legacyFireGlobalEvent(str, weexValueArr);
    }

    public void legacyFireGlobalEvent(String str, WeexValue[] weexValueArr) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.legacyFireGlobalEvent(this.mNativePtr, str, weexValueArr);
    }

    public void legacyCallNativeUINode(int i, String str, WeexValue[] weexValueArr) {
        if (isDestroyed()) {
            return;
        }
        WeexUtils.ASSERT(Looper.myLooper() == getJSThreadHandler().getLooper());
        WeexPlatformInstanceBridge.legacyCallNativeUINode(this.mNativePtr, i, str, weexValueArr);
    }

    public void removeCallback(int i) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.removeCallback(this.mNativePtr, i);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void updateContainerSize(float f, float f2) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.updateContainerSize(this.mNativePtr, MUSSizeUtil.pxf2dipf(this.mContext, f), MUSSizeUtil.pxf2dipf(this.mContext, f2));
    }

    public void updateScreenSize(float f, float f2, float f3) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.updateScreenSize(this.mNativePtr, MUSSizeUtil.pxf2dipf(this.mContext, f), MUSSizeUtil.pxf2dipf(this.mContext, f2), f3);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void updateRTL(boolean z) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.updateRTL(this.mNativePtr, z);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void updateBaseFontSize(float f) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.updateBaseFontSize(this.mNativePtr, f);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void updateBundleUrl(String str) {
        if (isDestroyed()) {
            return;
        }
        this.mBundleUrl = str;
        this.mOriginUrl = null;
        checkUrl(str, "updateBundleUrl");
        WeexPlatformInstanceBridge.updateBundleUrl(this.mNativePtr, str);
    }

    public String getOriginURLString() {
        String str = this.mOriginUrl;
        if (str != null) {
            return str;
        }
        String bundleUrl = getBundleUrl();
        if (TextUtils.isEmpty(bundleUrl)) {
            this.mOriginUrl = "";
            return "";
        }
        Uri uri = Uri.parse(bundleUrl);
        StringBuilder sb = new StringBuilder();
        if (uri.isHierarchical()) {
            sb.append(uri.getScheme());
            sb.append("://");
            sb.append(uri.getAuthority());
        }
        String string = sb.toString();
        this.mOriginUrl = string;
        return string;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void updateInstanceEnv(String str, WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        this.mInstanceEnv.put(str, weexValue);
        WeexPlatformInstanceBridge.updateInstanceEnv(this.mNativePtr, str);
    }

    public WeexValue getInstanceEnv(String str) {
        return this.mInstanceEnv.get(str);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public synchronized View getRootView() {
        try {
            if (this.mRootView == null) {
                FrameLayout frameLayout = new FrameLayout(getContext());
                this.mRootView = frameLayout;
                frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
                addOnLayoutChangeListener(this.mRootView);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mRootView;
    }

    @Nullable
    public View getRootViewWithoutCreate() {
        return this.mRootView;
    }

    public void addOnLayoutChangeListener(View view) {
        if (this.mOnLayoutChangeListener == null) {
            View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: com.taobao.android.weex.WeexInstanceImpl.7
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    WeexInstanceImpl.this.updateContainerSizeOnLayoutChange(i3 - i, i4 - i2);
                    WeexInstanceImpl weexInstanceImpl = WeexInstanceImpl.this;
                    weexInstanceImpl.updateInstanceScreenSize(weexInstanceImpl.getContext(), true);
                    if (!WeexInstanceImpl.this.mRootViewAdded) {
                        WeexInstanceImpl.this.mRootViewAdded = true;
                        if (!WeexInstanceImpl.this.isDestroyed()) {
                            WeexPlatformInstanceBridge.onRootViewFirstAdded(WeexInstanceImpl.this.mNativePtr);
                        }
                    }
                    WeexInstanceImpl.this.updateContainerNavTime(view2);
                }
            };
            this.mOnLayoutChangeListener = onLayoutChangeListener;
            view.addOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    public void getSnapshot(String str, int i, boolean z) {
        WeexPlatformInstanceBridge.getSnapshot(this.mNativePtr, str, i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateContainerNavTime(View view) {
        Bundle extras;
        try {
            ViewParent parent = view.getParent();
            if (parent instanceof ViewGroup) {
                Context context = ((ViewGroup) parent).getContext();
                if ((context instanceof Activity) && (extras = ((Activity) context).getIntent().getExtras()) != null) {
                    long j = extras.getLong(Nav.NAV_TO_URL_START_UPTIME, 0L);
                    if (j != 0) {
                        this.mApmExtend.getApm().addStage("wxNavToUrlStart", j);
                    }
                    long j2 = extras.getLong(Nav.NAV_START_ACTIVITY_UPTIME, 0L);
                    if (j2 != 0) {
                        this.mApmExtend.getApm().addStage("wxNavToContainerStart", j2);
                    }
                }
            }
        } catch (Exception e) {
            MUSLog.m78528e(e);
        }
    }

    public void updateInstanceScreenSize(Context context, boolean z) {
        int screenWidthNoCache;
        int screenHeightNoCache;
        if (context != null) {
            if ((context instanceof Activity) && MUSDKManager.getInstance().getWeexApplicationAdapter() != null) {
                Rect rectComputeCurrentWindowMetrics = MUSDKManager.getInstance().getWeexApplicationAdapter().computeCurrentWindowMetrics((Activity) context);
                screenWidthNoCache = rectComputeCurrentWindowMetrics.right - rectComputeCurrentWindowMetrics.left;
                screenHeightNoCache = rectComputeCurrentWindowMetrics.bottom - rectComputeCurrentWindowMetrics.top;
            } else {
                screenWidthNoCache = MUSViewUtil.getScreenWidthNoCache(context);
                screenHeightNoCache = MUSViewUtil.getScreenHeightNoCache(context);
            }
            if (this.mInstanceConfig.getComputeScreenAdapter() != null) {
                Rect rectComputeCurrentScreenMetrics = this.mInstanceConfig.getComputeScreenAdapter().computeCurrentScreenMetrics();
                screenWidthNoCache = rectComputeCurrentScreenMetrics.right - rectComputeCurrentScreenMetrics.left;
                screenHeightNoCache = rectComputeCurrentScreenMetrics.bottom - rectComputeCurrentScreenMetrics.top;
            }
            if (this.mLastScreenWidth == screenWidthNoCache && this.mLastScreenHeight == screenHeightNoCache) {
                return;
            }
            if (z) {
                updateScreenSize(screenWidthNoCache, screenHeightNoCache, MUSViewUtil.getScreenDensity(context));
            }
            this.mLastScreenWidth = screenWidthNoCache;
            this.mLastScreenHeight = screenHeightNoCache;
        }
    }

    public void updateContainerSizeOnLayoutChange(int i, int i2) {
        if (i == this.mLastInnerWidth && i2 == this.mLastInnerHeight) {
            return;
        }
        this.mLastInnerWidth = i;
        this.mLastInnerHeight = i2;
        recordViewFrame();
        updateContainerSize(this.mLastInnerWidth, this.mLastInnerHeight);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void addInstanceListener(WeexInstanceListener weexInstanceListener) {
        this.mWeexInstanceListeners.add(weexInstanceListener);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void removeInstanceListener(WeexInstanceListener weexInstanceListener) {
        this.mWeexInstanceListeners.remove(weexInstanceListener);
    }

    @MainThread
    public void addGoBackEventCallback(Runnable runnable) {
        this.mGoBackEventCallbacks.add(runnable);
    }

    @MainThread
    public void clearGoBackEventCallbacks() {
        this.mGoBackEventCallbacks.clear();
    }

    @Override // com.taobao.android.weex.WeexInstance
    @MainThread
    public boolean canGoBack() {
        return this.mGoBackEventCallbacks.size() > 0;
    }

    @Override // com.taobao.android.weex.WeexInstance
    @MainThread
    public void goBack() {
        Iterator<Runnable> it = this.mGoBackEventCallbacks.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
    }

    @Override // com.taobao.android.weex.WeexInstance
    public boolean isBackground() {
        return this.mBackground;
    }

    public void initSucceed(boolean z) {
        this.mInitDoneSuccess = true;
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onInitSuccess(this, z);
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
    }

    public void initFailed(boolean z, int i, String str) {
        this.mMainThreadStatus = WeexInstanceStatus.INVALID;
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onInitFailed(this, z, WeexErrorType.transformErrorType(i), str);
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
    }

    public void renderSucceed(boolean z) {
        if (!z) {
            this.mMainThreadStatus = WeexInstanceStatus.RENDERED;
        }
        this.mRenderDoneSuccess = true;
        if (MUSDKManager.getInstance().getWeexWatchAdapter() != null) {
            MUSDKManager.getInstance().getWeexWatchAdapter().setInstance(this);
        }
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onRenderSuccess(this, z);
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
    }

    public void renderFailed(boolean z, int i, String str) {
        this.mMainThreadStatus = WeexInstanceStatus.INVALID;
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onRenderFailed(this, z, WeexErrorType.transformErrorType(i), str);
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
    }

    public void executeSucceed() {
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onExecuteSuccess(this);
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
    }

    public void executeFailed(int i, String str) {
        this.mMainThreadStatus = WeexInstanceStatus.INVALID;
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onExecuteFailed(this, WeexErrorType.transformErrorType(i), str);
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
    }

    public void scriptException(int i, String str) {
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onScriptException(this, WeexErrorType.transformErrorType(i), str);
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
    }

    public void engineException(int i, String str) {
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onEngineException(this, WeexErrorType.transformErrorType(i), str);
            } catch (Exception e) {
                MUSLog.m78528e(e);
            }
        }
    }

    @Override // com.taobao.android.weex.WeexInstance
    public String getBundleUrl() {
        return this.mBundleUrl;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public String getBusinessId() {
        if (!TextUtils.isEmpty(this.mBusinessId)) {
            return this.mBusinessId;
        }
        String businessID = getInstanceConfig().getBusinessID();
        this.mBusinessId = businessID;
        if (TextUtils.isEmpty(businessID)) {
            String bundleUrl = getBundleUrl();
            this.mBusinessId = !TextUtils.isEmpty(WeexUrlUtil.getBusinessBundleUrl(bundleUrl)) ? WeexUrlUtil.getBusinessBundleUrl(bundleUrl) : "default";
        }
        return this.mBusinessId;
    }

    @MainThread
    public void onDestroyStart() {
        this.mDestroyed = true;
        id2InstanceRef.remove(Integer.valueOf(this.mInstanceID));
        WeexInstanceChecker.getInstance().onInstanceDestroy(this);
    }

    private void destroyModule() {
        this.mHandler.post(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.8
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                final HashMap map = new HashMap(WeexInstanceImpl.this.mWeexModules);
                Iterator it = map.values().iterator();
                while (it.hasNext()) {
                    try {
                        ((WeexModule) ((Pair) it.next()).first).onJSThreadDestroy();
                    } catch (Throwable th) {
                        MUSLog.m78526e("[Module]", "onJSThreadDestroy exception:", th);
                    }
                }
                MUSThreadUtil.runInMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.8.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        Iterator it2 = map.values().iterator();
                        while (it2.hasNext()) {
                            try {
                                ((WeexModule) ((Pair) it2.next()).first).onMainThreadDestroy();
                            } catch (Throwable th2) {
                                MUSLog.m78526e("[Module]", "onMainThreadDestroy exception:", th2);
                            }
                        }
                    }
                });
            }
        });
        this.mHandler.post(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.9
            @Override // com.taobao.android.weex_framework.util.RunnableEx
            public void safeRun() throws Exception {
                final HashMap map = new HashMap(WeexInstanceImpl.this.getAdapterMUSInstance().getModules());
                MUSThreadUtil.runInMainThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.9.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        Iterator it = map.values().iterator();
                        while (it.hasNext()) {
                            ((MUSModule) it.next()).destroy();
                        }
                    }
                });
            }
        });
    }

    @MainThread
    public void onJSDestroyPostDone() {
        destroyModule();
    }

    @MainThread
    public void onDestroy() {
        this.mMainThreadStatus = WeexInstanceStatus.DESTROYED;
        Iterator<WeexInstanceListener> it = this.mWeexInstanceListeners.iterator();
        while (it.hasNext()) {
            it.next().onDestroyed(this);
        }
        if (MUSDKManager.getInstance().getWeexWatchAdapter() != null) {
            MUSDKManager.getInstance().getWeexWatchAdapter().clearInstance(getInstanceId());
        }
        this.mApmExtend.getApm().onEnd();
    }

    public void finalize() throws Throwable {
        try {
            final long j = this.mNativePtr;
            MUSThreadUtil.postAsyncThread(new RunnableEx() { // from class: com.taobao.android.weex.WeexInstanceImpl.10
                @Override // com.taobao.android.weex_framework.util.RunnableEx
                public void safeRun() throws Exception {
                    WeexPlatformInstanceBridge.finalizeCInstance(j);
                }
            });
        } catch (Throwable th) {
            Log.e(MUSLog.TAG, "err finalize", th);
        }
    }

    public void bindMUSAdapterInstance(MUSDKAdapterInstance mUSDKAdapterInstance) {
        this.mAdapterMUSInstance = mUSDKAdapterInstance;
    }

    public MUSDKAdapterInstance getAdapterMUSInstance() {
        return this.mAdapterMUSInstance;
    }

    public WeexModuleInterface getWeexModuleInterface() {
        return this.mWeexModuleInterface;
    }

    public void debugShowInstanceTag(String str) {
        if (getRootView() != null) {
            Drawable foreground = getRootView().getForeground();
            if (foreground == null) {
                getRootView().setForeground(new TagDrawable(str, -13261794, 25));
            } else if (foreground instanceof TagDrawable) {
                ((TagDrawable) foreground).setMsg(str);
            }
        }
    }

    public void bindJSThread(Handler handler) {
        this.mHandler = handler;
    }

    @NonNull
    public WeexInstanceConfig getInstanceConfig() {
        return this.mInstanceConfig;
    }

    @Nullable
    @Deprecated
    public Handler getJSThreadHandler() {
        return this.mHandler;
    }

    public void updateInstanceInfo(String str, WeexValueImpl weexValueImpl) {
        this.mInstanceInfo.put(str, weexValueImpl);
    }

    public ConcurrentHashMap<String, WeexValue> getInstanceInfo() {
        return this.mInstanceInfo;
    }

    @WorkerThread
    public void addModule(String str, WeexModule weexModule, WeexModuleFactory weexModuleFactory) {
        this.mWeexModules.put(str, new Pair<>(weexModule, weexModuleFactory));
    }

    @Nullable
    @WorkerThread
    public Pair<WeexModule, WeexModuleFactory> getModuleWithFactory(String str) {
        return this.mWeexModules.get(str);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public WeexInstanceStatus getInstanceStatus() {
        return this.mMainThreadStatus;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void dispatchExternalEvent(@NonNull WeexExternalEvent weexExternalEvent) throws WeexExternalEventCheckException {
        WeexInstanceUnicornExt weexInstanceUnicornExt = (WeexInstanceUnicornExt) getExtend(WeexInstanceUnicornExt.class);
        if (weexInstanceUnicornExt != null) {
            weexInstanceUnicornExt.dispatchExternalEvent(weexExternalEvent);
        }
    }

    public WeexInstanceInternalMode getMode() {
        return this.mMode;
    }

    @NonNull
    public String toString() {
        return "WeexInstance<" + this.mMode.toString() + ">(" + getInstanceId() + "){ " + WeexUrlUtil.parseUrlPathToPrint(getBundleUrl()) + " }";
    }

    public void dumpEngine() {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.dumpRenderTree(this.mNativePtr);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void setInstanceData(@NonNull WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.setInstanceData(this.mNativePtr, weexValue);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void updateInstanceData(@NonNull String str, @Nullable String str2, @Nullable WeexValue weexValue) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.updateInstanceData(this.mNativePtr, str, str2, weexValue);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void updateRenderEnvironments(WeexRenderEnvironmentsUpdate weexRenderEnvironmentsUpdate) {
        WeexInstanceImpl weexInstanceImpl;
        double d;
        double d2;
        double d3;
        double d4;
        if (!isDestroyed() && weexRenderEnvironmentsUpdate != null) {
            WeexSafeAreaInset weexSafeAreaInset = weexRenderEnvironmentsUpdate.getWeexSafeAreaInset();
            if (weexRenderEnvironmentsUpdate.getWeexSafeAreaInset() != null) {
                double safeAreaInsetTop = weexSafeAreaInset.getSafeAreaInsetTop();
                double safeAreaInsetBottom = weexSafeAreaInset.getSafeAreaInsetBottom();
                double safeAreaInsetLeft = weexSafeAreaInset.getSafeAreaInsetLeft();
                double safeAreaInsetRight = weexSafeAreaInset.getSafeAreaInsetRight();
                weexInstanceImpl = this;
                d = safeAreaInsetTop;
                d2 = safeAreaInsetBottom;
                d3 = safeAreaInsetLeft;
                d4 = safeAreaInsetRight;
            } else {
                weexInstanceImpl = this;
                d = -1.0d;
                d2 = -1.0d;
                d3 = -1.0d;
                d4 = -1.0d;
            }
            WeexPlatformInstanceBridge.updateRenderEnvironments(weexInstanceImpl.mNativePtr, weexRenderEnvironmentsUpdate.getStatusBarHeight(), weexRenderEnvironmentsUpdate.getNavBarHeight(), weexRenderEnvironmentsUpdate.getTabBarHeight(), d, d2, d3, d4);
        }
    }

    public void updateApmTime(WMInstanceApm.Stages stages, double d) {
        if (isDestroyed()) {
            return;
        }
        WeexPlatformInstanceBridge.updateApmStage(this.mNativePtr, stages.ordinal(), d);
    }

    public WeexRecordManager getRecordManager() {
        return this.mRecordManager;
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void reportInnerException(WeexErrorType weexErrorType, String str, String str2) {
        WeexPlatformCommonBridge.reportExceptionInnerInfo(getInstanceId(), weexErrorType.errCode, str, str2);
    }

    @Override // com.taobao.android.weex.WeexInstance
    public void setExceptionArg(String str, String str2) {
        WeexPlatformCommonBridge.setExceptionArg(getInstanceId(), str, str2);
    }

    @Override // com.taobao.android.weex.WeexInstance
    @AnyThread
    public void reportException(WeexErrorType weexErrorType, String str, String str2) {
        WeexPlatformCommonBridge.reportException(false, getInstanceId(), weexErrorType.errCode, str, str2);
    }

    public void getEngineInfoAsync(int i, @NonNull EngineInfoCallback engineInfoCallback) {
        int iIncrementAndGet = sEngineInfoCallbackId.incrementAndGet();
        sEngineInfoCallbacks.put(Integer.valueOf(iIncrementAndGet), engineInfoCallback);
        WeexPlatformInstanceBridge.getEngineInfoAsync(this.mNativePtr, i, iIncrementAndGet);
        MUSThreadUtil.postAsyncThreadDelay(new CleanUpAsyncInfoRunnableEx(iIncrementAndGet), 10000);
    }

    public static void getEngineInfoAsyncCallback(int i, WeexValue weexValue) {
        EngineInfoCallback engineInfoCallbackRemove = sEngineInfoCallbacks.remove(Integer.valueOf(i));
        if (engineInfoCallbackRemove != null) {
            engineInfoCallbackRemove.onInfo(weexValue);
        }
    }

    public static class CleanUpAsyncInfoRunnableEx extends RunnableEx {
        private final int mId;

        public CleanUpAsyncInfoRunnableEx(int i) {
            this.mId = i;
        }

        @Override // com.taobao.android.weex_framework.util.RunnableEx
        public void safeRun() throws Exception {
            EngineInfoCallback engineInfoCallback = (EngineInfoCallback) WeexInstanceImpl.sEngineInfoCallbacks.remove(Integer.valueOf(this.mId));
            if (engineInfoCallback != null) {
                engineInfoCallback.onInfo(WeexValueImpl.ofUndefined());
            }
        }
    }
}
