package com.tmall.campus.webview.base;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.webview.IWVWebView;
import android.taobao.windvane.webview.WVUIModel;
import android.taobao.windvane.webview.WVWebView;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.alibaba.fastjson.JSON;
import com.bykv.p828vk.component.ttvideo.LiveConfigKey;
import com.p1574uc.webview.export.WebResourceRequest;
import com.p1574uc.webview.export.WebResourceResponse;
import com.p1574uc.webview.export.WebView;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.apicenter.R$drawable;
import com.tmall.campus.apicenter.R$string;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.p1499ui.ViewExtensionsKt;
import com.tmall.campus.p1499ui.util.Resource;
import com.tmall.campus.p1499ui.widget.AbnormalStateView;
import com.tmall.campus.utils.ToastUtils;
import com.tmall.campus.webview.UrlLoadInterceptor;
import com.tmall.campus.webview.WebContainer;
import com.tmall.campus.webview.WebTracker;
import com.tmall.campus.webview.holder.WebChromeClientHolder;
import com.tmall.campus.webview.holder.WebViewClientHolder;
import com.tmall.campus.webview.inspect.JSIInspector;
import com.tmall.campus.webview.utils.WebPFixUtils;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: BrowserFragment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0016\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001NB\u0007¢\u0006\u0004\bM\u0010\u0005J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0006\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000b\u0010\u0005J#\u0010\u0010\u001a\u00020\u00032\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0005J/\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u001a\u0010\u0005J\u0019\u0010\u001d\u001a\u00020\u00032\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u001f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020$H\u0016¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\u0003H\u0014¢\u0006\u0004\b)\u0010\u0005J\u0011\u0010*\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b*\u0010+J\u001f\u0010.\u001a\u00020$2\u0006\u0010,\u001a\u00020\u00072\u0006\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0003H\u0016¢\u0006\u0004\b0\u0010\u0005J\u000f\u00101\u001a\u00020\u0003H\u0016¢\u0006\u0004\b1\u0010\u0005J\u0017\u00102\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\fH\u0016¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0003H\u0016¢\u0006\u0004\b4\u0010\u0005J\u0017\u00105\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u001fH\u0004¢\u0006\u0004\b5\u00106R\u0018\u00107\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010:\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010<\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00108R\u0016\u0010>\u001a\u00020=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010@\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u00108R\u0018\u0010B\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010D\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010\u000f\u001a\u0002098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010;R\u0018\u0010F\u001a\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u00108R\u0018\u0010G\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\"\u0010I\u001a\u00020$8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bI\u0010E\u001a\u0004\bJ\u0010(\"\u0004\bK\u0010L¨\u0006O"}, m86443d2 = {"Lcom/tmall/campus/webview/base/BrowserFragment;", "Lcom/tmall/campus/webview/base/BaseWebViewFragment;", "Landroid/os/Handler$Callback;", "", "refreshIfError", "()V", "autoRefreshIfNeed", "Landroid/taobao/windvane/webview/IWVWebView;", "view", "cleanHistory", "(Landroid/taobao/windvane/webview/IWVWebView;)V", "startLoadTimer", "", "taskId", "", "time", "startBrowseTask", "(Ljava/lang/String;Ljava/lang/Integer;)V", "cancelLoadTimer", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "imgId", "status", "tip", "setErrorView", "(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;)V", "safeAreaAdapt", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/os/Message;", "msg", "", "handleMessage", "(Landroid/os/Message;)Z", "goBack", "()Z", "onWebViewReady", "getPageName", "()Ljava/lang/String;", "webView", "url", "overrideUrlLoading", "(Landroid/taobao/windvane/webview/IWVWebView;Ljava/lang/String;)Z", "pageFinished", "refresh", "loadUrl", "(Ljava/lang/String;)V", "onDestroyView", "setViewParams", "(Landroid/view/View;)V", "backPressEvent", "Ljava/lang/String;", "", "startLoadTime", "J", "errorUrl", "Landroid/os/Handler;", "uiHandler", "Landroid/os/Handler;", "webTitle", "Ljava/lang/Runnable;", "loadRunnable", "Ljava/lang/Runnable;", "enableShowToast", "Z", "browseTaskId", "browseTime", "Ljava/lang/Integer;", "clearHistoryCache", "getClearHistoryCache", "setClearHistoryCache", "(Z)V", "<init>", "Companion", "campus_webview_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nBrowserFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BrowserFragment.kt\ncom/tmall/campus/webview/base/BrowserFragment\n+ 2 Uri.kt\nandroidx/core/net/UriKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,393:1\n29#2:394\n1#3:395\n*S KotlinDebug\n*F\n+ 1 BrowserFragment.kt\ncom/tmall/campus/webview/base/BrowserFragment\n*L\n140#1:394\n*E\n"})
public class BrowserFragment extends BaseWebViewFragment implements Handler.Callback {

    @Nullable
    public String backPressEvent;

    @Nullable
    public String browseTaskId;

    @Nullable
    public Integer browseTime;
    public volatile boolean clearHistoryCache;

    @Nullable
    public String errorUrl;

    @Nullable
    public Runnable loadRunnable;
    public long startLoadTime;
    public Handler uiHandler;

    @Nullable
    public String webTitle;
    public boolean enableShowToast = true;
    public long time = 5000;

    public boolean overrideUrlLoading(@NotNull IWVWebView webView, @NotNull String url) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        return false;
    }

    public void pageFinished() {
    }

    public final void setClearHistoryCache(boolean z) {
        this.clearHistoryCache = z;
    }

    public final void refreshIfError() {
        WVUIModel wVUIModel = getWebView().getWVUIModel();
        if (wVUIModel == null || !wVUIModel.isErrorShow()) {
            return;
        }
        refresh();
        wVUIModel.hideErrorPage();
    }

    @Override // com.tmall.campus.webview.base.BaseWebViewFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.uiHandler = new Handler(Looper.getMainLooper(), this);
        this.enableShowToast = ConfigUtils.readBoolConfig("enable_webview_load_timeout", true);
        this.time = ConfigUtils.readLongConfig("webview_load_time", 5000L);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getTaskManager().setRootView(view);
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NotNull Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.what != 1) {
            return false;
        }
        refresh();
        autoRefreshIfNeed();
        return true;
    }

    public final void autoRefreshIfNeed() {
        Handler handler = this.uiHandler;
        Handler handler2 = null;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiHandler");
            handler = null;
        }
        handler.removeMessages(1);
        long longConfig = ConfigUtils.readLongConfig("config_webview_error_refresh_delay", 50000L);
        if (longConfig <= 0) {
            return;
        }
        Handler handler3 = this.uiHandler;
        if (handler3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiHandler");
        } else {
            handler2 = handler3;
        }
        handler2.sendEmptyMessageDelayed(1, longConfig);
    }

    @Override // com.tmall.campus.webview.base.BaseWebViewFragment
    public boolean goBack() {
        if (ConfigUtils.readBoolConfig("config_webview_goback_enable", true) && super.goBack()) {
            return true;
        }
        if (TextUtils.isEmpty(this.backPressEvent)) {
            return false;
        }
        getWebView().fireEvent(this.backPressEvent, null);
        return true;
    }

    public final void cleanHistory(IWVWebView view) {
        if (this.clearHistoryCache) {
            this.clearHistoryCache = false;
            if (view instanceof WVUCWebView) {
                ((WVUCWebView) view).clearHistory();
                view.clearCache();
                return;
            }
            boolean z = view instanceof WVWebView;
            WVWebView wVWebView = z ? (WVWebView) view : null;
            if (wVWebView != null) {
                wVWebView.clearCache();
            }
            WVWebView wVWebView2 = z ? (WVWebView) view : null;
            if (wVWebView2 != null) {
                wVWebView2.clearHistory();
            }
        }
    }

    @Override // com.tmall.campus.webview.base.BaseWebViewFragment
    public void onWebViewReady() {
        Uri uri;
        String queryParameter;
        super.onWebViewReady();
        String url = getUrl();
        Integer intOrNull = null;
        if (url != null) {
            uri = Uri.parse(url);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
        } else {
            uri = null;
        }
        this.browseTaskId = uri != null ? uri.getQueryParameter("browseTaskId") : null;
        if (uri != null && (queryParameter = uri.getQueryParameter("browseTime")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter);
        }
        this.browseTime = intOrNull;
        getWebView().setWebViewClient(new WebViewClientHolder(getWebView()._getContext()) { // from class: com.tmall.campus.webview.base.BrowserFragment.onWebViewReady.1
            @Override // com.tmall.campus.webview.holder.WebViewClientHolder
            public void onPageStarted(@NotNull IWVWebView view, @NotNull String url2, @Nullable Bitmap favicon) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url2, "url");
                BrowserFragment.this.startLoadTime = SystemClock.uptimeMillis();
                WebTracker.INSTANCE.report("startLoad", url2);
                super.onPageStarted(view, url2, favicon);
                Handler handler = BrowserFragment.this.uiHandler;
                if (handler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("uiHandler");
                    handler = null;
                }
                handler.removeMessages(1);
                Uri uri2 = Uri.parse(url2);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                FragmentActivity activity = BrowserFragment.this.getActivity();
                WebViewActivity webViewActivity = activity instanceof WebViewActivity ? (WebViewActivity) activity : null;
                if (webViewActivity != null) {
                    webViewActivity.processParam(uri2);
                }
                BrowserFragment.this.setLoadType(uri2.getQueryParameter("loadType"));
                BrowserFragment.this.webShowLoading();
                BrowserFragment.this.startLoadTimer();
            }

            @Override // com.tmall.campus.webview.holder.WebViewClientHolder
            public void onPageFinished(@NotNull IWVWebView view, @NotNull String url2) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(url2, "url");
                BrowserFragment.this.safeAreaAdapt();
                JSIInspector.INSTANCE.inject(BrowserFragment.this.getWebView());
                BrowserFragment.this.cleanHistory(view);
                super.onPageFinished(view, url2);
                if (!Intrinsics.areEqual(BrowserFragment.this.errorUrl, url2)) {
                    WebTracker.INSTANCE.report("loadSuccess", url2, String.valueOf(SystemClock.uptimeMillis() - BrowserFragment.this.startLoadTime));
                }
                BrowserFragment.this.errorUrl = null;
                BrowserFragment.this.pageFinished();
                Uri uri2 = Uri.parse(url2);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
                String queryParameter2 = uri2.getQueryParameter("autoClose");
                if (Intrinsics.areEqual(queryParameter2 != null ? StringsKt__StringsKt.toBooleanStrictOrNull(queryParameter2) : null, Boolean.TRUE)) {
                    BrowserFragment.this.webHideLoading();
                } else {
                    ProgressBar progressBar = BrowserFragment.this.getProgressBar();
                    if (progressBar != null) {
                        ViewExtensionsKt.invisible(progressBar);
                    }
                }
                BrowserFragment.this.cancelLoadTimer();
                BrowserFragment browserFragment = BrowserFragment.this;
                browserFragment.startBrowseTask(browserFragment.browseTaskId, BrowserFragment.this.browseTime);
            }

            @Override // com.tmall.campus.webview.holder.WebViewClientHolder
            public void onUCReceivedHttpError(@Nullable WebView webview, @Nullable WebResourceRequest request, @Nullable WebResourceResponse response) {
                super.onUCReceivedHttpError(webview, request, response);
                Uri url2 = request != null ? request.getUrl() : null;
                Integer numValueOf = response != null ? Integer.valueOf(response.getStatusCode()) : null;
                HashMap map = new HashMap();
                map.put(LiveConfigKey.ORIGIN, BrowserFragment.this.getUrl());
                map.put("method", request != null ? request.getMethod() : null);
                map.put("reqHeaders", request != null ? request.getRequestHeaders() : null);
                map.put("resHeaders", response != null ? response.getResponseHeaders() : null);
                map.put("encoding", response != null ? response.getEncoding() : null);
                map.put("mimeType", response != null ? response.getMimeType() : null);
                map.put("reasonPhrase", response != null ? response.getReasonPhrase() : null);
                WebTracker webTracker = WebTracker.INSTANCE;
                String strValueOf = String.valueOf(url2);
                String strValueOf2 = String.valueOf(numValueOf);
                String jSONString = JSON.toJSONString(map);
                Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
                webTracker.report("httpError", strValueOf, strValueOf2, jSONString);
            }

            @Override // com.tmall.campus.webview.holder.WebViewClientHolder
            public void onReceivedError(@NotNull IWVWebView webView, int errorCode, @NotNull String description, @NotNull String failingUrl) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(description, "description");
                Intrinsics.checkNotNullParameter(failingUrl, "failingUrl");
                super.onReceivedError(webView, errorCode, description, failingUrl);
                BrowserFragment.this.errorUrl = failingUrl;
                if (errorCode == -8) {
                    BrowserFragment browserFragment = BrowserFragment.this;
                    Context context_getContext = webView._getContext();
                    Intrinsics.checkNotNullExpressionValue(context_getContext, "_getContext(...)");
                    browserFragment.setErrorView(context_getContext, R$drawable.ic_network_timeout, Resource.getString(R$string.error_network_timeout_tip), Resource.getString(R$string.please_refresh_page));
                } else {
                    BrowserFragment browserFragment2 = BrowserFragment.this;
                    Context context_getContext2 = webView._getContext();
                    Intrinsics.checkNotNullExpressionValue(context_getContext2, "_getContext(...)");
                    browserFragment2.setErrorView(context_getContext2, R$drawable.ic_no_network, Resource.getString(R$string.error_network_lost_tip), Resource.getString(R$string.please_refresh_page));
                }
                BrowserFragment.this.cancelLoadTimer();
            }

            @Override // com.tmall.campus.webview.holder.WebViewClientHolder
            public boolean shouldOverrideUrlLoading(@NotNull IWVWebView webView, @NotNull String url2) {
                Intrinsics.checkNotNullParameter(webView, "webView");
                Intrinsics.checkNotNullParameter(url2, "url");
                UrlLoadInterceptor urlLoadInterceptor$campus_webview_release = WebContainer.INSTANCE.getUrlLoadInterceptor$campus_webview_release();
                if ((urlLoadInterceptor$campus_webview_release == null || !urlLoadInterceptor$campus_webview_release.process(BrowserFragment.this.getActivity(), webView, url2, BrowserFragment.this.getUrl())) && !BrowserFragment.this.overrideUrlLoading(webView, url2)) {
                    return super.shouldOverrideUrlLoading(webView, url2);
                }
                return true;
            }

            @Override // com.tmall.campus.webview.holder.WebViewClientHolder
            @Nullable
            public WebResourceResponse shouldInterceptRequest(@NotNull IWVWebView view, @Nullable WebResourceRequest request) {
                Uri url2;
                Intrinsics.checkNotNullParameter(view, "view");
                String string = (request == null || (url2 = request.getUrl()) == null) ? null : url2.toString();
                UrlLoadInterceptor urlLoadInterceptor$campus_webview_release = WebContainer.INSTANCE.getUrlLoadInterceptor$campus_webview_release();
                WebResourceResponse webResourceResponseIntercept = urlLoadInterceptor$campus_webview_release != null ? urlLoadInterceptor$campus_webview_release.intercept(view, string) : null;
                if (webResourceResponseIntercept != null) {
                    return webResourceResponseIntercept;
                }
                WebResourceResponse webResourceResponseFixWebPUrl = WebPFixUtils.INSTANCE.fixWebPUrl(string);
                return webResourceResponseFixWebPUrl != null ? webResourceResponseFixWebPUrl : super.shouldInterceptRequest(view, request);
            }

            @Override // com.tmall.campus.webview.holder.WebViewClientHolder
            @Nullable
            public WebResourceResponse shouldInterceptRequest(@NotNull IWVWebView view, @Nullable String url2) {
                Intrinsics.checkNotNullParameter(view, "view");
                UrlLoadInterceptor urlLoadInterceptor$campus_webview_release = WebContainer.INSTANCE.getUrlLoadInterceptor$campus_webview_release();
                WebResourceResponse webResourceResponseIntercept = urlLoadInterceptor$campus_webview_release != null ? urlLoadInterceptor$campus_webview_release.intercept(view, url2) : null;
                if (webResourceResponseIntercept != null) {
                    return webResourceResponseIntercept;
                }
                WebResourceResponse webResourceResponseFixWebPUrl = WebPFixUtils.INSTANCE.fixWebPUrl(url2);
                return webResourceResponseFixWebPUrl != null ? webResourceResponseFixWebPUrl : super.shouldInterceptRequest(view, url2);
            }
        });
        getWebView().setWebChromeClient(new WebChromeClientHolder(getWebView()._getContext()) { // from class: com.tmall.campus.webview.base.BrowserFragment.onWebViewReady.2
            @Override // com.tmall.campus.webview.holder.WebChromeClientHolder
            public void onReceivedTitle(@Nullable IWVWebView webView, @Nullable String s) {
                super.onReceivedTitle(webView, s);
                Log.d("BrowserFragment", "onReceivedTitle: " + s);
                if (s == null || s.length() <= 0) {
                    return;
                }
                if (StringsKt__StringsJVMKt.startsWith$default(s, "http", false, 2, null)) {
                    return;
                }
                FragmentActivity activity = BrowserFragment.this.getActivity();
                WebViewActivity webViewActivity = activity instanceof WebViewActivity ? (WebViewActivity) activity : null;
                if (webViewActivity != null) {
                    webViewActivity.setWebViewTitle(s);
                }
                BrowserFragment.this.webTitle = s;
            }

            @Override // com.tmall.campus.webview.holder.WebChromeClientHolder
            public void onProgressChanged(@NotNull IWVWebView view, int newProgress) {
                Intrinsics.checkNotNullParameter(view, "view");
                super.onProgressChanged(view, newProgress);
                BrowserFragment.this.updateLoadingProgress(newProgress);
            }
        });
    }

    public final void startLoadTimer() {
        cancelLoadTimer();
        if (this.enableShowToast) {
            Runnable runnable = new Runnable() { // from class: com.tmall.campus.webview.base.BrowserFragment$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    BrowserFragment.startLoadTimer$lambda$0(this.f$0);
                }
            };
            this.loadRunnable = runnable;
            Handler handler = this.uiHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiHandler");
                handler = null;
            }
            handler.postDelayed(runnable, this.time);
        }
    }

    public static final void startLoadTimer$lambda$0(BrowserFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.isResumed() && this$0.isVisible()) {
            ToastUtils.showToast$default("网络较慢，请耐心等待...", 0, 2, null);
        }
    }

    public final void startBrowseTask(String taskId, Integer time) {
        getTaskManager().addPageViewTask(taskId, time);
        if (taskId != null) {
            getTaskManager().startTask(taskId);
        }
        this.browseTaskId = null;
        this.browseTime = null;
    }

    public final void cancelLoadTimer() {
        Runnable runnable = this.loadRunnable;
        if (runnable != null) {
            Handler handler = this.uiHandler;
            if (handler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("uiHandler");
                handler = null;
            }
            handler.removeCallbacks(runnable);
            this.loadRunnable = null;
        }
    }

    @Override // com.tmall.campus.webview.base.BaseWebViewFragment, com.tmall.campus.p1499ui.base.BaseFragment
    @Nullable
    /* JADX INFO: renamed from: getPageName, reason: from getter */
    public String getWebTitle() {
        return this.webTitle;
    }

    public final void setErrorView(Context context, int imgId, String status, String tip) {
        AbnormalStateView abnormalStateView = new AbnormalStateView(context);
        abnormalStateView.setErrorImage(imgId);
        abnormalStateView.setErrorStatus(status);
        abnormalStateView.setErrorTip(tip);
        abnormalStateView.setRetryEnable(true);
        abnormalStateView.setRefreshListener(new View.OnClickListener() { // from class: com.tmall.campus.webview.base.BrowserFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BrowserFragment.setErrorView$lambda$4(this.f$0, view);
            }
        });
        setViewParams(abnormalStateView);
        WVUIModel wVUIModel = getWebView().getWVUIModel();
        if (wVUIModel != null) {
            wVUIModel.setErrorView(abnormalStateView);
        }
        WVUIModel wVUIModel2 = getWebView().getWVUIModel();
        if (wVUIModel2 != null) {
            wVUIModel2.loadErrorPage();
        }
    }

    public static final void setErrorView$lambda$4(BrowserFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.refreshIfError();
    }

    @Override // com.tmall.campus.webview.base.BaseWebViewFragment
    public void refresh() {
        WVUIModel wVUIModel = getWebView().getWVUIModel();
        if (wVUIModel != null) {
            wVUIModel.hideErrorPage();
        }
        this.backPressEvent = null;
        if (TextUtils.isEmpty(getWebView().getUrl())) {
            String url = getUrl();
            if (url != null) {
                loadUrl(url);
                return;
            }
            return;
        }
        super.refresh();
    }

    @Override // com.tmall.campus.webview.base.BaseWebViewFragment
    public void loadUrl(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.backPressEvent = null;
        setUrl(url);
        super.loadUrl(url);
    }

    @Override // com.tmall.campus.p1499ui.base.BaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        Handler handler = this.uiHandler;
        if (handler == null) {
            Intrinsics.throwUninitializedPropertyAccessException("uiHandler");
            handler = null;
        }
        handler.removeCallbacksAndMessages(null);
        cancelLoadTimer();
    }

    public final void setViewParams(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            ((ViewGroup) parent).removeView(view);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, -1);
            layoutParams2.addRule(14, 1);
            view.setLayoutParams(layoutParams2);
        }
    }

    public final void safeAreaAdapt() {
        Context context_getContext = getWebView()._getContext();
        try {
            int identifier = context_getContext.getResources().getIdentifier("status_bar_height", "dimen", "android");
            if (identifier > 0) {
                getWebView().evaluateJavascript("document.documentElement.style.setProperty('--campus-safe-area-inset-top', '" + ((((double) context_getContext.getResources().getDimensionPixelSize(identifier)) / ((double) context_getContext.getResources().getDisplayMetrics().widthPixels)) * ((double) 100)) + "vw')");
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
