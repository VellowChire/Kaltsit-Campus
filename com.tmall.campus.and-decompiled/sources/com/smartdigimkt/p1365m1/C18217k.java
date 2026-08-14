package com.smartdigimkt.p1365m1;

import android.text.TextUtils;
import android.webkit.WebView;
import com.mobile.auth.gatewayauth.Constant;
import com.smartdigimkt.p1383p1.C18448h;
import com.smartdigimkt.p1438y0.AbstractC19214a;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.mraid.MraidBaseWebView;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.HashMap;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.m1.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C18217k extends AbstractC18209c {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC18220n f67644a;

    public C18217k(DialogC18220n dialogC18220n) {
        this.f67644a = dialogC18220n;
    }

    @Override // com.smartdigimkt.p1295b1.InterfaceC17531f
    /* JADX INFO: renamed from: a */
    public final void mo76504a(WebView webView, String str) {
        StringBuilder sb = new StringBuilder("javascript:");
        C18448h c18448hM77417a = C18448h.m77417a();
        sb.append(!TextUtils.isEmpty(c18448hM77417a.f68202a) ? c18448hM77417a.f68202a : C18448h.f68200e);
        webView.evaluateJavascript(sb.toString(), new C18216j());
        DialogC18220n dialogC18220n = this.f67644a;
        dialogC18220n.getClass();
        try {
            int i = C19229g.m78213f().m78225d().getResources().getConfiguration().orientation;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(Constant.PROTOCOL_WEB_VIEW_ORIENTATION, i == 2 ? "landscape" : i == 1 ? "portrait" : AtomString.ATOM_undefined);
            jSONObject.put("locked", "true");
            float fM78337c = AbstractC19247k.m78337c(C19229g.m78213f().m78225d());
            float fM78333b = AbstractC19247k.m78333b(C19229g.m78213f().m78225d());
            HashMap mapM78338d = AbstractC19247k.m78338d(C19229g.m78213f().m78225d());
            int iIntValue = ((Integer) mapM78338d.get("width")).intValue();
            int iIntValue2 = ((Integer) mapM78338d.get("height")).intValue();
            HashMap map = new HashMap();
            map.put("placementType", "Interstitial");
            map.put("state", "expanded");
            map.put("viewable", "true");
            map.put("currentAppOrientation", jSONObject);
            int[] iArr = new int[2];
            dialogC18220n.f67650d.getLocationInWindow(iArr);
            MraidBaseWebView mraidBaseWebView = dialogC18220n.f67650d;
            float f = iArr[0];
            float f2 = iArr[1];
            float width = mraidBaseWebView.getWidth();
            float height = dialogC18220n.f67650d.getHeight();
            Locale locale = Locale.US;
            AbstractC19214a.m78196a(mraidBaseWebView, String.format(locale, "javascript:window.mraidbridge.setDefaultPosition(%.1f, %.1f, %.1f, %.1f);", Float.valueOf(f), Float.valueOf(f2), Float.valueOf(width), Float.valueOf(height)));
            AbstractC19214a.m78196a(dialogC18220n.f67650d, String.format(locale, "javascript:window.mraidbridge.setCurrentPosition(%.1f, %.1f, %.1f, %.1f);", Float.valueOf(iArr[0]), Float.valueOf(iArr[1]), Float.valueOf(r4.getWidth()), Float.valueOf(dialogC18220n.f67650d.getHeight())));
            AbstractC19214a.m78196a(dialogC18220n.f67650d, String.format(locale, "javascript:window.mraidbridge.setScreenSize(%.1f, %.1f);", Float.valueOf(fM78337c), Float.valueOf(fM78333b)));
            AbstractC19214a.m78196a(dialogC18220n.f67650d, String.format(locale, "javascript:window.mraidbridge.setMaxSize(%.1f, %.1f);", Float.valueOf(iIntValue), Float.valueOf(iIntValue2)));
            AbstractC19214a.m78197a(dialogC18220n.f67650d, map);
            AbstractC19214a.m78196a(dialogC18220n.f67650d, "javascript:window.mraidbridge.fireReadyEvent();");
        } catch (Throwable unused) {
        }
    }
}
