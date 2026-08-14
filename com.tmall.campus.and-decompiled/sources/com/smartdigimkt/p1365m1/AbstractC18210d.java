package com.smartdigimkt.p1365m1;

import android.content.Context;
import android.util.Base64;
import com.mobile.auth.gatewayauth.Constant;
import com.smartdigimkt.p1302c1.AbstractC17586a;
import com.smartdigimkt.p1438y0.AbstractC19214a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.mraid.MraidWebView;
import com.taobao.android.weex_framework.util.AtomString;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m1.d */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18210d {
    /* JADX INFO: renamed from: a */
    public static void m77274a(MraidWebView mraidWebView, float f, float f2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("startX", f);
            jSONObject.put("startY", f2);
            Context contextM78225d = C19229g.m78213f().m78225d();
            char[] cArr = AbstractC19247k.f70998a;
            float f3 = 2.5f;
            if (contextM78225d != null) {
                try {
                    float f4 = contextM78225d.getResources().getDisplayMetrics().density;
                    if (f4 != 0.0f) {
                        f3 = f4;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            jSONObject.put("scale", f3);
            String strEncodeToString = Base64.encodeToString(jSONObject.toString().getBytes(), 2);
            C18214h.m77281a().getClass();
            AbstractC17586a.m76563a(mraidWebView, "webviewshow", strEncodeToString);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77276a(MraidWebView mraidWebView, boolean z) {
        String strEncode = z ? "true" : "false";
        try {
            strEncode = URLEncoder.encode(strEncode, "UTF-8");
        } catch (Throwable unused) {
        }
        try {
            String str = "javascript:window.mraidbridge.setIsViewable(" + strEncode + ");";
            if (mraidWebView != null) {
                try {
                    mraidWebView.loadUrl(str);
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
        } catch (Throwable unused2) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77275a(MraidWebView mraidWebView, int i, int i2, int i3, int i4) {
        String str;
        try {
            int i5 = C19229g.m78213f().m78225d().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            if (i5 == 2) {
                str = "landscape";
            } else {
                str = i5 == 1 ? "portrait" : AtomString.ATOM_undefined;
            }
            jSONObject.put(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, str);
            jSONObject.put("locked", "true");
            float fM78337c = AbstractC19247k.m78337c(C19229g.m78213f().m78225d());
            float fM78333b = AbstractC19247k.m78333b(C19229g.m78213f().m78225d());
            HashMap mapM78338d = AbstractC19247k.m78338d(C19229g.m78213f().m78225d());
            int iIntValue = ((Integer) mapM78338d.get("width")).intValue();
            int iIntValue2 = ((Integer) mapM78338d.get("height")).intValue();
            HashMap map = new HashMap();
            map.put("placementType", AtomString.ATOM_EXT_inline);
            map.put("state", "default");
            map.put("viewable", "true");
            map.put("currentAppOrientation", jSONObject);
            float f = i;
            float f2 = i2;
            float f3 = i3;
            float f4 = i4;
            Locale locale = Locale.US;
            AbstractC19214a.m78196a(mraidWebView, String.format(locale, "javascript:window.mraidbridge.setDefaultPosition(%.1f, %.1f, %.1f, %.1f);", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)));
            AbstractC19214a.m78196a(mraidWebView, String.format(locale, "javascript:window.mraidbridge.setCurrentPosition(%.1f, %.1f, %.1f, %.1f);", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Float.valueOf(f4)));
            AbstractC19214a.m78196a(mraidWebView, String.format(locale, "javascript:window.mraidbridge.setScreenSize(%.1f, %.1f);", Float.valueOf(fM78337c), Float.valueOf(fM78333b)));
            AbstractC19214a.m78196a(mraidWebView, String.format(locale, "javascript:window.mraidbridge.setMaxSize(%.1f, %.1f);", Float.valueOf(iIntValue), Float.valueOf(iIntValue2)));
            AbstractC19214a.m78197a(mraidWebView, map);
            AbstractC19214a.m78196a(mraidWebView, "javascript:window.mraidbridge.fireReadyEvent();");
        } catch (Throwable unused) {
        }
    }
}
