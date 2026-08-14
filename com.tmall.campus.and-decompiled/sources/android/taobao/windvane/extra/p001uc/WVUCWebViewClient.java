package android.taobao.windvane.extra.p001uc;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.taobao.windvane.WVPerformanceManager;
import android.taobao.windvane.cache.WVCacheManager;
import android.taobao.windvane.cache.WVMemoryCache;
import android.taobao.windvane.cache.WVMemoryCacheInfo;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.config.WVDomainConfig;
import android.taobao.windvane.config.WVServerConfig;
import android.taobao.windvane.export.adapter.IABFeatureAdapter;
import android.taobao.windvane.export.adapter.IAPMAdapter;
import android.taobao.windvane.export.adapter.WVAdapterManager;
import android.taobao.windvane.export.network.NetworkService;
import android.taobao.windvane.export.network.NetworkUtils;
import android.taobao.windvane.export.network.Request;
import android.taobao.windvane.export.network.WebViewRequestInterceptor;
import android.taobao.windvane.extra.core.WVCore;
import android.taobao.windvane.extra.p001uc.font.FontResourceInterceptor;
import android.taobao.windvane.extra.p001uc.preRender.PreRenderWebView;
import android.taobao.windvane.extra.p001uc.prefetch.UCDefaultUserAgent;
import android.taobao.windvane.extra.performance2.WVPageTracker;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.monitor.AppMonitorUtil;
import android.taobao.windvane.monitor.WVErrorMonitorInterface;
import android.taobao.windvane.monitor.WVInitializationMonitor;
import android.taobao.windvane.monitor.WVMonitorInterface;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.monitor.WebpSampleUtil;
import android.taobao.windvane.p002ha.UCHAManager;
import android.taobao.windvane.p002ha.UCHAReporter;
import android.taobao.windvane.service.WVEventResult;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.syswebview.SystemWebViewChecker;
import android.taobao.windvane.urlintercept.WVURLInterceptService;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.util.DigestUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVUrlUtil;
import android.taobao.windvane.webview.IUrlFilter;
import android.taobao.windvane.webview.IWVWebView;
import android.taobao.windvane.webview.WVURLFilter;
import android.taobao.windvane.webview.WVWrapWebResourceResponse;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import androidx.annotation.NonNull;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.p1574uc.webview.export.SslErrorHandler;
import com.p1574uc.webview.export.WebResourceRequest;
import com.p1574uc.webview.export.WebResourceResponse;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.WebViewClient;
import com.p1574uc.webview.export.extension.RenderProcessGoneDetail;
import com.p1574uc.webview.export.extension.StorageUtils;
import com.p1574uc.webview.export.extension.UCExtension;
import com.taobao.android.riverlogger.RVLLevel;
import com.taobao.android.riverlogger.RVLLog;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.mtop.SsrFilter;
import com.taobao.weaver.prefetch.WMLPrefetch;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: loaded from: classes.dex */
public class WVUCWebViewClient extends WebViewClient {
    private static final String SANDBOX_TAG = "WVUCWebViewClient.sandbox";
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_SMS = "sms:";
    public static final String SCHEME_TEL = "tel:";
    private static final String TAG = "WVUCWebViewClient";
    boolean isError;
    protected WeakReference<Context> mContext;
    private Handler mRenderProcessHandler;
    private String pageStartUrl;
    public int crashCount = 0;
    private boolean useOldBridge = false;
    private Runnable mCrashCountReseter = new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebViewClient.7
        @Override // java.lang.Runnable
        public void run() {
            TaoLog.m19e(WVUCWebViewClient.SANDBOX_TAG, "crash count reset - " + WVUCWebViewClient.this.crashCount);
            WVUCWebViewClient.this.crashCount = 0;
        }
    };

    public void onResourceReceivedZCacheInfo(@NonNull String str, @NonNull WVWrapWebResourceResponse wVWrapWebResourceResponse) {
    }

    public WVUCWebViewClient(Context context) {
        this.mContext = new WeakReference<>(context);
    }

    public void setPageStartUrl(String str) {
        this.pageStartUrl = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p1574uc.webview.export.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        boolean z = webView instanceof WVUCWebView;
        if (z) {
            ((WVUCWebView) webView).wpData.setPageCurrentStatus("onPageStarted");
        }
        TaoLog.m19e(TAG, "onPageStarted : " + str);
        this.pageStartUrl = str;
        WVUCWebView wVUCWebView = (WVUCWebView) webView;
        wVUCWebView.wvfspManager.navigationDidStart();
        wVUCWebView.wvh5PPManager.pageDidStartLoad();
        wVUCWebView.pageTracker.onPageStarted(wVUCWebView, str);
        IWVWebView iWVWebView = (IWVWebView) webView;
        Context context_getContext = iWVWebView._getContext();
        if (context_getContext instanceof Activity) {
            UCHAManager.getInstance().initApmCallback(str, context_getContext.getClass().getSimpleName());
        }
        if (webView instanceof PreRenderWebView) {
            UCHAReporter.getInstance().setWebview(webView);
        }
        this.isError = false;
        if (WVMonitorService.getPerformanceMonitor() != null) {
            WVMonitorService.getPerformanceMonitor().didPageStartLoadAtTime(str, System.currentTimeMillis());
        }
        if (z) {
            WVEventService.getInstance().onEvent(1001, iWVWebView, str, bitmap);
            wVUCWebView.onMessage(400, null);
            wVUCWebView.mPageStart = System.currentTimeMillis();
        }
        WVJsBridge.getInstance().tryToRunTailBridges();
    }

    public static String getMetaDataScript(String[] strArr) {
        String str = "(function(){var d=document,r={}";
        String str2 = "";
        for (int i = 0; i < strArr.length; i++) {
            str = str + String.format(",n%d='%s',e%d=d.getElementById(n%d)", Integer.valueOf(i), strArr[i], Integer.valueOf(i), Integer.valueOf(i));
            str2 = str2 + String.format("if(e%d){r[n%d]=e%d.getAttribute('value')}", Integer.valueOf(i), Integer.valueOf(i), Integer.valueOf(i));
        }
        return str + String.format(";%sreturn JSON.stringify(r);})()", str2);
    }

    public static JSONObject getMetaObject(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (str.startsWith("\"") && str.endsWith("\"")) {
                str = str.substring(1, str.length() - 1);
            }
            return new JSONObject(str.replace("\\", ""));
        } catch (Exception unused) {
            return null;
        }
    }

    public void getPageNameForFalco(final WVUCWebView wVUCWebView) {
        String metaDataScript = getMetaDataScript(new String[]{"WV.Meta.Falco.PageName"});
        if (TextUtils.isEmpty(metaDataScript) || wVUCWebView == null) {
            return;
        }
        wVUCWebView.evaluateJavascript(metaDataScript, new ValueCallback<String>() { // from class: android.taobao.windvane.extra.uc.WVUCWebViewClient.1
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str) {
                try {
                    JSONObject metaObject = WVUCWebViewClient.getMetaObject(str);
                    if (metaObject != null && wVUCWebView != null) {
                        String strOptString = metaObject.optString("WV.Meta.Falco.PageName");
                        if (TextUtils.isEmpty(strOptString)) {
                            return;
                        }
                        wVUCWebView.setFalcoPageName(strOptString);
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    private void checkJsFspMetaInfo(final WVUCWebView wVUCWebView) {
        String metaDataScript = getMetaDataScript(new String[]{"WV.Meta.Performance.JSFSP"});
        if (metaDataScript == null || wVUCWebView == null) {
            return;
        }
        wVUCWebView.evaluateJavascript(metaDataScript, new ValueCallback<String>() { // from class: android.taobao.windvane.extra.uc.WVUCWebViewClient.2
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str) {
                try {
                    JSONObject metaObject = WVUCWebViewClient.getMetaObject(str);
                    if (metaObject != null && wVUCWebView != null) {
                        IAPMAdapter iAPMAdapter = (IAPMAdapter) WVAdapterManager.getInstance().getAdapter(IAPMAdapter.class);
                        if (iAPMAdapter != null && metaObject.has("WV.Meta.Performance.JSFSP")) {
                            if (!TextUtils.isEmpty(metaObject.optString("WV.Meta.Performance.JSFSP"))) {
                                if (wVUCWebView.isReportedFSP()) {
                                    return;
                                }
                                wVUCWebView.setTag(iAPMAdapter.getAPMViewTokenKey(), iAPMAdapter.getAPMInvalidViewToken());
                                return;
                            } else {
                                wVUCWebView.setTag(iAPMAdapter.getAPMViewTokenKey(), iAPMAdapter.getAPMViewValidToken());
                                TaoLog.m17d(WVUCWebViewClient.TAG, "no version setTag " + SystemClock.uptimeMillis());
                                return;
                            }
                        }
                        if (iAPMAdapter != null) {
                            wVUCWebView.setTag(iAPMAdapter.getAPMViewTokenKey(), iAPMAdapter.getAPMViewValidToken());
                        }
                        TaoLog.m17d(WVUCWebViewClient.TAG, "no JSFSP setTag " + SystemClock.uptimeMillis());
                    }
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p1574uc.webview.export.WebViewClient
    public void onPageFinished(final WebView webView, final String str) {
        String systemWebViewVersionLocal;
        long j;
        int identifier;
        TaoLog.m19e(TAG, "onPageFinished : " + str);
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (wVCommonConfigData.enableReportInitialization) {
            WVInitializationMonitor.commit();
        }
        if (webView instanceof WVUCWebView) {
            ((WVUCWebView) webView).wpData.setPageCurrentStatus("onPageFinished");
        }
        WVCommonConfig.getInstance();
        if (!TextUtils.isEmpty(wVCommonConfigData.jstFspScript)) {
            WVCommonConfig.getInstance();
            webView.evaluateJavascript(wVCommonConfigData.jstFspScript, new ValueCallback<String>() { // from class: android.taobao.windvane.extra.uc.WVUCWebViewClient.3
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(String str2) {
                    TaoLog.m19e(WVUCWebViewClient.TAG, "JSTfsp receiveValue " + str2);
                }
            });
            TaoLog.m19e(TAG, "JSTfsp evaluate");
        }
        try {
            if (webView instanceof WVUCWebView) {
                getPageNameForFalco((WVUCWebView) webView);
                checkJsFspMetaInfo((WVUCWebView) webView);
            } else {
                TaoLog.m19e(TAG, "view is " + webView);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        UCExtension uCExtension = webView.getUCExtension();
        if (WVCommonConfig.commonConfig.enableCommitSystemWebViewInfo) {
            SystemWebViewChecker.commitSystemWebViewInfoOnce(webView.getContext());
            systemWebViewVersionLocal = SystemWebViewChecker.getSystemWebViewVersionLocal();
        } else {
            systemWebViewVersionLocal = null;
        }
        WVUCWebView wVUCWebView = (WVUCWebView) webView;
        wVUCWebView.wvh5PPManager.setH5SysCoreVersion(systemWebViewVersionLocal);
        boolean z = webView instanceof WVUCWebView;
        if (z) {
            wVUCWebView.wvh5PPManager.setWebViewPreCreated(wVUCWebView.isPreCreated());
        }
        wVUCWebView.wvh5PPManager.pageDidFinishLoad(str, webView);
        if (!WVPerformanceManager.getInstance().getConfig().isFilterIllegalUrl() || str.startsWith("http")) {
            wVUCWebView.pageTracker.onPageFinished(wVUCWebView, str);
        }
        String strJsCodeForFSP = wVUCWebView.wvfspManager.jsCodeForFSP();
        if (!TextUtils.isEmpty(strJsCodeForFSP)) {
            webView.loadUrl(strJsCodeForFSP);
        }
        try {
            Context context_getContext = ((WVUCWebView) webView)._getContext();
            if (((WVUCWebView) webView).isStatusBarImmersive() && context_getContext != null && context_getContext.getResources() != null && (identifier = context_getContext.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
                ((WVUCWebView) webView).evaluateJavascript("document.body.style.setProperty('--safe-area-inset-top', '" + ((((double) context_getContext.getResources().getDimensionPixelSize(identifier)) / ((double) context_getContext.getResources().getDisplayMetrics().widthPixels)) * 100.0d) + "vw')");
            }
        } catch (Throwable unused) {
        }
        wVUCWebView.wvfspManager.navigationDidFinishWithURL(str);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.isError && webView.getVisibility() == 4) {
            this.isError = false;
            webView.setVisibility(0);
        }
        super.onPageFinished(webView, str);
        if (z) {
            wVUCWebView.setCurrentUrl(str, "onPageFinished");
            wVUCWebView.onMessage(401, null);
        }
        if (webView instanceof IWVWebView) {
            IWVWebView iWVWebView = (IWVWebView) webView;
            WVEventService.getInstance().onEvent(1002, iWVWebView, str, new Object[0]);
            iWVWebView.fireEvent("WindVaneReady", String.format("{'version':'%s'}", "8.5.0"));
        }
        if (WVMonitorService.getPerformanceMonitor() != null) {
            j = jCurrentTimeMillis;
            WVMonitorService.getPerformanceMonitor().didGetPageStatusCode(str, -1, uCExtension != null ? uCExtension.isLoadFromCachedPage() : false ? 72 : WVUCWebView.getFromType(), null, null, null, null, null);
        } else {
            j = jCurrentTimeMillis;
        }
        final long j2 = j;
        webView.evaluateJavascript("(function(p){if(!p||!p.timing)return;var t=p.timing,s=t.navigationStart,sc=t.secureConnectionStart,dc=t.domComplete,les=t.loadEventStart,lee=t.loadEventEnd;return JSON.stringify({dns:t.domainLookupEnd-t.domainLookupStart,c:t.connectEnd-t.connectStart,scs:sc>0?sc-s:0,req:t.requestStart-s,rps:t.responseStart-s,rpe:t.responseEnd-s,dl:t.domLoading-s,dcl:t.domContentLoadedEventEnd-s,dc:dc>0?dc-s:0,les:les>0?les-s:0,lee:lee>0?lee-s:0})})(window.performance)", new ValueCallback<String>() { // from class: android.taobao.windvane.extra.uc.WVUCWebViewClient.4
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str2) {
                if (WVMonitorService.getPerformanceMonitor() != null) {
                    WVMonitorService.getPerformanceMonitor().didPagePerformanceInfo(str, str2);
                    WVMonitorService.getPerformanceMonitor().didPageFinishLoadAtTime(str, j2);
                }
            }
        });
        TaoLog.m22i(TAG, str + " LayerType : " + webView.getLayerType());
        WVCommonConfigData wVCommonConfigData2 = WVCommonConfig.commonConfig;
        if (!wVCommonConfigData2.useOldBridge && webView.getCurrentViewCoreType() == 2) {
            webView.evaluateJavascript("javascript:(function(f){if(f.__windvane__.call) return true; else return false})(window)", new ValueCallback<String>() { // from class: android.taobao.windvane.extra.uc.WVUCWebViewClient.5
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(String str2) {
                    TaoLog.m22i("WVJsBridge", "has windvane :" + str2);
                    if ("false".equals(str2)) {
                        webView.loadUrl("javascript:" + WVBridgeEngine.WINDVANE_CORE_JS);
                    }
                }
            });
        }
        if (webView.getCurrentViewCoreType() == 3) {
            AppMonitorUtil.commitSuccess("WebViewCoreTypeByPV", str);
            String ucDetailVersion = UCDefaultUserAgent.getUcDetailVersion();
            if (WVMonitorService.getWvMonitorInterface() != null) {
                WVMonitorService.getWvMonitorInterface().commitCoreTypeByPV(String.valueOf(wVCommonConfigData2.initUCCorePolicy), "U4", ucDetailVersion != null ? ucDetailVersion : "", str);
            }
            if (uCExtension != null && !wVUCWebView.isStaticWebView()) {
                if (!CommonUtils.isMainProcess(webView.getContext())) {
                    WVMonitorService.getWvMonitorInterface().commitWebMultiTypeByPV("0", "0", BiddingConst.ADN_ID.OTHER, "0", "0", BiddingConst.ADN_ID.OTHER);
                } else {
                    uCExtension.getCoreStatus(2, new ValueCallback<Object>() { // from class: android.taobao.windvane.extra.uc.WVUCWebViewClient.6
                        @Override // android.webkit.ValueCallback
                        public void onReceiveValue(Object obj) {
                            if (obj instanceof Map) {
                                Map map = (Map) obj;
                                if (WVMonitorService.getWvMonitorInterface() != null) {
                                    WVMonitorService.getWvMonitorInterface().commitWebMultiTypeByPV(String.valueOf(WVCore.getInstance().getUsedWebMulti()), (String) map.get("rt"), (String) map.get("rtWhy"), String.valueOf(WVCore.getInstance().getUsedGpuMulti()), (String) map.get("gt"), (String) map.get("gtWhy"));
                                }
                            }
                        }
                    });
                }
            }
        } else {
            AppMonitorUtil.commitFail("WebViewCoreTypeByPV", webView.getCurrentViewCoreType(), systemWebViewVersionLocal == null ? "" : systemWebViewVersionLocal, str);
            if (WVMonitorService.getWvMonitorInterface() != null) {
                WVMonitorInterface wvMonitorInterface = WVMonitorService.getWvMonitorInterface();
                String strValueOf = String.valueOf(wVCommonConfigData2.initUCCorePolicy);
                if (systemWebViewVersionLocal == null) {
                    systemWebViewVersionLocal = "";
                }
                wvMonitorInterface.commitCoreTypeByPV(strValueOf, MUSConfig.ANDROID, systemWebViewVersionLocal, str);
            }
        }
        if (WVCore.getInstance().isUCSupport()) {
            tryPreCacheResources(webView);
        }
    }

    private void tryPreCacheResources(WebView webView) {
        if (WVUCPrecacheManager.canClearPrecache()) {
            WVUCPrecacheManager.resetClearConfig();
            StorageUtils.clearPrecacheResources(null);
            WVUCPrecacheManager.setHasPrecache(false);
        }
        if (WVUCPrecacheManager.canPrecache()) {
            WVUCPrecacheManager.resetClearConfig();
            WVUCPrecacheManager.resetPrecacheConfig();
            HashSet<String> hashSetPreMemCacheUrlSet = WVUCPrecacheManager.preMemCacheUrlSet();
            if (hashSetPreMemCacheUrlSet != null) {
                HashMap map = new HashMap();
                for (String str : hashSetPreMemCacheUrlSet) {
                    WebResourceResponse webResourceResponseShouldInterceptRequest = shouldInterceptRequest(webView, new WebResourceRequest(str, new HashMap()));
                    if (webResourceResponseShouldInterceptRequest != null) {
                        map.put(str, webResourceResponseShouldInterceptRequest);
                    }
                }
                if (map.size() > 0) {
                    HashMap map2 = new HashMap();
                    map2.put("maxAge", "3600");
                    map2.put("ignoreQuery", "1");
                    StorageUtils.precacheResources(map, map2);
                    WVUCPrecacheManager.setHasPrecache(true);
                }
            }
        }
    }

    @Override // com.p1574uc.webview.export.WebViewClient
    public boolean onRenderProcessGone(final WebView webView, final RenderProcessGoneDetail renderProcessGoneDetail) {
        TaoLog.m19e(SANDBOX_TAG, "onRenderProcessGone webview:" + webView + ", crash:" + renderProcessGoneDetail.didCrash() + ", priority:" + renderProcessGoneDetail.rendererPriorityAtExit() + ", crash count:" + this.crashCount);
        int i = this.crashCount;
        if (i < WVCommonConfig.commonConfig.ucMultiRetryTimes) {
            if (webView == null) {
                TaoLog.m19e(SANDBOX_TAG, "onRenderProcessGone - WebView is null");
                return false;
            }
            this.crashCount = i + 1;
            if (this.mRenderProcessHandler == null) {
                this.mRenderProcessHandler = new Handler(Looper.getMainLooper());
            }
            this.mRenderProcessHandler.postDelayed(new Runnable() { // from class: android.taobao.windvane.extra.uc.WVUCWebViewClient.8
                @Override // java.lang.Runnable
                public void run() {
                    if (webView.isDestroied()) {
                        return;
                    }
                    WebView webView2 = webView;
                    if ((webView2 instanceof WVUCWebView) && WVCommonConfig.commonConfig.enableAddRiverLogger) {
                        WVUCWebView wVUCWebView = (WVUCWebView) webView2;
                        String currentUrl = wVUCWebView.getCurrentUrl();
                        wVUCWebView.pageTracker.onPageRenderProcessTerminate(currentUrl);
                        AppMonitor.Alarm.commitFail("WindVane", "webProcessTerminated", currentUrl, "1", renderProcessGoneDetail.didCrash() + SymbolExpUtil.SYMBOL_COLON + renderProcessGoneDetail.rendererPriorityAtExit());
                    }
                    WebView webView3 = webView;
                    if (webView3 instanceof WVUCWebView) {
                        ((WVUCWebView) webView3).refreshWhenForeground();
                    } else {
                        webView3.reload();
                    }
                }
            }, 200L);
            this.mRenderProcessHandler.removeCallbacks(this.mCrashCountReseter);
            this.mRenderProcessHandler.postDelayed(this.mCrashCountReseter, 20000L);
            return true;
        }
        if (WVMonitorService.getWvMonitorInterface() != null) {
            WVMonitorService.getWvMonitorInterface().commitWebMultiType(webView.getUrl(), WVCore.getInstance().getUsedWebMulti(), -1);
            WVCore.getInstance().updateIsolatePolicy(webView.getContext(), false);
        }
        this.crashCount = 0;
        TaoLog.m20e(SANDBOX_TAG, "onRenderProcessGone webview:" + webView.getClass().getSimpleName() + ", crash:" + renderProcessGoneDetail.didCrash(), new Throwable(), new Object[0]);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.p1574uc.webview.export.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        TaoLog.m19e(TAG, "Receive error, code: " + i + "; desc: " + str + "; url: " + str2);
        String url = webView.getUrl();
        WVUCWebView wVUCWebView = (WVUCWebView) webView;
        wVUCWebView.wvh5PPManager.pageDidFailLoadWithError(String.valueOf(i), str);
        wVUCWebView.pageTracker.onPageReceivedError(wVUCWebView, str, i);
        wVUCWebView.wpData.addProbableReason(str);
        if ((!URLUtil.isHttpsUrl(str2) && !URLUtil.isHttpUrl(str2)) || !CommonUtils.isPicture(str2)) {
            HashMap map = new HashMap();
            map.put("url", str2);
            map.put("msg", "errCode = [" + i + "]; errMsg" + str);
            if (((i > -16 && i < 0) || i == -80 || i == -50) && (url == null || url.equals(str2))) {
                HashMap map2 = new HashMap(2);
                map2.put("cause", str + " [" + i + "]");
                map2.put("url", str2);
                this.isError = true;
                webView.setVisibility(4);
                wVUCWebView.onMessage(402, map2);
            }
        }
        if (((webView instanceof IWVWebView) && WVEventService.getInstance().onEvent(1005, (IWVWebView) webView, str2, Integer.valueOf(i), str, str2).isSuccess) || WVMonitorService.getErrorMonitor() == null) {
            return;
        }
        WVErrorMonitorInterface errorMonitor = WVMonitorService.getErrorMonitor();
        if (url != null) {
            str2 = url;
        }
        errorMonitor.didOccurNativeError(str2, i, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p1574uc.webview.export.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        TaoLog.m19e(TAG, "WVUCWebViewClient.shouldOverrideUrlLoading, url = " + str);
        if (webView instanceof WVUCWebView) {
            WVUCWebView wVUCWebView = (WVUCWebView) webView;
            wVUCWebView.wpData.setPageCurrentStatus("shouldOverrideUrlLoading");
            wVUCWebView.wpData.timeLoadurl = System.currentTimeMillis();
            try {
                ((WVUCWebView) webView).getWebViewContext().getWebViewPageModel().onPropertyIfAbsent("H5_pageRedirect", Boolean.TRUE);
            } catch (Exception e) {
                TaoLog.m19e(TAG, "report H5_pageRedirect error: " + CommonUtils.getStackTrace(e));
            }
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("_wvPgName");
                if (!TextUtils.isEmpty(queryParameter)) {
                    ((WVUCWebView) webView).setFalcoPageName(queryParameter);
                }
            } catch (Throwable th) {
                TaoLog.m19e(TAG, CommonUtils.getStackTrace(th));
            }
        }
        if (WVUrlUtil.isCommonUrl(str) && WVServerConfig.isBlackUrl(str, (IUrlFilter) webView)) {
            String forbiddenDomainRedirectURL = WVDomainConfig.getInstance().getForbiddenDomainRedirectURL();
            if (TextUtils.isEmpty(forbiddenDomainRedirectURL)) {
                HashMap map = new HashMap(2);
                map.put("cause", "ACCESS_FORBIDDEN");
                map.put("url", str);
                ((WVUCWebView) webView).onMessage(402, map);
            } else {
                webView.loadUrl(forbiddenDomainRedirectURL);
            }
            return true;
        }
        if (WVURLFilter.doFilter(str, this.mContext.get(), (IUrlFilter) webView)) {
            TaoLog.m19e(TAG, "shouldOverrideUrlLoading filter url=" + str);
            AppMonitorUtil.commitFail("UrlConfigFilterType", 3, "WVUCWebView.shouldOverrideUrlLoading", str);
            return true;
        }
        if ((webView instanceof IWVWebView) && WVEventService.getInstance().onEvent(1003, (IWVWebView) webView, str, new Object[0]).isSuccess) {
            return true;
        }
        Context context = webView.getContext();
        if (str.startsWith("mailto:") || str.startsWith("tel:") || str.startsWith(SCHEME_SMS)) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                if (context != null) {
                    context.startActivity(intent);
                }
            } catch (ActivityNotFoundException e2) {
                TaoLog.m20e(TAG, "shouldOverrideUrlLoading: ActivityNotFoundException, url=" + str, e2, new Object[0]);
            }
            return true;
        }
        WVUCWebView wVUCWebView2 = (WVUCWebView) webView;
        wVUCWebView2.wvh5PPManager.receiveHtmlUrl(str);
        wVUCWebView2.pageTracker.shouldOverrideUrlLoading(wVUCWebView2, str);
        wVUCWebView2.pageTracker.blockURLStart();
        try {
            if (webView instanceof IWVWebView) {
                WVURLInterceptService.getWVURLIntercepter();
            }
        } catch (Exception e3) {
            TaoLog.m19e(TAG, "shouldOverrideUrlLoading: doFilter error, " + e3.getMessage());
        }
        wVUCWebView2.pageTracker.blockURLEnd();
        if (webView instanceof WVUCWebView) {
            UCNetworkDelegate.getInstance().onUrlChange(wVUCWebView2, str);
            wVUCWebView2.setCachedUrl(str);
        }
        try {
            HashMap map2 = new HashMap();
            map2.put("userAgent", webView.getSettings().getUserAgentString());
            WMLPrefetch.getInstance().prefetchData(str, map2);
        } catch (Throwable th2) {
            TaoLog.m20e(TAG, "failed to call prefetch: " + th2.getMessage(), th2, new Object[0]);
            th2.printStackTrace();
        }
        wVUCWebView2.updateCurId();
        return super.shouldOverrideUrlLoading(webView, str);
    }

    @Override // com.p1574uc.webview.export.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        try {
            if (webView instanceof WVUCWebView) {
                ((WVUCWebView) webView).getWebViewContext().getWebViewPageModel().onPropertyIfAbsent("H5_pageRedirect", Boolean.TRUE);
            }
        } catch (Exception e) {
            TaoLog.m19e(TAG, "report H5_pageRedirect error: " + CommonUtils.getStackTrace(e));
        }
        return super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p1574uc.webview.export.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (webView == 0) {
            return null;
        }
        if (webView.getCurrentViewCoreType() != 3) {
            return null;
        }
        if (webResourceRequest == null || webResourceRequest.getUrl() == null) {
            TaoLog.m19e(TAG, "shouldInterceptRequest, invalid request.");
            return null;
        }
        String string = webResourceRequest.getUrl().toString();
        if (WVUCPrecacheManager.getInstance().hasPrecacheDoc(string)) {
            WVUCPrecacheManager.getInstance().clearPrecacheDoc(string);
            return null;
        }
        if (!(webView instanceof IWVWebView)) {
            return null;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        int i = 2;
        if (webView instanceof WVUCWebView) {
            i = ((WVUCWebView) webView).getUCExtension() == null ? 2 : 3;
        }
        WebResourceResponse webResourceResponseShouldInterceptRequestInternal = shouldInterceptRequestInternal(webView, string, WVEventService.getInstance().onEvent(1008, (IWVWebView) webView, string, webResourceRequest.getRequestHeaders(), Integer.valueOf(i)));
        if (string != null && string.contains("x-ssr=true")) {
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            com.alibaba.fastjson.JSONObject jSONObject = new com.alibaba.fastjson.JSONObject();
            jSONObject.put("url", (Object) string);
            jSONObject.put("cost", (Object) Long.valueOf(jUptimeMillis2));
            AppMonitorUtil.commitSuccess("ssrInterceptCost", jSONObject.toJSONString());
        }
        return webResourceResponseShouldInterceptRequestInternal;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p1574uc.webview.export.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        if (webView == 0) {
            return null;
        }
        if (webView.getCurrentViewCoreType() == 3 || !(webView instanceof IWVWebView)) {
            return null;
        }
        int i = 2;
        if (webView instanceof WVUCWebView) {
            i = ((WVUCWebView) webView).getUCExtension() == null ? 2 : 3;
        }
        return shouldInterceptRequestInternal(webView, str, WVEventService.getInstance().onEvent(1004, (IWVWebView) webView, str, Integer.valueOf(i)));
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x035b  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x032f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02ee A[Catch: all -> 0x02d0, TryCatch #0 {all -> 0x02d0, blocks: (B:73:0x024a, B:75:0x0266, B:77:0x0270, B:78:0x0289, B:93:0x02d7, B:95:0x02e1, B:97:0x02ee, B:101:0x032f, B:105:0x0352, B:108:0x035c, B:104:0x034f, B:98:0x0316, B:88:0x02cf, B:79:0x028a, B:81:0x0290, B:84:0x02af, B:85:0x02cb), top: B:132:0x024a, inners: #7, #8 }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0316 A[Catch: all -> 0x02d0, TRY_LEAVE, TryCatch #0 {all -> 0x02d0, blocks: (B:73:0x024a, B:75:0x0266, B:77:0x0270, B:78:0x0289, B:93:0x02d7, B:95:0x02e1, B:97:0x02ee, B:101:0x032f, B:105:0x0352, B:108:0x035c, B:104:0x034f, B:98:0x0316, B:88:0x02cf, B:79:0x028a, B:81:0x0290, B:84:0x02af, B:85:0x02cb), top: B:132:0x024a, inners: #7, #8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private WebResourceResponse shouldInterceptRequestInternal(WebView webView, String str, WVEventResult wVEventResult) {
        WVMemoryCacheInfo memoryCacheByUrl;
        long startTime;
        WVMemoryCacheInfo memoryCacheByUrlForHtml;
        WebResourceResponse webResourceResponse;
        long j;
        FileInputStream fileInputStream;
        WebResourceResponse webResourceResponseShouldInterceptRequest;
        if (webView != null && webView.getCurrentViewCoreType() == 2 && WebpSampleUtil.needSampleWebp() && WebpSampleUtil.isWebpUrl(str)) {
            WebpSampleUtil.commitWebpResource(str, this.pageStartUrl, 2);
        }
        if (webView != null && webView.getCurrentViewCoreType() != 3 && (webResourceResponseShouldInterceptRequest = WebViewRequestInterceptor.shouldInterceptRequest(webView, str)) != null) {
            return webResourceResponseShouldInterceptRequest;
        }
        if (WVCommonConfig.commonConfig.enableSsrRequestInSystemWebView && webView != null && webView.getCurrentViewCoreType() != 3 && SsrFilter.validate(str)) {
            TaoLog.m22i(TAG, "start to intercept ssr request " + str);
            NetworkService.prefetchSharedResource(new Request.Builder().setUrl(str).setMethod("GET").build());
            WebResourceResponse webResourceResponseShouldInterceptRequest2 = WebViewRequestInterceptor.shouldInterceptRequest(webView, str);
            if (webResourceResponseShouldInterceptRequest2 != null) {
                TaoLog.m22i(TAG, "succeed to intercept ssr request " + str);
                return webResourceResponseShouldInterceptRequest2;
            }
            TaoLog.m22i(TAG, "fail to intercept ssr request " + str);
        }
        WVUCWebView wVUCWebView = (WVUCWebView) webView;
        wVUCWebView.pageTracker.onResourceStarted(str);
        WVWrapWebResourceResponse wVWrapWebResourceResponse = (WVWrapWebResourceResponse) wVEventResult.resultObj;
        boolean z = false;
        try {
            if (wVWrapWebResourceResponse != null) {
                ((WVUCWebView) webView).wvh5PPManager.receiveHtmlZCacheState(wVWrapWebResourceResponse.status, str);
                ((WVUCWebView) webView).pageTracker.onResourceReceivedZCacheState(str, wVWrapWebResourceResponse.status);
                ((WVUCWebView) webView).pageTracker.onResourceReceivedZCacheInfo(str, wVWrapWebResourceResponse.zcacheInfo);
                if (str != null) {
                    onResourceReceivedZCacheInfo(str, wVWrapWebResourceResponse);
                }
            } else {
                ((WVUCWebView) webView).wvh5PPManager.receiveHtmlZCacheState(0, str);
                ((WVUCWebView) webView).pageTracker.onResourceReceivedZCacheState(str, 0);
                ((WVUCWebView) webView).pageTracker.onResourceReceivedZCacheInfo(str, "NO_RESPONSE");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        WebResourceResponse webResourceResponse2 = null;
        if (wVEventResult.isSuccess && wVWrapWebResourceResponse != null && wVWrapWebResourceResponse.mInputStream != null) {
            WVWrapWebResourceResponse wVWrapWebResourceResponse2 = (WVWrapWebResourceResponse) wVEventResult.resultObj;
            wVUCWebView.wvh5PPManager.receiveHtmlZCacheState(2, str);
            wVUCWebView.pageTracker.onResourceReceivedZCacheState(str, 2);
            if (TaoLog.getLogStatus()) {
                TaoLog.m19e("ZCache", "预加载命中 : " + str);
            }
            if (WVCommonConfig.commonConfig.enableAddRiverLogger) {
                RVLLog.build(RVLLevel.Info, WVPageTracker.RVLOG_NETWORK_MODEL).event("response", null).parentId(wVUCWebView.pageTracker.getPageIdentifier()).append("url", str).append("StatusCode", 200).append(ProtocolConst.VAL_POSITION_HEADER, wVWrapWebResourceResponse2.mHeaders).done();
            }
            WebResourceResponse webResourceResponse3 = new WebResourceResponse(wVWrapWebResourceResponse2.mMimeType, wVWrapWebResourceResponse2.mEncoding, wVWrapWebResourceResponse2.mInputStream);
            webResourceResponse3.setResponseHeaders(NetworkUtils.fillMissingACAOHeaderValueIfNecessary(str, wVWrapWebResourceResponse2.mHeaders));
            try {
                ((WVUCWebView) webView).pageTracker.onResourceReceivedStatusCode(str, "", webResourceResponse3.getStatusCode());
                if (webResourceResponse3.getData() != null) {
                    ((WVUCWebView) webView).pageTracker.onResourceFinished(str, webResourceResponse3.getData().available());
                } else {
                    ((WVUCWebView) webView).pageTracker.onResourceFinished(str, 0);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return webResourceResponse3;
        }
        if (WVMonitorService.getPerformanceMonitor() != null) {
            WVMonitorService.getPerformanceMonitor().didGetResourceStatusCode(str, 0, WVUCWebView.getFromType(), null, null);
        }
        boolean z2 = true;
        if (WVCacheManager.getInstance().isCacheEnabled(str)) {
            try {
                fileInputStream = new FileInputStream(new File(WVCacheManager.getInstance().getCacheDir(true) + File.separator + DigestUtils.md5ToHex(WVUrlUtil.removeScheme(str))));
                try {
                    WebResourceResponse webResourceResponse4 = new WebResourceResponse("image/png", "UTF-8", fileInputStream);
                    HashMap map = new HashMap();
                    map.put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
                    webResourceResponse4.setResponseHeaders(map);
                    TaoLog.m22i("H5HA", "intercept end by WVCacheManager, url = [" + str + "]");
                    ((WVUCWebView) webView).pageTracker.onResourceReceivedStatusCode(str, "", webResourceResponse4.getStatusCode());
                    return webResourceResponse4;
                } catch (Exception unused) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
                        }
                    }
                    if (((IABFeatureAdapter) WVAdapterManager.getInstance().getAdapterNonNull(IABFeatureAdapter.class)).isBizOpen(this.mContext.get(), "consume_wvprefetch")) {
                        startTime = 0;
                        if (!z2) {
                            if (System.currentTimeMillis() - memoryCacheByUrlForHtml.cachedTime >= memoryCacheByUrlForHtml.timeout) {
                            }
                            if (webResourceResponse != null) {
                            }
                            AppMonitorUtil.init();
                            j = memoryCacheByUrlForHtml.oneWayTime;
                            if (startTime > j) {
                            }
                            AppMonitorUtil.commitPreloadMainHtmlInfo(str, startTime, "saveTime");
                            TaoLog.m19e(TAG, "WVPrefetch realSaveTime=" + startTime);
                            return webResourceResponse;
                        }
                    }
                    memoryCacheByUrl = WVMemoryCache.getInstance().getMemoryCacheByUrl(str);
                    if (memoryCacheByUrl == null) {
                    }
                }
            } catch (Exception unused3) {
                fileInputStream = null;
            }
        }
        try {
            if (((IABFeatureAdapter) WVAdapterManager.getInstance().getAdapterNonNull(IABFeatureAdapter.class)).isBizOpen(this.mContext.get(), "consume_wvprefetch") || !WVPrefetchTrigger.getInstance().hasPrefetchUrl(str)) {
                startTime = 0;
            } else {
                WVPrefetchNetworkAdapter prefetchNetworkAdapter = WVPrefetchTrigger.getInstance().getPrefetchNetworkAdapter(str);
                long jCurrentTimeMillis = System.currentTimeMillis();
                startTime = jCurrentTimeMillis - prefetchNetworkAdapter.getStartTime();
                TaoLog.m19e(TAG, "before prefetchNetworkAdapter");
                synchronized (prefetchNetworkAdapter) {
                    try {
                        if (prefetchNetworkAdapter.getState() != 3) {
                            TaoLog.m19e(TAG, "prefetchNetworkAdapter failed:" + prefetchNetworkAdapter.getState());
                            z = true;
                        }
                        TaoLog.m19e(TAG, "prefetchNetworkAdapter use time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                    } finally {
                    }
                }
                z2 = z;
            }
            if (!z2 && (memoryCacheByUrlForHtml = WVMemoryCache.getInstance().getMemoryCacheByUrlForHtml(str)) != null) {
                if (System.currentTimeMillis() - memoryCacheByUrlForHtml.cachedTime >= memoryCacheByUrlForHtml.timeout) {
                    WebResourceResponse webResourceResponse5 = new WebResourceResponse(memoryCacheByUrlForHtml.mimiType, "UTF-8", new ByteArrayInputStream(memoryCacheByUrlForHtml.mCachedDatas));
                    TaoLog.m19e(TAG, "WVMemoryCacheInfo html命中 : " + str);
                    webResourceResponse = webResourceResponse5;
                } else {
                    TaoLog.m19e(TAG, "WVMemoryCacheInfo html超时命中 : " + str);
                    webResourceResponse = null;
                }
                if (webResourceResponse != null) {
                    try {
                        ((WVUCWebView) webView).pageTracker.onResourceReceivedStatusCode(str, "", webResourceResponse.getStatusCode());
                        ((WVUCWebView) webView).pageTracker.onResourceFinished(str, webResourceResponse.getData().available());
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                AppMonitorUtil.init();
                j = memoryCacheByUrlForHtml.oneWayTime;
                if (startTime > j) {
                    startTime = j;
                }
                AppMonitorUtil.commitPreloadMainHtmlInfo(str, startTime, "saveTime");
                TaoLog.m19e(TAG, "WVPrefetch realSaveTime=" + startTime);
                return webResourceResponse;
            }
        } catch (Throwable th2) {
            TaoLog.m19e(TAG, CommonUtils.getStackTrace(th2));
        }
        memoryCacheByUrl = WVMemoryCache.getInstance().getMemoryCacheByUrl(str);
        if (memoryCacheByUrl == null) {
            if (System.currentTimeMillis() - memoryCacheByUrl.cachedTime < 2000) {
                webResourceResponse2 = new WebResourceResponse(memoryCacheByUrl.mimiType, "UTF-8", new ByteArrayInputStream(memoryCacheByUrl.mCachedDatas));
                TaoLog.m19e(TAG, "WVMemoryCacheInfo 命中 : " + str);
            } else {
                TaoLog.m19e(TAG, "WVMemoryCacheInfo 超时命中 : " + str);
            }
            WVMemoryCache.getInstance().clearCacheByUrl(str);
            if (webResourceResponse2 != null) {
                try {
                    ((WVUCWebView) webView).pageTracker.onResourceReceivedStatusCode(str, "", webResourceResponse2.getStatusCode());
                    ((WVUCWebView) webView).pageTracker.onResourceFinished(str, webResourceResponse2.getData().available());
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            return webResourceResponse2;
        }
        WebResourceResponse webResourceResponseInterceptFontResources = FontResourceInterceptor.interceptFontResources(webView, str);
        if (webResourceResponseInterceptFontResources != null) {
            RVLLog.log(RVLLevel.Info, TAG, "intercept by font resource:" + str);
            return webResourceResponseInterceptFontResources;
        }
        return super.shouldInterceptRequest(webView, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.p1574uc.webview.export.WebViewClient
    @SuppressLint({"NewApi"})
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String string = sslError.toString();
        String url = sslError.getUrl();
        TaoLog.m19e(TAG, "onReceivedSslError  url: " + url + "errorMsg:" + string);
        HashMap map = new HashMap(1);
        map.put("url", url);
        map.put("msg", "ssl error: " + string);
        ((WVUCWebView) webView).wpData.addProbableReason(map.toString());
        String url2 = webView.getUrl();
        if (webView instanceof WVUCWebView) {
            HashMap map2 = new HashMap(2);
            map2.put("cause", "SSL_ERROR");
            map2.put("url", url2);
            ((WVUCWebView) webView).onMessage(402, map2);
        }
        if (webView instanceof IWVWebView) {
            WVEventService.getInstance().onEvent(1006, (IWVWebView) webView, url2, string);
        }
        if (WVMonitorService.getErrorMonitor() != null) {
            WVMonitorService.getErrorMonitor().didOccurNativeError(url2, 1006, string);
        }
        super.onReceivedSslError(webView, sslErrorHandler, sslError);
    }
}
