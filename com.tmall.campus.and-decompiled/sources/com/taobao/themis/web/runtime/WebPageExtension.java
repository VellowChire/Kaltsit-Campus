package com.taobao.themis.web.runtime;

import android.app.Activity;
import android.taobao.windvane.export.webview.IWebViewContext;
import android.taobao.windvane.export.webview.IWebViewPageModel;
import android.taobao.windvane.extra.p001uc.WVUCWebView;
import android.taobao.windvane.extra.performance.WVWebViewPageModel;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.ValueCallback;
import com.taobao.themis.kernel.TMSInstance;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.extension.page.IPageExtension;
import com.taobao.themis.kernel.extension.page.InputPageExtension;
import com.taobao.themis.kernel.extension.page.tab.IScrollPageExtension;
import com.taobao.themis.kernel.page.ITMSPage;
import com.taobao.themis.web.external.WebGestureEventListener;
import com.taobao.themis.web.external.WebGestureListener;
import com.taobao.themis.web.external.WebHttpErrorListener;
import com.taobao.themis.web.runtime.IWebPageExtension;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: WebPageExtension.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class WebPageExtension implements IWebPageExtension, IScrollPageExtension, InputPageExtension, IPageExtension {

    @NotNull
    public static final Companion Companion = new Companion(null);

    @Nullable
    public WebGestureListener mGestureListener;

    @NotNull
    public List<String> mInjectJS;

    @NotNull
    public List<Object> mResourceInterceptors;
    public boolean mShowDeviceKeyboard;

    @Nullable
    public WVUCWebView mWebView;

    @Nullable
    public UCWebViewWrapper mWebViewWrapper;

    @NotNull
    public final ITMSPage page;

    @Override // com.taobao.themis.web.runtime.IWebPageExtension
    @Nullable
    public WebHttpErrorListener getWebHttpErrorListener() {
        return null;
    }

    public WebPageExtension(@NotNull ITMSPage page) {
        Intrinsics.checkNotNullParameter(page, "page");
        this.page = page;
        this.mResourceInterceptors = new ArrayList();
        this.mInjectJS = new ArrayList();
    }

    @NotNull
    public final ITMSPage getPage() {
        return this.page;
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onBindContext() {
        IWebPageExtension.DefaultImpls.onBindContext(this);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onRegister(@NotNull ITMSPage iTMSPage) {
        IWebPageExtension.DefaultImpls.onRegister(this, iTMSPage);
    }

    @Override // com.taobao.themis.kernel.extension.page.IPageExtension
    public void onUnRegister() {
        IWebPageExtension.DefaultImpls.onUnRegister(this);
    }

    @Override // com.taobao.themis.web.external.IWebControllerExtension
    public void registerTouchEventListener(@NotNull WebGestureListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mGestureListener = listener;
    }

    @Override // com.taobao.themis.web.runtime.IWebPageExtension
    @NotNull
    public List<String> consumeInjectJS() {
        List<String> list = CollectionsKt___CollectionsKt.toList(this.mInjectJS);
        this.mInjectJS.clear();
        return list;
    }

    @Override // com.taobao.themis.web.runtime.IWebPageExtension
    public void attachWebView(@NotNull WVUCWebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        this.mWebView = webView;
        IWebViewContext webViewContext = webView == null ? null : webView.getWebViewContext();
        if (webViewContext != null) {
            webViewContext.setMegaHandler(null);
        }
        this.mWebViewWrapper = new UCWebViewWrapper(webView);
    }

    @Override // com.taobao.themis.web.runtime.IWebPageExtension
    @Nullable
    public WebGestureListener getGestureListener() {
        return this.mGestureListener;
    }

    @Override // com.taobao.themis.web.runtime.IWebPageExtension
    @Nullable
    public WebGestureEventListener getGestureEventListener() {
        UCWebViewWrapper uCWebViewWrapper = this.mWebViewWrapper;
        if (uCWebViewWrapper == null) {
            return null;
        }
        uCWebViewWrapper.getGestureListener();
        return null;
    }

    @Override // com.taobao.themis.web.runtime.IWebPageExtension
    @Nullable
    public Map<String, Long> getStages() {
        IWebViewContext webViewContext;
        WVUCWebView wVUCWebView = this.mWebView;
        IWebViewPageModel webViewPageModel = (wVUCWebView == null || (webViewContext = wVUCWebView.getWebViewContext()) == null) ? null : webViewContext.getWebViewPageModel();
        WVWebViewPageModel wVWebViewPageModel = webViewPageModel instanceof WVWebViewPageModel ? (WVWebViewPageModel) webViewPageModel : null;
        if (wVWebViewPageModel == null) {
            return null;
        }
        return wVWebViewPageModel.getStageMap();
    }

    @Override // com.taobao.themis.web.runtime.IWebPageExtension
    @Nullable
    public Map<String, Object> getProperties() {
        IWebViewContext webViewContext;
        WVUCWebView wVUCWebView = this.mWebView;
        IWebViewPageModel webViewPageModel = (wVUCWebView == null || (webViewContext = wVUCWebView.getWebViewContext()) == null) ? null : webViewContext.getWebViewPageModel();
        WVWebViewPageModel wVWebViewPageModel = webViewPageModel instanceof WVWebViewPageModel ? (WVWebViewPageModel) webViewPageModel : null;
        if (wVWebViewPageModel == null) {
            return null;
        }
        return wVWebViewPageModel.getPropertyMap();
    }

    @Override // com.taobao.themis.kernel.extension.page.tab.IScrollPageExtension
    public void scrollToTop() {
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView == null) {
            return;
        }
        wVUCWebView.evaluateJavascript("window.scrollTo({top: 0, left: 0, behavior: 'smooth'});", null);
    }

    @Override // com.taobao.themis.kernel.extension.page.InputPageExtension
    public void requestFocus() {
        final View view;
        WVUCWebView wVUCWebView = this.mWebView;
        if (wVUCWebView == null || wVUCWebView.isDestroied() || (view = wVUCWebView.getView()) == null) {
            return;
        }
        view.requestFocus();
        wVUCWebView.evaluateJavascript("(function() { return !!document.querySelector('[autofocus]'); })();", new ValueCallback() { // from class: com.taobao.themis.web.runtime.WebPageExtension.requestFocus.1
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(String str) {
                try {
                    TMSInstance iTMSPage = WebPageExtension.this.getPage().getInstance();
                    if (!Intrinsics.areEqual("true", str)) {
                        TMSLogger.m78606i("WebViewAutofocus", "No autofocus element on the page.");
                        return;
                    }
                    Activity activity = iTMSPage.getActivity();
                    Intrinsics.checkNotNullExpressionValue(activity, "instance.activity");
                    TMSLogger.m78606i("WebViewAutofocus", "Page contains an element with autofocus.");
                    Object systemService = activity.getSystemService("input_method");
                    if (systemService == null) {
                        throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                    }
                    ((InputMethodManager) systemService).showSoftInput(view, 1);
                    WebPageExtension.this.mShowDeviceKeyboard = true;
                } catch (Exception unused) {
                    TMSLogger.m78603e("WebViewAutofocus", "WebViewAutofocus error");
                }
            }
        });
    }

    @Override // com.taobao.themis.kernel.extension.page.InputPageExtension
    public void clearFocus() {
        WVUCWebView wVUCWebView;
        if (!this.mShowDeviceKeyboard || (wVUCWebView = this.mWebView) == null) {
            return;
        }
        try {
            if (wVUCWebView.isDestroied()) {
                return;
            }
            View view = wVUCWebView.getView();
            if (view != null) {
                view.clearFocus();
                Object systemService = view.getContext().getSystemService("input_method");
                if (systemService == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                }
                ((InputMethodManager) systemService).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
            this.mShowDeviceKeyboard = false;
        } catch (Exception unused) {
            TMSLogger.m78603e("WebPageExtension", "clearFocus error");
        }
    }

    /* JADX INFO: compiled from: WebPageExtension.kt */
    public static final class UCWebViewWrapper {

        @NotNull
        public final WVUCWebView mWebView;

        @Nullable
        public final WebGestureEventListener getGestureListener() {
            return null;
        }

        public UCWebViewWrapper(@NotNull WVUCWebView mWebView) {
            Intrinsics.checkNotNullParameter(mWebView, "mWebView");
            this.mWebView = mWebView;
        }
    }

    /* JADX INFO: compiled from: WebPageExtension.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }
}
