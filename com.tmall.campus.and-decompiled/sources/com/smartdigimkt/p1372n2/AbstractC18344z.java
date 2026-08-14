package com.smartdigimkt.p1372n2;

import android.app.AlertDialog;
import android.content.Context;
import android.os.Process;
import android.webkit.CookieManager;
import android.webkit.CookieSyncManager;
import android.webkit.GeolocationPermissions;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.kuaishou.weapon.p887p0.C12995g;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1318e3.C17796c;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1378o2.C18396a;
import com.smartdigimkt.p1378o2.InterfaceC18397b;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19240d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.smartdigimkt.n2.z */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18344z {
    /* JADX INFO: renamed from: a */
    public static void m77357a(WebView webView) {
        if (webView == null) {
            return;
        }
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, C17796c.m76781a(webView.getContext()).m76782a());
    }

    /* JADX INFO: renamed from: a */
    public static void m77358a(WebView webView, InterfaceC18397b interfaceC18397b, boolean z) {
        InterfaceC18397b interfaceC18397b2;
        AbstractC18074c baseAdContent;
        AbstractC18075d abstractC18075d;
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
            Method declaredMethod = WebSettings.class.getDeclaredMethod(AbstractC19240d.m78247a("c2V0TWl4ZWRDb250ZW50TW9kZQ=="), Integer.TYPE);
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
        String str = C19229g.m78213f().f70864J;
        settings.setDatabasePath(str);
        settings.setGeolocationEnabled(true);
        settings.setGeolocationDatabasePath(str);
        C18396a c18396a = new C18396a(interfaceC18397b);
        try {
            c18396a.f68092d = z;
            if (z && (interfaceC18397b2 = c18396a.f68089a) != null && (baseAdContent = interfaceC18397b2.getBaseAdContent()) != null && (abstractC18075d = baseAdContent.f66791w) != null) {
                c18396a.f68093e = abstractC18075d.f66869Z;
            }
        } catch (Throwable unused3) {
        }
        webView.setWebViewClient(c18396a);
    }

    /* JADX INFO: renamed from: a */
    public static void m77355a(Context context) {
        CookieSyncManager.createInstance(context);
        CookieSyncManager.getInstance().startSync();
    }

    /* JADX INFO: renamed from: a */
    public static void m77356a(Context context, String str, GeolocationPermissions.Callback callback) {
        try {
            C17795b c17795bM78226e = C19229g.m78213f().m78226e();
            if (c17795bM78226e != null) {
                if (c17795bM78226e.onGeolocationPermissionsShowPrompt(str, callback)) {
                    return;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            if (context.checkPermission(C12995g.f54646g, Process.myPid(), Process.myUid()) == 0) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context, AbstractC19247k.m78322a(context, "system_dialog", "style"));
                builder.setMessage(context.getString(AbstractC19247k.m78322a(context, "location_ask_title", "string"))).setCancelable(true).setPositiveButton(context.getString(AbstractC19247k.m78322a(context, "location_allow", "string")), new DialogInterfaceOnClickListenerC18343y(str, callback)).setNegativeButton(context.getString(AbstractC19247k.m78322a(context, "location_deny", "string")), new DialogInterfaceOnClickListenerC18342x(str, callback));
                builder.create().show();
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
