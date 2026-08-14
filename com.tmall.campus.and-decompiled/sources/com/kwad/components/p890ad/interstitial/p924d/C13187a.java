package com.kwad.components.p890ad.interstitial.p924d;

import android.content.Context;
import android.text.TextUtils;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.p1125a.C15131a;
import com.kwad.sdk.utils.C15554ai;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.d.a */
/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class C13187a extends C15131a {

    /* JADX INFO: renamed from: kc */
    private static SimpleDateFormat f55938kc = new SimpleDateFormat(oOO000o.OooO00o);

    /* JADX INFO: renamed from: mC */
    public long f55939mC = -1;

    /* JADX INFO: renamed from: mD */
    public int f55940mD = 0;

    /* JADX INFO: renamed from: L */
    public static void m60233L(Context context) {
        String strM70877Vn = C15554ai.m70877Vn();
        C13187a c13187a = new C13187a();
        if (TextUtils.isEmpty(strM70877Vn)) {
            c13187a.f55940mD = 1;
            c13187a.f55939mC = System.currentTimeMillis();
            C15554ai.m70909an(context, c13187a.toJson().toString());
            return;
        }
        try {
            c13187a.parseJson(new JSONObject(strM70877Vn));
            if (m60234b(c13187a.f55939mC, System.currentTimeMillis())) {
                c13187a.f55940mD++;
            } else {
                c13187a.f55940mD = 1;
                c13187a.f55939mC = System.currentTimeMillis();
            }
            C15554ai.m70909an(context, c13187a.toJson().toString());
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    /* JADX INFO: renamed from: dX */
    public static int m60235dX() {
        String strM70877Vn = C15554ai.m70877Vn();
        if (TextUtils.isEmpty(strM70877Vn)) {
            return 0;
        }
        C13187a c13187a = new C13187a();
        try {
            c13187a.parseJson(new JSONObject(strM70877Vn));
            if (m60234b(c13187a.f55939mC, System.currentTimeMillis())) {
                return c13187a.f55940mD;
            }
            return 0;
        } catch (Exception e) {
            C14994c.printStackTrace(e);
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    private static boolean m60234b(long j, long j2) {
        if (j > 0 && j2 > 0) {
            try {
                return f55938kc.format(new Date(j)).equals(f55938kc.format(new Date(j2)));
            } catch (Exception e) {
                C14994c.printStackTrace(e);
            }
        }
        return false;
    }
}
