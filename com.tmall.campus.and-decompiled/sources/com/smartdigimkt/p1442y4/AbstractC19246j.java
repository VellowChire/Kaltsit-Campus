package com.smartdigimkt.p1442y4;

import android.text.TextUtils;
import android.webkit.WebView;
import com.anythink.core.common.p117d.C4559i;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1440y2.C19229g;

/* JADX INFO: renamed from: com.smartdigimkt.y4.j */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19246j {
    /* JADX INFO: renamed from: a */
    public static String m78316a() {
        return TextUtils.isEmpty("UA_6.5.68") ? "UA_0.0.0" : "UA_6.5.68";
    }

    /* JADX INFO: renamed from: a */
    public static void m78319a(WebView webView) {
        if (webView == null) {
            return;
        }
        webView.removeJavascriptInterface("searchBoxjavaBridge_");
        webView.removeJavascriptInterface("accessibility");
        webView.removeJavascriptInterface("accessibilityTraversal");
        webView.getSettings().setAllowFileAccess(false);
        webView.getSettings().setAllowFileAccessFromFileURLs(false);
        webView.getSettings().setAllowUniversalAccessFromFileURLs(false);
        webView.getSettings().setSavePassword(false);
    }

    /* JADX INFO: renamed from: a */
    public static String m78317a(AbstractC18074c abstractC18074c) {
        AbstractC18075d abstractC18075d;
        String string = abstractC18074c.f66781m + abstractC18074c.f66765a;
        boolean z = abstractC18074c instanceof AbstractC18079h;
        if (z && (abstractC18075d = abstractC18074c.f66791w) != null) {
            if (abstractC18075d.f66947z0 != 2) {
                StringBuilder sb = new StringBuilder();
                sb.append(z ? ((AbstractC18079h) abstractC18074c).f67010o0 : "");
                sb.append(abstractC18074c.f66781m);
                sb.append(abstractC18074c.f66765a);
                string = sb.toString();
            } else {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(z ? ((AbstractC18079h) abstractC18074c).f67010o0 : "");
                sb2.append(abstractC18074c.f66781m);
                string = sb2.toString();
            }
        }
        return AbstractC19245i.m78314b(string + (C19229g.m78213f().m78225d() != null ? C19229g.m78213f().m78225d().getPackageName() : ""));
    }

    /* JADX INFO: renamed from: a */
    public static String m78318a(String str) {
        str.getClass();
        switch (str) {
            case "0":
                return "Native";
            case "1":
                return C4559i.o.f11461b;
            case "2":
                return C4559i.o.f11462c;
            case "3":
                return "Interstitial";
            case "4":
                return "Splash";
            default:
                return "";
        }
    }
}
