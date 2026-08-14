package com.p1574uc.webview.internal.android;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.print.PrintDocumentAdapter;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.webkit.ValueCallback;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.p1574uc.webview.base.C23693f;
import com.p1574uc.webview.base.EnvInfo;
import com.p1574uc.webview.base.annotations.Interface;
import com.p1574uc.webview.export.DownloadListener;
import com.p1574uc.webview.export.WebBackForwardList;
import com.p1574uc.webview.export.WebChromeClient;
import com.p1574uc.webview.export.WebMessage;
import com.p1574uc.webview.export.WebSettings;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.export.WebViewClient;
import com.p1574uc.webview.internal.interfaces.IWebView;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.p1574uc.webview.internal.interfaces.IWebViewOverride;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public class WebViewAndroid extends WebView implements IWebView {
    private static boolean sFirstCreate = false;
    private IWebViewOverride mOverrideObject;
    private com.p1574uc.webview.export.WebView mWebViewExport;

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public IWebViewExtension getExtension() {
        return null;
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public View getView() {
        return this;
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void updateContext(Context context) {
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.android.WebViewAndroid$a */
    /* JADX INFO: compiled from: U4Source */
    public class C23747a implements IWebView.IHitTestResult {

        /* JADX INFO: renamed from: b */
        private WebView.HitTestResult f74276b;

        public /* synthetic */ C23747a(WebViewAndroid webViewAndroid, WebView.HitTestResult hitTestResult, byte b) {
            this(hitTestResult);
        }

        private C23747a(WebView.HitTestResult hitTestResult) {
            this.f74276b = hitTestResult;
        }

        @Override // com.uc.webview.internal.interfaces.IWebView.IHitTestResult
        public final int getType() {
            return this.f74276b.getType();
        }

        @Override // com.uc.webview.internal.interfaces.IWebView.IHitTestResult
        public final String getExtra() {
            return this.f74276b.getExtra();
        }
    }

    public static WebViewAndroid create(Context context, AttributeSet attributeSet, com.p1574uc.webview.export.WebView webView) {
        if (!sFirstCreate) {
            String strM81485e = EnvInfo.m81485e();
            if (Build.VERSION.SDK_INT >= 28 && !TextUtils.isEmpty(strM81485e)) {
                C23693f.m81563a("android.webkit.WebView", "setDataDirectorySuffix", new Class[]{String.class}, new Object[]{strM81485e});
            }
            sFirstCreate = true;
        }
        return new WebViewAndroid(context, attributeSet, webView);
    }

    public WebViewAndroid(Context context, AttributeSet attributeSet, com.p1574uc.webview.export.WebView webView) {
        super(context, attributeSet);
        this.mWebViewExport = webView;
        setWebViewClient(new C23761n(webView, new WebViewClient()));
        getSettings().setSavePassword(false);
    }

    @Override // android.webkit.WebView, android.view.View
    public void computeScroll() {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreComputeScroll();
        } else {
            super.computeScroll();
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnConfigurationChanged(configuration);
        } else {
            super.onConfigurationChanged(configuration);
        }
    }

    @Override // android.webkit.WebView, android.view.View, com.p1574uc.webview.internal.interfaces.IWebView
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return super.onCreateInputConnection(editorInfo);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onVisibilityChanged(View view, int i) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnVisibilityChanged(view, i);
        } else {
            super.onVisibilityChanged(view, i);
        }
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnScrollChanged(i, i2, i3, i4);
        } else {
            super.onScrollChanged(i, i2, i3, i4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            return iWebViewOverride.coreDispatchTouchEvent(motionEvent);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // android.webkit.WebView, com.p1574uc.webview.internal.interfaces.IWebView
    public void destroy() {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreDestroy();
        } else {
            super.destroy();
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreSetVisibility(i);
        } else {
            super.setVisibility(i);
        }
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreRequestLayout();
        } else {
            super.requestLayout();
        }
    }

    @Override // android.view.View
    @TargetApi(9)
    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            return iWebViewOverride.coreOverScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void superComputeScroll() {
        super.computeScroll();
    }

    public void superOnOverScrolled(int i, int i2, boolean z, boolean z2) {
        super.onOverScrolled(i, i2, z, z2);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void superOnConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void superOnVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void superOnScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public boolean superDispatchTouchEvent(MotionEvent motionEvent) {
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void superDraw(Canvas canvas) {
        super.draw(canvas);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void superDestroy() {
        super.destroy();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void superSetVisibility(int i) {
        super.setVisibility(i);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void superRequestLayout() {
        super.requestLayout();
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public boolean superOverScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    public void superOnInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        } else {
            onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        }
    }

    public void superOnInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            iWebViewOverride.coreOnInitializeAccessibilityEvent(accessibilityEvent);
        } else {
            onInitializeAccessibilityEvent(accessibilityEvent);
        }
    }

    public boolean superPerformAccessibilityAction(int i, Bundle bundle) {
        IWebViewOverride iWebViewOverride = this.mOverrideObject;
        if (iWebViewOverride != null) {
            return iWebViewOverride.corePerformAccessibilityAction(i, bundle);
        }
        return false;
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void setOverrideObject(IWebViewOverride iWebViewOverride) {
        this.mOverrideObject = iWebViewOverride;
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public IWebViewOverride getOverrideObject() {
        return this.mOverrideObject;
    }

    @Override // android.webkit.WebView, com.p1574uc.webview.internal.interfaces.IWebView
    public void findAllAsync(String str) {
        super.findAllAsync(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void setDownloadListener(DownloadListener downloadListener) {
        if (downloadListener == null) {
            super.setDownloadListener((android.webkit.DownloadListener) null);
        } else {
            super.setDownloadListener(new C23748a(downloadListener));
        }
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void setFindListener(final WebView.FindListener findListener) {
        super.setFindListener(findListener == null ? null : new WebView.FindListener() { // from class: com.uc.webview.internal.android.WebViewAndroid.1
            @Override // android.webkit.WebView.FindListener
            public final void onFindResultReceived(int i, int i2, boolean z) {
                findListener.onFindResultReceived(i, i2, z);
            }
        });
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void setWebViewClient(WebViewClient webViewClient) {
        if (webViewClient == null) {
            webViewClient = new WebViewClient();
        }
        setWebViewClient(new C23761n(this.mWebViewExport, webViewClient));
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void setWebChromeClient(WebChromeClient webChromeClient) {
        if (webChromeClient == null) {
            super.setWebChromeClient((android.webkit.WebChromeClient) null);
        } else {
            super.setWebChromeClient(new C23755h(this.mWebViewExport, webChromeClient));
        }
    }

    @Override // android.webkit.WebView, com.p1574uc.webview.internal.interfaces.IWebView
    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        super.evaluateJavascript(str, valueCallback);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public WebBackForwardList copyBackForwardListInner() {
        android.webkit.WebBackForwardList webBackForwardListCopyBackForwardList = super.copyBackForwardList();
        if (webBackForwardListCopyBackForwardList != null) {
            return new C23754g(webBackForwardListCopyBackForwardList);
        }
        return null;
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public IWebView.IHitTestResult getHitTestResultInner() {
        WebView.HitTestResult hitTestResult = super.getHitTestResult();
        if (hitTestResult != null) {
            return new C23747a(this, hitTestResult, (byte) 0);
        }
        return null;
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public WebSettings getSettingsInner() {
        return new C23759l(super.getSettings());
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public WebBackForwardList restoreStateInner(Bundle bundle) {
        android.webkit.WebBackForwardList webBackForwardListRestoreState = super.restoreState(bundle);
        if (webBackForwardListRestoreState == null) {
            return null;
        }
        return new C23754g(webBackForwardListRestoreState);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public WebBackForwardList saveStateInner(Bundle bundle) {
        android.webkit.WebBackForwardList webBackForwardListSaveState = super.saveState(bundle);
        if (webBackForwardListSaveState == null) {
            return null;
        }
        return new C23754g(webBackForwardListSaveState);
    }

    @Override // android.webkit.WebView
    @TargetApi(19)
    public PrintDocumentAdapter createPrintDocumentAdapter(String str) {
        return super.createPrintDocumentAdapter(str);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    public void postVisualStateCallback(long j, final WebView.VisualStateCallback visualStateCallback) {
        super.postVisualStateCallback(j, new WebView.VisualStateCallback() { // from class: com.uc.webview.internal.android.WebViewAndroid.2
            @Override // android.webkit.WebView.VisualStateCallback
            public final void onComplete(long j2) {
                visualStateCallback.onComplete(j2);
            }
        });
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    @TargetApi(23)
    public Object createWebMessageChannelInner() {
        WebMessagePort[] webMessagePortArrCreateWebMessageChannel = super.createWebMessageChannel();
        if (webMessagePortArrCreateWebMessageChannel == null) {
            return null;
        }
        C23758k[] c23758kArr = new C23758k[webMessagePortArrCreateWebMessageChannel.length];
        for (int i = 0; i < webMessagePortArrCreateWebMessageChannel.length; i++) {
            c23758kArr[i] = new C23758k(webMessagePortArrCreateWebMessageChannel[i]);
        }
        return c23758kArr;
    }

    @Override // com.p1574uc.webview.internal.interfaces.IWebView
    @TargetApi(23)
    public void postWebMessageInner(WebMessage webMessage, Uri uri) {
        super.postWebMessage(new C23757j(webMessage), uri);
    }
}
