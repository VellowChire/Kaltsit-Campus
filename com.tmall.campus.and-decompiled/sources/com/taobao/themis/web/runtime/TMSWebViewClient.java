package com.taobao.themis.web.runtime;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.taobao.windvane.export.network.NetworkService;
import android.taobao.windvane.export.network.PrefetchInfo;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.p001uc.WVUCWebViewClient;
import android.taobao.windvane.util.CommonUtils;
import android.taobao.windvane.webview.WVWrapWebResourceResponse;
import android.text.TextUtils;
import android.webkit.URLUtil;
import android.webkit.ValueCallback;
import androidx.annotation.UiThread;
import com.alibaba.fastjson.JSONObject;
import com.anythink.core.common.res.C5094d;
import com.p1574uc.webview.export.WebResourceRequest;
import com.p1574uc.webview.export.WebResourceResponse;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.weex_framework.adapter.IWeex2ExceptionAdapter;
import com.taobao.themis.fallback.ErrorType;
import com.taobao.themis.fallback.ServerError;
import com.taobao.themis.fallback.ServerErrorCallBack;
import com.taobao.themis.fallback.ServerErrorDetector;
import com.taobao.themis.kernel.adapter.IMonitorAdapter;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.container.PageModel;
import com.taobao.themis.kernel.extension.page.IMetaPageExtension;
import com.taobao.themis.kernel.extension.page.ITMSErrorMessagePageExtension;
import com.taobao.themis.kernel.extension.page.TMSReloadExtension;
import com.taobao.themis.kernel.logger.TMSRemoteLogger;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.kernel.runtime.TMSRenderListener;
import com.taobao.themis.kernel.solution.TMSSolutionType;
import com.taobao.themis.kernel.utils.CommonExtKt;
import com.taobao.themis.kernel.utils.TMSABTestUtils;
import com.taobao.themis.kernel.utils.TMSAppInfoExtKt;
import com.taobao.themis.kernel.utils.TMSConfigUtils;
import com.taobao.themis.kernel.utils.TMSUniAppUtils;
import com.taobao.themis.utils.TMSUrlUtils;
import com.taobao.themis.web.cache.CachePageExtension;
import com.taobao.themis.web.navigation.ALabelHookJS;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TMSWebViewClient.kt */
/* JADX INFO: loaded from: classes7.dex */
public class TMSWebViewClient extends WVUCWebViewClient {

    @NotNull
    public static final Companion Companion = new Companion(null);
    public boolean hasRedirected;
    public boolean hasServerError;

    @Nullable
    public final TMSRenderListener listener;
    public boolean mEnableNotifyServerError;
    public boolean mEnablePageFallback;

    @Nullable
    public ServerError mExistingServerError;

    @NotNull
    public final ITMSPage mPage;

    @Nullable
    public final PrefetchInfo mPrefetchInfo;
    public boolean shouldClearHistory;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMSWebViewClient(@NotNull Context context, @Nullable TMSRenderListener tMSRenderListener, @NotNull ITMSPage mPage, @Nullable PrefetchInfo prefetchInfo) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mPage, "mPage");
        this.listener = tMSRenderListener;
        this.mPage = mPage;
        this.mPrefetchInfo = prefetchInfo;
        int fallbackMode = TMSConfigUtils.getFallbackMode();
        if (fallbackMode == 1) {
            this.mEnableNotifyServerError = true;
        } else if (fallbackMode == 2) {
            this.mEnableNotifyServerError = true;
            this.mEnablePageFallback = true;
        }
        TMSLogger.m78606i("TMSWebViewClient", Intrinsics.stringPlus("fallbackMode: ", Integer.valueOf(fallbackMode)));
        if (prefetchInfo != null) {
            TMSLogger.m78606i("TMSWebViewClient", "prefetchInfo: " + prefetchInfo.fetchId + ", " + ((Object) prefetchInfo.url));
            return;
        }
        TMSLogger.m78606i("TMSWebViewClient", "prefetchInfo: null");
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient
    public void onResourceReceivedZCacheInfo(@NotNull String url, @NotNull WVWrapWebResourceResponse zcacheResponse) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(zcacheResponse, "zcacheResponse");
        CachePageExtension cachePageExtension = (CachePageExtension) this.mPage.getExtension(CachePageExtension.class);
        if (cachePageExtension == null) {
            return;
        }
        String str = zcacheResponse.zcacheInfo;
        Intrinsics.checkNotNullExpressionValue(str, "zcacheResponse.zcacheInfo");
        cachePageExtension.onResourceReceivedZCacheInfo(url, str);
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
    public void onPageFinished(@Nullable WebView webView, @Nullable String str) {
        super.onPageFinished(webView, str);
        TMSRenderListener tMSRenderListener = this.listener;
        if (tMSRenderListener != null) {
            tMSRenderListener.onRenderSuccess();
        }
        WVUCWebView wVUCWebView = webView instanceof WVUCWebView ? (WVUCWebView) webView : null;
        if (wVUCWebView == null) {
            return;
        }
        if (TMSConfigUtils.enableReportCacheHitRate()) {
            wVUCWebView.evaluateJavascript("!function(){\"use strict\";function t(e){return t=\"function\"==typeof Symbol&&\"symbol\"==typeof Symbol.iterator?function(t){return typeof t}:function(t){return t&&\"function\"==typeof Symbol&&t.constructor===Symbol&&t!==Symbol.prototype?\"symbol\":typeof t},t(e)}var e=\"complete\"===document.readyState,o=!1,n=function(){if(!o&&(o=!0,\"object\"===t(window.__sync_mega__))){var e,n,a,c,i={totalRequests:0,cacheHits:0,typeStats:{}},r=performance.getEntriesByType(\"navigation\").concat(performance.getEntriesByType(\"resource\")).reduce((function(t,e){var o=e.initiatorType,n=e.transferSize;return t.totalRequests+=1,0===n&&(t.cacheHits+=1),t.typeStats[o]||(t.typeStats[o]={totalRequests:0,cacheHits:0}),t.typeStats[o].totalRequests+=1,0===n&&(t.typeStats[o].cacheHits+=1),t}),i),s=Object.keys(r.typeStats).reduce((function(t,e){var o=r.typeStats[e],n=o.totalRequests,a=o.cacheHits;return t[e]=a/n,t}),{});e=\"Themis\",n=\"CacheHitRate\",a={cacheHitRate:r.cacheHits/r.totalRequests,typedCacheHitRate:s,webAppUrl:location.href},null===(c=window.__megability_bridge__)||void 0===c||c.asyncCall(\"appMonitor\",\"alarmSuccess\",{module:e,monitorPoint:n,args:a},(function(t){return console.log(t)}))}};e?n():window.addEventListener(\"load\",(function(){n()}))}();\n");
        }
        if (TMSConfigUtils.enableSinglePageWebMetaGet() && this.mPage.getInstance().getSolutionType() == TMSSolutionType.WEB_SINGLE_PAGE) {
            ITMSPage iTMSPage = this.mPage;
            if (iTMSPage == null) {
                return;
            }
            ITMSErrorMessagePageExtension iTMSErrorMessagePageExtension = (ITMSErrorMessagePageExtension) iTMSPage.getExtension(ITMSErrorMessagePageExtension.class);
            if (iTMSErrorMessagePageExtension != null && wVUCWebView.getWebViewContext().isHitSnapshot()) {
                iTMSErrorMessagePageExtension.setHitSnapshot(true);
            }
            final IMetaPageExtension iMetaPageExtension = (IMetaPageExtension) iTMSPage.getExtension(IMetaPageExtension.class);
            if (iMetaPageExtension == null) {
                return;
            }
            wVUCWebView.evaluateJavascript(IMetaPageExtension.Companion.getMetaDataScript(), new ValueCallback<String>() { // from class: com.taobao.themis.web.runtime.TMSWebViewClient.onPageFinished.1
                @Override // android.webkit.ValueCallback
                public void onReceiveValue(@Nullable String str2) {
                    iMetaPageExtension.setMeta(str2);
                }
            });
            if (!wVUCWebView.isCurrentU4()) {
                Activity activity = this.mPage.getInstance().getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "mPage.getInstance().activity");
                if (ALabelHookJS.getHookALabelAB(activity).getIsExperimentGroup()) {
                    wVUCWebView.evaluateJavascript(ALabelHookJS.getALabelHookJS());
                }
            }
        }
        if (this.shouldClearHistory) {
            TMSLogger.m78606i("TMSWebViewClient", "clearHistory");
            try {
                Result.Companion companion = Result.INSTANCE;
                wVUCWebView.clearHistory();
                Result.m87511constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m87511constructorimpl(ResultKt.createFailure(th));
            }
            this.shouldClearHistory = false;
        }
        boolean z = (this.hasRedirected || this.hasServerError || !this.mEnableNotifyServerError) ? false : true;
        ServerError serverError = this.mExistingServerError;
        if (z) {
            if (serverError != null) {
                notifyServerError(wVUCWebView, serverError);
            } else if (this.mPage.getInstance().getSolutionType() == TMSSolutionType.UNIAPP) {
                detectAndNotifyServerError(wVUCWebView);
            }
        }
        this.mExistingServerError = null;
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
    public void onPageStarted(@Nullable WebView webView, @Nullable String str, @Nullable Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        if (webView == null || str == null) {
            return;
        }
        CachePageExtension cachePageExtension = (CachePageExtension) this.mPage.getExtension(CachePageExtension.class);
        if (cachePageExtension != null) {
            cachePageExtension.onPageStarted(webView, str);
        }
        IWebAdapter iWebAdapter = (IWebAdapter) TMSAdapterManager.get(IWebAdapter.class);
        if (iWebAdapter == null) {
            return;
        }
        iWebAdapter.onPageStarted(this.mPage, webView);
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
    @Nullable
    public WebResourceResponse shouldInterceptRequest(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
        Uri url;
        WebResourceResponse webResourceResponseShouldInterceptRequest;
        if (webResourceRequest == null || webView == null || (url = webResourceRequest.getUrl()) == null) {
            return null;
        }
        String string = url.toString();
        Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        IWebAdapter iWebAdapter = (IWebAdapter) TMSAdapterManager.get(IWebAdapter.class);
        if (iWebAdapter != null && (webResourceResponseShouldInterceptRequest = iWebAdapter.shouldInterceptRequest(this.mPage, webResourceRequest)) != null) {
            return webResourceResponseShouldInterceptRequest;
        }
        if (webView.getCurrentViewCoreType() == 3) {
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "x-ssr=true", false, 2, (Object) null)) {
                TMSLogger.m78606i("TMSWebViewClient", Intrinsics.stringPlus("don't intercept ssr request: ", string));
                return null;
            }
            if (webResourceRequest.isForMainFrame()) {
                PrefetchInfo prefetchInfo = this.mPrefetchInfo;
                if (prefetchInfo != null && NetworkService.isPrefetchExists(prefetchInfo.fetchId)) {
                    TMSLogger.m78606i("TMSWebViewClient", Intrinsics.stringPlus("don't intercept prefetch request: ", string));
                    return null;
                }
                if (NetworkService.isPrefetchExists(string)) {
                    TMSLogger.m78606i("TMSWebViewClient", Intrinsics.stringPlus("don't intercept prefetch request: ", string));
                    return null;
                }
            }
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
    @Deprecated(message = "Deprecated in Java")
    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable String str) {
        this.hasRedirected = true;
        IWebAdapter iWebAdapter = (IWebAdapter) TMSAdapterManager.get(IWebAdapter.class);
        if (iWebAdapter == null) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
        return iWebAdapter.shouldOverrideUrlLoading(this.mPage, new WebResourceRequest(str, null));
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
    public boolean shouldOverrideUrlLoading(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest) {
        if (webResourceRequest == null) {
            return false;
        }
        Uri url = webResourceRequest.getUrl();
        IWebAdapter iWebAdapter = (IWebAdapter) TMSAdapterManager.get(IWebAdapter.class);
        if (iWebAdapter == null || url == null) {
            return super.shouldOverrideUrlLoading(webView, webResourceRequest);
        }
        return iWebAdapter.shouldOverrideUrlLoading(this.mPage, webResourceRequest);
    }

    @Override // com.p1574uc.webview.export.WebViewClient
    public void onReceivedHttpError(@Nullable WebView webView, @Nullable WebResourceRequest webResourceRequest, @Nullable WebResourceResponse webResourceResponse) {
        IWebPageExtension iWebPageExtension;
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        reloadError(webView, webResourceRequest, webResourceResponse);
        if (this.mEnableNotifyServerError && webResourceRequest != null && webResourceRequest.isForMainFrame() && webResourceResponse != null && webResourceResponse.getStatusCode() >= 400 && webResourceResponse.getStatusCode() < 600 && (TMSConfigUtils.enableHttpErrorPageFallbackForAllSolutions() || this.mPage.getInstance().getSolutionType() == TMSSolutionType.UNIAPP)) {
            this.mExistingServerError = new ServerError(ErrorType.STATUS_CODE, "http error, statusCode: " + webResourceResponse.getStatusCode() + ", reasonPhrase: " + ((Object) webResourceResponse.getReasonPhrase()) + ", url: " + webResourceRequest.getUrl(), null);
        }
        if (TMSConfigUtils.enableDispatchWebHttpError() && (iWebPageExtension = (IWebPageExtension) this.mPage.getExtension(IWebPageExtension.class)) != null) {
            iWebPageExtension.getWebHttpErrorListener();
        }
    }

    public final void reportFallbackPoint(ServerError serverError) {
        Object objM87511constructorimpl;
        String errorMsg;
        String requiredElement;
        String errorMsg2;
        PageModel pageModel = this.mPage.getPageParams().getPageModel();
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONObject jSONObject = new JSONObject();
            Object errorType = null;
            jSONObject.put("strategy", (Object) String.valueOf(serverError == null ? null : serverError.getErrorType()));
            jSONObject.put(IWeex2ExceptionAdapter.KEY_CRASH_INFO_URL, (Object) pageModel.getUrl());
            jSONObject.put("page_id", (Object) pageModel.getId());
            jSONObject.put("uniapp_id", (Object) this.mPage.getInstance().getUniAppId());
            jSONObject.put("uniapp_version", (Object) TMSAppInfoExtKt.getAppVersion(this.mPage.getInstance()));
            jSONObject.put("uniapp_url", (Object) this.mPage.getInstance().getUrl());
            if (serverError == null || (errorMsg = serverError.getErrorMsg()) == null) {
                errorMsg = "";
            }
            jSONObject.put("msg", (Object) errorMsg);
            if (serverError == null || (requiredElement = serverError.getRequiredElement()) == null) {
                requiredElement = "";
            }
            jSONObject.put("value", (Object) requiredElement);
            TMSRemoteLogger.m78616e("Themis/Fallback", null, null, null, jSONObject);
            IMonitorAdapter iMonitorAdapter = (IMonitorAdapter) TMSAdapterManager.get(IMonitorAdapter.class);
            if (iMonitorAdapter != null) {
                if (serverError != null) {
                    errorType = serverError.getErrorType();
                }
                iMonitorAdapter.trackAlarm(false, "Themis", "TMSFallback", String.valueOf(errorType), (serverError == null || (errorMsg2 = serverError.getErrorMsg()) == null) ? "" : errorMsg2, jSONObject.toJSONString());
                errorType = Unit.INSTANCE;
            }
            objM87511constructorimpl = Result.m87511constructorimpl(errorType);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM87514exceptionOrNullimpl = Result.m87514exceptionOrNullimpl(objM87511constructorimpl);
        if (thM87514exceptionOrNullimpl == null) {
            return;
        }
        TMSLogger.m78604e("TMSWebViewClient", "Failed to report server error", thM87514exceptionOrNullimpl);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    @UiThread
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void notifyServerError(WebView webView, ServerError serverError) {
        TMSRenderListener tMSRenderListener;
        PageModel pageModel = this.mPage.getPageParams().getPageModel();
        boolean z = false;
        boolean z2 = !this.hasServerError && this.mEnablePageFallback;
        this.hasServerError = true;
        if (this.mPage.getInstance().getSolutionType() == TMSSolutionType.UNIAPP) {
            z2 = z2 && pageModel.getEnableFallback();
        }
        AppManifest.PageFallbackStrategy orDefaultFallbackStrategy = pageModel.getOrDefaultFallbackStrategy();
        boolean z3 = this.mEnablePageFallback;
        String fallbackPage = orDefaultFallbackStrategy.getFallbackPage();
        if (fallbackPage == null || !z2) {
            TMSLogger.m78606i("TMSWebViewClient", "Cannot use fallback page");
        } else {
            Unit unit = null;
            if (webView != null) {
                if (!(!webView.isDestroied())) {
                    webView = null;
                }
                if (webView == null) {
                    z = z3;
                } else {
                    this.shouldClearHistory = true;
                    webView.loadUrl(fallbackPage);
                    TMSLogger.m78606i("TMSWebViewClient", Intrinsics.stringPlus("load fallback page: ", fallbackPage));
                    unit = Unit.INSTANCE;
                }
                if (unit == null) {
                    TMSLogger.m78606i("TMSWebViewClient", "webView is destroyed, skip loading fallback page");
                }
                z3 = z;
            }
        }
        if (z3 && (tMSRenderListener = this.listener) != null) {
            tMSRenderListener.onRenderError("TMS_ERR_WEB_SERVER", serverError.getErrorMsg());
        }
        reportFallbackPoint(serverError);
    }

    public final boolean reloadError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        Uri url;
        if (webView != null && webResourceRequest != null && webResourceResponse != null) {
            try {
                if (!TMSConfigUtils.enableReloadUrl() || !TMSConfigUtils.getHttpErrorCode("httpErrorCodeNumbers").contains(Integer.valueOf(webResourceResponse.getStatusCode())) || (url = webResourceRequest.getUrl()) == null) {
                    return false;
                }
                for (Map.Entry<String, String> entry : TMSABTestUtils.getWhiteMap("enableReloadMap").entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    Uri url2 = TMSUrlUtils.parseUrl(key);
                    if (url2 != null && TextUtils.equals(url2.getPath(), url.getPath()) && TextUtils.equals(url2.getHost(), url.getHost()) && TextUtils.equals(url2.getScheme(), url.getScheme())) {
                        String strCompleteQueries = TMSUniAppUtils.completeQueries(value, url.getQuery(), null, null);
                        if (!TextUtils.isEmpty(strCompleteQueries)) {
                            webView.loadUrl(strCompleteQueries);
                            return true;
                        }
                    }
                }
            } catch (Exception e) {
                TMSLogger.m78605e("TMSWebViewClient", e);
            }
        }
        return false;
    }

    @Override // android.taobao.windvane.extra.p001uc.WVUCWebViewClient, com.p1574uc.webview.export.WebViewClient
    @Deprecated(message = "Deprecated in Java")
    public void onReceivedError(@Nullable WebView webView, int i, @Nullable String str, @Nullable String str2) {
        TMSLogger.m78606i("TMSWebViewClient", "onReceivedError " + i + ' ' + ((Object) str2));
        if (i == -205) {
            TMSReloadExtension.Companion.getErrorCodeList().add(Integer.valueOf(i));
        }
        if (((!URLUtil.isHttpsUrl(str2) && !URLUtil.isHttpUrl(str2)) || !CommonUtils.isPicture(str2)) && ((i > -16 && i < 0) || i == -80 || i == -50)) {
            String url = webView == null ? null : webView.getUrl();
            if (url == null || Intrinsics.areEqual(url, str2)) {
                if (this.listener != null) {
                    if ((webView instanceof WVUCWebView) && ((WVUCWebView) webView).getWebViewContext().isHitSnapshot()) {
                        ITMSErrorMessagePageExtension iTMSErrorMessagePageExtension = (ITMSErrorMessagePageExtension) this.mPage.getExtension(ITMSErrorMessagePageExtension.class);
                        if (iTMSErrorMessagePageExtension != null) {
                            iTMSErrorMessagePageExtension.setHitSnapshot(true);
                        }
                        TMSRenderListener tMSRenderListener = this.listener;
                        tMSRenderListener.onRenderError(Intrinsics.stringPlus("TMS_ERR_WEB_FCC_", getWebViewError(i, str != null ? str : "")), ((Object) str) + " [" + i + ']');
                        return;
                    }
                    if (webView != null) {
                        webView.loadUrl(C5094d.f16966a, null);
                    }
                    if (webView != null) {
                        webView.setVisibility(4);
                    }
                    TMSRenderListener tMSRenderListener2 = this.listener;
                    tMSRenderListener2.onRenderError(Intrinsics.stringPlus("TMS_ERR_WEB_", getWebViewError(i, str != null ? str : "")), ((Object) str) + " [" + i + ']');
                    return;
                }
                return;
            }
        }
        super.onReceivedError(webView, i, str, str2);
    }

    public final String getWebViewError(int i, String str) {
        List listEmptyList;
        try {
            List<String> listSplit = new Regex("_").split(str, 0);
            if (!listSplit.isEmpty()) {
                ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
                while (listIterator.hasPrevious()) {
                    if (listIterator.previous().length() != 0) {
                        listEmptyList = CollectionsKt___CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                        break;
                    }
                }
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            } else {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            Object[] array = listEmptyList.toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            return Intrinsics.stringPlus("-", Integer.valueOf(Integer.parseInt(((String[]) array)[r5.length - 1])));
        } catch (Exception e) {
            TMSLogger.m78604e("TMSWebViewClient", "parse getWebViewError error", e);
            return i + "";
        }
    }

    public final void detectAndNotifyServerError(final WebView webView) {
        ServerErrorDetector.detect(webView, this.mPage.getPageParams().getPageModel().getOrDefaultFallbackStrategy(), new ServerErrorCallBack() { // from class: com.taobao.themis.web.runtime.TMSWebViewClient.detectAndNotifyServerError.1
            @Override // com.taobao.themis.fallback.ServerErrorCallBack
            public void onError(@NotNull final ServerError serverError) {
                Intrinsics.checkNotNullParameter(serverError, "serverError");
                final TMSWebViewClient tMSWebViewClient = TMSWebViewClient.this;
                final WebView webView2 = webView;
                CommonExtKt.runInMainThread(new Function0<Unit>() { // from class: com.taobao.themis.web.runtime.TMSWebViewClient$detectAndNotifyServerError$1$onError$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        tMSWebViewClient.notifyServerError(webView2, serverError);
                    }
                });
            }

            @Override // com.taobao.themis.fallback.ServerErrorCallBack
            public void onSuccess() {
                TMSWebViewClient.this.reportFallbackPoint(null);
            }
        });
    }

    /* JADX INFO: compiled from: TMSWebViewClient.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
