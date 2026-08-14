package com.octopus.p1218ad.internal.p1260c;

import android.text.TextUtils;
import com.octopus.p1218ad.p1219a.C17088d;
import com.octopus.p1218ad.p1219a.C17089e;
import com.octopus.p1218ad.p1219a.C17092h;
import com.octopus.p1218ad.p1232d.p1256b.C17177f;

/* JADX INFO: renamed from: com.octopus.ad.internal.c.q */
/* JADX INFO: compiled from: UrlUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17249q {

    /* JADX INFO: renamed from: a */
    public static String f63780a = "${SECOND_PRICE}";

    /* JADX INFO: renamed from: b */
    public static String f63781b = "${WIN_PRICE}";

    /* JADX INFO: renamed from: c */
    public static String f63782c = "${LOSS_REASON}";

    /* JADX INFO: renamed from: d */
    public static String f63783d = "${WIN_BIDDER}";

    /* JADX INFO: renamed from: e */
    public static String f63784e = "${SLOT_ID}";

    /* JADX INFO: renamed from: f */
    public static String f63785f = "${REQ_ID}";

    /* JADX INFO: renamed from: g */
    public static String f63786g = "${SDK_VERSION}";

    /* JADX INFO: renamed from: h */
    public static String f63787h = "${DEVICE_ID}";

    /* JADX INFO: renamed from: a */
    public static String m75154a(String str, C17092h c17092h, long j, long j2) {
        if (c17092h == null) {
            return str;
        }
        if (j != 0) {
            str = str.replace("__oct_video_start_ts__", String.valueOf(j));
        } else if (!TextUtils.isEmpty(c17092h.m74074a())) {
            str = str.replace("__oct_video_start_ts__", c17092h.m74074a());
        }
        if (j2 == 0) {
            return !TextUtils.isEmpty(c17092h.m74076b()) ? str.replace("__oct_video_end_ts__", c17092h.m74076b()) : str;
        }
        return str.replace("__oct_video_end_ts__", String.valueOf(j2));
    }

    /* JADX INFO: renamed from: a */
    public static String m75153a(String str, C17088d c17088d, C17089e c17089e) {
        String strReplace;
        String strReplace2;
        String strReplace3;
        String strReplace4;
        String strReplace5;
        String strReplace6;
        String strReplace7;
        String strReplace8;
        String strReplace9;
        String strReplace10;
        String strReplace11;
        String strReplace12;
        String strReplace13;
        String strReplace14;
        String strReplace15;
        String strReplace16;
        String strReplace17;
        String strReplace18;
        String strM73984a;
        if (c17088d == null || c17089e == null || str == null || !str.contains("__oct_click_type__")) {
            return str;
        }
        if (c17089e.m73983t() != null) {
            if (c17088d.m73911a() == 2) {
                strM73984a = c17089e.m73983t().m73986b();
            } else if (c17088d.m73911a() == 3) {
                strM73984a = c17089e.m73983t().m73988c();
            } else {
                strM73984a = c17089e.m73983t().m73984a();
            }
            str = str.replace("__oct_click_type__", strM73984a);
        }
        if (!TextUtils.isEmpty(c17088d.m73916b())) {
            strReplace = str.replace("__oct_down_x__", c17088d.m73916b());
        } else {
            strReplace = str.replace("__oct_down_x__", c17089e.m73952d());
        }
        if (!TextUtils.isEmpty(c17088d.m73919c())) {
            strReplace2 = strReplace.replace("__oct_down_y__", c17088d.m73919c());
        } else {
            strReplace2 = strReplace.replace("__oct_down_y__", c17089e.m73954e());
        }
        if (!TextUtils.isEmpty(c17088d.m73922d())) {
            strReplace3 = strReplace2.replace("__oct_down_time__", c17088d.m73922d());
        } else {
            strReplace3 = strReplace2.replace("__oct_down_time__", c17089e.m73956f());
        }
        if (!TextUtils.isEmpty(c17088d.m73925e())) {
            strReplace4 = strReplace3.replace("__oct_up_x__", c17088d.m73925e());
        } else {
            strReplace4 = strReplace3.replace("__oct_up_x__", c17089e.m73944a());
        }
        if (!TextUtils.isEmpty(c17088d.m73927f())) {
            strReplace5 = strReplace4.replace("__oct_up_y__", c17088d.m73927f());
        } else {
            strReplace5 = strReplace4.replace("__oct_up_y__", c17089e.m73948b());
        }
        if (!TextUtils.isEmpty(c17088d.m73929g())) {
            strReplace6 = strReplace5.replace("__oct_up_time__", c17088d.m73929g());
        } else {
            strReplace6 = strReplace5.replace("__oct_up_time__", c17089e.m73950c());
        }
        if (!TextUtils.isEmpty(c17088d.m73934l())) {
            strReplace7 = strReplace6.replace("__oct_x_max_acc__", m75150a(c17088d.m73934l(), c17089e.m73982s()));
        } else {
            strReplace7 = strReplace6.replace("__oct_x_max_acc__", c17089e.m73958g());
        }
        if (!TextUtils.isEmpty(c17088d.m73935m())) {
            strReplace8 = strReplace7.replace("__oct_y_max_acc__", m75150a(c17088d.m73935m(), c17089e.m73982s()));
        } else {
            strReplace8 = strReplace7.replace("__oct_y_max_acc__", c17089e.m73960h());
        }
        if (!TextUtils.isEmpty(c17088d.m73936n())) {
            strReplace9 = strReplace8.replace("__oct_z_max_acc__", m75150a(c17088d.m73936n(), c17089e.m73982s()));
        } else {
            strReplace9 = strReplace8.replace("__oct_z_max_acc__", c17089e.m73962i());
        }
        if (!TextUtils.isEmpty(c17088d.m73937o())) {
            strReplace10 = strReplace9.replace("__oct_shake_acc__", c17088d.m73937o());
        } else {
            strReplace10 = strReplace9.replace("__oct_shake_acc__", c17089e.m73966k());
        }
        if (!TextUtils.isEmpty(c17088d.m73938p())) {
            strReplace11 = strReplace10.replace("__oct_shake_ang__", c17088d.m73938p());
        } else {
            strReplace11 = strReplace10.replace("__oct_shake_ang__", c17089e.m73968l());
        }
        if (!TextUtils.isEmpty(c17088d.m73939q())) {
            strReplace12 = strReplace11.replace("__oct_shake_cnt__", c17088d.m73939q());
        } else {
            strReplace12 = strReplace11.replace("__oct_shake_cnt__", c17089e.m73964j());
        }
        if (!TextUtils.isEmpty(c17088d.m73940r())) {
            strReplace13 = strReplace12.replace("__oct_turn_x__", c17088d.m73940r());
        } else {
            strReplace13 = strReplace12.replace("__oct_turn_x__", c17089e.m73970m());
        }
        if (!TextUtils.isEmpty(c17088d.m73941s())) {
            strReplace14 = strReplace13.replace("__oct_turn_y__", c17088d.m73941s());
        } else {
            strReplace14 = strReplace13.replace("__oct_turn_y__", c17089e.m73972n());
        }
        if (!TextUtils.isEmpty(c17088d.m73942t())) {
            strReplace15 = strReplace14.replace("__oct_turn_z__", c17088d.m73942t());
        } else {
            strReplace15 = strReplace14.replace("__oct_turn_z__", c17089e.m73974o());
        }
        if (!TextUtils.isEmpty(c17088d.m73943u())) {
            strReplace16 = strReplace15.replace("__oct_turn_time__", c17088d.m73943u());
        } else {
            strReplace16 = strReplace15.replace("__oct_turn_time__", c17089e.m73976p());
        }
        if (!TextUtils.isEmpty(c17088d.m73931i())) {
            strReplace17 = strReplace16.replace("__oct_ms_time__", c17088d.m73931i());
        } else {
            strReplace17 = strReplace16.replace("__oct_ms_time__", c17089e.m73980r());
        }
        if (!TextUtils.isEmpty(c17088d.m73930h())) {
            strReplace18 = strReplace17.replace("__oct_s_time__", c17088d.m73930h());
        } else {
            strReplace18 = strReplace17.replace("__oct_s_time__", c17089e.m73978q());
        }
        if (!TextUtils.isEmpty(c17088d.m73932j())) {
            strReplace18 = strReplace18.replace("__oct_container_w__", c17088d.m73932j());
        }
        if (!TextUtils.isEmpty(c17088d.m73933k())) {
            strReplace18 = strReplace18.replace("__oct_container_h__", c17088d.m73933k());
        }
        return !TextUtils.isEmpty(C17233a.f63671p) ? strReplace18.replace("__oct_screen_ppi__", C17233a.f63671p) : strReplace18;
    }

    /* JADX INFO: renamed from: a */
    private static String m75150a(String str, int i) {
        if (i <= 1) {
            return str;
        }
        try {
            return String.valueOf((int) (Double.parseDouble(str) * ((double) i)));
        } catch (Exception e) {
            C17177f.m74450a("OctopusAd", "An Exception Caught", e);
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m75155a(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (!TextUtils.isEmpty(str2)) {
            str = str.replace(f63784e, str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            str = str.replace(f63787h, str3);
        }
        return str.replace(f63786g, "2.6.5.7");
    }

    /* JADX INFO: renamed from: a */
    public static String m75151a(String str, int i, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strReplace = str.replace(f63780a, String.valueOf(i));
        return !TextUtils.isEmpty(str2) ? strReplace.replace(f63784e, str2) : strReplace;
    }

    /* JADX INFO: renamed from: a */
    public static String m75152a(String str, int i, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strReplace = str.replace(f63781b, String.valueOf(i));
        if (!TextUtils.isEmpty(str2)) {
            strReplace = strReplace.replace(f63782c, str2);
        }
        return !TextUtils.isEmpty(str3) ? strReplace.replace(f63783d, str3) : strReplace;
    }
}
