package com.taobao.android.dinamicx;

import android.util.Log;
import androidx.annotation.RestrictTo;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.template.download.DXIOUtils;
import java.io.File;

/* JADX INFO: loaded from: classes6.dex */
public class DXABGlobalManager {
    private static final String DEBUG_FILE_PATH = "/data/local/tmp/.DXABGlobalManager";
    private static boolean closeDebugException = false;
    private static boolean dxScrollHitchRateDinamicX = false;
    private static boolean dxScrollHitchRateImage = false;
    private static boolean dxScrollHitchRateImagePost = false;
    private static boolean dxScrollHitchRateViewReuse = false;
    private static boolean hasInitDXScrollHitchRateDinamicX = false;
    private static boolean hasInitDXScrollHitchRateImage = false;
    private static boolean hasInitDXScrollHitchRateImagePost = false;
    private static boolean hasInitDXScrollHitchRateViewReuse = false;
    static IDXABGlobalInterface idxabGlobalInterface;
    private static boolean isLowPhone;
    private static boolean isLowPhoneOptimizeCloseAppMonitor;
    private static boolean isLowPhoneOptimizeCloseOpenTrace;
    private static boolean isLowPhoneOptimizeCloseTLog;
    private static boolean isOpenOnBeforeDeepCloneOpt;
    private static boolean openButter;
    private static boolean openCollectMeasure;
    private static boolean openCommonOptimize;
    private static boolean openConsumeLog;
    private static boolean openEventChainLog;
    private static boolean openFlat;
    private static boolean openFlattenOptimize;
    private static boolean openForceLayout;
    private static boolean openMeasureCache;
    private static boolean openPreRender;
    private static boolean openRecyclerLayoutPrefetchLog;
    private static boolean openReleaseLog;
    private static boolean openSysTrace;
    private static String templateWhiteList;

    public static boolean isOpenCollectMeasure() {
        return true;
    }

    static {
        isLowPhone = DXGlobalCenter.getDxHardwareInterface() != null && DXGlobalCenter.getDxHardwareInterface().getDeviceLevel() == 2;
        openPreRender = true;
        openButter = true;
        openFlat = true;
        openForceLayout = false;
        openCollectMeasure = false;
        templateWhiteList = "";
    }

    public static boolean isOpenPreRender() {
        return openPreRender;
    }

    public static boolean isOpenFlat() {
        return openFlat;
    }

    public static String getTemplateWhiteList() {
        return templateWhiteList;
    }

    public static final boolean isDxScrollHitchRateDinamicX() {
        if (hasInitDXScrollHitchRateDinamicX) {
            return dxScrollHitchRateDinamicX && DXConfigCenter.dinamicOpenOptimizeAB();
        }
        IDXABGlobalInterface iDXABGlobalInterface = idxabGlobalInterface;
        if (iDXABGlobalInterface != null) {
            dxScrollHitchRateDinamicX = iDXABGlobalInterface.isFeatureOpened(DinamicXEngine.getApplicationContext(), "dx_scroll_hitchrate_dinamicx_key");
        } else {
            dxScrollHitchRateDinamicX = false;
        }
        hasInitDXScrollHitchRateDinamicX = true;
        DXRemoteLog.remoteLoge("DXABGlobalManage  dxScrollHitchRateDinamicX " + dxScrollHitchRateDinamicX);
        Log.e("DXABGlobalManager", "DXABGlobalManage  dxScrollHitchRateDinamicX " + dxScrollHitchRateDinamicX);
        return dxScrollHitchRateDinamicX && DXConfigCenter.dinamicOpenOptimizeAB();
    }

    public static final boolean isDxScrollHitchRateImage() {
        return dxScrollHitchRateImage && DXConfigCenter.dinamicOpenOptimizeImageAB();
    }

    public static final boolean isDxScrollHitchRateImagePost() {
        return dxScrollHitchRateImagePost && DXConfigCenter.dinamicOpenOptimizeImageAB();
    }

    public static final void initImageABForLauncher() {
        DXRemoteLog.remoteLoge("DXABGlobalManage  initImageABForLauncher ");
        Log.e("DXABGlobalManager", "DXABGlobalManage  initImageABForLauncher ");
        if (!hasInitDXScrollHitchRateImagePost) {
            IDXABGlobalInterface iDXABGlobalInterface = idxabGlobalInterface;
            if (iDXABGlobalInterface != null) {
                dxScrollHitchRateImagePost = iDXABGlobalInterface.isFeatureOpened(DinamicXEngine.getApplicationContext(), "dx_scroll_hitchrate_image_post_runnable_key_new");
            } else {
                dxScrollHitchRateImagePost = false;
            }
            hasInitDXScrollHitchRateImagePost = true;
            DXRemoteLog.remoteLoge("DXABGlobalManage initImageABForLauncher dxScrollHitchRateImagePost " + dxScrollHitchRateImagePost);
            Log.e("DXABGlobalManager", "DXABGlobalManage initImageABForLauncher  dxScrollHitchRateImagePost " + dxScrollHitchRateImagePost);
        }
        if (hasInitDXScrollHitchRateImage) {
            return;
        }
        IDXABGlobalInterface iDXABGlobalInterface2 = idxabGlobalInterface;
        if (iDXABGlobalInterface2 != null) {
            dxScrollHitchRateImage = iDXABGlobalInterface2.isFeatureOpened(DinamicXEngine.getApplicationContext(), "dx_scroll_hitchrate_image_work_thread_key_new");
        } else {
            dxScrollHitchRateImage = false;
        }
        hasInitDXScrollHitchRateImage = true;
        DXRemoteLog.remoteLoge("DXABGlobalManage initImageABForLauncher  dxScrollHitchRateImage " + dxScrollHitchRateImage);
        Log.e("DXABGlobalManager", "DXABGlobalManage initImageABForLauncher  dxScrollHitchRateImage " + dxScrollHitchRateImage);
    }

    public static final boolean isDXScrollHitchRateViewReuse() {
        if (!hasInitDXScrollHitchRateViewReuse) {
            IDXABGlobalInterface iDXABGlobalInterface = idxabGlobalInterface;
            if (iDXABGlobalInterface != null) {
                dxScrollHitchRateViewReuse = iDXABGlobalInterface.isFeatureOpened(DinamicXEngine.getApplicationContext(), "dx_scroll_hitchrate_view_reuse_key_new");
            } else {
                dxScrollHitchRateViewReuse = false;
            }
            hasInitDXScrollHitchRateViewReuse = true;
            DXRemoteLog.remoteLoge("DXABGlobalManage  dx_scroll_hitchrate_view_reuse_key_new " + dxScrollHitchRateViewReuse);
            Log.e("DXABGlobalManager", "DXABGlobalManage  dx_scroll_hitchrate_view_reuse_key_new " + dxScrollHitchRateViewReuse);
            return dxScrollHitchRateViewReuse;
        }
        return dxScrollHitchRateViewReuse;
    }

    public static final boolean isLowPhoneOptimizeCloseTLog() {
        return isLowPhoneOptimizeCloseTLog;
    }

    public static final boolean isLowPhoneOptimizeCloseAppMonitor() {
        return (isLowPhone && DXConfigCenter.dinamicCloseLowPhoneAppMonitor() && dxScrollHitchRateDinamicX) || isLowPhoneOptimizeCloseAppMonitor;
    }

    public static final boolean isLowPhoneCloseWithPerfMonitor() {
        return isLowPhone && DXConfigCenter.dinamicCloseLowPhoneAppMonitor2();
    }

    public static final boolean isLowPhoneOptimizeCloseOpenTrace() {
        return isLowPhoneOptimizeCloseOpenTrace || (isLowPhone && dxScrollHitchRateDinamicX);
    }

    public static void initForTester() {
        try {
            File[] fileArrListFiles = new File(DEBUG_FILE_PATH).listFiles();
            if (DinamicXEngine.isDebug()) {
                openFlattenOptimize = true;
                isOpenOnBeforeDeepCloneOpt = true;
                openCommonOptimize = true;
            }
            if (fileArrListFiles == null) {
                return;
            }
            for (File file : fileArrListFiles) {
                if (file.getName().equalsIgnoreCase(".dxScrollHitchRateDinamicX")) {
                    hasInitDXScrollHitchRateDinamicX = true;
                    dxScrollHitchRateDinamicX = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  dxScrollHitchRateDinamicX " + dxScrollHitchRateDinamicX);
                } else if (file.getName().equalsIgnoreCase(".dxScrollHitchRateImage")) {
                    hasInitDXScrollHitchRateImage = true;
                    dxScrollHitchRateImage = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  dxScrollHitchRateImage " + dxScrollHitchRateImage);
                } else if (file.getName().equalsIgnoreCase(".dxScrollHitchRateImagePost")) {
                    hasInitDXScrollHitchRateImagePost = true;
                    dxScrollHitchRateImagePost = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  dxScrollHitchRateImagePost " + dxScrollHitchRateImagePost);
                } else if (file.getName().equalsIgnoreCase(".dxScrollHitchRateViewReuse")) {
                    hasInitDXScrollHitchRateViewReuse = true;
                    dxScrollHitchRateViewReuse = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  dxScrollHitchRateViewReuse " + dxScrollHitchRateViewReuse);
                } else if (".closeAppMonitor".equalsIgnoreCase(file.getName())) {
                    isLowPhoneOptimizeCloseAppMonitor = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  closeAppMonitor " + isLowPhoneOptimizeCloseAppMonitor);
                } else if (".closeTLog".equalsIgnoreCase(file.getName())) {
                    isLowPhoneOptimizeCloseTLog = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  closeTlog " + isLowPhoneOptimizeCloseTLog);
                } else if (".closeOpenTrace".equalsIgnoreCase(file.getName())) {
                    isLowPhoneOptimizeCloseOpenTrace = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  closeOpenTrace " + isLowPhoneOptimizeCloseOpenTrace);
                } else if (".openReleaseLog".equalsIgnoreCase(file.getName())) {
                    openReleaseLog = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openReleaseLog " + openReleaseLog);
                } else if (".openConsumeLog".equalsIgnoreCase(file.getName())) {
                    openConsumeLog = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openConsumeLog " + openConsumeLog);
                } else if (".openEventChainLog".equalsIgnoreCase(file.getName())) {
                    openEventChainLog = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openEventChainLog " + openEventChainLog);
                } else if (".openSysTrace".equalsIgnoreCase(file.getName())) {
                    openSysTrace = true;
                    DXTraceUtil.setTraceEnableSwitch(true);
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openSysTrace " + openSysTrace);
                } else if (".closeDebugException".equalsIgnoreCase(file.getName())) {
                    closeDebugException = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  closeDebugException " + closeDebugException);
                } else if (".openParserSysTrace".equalsIgnoreCase(file.getName())) {
                    DXTraceUtil.setParserTraceEnableSwicth(true);
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  parserTraceEnableSwicth true");
                } else if (".openRecyclerLayoutPrefetchLog".equalsIgnoreCase(file.getName())) {
                    openRecyclerLayoutPrefetchLog = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openRecyclerLayoutPrefetchLog " + openRecyclerLayoutPrefetchLog);
                } else if (".openOnBeforeDeepCloneOpt".equalsIgnoreCase(file.getName())) {
                    isOpenOnBeforeDeepCloneOpt = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  isOpenOnBeforeDeepCloneOpt " + isOpenOnBeforeDeepCloneOpt);
                } else if (".closeOnBeforeDeepCloneOpt".equalsIgnoreCase(file.getName())) {
                    isOpenOnBeforeDeepCloneOpt = false;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  isOpenOnBeforeDeepCloneOpt " + isOpenOnBeforeDeepCloneOpt);
                } else if (".openFlattenOptimize".equalsIgnoreCase(file.getName())) {
                    openFlattenOptimize = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openFlattenOptimize " + openFlattenOptimize);
                } else if (".closeFlattenOptimize".equalsIgnoreCase(file.getName())) {
                    openFlattenOptimize = false;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openFlattenOptimize " + openFlattenOptimize);
                } else if (".openCommonOptimize".equalsIgnoreCase(file.getName())) {
                    openCommonOptimize = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openCommonOptimize " + openCommonOptimize);
                } else if (".closeCommonOptimize".equalsIgnoreCase(file.getName())) {
                    openCommonOptimize = false;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openCommonOptimize " + openCommonOptimize);
                } else if (".closeButterPreRender".equalsIgnoreCase(file.getName())) {
                    openPreRender = false;
                    Log.e("DXABGlobalManager", "init DXABGlobalManage  openPreRender " + openPreRender);
                } else if (".closeButter".equalsIgnoreCase(file.getName())) {
                    openButter = false;
                    Log.e("DXABGlobalManager", "init DXABGlobalManage  openButter " + openButter);
                } else if (".closeFlat".equalsIgnoreCase(file.getName())) {
                    openFlat = false;
                    Log.e("DXABGlobalManager", "init DXABGlobalManage  openFlat " + openFlat);
                } else if (".openForceLayout".equalsIgnoreCase(file.getName())) {
                    openForceLayout = true;
                    Log.e("DXABGlobalManager", "init DXABGlobalManage  openForceLayout " + openForceLayout);
                } else if (".openCollectMeasure".equalsIgnoreCase(file.getName())) {
                    openCollectMeasure = true;
                    Log.e("DXABGlobalManager", "init DXABGlobalManage  openCollectMeasure " + openCollectMeasure);
                } else if (".butterTemplateWhiteList".equalsIgnoreCase(file.getName())) {
                    templateWhiteList = DXIOUtils.getTextFromFile(file);
                } else if (".openMeasureCache".equalsIgnoreCase(file.getName())) {
                    openMeasureCache = true;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openMeasureCache " + openMeasureCache);
                } else if (".closeMeasureCache".equalsIgnoreCase(file.getName())) {
                    openMeasureCache = false;
                    Log.e("DXABGlobalManager", "initForTester DXABGlobalManage  openMeasureCache " + openMeasureCache);
                }
            }
            if (new File("/data/local/tmp/.trace_dx").exists()) {
                openSysTrace = true;
                DXTraceUtil.setTraceEnableSwitch(true);
                Log.e("DXABGlobalManager", "init DXABGlobalManage  openSysTrace " + openSysTrace);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static boolean isOpenSysTrace() {
        return openSysTrace;
    }

    public static boolean isOpenConsumeLog() {
        return openConsumeLog;
    }

    public static boolean isOpenReleaseLog() {
        return openReleaseLog;
    }

    public static boolean closeDebugException() {
        return closeDebugException;
    }

    public static boolean isOpenRecyclerLayoutPrefetchLog() {
        return openRecyclerLayoutPrefetchLog;
    }

    public static boolean isOpenEventChainLog() {
        return openEventChainLog;
    }

    public static boolean isOpenForceLayout() {
        return openForceLayout;
    }

    public static void init() {
        IDXABGlobalInterface iDXABGlobalInterface = idxabGlobalInterface;
        if (iDXABGlobalInterface == null) {
            return;
        }
        boolean z = false;
        isOpenOnBeforeDeepCloneOpt = iDXABGlobalInterface.isFeatureOpened(DinamicXEngine.getApplicationContext(), "dx_performace_opt_open_on_before_deep_clone") && DXConfigCenter.dinamicOpenOptimizeAB();
        DXRemoteLog.remoteLoge("DXABGlobalManage init  isOpenOnBeforeDeepCloneOpt " + isOpenOnBeforeDeepCloneOpt());
        Log.e("DXABGlobalManager", "DXABGlobalManage init  isOpenOnBeforeDeepCloneOpt " + isOpenOnBeforeDeepCloneOpt());
        if (idxabGlobalInterface.isFeatureOpened(DinamicXEngine.getApplicationContext(), "dx_performace_opt_open_flatten_opt") && DXConfigCenter.isDinamicFlattenOpt()) {
            z = true;
        }
        openFlattenOptimize = z;
        DXRemoteLog.remoteLoge("DXABGlobalManage init  openFlattenOptimize " + isOpenFlattenOpt());
        Log.e("DXABGlobalManager", "DXABGlobalManage init  openFlattenOptimize " + isOpenFlattenOpt());
        openCommonOptimize = idxabGlobalInterface.isFeatureOpened(DinamicXEngine.getApplicationContext(), "dx_performace_opt_common");
        DXRemoteLog.remoteLoge("DXABGlobalManage init  openCommonOptimize " + isOpenFlattenOpt());
        Log.e("DXABGlobalManager", "DXABGlobalManage init  openCommonOptimize " + isOpenFlattenOpt());
        openMeasureCache = idxabGlobalInterface.isFeatureOpened(DinamicXEngine.getApplicationContext(), "dx_performace_open_measure_cache");
        DXRemoteLog.remoteLoge("DXABGlobalManage init  openMeasureCache " + isOpenMeasureCache());
        Log.e("DXABGlobalManager", "DXABGlobalManage init  openMeasureCache " + isOpenMeasureCache());
    }

    public static boolean isOpenOnBeforeDeepCloneOpt() {
        return isOpenOnBeforeDeepCloneOpt;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public static boolean isOpenFlattenOpt() {
        return openFlattenOptimize;
    }

    public static boolean isOpenMeasureCache() {
        return openMeasureCache && DXConfigCenter.isDxEnableMeasureCache();
    }

    public static boolean isOpenCommonOpt() {
        return openCommonOptimize && DXConfigCenter.dinamicOpenOptimizeAB();
    }

    public static boolean conditionalNodeOpt() {
        return isOpenOnBeforeDeepCloneOpt && DXConfigCenter.dinamicOpenOptimizeAB();
    }
}
