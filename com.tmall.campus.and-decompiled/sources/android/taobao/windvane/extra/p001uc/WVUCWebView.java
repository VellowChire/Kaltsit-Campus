package android.taobao.windvane.extra.p001uc;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.MutableContextWrapper;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.taobao.windvane.WVPerformanceManager;
import android.taobao.windvane.WindVaneSDKForTB;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.config.WVCookieConfig;
import android.taobao.windvane.config.WVDomainConfig;
import android.taobao.windvane.config.WVServerConfig;
import android.taobao.windvane.config.WVUCCoreConfig;
import android.taobao.windvane.config.WVURLConfig;
import android.taobao.windvane.embed.WVEVManager;
import android.taobao.windvane.embed.WVEmbedInitializer;
import android.taobao.windvane.exp.GlobalExperimentManager;
import android.taobao.windvane.export.adapter.IAPMAdapter;
import android.taobao.windvane.export.adapter.ICrashReportAdapter;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.taobao.windvane.export.network.PrefetchInfo;
import android.taobao.windvane.export.prerender.PrerenderAcquireParams;
import android.taobao.windvane.export.prerender.PrerenderManager;
import android.taobao.windvane.export.webview.AbstractWebViewPageModel;
import android.taobao.windvane.export.webview.IWebViewContext;
import android.taobao.windvane.export.webview.IWebViewPageModel;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.devtools.DevTools;
import android.taobao.windvane.extra.jsbridge.DefaultAsyncApiProxy;
import android.taobao.windvane.extra.jsbridge.JSAPIManager;
import android.taobao.windvane.extra.jsbridge.WVMega;
import android.taobao.windvane.extra.jsbridge.WVMegaBridge;
import android.taobao.windvane.extra.p001uc.pool.WebViewPool;
import android.taobao.windvane.extra.p001uc.remotefetch.WVUCRemoteFetcher;
import android.taobao.windvane.extra.performance.WVErrorManager;
import android.taobao.windvane.extra.performance.WVH5PPManager;
import android.taobao.windvane.extra.performance2.IPerformance;
import android.taobao.windvane.extra.performance2.WVFSPManager;
import android.taobao.windvane.extra.performance2.WVPageTracker;
import android.taobao.windvane.extra.performance2.WVPerformance;
import android.taobao.windvane.extra.performance2.WVWPData;
import android.taobao.windvane.extra.performance2.WVWPManager;
import android.taobao.windvane.filter.WVSecurityFilter;
import android.taobao.windvane.fullspan.SpanWrapper;
import android.taobao.windvane.grey.GreyPageManager;
import android.taobao.windvane.jsbridge.APMUtils;
import android.taobao.windvane.jsbridge.AsyncApiProxy;
import android.taobao.windvane.jsbridge.WVAppEvent;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.jsbridge.WVPluginEntryManager;
import android.taobao.windvane.jsbridge.WVPluginManager;
import android.taobao.windvane.jsbridge.api.WVFalco;
import android.taobao.windvane.jsbridge.api.WVFullTrace;
import android.taobao.windvane.jspatch.WVJsPatchListener;
import android.taobao.windvane.localization.WVLocalizationHelper;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.monitor.UserTrackUtil;
import android.taobao.windvane.monitor.WVMonitorInterface;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.p002ha.UCHAManager;
import android.taobao.windvane.p003id.InterfaceC0121ID;
import android.taobao.windvane.runtimepermission.PermissionProposer;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.thread.WVThreadPool;
import android.taobao.windvane.trace.AsyncTraceEvent;
import android.taobao.windvane.trace.TraceUtils;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.EnvUtil;
import android.taobao.windvane.util.FullTraceUtils;
import android.taobao.windvane.util.ImageTool;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVNativeCallbackUtil;
import android.taobao.windvane.util.WVUrlUtil;
import android.taobao.windvane.view.PopupWindowController;
import android.taobao.windvane.webview.CoreEventCallback;
import android.taobao.windvane.webview.CoreEventCallback2;
import android.taobao.windvane.webview.CoreEventCallbackResult;
import android.taobao.windvane.webview.IFullTrace;
import android.taobao.windvane.webview.IUrlFilter;
import android.taobao.windvane.webview.IWVWebView;
import android.taobao.windvane.webview.WVRenderPolicy;
import android.taobao.windvane.webview.WVSchemeInterceptService;
import android.taobao.windvane.webview.WVUIModel;
import android.taobao.windvane.webview.WVURLFilter;
import android.taobao.windvane.webview.WindVaneError;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.widget.Toast;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.internal.view.SupportMenu;
import com.ali.user.mobile.exception.ErrorCode;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.export.ServiceWorkerController;
import com.p1574uc.webview.export.WebChromeClient;
import com.p1574uc.webview.export.WebResourceRequest;
import com.p1574uc.webview.export.WebResourceResponse;
import com.p1574uc.webview.export.WebSettings;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.WebViewClient;
import com.p1574uc.webview.export.extension.ExtImageDecoder;
import com.p1574uc.webview.export.extension.INetworkDelegate;
import com.p1574uc.webview.export.extension.INetworkHostingService;
import com.p1574uc.webview.export.extension.IRunningCoreInfo;
import com.p1574uc.webview.export.extension.StorageUtils;
import com.p1574uc.webview.export.extension.UCExtension;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.android.remoteso.api.RSoException;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.OrangeConfig;
import com.taobao.p1477uc.UCSoSettings;
import com.taobao.runtimepermission.PermissionUtil;
import com.taobao.themis.kernel.utils.GlobalContainerOptimizationExp;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.io.File;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
@Keep
public class WVUCWebView extends WebView implements Handler.Callback, IWVWebView, IPerformance, InterfaceC0121ID, IUrlFilter, IFullTrace {
    private static final String TAG = "WVUCWebView";
    private static String UC_CORE_REMOTE_SO_PATH = null;
    public static String UC_CORE_URL = null;
    public static String UC_CORE_URL_32 = null;
    public static String UC_CORE_URL_64 = null;
    private static String UC_CORE_URL_DEBUG_32 = null;
    private static String UC_CORE_URL_DEBUG_64 = null;
    private static String UC_CORE_URL_DEBUG_X86 = null;
    private static String UC_PLAYER_URL = null;
    public static final String WINDVANE = "windvane";
    public static String bizId = "windvane";
    private static CoreEventCallback coreEventCallback = null;
    private static boolean evaluateJavascriptSupported = false;
    private static int fromType = 70;
    private static boolean initedJSBridge = false;
    public static boolean isStop = false;
    private static boolean mDegradeAliNetwork;
    private static boolean mUseAliNetwork;
    private static boolean mUseSystemWebView;
    private static boolean mUseSystemWebViewOnce;
    private static Pattern pattern;
    private static volatile boolean sCoreFailed;
    private static volatile int sCoreFailedCode;
    private static volatile String sCoreFailedMsg;
    private static final AtomicBoolean sCoreInitialized;
    private static final boolean sEnableSystemWebView;
    private static volatile int sFetchFailCode;
    private static volatile String sFetchFailMsg;
    private static volatile boolean sFetchFailed;
    private static boolean sForegroundInitUC;
    static boolean sIsSetHttpCacheSize;
    private static final AtomicBoolean sNetworkDelegateSet;
    private static final AtomicBoolean sStaticBlockedInitialized;
    public static boolean sWebViewFirstAttached;
    private static final AtomicBoolean shouldUCLibInit;
    public static int webviewIndentifier;
    private AbilityHubAdapter abilityHubAdapter;
    private AliNetworkAdapterNew aliRequestAdapter;
    private AsyncApiProxy asyncApiProxy;
    public String bizCode;
    private String cachedUrl;
    private FalcoSpan containerSpan;
    protected Context context;
    private String currentUrl;
    private String dataOnActive;
    private Paint debugPaint;

    /* JADX INFO: renamed from: dx */
    float f6dx;

    /* JADX INFO: renamed from: dy */
    float f7dy;
    protected WVPluginEntryManager entryManager;
    boolean firstTimeLoad;
    private boolean flag4commit;
    UCExtension.InjectJSProvider injectJSProvider;
    final StringBuilder injectJs;
    private boolean isLive;
    private boolean isPreCreated;
    private boolean isPreInit;
    private boolean isRealDestroyed;
    boolean isUser;
    private WVJsPatchListener jsPatchListener;
    private boolean longPressSaveImage;
    private AbilityEnv mAbilityEnv;
    private boolean mAllowAllOpen;
    private boolean mEnableReportInjectJSCost;
    SparseArray<MotionEvent> mEventSparseArray;
    private volatile Map<String, Object> mExternalContext;
    private Hashtable<String, Hashtable<String, String>> mH5MonitorCache;
    protected Handler mHandler;
    private String mImageUrl;
    private boolean mIsCoreDestroy;
    private boolean mIsStaticWebView;
    private View.OnLongClickListener mLongClickListener;
    private boolean mNeedReloadWhenOnResume;
    private int mPageLoadedCount;
    public long mPageStart;
    private PopupWindowController mPopupController;
    private String[] mPopupMenuTags;
    private PrefetchInfo mPrefetchInfo;
    private final SpanWrapper mSpanWrapper;
    private TouchEventHandler mTouchEventHandler;
    private boolean mUseGlobalUrlConfig;
    private final IWebViewContext mWebViewContext;
    private boolean mWebViewPaused;
    private int mWvNativeCallbackId;
    private long onErrorTime;
    private Map<String, String> openTracingContextMap;
    public String overrideBizId;
    public WVPageTracker pageTracker;
    private WVPerformance performanceDelegate;
    private String pid;
    private View.OnClickListener popupClickListener;
    private boolean reportedFSP;
    private boolean statusBarImmersive;
    protected boolean supportDownload;
    List<Runnable> taskQueue;
    private String ucParam;
    private String uid;
    private boolean useUrlConfig;
    protected WVUCWebChromeClient webChromeClient;
    protected WVUCWebViewClient webViewClient;
    public WVWPData wpData;
    public WVErrorManager wvErrorManager;
    private WVSecurityFilter wvSecurityFilter;
    private WVUIModel wvUIModel;
    public WVFSPManager wvfspManager;
    public WVH5PPManager wvh5PPManager;

    public static class TouchEventHandler {
        @Nullable
        public Boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
            return null;
        }

        @Nullable
        public Boolean coreOverScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            return null;
        }
    }

    public interface whiteScreenCallback {
    }

    @Override // android.taobao.windvane.extra.performance2.IPerformance
    public WVPerformance getPerformanceDelegate() {
        return null;
    }

    public void onLowMemory() {
    }

    public void setPerformanceDelegate(WVPerformance wVPerformance) {
    }

    static {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        sStaticBlockedInitialized = atomicBoolean;
        sCoreInitialized = new AtomicBoolean(false);
        shouldUCLibInit = new AtomicBoolean(false);
        sForegroundInitUC = false;
        UC_CORE_URL_DEBUG_X86 = UCSoSettings.getInstance().UC_CORE_URL_DEBUG_X86;
        UC_CORE_URL_DEBUG_32 = UCSoSettings.getInstance().UC_CORE_URL_DEBUG_32;
        UC_CORE_URL_DEBUG_64 = UCSoSettings.getInstance().UC_CORE_URL_DEBUG_64;
        UC_CORE_URL_32 = UCSoSettings.getInstance().UC_CORE_URL_32;
        UC_CORE_URL_64 = UCSoSettings.getInstance().UC_CORE_URL_64;
        UC_CORE_URL = UC_CORE_URL_32;
        UC_PLAYER_URL = UCSoSettings.getInstance().UC_PLAYER_URL;
        mUseAliNetwork = true;
        mUseSystemWebView = false;
        mUseSystemWebViewOnce = false;
        mDegradeAliNetwork = false;
        evaluateJavascriptSupported = true;
        coreEventCallback = null;
        sCoreFailed = false;
        sCoreFailedCode = -1;
        sCoreFailedMsg = null;
        sFetchFailed = false;
        sFetchFailCode = -1;
        sFetchFailMsg = null;
        initedJSBridge = false;
        boolean z = WVCommonConfig.commonConfig.enableSystemWebView;
        sEnableSystemWebView = z;
        if (!z && !atomicBoolean.get()) {
            TaoLog.m19e(TAG, "call staticInitializeOnce in static block");
            staticInitializeOnce();
        }
        sNetworkDelegateSet = new AtomicBoolean(false);
        sWebViewFirstAttached = true;
        sIsSetHttpCacheSize = false;
    }

    @Override // com.p1574uc.webview.export.WebView
    public int getContentHeight() {
        return (int) (super.getContentHeight() * super.getScale());
    }

    public void setTouchEventHandler(TouchEventHandler touchEventHandler) {
        this.mTouchEventHandler = touchEventHandler;
    }

    public WVUCWebView(Builder builder) {
        super(builder.mContext, builder.mCoreType != 3);
        this.asyncApiProxy = null;
        this.bizCode = "";
        this.overrideBizId = null;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.taskQueue = new ArrayList();
        this.wpData = new WVWPData(this);
        this.statusBarImmersive = false;
        this.reportedFSP = false;
        this.mSpanWrapper = new SpanWrapper();
        this.mExternalContext = null;
        this.mPrefetchInfo = null;
        this.mTouchEventHandler = null;
        this.mWebViewContext = new WebViewContext(this);
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.cachedUrl = null;
        this.mPopupMenuTags = new String[]{WVLocalizationHelper.getLocalizedString("保存到相册")};
        this.mLongClickListener = null;
        this.useUrlConfig = false;
        this.mUseGlobalUrlConfig = GlobalConfig.getInstance().isUseGlobalUrlConfig();
        this.mAllowAllOpen = false;
        this.mPageLoadedCount = 0;
        this.isPreCreated = false;
        this.mWebViewPaused = false;
        this.mNeedReloadWhenOnResume = false;
        this.mEnableReportInjectJSCost = false;
        this.popupClickListener = new View.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WVUCWebView.this.mPopupMenuTags != null && WVUCWebView.this.mPopupMenuTags.length > 0 && WVUCWebView.this.mPopupMenuTags[0].equals(view.getTag())) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            ImageTool.saveImageToDCIM(WVUCWebView.this.context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                        } else if (WVCommonConfig.commonConfig.enableFixStoragePermission) {
                            PermissionUtil.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setBizName("windvane").setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context = WVUCWebView.this.context;
                                    if (context == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).setShowRational(true).setRationalStr("“手机淘宝”想访问您的手机存储，为了把图片等资源保存到您的手机").execute();
                        } else {
                            PermissionProposer.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context = WVUCWebView.this.context;
                                    if (context == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).execute();
                        }
                    } catch (Exception unused) {
                    }
                }
                if (WVUCWebView.this.mPopupController != null) {
                    WVUCWebView.this.mPopupController.hide();
                }
            }
        };
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.wvfspManager = new WVFSPManager();
        this.wvh5PPManager = new WVH5PPManager(this);
        this.wvErrorManager = new WVErrorManager();
        this.pageTracker = new WVPageTracker();
        this.pid = "";
        this.uid = "";
        this.mIsStaticWebView = false;
        this.firstTimeLoad = true;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.isPreInit = false;
        this.context = builder.mContext;
        init();
    }

    public boolean isPreCreated() {
        return this.isPreCreated;
    }

    public void setPreCreated(boolean z) {
        this.isPreCreated = z;
    }

    public AbilityHubAdapter getAbilityHubAdapter() {
        return this.abilityHubAdapter;
    }

    public void setAbilityHubAdapter(AbilityHubAdapter abilityHubAdapter) {
        this.abilityHubAdapter = abilityHubAdapter;
    }

    @NonNull
    public IWebViewContext getWebViewContext() {
        return this.mWebViewContext;
    }

    public void setFspCallback(WVFSPManager.FSPCallback fSPCallback) {
        this.wvfspManager.setFspCallback(fSPCallback);
    }

    @Keep
    public static void initUCCore(CoreEventCallback2 coreEventCallback2) {
        if (CommonUtils.isQ() && Build.VERSION.SDK_INT == GlobalConfig.closeUCByRom) {
            WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(coreEventCallback2, CoreEventCallbackResult.result(2, "Android Q暂时先通过开关屏蔽"));
            TaoLog.m19e(TAG, "Android Q暂时先通过开关屏蔽");
            return;
        }
        if (GlobalConfig.getInstance().getUcsdkappkeySec() == null) {
            new AndroidRuntimeException("WVUCWebView: can not init uc core for uc key is null").printStackTrace();
            WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(coreEventCallback2, CoreEventCallbackResult.result(1, "uc key is null"));
            return;
        }
        if (GlobalConfig.context == null) {
            new AndroidRuntimeException("WVUCWebView: can not init uc core for context is nulll").printStackTrace();
            WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(coreEventCallback2, CoreEventCallbackResult.result(1, "uc context is null"));
            return;
        }
        TaoLog.m22i(TAG, "init uc core");
        TraceUtils.beginSection("initNecessaryConfig");
        if (!WVCommonConfig.getInstance().hasInited()) {
            WVCommonConfig.getInstance().init();
            TaoLog.m22i(TAG, "init WVCommonConfig params before init core");
        }
        if (!WVUCCoreConfig.getInstance().hasInited()) {
            WVUCCoreConfig.getInstance().init();
            TaoLog.m22i(TAG, "init WVUCCoreConfig params before init core");
        }
        if (!WVCookieConfig.getInstance().hasInited()) {
            WVCookieConfig.getInstance().init();
        }
        TraceUtils.endSection();
        if (sCoreInitialized.compareAndSet(false, true)) {
            fetchRemoteUCCore();
        } else {
            TaoLog.m17d(TAG, "uc core has been initialized");
        }
    }

    @Keep
    public static void initUCCore() {
        initUCCore(null);
    }

    private static void handleInitUCCore() {
        boolean zIs64Bit;
        try {
            zIs64Bit = WVUCUtils.is64Bit();
        } catch (Exception unused) {
            sCoreInitialized.set(false);
        }
        if (!zIs64Bit && WVUCUtils.isArchContains("x86")) {
            UC_CORE_URL = UC_CORE_URL_DEBUG_X86;
            TaoLog.m22i(TAG, "x86 arch, need not init uc core");
            sCoreInitialized.set(true);
            WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(CoreEventCallbackResult.result(4, "x86 arch, need not init uc core"));
            return;
        }
        if (EnvUtil.isAppDebug()) {
            UC_CORE_URL = zIs64Bit ? UC_CORE_URL_DEBUG_64 : UC_CORE_URL_DEBUG_32;
            TaoLog.m22i(TAG, "use 5.0 debug core, use 64bit = [" + zIs64Bit + "]");
        } else {
            TaoLog.m22i(TAG, "use 5.0 release core, use 64bit = [" + zIs64Bit + "]");
            UC_CORE_URL = zIs64Bit ? UC_CORE_URL_64 : UC_CORE_URL_32;
        }
        try {
            shouldUCLibInit.set(true);
            GlobalConfig globalConfig = GlobalConfig.getInstance();
            if (globalConfig != null) {
                initUCLIb(globalConfig.getUcsdkappkeySec(), GlobalConfig.context);
            } else {
                initUCLIb(null, GlobalConfig.context);
            }
        } catch (Throwable unused2) {
            sCoreInitialized.set(false);
            initUCLIb(GlobalConfig.context);
        }
    }

    private static void fetchRemoteUCCore() {
        TaoLog.m19e(TAG, "start fetch uc core");
        TraceUtils.beginAsyncSection(AsyncTraceEvent.FETCH_UC_SO);
        WVUCRemoteFetcher.fetchUCRemote(new WVUCRemoteFetcher.WVUCFetcherCallback() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.2
            @Override // android.taobao.windvane.extra.uc.remotefetch.WVUCRemoteFetcher.WVUCFetcherCallback
            public void onFetchSuccess(String str) {
                TraceUtils.endAsyncSection(AsyncTraceEvent.FETCH_UC_SO);
                WVUCWebView.onRemoteFetchSuccess(str);
            }

            @Override // android.taobao.windvane.extra.uc.remotefetch.WVUCRemoteFetcher.WVUCFetcherCallback
            public void onFetchFail(Throwable th) {
                TraceUtils.endAsyncSection(AsyncTraceEvent.FETCH_UC_SO);
                WVUCWebView.onRemoteFetchFail(th);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onRemoteFetchSuccess(String str) {
        sFetchFailed = false;
        sFetchFailCode = 0;
        sFetchFailMsg = null;
        UC_CORE_REMOTE_SO_PATH = str;
        TaoLog.m19e(TAG, "uc core remote fetch success:" + str);
        handleInitUCCore();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void onRemoteFetchFail(Throwable th) {
        sCoreInitialized.set(false);
        sFetchFailed = true;
        if (th instanceof RSoException) {
            RSoException rSoException = (RSoException) th;
            sFetchFailCode = rSoException.getErrorCode();
            sFetchFailMsg = rSoException.getErrorMsg();
        }
        WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(CoreEventCallbackResult.result(3, sFetchFailCode + "_" + sFetchFailMsg));
        TaoLog.m20e(TAG, "uc core remote fetch fail:", th, new Object[0]);
    }

    private static boolean isUseSystemWebView(Context context) {
        TraceUtils.beginSection("WVUCWebView#isUseSystemWebView");
        boolean zIsUseSystemWebViewImpl = isUseSystemWebViewImpl(context);
        TraceUtils.endSection();
        return zIsUseSystemWebViewImpl;
    }

    private static boolean isUseSystemWebViewImpl(Context context) {
        if (mUseSystemWebViewOnce) {
            mUseSystemWebViewOnce = false;
            return true;
        }
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.fixwvSysWebView) {
            if (wVCommonConfigData.useSystemWebView) {
                setUseSystemWebView(true);
            }
        } else {
            setUseSystemWebView(wVCommonConfigData.useSystemWebView);
        }
        boolean z = mUseSystemWebView;
        if (!z) {
            try {
                String config = OrangeConfig.getInstance().getConfig("WindVane", "useSysWebViewBizList", "");
                if (!TextUtils.isEmpty(config)) {
                    String[] strArrSplit = config.split(";");
                    String name = context.getClass().getName();
                    for (String str : strArrSplit) {
                        if (name.equals(str)) {
                            z = true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        if (WVCommonConfig.commonConfig.ucInitOpt && !WVCore.getInstance().isUCSupport()) {
            TaoLog.m19e(TAG, "windvane_uc_init_opt hit");
            return true;
        }
        if (sEnableSystemWebView && !z && !sStaticBlockedInitialized.get()) {
            TaoLog.m19e(TAG, "call staticInitializeOnce in isUseSystemWebView");
            staticInitializeOnce();
        }
        return z;
    }

    public WVUCWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i, isUseSystemWebView(context));
        this.asyncApiProxy = null;
        this.bizCode = "";
        this.overrideBizId = null;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.taskQueue = new ArrayList();
        this.wpData = new WVWPData(this);
        this.statusBarImmersive = false;
        this.reportedFSP = false;
        this.mSpanWrapper = new SpanWrapper();
        this.mExternalContext = null;
        this.mPrefetchInfo = null;
        this.mTouchEventHandler = null;
        this.mWebViewContext = new WebViewContext(this);
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.cachedUrl = null;
        this.mPopupMenuTags = new String[]{WVLocalizationHelper.getLocalizedString("保存到相册")};
        this.mLongClickListener = null;
        this.useUrlConfig = false;
        this.mUseGlobalUrlConfig = GlobalConfig.getInstance().isUseGlobalUrlConfig();
        this.mAllowAllOpen = false;
        this.mPageLoadedCount = 0;
        this.isPreCreated = false;
        this.mWebViewPaused = false;
        this.mNeedReloadWhenOnResume = false;
        this.mEnableReportInjectJSCost = false;
        this.popupClickListener = new View.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WVUCWebView.this.mPopupMenuTags != null && WVUCWebView.this.mPopupMenuTags.length > 0 && WVUCWebView.this.mPopupMenuTags[0].equals(view.getTag())) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            ImageTool.saveImageToDCIM(WVUCWebView.this.context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                        } else if (WVCommonConfig.commonConfig.enableFixStoragePermission) {
                            PermissionUtil.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setBizName("windvane").setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).setShowRational(true).setRationalStr("“手机淘宝”想访问您的手机存储，为了把图片等资源保存到您的手机").execute();
                        } else {
                            PermissionProposer.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).execute();
                        }
                    } catch (Exception unused) {
                    }
                }
                if (WVUCWebView.this.mPopupController != null) {
                    WVUCWebView.this.mPopupController.hide();
                }
            }
        };
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.wvfspManager = new WVFSPManager();
        this.wvh5PPManager = new WVH5PPManager(this);
        this.wvErrorManager = new WVErrorManager();
        this.pageTracker = new WVPageTracker();
        this.pid = "";
        this.uid = "";
        this.mIsStaticWebView = false;
        this.firstTimeLoad = true;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.isPreInit = false;
        this.context = context;
        init();
    }

    public WVUCWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, isUseSystemWebView(context));
        this.asyncApiProxy = null;
        this.bizCode = "";
        this.overrideBizId = null;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.taskQueue = new ArrayList();
        this.wpData = new WVWPData(this);
        this.statusBarImmersive = false;
        this.reportedFSP = false;
        this.mSpanWrapper = new SpanWrapper();
        this.mExternalContext = null;
        this.mPrefetchInfo = null;
        this.mTouchEventHandler = null;
        this.mWebViewContext = new WebViewContext(this);
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.cachedUrl = null;
        this.mPopupMenuTags = new String[]{WVLocalizationHelper.getLocalizedString("保存到相册")};
        this.mLongClickListener = null;
        this.useUrlConfig = false;
        this.mUseGlobalUrlConfig = GlobalConfig.getInstance().isUseGlobalUrlConfig();
        this.mAllowAllOpen = false;
        this.mPageLoadedCount = 0;
        this.isPreCreated = false;
        this.mWebViewPaused = false;
        this.mNeedReloadWhenOnResume = false;
        this.mEnableReportInjectJSCost = false;
        this.popupClickListener = new View.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WVUCWebView.this.mPopupMenuTags != null && WVUCWebView.this.mPopupMenuTags.length > 0 && WVUCWebView.this.mPopupMenuTags[0].equals(view.getTag())) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            ImageTool.saveImageToDCIM(WVUCWebView.this.context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                        } else if (WVCommonConfig.commonConfig.enableFixStoragePermission) {
                            PermissionUtil.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setBizName("windvane").setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).setShowRational(true).setRationalStr("“手机淘宝”想访问您的手机存储，为了把图片等资源保存到您的手机").execute();
                        } else {
                            PermissionProposer.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).execute();
                        }
                    } catch (Exception unused) {
                    }
                }
                if (WVUCWebView.this.mPopupController != null) {
                    WVUCWebView.this.mPopupController.hide();
                }
            }
        };
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.wvfspManager = new WVFSPManager();
        this.wvh5PPManager = new WVH5PPManager(this);
        this.wvErrorManager = new WVErrorManager();
        this.pageTracker = new WVPageTracker();
        this.pid = "";
        this.uid = "";
        this.mIsStaticWebView = false;
        this.firstTimeLoad = true;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.isPreInit = false;
        this.context = context;
        init();
    }

    public WVUCWebView(Context context) {
        super(context, isUseSystemWebView(context));
        this.asyncApiProxy = null;
        this.bizCode = "";
        this.overrideBizId = null;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.taskQueue = new ArrayList();
        this.wpData = new WVWPData(this);
        this.statusBarImmersive = false;
        this.reportedFSP = false;
        this.mSpanWrapper = new SpanWrapper();
        this.mExternalContext = null;
        this.mPrefetchInfo = null;
        this.mTouchEventHandler = null;
        this.mWebViewContext = new WebViewContext(this);
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.cachedUrl = null;
        this.mPopupMenuTags = new String[]{WVLocalizationHelper.getLocalizedString("保存到相册")};
        this.mLongClickListener = null;
        this.useUrlConfig = false;
        this.mUseGlobalUrlConfig = GlobalConfig.getInstance().isUseGlobalUrlConfig();
        this.mAllowAllOpen = false;
        this.mPageLoadedCount = 0;
        this.isPreCreated = false;
        this.mWebViewPaused = false;
        this.mNeedReloadWhenOnResume = false;
        this.mEnableReportInjectJSCost = false;
        this.popupClickListener = new View.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WVUCWebView.this.mPopupMenuTags != null && WVUCWebView.this.mPopupMenuTags.length > 0 && WVUCWebView.this.mPopupMenuTags[0].equals(view.getTag())) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            ImageTool.saveImageToDCIM(WVUCWebView.this.context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                        } else if (WVCommonConfig.commonConfig.enableFixStoragePermission) {
                            PermissionUtil.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setBizName("windvane").setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).setShowRational(true).setRationalStr("“手机淘宝”想访问您的手机存储，为了把图片等资源保存到您的手机").execute();
                        } else {
                            PermissionProposer.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).execute();
                        }
                    } catch (Exception unused) {
                    }
                }
                if (WVUCWebView.this.mPopupController != null) {
                    WVUCWebView.this.mPopupController.hide();
                }
            }
        };
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.wvfspManager = new WVFSPManager();
        this.wvh5PPManager = new WVH5PPManager(this);
        this.wvErrorManager = new WVErrorManager();
        this.pageTracker = new WVPageTracker();
        this.pid = "";
        this.uid = "";
        this.mIsStaticWebView = false;
        this.firstTimeLoad = true;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.isPreInit = false;
        this.context = context;
        TraceUtils.beginSection("WVUCWebView#init");
        init();
        TraceUtils.endSection();
    }

    public WVUCWebView(Context context, Map<String, String> map) {
        super(context, isUseSystemWebView(context));
        this.asyncApiProxy = null;
        this.bizCode = "";
        this.overrideBizId = null;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.taskQueue = new ArrayList();
        this.wpData = new WVWPData(this);
        this.statusBarImmersive = false;
        this.reportedFSP = false;
        this.mSpanWrapper = new SpanWrapper();
        this.mExternalContext = null;
        this.mPrefetchInfo = null;
        this.mTouchEventHandler = null;
        this.mWebViewContext = new WebViewContext(this);
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.cachedUrl = null;
        this.mPopupMenuTags = new String[]{WVLocalizationHelper.getLocalizedString("保存到相册")};
        this.mLongClickListener = null;
        this.useUrlConfig = false;
        this.mUseGlobalUrlConfig = GlobalConfig.getInstance().isUseGlobalUrlConfig();
        this.mAllowAllOpen = false;
        this.mPageLoadedCount = 0;
        this.isPreCreated = false;
        this.mWebViewPaused = false;
        this.mNeedReloadWhenOnResume = false;
        this.mEnableReportInjectJSCost = false;
        this.popupClickListener = new View.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WVUCWebView.this.mPopupMenuTags != null && WVUCWebView.this.mPopupMenuTags.length > 0 && WVUCWebView.this.mPopupMenuTags[0].equals(view.getTag())) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            ImageTool.saveImageToDCIM(WVUCWebView.this.context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                        } else if (WVCommonConfig.commonConfig.enableFixStoragePermission) {
                            PermissionUtil.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setBizName("windvane").setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).setShowRational(true).setRationalStr("“手机淘宝”想访问您的手机存储，为了把图片等资源保存到您的手机").execute();
                        } else {
                            PermissionProposer.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).execute();
                        }
                    } catch (Exception unused) {
                    }
                }
                if (WVUCWebView.this.mPopupController != null) {
                    WVUCWebView.this.mPopupController.hide();
                }
            }
        };
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.wvfspManager = new WVFSPManager();
        this.wvh5PPManager = new WVH5PPManager(this);
        this.wvErrorManager = new WVErrorManager();
        this.pageTracker = new WVPageTracker();
        this.pid = "";
        this.uid = "";
        this.mIsStaticWebView = false;
        this.firstTimeLoad = true;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.isPreInit = false;
        this.context = context;
        this.openTracingContextMap = map;
        init();
    }

    public static void staticInitializeOnce() {
        if (sStaticBlockedInitialized.compareAndSet(false, true)) {
            TraceUtils.beginSection("staticInitializeOnce");
            TaoLog.m19e(TAG, "staticInitializeOnce");
            UCCoreStartup.getInstance().initPreprocess();
            if (!WVCore.getInstance().isUCSupport()) {
                TaoLog.m22i(TAG, "compensate for uc core initialization");
                initUCCore();
            }
            TraceUtils.endSection();
        }
    }

    public void setPid(String str) {
        this.pid = str;
    }

    public WVUCWebView(Context context, @Nullable String str) {
        super(context, isUseSystemWebView(context));
        this.asyncApiProxy = null;
        this.bizCode = "";
        this.overrideBizId = null;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.taskQueue = new ArrayList();
        this.wpData = new WVWPData(this);
        this.statusBarImmersive = false;
        this.reportedFSP = false;
        this.mSpanWrapper = new SpanWrapper();
        this.mExternalContext = null;
        this.mPrefetchInfo = null;
        this.mTouchEventHandler = null;
        this.mWebViewContext = new WebViewContext(this);
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.cachedUrl = null;
        this.mPopupMenuTags = new String[]{WVLocalizationHelper.getLocalizedString("保存到相册")};
        this.mLongClickListener = null;
        this.useUrlConfig = false;
        this.mUseGlobalUrlConfig = GlobalConfig.getInstance().isUseGlobalUrlConfig();
        this.mAllowAllOpen = false;
        this.mPageLoadedCount = 0;
        this.isPreCreated = false;
        this.mWebViewPaused = false;
        this.mNeedReloadWhenOnResume = false;
        this.mEnableReportInjectJSCost = false;
        this.popupClickListener = new View.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WVUCWebView.this.mPopupMenuTags != null && WVUCWebView.this.mPopupMenuTags.length > 0 && WVUCWebView.this.mPopupMenuTags[0].equals(view.getTag())) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            ImageTool.saveImageToDCIM(WVUCWebView.this.context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                        } else if (WVCommonConfig.commonConfig.enableFixStoragePermission) {
                            PermissionUtil.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setBizName("windvane").setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).setShowRational(true).setRationalStr("“手机淘宝”想访问您的手机存储，为了把图片等资源保存到您的手机").execute();
                        } else {
                            PermissionProposer.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).execute();
                        }
                    } catch (Exception unused) {
                    }
                }
                if (WVUCWebView.this.mPopupController != null) {
                    WVUCWebView.this.mPopupController.hide();
                }
            }
        };
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.wvfspManager = new WVFSPManager();
        this.wvh5PPManager = new WVH5PPManager(this);
        this.wvErrorManager = new WVErrorManager();
        this.pageTracker = new WVPageTracker();
        this.pid = "";
        this.uid = "";
        this.mIsStaticWebView = false;
        this.firstTimeLoad = true;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.isPreInit = false;
        if (!TextUtils.isEmpty(str)) {
            this.pid = str;
        }
        this.context = context;
        init();
    }

    public void setPrefetchInfo(@NonNull PrefetchInfo prefetchInfo) {
        this.mPrefetchInfo = prefetchInfo;
    }

    public PrefetchInfo getPrefetchInfo() {
        return this.mPrefetchInfo;
    }

    public void setLongPressSaveImage(boolean z) {
        this.longPressSaveImage = z;
    }

    public Map<String, String> getOpenTracingContext() {
        return this.openTracingContextMap;
    }

    public void setOpenTracingContext(Map<String, String> map) {
        this.openTracingContextMap = map;
    }

    public FalcoSpan getFalcoSpan() {
        return this.containerSpan;
    }

    public void setFalcoSpan(FalcoSpan falcoSpan) {
        this.containerSpan = falcoSpan;
        UCLog.getInstance().getSpanWrapper().setFalcoSpan(falcoSpan);
        this.mSpanWrapper.setFalcoSpan(falcoSpan);
    }

    @Override // android.taobao.windvane.webview.IFullTrace
    public SpanWrapper getSpanWrapper() {
        return this.mSpanWrapper;
    }

    public void receiveJSMessageForFSP(long j) {
        this.wvfspManager.receiveJSMessage(j);
        this.pageTracker.onPageReceivedFSP(j);
    }

    public void receiveJSMessageForCustomizedFSP(long j) {
        this.pageTracker.onPageReceivedCustomizedFSP(j);
    }

    public void receiveJSMessageForCustomizedStage(long j, String str) {
        this.pageTracker.onPageReceivedCustomizedStage(j, str);
    }

    public void receiveJSMessageForFP(long j) {
        this.wvh5PPManager.receiveFPTime(j);
        this.pageTracker.onPageReceivedFP(j);
    }

    public void receiveJSMessageForTTI(long j) {
        this.wvh5PPManager.receiveTTITime(j);
        this.pageTracker.onPageReceivedTTI(j);
    }

    public void receiveOnProperty(JSONObject jSONObject) {
        this.pageTracker.onPageReceiveProperty(jSONObject);
    }

    public void receiveOnStage(String str) {
        this.pageTracker.onPageReceiveStage(str);
    }

    public boolean isLive() {
        return this.isLive;
    }

    public static void setUcCoreUrl(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        UC_CORE_URL = str;
    }

    public static int getFromType() {
        fromType = 70;
        if (WVCore.getInstance().isUCSupport()) {
            fromType = getUseTaobaoNetwork() ? 6 : 5;
        } else if (!mUseSystemWebView) {
            fromType = 71;
        }
        return fromType;
    }

    @Deprecated
    public static boolean getUCSDKSupport() {
        return WVCore.getInstance().isUCSupport();
    }

    public static void setUseSystemWebView(boolean z) {
        mUseSystemWebView = z;
        fromType = 70;
    }

    public static void setUseSystemWebViewOnce(boolean z) {
        mUseSystemWebViewOnce = z;
    }

    public static void setDegradeAliNetwork(boolean z) {
        mDegradeAliNetwork = z;
    }

    public static boolean getDegradeAliNetwork() {
        return mDegradeAliNetwork;
    }

    public static boolean getUseTaobaoNetwork() {
        return WVCore.getInstance().isUCSupport() && mUseAliNetwork;
    }

    public static void setUseTaobaoNetwork(boolean z) {
        mUseAliNetwork = z;
    }

    @Deprecated
    public static void setCoreEventCallback(CoreEventCallback coreEventCallback2) {
        coreEventCallback = coreEventCallback2;
    }

    public static void onUCMCoreInitFailed(UCKnownException uCKnownException) {
        String message;
        Throwable rootCause;
        sCoreFailed = true;
        if (uCKnownException == null) {
            message = "";
        } else {
            sCoreFailedCode = uCKnownException.errCode();
            sCoreFailedMsg = uCKnownException.getMessage();
            message = sCoreFailedMsg;
            if (TextUtils.isEmpty(message) && (rootCause = uCKnownException.getRootCause()) != null) {
                message = rootCause.getMessage();
            }
        }
        TaoLog.m19e(TAG, "onUCMCoreInitFailed,code:" + sCoreFailedCode + ",msg:" + sCoreFailedMsg);
        WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(CoreEventCallbackResult.result(3, "uc core init failed, code:" + sCoreFailedCode + ", msg:" + message));
    }

    public static void onUCMCoreDownloadIntercepted() {
        TaoLog.m22i(TAG, "UCSDK init onUCMCoreDownloadIntercepted");
        sCoreInitialized.set(false);
        shouldUCLibInit.set(false);
        WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(CoreEventCallbackResult.result(3, "uc core download intercepted"));
    }

    public static void onUCMCoreSwitched(Context context, long j, IRunningCoreInfo iRunningCoreInfo) {
        WVMonitorInterface wvMonitorInterface;
        TaoLog.m22i(TAG, "UCSDK init onUCMCoreSwitched: " + WebView.getCoreType());
        if (WVCore.getInstance().isUCSupport() || WebView.getCoreType() != 3) {
            return;
        }
        TaoLog.m22i(TAG, "CorePreparedCallback   isUCSDKSupport = true");
        WVCore.getInstance().setUCSupport(true);
        if (mUseAliNetwork) {
            INetworkHostingService.Instance.set(new AliNetworkHostingService(context));
        }
        sCoreFailed = false;
        sCoreFailedCode = 0;
        sCoreFailedMsg = null;
        if (coreEventCallback != null) {
            WVCoreSettings.getInstance().setCoreEventCallback(coreEventCallback);
        }
        boolean z = WVCommonConfig.commonConfig.enablePrioritizeCoreEventCallback;
        if (z) {
            TraceUtils.beginSection("onUCMCoreSwitched-callback1");
            WVCoreSettings.getInstance().notifyCoreEventCallback2Success();
            TraceUtils.endSection();
        }
        TraceUtils.beginSection("onUCMCoreSwitched-callback2");
        if (WVCoreSettings.getInstance().coreEventCallbacks != null) {
            Iterator<CoreEventCallback> it = WVCoreSettings.getInstance().coreEventCallbacks.iterator();
            while (it.hasNext()) {
                it.next().onUCCorePrepared();
            }
        }
        TraceUtils.endSection();
        if (!z) {
            WVCoreSettings.getInstance().notifyCoreEventCallback2Success();
        }
        WVCommonConfig.getInstance();
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableThreadWatchdog) {
            UCCoreController.registerThreadANRCallback(UCLog.getInstance().getSpanWrapper());
        }
        new UCHAManager().initHAParam(GlobalConfig.getInstance().getUcHASettings());
        TaoLog.m19e(TAG, "onUCMCoreSwitched init ExtImgDecoder");
        if (!(context instanceof Application)) {
            context = context.getApplicationContext();
        }
        Application application = (Application) context;
        if (wVCommonConfigData.enableChangeImageAccept) {
            AtomicBoolean atomicBoolean = sNetworkDelegateSet;
            if (!atomicBoolean.get() && application != null && atomicBoolean.compareAndSet(false, true)) {
                TaoLog.m19e(TAG, "set WVNetworkDelegate");
                INetworkDelegate.Instance.set(1, new WVNetworkDelegate(application));
            }
        }
        if (!GlobalExperimentManager.isFeatureEnabled("wvDisableWebViewWarmup")) {
            ExtImgDecoder.getInstance().init(GlobalConfig.context);
        }
        if (wVCommonConfigData.enableFixMonitorNpe && (wvMonitorInterface = WVMonitorService.getWvMonitorInterface()) != null) {
            wvMonitorInterface.commitCoreInitTime(System.currentTimeMillis() - j, String.valueOf(wVCommonConfigData.initUCCorePolicy));
        }
        WVEventService.getInstance().onEvent(ErrorCode.SERVER_DATA_ERROR);
        if (!GlobalConfig.getInstance().needSpeed()) {
            WVThreadPool.getInstance().execute(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.3
                @Override // java.lang.Runnable
                public void run() {
                    WVUCWebView.initServiceWorkerClient();
                }
            });
        }
        UCSetupService.initUCPlayerByDownload(GlobalConfig.context, UC_PLAYER_URL);
        commitUCCoreReuseInfo(iRunningCoreInfo);
        addUCCoreInfoToMotu(iRunningCoreInfo);
    }

    private static void commitUCCoreReuseInfo(IRunningCoreInfo iRunningCoreInfo) {
        if (iRunningCoreInfo == null) {
            return;
        }
        String strVersion = iRunningCoreInfo.coreVersion() != null ? iRunningCoreInfo.coreVersion().version() : null;
        if (iRunningCoreInfo.isReUsed()) {
            AppMonitorUtil.commitSuccess("CoreReuse", strVersion);
        } else {
            AppMonitorUtil.commitFail("CoreReuse", -1, strVersion, null);
        }
    }

    private static void addUCCoreInfoToMotu(IRunningCoreInfo iRunningCoreInfo) {
        ICrashReportAdapter iCrashReportAdapter;
        try {
            if (!WVCommonConfig.commonConfig.enableAddUcCoreInfoToCrash || (iCrashReportAdapter = (ICrashReportAdapter) WVAdapterManager.getInstance().getAdapter(ICrashReportAdapter.class)) == null) {
                return;
            }
            iCrashReportAdapter.addHeaderInfo("uc_core_first_used", String.valueOf(iRunningCoreInfo.isFirstUsed()));
            iCrashReportAdapter.addHeaderInfo("uc_core_is_reused", String.valueOf(iRunningCoreInfo.isReUsed()));
            iCrashReportAdapter.addHeaderInfo("uc_core_path", iRunningCoreInfo.path());
            iCrashReportAdapter.addHeaderInfo("uc_core_lib_path", iRunningCoreInfo.libPath());
        } catch (Throwable th) {
            TaoLog.m20e(TAG, "add uc core info to motu fail", th, new Object[0]);
        }
    }

    public static boolean initUCLIb(Context context) {
        if (shouldUCLibInit.get()) {
            if (context == null) {
                return false;
            }
            return initUCLIb(null, context.getApplicationContext());
        }
        RuntimeException runtimeException = new RuntimeException("init uclib outer");
        runtimeException.fillInStackTrace();
        TaoLog.m19e(TAG, runtimeException.getStackTrace()[0].toString() + "\n" + runtimeException.getStackTrace()[1].toString() + "\n" + runtimeException.getStackTrace()[2].toString());
        return false;
    }

    public static boolean initUCLIb(String[] strArr, Context context) {
        UCLog uCLog = UCLog.getInstance();
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        uCLog.init(wVCommonConfigData.openLog);
        setUseSystemWebView(wVCommonConfigData.useSystemWebView);
        TaoLog.m17d(TAG, "UCSDK initUCLib UseSystemWebView " + mUseSystemWebView);
        if (WVCore.getInstance().isUCSupport()) {
            return true;
        }
        try {
            setUcCoreUrl(wVCommonConfigData.ucCoreUrl);
            if (strArr == null && EnvUtil.isTaobao()) {
                strArr = WindVaneSDKForTB.TB_UC_SDK_APP_KEY_SEC;
            }
            if (UCSetupService.isU4MultiProcess(context)) {
                WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(CoreEventCallbackResult.result(5, "uc core process no need init"));
                return false;
            }
            TraceUtils.beginSection("configInitSettings");
            UCSetupService.configInitSettings(context);
            TraceUtils.endSection();
            String str = UCSoSettings.getInstance().UC_CORE_TYPE;
            Object[] objArr = new Object[2];
            objArr[0] = "thick".equals(str) ? "厚" : "thin".equals(str) ? "薄" : "海外薄";
            objArr[1] = "true".equals(UCSoSettings.getInstance().UC_DEBUGGABLE) ? "" : "不";
            String str2 = String.format("%s集成、%s可调试内核", objArr);
            if (WVCore.getInstance().innerSo(context)) {
                TaoLog.m19e(TAG, "当前内置" + str2);
                UCSetupService.initU4ByCompressedLib(context, strArr, UCCoreStartup.ucCore7ZFilePath(context));
                return !mUseSystemWebView;
            }
            String ucLibDir = GlobalConfig.getInstance().getUcLibDir();
            if (!TextUtils.isEmpty(ucLibDir)) {
                TaoLog.m19e(TAG, "当前已解压" + str2);
                UCSetupService.initU4ByExtractedDir(context, strArr, ucLibDir);
                return !mUseSystemWebView;
            }
            String str3 = UC_CORE_REMOTE_SO_PATH;
            if (!TextUtils.isEmpty(str3)) {
                TaoLog.m19e(TAG, "当前远程化SO" + str2);
                TaoLog.m19e(TAG, "当前远程化SO路径：" + str3);
                File file = new File(str3);
                if (file.isFile()) {
                    TaoLog.m19e(TAG, "kernel file, " + str2 + ", localPath=" + str3);
                    UCSetupService.initU4ByCompressedLib(context, strArr, str3);
                } else if (file.isDirectory()) {
                    TaoLog.m19e(TAG, "kernel dir, " + str2 + ", localPath=" + str3);
                    UCSetupService.initU4ByExtractedDir(context, strArr, str3);
                }
                return !mUseSystemWebView;
            }
            if (TextUtils.isEmpty(UC_CORE_URL)) {
                new AndroidRuntimeException("neither inner so, remote so, nor download so").printStackTrace();
                if (WVUCUtils.is64Bit()) {
                    sCoreFailedCode = 300764;
                } else {
                    sCoreFailedCode = 300732;
                }
                WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(CoreEventCallbackResult.result(6, "neither inner so, remote so, nor download so"));
                return false;
            }
            TaoLog.m19e(TAG, "当前下载" + str2);
            UCSetupService.initU4ByDownload(context, strArr, UC_CORE_URL);
            return !mUseSystemWebView;
        } catch (Exception e) {
            TaoLog.m19e(TAG, "UCCore init fail " + e.getMessage());
            WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(CoreEventCallbackResult.result(8, e.getMessage()));
            return false;
        }
    }

    public boolean isCurrentU4() {
        return getCurrentViewCoreType() == 3;
    }

    @Override // com.p1574uc.webview.export.WebView, com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public boolean coreOverScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        Boolean boolCoreOverScrollBy;
        TouchEventHandler touchEventHandler = this.mTouchEventHandler;
        if (touchEventHandler != null && (boolCoreOverScrollBy = touchEventHandler.coreOverScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z)) != null) {
            return boolCoreOverScrollBy.booleanValue();
        }
        return super.coreOverScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    public void updateCurId() {
        if (TextUtils.isEmpty(this.uid)) {
            this.uid = "" + InterfaceC0121ID.f9id.addAndGet(1);
            return;
        }
        this.uid += "_" + InterfaceC0121ID.subId.addAndGet(1);
    }

    @Override // android.taobao.windvane.p003id.InterfaceC0121ID
    public String getCurId() {
        if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
            return this.pageTracker.getPageIdentifier();
        }
        return "WVUC_" + this.uid;
    }

    public String getPId() {
        return this.pid;
    }

    public static boolean isNeedCookie(String str) {
        Matcher matcher;
        try {
            Pattern pattern2 = pattern;
            if (pattern2 == null || (matcher = pattern2.matcher(str)) == null) {
                return true;
            }
            return !matcher.matches();
        } catch (Exception e) {
            TaoLog.m19e(TAG, "Pattern complile Exception" + e.getMessage());
            return true;
        }
    }

    public WVUCWebView(Context context, boolean z) {
        super(context, isUseSystemWebView(context));
        this.asyncApiProxy = null;
        this.bizCode = "";
        this.overrideBizId = null;
        this.flag4commit = false;
        this.isLive = false;
        this.mIsCoreDestroy = false;
        this.isRealDestroyed = false;
        this.aliRequestAdapter = null;
        this.taskQueue = new ArrayList();
        this.wpData = new WVWPData(this);
        this.statusBarImmersive = false;
        this.reportedFSP = false;
        this.mSpanWrapper = new SpanWrapper();
        this.mExternalContext = null;
        this.mPrefetchInfo = null;
        this.mTouchEventHandler = null;
        this.mWebViewContext = new WebViewContext(this);
        this.wvSecurityFilter = null;
        this.jsPatchListener = null;
        this.mHandler = null;
        this.supportDownload = true;
        this.mWvNativeCallbackId = 1000;
        this.dataOnActive = null;
        this.longPressSaveImage = true;
        this.ucParam = "";
        this.currentUrl = null;
        this.cachedUrl = null;
        this.mPopupMenuTags = new String[]{WVLocalizationHelper.getLocalizedString("保存到相册")};
        this.mLongClickListener = null;
        this.useUrlConfig = false;
        this.mUseGlobalUrlConfig = GlobalConfig.getInstance().isUseGlobalUrlConfig();
        this.mAllowAllOpen = false;
        this.mPageLoadedCount = 0;
        this.isPreCreated = false;
        this.mWebViewPaused = false;
        this.mNeedReloadWhenOnResume = false;
        this.mEnableReportInjectJSCost = false;
        this.popupClickListener = new View.OnClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (WVUCWebView.this.mPopupMenuTags != null && WVUCWebView.this.mPopupMenuTags.length > 0 && WVUCWebView.this.mPopupMenuTags[0].equals(view.getTag())) {
                    try {
                        if (Build.VERSION.SDK_INT >= 30) {
                            ImageTool.saveImageToDCIM(WVUCWebView.this.context.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                        } else if (WVCommonConfig.commonConfig.enableFixStoragePermission) {
                            PermissionUtil.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setBizName("windvane").setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).setShowRational(true).setRationalStr("“手机淘宝”想访问您的手机存储，为了把图片等资源保存到您的手机").execute();
                        } else {
                            PermissionProposer.buildPermissionTask(WVUCWebView.this.context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.4
                                @Override // java.lang.Runnable
                                public void run() {
                                    Context context2 = WVUCWebView.this.context;
                                    if (context2 == null) {
                                        return;
                                    }
                                    ImageTool.saveImageToDCIM(context2.getApplicationContext(), WVUCWebView.this.mImageUrl, WVUCWebView.this.mHandler);
                                }
                            }).setTaskOnPermissionDenied(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.1.3
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.this.mHandler.sendEmptyMessage(405);
                                }
                            }).execute();
                        }
                    } catch (Exception unused) {
                    }
                }
                if (WVUCWebView.this.mPopupController != null) {
                    WVUCWebView.this.mPopupController.hide();
                }
            }
        };
        this.wvUIModel = null;
        this.onErrorTime = 0L;
        this.wvfspManager = new WVFSPManager();
        this.wvh5PPManager = new WVH5PPManager(this);
        this.wvErrorManager = new WVErrorManager();
        this.pageTracker = new WVPageTracker();
        this.pid = "";
        this.uid = "";
        this.mIsStaticWebView = false;
        this.firstTimeLoad = true;
        this.isUser = true;
        this.mEventSparseArray = new SparseArray<>();
        this.mH5MonitorCache = null;
        this.mPageStart = 0L;
        this.injectJs = new StringBuilder("javascript:");
        this.isPreInit = false;
        this.context = context;
        this.mIsStaticWebView = z;
        if (WVMonitorService.getWvMonitorInterface() != null) {
            WVMonitorService.getWvMonitorInterface().WebViewWrapType(context.getClass().getSimpleName());
        }
        if (z) {
            setWebViewClient(new WVUCWebViewClient(context));
            setWebChromeClient(new WVUCWebChromeClient(context));
            UCExtension uCExtension = getUCExtension();
            if (uCExtension != null) {
                uCExtension.setClient(new WVUCClient(this));
                return;
            }
            return;
        }
        init();
    }

    public boolean isStaticWebView() {
        return this.mIsStaticWebView;
    }

    public static boolean isWebViewMultiProcessEnabled() {
        return WVUCCoreConfig.configData.webMultiPolicy > 0;
    }

    public Context getCurrentContext() {
        return _getContext();
    }

    @Override // com.p1574uc.webview.export.WebView
    public void postUrl(String str, byte[] bArr) {
        if (str == null) {
            return;
        }
        if (WVUrlUtil.isCommonUrl(str) && WVServerConfig.isBlackUrl(str, this)) {
            String forbiddenDomainRedirectURL = WVURLConfig.getInstance().getForbiddenDomainRedirectURL();
            if (TextUtils.isEmpty(forbiddenDomainRedirectURL)) {
                HashMap map = new HashMap(2);
                map.put("cause", "POST_ACCESS_FORBIDDEN");
                map.put("url", str);
                onMessage(402, map);
                return;
            }
            try {
                loadUrl(forbiddenDomainRedirectURL);
                return;
            } catch (Exception e) {
                TaoLog.m19e(TAG, e.getMessage());
                return;
            }
        }
        if (WVURLFilter.doFilter(str, this.context, this)) {
            TaoLog.m19e(TAG, "postUrl filter url=" + str);
            AppMonitorUtil.commitFail("UrlConfigFilterType", 2, "WVUCWebView.loadUrl", str);
            return;
        }
        WVSchemeInterceptService.getWVSchemeIntercepter();
        this.wpData.setPageCurrentStatus("postUrl");
        try {
            UCNetworkDelegate.getInstance().onUrlChange(this, str);
            TaoLog.m22i(TAG, "postUrl : " + str);
            commitLoadUrl(str, 3);
            super.postUrl(str, bArr);
        } catch (Exception e2) {
            TaoLog.m19e(TAG, e2.getMessage());
        }
        setCachedUrl(str);
    }

    @Override // com.p1574uc.webview.export.WebView
    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        WVGlobalState.markLoadUrl();
        if (TaoLog.getLogStatus()) {
            TaoLog.m19e(TAG, "loadDataWithBaseURL: baseUrl=" + str);
        }
        AbilityEnv abilityEnv = this.mAbilityEnv;
        if (abilityEnv != null) {
            Context context = this.context;
            if (context instanceof MutableContextWrapper) {
                abilityEnv.withContext(((MutableContextWrapper) context).getBaseContext());
            }
        }
        super.loadDataWithBaseURL(str, str2, str3, str4, str5);
    }

    @Override // com.p1574uc.webview.export.WebView, android.taobao.windvane.webview.IWVWebView
    public void loadUrl(String str) {
        if (str == null) {
            return;
        }
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableAppDevTools) {
            String str2 = DevTools.BACK_END_JS;
            if (!TextUtils.isEmpty(str2)) {
                injectJsEarly(str2);
            }
            String str3 = DevTools.INJECTED_JS;
            if (!TextUtils.isEmpty(str3)) {
                injectJsEarly(str3);
            }
        }
        if (this.mEnableReportInjectJSCost) {
            injectJsEarly("!function(){\"use strict\";!function(_){if(_&&_.__injected_script_start&&(_.__injected_script_end=Date.now(),_.__windvane__&&_.__windvane__.call)){var n=function(){};setTimeout((function(){_.__windvane__.call(\"WVPerformance.onStage\",{stage:{H5_INJECT_JS_START:_.__injected_script_start,H5_INJECT_JS_END:_.__injected_script_end}},n,n)}),100)}}(window)}();\n");
        }
        AbilityEnv abilityEnv = this.mAbilityEnv;
        if (abilityEnv != null) {
            Context context = this.context;
            if (context instanceof MutableContextWrapper) {
                abilityEnv.withContext(((MutableContextWrapper) context).getBaseContext());
            }
        }
        this.mSpanWrapper.log("loadUrl: " + str);
        this.wpData.timeLoadurl = System.currentTimeMillis();
        if (this.mIsCoreDestroy) {
            WVCommonConfig.getInstance();
            if (wVCommonConfigData.disallowCallAfterDestroy) {
                AppMonitorUtil.commitFail("callAfterDestroy", 1, CommonUtils.getStackTrace(new Exception().fillInStackTrace()), str);
                TaoLog.m19e(TAG, "callAfterDestroy forbid");
                return;
            }
        }
        WVCommonConfig.getInstance();
        if (!TextUtils.isEmpty(wVCommonConfigData.meetingPattern)) {
            WVCommonConfig.getInstance();
            if (str.matches(wVCommonConfigData.meetingPattern)) {
                if (this.overrideBizId == null) {
                    setOverrideBizCode("meeting");
                } else {
                    setOverrideBizCode(this.overrideBizId + "&meeting");
                }
            }
        }
        if (WVUrlUtil.isCommonUrl(str)) {
            if (WVServerConfig.isBlackUrl(str, this)) {
                String forbiddenDomainRedirectURL = WVDomainConfig.getInstance().getForbiddenDomainRedirectURL();
                if (TextUtils.isEmpty(forbiddenDomainRedirectURL)) {
                    HashMap map = new HashMap(2);
                    map.put("cause", "GET_ACCESS_FORBIDDEN");
                    map.put("url", str);
                    onMessage(402, map);
                    return;
                }
                try {
                    super.loadUrl(forbiddenDomainRedirectURL);
                    return;
                } catch (Exception e) {
                    TaoLog.m19e(TAG, e.getMessage());
                    return;
                }
            }
            if (WVURLFilter.doFilter(str, this.context, this)) {
                TaoLog.m19e(TAG, "loadUrl filter url=" + str);
                AppMonitorUtil.commitFail("UrlConfigFilterType", 1, "WVUCWebView.loadUrl", str);
                return;
            }
            try {
                HashMap map2 = new HashMap();
                map2.put("userAgent", getUserAgentString());
                String strPrefetchData = WMLPrefetch.getInstance().prefetchData(str, map2);
                if (!TextUtils.isEmpty(strPrefetchData)) {
                    str = strPrefetchData;
                }
            } catch (Throwable th) {
                TaoLog.m19e(TAG, "failed to call prefetch: " + th.getMessage());
                th.getStackTrace();
            }
            if (getCurrentViewCoreType() == 3) {
                tryPrcacheDocument(str);
            }
        } else if (!TextUtils.isEmpty(str) && !str.startsWith("javascript:") && !str.startsWith("about:")) {
            AppMonitorUtil.commitFail("NoHttpLoad", 1, null, str);
        }
        String strHandleUrlSchema = handleUrlSchema(str);
        if (!TextUtils.isEmpty(strHandleUrlSchema) && !strHandleUrlSchema.startsWith("javascript:") && !strHandleUrlSchema.startsWith("about:")) {
            if (this.firstTimeLoad && !strHandleUrlSchema.contains("_wv_preload=true")) {
                this.wvh5PPManager.pageDidLoadRequest();
                TaoLog.m17d(TAG, "pageDidLoadRequest " + getCurId() + " this=" + this + " loadUrl::" + strHandleUrlSchema);
                this.firstTimeLoad = false;
            }
            this.wvh5PPManager.receiveHtmlUrl(strHandleUrlSchema);
            this.pageTracker.setPid(this.pid);
            this.pageTracker.loadUrl(strHandleUrlSchema);
            this.wpData.setPageCurrentStatus("loadUrl");
            try {
                String queryParameter = Uri.parse(strHandleUrlSchema).getQueryParameter("_wvPgName");
                if (!TextUtils.isEmpty(queryParameter)) {
                    setFalcoPageName(queryParameter);
                }
            } catch (Throwable th2) {
                TaoLog.m19e(TAG, CommonUtils.getStackTrace(th2));
            }
        }
        try {
            UCNetworkDelegate.getInstance().onUrlChange(this, strHandleUrlSchema);
            TaoLog.m17d(TAG, getCurId() + " this=" + this + " loadUrl:: " + strHandleUrlSchema);
            if (WVCommonConfig.commonConfig.enableFixNativeCallVerification) {
                this.currentUrl = strHandleUrlSchema;
            }
            commitLoadUrl(strHandleUrlSchema, 1);
            WVGlobalState.markLoadUrl();
            super.loadUrl(strHandleUrlSchema);
        } catch (Exception e2) {
            TaoLog.m19e(TAG, e2.getMessage());
        }
        setCachedUrl(strHandleUrlSchema);
    }

    @Override // com.p1574uc.webview.export.WebView
    public void loadUrl(String str, Map<String, String> map) {
        AbilityEnv abilityEnv = this.mAbilityEnv;
        if (abilityEnv != null) {
            Context context = this.context;
            if (context instanceof MutableContextWrapper) {
                abilityEnv.withContext(((MutableContextWrapper) context).getBaseContext());
            }
        }
        String strHandleUrlSchema = handleUrlSchema(str);
        commitLoadUrl(strHandleUrlSchema, 2);
        WVGlobalState.markLoadUrl();
        super.loadUrl(strHandleUrlSchema, map);
        setCachedUrl(strHandleUrlSchema);
    }

    @Override // com.p1574uc.webview.export.WebView
    public void loadData(String str, String str2, String str3) {
        AbilityEnv abilityEnv = this.mAbilityEnv;
        if (abilityEnv != null) {
            Context context = this.context;
            if (context instanceof MutableContextWrapper) {
                abilityEnv.withContext(((MutableContextWrapper) context).getBaseContext());
            }
        }
        super.loadData(str, str2, str3);
    }

    @Override // com.p1574uc.webview.export.WebView
    public void loadHtmlData(String str, String str2) {
        AbilityEnv abilityEnv = this.mAbilityEnv;
        if (abilityEnv != null) {
            Context context = this.context;
            if (context instanceof MutableContextWrapper) {
                abilityEnv.withContext(((MutableContextWrapper) context).getBaseContext());
            }
        }
        super.loadHtmlData(str, str2);
    }

    private String handleUrlSchema(String str) {
        if (!TextUtils.isEmpty(str) && !str.startsWith("javascript:") && !str.startsWith("about:") && !str.startsWith("https://")) {
            boolean zIsInHttpUrlWhiteList = isInHttpUrlWhiteList(str);
            if (zIsInHttpUrlWhiteList && str.startsWith("//")) {
                RVLLog.build(RVLLevel.Error, "WindVane/Page").event("invalid_scheme").append("url", str).done();
                return str.replaceFirst("//", "http://");
            }
            if (WVCommonConfig.commonConfig.enableWebviewLoadUrlSchema && !zIsInHttpUrlWhiteList) {
                WVSchemeInterceptService.getWVSchemeIntercepter();
            }
        }
        return str;
    }

    private boolean isInHttpUrlWhiteList(String str) {
        String[] strArrSplit;
        String str2 = WVCommonConfig.commonConfig.httpUrlWhiteList;
        if (!TextUtils.isEmpty(str2) && (strArrSplit = str2.split(SymbolExpUtil.SYMBOL_COMMA)) != null && strArrSplit.length != 0) {
            try {
                for (String str3 : strArrSplit) {
                    if (str.startsWith("//" + str3)) {
                        return true;
                    }
                }
            } catch (Exception e) {
                TaoLog.m20e(TAG, "url parse fail", e, new Object[0]);
            }
        }
        return false;
    }

    private void commitLoadUrl(String str, int i) {
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableReportHttpSchemaUrl && str != null && (str.startsWith("//") || str.startsWith("http://"))) {
            AppMonitorUtil.commitFail("loadHttpUrl", i, getContextName(), str);
        }
        if (!wVCommonConfigData.enableReportLoadUrl || str == null) {
            return;
        }
        AppMonitorUtil.commitFail("loadUrl", i, getContextName(), str);
    }

    private String getContextName() {
        Context context_getContext = _getContext();
        if (context_getContext != null) {
            return context_getContext.getClass().getName();
        }
        return "";
    }

    private void tryPrcacheDocument(String str) {
        if (WVUCPrecacheManager.getInstance().canPrecacheDoc(str) && this.webViewClient != null) {
            WebResourceResponse webResourceResponseShouldInterceptRequest = this.webViewClient.shouldInterceptRequest(this, new WebResourceRequest(str, new HashMap()));
            if (webResourceResponseShouldInterceptRequest != null) {
                HashMap map = new HashMap();
                map.put(str, webResourceResponseShouldInterceptRequest);
                HashMap map2 = new HashMap();
                map2.put("maxAge", "10");
                map2.put("ignoreQuery", "0");
                StorageUtils.precacheResources(map, map2);
                return;
            }
            WVUCPrecacheManager.getInstance().addPrecacheDoc(str);
        }
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void refresh() {
        reload();
    }

    public void refreshWhenForeground() {
        if (WVCommonConfig.commonConfig.enableReloadInForeground) {
            if (this.mWebViewPaused) {
                this.mNeedReloadWhenOnResume = true;
                return;
            } else {
                reload();
                return;
            }
        }
        reload();
    }

    private void refreshIfNeeded() {
        if (this.mNeedReloadWhenOnResume) {
            reload();
            this.mNeedReloadWhenOnResume = false;
        }
    }

    @Override // com.p1574uc.webview.export.WebView
    public void reload() {
        try {
            HashMap map = new HashMap();
            map.put("userAgent", getUserAgentString());
            WMLPrefetch.getInstance().prefetchData(getCurrentUrl(), map);
        } catch (Throwable th) {
            TaoLog.m19e(TAG, "failed to call prefetch: " + th.getMessage());
            th.printStackTrace();
        }
        super.reload();
    }

    @Override // com.p1574uc.webview.export.WebView, android.taobao.windvane.webview.IWVWebView
    public String getUrl() {
        return getCurrentUrl();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public boolean back() {
        if (!canGoBack()) {
            return false;
        }
        String url = getUrl();
        GreyPageManager greyPageManager = GreyPageManager.getInstance();
        if (!TextUtils.isEmpty(url) && greyPageManager != null) {
            greyPageManager.remove(url);
        }
        goBack();
        int i = this.mPageLoadedCount;
        if (i > 0) {
            this.mPageLoadedCount = i - 1;
        } else {
            TaoLog.m19e(TAG, "back pressed, mPageLoadedCount=" + this.mPageLoadedCount);
        }
        return true;
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    private void init() {
        String str;
        updateCurId();
        TaoLog.m19e(TAG, "uc webview init ");
        JSAPIManager.getInstance().register();
        WVEmbedInitializer.init();
        FalcoSpan falcoSpanMakeSpanChildOf = FullTraceUtils.makeSpanChildOf("windvanePage", "H5Page", this.isPreInit ? null : getOpenTracingContext());
        this.containerSpan = falcoSpanMakeSpanChildOf;
        setFalcoSpan(falcoSpanMakeSpanChildOf);
        try {
            IAPMAdapter iAPMAdapter = (IAPMAdapter) WVAdapterManager.getInstance().getAdapter(IAPMAdapter.class);
            if (iAPMAdapter != null) {
                setTag(iAPMAdapter.getAPMViewTokenKey(), iAPMAdapter.getAPMInvalidViewToken());
                setTag(iAPMAdapter.getViewManualCalculateKey(), Boolean.TRUE);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        int i = webviewIndentifier + 1;
        webviewIndentifier = i;
        this.pageTracker.setWebViewIdentifier(i);
        this.wvh5PPManager.webViewDidStartInit();
        this.pageTracker.initStart(this, this);
        if (!sCoreInitialized.get()) {
            TaoLog.m19e(TAG, "uc compensation initialization");
            sForegroundInitUC = true;
            initUCCore();
        }
        if (WVMonitorService.getWvMonitorInterface() != null) {
            WVMonitorService.getWvMonitorInterface().WebViewWrapType(_getContext().getClass().getSimpleName());
        }
        this.mIsCoreDestroy = false;
        if (!WVCommonConfig.commonConfig.enableOptimizeContentDescription) {
            setContentDescription(TAG);
        }
        this.mHandler = new Handler(Looper.getMainLooper(), this);
        if (TextUtils.equals("true", UCSoSettings.getInstance().UC_DEBUGGABLE)) {
            try {
                if (WVCore.getInstance().isUCStartInit()) {
                    WebView.setWebContentsDebuggingEnabled(true);
                }
                android.webkit.WebView.setWebContentsDebuggingEnabled(true);
            } catch (Exception e) {
                TaoLog.m26w(TAG, "WebView.setWebContentsDebuggingEnabled failed", e, new Object[0]);
            }
        }
        this.isLive = true;
        WVCommonConfig.getInstance();
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        setUseTaobaoNetwork(!mDegradeAliNetwork && wVCommonConfigData.ucsdk_alinetwork_rate > Math.random());
        TaoLog.m17d(TAG, "Webview init setUseTaobaoNetwork =" + getUseTaobaoNetwork());
        try {
            WVCommonConfig.getInstance();
            if (!TextUtils.isEmpty(wVCommonConfigData.cookieUrlRule)) {
                pattern = Pattern.compile(wVCommonConfigData.cookieUrlRule);
            }
        } catch (Exception e2) {
            TaoLog.m19e(TAG, "Pattern complile Exception" + e2.getMessage());
        }
        WVRenderPolicy.disableAccessibility(this.context);
        configSettings();
        if (getCurrentViewCoreType() == 3) {
            TaoLog.m19e(TAG, "core type: U4");
            WVCore.getInstance().setUCSupport(true);
            UCSetupService.configGlobalSettings();
            WVCommonConfigData wVCommonConfigData2 = WVCommonConfig.commonConfig;
            if (wVCommonConfigData2.enableUCMaxCacheSizeV2 && !sIsSetHttpCacheSize && Looper.myLooper() == Looper.getMainLooper()) {
                StorageUtils.setHttpCacheMaxSize(wVCommonConfigData2.ucMaxCacheSizeByte, null);
                sIsSetHttpCacheSize = true;
                RVLLog.log(RVLLevel.Info, "WindVane/Cache", "Set HttpCache Max Size:" + wVCommonConfigData2.ucMaxCacheSizeByte);
            }
            if (EnvUtil.isAppDebug()) {
                StorageUtils.computeHttpCacheSize(new ValueCallback<Long>() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.4
                    @Override // android.webkit.ValueCallback
                    public void onReceiveValue(Long l) {
                        RVLLog.log(RVLLevel.Info, "WindVane/Cache", "GetHttpCacheSize:" + l);
                    }
                });
            }
            AppMonitorUtil.commitSuccess("WebViewCoreType", "");
        } else {
            TaoLog.m19e(TAG, "core type: Android");
            if (WVCommonConfig.commonConfig.useSystemWebView) {
                str = "forceSystem";
            } else if (WVCore.getInstance().isUCSupport()) {
                str = "successInit";
            } else if (sCoreFailed) {
                str = "core_" + sCoreFailedCode;
            } else if (WVUCRemoteFetcher.hasUCRemoteLocal()) {
                str = "notDoUCInitOrUCIniting";
            } else if (sFetchFailed) {
                str = "fetchFail_" + sFetchFailCode;
            } else if (sCoreInitialized.get()) {
                str = "notDownloaded";
            } else {
                str = "coreNotInit";
            }
            AppMonitorUtil.commitFail("WebViewCoreType", getCurrentViewCoreType(), str, CommonUtils.getProcessName(this.context));
            TaoLog.m19e(TAG, "WebViewCoreTypeByPV coreType=" + getCurrentViewCoreType() + " errorMsg=" + str + " process=" + CommonUtils.getProcessName(this.context));
        }
        if (getCurrentViewCoreType() == 3) {
            ExtImgDecoder.getInstance().init(this.context);
        }
        WVWPManager.getInstance().onViewInit(hashCode(), this.wpData);
        setWebViewClient(new WVUCWebViewClient(this.context));
        setWebChromeClient(new WVUCWebChromeClient(this.context));
        UCExtension uCExtension = getUCExtension();
        if (uCExtension != null) {
            uCExtension.setClient(new WVUCClient(this));
        }
        this.wvUIModel = new WVUIModel(_getContext(), this);
        WVJsBridge.getInstance().init();
        this.entryManager = new WVPluginEntryManager(this.context, this, this);
        WVAppEvent wVAppEvent = new WVAppEvent();
        wVAppEvent.initialize(_getContext(), this);
        addJsObject("AppEvent", wVAppEvent);
        if (!initedJSBridge) {
            WVPluginManager.registerPlugin("WVFullTrace", WVFullTrace.class);
            WVPluginManager.registerPlugin("WVFalco", WVFalco.class);
            if (WVCommonConfig.commonConfig.enableMegaBridge) {
                WVPluginManager.registerPlugin("WVMega", WVMega.class);
            }
            initedJSBridge = true;
        }
        this.wvSecurityFilter = new WVSecurityFilter();
        WVEventService.getInstance().addEventListener(this.wvSecurityFilter, WVEventService.WV_FORWARD_EVENT);
        this.jsPatchListener = new WVJsPatchListener(this);
        WVEventService.getInstance().addEventListener(this.jsPatchListener, WVEventService.WV_BACKWARD_EVENT);
        View.OnLongClickListener onLongClickListener = new View.OnLongClickListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.5
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View view) {
                try {
                    WebView.HitTestResult hitTestResult = WVUCWebView.this.getHitTestResult();
                    if (hitTestResult == null || !WVUCWebView.this.longPressSaveImage) {
                        return false;
                    }
                    if (TaoLog.getLogStatus()) {
                        TaoLog.m17d(WVUCWebView.TAG, "Long click on WebView, " + hitTestResult.getExtra());
                    }
                    if (hitTestResult.getType() != 8 && hitTestResult.getType() != 5) {
                        return false;
                    }
                    WVUCWebView.this.mImageUrl = hitTestResult.getExtra();
                    WVUCWebView wVUCWebView = WVUCWebView.this;
                    Context context_getContext = wVUCWebView._getContext();
                    WVUCWebView wVUCWebView2 = WVUCWebView.this;
                    wVUCWebView.mPopupController = new PopupWindowController(context_getContext, wVUCWebView2, wVUCWebView2.mPopupMenuTags, WVUCWebView.this.popupClickListener);
                    WVUCWebView.this.mPopupController.show();
                    return true;
                } catch (Exception e3) {
                    TaoLog.m19e(WVUCWebView.TAG, "getHitTestResult error:" + e3.getMessage());
                    return false;
                }
            }
        };
        this.mLongClickListener = onLongClickListener;
        setOnLongClickListener(onLongClickListener);
        boolean z = WVCommonConfig.commonConfig.enableReportInjectJSCost;
        this.mEnableReportInjectJSCost = z;
        if (z) {
            injectJsEarly("!function(){\"use strict\";window.__injected_script_start=Date.now()}();\n");
        }
        if (WVPerformanceManager.getInstance().getConfig().isOpenUserPP()) {
            injectJsEarly(this.wvh5PPManager.jsCodeForUserPP());
        }
        if (WVPerformanceManager.getInstance().getConfig().isOpenFSP()) {
            setOnTouchListener(new View.OnTouchListener() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.6
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view, MotionEvent motionEvent) {
                    if (motionEvent.getAction() != 0) {
                        return false;
                    }
                    WVUCWebView.this.wvfspManager.unitDidFinish(new WVFSPManager.CompletionHandler() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.6.1
                        @Override // android.taobao.windvane.extra.performance2.WVFSPManager.CompletionHandler
                        public void stopObserving() {
                            WVUCWebView wVUCWebView = WVUCWebView.this;
                            wVUCWebView.fireEvent(wVUCWebView.wvfspManager.eventForFSPStop());
                        }

                        @Override // android.taobao.windvane.extra.performance2.WVFSPManager.CompletionHandler
                        public void uploadFSPInfo(String str2, long j) {
                            WVUCWebView.this.wvh5PPManager.recordFSP(j);
                        }
                    });
                    return false;
                }
            });
        }
        WVMonitorService.getPackageMonitorInterface();
        if (WVRenderPolicy.shouldDisableHardwareRenderInLayer()) {
            try {
                setLayerType(1, null);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        try {
            CookieManager.getInstance().setAcceptCookie(true);
        } catch (Throwable unused) {
        }
        setAcceptThirdPartyCookies();
        addJavascriptInterface(new WVBridgeEngine(this, this), "__windvane__");
        WVCommonConfigData wVCommonConfigData3 = WVCommonConfig.commonConfig;
        if (wVCommonConfigData3.enableMegaBridge) {
            if (wVCommonConfigData3.enableFixMegaBridgeContext) {
                AbilityEnv abilityEnv = new AbilityEnv(bizId, "WindVane");
                this.mAbilityEnv = abilityEnv;
                abilityEnv.withContext(this.context);
                this.abilityHubAdapter = new AbilityHubAdapter(this.mAbilityEnv);
            } else {
                this.abilityHubAdapter = new AbilityHubAdapter(new AbilityEnv(bizId, "WindVane").withContext(this.context));
            }
            addJavascriptInterface(new WVMegaBridge(this, this.abilityHubAdapter), "__sync_mega__");
        }
        if (!wVCommonConfigData3.useOldBridge) {
            injectJsEarly(WVBridgeEngine.WINDVANE_CORE_JS);
        }
        if (ExtImgDecoder.getInstance().canExtImgDecoder()) {
            injectJsEarly("javascript:window.__windvane__.heic_supported=true");
        } else {
            injectJsEarly("javascript:window.__windvane__.heic_supported=false");
        }
        try {
            ArrayList<String> embedViewNames = WVEVManager.getEmbedViewNames();
            for (String str2 : wVCommonConfigData3.disableMixViews) {
                embedViewNames.remove(str2);
            }
            StringBuilder sb = new StringBuilder("window.__mix_view_environment__={availableTypes:{");
            Iterator<String> it = embedViewNames.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                sb.append(SymbolExpUtil.SYMBOL_COLON);
                sb.append("[]");
                sb.append(SymbolExpUtil.SYMBOL_COMMA);
            }
            if (sb.toString().contains(SymbolExpUtil.SYMBOL_COMMA)) {
                sb.deleteCharAt(sb.lastIndexOf(SymbolExpUtil.SYMBOL_COMMA));
            }
            sb.append("},matchType:'name',isForAppX:'no'}");
            injectJsEarly(sb.toString());
        } catch (Throwable unused2) {
        }
        if (!WVURLConfig.getInstance().hasInited()) {
            WVURLConfig.getInstance().init();
            TaoLog.m19e(TAG, "init url config before init");
        }
        if (!WVDomainConfig.getInstance().hasInited()) {
            WVDomainConfig.getInstance().init();
            TaoLog.m19e(TAG, "init domain config before init");
        }
        this.wvh5PPManager.webViewDidFinishInit();
        this.pageTracker.initEnd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openAsyncAPIChannel() {
        if (this.asyncApiProxy != null) {
            return;
        }
        try {
            DefaultAsyncApiProxy defaultAsyncApiProxy = new DefaultAsyncApiProxy();
            this.asyncApiProxy = defaultAsyncApiProxy;
            defaultAsyncApiProxy.setUCWebView(this);
            this.asyncApiProxy.injectAsyncApiEvn();
        } catch (Throwable th) {
            TaoLog.m19e(TAG, "create async api channel failed :" + th.getMessage());
        }
    }

    public AsyncApiProxy getAsyncApiProxy() {
        return this.asyncApiProxy;
    }

    private void configSettings() {
        WebSettings settings = getSettings();
        if (getCurrentViewCoreType() == 2 && settings != null) {
            settings.setMixedContentMode(0);
        }
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(false);
        settings.setDatabasePath(this.context.getApplicationInfo().dataDir + "/localstorage");
        settings.setGeolocationEnabled(true);
        String appTag = GlobalConfig.getInstance().getAppTag();
        String appVersion = GlobalConfig.getInstance().getAppVersion();
        String userAgentString = settings.getUserAgentString();
        if (userAgentString != null) {
            if (!TextUtils.isEmpty(appTag) && !TextUtils.isEmpty(appVersion)) {
                userAgentString = userAgentString + " AliApp(" + appTag + "/" + appVersion + ")";
            }
            if (!userAgentString.contains("UCBS/") && getCurrentViewCoreType() == 3) {
                userAgentString = userAgentString + " UCBS/2.11.1.1";
            }
            if (!userAgentString.contains("TTID/") && !TextUtils.isEmpty(GlobalConfig.getInstance().getTtid())) {
                userAgentString = userAgentString + " TTID/" + GlobalConfig.getInstance().getTtid();
            }
        }
        settings.setUserAgentString(userAgentString + " WindVane/8.5.0");
        settings.setCacheMode(-1);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setTextZoom(WebSettings.TextSize.NORMAL.value);
        WVCommonConfig.getInstance();
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        boolean z = wVCommonConfigData.enableSafeControl;
        WVCommonConfig.getInstance();
        if (wVCommonConfigData.disallowFileAccess) {
            settings.setAllowFileAccess(false);
        }
    }

    public void setStatusBarImmersive(boolean z) {
        this.statusBarImmersive = z;
    }

    public boolean isStatusBarImmersive() {
        return this.statusBarImmersive;
    }

    @Override // com.p1574uc.webview.export.WebView
    public void addJavascriptInterface(Object obj, String str) {
        if ("accessibility".equals(str) || "accessibilityTraversal".equals(str)) {
            return;
        }
        super.addJavascriptInterface(obj, str);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void evaluateJavascript(String str) {
        evaluateJavascript(str, null);
    }

    @Override // com.p1574uc.webview.export.WebView, android.taobao.windvane.webview.IWVWebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (str == null) {
            return;
        }
        if (isDestroied()) {
            TaoLog.m19e(TAG, "evaluateJavascriptNew after destroy : " + str);
            return;
        }
        if (str.length() > 10 && str.regionMatches(true, 0, "javascript:", 0, 11)) {
            str = str.substring(11);
        }
        try {
            super.evaluateJavascript(str, valueCallback);
        } catch (Exception e) {
            TaoLog.m19e(TAG, "evaluateJavascriptNew error : " + e.getMessage());
            if (valueCallback == null) {
                loadUrl("javascript:" + str);
                return;
            }
            script2NativeCallback(str, valueCallback);
        }
    }

    public void script2NativeCallback(String str, ValueCallback<String> valueCallback) {
        int i = this.mWvNativeCallbackId + 1;
        this.mWvNativeCallbackId = i;
        WVNativeCallbackUtil.putNativeCallbak(String.valueOf(i), valueCallback);
        loadUrl("javascript:console.log('wvNativeCallback/" + i + "/'+function(){var s = " + str + "; return (typeof s === 'object' ? JSON.stringify(s) : typeof s === 'string' ? '\"' + s + '\"' : s);}())");
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void addJsObject(String str, Object obj) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.addEntry(str, obj);
        }
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public Object getJsObject(String str) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager == null) {
            return null;
        }
        return wVPluginEntryManager.getEntry(str);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public Context _getContext() {
        Context context = getContext();
        return context instanceof MutableContextWrapper ? ((MutableContextWrapper) context).getBaseContext() : context;
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        if (i == 15 && this.webChromeClient.mFilePathCallback != null) {
            this.webChromeClient.mFilePathCallback.onReceiveValue(WebChromeClient.FileChooserParams.parseResult(i2, intent));
            this.webChromeClient.mFilePathCallback = null;
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onActivityResult(i, i2, intent);
        }
    }

    @Override // com.p1574uc.webview.export.WebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient instanceof WVUCWebViewClient) {
            this.webViewClient = (WVUCWebViewClient) webViewClient;
            super.setWebViewClient(webViewClient);
            return;
        }
        throw new WindVaneError("Your WebViewClient must be extended from WVUCWebViewClient");
    }

    @Override // com.p1574uc.webview.export.WebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (webChromeClient instanceof WVUCWebChromeClient) {
            WVUCWebChromeClient wVUCWebChromeClient = (WVUCWebChromeClient) webChromeClient;
            this.webChromeClient = wVUCWebChromeClient;
            wVUCWebChromeClient.mWebView = this;
            super.setWebChromeClient(webChromeClient);
            return;
        }
        throw new WindVaneError("Your WebChromeClient must be extended from WVUCWebChromeClient");
    }

    @Override // com.p1574uc.webview.export.WebView, android.view.View
    public void onWindowVisibilityChanged(int i) {
        Window window;
        TaoLog.m22i(AtomString.ATOM_EXT_test, "onWindowVisibilityChanged  = [" + i + "]");
        if (i == 0) {
            Context context_getContext = _getContext();
            if ((context_getContext instanceof Activity) && (window = ((Activity) context_getContext).getWindow()) != null) {
                final View decorView = window.getDecorView();
                decorView.postDelayed(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.7
                    @Override // java.lang.Runnable
                    public void run() {
                        decorView.requestLayout();
                    }
                }, 100L);
            }
        }
        super.onWindowVisibilityChanged(i);
    }

    @Override // com.p1574uc.webview.export.WebView, com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnVisibilityChanged(View view, int i) {
        super.coreOnVisibilityChanged(view, i);
        TaoLog.m22i(AtomString.ATOM_EXT_test, "coreOnVisibilityChanged = [" + i + "]");
    }

    @Override // com.p1574uc.webview.export.WebView, com.p1574uc.webview.internal.interfaces.IWebViewOverride
    @RequiresApi(api = 21)
    public void coreDestroy() {
        String str;
        StringBuilder sb;
        try {
            boolean z = this.mIsCoreDestroy;
            if (z) {
                if (!z) {
                    try {
                        if (getCurrentViewCoreType() != 2) {
                            super.coreDestroy();
                            this.mIsCoreDestroy = true;
                        } else {
                            TaoLog.m19e(TAG, "Delay destroy core");
                            getSettings().setJavaScriptEnabled(false);
                            new Handler().postDelayed(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.super.coreDestroy();
                                    WVUCWebView.this.mIsCoreDestroy = true;
                                }
                            }, 50L);
                        }
                    } catch (Throwable th) {
                        TaoLog.m19e(TAG, "WVUCWebView::coreDestroy finally Exception:" + CommonUtils.getStackTrace(th));
                        return;
                    }
                }
                FalcoSpan falcoSpan = this.containerSpan;
                if (falcoSpan != null) {
                    falcoSpan.finish();
                    return;
                }
                return;
            }
            APMUtils.removeRef(this);
            WVWPManager.getInstance().onDestroy(hashCode());
            this.pageTracker.destroy();
            synchronized (this) {
                try {
                    AliNetworkAdapterNew aliNetworkAdapterNew = this.aliRequestAdapter;
                    if (aliNetworkAdapterNew != null) {
                        aliNetworkAdapterNew.destoryWebView();
                    }
                } finally {
                }
            }
            this.wvh5PPManager.uploadInfo();
            this.wvfspManager.unitDidFinish(null);
            TaoLog.m19e(TAG, "call core destroy");
            this.mSpanWrapper.log("call core destroy");
            this.mPageLoadedCount = 0;
            WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
            if (wVCommonConfigData.enableAddRiverLogger) {
                RVLLog.build(RVLLevel.Info, "WindVane/Page").event("dealloc", this.pageTracker.getPageIdentifier()).append("url", getCurrentUrl());
            }
            InputMethodManager inputMethodManager = (InputMethodManager) this.context.getSystemService("input_method");
            if (inputMethodManager.isActive()) {
                inputMethodManager.hideSoftInputFromWindow(getApplicationWindowToken(), 0);
            }
            super.setWebViewClient(null);
            super.setWebChromeClient(null);
            this.webViewClient = null;
            this.webChromeClient = null;
            this.context = null;
            WVJsBridge.getInstance().tryToRunTailBridges();
            this.entryManager.onDestroy();
            if (!wVCommonConfigData.enableDestroyAbilityHub && this.abilityHubAdapter != null) {
                TaoLog.m19e(TAG, "destroy abilityHubAdapterV0");
                this.abilityHubAdapter.destroy();
            }
            setOnLongClickListener(null);
            this.mLongClickListener = null;
            WVEventService.getInstance().onEvent(3003);
            WVEventService.getInstance().removeEventListener(this.wvSecurityFilter);
            WVEventService.getInstance().removeEventListener(this.jsPatchListener);
            removeAllViews();
            ConcurrentHashMap<String, Integer> concurrentHashMap = IWVWebView.JsbridgeHis;
            if (concurrentHashMap != null) {
                concurrentHashMap.clear();
            }
            this.isLive = false;
            if (getParent() != null && (getParent() instanceof ViewGroup)) {
                ((ViewGroup) getParent()).removeView(this);
            }
            String url = getUrl();
            GreyPageManager greyPageManager = GreyPageManager.getInstance();
            if (!TextUtils.isEmpty(url) && greyPageManager != null) {
                greyPageManager.remove(url);
            }
            try {
                if (!this.mIsCoreDestroy) {
                    if (getCurrentViewCoreType() != 2) {
                        super.coreDestroy();
                        this.mIsCoreDestroy = true;
                    } else {
                        TaoLog.m19e(TAG, "Delay destroy core");
                        getSettings().setJavaScriptEnabled(false);
                        new Handler().postDelayed(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.8
                            @Override // java.lang.Runnable
                            public void run() {
                                WVUCWebView.super.coreDestroy();
                                WVUCWebView.this.mIsCoreDestroy = true;
                            }
                        }, 50L);
                    }
                }
                FalcoSpan falcoSpan2 = this.containerSpan;
                if (falcoSpan2 != null) {
                    falcoSpan2.finish();
                }
            } catch (Throwable th2) {
                th = th2;
                str = TAG;
                sb = new StringBuilder();
                sb.append("WVUCWebView::coreDestroy finally Exception:");
                sb.append(CommonUtils.getStackTrace(th));
                TaoLog.m19e(str, sb.toString());
            }
        } catch (Throwable th3) {
            try {
                TaoLog.m19e(TAG, "WVUCWebView::coreDestroy Exception:" + CommonUtils.getStackTrace(th3));
                try {
                    if (!this.mIsCoreDestroy) {
                        if (getCurrentViewCoreType() != 2) {
                            super.coreDestroy();
                            this.mIsCoreDestroy = true;
                        } else {
                            TaoLog.m19e(TAG, "Delay destroy core");
                            getSettings().setJavaScriptEnabled(false);
                            new Handler().postDelayed(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.super.coreDestroy();
                                    WVUCWebView.this.mIsCoreDestroy = true;
                                }
                            }, 50L);
                        }
                    }
                    FalcoSpan falcoSpan3 = this.containerSpan;
                    if (falcoSpan3 != null) {
                        falcoSpan3.finish();
                    }
                } catch (Throwable th4) {
                    th = th4;
                    str = TAG;
                    sb = new StringBuilder();
                    sb.append("WVUCWebView::coreDestroy finally Exception:");
                    sb.append(CommonUtils.getStackTrace(th));
                    TaoLog.m19e(str, sb.toString());
                }
            } catch (Throwable th5) {
                try {
                    if (!this.mIsCoreDestroy) {
                        if (getCurrentViewCoreType() != 2) {
                            super.coreDestroy();
                            this.mIsCoreDestroy = true;
                        } else {
                            TaoLog.m19e(TAG, "Delay destroy core");
                            getSettings().setJavaScriptEnabled(false);
                            new Handler().postDelayed(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.8
                                @Override // java.lang.Runnable
                                public void run() {
                                    WVUCWebView.super.coreDestroy();
                                    WVUCWebView.this.mIsCoreDestroy = true;
                                }
                            }, 50L);
                        }
                    }
                    FalcoSpan falcoSpan4 = this.containerSpan;
                    if (falcoSpan4 != null) {
                        falcoSpan4.finish();
                    }
                } catch (Throwable th6) {
                    TaoLog.m19e(TAG, "WVUCWebView::coreDestroy finally Exception:" + CommonUtils.getStackTrace(th6));
                }
                throw th5;
            }
        }
        AsyncApiProxy asyncApiProxy = this.asyncApiProxy;
        if (asyncApiProxy != null) {
            asyncApiProxy.releaseProxy();
        }
    }

    @Override // com.p1574uc.webview.export.WebView
    public void destroy() {
        super.destroy();
        if (!WVCommonConfig.commonConfig.enableDestroyAbilityHub || this.abilityHubAdapter == null) {
            return;
        }
        TaoLog.m19e(TAG, "destroy abilityHubAdapterV1");
        this.abilityHubAdapter.destroy();
    }

    @Override // com.p1574uc.webview.export.WebView
    @TargetApi(11)
    public void onPause() {
        this.mWebViewPaused = true;
        try {
            if (getCurrentViewCoreType() == 3) {
                ExtImageDecoder.requestExtImageDecoderResult();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onPause();
        }
        super.onPause();
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableAddRiverLogger) {
            RVLLog.build(RVLLevel.Info, "WindVane/Page").event("disappear", this.pageTracker.getPageIdentifier()).append("url", getCurrentUrl());
        }
        if (wVCommonConfigData.needAutoFlushCookie) {
            if (wVCommonConfigData.enableFlushCookieAsync) {
                WVThreadPool.getInstance().execute(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.9
                    @Override // java.lang.Runnable
                    public void run() {
                        CommonUtils.flushCookieSafely();
                    }
                });
            } else {
                CommonUtils.flushCookieSafely();
            }
        }
        WVEventService.getInstance().onEvent(3001);
    }

    public void OnScrollChanged(int i, int i2, int i3, int i4) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onScrollChanged(i, i2, i3, i4);
        }
        try {
            super.onScrollChanged(i, i2, i3, i4);
        } catch (NullPointerException e) {
            e.printStackTrace();
        }
    }

    @Override // com.p1574uc.webview.export.WebView, com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreOnScrollChanged(int i, int i2, int i3, int i4) {
        OnScrollChanged(i, i2, i3, i4);
        super.coreOnScrollChanged(i, i2, i3, i4);
    }

    @Override // com.p1574uc.webview.export.WebView
    @TargetApi(11)
    public void onResume() {
        this.mWebViewPaused = false;
        refreshIfNeeded();
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onResume();
        }
        try {
            super.onResume();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
            RVLLog.build(RVLLevel.Info, "WindVane/Page").event("appear", this.pageTracker.getPageIdentifier()).append("url", getCurrentUrl());
        }
        WVEventService.getInstance().onEvent(3002, this, getUrl(), new Object[0]);
        this.isLive = true;
    }

    @Override // com.p1574uc.webview.export.WebView, com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public void coreDraw(Canvas canvas) {
        super.coreDraw(canvas);
        drawDebugFlag(canvas);
    }

    private void drawDebugFlag(Canvas canvas) {
        String str;
        if (EnvUtil.isAppDebug()) {
            try {
                if (getCurrentViewCoreType() == 3) {
                    str = "U4";
                } else {
                    str = "Sys";
                }
                canvas.drawText("内核:" + str, 100.0f, 100.0f, getDebugPaint());
            } catch (Throwable th) {
                TaoLog.m20e(TAG, "draw debug fail", th, new Object[0]);
            }
        }
    }

    private Paint getDebugPaint() {
        if (this.debugPaint == null) {
            Paint paint = new Paint();
            this.debugPaint = paint;
            paint.setTextSize(40.0f);
            this.debugPaint.setColor(SupportMenu.CATEGORY_MASK);
        }
        return this.debugPaint;
    }

    @Override // android.taobao.windvane.extra.performance2.IPerformance
    public String getCachedUrl() {
        if (TextUtils.isEmpty(this.cachedUrl)) {
            return null;
        }
        return this.cachedUrl;
    }

    public void setCachedUrl(String str) {
        if (TextUtils.isEmpty(str) || str.startsWith("javascript:") || str.startsWith("about:")) {
            return;
        }
        this.cachedUrl = str;
    }

    public String getCurrentUrl() {
        String url;
        try {
            url = super.getUrl();
        } catch (Exception unused) {
            TaoLog.m25w(TAG, "WebView had destroyed,forbid to be called getUrl. currentUrl : " + this.currentUrl);
            url = null;
        }
        if (url != null) {
            return url;
        }
        TaoLog.m24v(TAG, "getUrl by currentUrl: " + this.currentUrl);
        return this.currentUrl;
    }

    public void setCurrentUrl(String str, String str2) {
        this.currentUrl = str;
        TaoLog.m24v(TAG, "setCurrentUrl: " + str + " state : " + str2);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public String getDataOnActive() {
        return this.dataOnActive;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void setDataOnActive(String str) {
        this.dataOnActive = str;
    }

    public void fireEvent(String str) {
        getWVCallBackContext().fireEvent(str, "{}");
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void fireEvent(String str, String str2) {
        getWVCallBackContext().fireEvent(str, str2);
    }

    public WVCallBackContext getWVCallBackContext() {
        return new WVCallBackContext(this);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public View getView() {
        return super.getCoreView();
    }

    public WVUIModel getWvUIModel() {
        return this.wvUIModel;
    }

    public void setWvUIModel(WVUIModel wVUIModel) {
        this.wvUIModel = wVUIModel;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void showLoadingView() {
        WVUIModel wVUIModel = this.wvUIModel;
        if (wVUIModel != null) {
            wVUIModel.showLoadingView();
        }
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void hideLoadingView() {
        WVUIModel wVUIModel = this.wvUIModel;
        if (wVUIModel != null) {
            wVUIModel.hideLoadingView();
        }
    }

    @Override // com.p1574uc.webview.export.WebView
    public void stopLoading() {
        isStop = true;
        super.stopLoading();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void clearCache() {
        super.clearCache(true);
    }

    public void setSupportDownload(boolean z) {
        this.supportDownload = z;
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public String getUserAgentString() {
        return getSettings().getUserAgentString();
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    public void setUserAgentString(String str) {
        getSettings().setUserAgentString(str);
    }

    @Override // android.taobao.windvane.webview.IUrlFilter
    public boolean canUseUrlConfig() {
        return this.useUrlConfig;
    }

    public void setUrlConfigSwitch(boolean z) {
        this.useUrlConfig = z;
    }

    @Override // android.taobao.windvane.webview.IUrlFilter
    public boolean canUseGlobalUrlConfig() {
        return this.mUseGlobalUrlConfig;
    }

    public void setGlobalUrlConfigSwitch(boolean z) {
        this.mUseGlobalUrlConfig = z;
    }

    @Override // android.taobao.windvane.webview.IUrlFilter
    public int getPageLoadedCount() {
        return this.mPageLoadedCount;
    }

    @Override // android.taobao.windvane.webview.IUrlFilter
    public boolean allowAllOpen() {
        return this.mAllowAllOpen;
    }

    @Override // android.taobao.windvane.webview.IUrlFilter
    public void setAllowAllOpen(boolean z) {
        this.mAllowAllOpen = z;
    }

    public void onMessage(int i, Object obj) {
        if (this.mHandler != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = i;
            messageObtain.obj = obj;
            this.mHandler.sendMessage(messageObtain);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        switch (message.what) {
            case 400:
                WVUIModel wVUIModel = this.wvUIModel;
                if (wVUIModel.isShowLoading() & (wVUIModel != null)) {
                    this.wvUIModel.showLoadingView();
                    this.wvUIModel.switchNaviBar(1);
                }
                this.mPageLoadedCount++;
                TaoLog.m17d(TAG, "NOTIFY_PAGE_START mPageLoadedCount=" + this.mPageLoadedCount);
                return true;
            case 401:
                WVUIModel wVUIModel2 = this.wvUIModel;
                if (wVUIModel2.isShowLoading() & (wVUIModel2 != null)) {
                    this.wvUIModel.hideLoadingView();
                    this.wvUIModel.resetNaviBar();
                }
                if (this.onErrorTime != 0 && System.currentTimeMillis() - this.onErrorTime > C3774b.f5560a) {
                    this.wvUIModel.hideErrorPage();
                }
                return true;
            case 402:
                WVUIModel wVUIModel3 = this.wvUIModel;
                if (wVUIModel3 != null) {
                    wVUIModel3.loadErrorPage();
                }
                this.onErrorTime = System.currentTimeMillis();
                WVUIModel wVUIModel4 = this.wvUIModel;
                if (wVUIModel4.isShowLoading() & (wVUIModel4 != null)) {
                    this.wvUIModel.hideLoadingView();
                }
                return true;
            case 403:
                WVUIModel wVUIModel5 = this.wvUIModel;
                if (wVUIModel5.isShowLoading() & (wVUIModel5 != null)) {
                    this.wvUIModel.hideLoadingView();
                }
                return true;
            case 404:
                try {
                    Toast.makeText(_getContext(), WVLocalizationHelper.getLocalizedString("图片保存到相册成功"), 1).show();
                    break;
                } catch (Exception e) {
                    TaoLog.m19e(TAG, "NOTIFY_SAVE_IMAGE_SUCCESS fail " + e.getMessage());
                }
                return true;
            case 405:
                try {
                    Toast.makeText(_getContext(), WVLocalizationHelper.getLocalizedString("图片保存到相册失败"), 1).show();
                    break;
                } catch (Exception e2) {
                    TaoLog.m19e(TAG, "NOTIFY_SAVE_IMAGE_FAIL fail " + e2.getMessage());
                }
                return true;
            default:
                return false;
        }
    }

    @Override // com.p1574uc.webview.export.WebView
    public boolean canGoBack() {
        if (isDestroied() || WVEventService.getInstance().onEvent(3004).isSuccess) {
            return false;
        }
        return super.canGoBack();
    }

    private void setAcceptThirdPartyCookies() {
        if (getCurrentViewCoreType() == 1 || getCurrentViewCoreType() == 3) {
            return;
        }
        try {
            View view = getView();
            if (view == null || !(view instanceof android.webkit.WebView)) {
                return;
            }
            CookieManager.getInstance().setAcceptThirdPartyCookies((android.webkit.WebView) view, true);
        } catch (Throwable unused) {
        }
    }

    @Override // com.p1574uc.webview.export.WebView, com.p1574uc.webview.internal.interfaces.IWebViewOverride
    public boolean coreDispatchTouchEvent(MotionEvent motionEvent) {
        Boolean boolCoreDispatchTouchEvent;
        TouchEventHandler touchEventHandler = this.mTouchEventHandler;
        if (touchEventHandler != null && (boolCoreDispatchTouchEvent = touchEventHandler.coreDispatchTouchEvent(motionEvent)) != null) {
            return boolCoreDispatchTouchEvent.booleanValue();
        }
        int action = motionEvent.getAction();
        int actionIndex = motionEvent.getActionIndex();
        if (actionIndex >= motionEvent.getPointerCount()) {
            WVCommonConfig.getInstance();
            if (WVCommonConfig.commonConfig.fixTouchActionIndexOutRange) {
                return super.coreDispatchTouchEvent(motionEvent);
            }
        }
        int pointerId = motionEvent.getPointerId(actionIndex);
        if (action == 0) {
            this.f6dx = motionEvent.getX();
            this.f7dy = motionEvent.getY();
            if (!this.isUser) {
                this.mEventSparseArray.put(pointerId, MotionEvent.obtain(motionEvent));
                return true;
            }
        } else if (action == 2) {
            if (!this.isUser && Math.abs(motionEvent.getY() - this.f7dy) > 5.0f) {
                return true;
            }
        } else if (action == 1) {
            if (!this.isUser && Math.abs(motionEvent.getY() - this.f7dy) > 5.0f) {
                this.isUser = true;
                return true;
            }
            MotionEvent motionEvent2 = this.mEventSparseArray.get(pointerId);
            if (motionEvent2 != null) {
                super.coreDispatchTouchEvent(motionEvent2);
                motionEvent2.recycle();
                this.mEventSparseArray.remove(pointerId);
            }
        }
        return super.coreDispatchTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void initServiceWorkerClient() {
        try {
            TaoLog.m19e(TAG, "start to set ServiceWorker client");
            ServiceWorkerController.getInstance().setServiceWorkerClient(new WVUCServiceWorkerClient());
        } catch (Throwable th) {
            TaoLog.m20e(TAG, "failed to set ServiceWorker client", th, new Object[0]);
        }
    }

    public void insertH5MonitorData(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (this.mH5MonitorCache == null) {
            this.mH5MonitorCache = new Hashtable<>();
        }
        Hashtable<String, String> hashtable = this.mH5MonitorCache.get(str);
        if (hashtable == null) {
            hashtable = new Hashtable<>();
            this.mH5MonitorCache.put(str, hashtable);
        }
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        hashtable.put(str2, str3);
    }

    public String getH5MonitorData(String str, String str2) {
        Hashtable<String, String> hashtable;
        Hashtable<String, Hashtable<String, String>> hashtable2 = this.mH5MonitorCache;
        if (hashtable2 == null || (hashtable = hashtable2.get(str)) == null) {
            return null;
        }
        return hashtable.get(str2);
    }

    public JSONObject getH5MonitorDatas() throws JSONException {
        if (this.mH5MonitorCache == null) {
            return new JSONObject();
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<String> it = this.mH5MonitorCache.keySet().iterator();
        while (it.hasNext()) {
            Hashtable<String, String> hashtable = this.mH5MonitorCache.get(it.next());
            JSONObject jSONObject = new JSONObject();
            Enumeration<String> enumerationKeys = hashtable.keys();
            while (enumerationKeys.hasMoreElements()) {
                String strNextElement = enumerationKeys.nextElement();
                jSONObject.put(strNextElement, hashtable.get(strNextElement));
            }
            jSONArray.put(jSONObject);
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("resources", jSONArray);
        return jSONObject2;
    }

    public void clearH5MonitorData() {
        Hashtable<String, Hashtable<String, String>> hashtable = this.mH5MonitorCache;
        if (hashtable != null) {
            hashtable.clear();
        }
    }

    public boolean containsH5MonitorData(String str) {
        Hashtable<String, Hashtable<String, String>> hashtable = this.mH5MonitorCache;
        if (hashtable == null) {
            return false;
        }
        return hashtable.containsKey(str);
    }

    @Override // android.taobao.windvane.webview.IWVWebView
    @TargetApi(19)
    public boolean _post(Runnable runnable) {
        isAttachedToWindow();
        return post(runnable);
    }

    @Override // com.p1574uc.webview.export.WebView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        try {
            getWebViewContext().getWebViewPageModel().onPropertyIfAbsent("webPageFirstLoad", Boolean.valueOf(sWebViewFirstAttached));
            getWebViewContext().getWebViewPageModel().onPropertyIfAbsent("TMS_globalContainerOptimization", Boolean.valueOf(GlobalContainerOptimizationExp.enable(this.context)));
            sWebViewFirstAttached = false;
        } catch (Exception unused) {
        }
        this.pageTracker.attachToWindow();
        TaoLog.m17d(TAG, " webview attach to window, and execute remain task");
        Iterator<Runnable> it = this.taskQueue.iterator();
        while (it.hasNext()) {
            it.next().run();
        }
        this.taskQueue.clear();
        super.onAttachedToWindow();
    }

    @Override // com.p1574uc.webview.export.WebView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        UCNetworkDelegate.getInstance().removeWebview(this);
        if (this.taskQueue.size() != 0) {
            this.taskQueue.clear();
        }
    }

    public void setOnErrorTime(long j) {
        this.onErrorTime = j;
    }

    public static void setBizCode(String str) {
        bizId = str;
    }

    public void setOverrideBizCode(String str) {
        WVCommonConfig.getInstance();
        if (WVCommonConfig.commonConfig.enableOverrideBizCode) {
            this.overrideBizId = str;
            synchronized (this) {
                try {
                    AliNetworkAdapterNew aliNetworkAdapterNew = this.aliRequestAdapter;
                    if (aliNetworkAdapterNew != null) {
                        aliNetworkAdapterNew.setBizCode(str);
                    }
                } finally {
                }
            }
        }
    }

    public WVUCWebViewClient getWebViewClient() {
        return this.webViewClient;
    }

    public static class WVValueCallback implements ValueCallback<String> {
        @Override // android.webkit.ValueCallback
        public void onReceiveValue(String str) {
            TaoLog.m22i(WVUCWebView.TAG, "support : " + WVCore.getInstance().isUCSupport() + " UC SDK Callback : " + str);
            try {
                UserTrackUtil.commitEvent(15309, String.valueOf(WVCore.getInstance().isUCSupport()), String.valueOf(WVUCWebView.getUseTaobaoNetwork()), str);
            } catch (Throwable th) {
                TaoLog.m19e(WVUCWebView.TAG, "UC commitEvent failed : " + th.getMessage());
            }
        }
    }

    public void injectJsEarly(String str) {
        if (str.startsWith("javascript:")) {
            str = str.replace("javascript:", "");
        }
        StringBuilder sb = this.injectJs;
        sb.append(str);
        sb.append(";\n");
        if (this.injectJSProvider == null) {
            this.injectJSProvider = new UCExtension.InjectJSProvider() { // from class: android.taobao.windvane.extra.uc.WVUCWebView.10
                @Override // com.uc.webview.export.extension.UCExtension.InjectJSProvider
                public String getJS(int i, String str2) {
                    return WVUCWebView.this.injectJs.toString();
                }
            };
        }
        if (getUCExtension() != null) {
            getUCExtension().setInjectJSProvider(this.injectJSProvider, 1);
        }
    }

    public String getInjectJS() {
        try {
            return this.injectJs.substring(11);
        } catch (Exception unused) {
            return "";
        }
    }

    public void setOuterContext(Context context) {
        Context context2 = this.context;
        if (context2 instanceof MutableContextWrapper) {
            ((MutableContextWrapper) context2).setBaseContext(context);
        } else {
            this.context = context;
        }
        if (WVCore.getInstance().isUCSupport() && (getContext() instanceof MutableContextWrapper)) {
            ((MutableContextWrapper) getContext()).setBaseContext(context);
        }
    }

    public void isPageEmpty(whiteScreenCallback whitescreencallback) {
        evaluateJavascript("(function(d){var filteredTagNames={'IFRAME':1,'STYLE':1,'HTML':1,'BODY':1,'HEAD':1,'SCRIPT':1,'TITLE':1};if(d.body){for(var nodes=d.body.childNodes,i=0;i<nodes.length;i++){var node=nodes[i];if(node!=undefined){if(node.nodeType==1&&filteredTagNames[node.tagName]!=1&&node.style.display!='none'){return'0'}else if(node.nodeType==3&&node.nodeValue.trim().length>0){return'0'}}}}return'1'}(document))", new ValueCallback<String>(whitescreencallback) { // from class: android.taobao.windvane.extra.uc.WVUCWebView.11
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str) {
            }
        });
    }

    public View.OnLongClickListener getLongClickListener() {
        return this.mLongClickListener;
    }

    public boolean isReportedFSP() {
        return this.reportedFSP;
    }

    public void setReportedFSP(boolean z) {
        this.reportedFSP = z;
    }

    public void setPreInitState(boolean z) {
        this.isPreInit = z;
    }

    @Override // android.taobao.windvane.extra.performance2.IPerformance
    public boolean isPreInit() {
        return this.isPreInit;
    }

    public void putExternalContext(String str, Object obj) {
        if (this.mExternalContext == null) {
            synchronized (this) {
                try {
                    if (this.mExternalContext == null) {
                        this.mExternalContext = new HashMap();
                    }
                } finally {
                }
            }
        }
        this.mExternalContext.put(str, obj);
    }

    public Object getExternalContext(String str) {
        if (this.mExternalContext == null) {
            return null;
        }
        return this.mExternalContext.get(str);
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        WVPluginEntryManager wVPluginEntryManager = this.entryManager;
        if (wVPluginEntryManager != null) {
            wVPluginEntryManager.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    public void setFalcoPageName(String str) {
        try {
            ((WVFalco) getJsObject("WVFalco")).setPageName(str);
        } catch (Exception e) {
            TaoLog.m19e(TAG, "setPageName fail " + e);
        }
    }

    public void setAliNetwork(AliNetworkAdapterNew aliNetworkAdapterNew) {
        synchronized (this) {
            this.aliRequestAdapter = aliNetworkAdapterNew;
        }
    }

    public AliNetworkAdapterNew getAliNetwork() {
        AliNetworkAdapterNew aliNetworkAdapterNew;
        synchronized (this) {
            aliNetworkAdapterNew = this.aliRequestAdapter;
        }
        return aliNetworkAdapterNew;
    }

    public static final class Builder {
        public static final long TIMESTAMP_DELTA = System.currentTimeMillis() - SystemClock.uptimeMillis();
        public Context mContext;
        public int mCoreType;
        public boolean mEnablePreCreate = false;
        public TouchEventHandler mTouchEventHandler = null;
        public boolean enablePrerender = false;
        public String realUrl = null;
        public String mPid = null;
        public boolean mEnableReportAPM = true;
        public IWebViewPageModel mWebViewPageModel = null;
        public boolean mEnableAsyncJSAPIChannel = false;

        public Builder setCoreType(int i) {
            this.mCoreType = i;
            return this;
        }

        public Builder setContext(Context context) {
            this.mContext = context;
            return this;
        }

        public Builder setEnablePreCreate(boolean z) {
            this.mEnablePreCreate = z;
            return this;
        }

        public Builder setTouchEventHandler(TouchEventHandler touchEventHandler) {
            this.mTouchEventHandler = touchEventHandler;
            return this;
        }

        public Builder setEnablePrerender(boolean z) {
            this.enablePrerender = z;
            return this;
        }

        public Builder setRealUrl(String str) {
            this.realUrl = str;
            return this;
        }

        public Builder setWebViewPageModel(AbstractWebViewPageModel abstractWebViewPageModel) {
            this.mWebViewPageModel = abstractWebViewPageModel;
            return this;
        }

        public Builder setEnableAsyncJSAPIChannel(boolean z) {
            this.mEnableAsyncJSAPIChannel = z;
            return this;
        }

        public Builder setPid(String str) {
            this.mPid = str;
            return this;
        }

        public WVUCWebView build() {
            String str;
            WVUCWebView wVUCWebViewAcquirePrerenderWebView;
            if (this.mContext == null) {
                throw new IllegalStateException("create WVUCWebView with null context");
            }
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (WVUCWebView.sEnableSystemWebView && !WVUCWebView.sStaticBlockedInitialized.get() && this.mCoreType == 3) {
                TaoLog.m19e(WVUCWebView.TAG, "call staticInitializeOnce in WVUCWebView.Builder.build");
                WVUCWebView.staticInitializeOnce();
            }
            if (this.enablePrerender && !TextUtils.isEmpty(this.realUrl) && (wVUCWebViewAcquirePrerenderWebView = PrerenderManager.INSTANCE.acquirePrerenderWebView(new PrerenderAcquireParams(this.mContext, this.realUrl, 1))) != null) {
                return wVUCWebViewAcquirePrerenderWebView;
            }
            TraceUtils.beginSection("buildWebView");
            WVUCWebView wVUCWebView = null;
            if (WVCommonConfig.commonConfig.enablePreCreateWebView && this.mEnablePreCreate && this.mCoreType == 3) {
                Context context = this.mContext;
                if (context != null && (str = this.realUrl) != null) {
                    wVUCWebView = PrerenderManager.INSTANCE.acquirePrerenderWebView(new PrerenderAcquireParams(context, str, 2));
                }
                if (wVUCWebView == null) {
                    wVUCWebView = WebViewPool.acquirePreCreateWebView(this.mContext);
                }
            }
            if (wVUCWebView == null) {
                if (!WVCore.getInstance().isUCSupport() && this.mCoreType == 3) {
                    TaoLog.m25w(WVUCWebView.TAG, "webview is initializing during its creation");
                }
                TraceUtils.beginSection("createWebView");
                wVUCWebView = new WVUCWebView(this);
                TraceUtils.endSection();
            }
            wVUCWebView.setTouchEventHandler(this.mTouchEventHandler);
            if (!this.mEnableReportAPM) {
                APMUtils.setEnableReportApm(wVUCWebView, false);
            }
            if (this.mWebViewPageModel != null) {
                wVUCWebView.getWebViewContext().addWebViewPageModel(this.mWebViewPageModel);
            }
            if (this.mEnableAsyncJSAPIChannel && wVUCWebView.isCurrentU4()) {
                wVUCWebView.openAsyncAPIChannel();
                wVUCWebView.getWebViewContext().setEnableAsyncJSAPIChannel(true);
            }
            if (!TextUtils.isEmpty(this.mPid)) {
                wVUCWebView.setPid(this.mPid);
            }
            long jUptimeMillis2 = SystemClock.uptimeMillis();
            try {
                wVUCWebView.getWebViewContext().getWebViewPageModel().onStage("H5_webViewCreateStart", jUptimeMillis);
                wVUCWebView.getWebViewContext().getWebViewPageModel().onStage("H5_webViewCreateEnd", jUptimeMillis2);
                wVUCWebView.getWebViewContext().getWebViewPageModel().onProperty("H5_timestampDelta", Long.valueOf(TIMESTAMP_DELTA));
                wVUCWebView.getWebViewContext().getWebViewPageModel().onPropertyIfAbsent("wvEnableAsyncJSAPIChannel", Boolean.valueOf(this.mEnableAsyncJSAPIChannel));
            } catch (Exception unused) {
            }
            TraceUtils.endSection();
            return wVUCWebView;
        }
    }
}
