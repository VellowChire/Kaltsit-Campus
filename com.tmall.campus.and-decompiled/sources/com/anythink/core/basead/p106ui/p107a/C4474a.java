package com.anythink.core.basead.p106ui.p107a;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Process;
import android.webkit.ConsoleMessage;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.GeolocationPermissions;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.anythink.core.basead.p106ui.web.C4486a;
import com.anythink.core.basead.p106ui.web.InterfaceC4487b;
import com.anythink.core.common.p117d.C4568r;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p117d.C4571u;
import com.anythink.core.common.p202v.C5196j;
import com.anythink.core.common.p202v.C5202p;
import com.kuaishou.weapon.p887p0.C12995g;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.anythink.core.basead.ui.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C4474a {
    /* JADX INFO: renamed from: a */
    private static void m7478a(WebView webView, boolean z) {
        if (z) {
            webView.stopLoading();
            webView.loadUrl("");
        }
        webView.onPause();
    }

    /* JADX INFO: renamed from: com.anythink.core.basead.ui.a.a$1, reason: invalid class name */
    public class AnonymousClass1 extends WebChromeClient {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ WebChromeClient f10461a;

        public AnonymousClass1(WebChromeClient webChromeClient) {
            this.f10461a = webChromeClient;
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsConfirm(WebView webView, String str, String str2, JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsPrompt(WebView webView, String str, String str2, String str3, JsPromptResult jsPromptResult) {
            jsPromptResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onJsBeforeUnload(WebView webView, String str, String str2, JsResult jsResult) {
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onConsoleMessage(ConsoleMessage consoleMessage) {
            WebChromeClient webChromeClient = this.f10461a;
            if (webChromeClient != null) {
                webChromeClient.onConsoleMessage(consoleMessage);
            }
            return super.onConsoleMessage(consoleMessage);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m7477a(WebView webView, WebChromeClient webChromeClient) {
        webView.setWebChromeClient(new AnonymousClass1(webChromeClient));
    }

    /* JADX INFO: renamed from: a */
    private static void m7472a() {
        CookieManager cookieManager = CookieManager.getInstance();
        if (C4571u.m8354a(C4569s.m8182b().m8317g()).m8362b()) {
            cookieManager.setAcceptCookie(true);
            CookieManager.setAcceptFileSchemeCookies(true);
            return;
        }
        cookieManager.setAcceptCookie(false);
        CookieManager.setAcceptFileSchemeCookies(false);
        cookieManager.removeSessionCookies(null);
        cookieManager.removeAllCookies(null);
        cookieManager.flush();
    }

    /* JADX INFO: renamed from: b */
    private static void m7479b(WebView webView) {
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, C4571u.m8354a(webView.getContext()).m8362b());
    }

    /* JADX INFO: renamed from: a */
    public static void m7476a(WebView webView, Context context, InterfaceC4487b interfaceC4487b) {
        WebSettings settings = webView.getSettings();
        webView.setHorizontalScrollBarEnabled(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.setVerticalScrollBarEnabled(false);
        webView.requestFocus();
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setAllowFileAccess(false);
        settings.setBuiltInZoomControls(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setDomStorageEnabled(true);
        settings.setSupportZoom(true);
        settings.setBuiltInZoomControls(true);
        settings.setSavePassword(false);
        settings.setDatabaseEnabled(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setMediaPlaybackRequiresUserGesture(false);
        try {
            settings.setMixedContentMode(1);
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            Method declaredMethod = WebSettings.class.getDeclaredMethod(C5196j.m14472b("c2V0TWl4ZWRDb250ZW50TW9kZQ=="), Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(settings, 0);
        } catch (Throwable unused) {
        }
        try {
            Method declaredMethod2 = WebSettings.class.getDeclaredMethod("setDisplayZoomControls", Boolean.TYPE);
            declaredMethod2.setAccessible(true);
            declaredMethod2.invoke(settings, Boolean.FALSE);
        } catch (Exception unused2) {
        }
        settings.setDatabaseEnabled(true);
        String path = context.getDir("database", 0).getPath();
        settings.setDatabasePath(path);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(path);
        webView.setWebViewClient(new C4486a(interfaceC4487b));
    }

    /* JADX INFO: renamed from: a */
    private static void m7473a(Context context) {
        CookieSyncManager.createInstance(context);
        CookieSyncManager.getInstance().startSync();
    }

    /* JADX INFO: renamed from: a */
    public static void m7474a(Context context, final String str, final GeolocationPermissions.Callback callback) {
        try {
            C4568r c4568rM8298c = C4569s.m8182b().m8298c();
            if (c4568rM8298c != null) {
                if (c4568rM8298c.onGeolocationPermissionsShowPrompt(str, callback)) {
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            if (context.checkPermission(C12995g.f54646g, Process.myPid(), Process.myUid()) == 0) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context, C5202p.m14641a(context, "system_dialog", "style"));
                builder.setMessage(context.getString(C5202p.m14641a(context, "location_ask_title", "string"))).setCancelable(true).setPositiveButton(context.getString(C5202p.m14641a(context, "location_allow", "string")), new DialogInterface.OnClickListener() { // from class: com.anythink.core.basead.ui.a.a.3
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        GeolocationPermissions.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.invoke(str, true, false);
                        }
                    }
                }).setNegativeButton(context.getString(C5202p.m14641a(context, "location_deny", "string")), new DialogInterface.OnClickListener() { // from class: com.anythink.core.basead.ui.a.a.2
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        GeolocationPermissions.Callback callback2 = callback;
                        if (callback2 != null) {
                            callback2.invoke(str, false, false);
                        }
                    }
                });
                builder.create().show();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m7475a(WebView webView) {
        webView.setWebChromeClient(new AnonymousClass1(null));
    }
}
