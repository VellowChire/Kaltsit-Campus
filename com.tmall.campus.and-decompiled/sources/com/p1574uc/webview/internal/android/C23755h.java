package com.p1574uc.webview.internal.android;

import android.annotation.TargetApi;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import com.p1574uc.webview.export.GeolocationPermissions;
import com.p1574uc.webview.export.WebChromeClient;
import com.p1574uc.webview.export.WebView;
import com.p1574uc.webview.internal.C23766e;
import com.p1574uc.webview.internal.interfaces.IOpenFileChooser;
import com.uc.webview.export.WebView.WebViewTransport;
import java.lang.ref.WeakReference;
import java.util.Objects;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.uc.webview.internal.android.h */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
final class C23755h extends C23756i implements IOpenFileChooser {

    /* JADX INFO: renamed from: c */
    private WeakHashMap<PermissionRequest, WeakReference<c>> f74283c;

    /* JADX INFO: renamed from: com.uc.webview.internal.android.h$a */
    /* JADX INFO: compiled from: U4Source */
    public class a implements WebChromeClient.CustomViewCallback {

        /* JADX INFO: renamed from: b */
        private WebChromeClient.CustomViewCallback f74291b;

        public a(WebChromeClient.CustomViewCallback customViewCallback) {
            this.f74291b = customViewCallback;
        }

        @Override // com.uc.webview.export.WebChromeClient.CustomViewCallback
        public final void onCustomViewHidden() {
            WebChromeClient.CustomViewCallback customViewCallback = this.f74291b;
            if (customViewCallback != null) {
                customViewCallback.onCustomViewHidden();
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.android.h$b */
    /* JADX INFO: compiled from: U4Source */
    public class b implements GeolocationPermissions.Callback {

        /* JADX INFO: renamed from: b */
        private GeolocationPermissions.Callback f74293b;

        public b(GeolocationPermissions.Callback callback) {
            this.f74293b = callback;
        }

        @Override // com.uc.webview.export.GeolocationPermissions.Callback
        public final void invoke(String str, boolean z, boolean z2) {
            GeolocationPermissions.Callback callback = this.f74293b;
            if (callback != null) {
                callback.invoke(str, z, z2);
            }
        }
    }

    public C23755h(WebView webView, com.p1574uc.webview.export.WebChromeClient webChromeClient) {
        this.f74295a = webView;
        this.f74296b = webChromeClient;
    }

    @Override // android.webkit.WebChromeClient
    public final void onProgressChanged(android.webkit.WebView webView, int i) {
        this.f74296b.onProgressChanged(this.f74295a, i);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTitle(android.webkit.WebView webView, String str) {
        this.f74296b.onReceivedTitle(this.f74295a, str);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedIcon(android.webkit.WebView webView, Bitmap bitmap) {
        this.f74296b.onReceivedIcon(this.f74295a, bitmap);
    }

    @Override // android.webkit.WebChromeClient
    public final void onReceivedTouchIconUrl(android.webkit.WebView webView, String str, boolean z) {
        this.f74296b.onReceivedTouchIconUrl(this.f74295a, str, z);
    }

    @Override // android.webkit.WebChromeClient
    public final void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
        this.f74296b.onShowCustomView(view, new a(customViewCallback));
    }

    @Override // android.webkit.WebChromeClient
    public final void onHideCustomView() {
        this.f74296b.onHideCustomView();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onCreateWindow(android.webkit.WebView webView, boolean z, boolean z2, Message message) {
        WebView.WebViewTransport webViewTransport = (WebView.WebViewTransport) message.obj;
        com.p1574uc.webview.export.WebView webView2 = this.f74295a;
        Objects.requireNonNull(webView2);
        WebView.WebViewTransport webViewTransport2 = webView2.new WebViewTransport();
        Message messageObtain = Message.obtain(new Handler(Looper.getMainLooper()) { // from class: com.uc.webview.internal.android.h.1
            @Override // android.os.Handler
            public final void handleMessage(Message message2) {
            }
        });
        messageObtain.obj = webViewTransport2;
        C23766e.m81798a(true);
        boolean zOnCreateWindow = this.f74296b.onCreateWindow(this.f74295a, z, z2, messageObtain);
        C23766e.m81798a(false);
        if (webViewTransport2.getWebView() == null) {
            webViewTransport.setWebView(null);
        } else {
            webViewTransport.setWebView((android.webkit.WebView) webViewTransport2.getWebView().getCoreView());
        }
        if (webViewTransport.getWebView() != null) {
            message.sendToTarget();
        }
        return zOnCreateWindow;
    }

    @Override // android.webkit.WebChromeClient
    public final void onRequestFocus(android.webkit.WebView webView) {
        this.f74296b.onRequestFocus(this.f74295a);
    }

    @Override // android.webkit.WebChromeClient
    public final void onCloseWindow(android.webkit.WebView webView) {
        this.f74296b.onCloseWindow(this.f74295a);
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsAlert(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.f74296b.onJsAlert(this.f74295a, str, str2, new C23752e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsConfirm(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.f74296b.onJsConfirm(this.f74295a, str, str2, new C23752e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsPrompt(android.webkit.WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        return this.f74296b.onJsPrompt(this.f74295a, str, str2, str3, new C23751d(jsPromptResult));
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onJsBeforeUnload(android.webkit.WebView webView, String str, String str2, JsResult jsResult) {
        return this.f74296b.onJsBeforeUnload(this.f74295a, str, str2, new C23752e(jsResult));
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsShowPrompt(String str, GeolocationPermissions.Callback callback) {
        this.f74296b.onGeolocationPermissionsShowPrompt(str, new b(callback));
    }

    @Override // android.webkit.WebChromeClient
    public final void onGeolocationPermissionsHidePrompt() {
        this.f74296b.onGeolocationPermissionsHidePrompt();
    }

    @Override // android.webkit.WebChromeClient
    public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
        return this.f74296b.onConsoleMessage(consoleMessage);
    }

    @Override // android.webkit.WebChromeClient
    public final Bitmap getDefaultVideoPoster() {
        return this.f74296b.getDefaultVideoPoster();
    }

    @Override // android.webkit.WebChromeClient
    public final View getVideoLoadingProgressView() {
        return this.f74296b.getVideoLoadingProgressView();
    }

    @Override // android.webkit.WebChromeClient
    public final void getVisitedHistory(ValueCallback<String[]> valueCallback) {
        this.f74296b.getVisitedHistory(valueCallback);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback<Uri> valueCallback, String str, String str2) {
        m81775a(valueCallback, str, str2);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback<Uri> valueCallback, String str) {
        m81775a(valueCallback, str, null);
    }

    @Override // com.p1574uc.webview.internal.interfaces.IOpenFileChooser
    public final void openFileChooser(ValueCallback<Uri> valueCallback) {
        m81775a(valueCallback, null, null);
    }

    /* JADX INFO: renamed from: a */
    private void m81775a(final ValueCallback<Uri> valueCallback, final String str, final String str2) {
        if (this.f74296b.onShowFileChooser(this.f74295a, new ValueCallback<Uri[]>() { // from class: com.uc.webview.internal.android.h.2
            @Override // android.webkit.ValueCallback
            public final /* bridge */ /* synthetic */ void onReceiveValue(Uri[] uriArr) {
                Uri[] uriArr2 = uriArr;
                valueCallback.onReceiveValue(uriArr2 == null ? null : uriArr2[0]);
            }
        }, new WebChromeClient.FileChooserParams() { // from class: com.uc.webview.internal.android.h.3
            @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
            public final int getMode() {
                return 0;
            }

            @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
            public final String[] getAcceptTypes() {
                String[] strArr = new String[1];
                strArr[0] = TextUtils.isEmpty(str) ? "*/*" : str;
                return strArr;
            }

            @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
            public final boolean isCaptureEnabled() {
                return !TextUtils.isEmpty(str2);
            }

            @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
            public final CharSequence getTitle() {
                return "";
            }

            @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
            public final String getFilenameHint() {
                return "";
            }

            @Override // com.uc.webview.export.WebChromeClient.FileChooserParams
            public final Intent createIntent() {
                Intent intent = new Intent("android.intent.action.GET_CONTENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setTypeAndNormalize(getAcceptTypes()[0]);
                return intent;
            }
        })) {
            return;
        }
        this.f74296b.openFileChooser(valueCallback);
    }

    /* JADX INFO: renamed from: com.uc.webview.internal.android.h$c */
    /* JADX INFO: compiled from: U4Source */
    @TargetApi(21)
    public static class c extends com.p1574uc.webview.export.PermissionRequest {

        /* JADX INFO: renamed from: a */
        PermissionRequest f74294a;

        public c(PermissionRequest permissionRequest) {
            this.f74294a = permissionRequest;
        }

        @Override // com.p1574uc.webview.export.PermissionRequest
        public final Uri getOrigin() {
            return this.f74294a.getOrigin();
        }

        @Override // com.p1574uc.webview.export.PermissionRequest
        public final String[] getResources() {
            return this.f74294a.getResources();
        }

        @Override // com.p1574uc.webview.export.PermissionRequest
        public final void grant(String[] strArr) {
            this.f74294a.grant(strArr);
        }

        @Override // com.p1574uc.webview.export.PermissionRequest
        public final void deny() {
            this.f74294a.deny();
        }
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequest(PermissionRequest permissionRequest) {
        if (this.f74296b == null) {
            permissionRequest.deny();
            return;
        }
        if (this.f74283c == null) {
            this.f74283c = new WeakHashMap<>();
        }
        c cVar = new c(permissionRequest);
        this.f74283c.put(permissionRequest, new WeakReference<>(cVar));
        this.f74296b.onPermissionRequest(cVar);
    }

    @Override // android.webkit.WebChromeClient
    public final void onPermissionRequestCanceled(PermissionRequest permissionRequest) {
        WeakHashMap<PermissionRequest, WeakReference<c>> weakHashMap;
        WeakReference<c> weakReference;
        c cVar;
        if (this.f74296b == null || (weakHashMap = this.f74283c) == null || (weakReference = weakHashMap.get(permissionRequest)) == null || (cVar = weakReference.get()) == null) {
            return;
        }
        this.f74296b.onPermissionRequestCanceled(cVar);
    }
}
