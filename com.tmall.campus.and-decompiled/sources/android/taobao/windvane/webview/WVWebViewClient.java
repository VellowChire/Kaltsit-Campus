package android.taobao.windvane.webview;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.taobao.windvane.cache.WVCacheManager;
import android.taobao.windvane.cache.WVMemoryCache;
import android.taobao.windvane.cache.WVMemoryCacheInfo;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.config.WVCommonConfigData;
import android.taobao.windvane.config.WVServerConfig;
import android.taobao.windvane.config.WVURLConfig;
import android.taobao.windvane.export.network.NetworkUtils;
import android.taobao.windvane.jsbridge.WVBridgeEngine;
import android.taobao.windvane.jsbridge.WVJsBridge;
import android.taobao.windvane.monitor.WVErrorMonitorInterface;
import android.taobao.windvane.monitor.WVMonitorInterface;
import android.taobao.windvane.monitor.WVMonitorService;
import android.taobao.windvane.service.WVEventResult;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.syswebview.SystemWebViewChecker;
import android.taobao.windvane.urlintercept.WVURLInterceptService;
import android.taobao.windvane.util.DigestUtils;
import android.taobao.windvane.util.TaoLog;
import android.taobao.windvane.util.WVUrlUtil;
import android.text.TextUtils;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.taobao.android.weex_framework.util.AtomString;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class WVWebViewClient extends WebViewClient {
    public boolean isError;
    public Context mContext;
    public String currentUrl = null;
    public long mPageFinshTime = 0;
    public WebViewClient extraWebViewClient = null;

    public WVWebViewClient(Context context) {
        this.mContext = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        this.isError = false;
        if (webView instanceof IWVWebView) {
            WVEventService.getInstance().onEvent(1001, (IWVWebView) webView, str, bitmap);
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m22i("WVWebViewClient", "onPageStarted : " + str);
        }
        this.currentUrl = str;
        ((WVWebView) webView).onMessage(400, null);
        if (WVMonitorService.getPerformanceMonitor() != null) {
            WVMonitorService.getPerformanceMonitor().didPageStartLoadAtTime(str, System.currentTimeMillis());
        }
        WVJsBridge.getInstance().tryToRunTailBridges();
        WebViewClient webViewClient = this.extraWebViewClient;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, final String str) {
        TaoLog.m22i("WVWebViewClient", "onPageFinished : " + str);
        WVCommonConfig.getInstance();
        WVCommonConfigData wVCommonConfigData = WVCommonConfig.commonConfig;
        if (!TextUtils.isEmpty(wVCommonConfigData.jstFspScript)) {
            WVCommonConfig.getInstance();
            webView.evaluateJavascript(wVCommonConfigData.jstFspScript, new ValueCallback<String>() { // from class: android.taobao.windvane.webview.WVWebViewClient.1
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(String str2) {
                    TaoLog.m19e("WVWebViewClient", "JSTfsp receiveValue " + str2);
                }
            });
            TaoLog.m19e("WVWebViewClient", "JSTfsp evaluate");
        }
        this.mPageFinshTime = System.currentTimeMillis();
        if (!this.isError && webView.getVisibility() == 4) {
            this.isError = false;
            webView.setVisibility(0);
        }
        super.onPageFinished(webView, str);
        if (webView instanceof WVWebView) {
            ((WVWebView) webView).setCurrentUrl(str, "onPageFinished");
        }
        if (webView instanceof IWVWebView) {
            WVEventService.getInstance().onEvent(1002, (IWVWebView) webView, str, new Object[0]);
        }
        final WVWebView wVWebView = (WVWebView) webView;
        if (TaoLog.getLogStatus()) {
            TaoLog.m24v("WVWebViewClient", "Page finish: " + str);
        }
        String systemWebViewVersionLocal = null;
        wVWebView.onMessage(401, null);
        wVWebView.fireEvent("WindVaneReady", String.format("{'version':'%s'}", "8.5.0"));
        wVWebView.evaluateJavascript("(function(p){if(!p||!p.timing)return;var t=p.timing,s=t.navigationStart,sc=t.secureConnectionStart,dc=t.domComplete,lee=t.loadEventEnd;return JSON.stringify({dns:t.domainLookupEnd-t.domainLookupStart,c:t.connectEnd-t.connectStart,scs:sc>0?sc-s:0,req:t.requestStart-s,rps:t.responseStart-s,rpe:t.responseEnd-s,dl:t.domLoading-s,dcl:t.domContentLoadedEventEnd-s,dc:dc>0?dc-s:0,lee:lee>0?lee-s:0})})(window.performance)", new ValueCallback<String>() { // from class: android.taobao.windvane.webview.WVWebViewClient.2
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str2) {
                if (WVMonitorService.getPerformanceMonitor() != null) {
                    WVMonitorService.getPerformanceMonitor().didPagePerformanceInfo(str, str2);
                    WVMonitorService.getPerformanceMonitor().didPageFinishLoadAtTime(str, WVWebViewClient.this.mPageFinshTime);
                }
            }
        });
        wVWebView.evaluateJavascript("javascript:(function(f){if(f.__windvane__.call) return true; else return false})(window)", new ValueCallback<String>() { // from class: android.taobao.windvane.webview.WVWebViewClient.3
            @Override // android.webkit.ValueCallback
            public void onReceiveValue(String str2) {
                TaoLog.m22i("WVJsBridge", "has windvane :" + str2);
                if ("false".equals(str2)) {
                    wVWebView.loadUrl("javascript:" + WVBridgeEngine.WINDVANE_CORE_JS);
                }
            }
        });
        WebViewClient webViewClient = this.extraWebViewClient;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        }
        if (wVCommonConfigData.enableCommitSystemWebViewInfo) {
            SystemWebViewChecker.commitSystemWebViewInfoOnce(webView.getContext());
            systemWebViewVersionLocal = SystemWebViewChecker.getSystemWebViewVersionLocal();
        }
        if (WVMonitorService.getWvMonitorInterface() != null) {
            WVMonitorInterface wvMonitorInterface = WVMonitorService.getWvMonitorInterface();
            String strValueOf = String.valueOf(wVCommonConfigData.initUCCorePolicy);
            if (systemWebViewVersionLocal == null) {
                systemWebViewVersionLocal = "";
            }
            wvMonitorInterface.commitCoreTypeByPV(strValueOf, "WVAndroid", systemWebViewVersionLocal, str);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        if (TaoLog.getLogStatus()) {
            TaoLog.m19e("WVWebViewClient", "Receive error, code: " + i + "; desc: " + str + "; url: " + str2);
        }
        if ((webView instanceof IWVWebView) && WVEventService.getInstance().onEvent(1005, (IWVWebView) webView, str2, Integer.valueOf(i), str, str2).isSuccess) {
            return;
        }
        String url = webView.getUrl();
        if (url == null || url.equals(str2)) {
            HashMap map = new HashMap(2);
            map.put("cause", str + " [" + i + "]");
            map.put("url", str2);
            ((WVWebView) webView).onMessage(402, map);
            this.isError = true;
            webView.setVisibility(4);
        }
        if (WVMonitorService.getErrorMonitor() != null) {
            WVErrorMonitorInterface errorMonitor = WVMonitorService.getErrorMonitor();
            if (url == null) {
                url = str2;
            }
            errorMonitor.didOccurNativeError(url, i, str);
        }
        WebViewClient webViewClient = this.extraWebViewClient;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, i, str, str2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (WVUrlUtil.isCommonUrl(str) && WVServerConfig.isBlackUrl(str, (IUrlFilter) webView)) {
            String forbiddenDomainRedirectURL = WVURLConfig.getInstance().getForbiddenDomainRedirectURL();
            if (TextUtils.isEmpty(forbiddenDomainRedirectURL)) {
                HashMap map = new HashMap(2);
                map.put("cause", "ACCESS_FORBIDDEN");
                map.put("url", str);
                ((WVWebView) webView).onMessage(402, map);
            } else {
                webView.loadUrl(forbiddenDomainRedirectURL);
            }
            return true;
        }
        if (WVURLFilter.doFilter(str, this.mContext, (IUrlFilter) webView)) {
            TaoLog.m19e("WVWebViewClient", "shouldOverrideUrlLoading filter url=" + str);
            return true;
        }
        if (TaoLog.getLogStatus()) {
            TaoLog.m24v("WVWebViewClient", "shouldOverrideUrlLoading: " + str);
        }
        if ((webView instanceof IWVWebView) && WVEventService.getInstance().onEvent(1003, (IWVWebView) webView, str, new Object[0]).isSuccess) {
            return true;
        }
        if (str.startsWith("mailto:") || str.startsWith("tel:")) {
            try {
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
                intent.setFlags(268435456);
                this.mContext.startActivity(intent);
            } catch (ActivityNotFoundException unused) {
                TaoLog.m19e("WVWebViewClient", "shouldOverrideUrlLoading: ActivityNotFoundException, url=" + str);
            }
            return true;
        }
        try {
            if (webView instanceof IWVWebView) {
                WVURLInterceptService.getWVURLIntercepter();
            }
        } catch (Exception e) {
            TaoLog.m19e("WVWebViewClient", "shouldOverrideUrlLoading: doFilter error, " + e.getMessage());
        }
        if (webView instanceof WVWebView) {
            ((WVWebView) webView).setCurrentUrl(str, "shouldOverrideUrlLoading");
        }
        TaoLog.m22i("WVWebViewClient", "shouldOverrideUrlLoading : " + str);
        WebViewClient webViewClient = this.extraWebViewClient;
        if (webViewClient != null) {
            return webViewClient.shouldOverrideUrlLoading(webView, str);
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f9  */
    @Override // android.webkit.WebViewClient
    @TargetApi(11)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WVMemoryCacheInfo memoryCacheByUrl;
        FileInputStream fileInputStream;
        if (webView instanceof IWVWebView) {
            WVEventResult wVEventResultOnEvent = WVEventService.getInstance().onEvent(1004, (IWVWebView) webView, str, 2);
            if (wVEventResultOnEvent.isSuccess) {
                Object obj = wVEventResultOnEvent.resultObj;
                if ((obj instanceof WVWrapWebResourceResponse) && ((WVWrapWebResourceResponse) obj).mInputStream != null) {
                    WVWrapWebResourceResponse wVWrapWebResourceResponse = (WVWrapWebResourceResponse) obj;
                    if (TaoLog.getLogStatus()) {
                        TaoLog.m17d("WVWebViewClient", "预加载命中 : " + str);
                    }
                    WebResourceResponse webResourceResponse = new WebResourceResponse(wVWrapWebResourceResponse.mMimeType, wVWrapWebResourceResponse.mEncoding, wVWrapWebResourceResponse.mInputStream);
                    webResourceResponse.setResponseHeaders(NetworkUtils.fillMissingACAOHeaderValueIfNecessary(str, wVWrapWebResourceResponse.mHeaders));
                    return webResourceResponse;
                }
            }
        }
        if (WVCacheManager.getInstance().isCacheEnabled(str)) {
            try {
                fileInputStream = new FileInputStream(new File(WVCacheManager.getInstance().getCacheDir(true) + File.separator + DigestUtils.md5ToHex(WVUrlUtil.removeScheme(str))));
                try {
                    WebResourceResponse webResourceResponse2 = new WebResourceResponse("image/png", "UTF-8", fileInputStream);
                    HashMap map = new HashMap();
                    map.put("Access-Control-Allow-Origin", AtomString.ATOM__star_);
                    webResourceResponse2.setResponseHeaders(map);
                    return webResourceResponse2;
                } catch (Exception unused) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused2) {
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
        memoryCacheByUrl = WVMemoryCache.getInstance().getMemoryCacheByUrl(str);
        if (memoryCacheByUrl == null) {
            WebResourceResponse webResourceResponse3 = System.currentTimeMillis() - memoryCacheByUrl.cachedTime < 2000 ? new WebResourceResponse(memoryCacheByUrl.mimiType, "UTF-8", new ByteArrayInputStream(memoryCacheByUrl.mCachedDatas)) : null;
            WVMemoryCache.getInstance().clearCacheByUrl(str);
            TaoLog.m22i("WVWebViewClient", "WVMemoryCacheInfo 命中 : " + str);
            return webResourceResponse3;
        }
        TaoLog.m22i("WVWebViewClient", "shouldInterceptRequest : " + str);
        if (WVMonitorService.getPerformanceMonitor() != null) {
            WVMonitorService.getPerformanceMonitor().didGetResourceStatusCode(str, 0, 1, null, null);
        }
        WebViewClient webViewClient = this.extraWebViewClient;
        if (webViewClient != null) {
            return webViewClient.shouldInterceptRequest(webView, str);
        }
        return super.shouldInterceptRequest(webView, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.webkit.WebViewClient
    @SuppressLint({"NewApi"})
    public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
        String string = sslError.toString();
        if (TaoLog.getLogStatus()) {
            TaoLog.m19e("WVWebViewClient", "onReceivedSslError  url: " + sslError.getUrl() + "errorMsg:" + string);
        }
        String url = webView.getUrl();
        if (webView instanceof IWVWebView) {
            WVEventService.getInstance().onEvent(1006, (IWVWebView) webView, url, string);
        }
        if (WVMonitorService.getErrorMonitor() != null) {
            WVMonitorService.getErrorMonitor().didOccurNativeError(url, 1006, string);
        }
        WebViewClient webViewClient = this.extraWebViewClient;
        if (webViewClient != null) {
            webViewClient.onReceivedSslError(webView, sslErrorHandler, sslError);
        } else {
            super.onReceivedSslError(webView, sslErrorHandler, sslError);
        }
    }
}
