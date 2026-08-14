package com.taobao.android.dinamicx;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.ability.IAbility;
import com.alibaba.ability.env.AbilityEnv;
import com.alibaba.ability.hub.AbilityHubAdapter;
import com.alibaba.android.bindingx.core.LogProxy;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.taobao.analysis.p1452v3.FalcoContainerSpan;
import com.taobao.android.abilitykit.AKAbilityEngine;
import com.taobao.android.abilitykit.AKIBuilderAbility;
import com.taobao.android.dinamic_v35.DXV3ComponentDescription;
import com.taobao.android.dinamicx.DXError;
import com.taobao.android.dinamicx.DXLowMemoryComponentCallback;
import com.taobao.android.dinamicx.DXRenderOptions;
import com.taobao.android.dinamicx.DXRootView;
import com.taobao.android.dinamicx.DXRuntimeContext;
import com.taobao.android.dinamicx.IDXApmManager;
import com.taobao.android.dinamicx.asyncrender.DXAsyncRenderCallback;
import com.taobao.android.dinamicx.asyncrender.DXAsyncRenderManager;
import com.taobao.android.dinamicx.asyncrender.DXViewPoolManager;
import com.taobao.android.dinamicx.asyncrender.batch.DXBatchAsyncRenderCallback;
import com.taobao.android.dinamicx.asyncrender.batch.DXBatchRenderWorkTask;
import com.taobao.android.dinamicx.bindingx.DXBindingXManager;
import com.taobao.android.dinamicx.bindingx.IDXNativeViewUpdater;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.config.IDXConfigInterface;
import com.taobao.android.dinamicx.eventchain.DXEventChainEventHandler;
import com.taobao.android.dinamicx.eventchain.DXEventChainExecuteOption;
import com.taobao.android.dinamicx.eventchain.DXEventChainManager;
import com.taobao.android.dinamicx.eventchain.DXEventChainResult;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.expression.event.DXMsgCenterEvent;
import com.taobao.android.dinamicx.expression.expr_v2.DXExprEngine;
import com.taobao.android.dinamicx.expression.expr_v2.IDXFunction;
import com.taobao.android.dinamicx.expression.parser.DXAbsDinamicDataParser;
import com.taobao.android.dinamicx.expression.parser.IDXDataParser;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.log.IDXRemoteDebugLog;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.model.DXReadWriteLongSparseArray;
import com.taobao.android.dinamicx.model.DXSyncLongSparseArray;
import com.taobao.android.dinamicx.monitor.DXAbsUmbrella;
import com.taobao.android.dinamicx.monitor.DXAppMonitor;
import com.taobao.android.dinamicx.monitor.DXLifeCycleMonitor;
import com.taobao.android.dinamicx.monitor.DXMetricKit;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.android.dinamicx.monitor.DXPerformBaselineUtil;
import com.taobao.android.dinamicx.monitor.DXTraceContant;
import com.taobao.android.dinamicx.monitor.DXTraceUtil;
import com.taobao.android.dinamicx.monitor.DXUmbrellaUtil;
import com.taobao.android.dinamicx.monitor.IDXAppMonitor;
import com.taobao.android.dinamicx.monitor.IDXMetricKit;
import com.taobao.android.dinamicx.monitor.opentracer.DXOpenTracerUtil;
import com.taobao.android.dinamicx.notification.DXNotificationCenter;
import com.taobao.android.dinamicx.notification.DXNotificationResult;
import com.taobao.android.dinamicx.notification.DXSignalProduce;
import com.taobao.android.dinamicx.notification.IDXNotificationListener;
import com.taobao.android.dinamicx.script.IDXJSEngine;
import com.taobao.android.dinamicx.template.DXButterWidgetNodeCacheManager;
import com.taobao.android.dinamicx.template.DXWidgetNodeCacheManager;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.template.download.IDXDownloader;
import com.taobao.android.dinamicx.template.download.IDXVirtualPriorityExecutor;
import com.taobao.android.dinamicx.template.loader.DXFileManager;
import com.taobao.android.dinamicx.template.loader.binary.DXHashConstant;
import com.taobao.android.dinamicx.thread.DXRunnableManager;
import com.taobao.android.dinamicx.timer.DXTimerListener;
import com.taobao.android.dinamicx.timer.DXTimerManager;
import com.taobao.android.dinamicx.util.DXCrashUtil;
import com.taobao.android.dinamicx.videoc.DXVideoControlConfig;
import com.taobao.android.dinamicx.videoc.DXVideoControlManager;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.dinamicx.widget.DXV3WrapperLayout;
import com.taobao.android.dinamicx.widget.DXV3WrapperWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.DXWidgetRefreshOption;
import com.taobao.android.dinamicx.widget.IDXAbTestInterface;
import com.taobao.android.dinamicx.widget.IDXBuilderWidgetNode;
import com.taobao.android.dinamicx.widget.IDXLanguageInterface;
import com.taobao.android.dinamicx.widget.IDXNewRichTextImageInterface;
import com.taobao.android.dinamicx.widget.IDXRichTextImageInterface;
import com.taobao.android.dinamicx.widget.IDXWebImageInterface;
import com.taobao.android.dinamicx.widget.IDXWebImageUrlInterface;
import com.taobao.android.dinamicx.widget.event.DXControlEventCenter;
import com.taobao.android.dinamicx.widget.utils.DXCloneUtils;
import com.taobao.android.dinamicx.widget.utils.DXScreenTool;
import com.taobao.android.dinamicx_v4.storage.DXEngineStorage;
import com.taobao.android.dxcommon.expression.DXNanoExprEngine;
import com.taobao.android.dxcommon.func.DXFuncEngine;
import com.taobao.android.dxv4common.logic.dex.DXModuleManager;
import com.taobao.android.dxv4common.model.variable.DXExpressionVar;
import com.taobao.android.dxv4common.v4protocol.IDXAttrProxy;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionEngine;
import com.taobao.android.dxv4common.v4protocol.IDXExpressionFunctionManager;
import com.taobao.android.dxv4common.v4protocol.IDXLogicEngine;
import com.taobao.android.dxv4common.v4protocol.IDXV4Function;
import com.taobao.android.launcher.DinamicXLauncherV3;
import java.io.File;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes6.dex */
public final class DinamicXEngine extends DXBaseClass implements DXLowMemoryComponentCallback.LowMemoryListener {
    public static final String ENGINE_INIT_ERROR_LOG_KEY = "DinamicXInitError";
    public static final String OPEN_TRACE_KEY_RENDER_TMPL = "renderForTemplate";
    public static final int REFRESH_TYPE_LAYOUT = 1;
    public static final int REFRESH_TYPE_PARSE = 0;
    public static final String RENDER_TEMPLATE = "renderTemplateTime";
    public static final String URL_SKIP_VERSION_KEY = "skipV";
    private static Context context = null;
    private static DXApmEventListener dxApmEventListener = null;
    private static Class<? extends IDXJSEngine> dxJSEngineClass = null;
    private static DXLowMemoryComponentCallback dxLowMemoryComponentCallback = null;
    private static volatile boolean hasInitialize = false;
    private static long initTime = 0;
    private static boolean isDebug = false;
    private AbilityHubAdapter abilityHubAdapter;
    DXBindingXManager bindingXManager;
    private DXLongSparseArray<IDXBuilderWidgetNode> butterWidgetNodeMap;
    DXButterV35RenderPipeline choreographer;
    private DXAsyncRenderManager dxAsyncRenderManager;
    DXControlEventCenter dxControlEventCenter;
    private final DXEngineConfig dxEngineConfig;
    private DXExprEngine dxExprEngine;
    private DXExprImpl dxExprImpl;
    private HashMap<String, IDXFunction> dxFunctionMap;
    private IDXLogicEngine dxLogicEngine;
    DXNanoExprEngine dxNanoExprEngine;
    protected DXNotificationCenter dxNotificationCenter;
    DXPipelineCacheManager dxPipelineCacheManager;
    private Map<String, DXRemoteChildTemplateManager> dxRemoteChildTemplateManagerMap;
    private DXRemoteTimeInterface dxRemoteTimeInterface;
    DXTemplateManager dxTemplateManager;
    ThreadLocal<DXTemplateManager> dxTemplateManagerThreadLocal;
    private DXTimerManager dxTimerManager;
    private DXVideoControlManager dxVideoControlManager;
    DXEngineStorage engineStorage;
    DXEventChainManager eventChainManager;
    private DXLongSparseArray<IDXEventHandler> eventHandlerMap;
    private boolean fullInitSuccess;
    DXFuncEngine funcEngine;
    private IDXAttrProxy idXAttrProxy;
    private IDXDarkModeInterface idxDarkModeInterface;
    private IDXDataProxy idxDataProxy;
    private IDXExpressionEngine idxExpressionEngine;
    private IDXNativeViewUpdater idxNativeViewUpdater;
    private IDXJSEngine idxjsEngine;
    private WeakReference<Activity> mActivityWeakReference;
    private Map<String, Map<String, AKIBuilderAbility>> megaAKMap;
    private Map<String, IAbility> megaAbilityMap;
    private DXLongSparseArray<IDXDataParser> parserMap;
    DXRenderPipeline pipeline;
    private DXViewDiffCacheManager viewDiffCacheManager;
    private DXLongSparseArray<IDXBuilderWidgetNode> widgetNodeMap;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DXRefreshType {
    }

    public void afterMountView(DXRootView dXRootView) {
    }

    public void beforeMountView(DXRootView dXRootView, int i) {
    }

    public void onCreate() {
    }

    public void onPause() {
    }

    public void onRestart() {
    }

    public void onStart() {
    }

    public void unmountView(DXRootView dXRootView) {
    }

    public static void initialize(Context context2) {
        initialize(context2, null);
    }

    public static synchronized void initialize(@NonNull Context context2, @Nullable DXGlobalInitConfig dXGlobalInitConfig) {
        try {
            DXRemoteLog.remoteLoge("开始初始化DX SDK Engine initialize ");
            Log.e("DinamicX", "开始初始化DX SDK Engine initialize ");
        } catch (Throwable th) {
            try {
                if (isDebug()) {
                    th.printStackTrace();
                }
                final String stackTrace = DXExceptionUtil.getStackTrace(th);
                DXRemoteLog.remoteLoge("DX SDK 初始化失败发生异常 " + stackTrace);
                new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.taobao.android.dinamicx.DinamicXEngine.1
                    @Override // java.lang.Runnable
                    public void run() {
                        DXError dXError = new DXError("initialize");
                        DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_INIT_ENV, DXError.DXError_EngineInitEnvException);
                        dXErrorInfo.reason = stackTrace;
                        dXError.dxErrorInfoList.add(dXErrorInfo);
                        DXAppMonitor.trackerError(dXError);
                        DinamicXEngine.logInitError(dXError);
                    }
                }, 10000L);
            } catch (Throwable unused) {
            }
        }
        if (hasInitialize) {
            return;
        }
        initTime = System.currentTimeMillis();
        Context applicationContext = context2.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        } else {
            context = context2;
        }
        if (dXGlobalInitConfig == null) {
            hasInitialize = true;
            return;
        }
        isDebug = dXGlobalInitConfig.isDebug;
        IDXRemoteDebugLog iDXRemoteDebugLog = dXGlobalInitConfig.remoteDebugLog;
        if (iDXRemoteDebugLog != null) {
            DXRemoteLog.setDinamicRemoteDebugLog(iDXRemoteDebugLog);
        }
        IDXAppMonitor iDXAppMonitor = dXGlobalInitConfig.appMonitor;
        if (iDXAppMonitor != null) {
            DXAppMonitor.setDxAppMonitor(iDXAppMonitor);
        }
        DXLongSparseArray<IDXDataParser> dXLongSparseArray = dXGlobalInitConfig.dxDataParserMap;
        if (dXLongSparseArray != null) {
            DXGlobalCenter.globalParserMap.putAll(dXLongSparseArray);
        }
        IDXMetricKit iDXMetricKit = dXGlobalInitConfig.dxMetricKit;
        if (iDXMetricKit != null) {
            DXMetricKit.setDxMetricKit(iDXMetricKit);
        }
        if (context == null) {
            DXError dXError = new DXError("initialize");
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_SDK_INIT_ENV, DXError.DXError_SDKInitException);
            dXErrorInfo.reason = applicationContext == null ? "applicationContext == null" : "";
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
            logInitError(dXError);
            DXRemoteLog.remoteLoge(dXErrorInfo.reason);
        }
        for (int i = 0; i < DXGlobalCenter.globalParserMap.size(); i++) {
            IDXDataParser iDXDataParserValueAt = DXGlobalCenter.globalParserMap.valueAt(i);
            if ((iDXDataParserValueAt instanceof DXAbsDinamicDataParser) && !TextUtils.isEmpty(((DXAbsDinamicDataParser) iDXDataParserValueAt).getDxFunctionName())) {
                DXExprEngine.registerFunction(((DXAbsDinamicDataParser) iDXDataParserValueAt).getDxFunctionName(), (DXAbsDinamicDataParser) iDXDataParserValueAt);
            }
        }
        DXLongSparseArray<IDXEventHandler> dXLongSparseArray2 = dXGlobalInitConfig.dxEventHandlerMap;
        if (dXLongSparseArray2 != null) {
            DXGlobalCenter.globalEventHandlerMap.putAll(dXLongSparseArray2);
        }
        for (int i2 = 0; i2 < DXGlobalCenter.globalEventHandlerMap.size(); i2++) {
            IDXEventHandler iDXEventHandlerValueAt = DXGlobalCenter.globalEventHandlerMap.valueAt(i2);
            if ((iDXEventHandlerValueAt instanceof DXAbsEventHandler) && !TextUtils.isEmpty(((DXAbsEventHandler) iDXEventHandlerValueAt).getDxFunctionName())) {
                DXExprEngine.registerFunction(((DXAbsEventHandler) iDXEventHandlerValueAt).getDxFunctionName(), (DXAbsEventHandler) iDXEventHandlerValueAt);
            }
        }
        DXLongSparseArray<IDXBuilderWidgetNode> dXLongSparseArray3 = dXGlobalInitConfig.dxWidgetMap;
        if (dXLongSparseArray3 != null) {
            DXGlobalCenter.globalWidgetNodeMap.putAll(dXLongSparseArray3);
        }
        DXLongSparseArray<IDXBuilderWidgetNode> dXLongSparseArray4 = dXGlobalInitConfig.dxButterWidgetMap;
        if (dXLongSparseArray4 != null) {
            DXGlobalCenter.globalButterWidgetNodeMap.putAll(dXLongSparseArray4);
        }
        IDXDownloader iDXDownloader = dXGlobalInitConfig.dxDownloader;
        if (iDXDownloader != null) {
            DXGlobalCenter.dxDownloader = iDXDownloader;
        }
        IDXWebImageInterface iDXWebImageInterface = dXGlobalInitConfig.dxWebImageInterface;
        if (iDXWebImageInterface != null) {
            DXGlobalCenter.dxWebImageInterface = iDXWebImageInterface;
        }
        IDXRichTextImageInterface iDXRichTextImageInterface = dXGlobalInitConfig.dxRichTextImageInterface;
        if (iDXRichTextImageInterface != null) {
            DXGlobalCenter.dxRichTextImageInterface = iDXRichTextImageInterface;
        }
        IDXNewRichTextImageInterface iDXNewRichTextImageInterface = dXGlobalInitConfig.dxNewRichTextImageInterface;
        if (iDXNewRichTextImageInterface != null) {
            DXGlobalCenter.dxNewRichTextImageInterface = iDXNewRichTextImageInterface;
        }
        IDXAbTestInterface iDXAbTestInterface = dXGlobalInitConfig.dxAbTestInterface;
        if (iDXAbTestInterface != null) {
            DXGlobalCenter.dxAbTestInterface = iDXAbTestInterface;
            DXABButterManager.idxAbTestInterface = iDXAbTestInterface;
        }
        IDXConfigInterface iDXConfigInterface = dXGlobalInitConfig.dxConfigInterface;
        if (iDXConfigInterface != null) {
            DXGlobalCenter.dxConfigInterface = iDXConfigInterface;
        }
        IDXWebImageInterface iDXWebImageInterface2 = dXGlobalInitConfig.dxImageInterface;
        if (iDXWebImageInterface2 != null) {
            DXGlobalCenter.dxNewImageInterface = iDXWebImageInterface2;
        }
        IDXHardwareInterface iDXHardwareInterface = dXGlobalInitConfig.dxHardwareInterface;
        if (iDXHardwareInterface != null) {
            DXGlobalCenter.dxHardwareInterface = iDXHardwareInterface;
        }
        DXConfigCenter.registerConfigListener();
        int i3 = dXGlobalInitConfig.screenOrientation;
        if (i3 != 0) {
            DXScreenTool._setGlobalOrientation(i3);
        }
        DXAbsUmbrella dXAbsUmbrella = dXGlobalInitConfig.umbrellaImpl;
        if (dXAbsUmbrella != null) {
            DXUmbrellaUtil.setUmbrellaImpl(dXAbsUmbrella);
        }
        IDXDarkModeInterface iDXDarkModeInterface = dXGlobalInitConfig.dxDarkModeInterface;
        if (iDXDarkModeInterface != null) {
            DXDarkModeCenter.dxDarkModeInterface = iDXDarkModeInterface;
        }
        IDXFrameRate iDXFrameRate = dXGlobalInitConfig.idxFrameRate;
        if (iDXFrameRate != null) {
            DXFrameRateScheduler.idxFrameRate = iDXFrameRate;
        }
        Class<? extends IDXJSEngine> cls = dXGlobalInitConfig.dxJSEngineClass;
        if (cls != null) {
            dxJSEngineClass = cls;
        }
        IDXElderInterface iDXElderInterface = dXGlobalInitConfig.idxElderInterface;
        if (iDXElderInterface != null) {
            DXElderCenter.elderInterface = iDXElderInterface;
        }
        IDXElderTextSizeStrategy iDXElderTextSizeStrategy = dXGlobalInitConfig.idxElderTextSizeStrategy;
        if (iDXElderTextSizeStrategy != null) {
            DXElderCenter.globalElderTextSizeStrategy = new DXElderStrategy(iDXElderTextSizeStrategy);
        }
        IDXWebImageUrlInterface iDXWebImageUrlInterface = dXGlobalInitConfig.idxWebImageUrlInterface;
        if (iDXWebImageUrlInterface != null) {
            DXGlobalCenter.dxWebImageUrlInterface = iDXWebImageUrlInterface;
        }
        DXDarkModeCenter.enableDarkModeSupport = dXGlobalInitConfig.enableDarkModeSupport;
        IDXAutoSizeInterface iDXAutoSizeInterface = dXGlobalInitConfig.idxAutoSizeInterface;
        if (iDXAutoSizeInterface != null) {
            DXGlobalCenter.idxAutoSizeInterface = iDXAutoSizeInterface;
        }
        DXGlobalCenter.idxv4Protocol = dXGlobalInitConfig.idxv4Protocol;
        IDXApmManager iDXApmManager = dXGlobalInitConfig.idxApmManager;
        if (iDXApmManager != null) {
            DXGlobalCenter.idxApmManager = iDXApmManager;
        }
        List<IDXV4Function> list = dXGlobalInitConfig.globalV4FunctionList;
        if (list != null) {
            registerV4GlobalFunction(list);
        }
        IDXABGlobalInterface iDXABGlobalInterface = dXGlobalInitConfig.idxabGlobalInterface;
        if (iDXABGlobalInterface != null) {
            DXABGlobalManager.idxabGlobalInterface = iDXABGlobalInterface;
        }
        IDXPerformanceInterface iDXPerformanceInterface = dXGlobalInitConfig.idxPerformanceInterface;
        if (iDXPerformanceInterface != null) {
            DXGlobalCenter.idxPerformanceInterface = iDXPerformanceInterface;
        }
        IDXVirtualPriorityExecutor iDXVirtualPriorityExecutor = dXGlobalInitConfig.idxVirtualPriorityExecutor;
        if (iDXVirtualPriorityExecutor != null) {
            DXGlobalCenter.idxVirtualPriorityExecutor = iDXVirtualPriorityExecutor;
        }
        IDXLanguageInterface iDXLanguageInterface = dXGlobalInitConfig.mIDXLanguageInterface;
        if (iDXLanguageInterface != null) {
            DXGlobalCenter.mIDXLanguageInterface = iDXLanguageInterface;
        }
        DXWidgetNodeCacheManager.getInstance().initWhiteList();
        DXButterWidgetNodeCacheManager.getInstance().initWhiteList();
        registerLowMemoryComponentCallback(getApplicationContext());
        DXLifeCycleMonitor.init(getApplicationContext());
        DXLifeCycleMonitor.uploadToAppMonitor();
        registerApmEventListener();
        DXModuleManager.getInstance().init();
        DXABGlobalManager.init();
        DXABGlobalManager.initForTester();
        DXABButterManager.init();
        hasInitialize = true;
        Log.e("DinamicX", "完成DX SDK Engine initialize");
        DXRemoteLog.remoteLoge("完成DX SDK Engine initialize ");
    }

    private static void registerV4GlobalFunction(List<IDXV4Function> list) {
        for (IDXV4Function iDXV4Function : list) {
            if (iDXV4Function != null && !TextUtils.isEmpty(iDXV4Function.getDxFunctionName())) {
                IDXExpressionFunctionManager.BUILD_IN_FUNC_MAP.put(iDXV4Function.getDxFunctionName(), DXExpressionVar.ofFunction(iDXV4Function));
            }
        }
        list.clear();
    }

    private static void registerLowMemoryComponentCallback(@Nullable Context context2) {
        if (DXConfigCenter.isEnableLowMemoryCallback()) {
            DXLowMemoryComponentCallback dXLowMemoryComponentCallback = new DXLowMemoryComponentCallback(DXConfigCenter.isEnableLowMemoryMonitor());
            dxLowMemoryComponentCallback = dXLowMemoryComponentCallback;
            if (context2 != null) {
                context2.registerComponentCallbacks(dXLowMemoryComponentCallback);
            }
            if (isDebug()) {
                DXLog.m78477e("DXConfigCenter", "全局 LowMemory 监听开");
                return;
            }
            return;
        }
        if (isDebug()) {
            DXLog.m78477e("DXConfigCenter", "全局 LowMemory 监听关");
        }
    }

    private static void registerApmEventListener() {
        IDXApmManager dxApmManager = DXGlobalCenter.getDxApmManager();
        if (dxApmManager == null) {
            return;
        }
        DXApmEventListener dXApmEventListener = new DXApmEventListener();
        dxApmEventListener = dXApmEventListener;
        dxApmManager.addApmEventListener(dXApmEventListener);
        if (DXConfigCenter.isStopSignalBackground()) {
            registerApmEventListener(DXSignalProduce.getInstance());
        }
    }

    public DinamicXEngine(@NonNull DXEngineConfig dXEngineConfig) {
        String bizType;
        super(new DXEngineContext(dXEngineConfig));
        this.fullInitSuccess = true;
        String str = null;
        this.mActivityWeakReference = null;
        if (dXEngineConfig == null) {
            if (isDebug()) {
                throw new RuntimeException("DXEngineConfig cannot be null");
            }
            DXRemoteLog.remoteLoge("构建DXEngine的时候，DXEngineConfig cannot be null");
            Log.e("DinamicX", "构建DXEngine的时候，DXEngineConfig cannot be null");
            bizType = null;
        } else {
            bizType = dXEngineConfig.getBizType();
            checkInit(dXEngineConfig.getBizType());
        }
        DXRemoteLog.remoteLoge("开始构造DXEngine " + bizType);
        Log.e("DinamicX", "开始构造DXEngine " + bizType);
        if (!hasInitialize || getApplicationContext() == null) {
            if (isDebug()) {
                throw new RuntimeException("DinamicX not initialize");
            }
            DXError dXError = new DXError(this.bizType);
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_INIT, DXError.DXError_EngineInitContextNUll);
            String str2 = !hasInitialize ? "没有初始化" : "context == null";
            dXErrorInfo.reason = str2;
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
            this.fullInitSuccess = false;
            logInitError(dXError);
            str = str2;
        }
        this.dxEngineConfig = dXEngineConfig;
        try {
            this.engineContext.setEngine(this);
            this.parserMap = new DXLongSparseArray<>(DXGlobalCenter.globalParserMap);
            this.eventHandlerMap = new DXLongSparseArray<>(DXGlobalCenter.globalEventHandlerMap);
            this.widgetNodeMap = initWidgetMap();
            this.dxControlEventCenter = new DXControlEventCenter();
            this.dxNotificationCenter = new DXNotificationCenter(getConfig());
            DXTemplateManager dXTemplateManagerInitDXTemplateManager = initDXTemplateManager();
            this.dxTemplateManager = dXTemplateManagerInitDXTemplateManager;
            dXTemplateManagerInitDXTemplateManager.setUpMaxDowngradeCount(getConfig().downgradeType);
            DXRemoteLog.remoteLoge("Engine 构造 dxTemplateManager" + this.dxTemplateManager);
            this.dxPipelineCacheManager = new DXPipelineCacheManager(this.engineContext);
            this.pipeline = createPipeline(this.engineContext, this.dxTemplateManager);
            if (dXEngineConfig.isEnableSmoothButter()) {
                DXButterV35RenderPipeline dXButterV35RenderPipeline = new DXButterV35RenderPipeline(this.engineContext, this.dxTemplateManager);
                this.choreographer = dXButterV35RenderPipeline;
                this.butterWidgetNodeMap = dXButterV35RenderPipeline.wrapKernelWidgetNodes(this.widgetNodeMap);
            }
        } catch (Throwable th) {
            this.fullInitSuccess = false;
            DXError dXError2 = new DXError(this.bizType);
            DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_INIT, 30002);
            dXErrorInfo2.reason = "30002 reason=" + str + "-" + DXExceptionUtil.getStackTrace(th);
            dXError2.dxErrorInfoList.add(dXErrorInfo2);
            DXAppMonitor.trackerError(dXError2);
            DXExceptionUtil.printStack(th);
            logInitError(dXError2);
        }
        processWindowChanged(false);
        initBindingX();
        initAsyncRenderManager();
        initTimerManager(dXEngineConfig);
        initEventChainManager();
        initDXScriptEngine(dXEngineConfig);
        DXConfigCenter.initConfig();
        initDXVideoControlManager(dXEngineConfig);
        initViewCacheManager();
        initLowMemoryListener();
        DXLifeCycleMonitor.addEngine(this);
        initV4();
        initMega();
        initNano();
        DXRemoteLog.remoteLoge("完成构造DXEngine " + bizType);
        Log.e("DinamicX", "完成构造DXEngine " + bizType);
    }

    private void checkInit(String str) {
        try {
            if (DXConfigCenter.needCheckSdkInit() && !hasInitialize) {
                DinamicXLauncherV3.class.getMethod("init", Application.class, HashMap.class).invoke(null, getSystemApp(), null);
                Log.e("DinamicX", "DX 没有在启动任务初始化，补偿初始化" + str);
                DXRemoteLog.remoteLoge("DX 没有在启动任务初始化，补偿初始化" + str);
                DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_INIT_ENV, DXError.DXError_INIT_30021, "进行dx sdkde 补偿初始化");
            }
        } catch (Exception e) {
            DXRemoteLog.remoteLoge(str + "DX 没有在启动任务初始化，补偿初始化" + DXExceptionUtil.getStackTrace(e));
        }
    }

    private void initV4() {
        try {
            this.idxExpressionEngine = (IDXExpressionEngine) DXGlobalCenter.getIdxv4Protocol().getIdxExpressionEngine().getClass().newInstance();
            initDXV4LogicEngine();
            this.engineStorage = new DXEngineStorage();
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_INIT_ENV, DXError.DXError_INIT_V4, DXExceptionUtil.getStackTrace(th));
        }
    }

    private void initMega() {
        this.abilityHubAdapter = new AbilityHubAdapter(new AbilityEnv("bizId", "dx"), false);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        this.megaAbilityMap = concurrentHashMap;
        concurrentHashMap.putAll(DXGlobalCenter.dxGlobalMegaAbility);
    }

    private void initLowMemoryListener() {
        DXLowMemoryComponentCallback dXLowMemoryComponentCallback = dxLowMemoryComponentCallback;
        if (dXLowMemoryComponentCallback != null) {
            dXLowMemoryComponentCallback.registerLowMemoryListener(this);
        }
    }

    private void initViewCacheManager() {
        this.viewDiffCacheManager = new DXViewDiffCacheManager();
    }

    private void initDXVideoControlManager(DXEngineConfig dXEngineConfig) {
        try {
            this.dxVideoControlManager = new DXVideoControlManager(dXEngineConfig.getVideoControlConfig() != null ? dXEngineConfig.getVideoControlConfig() : DXVideoControlConfig.defaultConfig(), this.bizType);
            if (DXConfigCenter.isOpenVideoControl() && dXEngineConfig.isEnableVideoControl()) {
                this.dxVideoControlManager.enableVideoControl();
            }
        } catch (Throwable th) {
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_VIDEO_CONTROL, DXMonitorConstant.DX_VIDEO_CONTROL_INIT_CRASH, DXError.DX_VIDEO_CONTROL_INIT_CRASH, " initTime: " + initTime + " curTime: " + System.currentTimeMillis() + " trace: " + DXExceptionUtil.getStackTrace(th));
        }
    }

    @Deprecated
    public boolean engineInitSuccess() {
        return this.fullInitSuccess;
    }

    private void initTimerManager(@NonNull DXEngineConfig dXEngineConfig) {
        try {
            this.dxTimerManager = new DXTimerManager(dXEngineConfig.getTickInterval());
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_INIT, DXError.DXERROR_ENGINE_INIT_EXCEPTION_TIMER_ERROR, DXExceptionUtil.getStackTrace(th));
        }
    }

    public void registerTimerListener(DXTimerListener dXTimerListener, long j) {
        this.dxTimerManager.registerListener(dXTimerListener, j);
    }

    public void unregisterTimerListener(DXTimerListener dXTimerListener) {
        this.dxTimerManager.unregisterListener(dXTimerListener);
    }

    private void initAsyncRenderManager() {
        try {
            this.dxAsyncRenderManager = new DXAsyncRenderManager(this.engineContext);
        } catch (Throwable th) {
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_ASYNC_RENDER, DXMonitorConstant.DX_ASYNC_RENDER_INIT_CRASH, DXError.V3_ASYNC_RENDER_INIT_CRASH, DXExceptionUtil.getStackTrace(th));
        }
    }

    private void initBindingX() {
        try {
            this.bindingXManager = new DXBindingXManager(this.engineContext);
            if (isDebug()) {
                LogProxy.sEnableLog = false;
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_BINDINGX, DXMonitorConstant.DX_BINDINGX_CRASH, DXError.BINDINGX_INIT_CRASH, DXExceptionUtil.getStackTrace(th));
        }
    }

    public IDXJSEngine getDXJSEngine() {
        return this.idxjsEngine;
    }

    private void initEventChainManager() {
        try {
            this.eventChainManager = new DXEventChainManager(this.engineContext);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th, false);
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_EVENTCHAIN, DXMonitorConstant.DX_EVENTCHAIN_CRASH, DXError.EVENTCHAIN_INIT_CRASH, DXExceptionUtil.getStackTrace(th));
        }
    }

    private void initDXV4LogicEngine() {
        try {
            Class<? extends IDXLogicEngine> dxLogicEngineClass = DXGlobalCenter.getIdxv4Protocol().getDxLogicEngineClass();
            if (dxLogicEngineClass != null) {
                this.dxLogicEngine = dxLogicEngineClass.newInstance();
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_V4_LOGIC, DXMonitorConstant.DX_MONITOR_V4_LOGIC_ERROR, DXError.DXSCRIPT_V4_LOGIC_ERROR, DXExceptionUtil.getStackTrace(th));
        }
    }

    public IDXLogicEngine getDxLogicEngine() {
        return this.dxLogicEngine;
    }

    private void initDXScriptEngine(DXEngineConfig dXEngineConfig) {
        try {
            DXExprEngine dXExprEngine = new DXExprEngine();
            this.dxExprEngine = dXExprEngine;
            this.engineContext.setDXExprEngine(dXExprEngine);
            this.dxFunctionMap = new HashMap<>();
            Class<? extends IDXJSEngine> cls = dxJSEngineClass;
            if (cls != null) {
                this.idxjsEngine = cls.newInstance();
            }
            DXExprImpl dXExprImpl = new DXExprImpl(this.dxFunctionMap, this.idxjsEngine);
            this.dxExprImpl = dXExprImpl;
            this.engineContext.setDXExprImpl(dXExprImpl);
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            DXAppMonitor.trackerError(this.bizType, null, DXMonitorConstant.DX_MONITOR_SCRIPT, DXMonitorConstant.DX_MONITOR_SCRIPT_ERROR, DXError.DXSCRIPT_INIT_ERROR, DXExceptionUtil.getStackTrace(th));
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public DXEventChainManager getEventChainManager() {
        return this.eventChainManager;
    }

    @Override // com.taobao.android.dinamicx.DXBaseClass
    public DXEngineConfig getConfig() {
        return this.dxEngineConfig;
    }

    public DXResult<DXRootView> renderTemplate(DXRootView dXRootView, JSONObject jSONObject) {
        if (dXRootView != null) {
            try {
                if (dXRootView.getContext() != null && dXRootView.dxTemplateItem != null) {
                    return renderTemplate(dXRootView.getContext(), jSONObject, dXRootView, DXScreenTool.getDefaultWidthSpec(), DXScreenTool.getDefaultHeightSpec(), (Object) null);
                }
            } catch (Throwable th) {
                if (isDebug()) {
                    th.printStackTrace();
                }
                DXError dXError = new DXError(this.bizType);
                if (dXRootView != null) {
                    dXError.dxTemplateItem = dXRootView.dxTemplateItem;
                }
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DXError_EngineRenderException);
                dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
                return new DXResult<>(dXError);
            }
        }
        DXError dXError2 = new DXError(this.bizType);
        DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DXError_EngineRenderException);
        dXErrorInfo2.reason = "dxRootView == null || dxRootView.getContext() == null || dxRootView.dxTemplateItem == null";
        dXError2.dxErrorInfoList.add(dXErrorInfo2);
        DXAppMonitor.trackerError(dXError2);
        return new DXResult<>(dXError2);
    }

    public DXResult<DXRootView> renderTemplate(Context context2, JSONObject jSONObject, @NonNull DXRootView dXRootView, int i, int i2, Object obj) {
        DXTemplateItem dXTemplateItem;
        try {
            dXTemplateItem = dXRootView.dxTemplateItem;
            try {
                return renderTemplate(context2, dXRootView, dXTemplateItem, jSONObject, -1, new DXRenderOptions.Builder().withWidthSpec(i).withHeightSpec(i2).withObjectUserContext(obj).build());
            } catch (Throwable th) {
                th = th;
                DXExceptionUtil.printStack(th);
                DXError dXError = new DXError(this.bizType);
                dXError.dxTemplateItem = dXTemplateItem;
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DXError_EngineRenderException);
                dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            dXTemplateItem = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fd A[Catch: all -> 0x0231, TRY_ENTER, TryCatch #0 {all -> 0x0231, blocks: (B:24:0x00dd, B:26:0x00e1, B:28:0x00ea, B:36:0x0114, B:41:0x011f, B:35:0x00fd), top: B:146:0x00dd }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0237  */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.taobao.android.dinamicx.DXRenderPipeline] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.taobao.android.dinamicx.DXRenderOptions] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.taobao.android.dinamicx.DXRenderOptions] */
    /* JADX WARN: Type inference failed for: r1v15, types: [com.taobao.android.dinamicx.DXButterV35RenderPipeline] */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.taobao.android.dinamicx.DXRenderOptions] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r31v0, types: [com.taobao.android.dinamicx.DXBaseClass, com.taobao.android.dinamicx.DinamicXEngine] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public DXResult<DXRootView> renderTemplate(final Context context2, final DXRootView dXRootView, DXTemplateItem dXTemplateItem, JSONObject jSONObject, int i, DXRenderOptions dXRenderOptions) {
        ?? r13;
        boolean z;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        ?? r12 = dXRenderOptions;
        String str6 = DXTraceContant.DX_RENDER_TEMPLATE;
        try {
        } catch (Throwable th) {
            th = th;
            r12 = DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER;
            r13 = DXMonitorConstant.DX_MONITOR_ENGINE;
        }
        if (dXTemplateItem == null) {
            DXRemoteLog.remoteLoge(this.bizType, "renderTemplate", null, null, "DXTemplate 为空 + positon=" + i);
            DXResult<DXRootView> dXResult = new DXResult<>();
            dXResult.setResult(null);
            DXError dXError = new DXError(this.bizType);
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DXERROR_ENGINERENDER_TEMPLATE_NULL);
            StringBuilder sb = new StringBuilder();
            sb.append("position=");
            sb.append(i);
            sb.append("data=");
            sb.append(jSONObject != null ? "data is not null" : "data is null");
            dXErrorInfo.reason = sb.toString();
            dXError.dxErrorInfoList.add(dXErrorInfo);
            dXResult.setDxError(dXError);
            return dXResult;
        }
        if (!dXTemplateItem.checkValid()) {
            DXResult<DXRootView> dXResult2 = new DXResult<>();
            dXResult2.setResult(null);
            DXError dXError2 = new DXError(this.bizType);
            DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DXERROR_ENGINERENDER_INVALID_PARAMS);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("参数校验不合法 position=");
            sb2.append(i);
            sb2.append("data=");
            sb2.append(jSONObject != null ? "data is not null" : "data is null");
            dXErrorInfo2.reason = sb2.toString();
            dXError2.dxErrorInfoList.add(dXErrorInfo2);
            dXResult2.setDxError(dXError2);
            DXAppMonitor.trackerError(dXError2);
            return dXResult2;
        }
        dXTemplateItem.setEngineEnableButter(this.dxEngineConfig.isEnableSmoothButter());
        if (dXTemplateItem.isEnableButter(this.bizType)) {
            try {
                if (!(dXRootView instanceof DXButterRootView) || ((DXButterRootView) dXRootView).isV3()) {
                    str2 = "renderTemplateTime";
                    str = DXMonitorConstant.DX_MONITOR_ENGINE;
                    z = false;
                    str3 = "DinamicX";
                } else if (!isDebug()) {
                    try {
                        if (DXABGlobalManager.isOpenReleaseLog()) {
                            Log.e("DinamicX", "start enableButter" + dXTemplateItem.name);
                        }
                        long jNanoTime = System.nanoTime();
                        DXButterRootView dXButterRootView = (DXButterRootView) dXRootView;
                        ?? r18 = r12 == 0 ? DXRenderOptions.DEFAULT_RENDER_OPTIONS : r12;
                        str2 = "renderTemplateTime";
                        str = DXMonitorConstant.DX_MONITOR_ENGINE;
                        z = false;
                        try {
                            DXRuntimeContext dXRuntimeContextMakeRuntimeContextWithButter = makeRuntimeContextWithButter(context2, dXTemplateItem, jSONObject, dXButterRootView, r18);
                            DXResult<DXRootView> dXResultRenderInRootView = this.choreographer.renderInRootView(dXButterRootView, dXRuntimeContextMakeRuntimeContextWithButter, i, r18);
                            long jNanoTime2 = System.nanoTime() - jNanoTime;
                            dXRuntimeContextMakeRuntimeContextWithButter.putPerformTrackerData(str2, String.valueOf(jNanoTime2 / 1000000.0f));
                            dXRuntimeContextMakeRuntimeContextWithButter.putPerformTrackerData("isNewPipeline", "true");
                            trackerPerformWithRenderTemplate(dXTemplateItem, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, jNanoTime2, dXRuntimeContextMakeRuntimeContextWithButter.getDxPerformTrackerData());
                            if (isDebug() || DXABGlobalManager.isOpenConsumeLog()) {
                                DXLog.logConsume("v35 renderTemplate ", dXTemplateItem.getIdentifier() + JSON.toJSONString(dXRuntimeContextMakeRuntimeContextWithButter.getDxPerformTrackerData()));
                            }
                            if (isDebug() || DXABGlobalManager.isOpenReleaseLog()) {
                                if (dXResultRenderInRootView == null || !dXResultRenderInRootView.hasError()) {
                                    str3 = "DinamicX";
                                } else {
                                    str3 = "DinamicX";
                                    Log.e(str3, dXResultRenderInRootView.getDxError().toString());
                                }
                                if (dXResultRenderInRootView != null && dXResultRenderInRootView.result != null) {
                                    dXResultRenderInRootView.setPerfromTrackData(dXRuntimeContextMakeRuntimeContextWithButter.getDxPerformTrackerData());
                                    dXResultRenderInRootView.result.setPerfromTrackData(dXRuntimeContextMakeRuntimeContextWithButter.getDxPerformTrackerData());
                                }
                                DXButterRootView dXButterRootView2 = (DXButterRootView) dXResultRenderInRootView.result;
                                if (dXButterRootView2 != null && dXButterRootView2.isV3()) {
                                    if (isDebug() || DXABGlobalManager.isOpenConsumeLog()) {
                                        DXLog.logConsume("template 降级到 V3" + dXTemplateItem.getIdentifier());
                                    }
                                    dXTemplateItem.downgradeV3(this.bizType);
                                }
                                return dXResultRenderInRootView;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            r12 = DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER;
                            r13 = str;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r13 = DXMonitorConstant.DX_MONITOR_ENGINE;
                        r12 = DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER;
                        z = false;
                    }
                }
                String[] strArr = new String[3];
                strArr[z ? 1 : 0] = DXTraceContant.DX_RENDER_TEMPLATE;
                strArr[1] = " : ";
                strArr[2] = dXTemplateItem.getIdentifier();
                DXTraceUtil.beginSection(strArr);
                long jNanoTime3 = System.nanoTime();
                ?? r20 = r12 == 0 ? DXRenderOptions.DEFAULT_RENDER_OPTIONS : r12;
                String str7 = str3;
                FalcoContainerSpan falcoContainerSpan = null;
                DXRuntimeContext dXRuntimeContextMakeRuntimeContext = makeRuntimeContext(context2, dXRootView, dXTemplateItem, jSONObject, this.pipeline, r20);
                if (DXOpenTracerUtil.optimizePerformance() || r20.getOpenTraceContext() == null || !getConfig().isEnableFullTrace()) {
                    str4 = DXTraceContant.DX_RENDER_TEMPLATE;
                    str5 = str2;
                    r13 = str6;
                } else {
                    FalcoContainerSpan falcoContainerSpanBuildContainerOpenTrackSpan = DXOpenTracerUtil.buildContainerOpenTrackSpan(r20.getOpenTraceContext(), "DX", str2);
                    Object[] objArr = new Object[2];
                    objArr[z ? 1 : 0] = dXTemplateItem.name;
                    str4 = DXTraceContant.DX_RENDER_TEMPLATE;
                    str5 = str2;
                    r13 = 1;
                    objArr[1] = Long.valueOf(dXTemplateItem.version);
                    DXOpenTracerUtil.setTracerTag(falcoContainerSpanBuildContainerOpenTrackSpan, OPEN_TRACE_KEY_RENDER_TMPL, String.format("templateInfo:name:%s,version:%s", objArr));
                    dXRuntimeContextMakeRuntimeContext.setOpenTracerSpan(falcoContainerSpanBuildContainerOpenTrackSpan);
                    falcoContainerSpan = falcoContainerSpanBuildContainerOpenTrackSpan;
                }
                DXAsyncRenderManager dXAsyncRenderManager = this.dxAsyncRenderManager;
                if (dXAsyncRenderManager != null) {
                    dXAsyncRenderManager.beforeRenderTemplate(dXRuntimeContextMakeRuntimeContext);
                }
                DXMetricKit.putDxTemplateInfo(dXTemplateItem);
                boolean zIsDinamicFixRepeatRender = DXConfigCenter.isDinamicFixRepeatRender();
                try {
                    if (zIsDinamicFixRepeatRender) {
                        if (dXRootView.isRendering) {
                            DXPendingRenderInfo dXPendingRenderInfo = new DXPendingRenderInfo();
                            dXPendingRenderInfo.data = jSONObject;
                            dXPendingRenderInfo.position = i;
                            dXPendingRenderInfo.templateItem = dXTemplateItem;
                            dXPendingRenderInfo.renderOptions = r12;
                            dXRootView.addPendingInfo(dXPendingRenderInfo);
                            DXResult<DXRootView> dXResult3 = new DXResult<>();
                            DXError dXError3 = new DXError(this.bizType);
                            DXError.DXErrorInfo dXErrorInfo3 = new DXError.DXErrorInfo(str, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, DXError.DXERROR_ENGINERENDER_INVALID_PARAMS);
                            dXErrorInfo3.reason = "当前模板正在渲染中";
                            dXError3.dxErrorInfoList.add(dXErrorInfo3);
                            dXResult3.setDxError(dXError3);
                            dXResult3.setResult(dXRootView);
                            DXAppMonitor.trackerError(dXError3);
                            return dXResult3;
                        }
                        dXRootView.isRendering = true;
                    }
                    DXResult<DXRootView> dXResultRenderInRootView2 = this.pipeline.renderInRootView(dXRootView, dXRuntimeContextMakeRuntimeContext, i, r20);
                    if (zIsDinamicFixRepeatRender) {
                        dXRootView.isRendering = z;
                        final DXPendingRenderInfo dXPendingRenderInfoPopPendingInfo = dXRootView.popPendingInfo();
                        if (dXPendingRenderInfoPopPendingInfo != null) {
                            DXRemoteLog.remoteLoge("通过pending queue 进行渲染");
                            DXRunnableManager.runOnUIThread(new Runnable() { // from class: com.taobao.android.dinamicx.DinamicXEngine.2
                                @Override // java.lang.Runnable
                                public void run() {
                                    DinamicXEngine dinamicXEngine = DinamicXEngine.this;
                                    Context context3 = context2;
                                    DXRootView dXRootView2 = dXRootView;
                                    DXPendingRenderInfo dXPendingRenderInfo2 = dXPendingRenderInfoPopPendingInfo;
                                    dinamicXEngine.renderTemplate(context3, dXRootView2, dXPendingRenderInfo2.templateItem, dXPendingRenderInfo2.data, dXPendingRenderInfo2.position, dXPendingRenderInfo2.renderOptions);
                                }
                            });
                        }
                    }
                    if (dXResultRenderInRootView2 != null && dXResultRenderInRootView2.result != null && dXRuntimeContextMakeRuntimeContext != null) {
                        dXResultRenderInRootView2.setPerfromTrackData(dXRuntimeContextMakeRuntimeContext.getDxPerformTrackerData());
                        dXResultRenderInRootView2.result.setPerfromTrackData(dXRuntimeContextMakeRuntimeContext.getDxPerformTrackerData());
                    }
                    if (dXRuntimeContextMakeRuntimeContext != null && dXRuntimeContextMakeRuntimeContext.getDxTemplateItem() != null) {
                        DXCrashUtil.resetInfo(dXRuntimeContextMakeRuntimeContext.getDxTemplateItem().getName(), dXRuntimeContextMakeRuntimeContext.getDxTemplateItem().getVersion(), dXRuntimeContextMakeRuntimeContext.getBizType(), Thread.currentThread().getName(), "main");
                    }
                    if (isDebug() && dXResultRenderInRootView2 != null && dXResultRenderInRootView2.hasError()) {
                        String[] strArr2 = new String[1];
                        strArr2[z ? 1 : 0] = dXResultRenderInRootView2.getDxError().toString();
                        DXLog.m78477e(str7, strArr2);
                    }
                    long jNanoTime4 = System.nanoTime() - jNanoTime3;
                    if (isDebug()) {
                        dXResultRenderInRootView2.setDxPrefInfo(new DXPerformInfo());
                        dXResultRenderInRootView2.getDxPrefInfo().countTime = jNanoTime4 / 1000000.0f;
                    }
                    dXRuntimeContextMakeRuntimeContext.putPerformTrackerData(str5, String.valueOf(jNanoTime4 / 1000000.0f));
                    trackerPerformWithRenderTemplate(dXTemplateItem, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER, jNanoTime4, dXRuntimeContextMakeRuntimeContext.getDxPerformTrackerData());
                    DXOpenTracerUtil.openTracerFinish(falcoContainerSpan);
                    DXPerformBaselineUtil.trace(str4, jNanoTime4, dXTemplateItem);
                    if (DXABGlobalManager.isOpenConsumeLog()) {
                        String[] strArr3 = new String[2];
                        strArr3[z ? 1 : 0] = "renderTemplate ";
                        strArr3[1] = dXTemplateItem.getIdentifier() + JSON.toJSONString(dXRuntimeContextMakeRuntimeContext.getDxPerformTrackerData());
                        DXLog.logConsume(strArr3);
                    }
                    return dXResultRenderInRootView2;
                } catch (Throwable th4) {
                    th = th4;
                }
            } catch (Throwable th5) {
                th = th5;
                str = DXMonitorConstant.DX_MONITOR_ENGINE;
                z = false;
                r12 = DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_RENDER;
                r13 = str;
            }
        }
        try {
            DXExceptionUtil.printStack(th);
            DXError dXError4 = new DXError(this.bizType);
            dXError4.dxTemplateItem = dXTemplateItem;
            DXError.DXErrorInfo dXErrorInfo4 = new DXError.DXErrorInfo(r13, r12, DXError.DXError_EngineRenderException);
            dXErrorInfo4.reason = DXExceptionUtil.getStackTrace(th);
            dXError4.dxErrorInfoList.add(dXErrorInfo4);
            DXAppMonitor.trackerError(dXError4);
            DXResult<DXRootView> dXResult4 = new DXResult<>();
            dXResult4.setResult(dXRootView);
            dXResult4.setDxError(dXError4);
            dXRootView.isRendering = z;
            return dXResult4;
        } finally {
            DXTraceUtil.endSection();
        }
    }

    public void refreshTemplateWithNode(DXWidgetNode dXWidgetNode, int i, DXWidgetRefreshOption dXWidgetRefreshOption) {
        if (dXWidgetNode == null) {
            return;
        }
        if (dXWidgetRefreshOption == null) {
            dXWidgetRefreshOption = new DXWidgetRefreshOption();
        }
        if (i == 0) {
            dXWidgetNode.setNeedParse(dXWidgetRefreshOption);
        } else if (i == 1) {
            dXWidgetNode.setNeedLayout(dXWidgetRefreshOption);
        }
        DXLog.m78471d("完成局部刷新");
    }

    public void preRenderXTemplate(Context context2, DXTemplateItem dXTemplateItem, JSONObject jSONObject, int i, DXRenderOptions dXRenderOptions) {
        DXRenderOptions dXRenderOptionsBuild;
        if (dXTemplateItem == null) {
            return;
        }
        dXTemplateItem.setEngineEnableButter(this.dxEngineConfig.isEnableSmoothButter());
        if (dXTemplateItem.isEnableButter(this.bizType)) {
            if (dXRenderOptions != null) {
                dXRenderOptionsBuild = new DXRenderOptions.Builder().withPreType(4).withWidthSpec(dXRenderOptions.getWidthSpec()).withHeightSpec(dXRenderOptions.getHeightSpec()).withUserContext(dXRenderOptions.getUserContext()).withObjectUserContext(dXRenderOptions.getObjectUserContext()).build();
            } else {
                dXRenderOptionsBuild = DXRenderOptions.DEFAULT_PRERENDER_X_OPTIONS;
            }
            preRenderTemplate(context2, dXTemplateItem, jSONObject, i, dXRenderOptionsBuild);
            return;
        }
        preRenderTemplate(context2, dXTemplateItem, jSONObject, i, dXRenderOptions);
    }

    public void preRenderTemplate(final Context context2, final DXTemplateItem dXTemplateItem, final JSONObject jSONObject, int i, final DXRenderOptions dXRenderOptions) {
        if (!DXConfigCenter.isEnableDx3PreRender(this.bizType) || DXConfigCenter.isHuaWeiPreRenderRom910() || this.dxAsyncRenderManager == null || dXTemplateItem == null) {
            return;
        }
        DXLog.releaseLog("开始 preRenderTemplate ", dXTemplateItem.getIdentifier() + TextNode.PADDING_TEXT + dXTemplateItem.isEnableButter);
        dXTemplateItem.setEngineEnableButter(this.dxEngineConfig.isEnableSmoothButter());
        if (dXTemplateItem.isEnableButter(this.bizType)) {
            this.dxAsyncRenderManager.schedulePreRenderTemplate(new Runnable() { // from class: com.taobao.android.dinamicx.DinamicXEngine.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DXRenderOptions dXRenderOptions2 = dXRenderOptions;
                        DXRenderOptions dXRenderOptions3 = dXRenderOptions2 == null ? DXRenderOptions.DEFAULT_PRERENDER_OPTIONS : dXRenderOptions2;
                        DXRuntimeContext dXRuntimeContextMakeRuntimeContextWithButter = DinamicXEngine.this.makeRuntimeContextWithButter(context2, dXTemplateItem, jSONObject, null, dXRenderOptions2);
                        if (dXRuntimeContextMakeRuntimeContextWithButter != null) {
                            DXLog.releaseLog("开始butter preRenderTemplate ", dXRuntimeContextMakeRuntimeContextWithButter.getTemplateId());
                        }
                        DinamicXEngine.this.dxAsyncRenderManager.preRenderTemplateWithButter(dXRuntimeContextMakeRuntimeContextWithButter, dXRenderOptions3);
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            });
        } else {
            this.dxAsyncRenderManager.schedulePreRenderTemplate(new Runnable() { // from class: com.taobao.android.dinamicx.DinamicXEngine.4
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        DXRenderOptions dXRenderOptions2 = dXRenderOptions;
                        if (dXRenderOptions2 == null) {
                            dXRenderOptions2 = DXRenderOptions.DEFAULT_PRERENDER_OPTIONS;
                        }
                        DXRuntimeContext dXRuntimeContextMakeRuntimeContext = DinamicXEngine.this.makeRuntimeContext(context2, null, dXTemplateItem, jSONObject, null, dXRenderOptions2);
                        if (dXRuntimeContextMakeRuntimeContext != null) {
                            DXLog.releaseLog("开始preRenderTemplate ", dXRuntimeContextMakeRuntimeContext.getTemplateId());
                        }
                        DXAsyncRenderManager dXAsyncRenderManager = DinamicXEngine.this.dxAsyncRenderManager;
                        DinamicXEngine dinamicXEngine = DinamicXEngine.this;
                        dXAsyncRenderManager.preRenderTemplate(dXRuntimeContextMakeRuntimeContext, dXRenderOptions2, dinamicXEngine.dxTemplateManager, dinamicXEngine.dxPipelineCacheManager, dinamicXEngine.dxControlEventCenter);
                    } catch (Throwable th) {
                        DXExceptionUtil.printStack(th);
                    }
                }
            });
        }
    }

    public void prefetchTemplateForSimple(DXRuntimeContext dXRuntimeContext, final DXRenderOptions dXRenderOptions, final View view, @Nullable final DXAsyncRenderCallback<DXRuntimeContext> dXAsyncRenderCallback) {
        if (this.dxAsyncRenderManager == null) {
            return;
        }
        final DXWidgetNode dXWidgetNodeDeepCloneWithRuntimeContext = DXCloneUtils.deepCloneWithRuntimeContext(dXRuntimeContext, dXRuntimeContext.widgetNode);
        dXWidgetNodeDeepCloneWithRuntimeContext.setParentWidget(dXRuntimeContext.widgetNode.getParentWidget());
        Runnable runnable = new Runnable() { // from class: com.taobao.android.dinamicx.DinamicXEngine.5
            @Override // java.lang.Runnable
            public void run() {
                DXRenderOptions dXRenderOptionsBuild;
                try {
                    if (dXRenderOptions != null) {
                        dXRenderOptionsBuild = new DXRenderOptions.Builder().withPreType(1).withToStage(dXRenderOptions.getToStage()).withFromStage(dXRenderOptions.getFromStage()).withWidthSpec(dXRenderOptions.getWidthSpec()).withHeightSpec(dXRenderOptions.getHeightSpec()).withUserContext(dXRenderOptions.getUserContext()).withIsCanceled(dXRenderOptions.isCanceled()).withIsControlEvent(dXRenderOptions.isControlEvent()).build();
                    } else {
                        dXRenderOptionsBuild = new DXRenderOptions.Builder().withPreType(1).withToStage(4).build();
                    }
                    DXRenderOptions dXRenderOptions2 = dXRenderOptionsBuild;
                    DinamicXEngine.this.dxAsyncRenderManager.prefetchTemplateForSimple(dXWidgetNodeDeepCloneWithRuntimeContext.getDXRuntimeContext(), dXRenderOptions2, null, view, dXAsyncRenderCallback);
                } catch (Throwable th) {
                    DXExceptionUtil.printStack(th);
                }
            }
        };
        if (dXRenderOptions != null && !dXRenderOptions.isNeedScheduleOnPrefetch()) {
            runnable.run();
        } else {
            this.dxAsyncRenderManager.schedulePrefetchTemplateForSimple(runnable);
        }
    }

    public void clearPreRenderViewPoolCache() {
        DXViewPoolManager.getInstance().clearV3Cache(this.bizType);
        if (this.dxEngineConfig.isEnableSmoothButter()) {
            DXViewPoolManager.getInstance().clearButterCache(this.bizType);
        }
    }

    public void prefetchTemplate(Context context2, JSONObject jSONObject, DXTemplateItem dXTemplateItem, int i) {
        prefetchTemplate(context2, jSONObject, dXTemplateItem, i, null);
    }

    public void prefetchTemplate(final Context context2, final JSONObject jSONObject, final DXTemplateItem dXTemplateItem, int i, final DXRenderOptions dXRenderOptions) {
        if (this.dxAsyncRenderManager == null || needClosePrefetch() || dXTemplateItem == null) {
            return;
        }
        dXTemplateItem.setEngineEnableButter(this.dxEngineConfig.isEnableSmoothButter());
        if (dXTemplateItem.isEnableButter(this.bizType)) {
            return;
        }
        this.dxAsyncRenderManager.schedulePrefetchTemplate(new Runnable() { // from class: com.taobao.android.dinamicx.DinamicXEngine.6
            @Override // java.lang.Runnable
            public void run() {
                DXRenderOptions dXRenderOptionsBuild;
                try {
                    if (dXRenderOptions != null) {
                        dXRenderOptionsBuild = new DXRenderOptions.Builder().withPreType(1).withToStage(dXRenderOptions.getToStage()).withFromStage(dXRenderOptions.getFromStage()).withWidthSpec(dXRenderOptions.getWidthSpec()).withHeightSpec(dXRenderOptions.getHeightSpec()).withUserContext(dXRenderOptions.getUserContext()).withIsCanceled(dXRenderOptions.isCanceled()).withIsControlEvent(dXRenderOptions.isControlEvent()).withObjectUserContext(dXRenderOptions.getObjectUserContext()).withWhenNullClearImg(dXRenderOptions.ismWhenNullClearImg()).withFadeIn(dXRenderOptions.ismFadeIn()).build();
                    } else {
                        dXRenderOptionsBuild = new DXRenderOptions.Builder().withPreType(1).withToStage(4).build();
                    }
                    DXRuntimeContext dXRuntimeContextMakeRuntimeContext = DinamicXEngine.this.makeRuntimeContext(context2, null, dXTemplateItem, jSONObject, null, dXRenderOptionsBuild);
                    DXLog.releaseLog("开始prefetchTemplate ", dXRuntimeContextMakeRuntimeContext.getTemplateId());
                    DXAsyncRenderManager dXAsyncRenderManager = DinamicXEngine.this.dxAsyncRenderManager;
                    DinamicXEngine dinamicXEngine = DinamicXEngine.this;
                    dXAsyncRenderManager.prefetchTemplate(dXRuntimeContextMakeRuntimeContext, dXRenderOptionsBuild, dinamicXEngine.dxTemplateManager, dinamicXEngine.dxPipelineCacheManager, dinamicXEngine.dxControlEventCenter);
                } catch (Throwable th) {
                    DXExceptionUtil.printStack(th);
                }
            }
        });
    }

    @Nullable
    public DXTemplateItem fetchPresetTemplate(DXTemplateItem dXTemplateItem) {
        DXTemplateManager dXTemplateManager = this.dxTemplateManager;
        if (dXTemplateManager == null) {
            DXError dXError = new DXError(this.bizType);
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_FETCH, DXError.DXError_EngineDownloadException);
            dXErrorInfo.reason = "fetchPresetTemplate dxTemplateManager == null";
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
            return null;
        }
        return dXTemplateManager.fetchPresetTemplate(dXTemplateItem);
    }

    public void batchRenderTemplateAsync(@NonNull final Context context2, @NonNull final List<DXAsyncRenderItem> list, @Nullable final DXRenderOptions dXRenderOptions, @Nullable final DXBatchAsyncRenderCallback dXBatchAsyncRenderCallback, final boolean z) {
        if (this.dxAsyncRenderManager == null) {
            return;
        }
        if (dXRenderOptions == null || dXRenderOptions.getRenderType() != 2 || (DXConfigCenter.isEnableDx3PreRender(this.bizType) && !DXConfigCenter.isHuaWeiPreRenderRom910())) {
            if (needClosePrefetch() && dXRenderOptions != null && dXRenderOptions.getRenderType() == 1) {
                return;
            }
            this.dxAsyncRenderManager.scheduleBatchRenderTemplate(new Runnable() { // from class: com.taobao.android.dinamicx.DinamicXEngine.7
                @Override // java.lang.Runnable
                public void run() {
                    DXRenderOptions dXRenderOptionsPrefetchOptions = dXRenderOptions;
                    if (dXRenderOptionsPrefetchOptions == null) {
                        dXRenderOptionsPrefetchOptions = DXBatchRenderWorkTask.prefetchOptions();
                    }
                    ArrayList arrayList = new ArrayList();
                    for (DXAsyncRenderItem dXAsyncRenderItem : list) {
                        arrayList.add(DinamicXEngine.this.makeRuntimeContext(context2, null, dXAsyncRenderItem.templateItem, dXAsyncRenderItem.data, null, dXRenderOptionsPrefetchOptions));
                    }
                    DXAsyncRenderManager dXAsyncRenderManager = DinamicXEngine.this.dxAsyncRenderManager;
                    DinamicXEngine dinamicXEngine = DinamicXEngine.this;
                    dXAsyncRenderManager.batchRenderTemplate(arrayList, dXRenderOptionsPrefetchOptions, dinamicXEngine.dxTemplateManager, dinamicXEngine.dxPipelineCacheManager, dinamicXEngine.dxControlEventCenter, dXBatchAsyncRenderCallback, z);
                }
            });
        }
    }

    public DXResult<DXRootView> preCreateView(Context context2, DXTemplateItem dXTemplateItem) {
        DXRootView dXRootViewObtainButterView;
        if (dXTemplateItem == null) {
            return createView(context2, null);
        }
        dXTemplateItem.setEngineEnableButter(this.dxEngineConfig.isEnableSmoothButter());
        if (dXTemplateItem.isEnableButter(this.bizType)) {
            if (DXABGlobalManager.isOpenPreRender() && (dXRootViewObtainButterView = DXViewPoolManager.getInstance().obtainButterView(context2, dXTemplateItem, this.bizType)) != null) {
                if (isDebug()) {
                    DXLog.print("命中dx3.0 butter预加载view:  " + dXTemplateItem);
                }
                DXLog.releaseLog("命中dx3.0 butter预加载view:  " + dXTemplateItem.getIdentifier());
                DXResult<DXRootView> dXResult = new DXResult<>(dXRootViewObtainButterView);
                dXResult.setHitStatus(1);
                return dXResult;
            }
        } else {
            DXRootView dXRootViewObtainV3View = DXViewPoolManager.getInstance().obtainV3View(context2, dXTemplateItem, this.bizType);
            if (dXRootViewObtainV3View != null) {
                if (isDebug()) {
                    DXLog.print("命中3.0预加载view:  " + dXTemplateItem.toString());
                }
                DXLog.releaseLog("命中3.0预加载view:  " + dXTemplateItem.getIdentifier());
                DXResult<DXRootView> dXResult2 = new DXResult<>(dXRootViewObtainV3View);
                dXResult2.setHitStatus(1);
                return dXResult2;
            }
        }
        return createView(context2, dXTemplateItem);
    }

    public boolean registerDataParser(long j, IDXDataParser iDXDataParser) {
        DXLongSparseArray<IDXDataParser> dXLongSparseArray;
        if (j == 0 || iDXDataParser == null || (dXLongSparseArray = this.parserMap) == null) {
            return false;
        }
        dXLongSparseArray.put(j, iDXDataParser);
        if (!(iDXDataParser instanceof DXAbsDinamicDataParser)) {
            return true;
        }
        DXAbsDinamicDataParser dXAbsDinamicDataParser = (DXAbsDinamicDataParser) iDXDataParser;
        if (TextUtils.isEmpty(dXAbsDinamicDataParser.getDxFunctionName())) {
            return true;
        }
        registerDXFunction(dXAbsDinamicDataParser.getDxFunctionName(), dXAbsDinamicDataParser);
        return true;
    }

    public boolean registerEventHandler(long j, IDXEventHandler iDXEventHandler) {
        DXLongSparseArray<IDXEventHandler> dXLongSparseArray;
        if (j == 0 || (dXLongSparseArray = this.eventHandlerMap) == null || iDXEventHandler == null) {
            return false;
        }
        dXLongSparseArray.put(j, iDXEventHandler);
        return true;
    }

    public boolean registerWidget(long j, IDXBuilderWidgetNode iDXBuilderWidgetNode) {
        DXLongSparseArray<IDXBuilderWidgetNode> dXLongSparseArray;
        if (j == 0 || iDXBuilderWidgetNode == null || this.widgetNodeMap == null) {
            return false;
        }
        if (getConfig().isEnableSmoothButter() && (dXLongSparseArray = this.butterWidgetNodeMap) != null) {
            dXLongSparseArray.put(j, this.choreographer.wrapWidgetNode(j, iDXBuilderWidgetNode));
        }
        this.widgetNodeMap.put(j, iDXBuilderWidgetNode);
        return true;
    }

    public boolean registerNativeLayout(long j, DXV3ComponentDescription dXV3ComponentDescription) {
        this.butterWidgetNodeMap.put(j, new DXV3WrapperLayout.Builder(dXV3ComponentDescription));
        return true;
    }

    public boolean registerNativeView(long j, DXV3ComponentDescription dXV3ComponentDescription) {
        this.butterWidgetNodeMap.put(j, new DXV3WrapperWidgetNode.Builder(dXV3ComponentDescription));
        return true;
    }

    public boolean registerDX3Widget(long j, IDXBuilderWidgetNode iDXBuilderWidgetNode) {
        DXLongSparseArray<IDXBuilderWidgetNode> dXLongSparseArray;
        if (j == 0 || iDXBuilderWidgetNode == null || (dXLongSparseArray = this.widgetNodeMap) == null) {
            return false;
        }
        dXLongSparseArray.put(j, iDXBuilderWidgetNode);
        return true;
    }

    public boolean registerButterWidget(long j, IDXBuilderWidgetNode iDXBuilderWidgetNode) {
        DXLongSparseArray<IDXBuilderWidgetNode> dXLongSparseArray;
        if (j == 0 || iDXBuilderWidgetNode == null || !getConfig().isEnableSmoothButter() || (dXLongSparseArray = this.butterWidgetNodeMap) == null) {
            return false;
        }
        dXLongSparseArray.put(j, this.choreographer.wrapWidgetNode(j, iDXBuilderWidgetNode));
        return true;
    }

    public void registerNotificationListener(IDXNotificationListener iDXNotificationListener) {
        if (iDXNotificationListener != null) {
            try {
                DXNotificationCenter dXNotificationCenter = this.dxNotificationCenter;
                if (dXNotificationCenter != null) {
                    dXNotificationCenter.registerNotificationListener(iDXNotificationListener);
                }
            } catch (Throwable th) {
                DXError dXError = new DXError(getConfig().bizType);
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_REGISTER_NOTIFICATION, DXError.DXERROR_REGISTER_NOTIFICATION_CRASH);
                dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
            }
        }
    }

    public void addExtraNotificationListener(IDXNotificationListener iDXNotificationListener) {
        DXNotificationCenter dXNotificationCenter;
        if (iDXNotificationListener == null || (dXNotificationCenter = this.dxNotificationCenter) == null) {
            return;
        }
        if (dXNotificationCenter.getListener() == null) {
            this.dxNotificationCenter.registerNotificationListener(new IDXNotificationListener() { // from class: com.taobao.android.dinamicx.DinamicXEngine.8
                @Override // com.taobao.android.dinamicx.notification.IDXNotificationListener
                public void onNotificationListener(DXNotificationResult dXNotificationResult) {
                }
            });
        }
        this.dxNotificationCenter.addExtraNotificationListener(iDXNotificationListener);
    }

    public void removeExtraNotificationListener(IDXNotificationListener iDXNotificationListener) {
        DXNotificationCenter dXNotificationCenter;
        if (iDXNotificationListener == null || (dXNotificationCenter = this.dxNotificationCenter) == null) {
            return;
        }
        dXNotificationCenter.removeExtraNotificationListener(iDXNotificationListener);
    }

    public void unRegisterNotificationListener(IDXNotificationListener iDXNotificationListener) {
        if (iDXNotificationListener != null) {
            try {
                DXNotificationCenter dXNotificationCenter = this.dxNotificationCenter;
                if (dXNotificationCenter == null) {
                    return;
                }
                dXNotificationCenter.unRegisterNotificationListener(iDXNotificationListener);
            } catch (Throwable th) {
                DXExceptionUtil.getStackTrace(th);
                DXError dXError = new DXError(getConfig().bizType);
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_REGISTER_NOTIFICATION, DXError.DXERROR_UNREGISTER_NOTIFICATION_CRASH);
                dXErrorInfo.reason = DXExceptionUtil.getStackTrace(th);
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
            }
        }
    }

    public void registerDXFunction(String str, IDXFunction iDXFunction) {
        if (TextUtils.isEmpty(str) || iDXFunction == null) {
            return;
        }
        this.dxFunctionMap.put(str, iDXFunction);
    }

    public void registerV4Function(IDXV4Function iDXV4Function) {
        IDXExpressionEngine iDXExpressionEngine = this.idxExpressionEngine;
        if (iDXExpressionEngine != null) {
            iDXExpressionEngine.addCustomerFunction(iDXV4Function);
        }
    }

    public boolean unRegisterDXFunction(String str) {
        HashMap<String, IDXFunction> map;
        return (TextUtils.isEmpty(str) || (map = this.dxFunctionMap) == null || map.remove(str) == null) ? false : true;
    }

    public boolean registAtomicEvent(long j, AKIBuilderAbility aKIBuilderAbility) {
        DXEventChainManager dXEventChainManager;
        if (j == 0 || aKIBuilderAbility == null || (dXEventChainManager = this.eventChainManager) == null) {
            return false;
        }
        dXEventChainManager.getAbilityEngine().registerAbility(String.valueOf(j), aKIBuilderAbility);
        return true;
    }

    public boolean registerAtomicEvent(String str, AKIBuilderAbility aKIBuilderAbility) {
        DXEventChainManager dXEventChainManager;
        if (TextUtils.isEmpty(str) || aKIBuilderAbility == null || (dXEventChainManager = this.eventChainManager) == null) {
            return false;
        }
        dXEventChainManager.getAbilityEngine().registerAbility(str, aKIBuilderAbility);
        return true;
    }

    public boolean registerAtomicEventForMega(String str, String str2, AKIBuilderAbility aKIBuilderAbility) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || aKIBuilderAbility == null) {
            return false;
        }
        if (this.megaAKMap == null) {
            this.megaAKMap = new HashMap();
        }
        Map<String, AKIBuilderAbility> map = this.megaAKMap.get(str);
        if (map == null) {
            map = new HashMap<>();
            this.megaAKMap.put(str, map);
        }
        map.put(str2, aKIBuilderAbility);
        return true;
    }

    public AKIBuilderAbility getMegaAKAbility(String str, String str2) {
        Map<String, Map<String, AKIBuilderAbility>> map;
        Map<String, AKIBuilderAbility> map2;
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || (map = this.megaAKMap) == null || (map2 = map.get(str)) == null) {
            return null;
        }
        return map2.get(str2);
    }

    public void downLoadTemplates(List<DXTemplateItem> list) {
        try {
            this.dxTemplateManager.downloadTemplates(list, getBizType());
        } catch (Throwable th) {
            if (isDebug()) {
                th.printStackTrace();
            }
            DXError dXError = new DXError(this.bizType);
            DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_DOWNLOAD, DXError.DXError_EngineDownloadException);
            dXErrorInfo.reason = "downLoadTemplates error " + DXExceptionUtil.getStackTrace(th);
            dXError.dxErrorInfoList.add(dXErrorInfo);
            DXAppMonitor.trackerError(dXError);
            DXRemoteLog.remoteLoge(dXErrorInfo.reason);
        }
    }

    public DXTemplateItem fetchTemplate(DXTemplateItem dXTemplateItem) {
        DXTemplatePackageInfo dXTemplatePackageInfo;
        try {
            if (dXTemplateItem == null) {
                return null;
            }
            try {
                parseSkipVersion(dXTemplateItem);
            } catch (Throwable unused) {
                dXTemplateItem.skipVersions = null;
            }
            if (this.dxTemplateManager == null) {
                DXError dXError = new DXError(this.bizType);
                DXError.DXErrorInfo dXErrorInfo = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_FETCH, DXError.DXError_EngineFetchTemplate_ERROR);
                dXError.dxTemplateItem = dXTemplateItem;
                dXErrorInfo.reason = "fetch Template  dxTemplateManager == null";
                dXError.dxErrorInfoList.add(dXErrorInfo);
                DXAppMonitor.trackerError(dXError);
                return null;
            }
            long jNanoTime = System.nanoTime();
            DXTemplateItem dXTemplateItemFetchTemplate = this.dxTemplateManager.fetchTemplate(dXTemplateItem);
            HashMap map = new HashMap();
            map.put("exactVersion", BiddingConst.ADN_ID.OTHER);
            if (dXTemplateItemFetchTemplate != null) {
                dXTemplateItemFetchTemplate.resetCacheEnableButter();
                dXTemplateItemFetchTemplate.isEnableButter = dXTemplateItem.isEnableButter;
                map.put("exactVersion", String.valueOf(dXTemplateItemFetchTemplate.version));
            }
            trackerPerform(dXTemplateItem, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_FETCH, System.nanoTime() - jNanoTime, map);
            if (DXConfigCenter.dinamicOpenFetchTemplateLog() && dXTemplateItemFetchTemplate != null && !dXTemplateItemFetchTemplate.isPreset && (dXTemplatePackageInfo = dXTemplateItemFetchTemplate.packageInfo) != null && !TextUtils.isEmpty(dXTemplatePackageInfo.mainFilePath) && !new File(dXTemplateItemFetchTemplate.packageInfo.mainFilePath).exists()) {
                DXFileManager.getInstance().isFileCacheExist(dXTemplateItemFetchTemplate.packageInfo.mainFilePath);
            }
            return dXTemplateItemFetchTemplate;
        } catch (Throwable th) {
            if (isDebug()) {
                th.printStackTrace();
            }
            DXError dXError2 = new DXError(this.bizType);
            DXError.DXErrorInfo dXErrorInfo2 = new DXError.DXErrorInfo(DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_FETCH, DXError.DXError_EngineFetchException);
            dXError2.dxTemplateItem = dXTemplateItem;
            dXErrorInfo2.reason = DXExceptionUtil.getStackTrace(th);
            dXError2.dxErrorInfoList.add(dXErrorInfo2);
            DXAppMonitor.trackerError(dXError2);
            return null;
        }
    }

    public DXResult<DXRootView> createView(Context context2, DXTemplateItem dXTemplateItem) {
        if (dXTemplateItem == null) {
            DXRootView dXRootView = new DXRootView(context2);
            dXRootView.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
            dXRootView.dxTemplateItem = null;
            dXRootView.setBindingXManagerWeakReference(this.bindingXManager);
            return new DXResult<>(dXRootView);
        }
        dXTemplateItem.setEngineEnableButter(this.dxEngineConfig.isEnableSmoothButter());
        if (dXTemplateItem.isEnableButter(this.bizType)) {
            return this.choreographer.createRootView(context2, dXTemplateItem);
        }
        DXRootView dXRootView2 = new DXRootView(context2);
        dXRootView2.setLayoutParams(new ViewGroup.LayoutParams(0, 0));
        dXRootView2.dxTemplateItem = dXTemplateItem;
        dXRootView2.setBindingXManagerWeakReference(this.bindingXManager);
        return new DXResult<>(dXRootView2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public DXRuntimeContext makeRuntimeContextWithButter(Context context2, DXTemplateItem dXTemplateItem, JSONObject jSONObject, DXButterRootView dXButterRootView, DXRenderOptions dXRenderOptions) {
        DXRuntimeContext dXRuntimeContext;
        if (dXButterRootView == null || dXButterRootView.getExpandWidgetNode() == null) {
            dXRuntimeContext = new DXRuntimeContext(this.engineContext);
            dXRuntimeContext.runtimeContextBase = new DXRuntimeContextBase(this.engineContext);
            dXRuntimeContext.dxButterContext = new DXRuntimeContext.DXButterContext();
        } else {
            dXRuntimeContext = dXButterRootView.getExpandWidgetNode().getDXRuntimeContext();
        }
        dXRuntimeContext.runtimeContextBase.contextWeakReference = new WeakReference<>(context2);
        DXRuntimeContextBase dXRuntimeContextBase = dXRuntimeContext.runtimeContextBase;
        dXRuntimeContextBase.parserMap = this.parserMap;
        dXRuntimeContextBase.eventHandlerMapWeakReference = new WeakReference<>(this.eventHandlerMap);
        DXRuntimeContextBase dXRuntimeContextBase2 = dXRuntimeContext.runtimeContextBase;
        dXRuntimeContextBase2.widgetNodeMap = this.butterWidgetNodeMap;
        dXRuntimeContextBase2.dxControlEventCenterWeakReference = new WeakReference<>(this.dxControlEventCenter);
        dXRuntimeContext.runtimeContextBase.dxNotificationCenterWeakReference = new WeakReference<>(this.dxNotificationCenter);
        dXRuntimeContext.runtimeContextBase.dxButterV35RenderPipelineWeakReference = new WeakReference<>(this.choreographer);
        dXRuntimeContext.runtimeContextBase.rootViewWeakReference = new WeakReference<>(dXButterRootView);
        if (dXRenderOptions != null) {
            dXRuntimeContext.runtimeContextBase.dxUserContext = dXRenderOptions.getObjectUserContext();
            dXRuntimeContext.runtimeContextBase.userContext = dXRenderOptions.getUserContext();
            dXRuntimeContext.runtimeContextBase.renderType = dXRenderOptions.getRenderType();
            dXRuntimeContext.runtimeContextBase.rootWidthSpec = dXRenderOptions.getWidthSpec();
            dXRuntimeContext.runtimeContextBase.rootHeightSpec = dXRenderOptions.getHeightSpec();
        }
        DXRuntimeContext.DXButterContext dXButterContext = dXRuntimeContext.dxButterContext;
        dXButterContext.templateItem = dXTemplateItem;
        dXButterContext.dxError = new DXError(this.bizType);
        dXRuntimeContext.dxButterContext.data = jSONObject;
        return dXRuntimeContext;
    }

    public static Context getApplicationContext() {
        return context;
    }

    public static boolean isDebug() {
        return isDebug;
    }

    public DXRuntimeContext makeRuntimeContext(Context context2, DXRootView dXRootView, DXTemplateItem dXTemplateItem, JSONObject jSONObject, DXRenderPipeline dXRenderPipeline, DXRenderOptions dXRenderOptions) {
        DXRuntimeContext dXRuntimeContext = new DXRuntimeContext(this.engineContext);
        DXRuntimeContextBase dXRuntimeContextBase = new DXRuntimeContextBase(this.engineContext);
        dXRuntimeContext.runtimeContextBase = dXRuntimeContextBase;
        dXRuntimeContextBase.contextWeakReference = new WeakReference<>(context2);
        DXRuntimeContextBase dXRuntimeContextBase2 = dXRuntimeContext.runtimeContextBase;
        dXRuntimeContextBase2.parserMap = this.parserMap;
        dXRuntimeContextBase2.eventHandlerMapWeakReference = new WeakReference<>(this.eventHandlerMap);
        DXRuntimeContextBase dXRuntimeContextBase3 = dXRuntimeContext.runtimeContextBase;
        dXRuntimeContextBase3.widgetNodeMap = this.widgetNodeMap;
        dXRuntimeContextBase3.dxControlEventCenterWeakReference = new WeakReference<>(this.dxControlEventCenter);
        dXRuntimeContext.runtimeContextBase.dxRenderPipelineWeakReference = new WeakReference<>(dXRenderPipeline);
        dXRuntimeContext.runtimeContextBase.dxNotificationCenterWeakReference = new WeakReference<>(this.dxNotificationCenter);
        dXRuntimeContext.dxTemplateItem = dXTemplateItem;
        dXRuntimeContext.runtimeContextBase.rootViewWeakReference = new WeakReference<>(dXRootView);
        dXRuntimeContext.setData(jSONObject);
        DXError dXError = new DXError(this.bizType);
        dXRuntimeContext.dxError = dXError;
        dXError.dxTemplateItem = dXTemplateItem;
        dXRuntimeContext.refreshType = 0;
        if (dXRenderOptions != null) {
            dXRuntimeContext.runtimeContextBase.dxUserContext = dXRenderOptions.getObjectUserContext();
            dXRuntimeContext.runtimeContextBase.userContext = dXRenderOptions.getUserContext();
            dXRuntimeContext.runtimeContextBase.renderType = dXRenderOptions.getRenderType();
            dXRuntimeContext.runtimeContextBase.rootWidthSpec = dXRenderOptions.getWidthSpec();
            dXRuntimeContext.runtimeContextBase.rootHeightSpec = dXRenderOptions.getHeightSpec();
        }
        return dXRuntimeContext;
    }

    private void trackerPerform(DXTemplateItem dXTemplateItem, String str, long j, Map<String, String> map) {
        DXAppMonitor.trackerPerform(0, this.bizType, DXMonitorConstant.DX_MONITOR_ENGINE, str, dXTemplateItem, map, j, true);
    }

    private void trackerPerformWithRenderTemplate(DXTemplateItem dXTemplateItem, String str, long j, Map<String, String> map) {
        DXAppMonitor.trackerPerformWithRenderTemplate(0, this.bizType, DXMonitorConstant.DX_MONITOR_ENGINE, str, dXTemplateItem, map, j, true);
    }

    public void reset() {
        DXPipelineCacheManager dXPipelineCacheManager = this.dxPipelineCacheManager;
        if (dXPipelineCacheManager != null) {
            dXPipelineCacheManager.clearCache();
        }
        DXAsyncRenderManager dXAsyncRenderManager = this.dxAsyncRenderManager;
        if (dXAsyncRenderManager != null) {
            dXAsyncRenderManager.reset();
        }
        DXEventChainManager eventChainManager = getEventChainManager();
        if (eventChainManager != null) {
            eventChainManager.reset();
        }
    }

    public AKAbilityEngine getAbilityEngine() {
        DXEventChainManager eventChainManager = getEventChainManager();
        if (eventChainManager != null) {
            return eventChainManager.getAbilityEngine();
        }
        return null;
    }

    public DXResult<DXRootView> renderTemplateWithLifeCycle(Context context2, DXRootView dXRootView, DXTemplateItem dXTemplateItem, JSONObject jSONObject, int i) {
        beforeMountView(dXRootView, i);
        DXResult<DXRootView> dXResultRenderTemplate = renderTemplate(context2, dXRootView, dXTemplateItem, jSONObject, i, DXRenderOptions.DEFAULT_RENDER_OPTIONS);
        afterMountView(dXRootView);
        return dXResultRenderTemplate;
    }

    public void onResume() {
        DXAsyncRenderManager dXAsyncRenderManager = this.dxAsyncRenderManager;
        if (dXAsyncRenderManager != null) {
            dXAsyncRenderManager.onResume();
        }
        DXLifeCycleMonitor.addEngineOnResumeCount(getBizType());
    }

    public void onStop() {
        DXAsyncRenderManager dXAsyncRenderManager = this.dxAsyncRenderManager;
        if (dXAsyncRenderManager != null) {
            dXAsyncRenderManager.onStop();
        }
        DXLifeCycleMonitor.addEngineOnStopCount(getBizType());
    }

    public void onDestroy() {
        DXAsyncRenderManager dXAsyncRenderManager = this.dxAsyncRenderManager;
        if (dXAsyncRenderManager != null) {
            dXAsyncRenderManager.onDestroy();
        }
        DXBindingXManager dXBindingXManager = this.bindingXManager;
        if (dXBindingXManager != null && dXBindingXManager.getBindingX() != null) {
            this.bindingXManager.getBindingX().onDestroy();
        }
        DXTimerManager dXTimerManager = this.dxTimerManager;
        if (dXTimerManager != null) {
            dXTimerManager.onDestroy();
        }
        DXVideoControlManager dXVideoControlManager = this.dxVideoControlManager;
        if (dXVideoControlManager != null) {
            dXVideoControlManager.destroy();
        }
        cancelEventChain();
        IDXJSEngine iDXJSEngine = this.idxjsEngine;
        if (iDXJSEngine != null) {
            try {
                iDXJSEngine.destroy();
            } catch (Throwable th) {
                DXExceptionUtil.printStack(th);
            }
        }
        IDXLogicEngine iDXLogicEngine = this.dxLogicEngine;
        if (iDXLogicEngine != null) {
            iDXLogicEngine.destroy();
        }
        ThreadLocal<DXTemplateManager> threadLocal = this.dxTemplateManagerThreadLocal;
        if (threadLocal != null) {
            threadLocal.remove();
        }
        DXPipelineCacheManager dXPipelineCacheManager = this.dxPipelineCacheManager;
        if (dXPipelineCacheManager != null) {
            dXPipelineCacheManager.clearCache();
        }
        DXLowMemoryComponentCallback dXLowMemoryComponentCallback = dxLowMemoryComponentCallback;
        if (dXLowMemoryComponentCallback != null) {
            dXLowMemoryComponentCallback.unregisterLowMemoryListener(this);
        }
        try {
            AbilityHubAdapter abilityHubAdapter = this.abilityHubAdapter;
            if (abilityHubAdapter != null) {
                abilityHubAdapter.destroy();
            }
        } catch (Exception e) {
            DXExceptionUtil.printStackDebug(e);
        }
        DXLifeCycleMonitor.addEngineOnDestroyCount(getBizType());
    }

    public static void registerLowMemoryListener(DXLowMemoryComponentCallback.LowMemoryListener lowMemoryListener) {
        DXLowMemoryComponentCallback dXLowMemoryComponentCallback = dxLowMemoryComponentCallback;
        if (dXLowMemoryComponentCallback == null || lowMemoryListener == null) {
            return;
        }
        dXLowMemoryComponentCallback.registerLowMemoryListener(lowMemoryListener);
    }

    public static void registerApmEventListener(IDXApmManager.IDXApmEventListener iDXApmEventListener) {
        DXApmEventListener dXApmEventListener = dxApmEventListener;
        if (dXApmEventListener == null || iDXApmEventListener == null) {
            return;
        }
        dXApmEventListener.addExtraApmEventListener(iDXApmEventListener);
    }

    public void cancelAllTasks() {
        DXAsyncRenderManager dXAsyncRenderManager = this.dxAsyncRenderManager;
        if (dXAsyncRenderManager != null) {
            dXAsyncRenderManager.cancelAllTasks();
        }
    }

    @Override // com.taobao.android.dinamicx.DXLowMemoryComponentCallback.LowMemoryListener
    public void onLowMemory() {
        DXWidgetNodeCacheManager.getInstance().clearCache(getBizType());
        DXWidgetNodeCacheManager.getInstance().clearPublicCache();
        DXPipelineCacheManager dXPipelineCacheManager = this.dxPipelineCacheManager;
        if (dXPipelineCacheManager != null) {
            dXPipelineCacheManager.clearCache();
        }
        DXAsyncRenderManager dXAsyncRenderManager = this.dxAsyncRenderManager;
        if (dXAsyncRenderManager != null) {
            dXAsyncRenderManager.reset();
        }
        clearPreRenderViewPoolCache();
    }

    @Override // com.taobao.android.dinamicx.DXLowMemoryComponentCallback.LowMemoryListener
    @Nullable
    public String getMemoryInfo() {
        if (!isDebug() || this.dxPipelineCacheManager == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(getEngineContext().isEnableNewPipelineCache() ? getEngineContext().getExpandLruCacheInstanceIdentify() : getBizType());
        sb.append(" DinamicXEngine pipelineCacheSize: ");
        sb.append(this.dxPipelineCacheManager.getSize());
        return sb.toString();
    }

    public void onRootViewDisappear(DXRootView dXRootView) {
        if (dXRootView == null) {
            return;
        }
        dXRootView.onRootViewDisappear(-1);
    }

    public void onRootViewAppear(DXRootView dXRootView) {
        if (dXRootView == null) {
            return;
        }
        dXRootView.onRootViewAppear(-1);
    }

    public void onRootViewDisappear(DXRootView dXRootView, int i) {
        if (dXRootView == null) {
            return;
        }
        dXRootView.onRootViewDisappear(i);
    }

    public void onRootViewAppear(DXRootView dXRootView, int i) {
        if (dXRootView == null) {
            return;
        }
        dXRootView.onRootViewAppear(i);
    }

    public void postMessage(DXRootView dXRootView, Object obj) {
        DXWidgetNode expandWidgetNode;
        JSONObject jSONObject;
        DXWidgetNode expandWidgetNode2;
        JSONObject jSONObject2;
        DXBindingXManager dXBindingXManager;
        try {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject3 = (JSONObject) obj;
                String string = jSONObject3.getString("type");
                if (DXMsgConstant.DX_MSG_TYPE_BNDX.equalsIgnoreCase(string) && (dXBindingXManager = this.bindingXManager) != null) {
                    dXBindingXManager.processDXMsg(dXRootView, jSONObject3);
                    return;
                }
                if (!DXMsgConstant.DX_MSG_TYPE_GENERAL.equalsIgnoreCase(string)) {
                    if (dXRootView == null || (expandWidgetNode = dXRootView.getExpandWidgetNode()) == null || (jSONObject = jSONObject3.getJSONObject("params")) == null) {
                        return;
                    }
                    String string2 = jSONObject.getString(DXMsgConstant.DX_MSG_TARGET_ID);
                    DXMsgCenterEvent dXMsgCenterEvent = new DXMsgCenterEvent(DXHashConstant.DX_VIEW_EVENT_ON_MSG_CENTER_EVENT);
                    dXMsgCenterEvent.setParams(jSONObject);
                    dXMsgCenterEvent.setTargetId(string2);
                    dXMsgCenterEvent.setType(string);
                    DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId = expandWidgetNode.queryWidgetNodeByUserId(string2);
                    if (dXWidgetNodeQueryWidgetNodeByUserId == null) {
                        expandWidgetNode.sendBroadcastEvent(dXMsgCenterEvent);
                        return;
                    } else {
                        dXWidgetNodeQueryWidgetNodeByUserId.postEvent(dXMsgCenterEvent);
                        return;
                    }
                }
                if (dXRootView == null || (expandWidgetNode2 = dXRootView.getExpandWidgetNode()) == null || (jSONObject2 = jSONObject3.getJSONObject("params")) == null) {
                    return;
                }
                String string3 = jSONObject2.getString(DXMsgConstant.DX_MSG_TARGET_ID);
                if (TextUtils.isEmpty(string3) && jSONObject2.containsKey("target")) {
                    string3 = jSONObject2.getString("target");
                }
                String string4 = jSONObject2.getString("method");
                DXMsgCenterEvent dXMsgCenterEvent2 = new DXMsgCenterEvent(DXHashConstant.DX_VIEW_EVENT_ON_MSG_CENTER_EVENT);
                dXMsgCenterEvent2.setParams(jSONObject2);
                dXMsgCenterEvent2.setTargetId(string3);
                dXMsgCenterEvent2.setType(string);
                dXMsgCenterEvent2.setMethod(string4);
                DXWidgetNode dXWidgetNodeQueryWidgetNodeByUserId2 = expandWidgetNode2.queryWidgetNodeByUserId(string3);
                if (dXWidgetNodeQueryWidgetNodeByUserId2 != null && dXWidgetNodeQueryWidgetNodeByUserId2.getReferenceNode() != null) {
                    dXWidgetNodeQueryWidgetNodeByUserId2.postEvent(dXMsgCenterEvent2);
                } else {
                    expandWidgetNode2.sendBroadcastEvent(dXMsgCenterEvent2);
                }
            }
        } catch (Throwable th) {
            DXExceptionUtil.printStack(th);
            String bizType = getBizType();
            if (TextUtils.isEmpty(bizType)) {
                bizType = "dinamicx";
            }
            DXAppMonitor.trackerError(bizType, null, DXMonitorConstant.DX_MONITOR_ENGINE, DXMonitorConstant.DX_MONITOR_SERVICE_ID_ENGINE_POST_MSG, DXError.ENGINE_POST_MSG_CRASH, DXExceptionUtil.getStackTrace(th));
        }
    }

    public void registerDXRootViewLifeCycle(DXRootView dXRootView, DXRootView.DXRootViewLifeCycle dXRootViewLifeCycle) {
        if (dXRootView == null) {
            return;
        }
        dXRootView.registerDXRootViewLifeCycle(dXRootViewLifeCycle);
    }

    @Nullable
    public DXAsyncRenderManager getDxAsyncRenderManager() {
        return this.dxAsyncRenderManager;
    }

    private DXLongSparseArray<IDXBuilderWidgetNode> initWidgetMap() {
        if (DXConfigCenter.isEnableReadWriteWidgetMap(this.bizType)) {
            return new DXReadWriteLongSparseArray(DXGlobalCenter.globalWidgetNodeMap);
        }
        if (DXConfigCenter.isEnableSyncWidgetMap(this.bizType)) {
            return new DXSyncLongSparseArray(DXGlobalCenter.globalWidgetNodeMap);
        }
        return new DXLongSparseArray<>(DXGlobalCenter.globalWidgetNodeMap);
    }

    private DXTemplateManager initDXTemplateManager() {
        DXTemplateManager dXTemplateManagerHookDXTemplateManagerIfNeeded = hookDXTemplateManagerIfNeeded();
        if (DXConfigCenter.optimiseTemplateManager()) {
            ThreadLocal<DXTemplateManager> threadLocal = new ThreadLocal<>();
            this.dxTemplateManagerThreadLocal = threadLocal;
            threadLocal.set(dXTemplateManagerHookDXTemplateManagerIfNeeded);
        }
        return dXTemplateManagerHookDXTemplateManagerIfNeeded;
    }

    private DXTemplateManager hookDXTemplateManagerIfNeeded() {
        DXFileManager dXFileManager;
        DXTemplateManager dXTemplateManager = new DXTemplateManager(this.engineContext, context);
        if (!isDebug()) {
            return dXTemplateManager;
        }
        try {
            Class<?> cls = Class.forName("com.taobao.android.dinamicx.DXDevTemplateManager");
            Method method = cls.getMethod("getDXDevFileManager", new Class[0]);
            DXTemplateManager dXTemplateManager2 = null;
            if (method != null) {
                method.setAccessible(true);
                dXFileManager = (DXFileManager) method.invoke(null, new Object[0]);
            } else {
                dXFileManager = null;
            }
            Method method2 = cls.getMethod("newDXDevTemplateManager", DXEngineContext.class, Context.class);
            if (method2 != null) {
                method2.setAccessible(true);
                dXTemplateManager2 = (DXTemplateManager) method2.invoke(null, this.engineContext, context);
            }
            if (dXTemplateManager2 == null || dXFileManager == null) {
                return dXTemplateManager;
            }
            DXFileManager.setDevInstance(dXFileManager);
            return dXTemplateManager2;
        } catch (Exception unused) {
            return dXTemplateManager;
        } catch (Throwable th) {
            throw th;
        }
    }

    public void registerDXRemoteTimeImpl(DXRemoteTimeInterface dXRemoteTimeInterface) {
        if (dXRemoteTimeInterface != null) {
            this.dxRemoteTimeInterface = dXRemoteTimeInterface;
        }
    }

    public DXRemoteTimeInterface getDxRemoteTimeInterface() {
        return this.dxRemoteTimeInterface;
    }

    public static void processWindowChanged(boolean z) {
        processWindowChanged(null, z);
    }

    public static void processWindowChanged(@Nullable Activity activity, boolean z) {
        try {
            DXLog.m78472d("DinamicX", "DinamicX processWindowChanged forceChange" + z);
            DXScreenTool.forceResetScreenSize(z, activity);
        } catch (Exception e) {
            DXExceptionUtil.printStack(e);
        }
    }

    public static void commitSuccess(String str, String str2, @NonNull String str3, DXTemplateItem dXTemplateItem, Map<String, String> map) {
        DXAppMonitor.trackerPerform(0, str, str2, str3, dXTemplateItem, map, 0.0d, true);
    }

    public static void commitFail(String str, DXTemplateItem dXTemplateItem, List<DXError.DXErrorInfo> list) {
        DXError dXError = new DXError(str);
        dXError.dxTemplateItem = dXTemplateItem;
        dXError.dxErrorInfoList.addAll(list);
        DXAppMonitor.trackerError(dXError);
    }

    public void cancelEventChain() {
        DXEventChainManager dXEventChainManager = this.eventChainManager;
        if (dXEventChainManager != null) {
            dXEventChainManager.cancelEventChain();
        }
    }

    public Map<String, DXRemoteChildTemplateManager> getDxRemoteChildTemplateManagerMap() {
        if (this.dxRemoteChildTemplateManagerMap == null) {
            this.dxRemoteChildTemplateManagerMap = new ConcurrentHashMap();
        }
        return this.dxRemoteChildTemplateManagerMap;
    }

    @Nullable
    public DXVideoControlManager getDxVideoControlManager() {
        return this.dxVideoControlManager;
    }

    private void parseSkipVersion(@NonNull DXTemplateItem dXTemplateItem) {
        int i;
        dXTemplateItem.skipVersions = new ArrayList();
        if (TextUtils.isEmpty(dXTemplateItem.templateUrl)) {
            return;
        }
        char[] charArray = dXTemplateItem.templateUrl.toCharArray();
        int length = charArray.length;
        while (true) {
            length--;
            if (length < 0) {
                i = 0;
                break;
            } else if (charArray[length] == '?') {
                i = length + 1;
                break;
            }
        }
        if (i > 0) {
            StringBuilder sb = new StringBuilder();
            while (i < charArray.length) {
                char c = charArray[i];
                if (c == '=') {
                    if (sb.toString().equalsIgnoreCase(URL_SKIP_VERSION_KEY)) {
                        StringBuilder sb2 = new StringBuilder();
                        int i2 = i + 1;
                        while (true) {
                            if (i2 < charArray.length) {
                                char c2 = charArray[i2];
                                if (c2 != '&') {
                                    sb2.append(c2);
                                    i2++;
                                } else {
                                    sb.setLength(0);
                                    i = i2;
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        dXTemplateItem.skipVersions.add(sb2.toString());
                    } else {
                        sb.setLength(0);
                    }
                } else {
                    sb.append(c);
                }
                i++;
            }
        }
    }

    public DXEventChainResult executeEventChain(@NonNull String str, @Nullable DXRootView dXRootView, @Nullable JSONObject jSONObject, @Nullable String str2, DXEventChainExecuteOption dXEventChainExecuteOption) {
        DXWidgetNode expandWidgetNode;
        Object[] objArr;
        final DXEventChainResult[] dXEventChainResultArr = {null};
        if (this.eventChainManager == null) {
            DXEventChainResult dXEventChainResultCreateErrorResult = DXEventChainResult.createErrorResult(-999, "eventChainManager ==  null");
            dXEventChainResultArr[0] = dXEventChainResultCreateErrorResult;
            return dXEventChainResultCreateErrorResult;
        }
        if (TextUtils.isEmpty(str)) {
            DXEventChainResult dXEventChainResultCreateErrorResult2 = DXEventChainResult.createErrorResult(-998, "eventChainName 是空");
            dXEventChainResultArr[0] = dXEventChainResultCreateErrorResult2;
            return dXEventChainResultCreateErrorResult2;
        }
        if (dXEventChainExecuteOption != null && dXEventChainExecuteOption.getWidgetNode() != null) {
            expandWidgetNode = dXEventChainExecuteOption.getWidgetNode();
        } else {
            if (dXRootView == null) {
                DXEventChainResult dXEventChainResultCreateErrorResult3 = DXEventChainResult.createErrorResult(-997, "rootView 是空");
                dXEventChainResultArr[0] = dXEventChainResultCreateErrorResult3;
                return dXEventChainResultCreateErrorResult3;
            }
            expandWidgetNode = dXRootView.getExpandWidgetNode();
        }
        if (expandWidgetNode == null) {
            DXEventChainResult dXEventChainResultCreateErrorResult4 = DXEventChainResult.createErrorResult(-996, "rootExpandNode 是空");
            dXEventChainResultArr[0] = dXEventChainResultCreateErrorResult4;
            return dXEventChainResultCreateErrorResult4;
        }
        if (!TextUtils.isEmpty(str2)) {
            expandWidgetNode = expandWidgetNode.queryWidgetNodeByUserId(str2);
        }
        if (jSONObject != null) {
            objArr = new Object[]{str, jSONObject};
        } else {
            objArr = new Object[]{str};
        }
        new DXEventChainEventHandler(new DXEventChainEventHandler.DXEventChainCallback() { // from class: com.taobao.android.dinamicx.DinamicXEngine.9
            @Override // com.taobao.android.dinamicx.eventchain.DXEventChainEventHandler.DXEventChainCallback
            public void eventChainCallBack(DXEventChainResult dXEventChainResult) {
                dXEventChainResultArr[0] = dXEventChainResult;
            }
        }).runEventChain(null, objArr, expandWidgetNode.getDXRuntimeContext(), null);
        return dXEventChainResultArr[0];
    }

    public DXViewDiffCacheManager getViewDiffCacheManager() {
        return this.viewDiffCacheManager;
    }

    public DXEventChainResult executeEventChainWithNode(@NonNull String str, @Nullable DXWidgetNode dXWidgetNode, @Nullable DXWidgetNode dXWidgetNode2, @Nullable JSONObject jSONObject, @Nullable String str2, DXEventChainExecuteOption dXEventChainExecuteOption) {
        Object[] objArr;
        final DXEventChainResult[] dXEventChainResultArr = {null};
        if (this.eventChainManager == null) {
            DXEventChainResult dXEventChainResultCreateErrorResult = DXEventChainResult.createErrorResult(-999, "eventChainManager ==  null");
            dXEventChainResultArr[0] = dXEventChainResultCreateErrorResult;
            return dXEventChainResultCreateErrorResult;
        }
        if (TextUtils.isEmpty(str)) {
            DXEventChainResult dXEventChainResultCreateErrorResult2 = DXEventChainResult.createErrorResult(-998, "eventChainName 是空");
            dXEventChainResultArr[0] = dXEventChainResultCreateErrorResult2;
            return dXEventChainResultCreateErrorResult2;
        }
        if (dXWidgetNode2 == null) {
            dXWidgetNode2 = dXWidgetNode;
        }
        if (jSONObject != null) {
            objArr = new Object[]{str, jSONObject};
        } else {
            objArr = new Object[]{str};
        }
        new DXEventChainEventHandler(new DXEventChainEventHandler.DXEventChainCallback() { // from class: com.taobao.android.dinamicx.DinamicXEngine.10
            @Override // com.taobao.android.dinamicx.eventchain.DXEventChainEventHandler.DXEventChainCallback
            public void eventChainCallBack(DXEventChainResult dXEventChainResult) {
                dXEventChainResultArr[0] = dXEventChainResult;
            }
        }).runEventChain(null, objArr, dXWidgetNode.getDXRuntimeContext(), dXWidgetNode2);
        return dXEventChainResultArr[0];
    }

    public void registerDXDataProxy(IDXDataProxy iDXDataProxy) {
        this.idxDataProxy = iDXDataProxy;
    }

    public void registerDXAttrProxy(IDXAttrProxy iDXAttrProxy) {
        this.idXAttrProxy = iDXAttrProxy;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void logInitError(DXError dXError) {
        Log.e(ENGINE_INIT_ERROR_LOG_KEY, dXError.toString());
        DXRemoteLog.remoteLoge(ENGINE_INIT_ERROR_LOG_KEY + dXError.toString());
    }

    public DXTemplateManager getDxTemplateManager() {
        if (!DXConfigCenter.optimiseTemplateManager()) {
            return this.dxTemplateManager;
        }
        DXTemplateManager dXTemplateManager = this.dxTemplateManagerThreadLocal.get();
        if (dXTemplateManager != null) {
            return dXTemplateManager;
        }
        DXTemplateManager dXTemplateManagerHookDXTemplateManagerIfNeeded = hookDXTemplateManagerIfNeeded();
        dXTemplateManagerHookDXTemplateManagerIfNeeded.setUpMaxDowngradeCount(getConfig().downgradeType);
        this.dxTemplateManagerThreadLocal.set(dXTemplateManagerHookDXTemplateManagerIfNeeded);
        return dXTemplateManagerHookDXTemplateManagerIfNeeded;
    }

    public IDXExpressionEngine getIdxExpressionEngine() {
        return this.idxExpressionEngine;
    }

    public IDXDataProxy getIdxDataProxy() {
        return this.idxDataProxy;
    }

    public IDXAttrProxy getIdXAttrProxy() {
        return this.idXAttrProxy;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public DXEngineStorage getEngineStorage() {
        return this.engineStorage;
    }

    public IDXNativeViewUpdater getIdxNativeViewUpdater() {
        return this.idxNativeViewUpdater;
    }

    public void registerIdxNativeViewUpdater(IDXNativeViewUpdater iDXNativeViewUpdater) {
        this.idxNativeViewUpdater = iDXNativeViewUpdater;
    }

    public void unRegisterIdxNativeViewUpdater(IDXNativeViewUpdater iDXNativeViewUpdater) {
        if (this.idxNativeViewUpdater == iDXNativeViewUpdater) {
            this.idxNativeViewUpdater = null;
        }
    }

    @Nullable
    public Activity getCurrentActivity() {
        WeakReference<Activity> weakReference = this.mActivityWeakReference;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public void setCurrentActivity(@Nullable Activity activity) {
        this.mActivityWeakReference = new WeakReference<>(activity);
    }

    private Application getSystemApp() {
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            Field declaredField = cls.getDeclaredField("mInitialApplication");
            declaredField.setAccessible(true);
            return (Application) declaredField.get(declaredMethod.invoke(null, new Object[0]));
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void preLoad(List<DXTemplateItem> list) {
        if (list == null) {
            return;
        }
        for (DXTemplateItem dXTemplateItem : list) {
            DXTemplateItem dXTemplateItemFetchPresetTemplate = fetchPresetTemplate(dXTemplateItem);
            if (dXTemplateItemFetchPresetTemplate != null) {
                DXLog.releaseLog("开始preload ", dXTemplateItemFetchPresetTemplate.getIdentifier());
                this.pipeline.getTemplateManager().getTemplateWT(makeRuntimeContext(getApplicationContext(), null, dXTemplateItem, null, this.pipeline, null));
            }
        }
    }

    public boolean registerMega(String str, IAbility iAbility) {
        if (this.megaAbilityMap == null || TextUtils.isEmpty(str) || iAbility == null) {
            return false;
        }
        this.megaAbilityMap.put(str, iAbility);
        return true;
    }

    private boolean needClosePrefetch() {
        return Build.VERSION.SDK_INT == 28 && DXConfigCenter.isDinamicNeedClosePrefetch();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public AbilityHubAdapter getAbilityHubAdapter() {
        return this.abilityHubAdapter;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public Map<String, IAbility> getMegaAbilityMap() {
        return this.megaAbilityMap;
    }

    public void registerBizDarkModeStratege(IDXDarkModeInterface iDXDarkModeInterface) {
        this.idxDarkModeInterface = iDXDarkModeInterface;
    }

    public IDXDarkModeInterface getIdxDarkModeInterface() {
        return this.idxDarkModeInterface;
    }

    public DXFuncEngine getFuncEngine() {
        return this.funcEngine;
    }

    public DXNanoExprEngine getDXNanoExprEngine() {
        return this.dxNanoExprEngine;
    }

    private void initNano() {
        DXNanoExprEngine dXNanoExprEngine = new DXNanoExprEngine();
        this.dxNanoExprEngine = dXNanoExprEngine;
        this.funcEngine = new DXFuncEngine(dXNanoExprEngine);
    }
}
