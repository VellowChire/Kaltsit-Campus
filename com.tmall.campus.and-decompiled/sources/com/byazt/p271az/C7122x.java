package com.byazt.p271az;

import android.text.TextUtils;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p767xh.C10726dt;
import com.byazt.xlh.InterfaceC10751t;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.az.x */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 315, 1291})
public class C7122x {

    /* JADX INFO: renamed from: a */
    public int f29658a;

    /* JADX INFO: renamed from: dt */
    public String f29659dt;

    /* JADX INFO: renamed from: i */
    public String f29660i;

    /* JADX INFO: renamed from: mj */
    public int f29661mj;

    /* JADX INFO: renamed from: t */
    public int f29662t;

    /* JADX INFO: renamed from: vf */
    public boolean f29663vf;

    /* JADX INFO: renamed from: w */
    public boolean f29664w;

    public C7122x(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("splash_card")) == null) {
            return;
        }
        this.f29664w = true;
        this.f29663vf = jSONObjectOptJSONObject.optBoolean("click_on_close", false);
        this.f29658a = jSONObjectOptJSONObject.optInt("card_stay_count_down", 5);
        this.f29662t = jSONObjectOptJSONObject.optInt("card_click_area", 2);
        this.f29660i = jSONObjectOptJSONObject.optString("card_text", "详情页或第三方应用");
        int iOptInt = jSONObjectOptJSONObject.optInt("splash_card_style_id", 0);
        this.f29661mj = iOptInt;
        if (iOptInt == 1) {
            this.f29659dt = jSONObjectOptJSONObject.optString("card_top_text", "摇一摇或点击了解更多");
        } else {
            this.f29659dt = jSONObjectOptJSONObject.optString("card_top_text", "点击跳转");
        }
    }

    /* JADX INFO: renamed from: vf */
    public void m28989vf(JSONObject jSONObject) {
        try {
            if (this.f29664w) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("click_on_close", this.f29663vf);
                jSONObject2.put("card_stay_count_down", this.f29658a);
                jSONObject2.put("card_click_area", this.f29662t);
                jSONObject2.put("card_text", this.f29660i);
                jSONObject2.put("card_top_text", this.f29659dt);
                jSONObject2.put("splash_card_style_id", this.f29661mj);
                jSONObject.put("splash_card", jSONObject2);
            }
        } catch (JSONException e) {
            C8826qa.m41139vf(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m28985vf(C7088k c7088k) {
        C7122x c7122xM28982l = m28982l(c7088k);
        if (c7122xM28982l != null && !c7088k.m28405tk() && c7088k.m28362qw() != 2 && c7122xM28982l.f29664w && m28978fo(c7088k) < C9390c.m44357a().m52232cj() && m28988z(c7088k)) {
            return c7122xM28982l.f29664w;
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static void m28976a(C7088k c7088k) {
        C7122x c7122xM28982l = m28982l(c7088k);
        if (c7122xM28982l == null || c7088k.m28405tk() || c7088k.m28362qw() == 2 || !c7122xM28982l.f29664w || m28978fo(c7088k) >= C9390c.m44357a().m52232cj()) {
            return;
        }
        C8567dt.m39468t(c7088k, "splash_ad", "if_splash_card");
        if (m28988z(c7088k)) {
            return;
        }
        C8567dt.m39468t(c7088k, "splash_ad", "card_show_fail");
    }

    /* JADX INFO: renamed from: t */
    public static String m28984t(C7088k c7088k) {
        C7122x c7122xM28982l = m28982l(c7088k);
        return (c7122xM28982l == null || TextUtils.isEmpty(c7122xM28982l.f29660i)) ? "详情页或第三方应用" : c7122xM28982l.f29660i;
    }

    /* JADX INFO: renamed from: dt */
    public static String m28977dt(C7088k c7088k) {
        C7122x c7122xM28982l = m28982l(c7088k);
        if (c7122xM28982l == null) {
            return "点击跳转";
        }
        return m28980i(c7088k) == 1 ? TextUtils.isEmpty(c7122xM28982l.f29659dt) ? "摇一摇或点击了解更多" : c7122xM28982l.f29659dt : TextUtils.isEmpty(c7122xM28982l.f29659dt) ? "点击跳转" : c7122xM28982l.f29659dt;
    }

    /* JADX INFO: renamed from: i */
    public static int m28980i(C7088k c7088k) {
        C7122x c7122xM28982l = m28982l(c7088k);
        if (c7122xM28982l == null) {
            return 0;
        }
        return c7122xM28982l.f29661mj;
    }

    /* JADX INFO: renamed from: w */
    public static int m28986w(C7088k c7088k) {
        int i;
        C7122x c7122xM28982l = m28982l(c7088k);
        if (c7122xM28982l != null && (i = c7122xM28982l.f29658a) > 0 && i <= 5) {
            return i;
        }
        return 5;
    }

    /* JADX INFO: renamed from: mj */
    public static boolean m28983mj(C7088k c7088k) {
        C7122x c7122xM28982l = m28982l(c7088k);
        return c7122xM28982l == null || c7122xM28982l.f29662t == 1;
    }

    /* JADX INFO: renamed from: y */
    public static boolean m28987y(C7088k c7088k) {
        C7122x c7122xM28982l = m28982l(c7088k);
        if (c7122xM28982l == null) {
            return true;
        }
        return c7122xM28982l.f29663vf;
    }

    /* JADX INFO: renamed from: l */
    private static C7122x m28982l(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28293lz();
    }

    /* JADX INFO: renamed from: ju */
    private static String m28981ju(C7088k c7088k) {
        if (c7088k == null) {
            return null;
        }
        return c7088k.m28184el();
    }

    /* JADX INFO: renamed from: g */
    public static void m28979g(C7088k c7088k) {
        int i = Calendar.getInstance().get(7);
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(m28981ju(c7088k), "tt_sp");
        int i2 = interfaceC10751tM52709vf.get("splash_card_show_day", -1) == i ? interfaceC10751tM52709vf.get("splash_card_show_count", 0) : 0;
        interfaceC10751tM52709vf.put("splash_card_show_day", i);
        interfaceC10751tM52709vf.put("splash_card_show_count", i2 + 1);
    }

    /* JADX INFO: renamed from: fo */
    public static int m28978fo(C7088k c7088k) {
        int i = Calendar.getInstance().get(7);
        InterfaceC10751t interfaceC10751tM52709vf = C10726dt.m52709vf(m28981ju(c7088k), "tt_sp");
        int i2 = interfaceC10751tM52709vf.get("splash_card_show_day", -1);
        int i3 = interfaceC10751tM52709vf.get("splash_card_show_count", 0);
        if (i2 == i) {
            return i3;
        }
        return 0;
    }

    /* JADX INFO: renamed from: z */
    public static boolean m28988z(C7088k c7088k) {
        if (c7088k == null || c7088k.m28385su() == null || !c7088k.m28385su().m28756i() || c7088k.m28346pv() == null || c7088k.m28346pv().isEmpty() || !c7088k.m28346pv().get(0).m28756i() || TextUtils.isEmpty(c7088k.mo28422v_())) {
            return false;
        }
        if (TextUtils.isEmpty(c7088k.m28340pe())) {
            return (c7088k.mo28284lg() == null || TextUtils.isEmpty(c7088k.mo28284lg().m28041t())) ? false : true;
        }
        return true;
    }
}
