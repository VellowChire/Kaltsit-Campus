package android.taobao.windvane.extra.p001uc;

import android.app.Application;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.taobao.windvane.config.GlobalConfig;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.config.WVCookieConfig;
import android.taobao.windvane.config.WVUCCoreConfig;
import android.taobao.windvane.config.WVUCCoreConfigData;
import android.taobao.windvane.exp.GlobalExperimentManager;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.core.WVRunningCoreInfo;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.startup.UCInitializerInfo;
import android.taobao.windvane.thread.ThreadPoolProvider;
import android.taobao.windvane.trace.AsyncTraceEvent;
import android.taobao.windvane.trace.TraceUtils;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.webview.CoreEventCallbackResult;
import android.text.TextUtils;
import com.alibaba.fastjson.JSONObject;
import com.p1574uc.webview.base.UCKnownException;
import com.p1574uc.webview.base.task.ITaskExecutor;
import com.p1574uc.webview.export.extension.GlobalSettings;
import com.p1574uc.webview.export.extension.IRunningCoreInfo;
import com.p1574uc.webview.export.extension.IStatsHandler;
import com.p1574uc.webview.export.extension.JSILoader;
import com.p1574uc.webview.export.extension.SettingKeys;
import com.p1574uc.webview.export.extension.U4Engine;
import com.p1574uc.webview.export.extension.UCPlayer;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class UCSetupService {
    public static final Object CONFIG_BEFORE_INIT_LOCK = new Object();
    public static volatile boolean sHasConfigSettingsBeforeInit = false;

    public static void configUCSettingsBeforeInit() {
        if (sHasConfigSettingsBeforeInit) {
            return;
        }
        synchronized (CONFIG_BEFORE_INIT_LOCK) {
            if (sHasConfigSettingsBeforeInit) {
                return;
            }
            try {
                TraceUtils.beginSection("configUCSettingsBeforeInit");
                WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
                if (wVCommonConfigData.enableUCSettingBeforeUCInit) {
                    GlobalSettings.set(SettingKeys.SdkInitWebViewMaxWaitMillis, wVCommonConfigData.ucInitWebViewMaxWaitMills);
                    GlobalSettings.set(SettingKeys.SdkInitFailedAndFallbackSystem, true);
                    GlobalSettings.set(SettingKeys.SdkEnableDlClassLoader, true);
                    GlobalSettings.set(SettingKeys.SdkInitWithCpuSched, false);
                    GlobalSettings.set(SettingKeys.EnableBindPerformanceCore, true);
                    GlobalSettings.set(SettingKeys.SdkEnableCoreDexVrErrOptFor12, false);
                    GlobalSettings.set(SettingKeys.SdkEnablePldCkMgr, true);
                }
                UCLog.getInstance().init(true);
                sHasConfigSettingsBeforeInit = true;
                TraceUtils.endSection();
            } catch (Throwable th) {
                TaoLog.m20e("UCSetupService", "configUCSettings fail", th, new Object[0]);
            }
        }
    }

    public static boolean isU4MultiProcess(Context context) {
        String processName = CommonUtils.getProcessName(context);
        String packageName = context.getPackageName();
        if (!TextUtils.equals(processName, packageName + ":sandboxed_privilege_process0")) {
            if (!TextUtils.equals(processName, packageName + ":sandboxed_process0")) {
                if (!TextUtils.equals(processName, packageName + ":gpu_process")) {
                    return false;
                }
            }
        }
        return true;
    }

    public static void configInitSettings(Context context) {
        boolean z;
        Context applicationContext = context.getApplicationContext();
        boolean zIsMainProcess = isMainProcess();
        configUCSettingsBeforeInit();
        try {
            z = !GlobalExperimentManager.isFeatureEnabled("wvDisableWebViewWarmup");
        } catch (Exception unused) {
            z = true;
        }
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        boolean z2 = wVCommonConfigData.enableDelegateUCTaskExecutor;
        if (z2) {
            ITaskExecutor.Instance.set(new ITaskExecutor() { // from class: android.taobao.windvane.extra.uc.UCSetupService.1
                @Override // com.p1574uc.webview.base.task.ITaskExecutor
                public void execute(Runnable runnable) {
                    ThreadPoolProvider.getUCThreadPool().execute(runnable);
                }

                @Override // com.p1574uc.webview.base.task.ITaskExecutor
                public void schedule(Runnable runnable, long j) {
                    ThreadPoolProvider.getUCThreadPool().schedule(runnable, j);
                }
            });
        }
        if (wVCommonConfigData.enablePreWarmupUCCorePartial) {
            preInit(context);
        }
        IStatsHandler.Instance.set(new IStatsHandler() { // from class: android.taobao.windvane.extra.uc.UCSetupService.2
            public final WVUCWebView.WVValueCallback mValueCallback = new WVUCWebView.WVValueCallback();

            @Override // com.p1574uc.webview.export.extension.IStatsHandler
            public boolean stat(String str) {
                this.mValueCallback.onReceiveValue(str);
                return true;
            }
        });
        GlobalConfig globalConfig = GlobalConfig.getInstance();
        boolean z3 = wVCommonConfigData.ucKernelReuse;
        GlobalSettings.set(SettingKeys.IsInternationalVersion, globalConfig.isUcSdkInternationalEnv());
        GlobalSettings.set(SettingKeys.UBISiVersion, globalConfig.getAppVersion());
        GlobalSettings.set(SettingKeys.IsHardwareAC, true);
        GlobalSettings.set(SettingKeys.VideoUseStandardMode, true);
        GlobalSettings.set(SettingKeys.SdkInitFailedAndFallbackSystem, true);
        GlobalSettings.set(SettingKeys.SdkInitWebViewMaxWaitMillis, wVCommonConfigData.ucInitWebViewMaxWaitMills);
        GlobalSettings.set(SettingKeys.SdkUseUCPlayer, wVCommonConfigData.useUCPlayer);
        GlobalSettings.set(SettingKeys.SdkEnableReuseLastCore, z3);
        GlobalSettings.set(SettingKeys.PrivateDataDirSuffix, getMultiProcessPrivateDataDirectorySuffix());
        GlobalSettings.set(SettingKeys.SdkEnableCorruptionDetector, zIsMainProcess);
        GlobalSettings.set(SettingKeys.NetworkHostingRetry, String.format("|%d|", -2104));
        try {
            GlobalSettings.set(SettingKeys.SdkEnableWebviewWarmup, z);
            GlobalSettings.set(SettingKeys.SdkEnablePreStartCoreEngine, z);
        } catch (Exception e) {
            TaoLog.m20e("UCSetupService", "configUCSettings fail", e, new Object[0]);
        }
        WVUCCoreConfigData wVUCCoreConfigData = WVUCCoreConfig.configData;
        int i = zIsMainProcess ? wVUCCoreConfigData.webMultiPolicy : 0;
        int i2 = zIsMainProcess ? wVUCCoreConfigData.gpuMultiPolicy : 0;
        WVCore.getInstance().setUsedWebMulti(i).setUsedGpuMulti(i2);
        boolean z4 = WVCommonConfig.commonConfig.enableGPUInProcess;
        if (!z4 && i2 == 2) {
            GlobalSettings.set(SettingKeys.EnableInRendererGpu, false);
        }
        TaoLog.m19e("UCSetupService", "UC多进程模式：webMultiPolicy=[" + i + "], gpuMultiPolicy=[" + i2 + "], enableWarmup=" + z + ", reuse: " + z3 + ", enableGPUInProcess: " + z4 + ", enableDelegateUCTaskExecutor: " + z2);
        GlobalSettings.set(SettingKeys.RenderProcMode, i);
        GlobalSettings.set(SettingKeys.GpuProcMode, i2);
        ExtImgDecoder.getInstance().initDecoderSwitch(applicationContext);
    }

    public static void configGlobalSettings() {
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        GlobalSettings.set(SettingKeys.UCCookieType, wVCommonConfigData.UCCookieType);
        GlobalSettings.set(SettingKeys.FFMpegAudioDecoderSoPaths, wVCommonConfigData.ffmegSoPath);
        GlobalSettings.set(SettingKeys.CachePageNumber, wVCommonConfigData.ucParam.cachePageNumber);
        GlobalSettings.set(SettingKeys.JsEvalVerboseBacktrace, true);
        GlobalSettings.set(SettingKeys.EmbedViewReattachList, Build.VERSION.SDK_INT >= 29 ? wVCommonConfigData.ucParam.cdResourceEmbedViewReAttachList : AtomString.ATOM_EXT_map);
        GlobalSettings.set(SettingKeys.EmbedViewEmbedSurfaceEnableList, wVCommonConfigData.ucParam.cdResourceEmbedSurfaceEmbedViewEnableList);
        GlobalSettings.set(SettingKeys.FocusAutoPopupInputWhitelist, wVCommonConfigData.ucParam.u4FocusAutoPopupInputHostList);
        GlobalSettings.set(SettingKeys.DiscardableLimitBytes, wVCommonConfigData.ucParam.discardableLimitBytes);
        GlobalSettings.set(SettingKeys.DiscardableReleaseFreeAfterTimeSwitch, wVCommonConfigData.ucParam.discardableReleaseFreeAfterTimeSwitch);
        GlobalSettings.set(SettingKeys.DiscardableReleaseFreeAfterSecond, wVCommonConfigData.ucParam.discardableReleaseFreeAfterSecond);
        GlobalSettings.set(SettingKeys.DiscardableReleaseFreeUntilByte, wVCommonConfigData.ucParam.discardableReleaseFreeUntilByte);
        GlobalSettings.set(SettingKeys.GrDiscardableLimitByte, wVCommonConfigData.ucParam.grDiscardableLimitByte);
        GlobalSettings.set(SettingKeys.GrResourceCacheLimitByte, wVCommonConfigData.ucParam.grResourceCacheLimitByte);
        if (wVCommonConfigData.enableAudioOutputUseAAudio) {
            GlobalSettings.set(SettingKeys.AudioOutputUseAAudio, true);
        }
        try {
            TaoLog.m22i("UCSetupService", "set audio output use aaudio: " + wVCommonConfigData.enableAudioOutputUseAAudio);
            String str = WVCookieConfig.getInstance().cookieBlackList;
            if (TextUtils.isEmpty(str)) {
                return;
            }
            TaoLog.m22i("UCSetupService", "set cookie black list = " + str + " to uc");
            GlobalSettings.set(SettingKeys.CookiesBlacklistForJs, str);
        } catch (Throwable unused) {
        }
    }

    public static void initU4ByExtractedDir(Context context, String[] strArr, String str) {
        initU4(context, strArr, str, null, null);
    }

    public static void initU4ByCompressedLib(Context context, String[] strArr, String str) {
        initU4(context, strArr, null, str, null);
    }

    public static void initU4ByDownload(Context context, String[] strArr, String str) {
        initU4(context, strArr, null, null, str);
    }

    public static void initU4(Context context, String[] strArr, final String str, final String str2, String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        TaoLog.m19e("UCSetupService", "initU4 specifiedDir: " + str + ", lib:" + str2 + ", url:" + str3);
        Context applicationContext = context.getApplicationContext();
        try {
            UCInitializerInfo.getInstance().markStage(13);
            U4Engine.Initializer authKey = U4Engine.createInitializer().setContext(applicationContext).setAuthKey(strArr);
            if (!TextUtils.isEmpty(str)) {
                authKey.setDecompressedDir(new File(str));
            } else if (!TextUtils.isEmpty(str2)) {
                authKey.setCompressedFile(new File(str2));
            } else if (!TextUtils.isEmpty(str3)) {
                authKey.setUrl(str3);
            }
            TraceUtils.beginAsyncSection(AsyncTraceEvent.LOAD_DEX);
            TraceUtils.beginAsyncSection(AsyncTraceEvent.LOAD_NATIVE);
            TraceUtils.beginAsyncSection(AsyncTraceEvent.CORE_INIT);
            authKey.setClient(new U4Engine.InitializerClient() { // from class: android.taobao.windvane.extra.uc.UCSetupService.3
                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public void onDownloadProgress(int i) {
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public void onInitStart(IRunningCoreInfo iRunningCoreInfo) {
                    TaoLog.m19e("UCSetupService", "initU4 onInitStart");
                    UCInitializerInfo.getInstance().markStage(0);
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public boolean onDownloadStart(String str4, U4Engine.IDownloadHandle iDownloadHandle) {
                    TaoLog.m19e("UCSetupService", "onDownloadStart:" + str4);
                    UCInitializerInfo.getInstance().markStage(1);
                    if (!DownloadController.getInstance().shouldDelay()) {
                        return true;
                    }
                    WVUCWebView.onUCMCoreDownloadIntercepted();
                    DownloadController.getInstance().delay(iDownloadHandle);
                    return false;
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public void onDownloadFinish(String str4, File file) {
                    TaoLog.m19e("UCSetupService", "onDownloadFinish:" + str4 + ", savedFile:" + file.getAbsolutePath());
                    UCInitializerInfo.getInstance().markStage(2);
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public boolean onExtractStart(File file, File file2) {
                    TaoLog.m19e("UCSetupService", "initU4 onExtractStart dir:" + file2.getAbsolutePath());
                    TaoLog.m19e("UCSetupService", "initU4 onExtractStart:true");
                    UCInitializerInfo.getInstance().markStage(3);
                    return true;
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public void onExtractFinish(File file) {
                    TaoLog.m19e("UCSetupService", "initU4 onExtractFinish dir:" + file.getAbsolutePath());
                    UCInitializerInfo.getInstance().markStage(4);
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public void onDexReady(ClassLoader classLoader) {
                    TaoLog.m19e("UCSetupService", "initU4 onDexReady loader:" + classLoader);
                    UCInitializerInfo.getInstance().markStage(5);
                    TraceUtils.endAsyncSection(AsyncTraceEvent.LOAD_DEX);
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public void onNativeReady(File file) {
                    TaoLog.m19e("UCSetupService", "initU4 onNativeReady libDir:" + file.getAbsolutePath());
                    UCInitializerInfo.getInstance().markStage(6);
                    TraceUtils.endAsyncSection(AsyncTraceEvent.LOAD_NATIVE);
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public void onSuccess(IRunningCoreInfo iRunningCoreInfo) {
                    TaoLog.m19e("UCSetupService", "initU4 onSuccess info:" + iRunningCoreInfo + ", cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    UCInitializerInfo.getInstance().markStage(7);
                    TraceUtils.endAsyncSection(AsyncTraceEvent.CORE_INIT);
                    UCSetupService.configGlobalSettings();
                    Application application = GlobalConfig.context;
                    if (application != null) {
                        WVUCWebView.onUCMCoreSwitched(application, jCurrentTimeMillis, iRunningCoreInfo);
                    }
                    WVRunningCoreInfo.setRunningCoreInfo(iRunningCoreInfo);
                }

                @Override // com.uc.webview.export.extension.U4Engine.InitializerClient
                public void onFailed(IRunningCoreInfo iRunningCoreInfo) {
                    String strValueOf;
                    String message;
                    TaoLog.m19e("UCSetupService", "initU4 onFailed UC ExceptionValueCallback : " + iRunningCoreInfo);
                    UCInitializerInfo.getInstance().markStage(8);
                    TraceUtils.endAsyncSection(AsyncTraceEvent.CORE_INIT);
                    UCKnownException uCKnownExceptionException = iRunningCoreInfo.failedInfo() != null ? iRunningCoreInfo.failedInfo().exception() : null;
                    WVUCWebView.onUCMCoreInitFailed(uCKnownExceptionException);
                    IRunningCoreInfo.FailedInfo failedInfo = iRunningCoreInfo.failedInfo();
                    JSONObject jSONObject = new JSONObject();
                    if (failedInfo != null) {
                        message = failedInfo.reason();
                        strValueOf = String.valueOf(failedInfo.errorCode());
                    } else {
                        strValueOf = "unknown";
                        message = uCKnownExceptionException == null ? "unknown" : uCKnownExceptionException.getMessage();
                    }
                    jSONObject.put("message", (Object) message);
                    jSONObject.put(JSILoader.EXTRA_PARAM_SPECIFIED_DIR, (Object) str);
                    jSONObject.put("compressedLibPath", (Object) str2);
                    AppMonitorUtil.commitFail("wv_uc_init_v1", strValueOf, jSONObject);
                }
            }).start();
            TaoLog.m19e("UCSetupService", "initU4 started");
            WVCore.getInstance().setUCStartInit(true);
        } catch (Throwable th) {
            TaoLog.m20e("UCSetupService", "initU4 start failed: ", th, new Object[0]);
            WVCoreSettings.getInstance().notifyCoreEventCallback2Fail(CoreEventCallbackResult.result(7, th.getMessage()));
        }
    }

    public static void initUCPlayerByDownload(Context context, String str) {
        try {
            UCPlayer.createUpdater().setContext(context.getApplicationContext()).setUrl(str).setClient(new UCPlayer.UpdaterClient() { // from class: android.taobao.windvane.extra.uc.UCSetupService.4
                @Override // com.uc.webview.export.extension.UCPlayer.UpdaterClient
                public void onDownloadFinish(String str2, File file) {
                }

                @Override // com.uc.webview.export.extension.UCPlayer.UpdaterClient
                public void onDownloadProgress(int i) {
                }

                @Override // com.uc.webview.export.extension.UCPlayer.UpdaterClient
                public void onFailed(UCKnownException uCKnownException) {
                }

                @Override // com.uc.webview.export.extension.UCPlayer.UpdaterClient
                public void onSuccess(String str2) {
                }

                @Override // com.uc.webview.export.extension.UCPlayer.UpdaterClient
                public boolean onDownloadStart(String str2, U4Engine.IDownloadHandle iDownloadHandle) {
                    if (!DownloadController.getInstance().shouldDelay()) {
                        return true;
                    }
                    DownloadController.getInstance().delay(iDownloadHandle);
                    return false;
                }
            }).start();
        } catch (Throwable th) {
            TaoLog.m20e("UCSetupService", "initUCPlayerByDownload start failed: ", th, new Object[0]);
        }
    }

    public static void preInit(final Context context) {
        ThreadPoolProvider.getThreadPool().execute(new Runnable() { // from class: android.taobao.windvane.extra.uc.UCSetupService.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    U4Engine.createInitializer();
                    U4Engine.getRunningDir(context, false);
                } catch (Throwable th) {
                    TaoLog.m20e("UCSetupService", "preInit failed", th, new Object[0]);
                }
            }
        });
    }

    public static final class DownloadController {
        public static DownloadController sInstance;
        public final ArrayList<U4Engine.IDownloadHandle> mDelayedTasks = null;

        public static DownloadController getInstance() {
            if (sInstance == null) {
                synchronized (DownloadController.class) {
                    try {
                        if (sInstance == null) {
                            sInstance = new DownloadController();
                        }
                    } finally {
                    }
                }
            }
            return sInstance;
        }

        public void delay(U4Engine.IDownloadHandle iDownloadHandle) {
            if (iDownloadHandle == null) {
                return;
            }
            iDownloadHandle.cancel();
        }

        public boolean shouldDelay() {
            int currentNetworkType = NetworkHelper.getInstance().getCurrentNetworkType(GlobalConfig.context);
            boolean z = 1 == currentNetworkType;
            if (GlobalConfig.getInstance().isOpen4GDownload()) {
                z |= 4 == currentNetworkType;
            }
            WVCommonConfig.getInstance();
            if (WVCommonConfig.commonConfig.open5GAdapter && GlobalConfig.getInstance().isOpen5GDownload()) {
                z |= 5 == currentNetworkType;
            }
            if (!z) {
                TaoLog.m19e("UCSetupService", "current env cannot download u4 core");
            } else {
                StringBuilder sb = new StringBuilder();
                sb.append("start download u4 core,is4G=[");
                sb.append(4 == currentNetworkType);
                sb.append("]");
                TaoLog.m22i("UCSetupService", sb.toString());
            }
            return !z;
        }
    }

    public static final class NetworkHelper {
        public static NetworkHelper sInstance;
        public int mNetworkType = 0;

        public static NetworkHelper getInstance() {
            if (sInstance == null) {
                synchronized (NetworkHelper.class) {
                    try {
                        if (sInstance == null) {
                            sInstance = new NetworkHelper();
                        }
                    } finally {
                    }
                }
            }
            return sInstance;
        }

        public int getCurrentNetworkType(Context context) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return 0;
            }
            int type = activeNetworkInfo.getType();
            int i = 1;
            if (1 != type && 9 != type) {
                if (type != 0) {
                    return 0;
                }
                int subtype = activeNetworkInfo.getSubtype();
                int i2 = 2;
                if (4 != subtype && 1 != subtype && 2 != subtype) {
                    i2 = 3;
                    if (3 != subtype && 8 != subtype && 6 != subtype) {
                        i = 5;
                        if (5 != subtype && 12 != subtype) {
                            if (13 == subtype) {
                                return 4;
                            }
                            WVCommonConfig.getInstance();
                            if (!WVCommonConfig.commonConfig.open5GAdapter || 20 != subtype) {
                                return 0;
                            }
                        }
                    }
                }
                return i2;
            }
            return i;
        }
    }

    public static boolean isMainProcess() {
        boolean zIsMainProcess = CommonUtils.isMainProcess(GlobalConfig.context);
        TaoLog.m22i("UCSetupService", "是否在主进程:" + zIsMainProcess);
        return zIsMainProcess;
    }

    public static String getMultiProcessPrivateDataDirectorySuffix() {
        if (isMainProcess()) {
            return "";
        }
        String strSubstring = CommonUtils.getProcessName(GlobalConfig.context).substring(GlobalConfig.context.getPackageName().length() + 1);
        if (TextUtils.isEmpty(strSubstring)) {
            throw new RuntimeException(String.format("%s getMultiProcessPrivateDataDirectorySuffix failure! Subprocess name: %s illegal.", "UCSetupService", CommonUtils.getProcessName(GlobalConfig.context)));
        }
        return strSubstring;
    }
}
