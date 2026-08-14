package com.smartdigimkt.p1437y;

import android.content.Context;
import android.text.TextUtils;
import com.smartdigimkt.p1294b0.AbstractC17522d;
import com.smartdigimkt.p1294b0.C17523e;
import com.smartdigimkt.p1294b0.C17524f;
import com.smartdigimkt.p1294b0.C17525g;
import com.smartdigimkt.p1300c.AbstractC17571i;
import com.smartdigimkt.p1308d0.C17628a;
import com.smartdigimkt.p1308d0.C17629b;
import com.smartdigimkt.p1308d0.C17639l;
import com.smartdigimkt.p1308d0.C17640m;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18079h;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1367m3.C18240c;
import com.smartdigimkt.p1417u3.AbstractC19029h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19251o;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.y.h */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC19213h {
    /* JADX INFO: renamed from: a */
    public static String m78190a(C17525g c17525g, String str, String str2) {
        HashMap map;
        C17524f c17524f;
        if (c17525g == null || (map = c17525g.f65089a) == null || (c17524f = (C17524f) map.get(str)) == null) {
            return str2;
        }
        int i = c17524f.f65087b;
        return i != 2 ? i != 3 ? c17524f.f65086a : Matcher.quoteReplacement(c17524f.f65088c) : "";
    }

    /* JADX INFO: renamed from: b */
    public static boolean m78195b(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("__C_SLD__") || str.contains("__C_DOWN_X__") || str.contains("__RE_C_DOWN_X__") || str.contains("__C_DOWN_Y__") || str.contains("__RE_C_DOWN_Y__") || str.contains("__C_UP_X__") || str.contains("__RE_C_UP_X__") || str.contains("__C_UP_Y__") || str.contains("__RE_C_UP_Y__") || str.contains("__C_DOWN_X_DT__") || str.contains("__RE_C_DOWN_X_DT__") || str.contains("__C_DOWN_Y_DT__") || str.contains("__RE_C_DOWN_Y_DT__") || str.contains("__C_UP_X_DT__") || str.contains("__RE_C_UP_X_DT__") || str.contains("__C_UP_Y_DT__") || str.contains("__RE_C_UP_Y_DT__");
    }

    /* JADX INFO: renamed from: a */
    public static String m78193a(String str, String str2, String str3, LinkedHashMap linkedHashMap) {
        if (str3 == null) {
            str3 = "";
        }
        if (linkedHashMap != null && str.contains(str2)) {
            linkedHashMap.put(str2, str3);
        }
        return str.replaceAll(Pattern.quote(str2), Matcher.quoteReplacement(str3));
    }

    /* JADX INFO: renamed from: a */
    public static String m78191a(String str, C17639l c17639l, long j, AbstractC18074c abstractC18074c, boolean z, LinkedHashMap linkedHashMap) {
        long j2;
        long j3;
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strM78192a = c17639l.f65418g != null ? m78192a(str, c17639l, abstractC18074c, z, linkedHashMap) : str;
        C17640m c17640m = c17639l.f65419h;
        if (c17640m != null) {
            long j4 = c17640m.f65433f;
            if (j4 <= 0) {
                j4 = j;
            }
            strM78192a = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78192a, "{__VIDEO_TIME__}", c17640m.f65428a + "", linkedHashMap), "{__BEGIN_TIME__}", c17640m.f65429b + "", linkedHashMap), "{__END_TIME__}", c17640m.f65430c + "", linkedHashMap), "{__PLAY_FIRST_FRAME__}", AbstractC19212g.m78189a(new StringBuilder(), c17640m.f65431d, ""), linkedHashMap), "{__PLAY_LAST_FRAME__}", AbstractC19212g.m78189a(new StringBuilder(), c17640m.f65432e, ""), linkedHashMap), "{__SCENE__}", AbstractC19212g.m78189a(new StringBuilder(), c17640m.f65436i, ""), linkedHashMap), "{__TYPE__}", AbstractC19212g.m78189a(new StringBuilder(), c17640m.f65437j, ""), linkedHashMap), "{__BEHAVIOR__}", AbstractC19212g.m78189a(new StringBuilder(), c17640m.f65438k, ""), linkedHashMap), "{__STATUS__}", AbstractC19212g.m78189a(new StringBuilder(), c17640m.f65439l, ""), linkedHashMap), "__TS__", (j4 / 1000) + "", linkedHashMap), "__TS_MSEC__", j4 + "", linkedHashMap), "{__PLAY_SEC__}", (c17640m.f65434g / 1000) + "", linkedHashMap), "{__PLAY_MSEC__}", c17640m.f65434g + "", linkedHashMap);
        }
        C17629b c17629b = c17639l.f65420i;
        if (c17629b != null) {
            String str2 = c17629b.f65380a;
            if (str2 == null) {
                str2 = "";
            }
            strM78192a = m78193a(strM78192a, "{__CLICK_ID__}", str2, linkedHashMap);
            int i = c17629b.f65381b;
            if (i > 0) {
                strM78192a = m78193a(strM78192a, "__DP_APP_INSTALL__", String.valueOf(i), linkedHashMap);
            }
        }
        Map map = c17639l.f65427p;
        if (map != null) {
            String strReplaceAll = strM78192a;
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                try {
                    String string = entry.getValue().toString();
                    if (linkedHashMap != null && strReplaceAll.contains(str3)) {
                        linkedHashMap.put(str3, string);
                    }
                    strReplaceAll = strReplaceAll.replaceAll(Pattern.quote(str3), Matcher.quoteReplacement(string));
                } catch (Throwable th) {
                    th.getMessage();
                    th.printStackTrace();
                }
            }
            strM78192a = strReplaceAll;
            j3 = 1000;
            j2 = j;
        } else {
            j2 = j;
            j3 = 1000;
        }
        long j5 = j2 / j3;
        String strM78193a = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78192a, "{__REQ_WIDTH__}", "__REQ_WIDTH__", linkedHashMap), "{__REQ_HEIGHT__}", "__REQ_HEIGHT__", linkedHashMap), "__WIDTH__", AbstractC19212g.m78189a(new StringBuilder(), c17639l.f65416e, ""), linkedHashMap), "__HEIGHT__", AbstractC19212g.m78189a(new StringBuilder(), c17639l.f65417f, ""), linkedHashMap), "{__PLAY_SEC__}", "0", linkedHashMap), "__S_SCREEN_X__", AbstractC19212g.m78189a(new StringBuilder(), c17639l.f65423l, ""), linkedHashMap), "__S_SCREEN_Y__", AbstractC19212g.m78189a(new StringBuilder(), c17639l.f65424m, ""), linkedHashMap);
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (contextM78225d != null) {
            strM78193a = m78193a(m78193a(m78193a(m78193a(strM78193a, "__WIDTH_DT__", AbstractC19211f.m78188a(contextM78225d, c17639l.f65416e, new StringBuilder(), ""), linkedHashMap), "__HEIGHT_DT__", AbstractC19211f.m78188a(contextM78225d, c17639l.f65417f, new StringBuilder(), ""), linkedHashMap), "__S_SCREEN_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17639l.f65423l, new StringBuilder(), ""), linkedHashMap), "__S_SCREEN_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17639l.f65424m, new StringBuilder(), ""), linkedHashMap);
        }
        if (c17639l.f65418g == null) {
            strM78193a = m78193a(m78193a(m78193a(m78193a(strM78193a, "__TS__", j5 + "", linkedHashMap), "__TS_MSEC__", j2 + "", linkedHashMap), "__END_TS__", j5 + "", linkedHashMap), "__END_TS_MSEC__", j2 + "", linkedHashMap);
        }
        long jCurrentTimeMillis = c17639l.f65426o;
        if (jCurrentTimeMillis == 0) {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 < 500) {
            jCurrentTimeMillis2 = new Random().nextInt(500) + 500;
        }
        String strM78193a2 = m78193a(strM78193a, "__SHOW_T__", jCurrentTimeMillis2 + "", linkedHashMap);
        int i2 = c17639l.f65425n;
        return m78193a(m78193a(strM78193a2, "__M_SHOW_RATIO__", (i2 <= 0 || i2 > 100) ? "__M_SHOW_RATIO__" : AbstractC19212g.m78189a(new StringBuilder(), c17639l.f65425n, ""), linkedHashMap), "__DENSITY__", AbstractC19244h.m78295q(C19229g.m78213f().m78225d()), linkedHashMap).replaceAll("\\{", "").replaceAll("\\}", "");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x06a2  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x06cb  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x06eb  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x070f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x072d  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x07a1  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x07c4  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0851  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x087f  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x090b  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0950  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0961  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x096d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0970  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x09c3  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x09c6  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x09cc  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x09cf  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m78192a(String str, C17639l c17639l, AbstractC18074c abstractC18074c, boolean z, LinkedHashMap linkedHashMap) {
        String strEncode;
        String strEncode2;
        String str2;
        String str3;
        String str4;
        String strM78189a;
        String strM78189a2;
        String str5;
        String strM78193a;
        String strM78190a;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        C17525g c17525g;
        String strM78190a2;
        String strM78189a3;
        String strM78189a4;
        String strM78190a3;
        String strM78193a2;
        C17628a c17628a;
        String str14;
        String strReplaceAll;
        long j;
        long j2;
        String strM78193a3;
        int i;
        String strM78193a4;
        String str15;
        String strM78190a4;
        String strM78190a5;
        String strM78190a6;
        String strM78193a5;
        String str16;
        String str17;
        String strM78193a6;
        C17639l c17639l2;
        String str18;
        String str19;
        C17628a c17628a2 = c17639l.f65418g;
        int i2 = c17639l.f65416e;
        int i3 = c17639l.f65417f;
        Context contextM78225d = C19229g.m78213f().m78225d();
        String str20 = abstractC18074c instanceof C18073b ? ((C18073b) abstractC18074c).f67010o0 : "";
        String str21 = C17523e.f65079g;
        HashMap map = AbstractC17522d.f65078a.f65084e;
        C17525g c17525g2 = map != null ? (C17525g) map.get(str20) : null;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("down_x", c17628a2.f65364e);
            jSONObject.put("down_y", c17628a2.f65365f);
            jSONObject.put("up_x", c17628a2.f65366g);
            jSONObject.put("up_y", c17628a2.f65367h);
        } catch (JSONException unused) {
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            float f = i2;
            jSONObject2.put("down_x", (int) ((c17628a2.f65364e / f) * 1000.0f));
            float f2 = i3;
            jSONObject2.put("down_y", (int) ((c17628a2.f65365f / f2) * 1000.0f));
            jSONObject2.put("up_x", (int) ((c17628a2.f65366g / f) * 1000.0f));
            jSONObject2.put("up_y", (int) ((c17628a2.f65367h / f2) * 1000.0f));
        } catch (Throwable unused2) {
        }
        try {
            strEncode = URLEncoder.encode(jSONObject.toString(), SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th) {
            th.printStackTrace();
            strEncode = "{}";
        }
        String str22 = strEncode;
        try {
            strEncode2 = URLEncoder.encode(jSONObject2.toString(), SymbolExpUtil.CHARSET_UTF8);
        } catch (Throwable th2) {
            th2.printStackTrace();
            strEncode2 = "{}";
        }
        m78194a(str);
        m78195b(str);
        String strM78189a5 = AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65378s, "");
        String strM78193a7 = m78193a(str, "__SLD__", strM78189a5, linkedHashMap);
        String strM78189a6 = AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65378s, "");
        String strM78193a8 = m78193a(strM78193a7, "__C_SLD__", strM78189a6, linkedHashMap);
        int i4 = c17628a2.f65378s;
        if (i4 == 0) {
            str2 = "1";
        } else if (i4 == 2) {
            str2 = "2";
        } else if (i4 == 1) {
            str2 = "3";
        } else if (i4 == 5) {
            str2 = "5";
        } else {
            str2 = "0";
        }
        String strM78193a9 = m78193a(strM78193a8, "__SLD_OPPO__", str2, linkedHashMap);
        int i5 = c17628a2.f65379t;
        if (c17628a2.f65378s != 0) {
            str3 = "";
        } else if (i5 == 1 || i5 == 6 || i5 == 24 || i5 == 25 || i5 == 36 || i5 == 40 || i5 == 41) {
            str3 = "BUTTON";
        } else if (i5 != 2 && i5 != 3 && i5 != 4 && i5 != 11 && i5 != 13 && i5 != 14 && i5 != 21 && i5 != 23) {
            str3 = "OTHER";
        } else if (abstractC18074c != null && !TextUtils.isEmpty(abstractC18074c.f66777i)) {
            str3 = "VIDEO";
        } else {
            str3 = "PICTURE";
        }
        if (!TextUtils.isEmpty(strM78193a9) && !TextUtils.isEmpty(str3)) {
            strM78193a9 = m78193a(strM78193a9, "__C_AREA__", str3, linkedHashMap);
        }
        int i6 = c17628a2.f65368i ? 1 : 2;
        boolean z2 = c17628a2.f65360a > 0 || c17628a2.f65361b > 0 || c17628a2.f65362c > 0 || c17628a2.f65363d > 0;
        int i7 = c17628a2.f65378s;
        if ((i7 != 0 && i7 != 1) || !z2) {
            String strM78190a7 = m78190a(c17525g2, "__DOWN_X__", "-999");
            String strM78190a8 = m78190a(c17525g2, "__DOWN_Y__", "-999");
            strM78190a = m78190a(c17525g2, "__UP_X__", "-999");
            strM78189a2 = m78190a(c17525g2, "__UP_Y__", "-999");
            str4 = strM78189a6;
            str5 = strM78190a7;
            String strM78193a10 = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a9, "__DOWN_X__", strM78190a7, linkedHashMap), "__DOWN_Y__", strM78190a8, linkedHashMap), "__UP_X__", strM78190a, linkedHashMap), "__UP_Y__", strM78189a2, linkedHashMap), "__RE_DOWN_X__", m78190a(c17525g2, "__RE_DOWN_X__", "-999"), linkedHashMap), "__RE_DOWN_Y__", m78190a(c17525g2, "__RE_DOWN_Y__", "-999"), linkedHashMap), "__RE_UP_X__", m78190a(c17525g2, "__RE_UP_X__", "-999"), linkedHashMap), "__RE_UP_Y__", m78190a(c17525g2, "__RE_UP_Y__", "-999"), linkedHashMap);
            try {
                String strEncode3 = URLEncoder.encode("{}", SymbolExpUtil.CHARSET_UTF8);
                strM78193a10 = m78193a(m78193a(strM78193a10, "{ABSOLUTE_COORD}", strEncode3, linkedHashMap), "{RELATIVE_COORD}", strEncode3, linkedHashMap);
            } catch (Throwable unused3) {
            }
            strM78193a = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a10, "__DOWN_X_DT__", m78190a(c17525g2, "__DOWN_X_DT__", "-999"), linkedHashMap), "__DOWN_Y_DT__", m78190a(c17525g2, "__DOWN_Y_DT__", "-999"), linkedHashMap), "__UP_X_DT__", m78190a(c17525g2, "__UP_X_DT__", "-999"), linkedHashMap), "__UP_Y_DT__", m78190a(c17525g2, "__UP_Y_DT__", "-999"), linkedHashMap), "__RE_DOWN_X_DT__", m78190a(c17525g2, "__RE_DOWN_X_DT__", "-999"), linkedHashMap), "__RE_DOWN_Y_DT__", m78190a(c17525g2, "__RE_DOWN_Y_DT__", "-999"), linkedHashMap), "__RE_UP_X_DT__", m78190a(c17525g2, "__RE_UP_X_DT__", "-999"), linkedHashMap), "__RE_UP_Y_DT__", m78190a(c17525g2, "__RE_UP_Y_DT__", "-999"), linkedHashMap);
            strM78189a = strM78190a8;
        } else {
            str4 = strM78189a6;
            String strM78189a7 = AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65360a, "");
            strM78189a = AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65361b, "");
            String strM78189a8 = AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65362c, "");
            strM78189a2 = AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65363d, "");
            str5 = strM78189a7;
            strM78193a = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a9, "__DOWN_X__", strM78189a7, linkedHashMap), "__DOWN_Y__", strM78189a, linkedHashMap), "__UP_X__", strM78189a8, linkedHashMap), "__UP_Y__", strM78189a2, linkedHashMap), "__RE_DOWN_X__", AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65364e, ""), linkedHashMap), "__RE_DOWN_Y__", AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65365f, ""), linkedHashMap), "__RE_UP_X__", AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65366g, ""), linkedHashMap), "__RE_UP_Y__", AbstractC19212g.m78189a(new StringBuilder(), c17628a2.f65367h, ""), linkedHashMap), "{ABSOLUTE_COORD}", str22, linkedHashMap), "{RELATIVE_COORD}", strEncode2, linkedHashMap);
            if (contextM78225d != null) {
                strM78193a = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a, "__DOWN_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a2.f65360a, new StringBuilder(), ""), linkedHashMap), "__DOWN_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a2.f65361b, new StringBuilder(), ""), linkedHashMap), "__UP_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a2.f65362c, new StringBuilder(), ""), linkedHashMap), "__UP_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a2.f65363d, new StringBuilder(), ""), linkedHashMap), "__RE_DOWN_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a2.f65364e, new StringBuilder(), ""), linkedHashMap), "__RE_DOWN_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a2.f65365f, new StringBuilder(), ""), linkedHashMap), "__RE_UP_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a2.f65366g, new StringBuilder(), ""), linkedHashMap), "__RE_UP_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a2.f65367h, new StringBuilder(), ""), linkedHashMap);
            }
            strM78190a = strM78189a8;
        }
        String str23 = str5;
        int i8 = c17628a2.f65378s;
        String str24 = strM78189a2;
        String str25 = strM78190a;
        String str26 = strM78189a;
        int i9 = i6;
        String str27 = "";
        C17628a c17628a3 = c17628a2;
        if (i8 == 2) {
            str6 = "__C_UP_X_DT__";
            str7 = "__C_DOWN_Y_DT__";
            str8 = "__RE_C_UP_X_DT__";
            C17525g c17525g3 = c17525g2;
            str9 = "__C_UP_Y_DT__";
            str10 = "-999";
            str11 = "__RE_C_UP_Y_DT__";
            str12 = "__RE_C_DOWN_Y_DT__";
            str13 = "__RE_C_DOWN_X_DT__";
            c17525g = c17525g3;
        } else {
            if (i8 != 5) {
                if (!z2) {
                    strM78190a3 = m78190a(c17525g2, "__C_DOWN_X__", "-999");
                    strM78189a3 = m78190a(c17525g2, "__C_DOWN_Y__", "-999");
                    strM78190a2 = m78190a(c17525g2, "__C_UP_X__", "-999");
                    strM78189a4 = m78190a(c17525g2, "__C_UP_Y__", "-999");
                    strM78193a2 = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a, "__C_DOWN_X__", strM78190a3, linkedHashMap), "__C_DOWN_Y__", strM78189a3, linkedHashMap), "__C_UP_X__", strM78190a2, linkedHashMap), "__C_UP_Y__", strM78189a4, linkedHashMap), "__RE_C_DOWN_X__", m78190a(c17525g2, "__RE_C_DOWN_X__", "-999"), linkedHashMap), "__RE_C_DOWN_Y__", m78190a(c17525g2, "__RE_C_DOWN_Y__", "-999"), linkedHashMap), "__RE_C_UP_X__", m78190a(c17525g2, "__RE_C_UP_X__", "-999"), linkedHashMap), "__RE_C_UP_Y__", m78190a(c17525g2, "__RE_C_UP_Y__", "-999"), linkedHashMap), "__C_DOWN_X_DT__", m78190a(c17525g2, "__C_DOWN_X_DT__", "-999"), linkedHashMap), "__C_DOWN_Y_DT__", m78190a(c17525g2, "__C_DOWN_Y_DT__", "-999"), linkedHashMap), "__C_UP_X_DT__", m78190a(c17525g2, "__C_UP_X_DT__", "-999"), linkedHashMap), "__C_UP_Y_DT__", m78190a(c17525g2, "__C_UP_Y_DT__", "-999"), linkedHashMap), "__RE_C_DOWN_X_DT__", m78190a(c17525g2, "__RE_C_DOWN_X_DT__", "-999"), linkedHashMap), "__RE_C_DOWN_Y_DT__", m78190a(c17525g2, "__RE_C_DOWN_Y_DT__", "-999"), linkedHashMap), "__RE_C_UP_X_DT__", m78190a(c17525g2, "__RE_C_UP_X_DT__", "-999"), linkedHashMap), "__RE_C_UP_Y_DT__", m78190a(c17525g2, "__RE_C_UP_Y_DT__", "-999"), linkedHashMap);
                    str10 = "-999";
                    c17525g = c17525g2;
                } else {
                    C17525g c17525g4 = c17525g2;
                    str10 = "-999";
                    String strM78189a9 = AbstractC19212g.m78189a(new StringBuilder(), c17628a3.f65360a, str27);
                    strM78189a3 = AbstractC19212g.m78189a(new StringBuilder(), c17628a3.f65361b, str27);
                    String strM78189a10 = AbstractC19212g.m78189a(new StringBuilder(), c17628a3.f65362c, str27);
                    strM78189a4 = AbstractC19212g.m78189a(new StringBuilder(), c17628a3.f65363d, str27);
                    strM78193a2 = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a, "__C_DOWN_X__", strM78189a9, linkedHashMap), "__C_DOWN_Y__", strM78189a3, linkedHashMap), "__C_UP_X__", strM78189a10, linkedHashMap), "__C_UP_Y__", strM78189a4, linkedHashMap), "__RE_C_DOWN_X__", AbstractC19212g.m78189a(new StringBuilder(), c17628a3.f65364e, str27), linkedHashMap), "__RE_C_DOWN_Y__", AbstractC19212g.m78189a(new StringBuilder(), c17628a3.f65365f, str27), linkedHashMap), "__RE_C_UP_X__", AbstractC19212g.m78189a(new StringBuilder(), c17628a3.f65366g, str27), linkedHashMap), "__RE_C_UP_Y__", AbstractC19212g.m78189a(new StringBuilder(), c17628a3.f65367h, str27), linkedHashMap);
                    if (contextM78225d != null) {
                        strM78193a2 = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a2, "__C_DOWN_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a3.f65360a, new StringBuilder(), str27), linkedHashMap), "__C_DOWN_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a3.f65361b, new StringBuilder(), str27), linkedHashMap), "__C_UP_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a3.f65362c, new StringBuilder(), str27), linkedHashMap), "__C_UP_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a3.f65363d, new StringBuilder(), str27), linkedHashMap), "__RE_C_DOWN_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a3.f65364e, new StringBuilder(), str27), linkedHashMap), "__RE_C_DOWN_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a3.f65365f, new StringBuilder(), str27), linkedHashMap), "__RE_C_UP_X_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a3.f65366g, new StringBuilder(), str27), linkedHashMap), "__RE_C_UP_Y_DT__", AbstractC19211f.m78188a(contextM78225d, c17628a3.f65367h, new StringBuilder(), str27), linkedHashMap);
                    }
                    str27 = str27;
                    c17628a3 = c17628a3;
                    strM78190a2 = strM78189a10;
                    strM78190a3 = strM78189a9;
                    c17525g = c17525g4;
                }
                String strM78193a11 = m78193a(strM78193a2, "{__DPLINK_TYPE__}", String.valueOf(i9), linkedHashMap);
                String strM76523a = AbstractC17571i.m76523a(new StringBuilder(), AbstractC19251o.f71020g, "_ptype");
                c17628a = c17628a3;
                if (c17628a.f65368i) {
                    str14 = str27;
                } else {
                    str14 = str27;
                    strM78193a11 = strM78193a11.replaceAll("&" + strM76523a + "=\\{" + strM76523a + "\\}", str14);
                }
                if (c17628a.f65369j != -1) {
                    strReplaceAll = strM78193a11.replaceAll("&" + strM76523a + "=\\{" + strM76523a + "\\}", str14);
                } else {
                    strReplaceAll = strM78193a11.replaceAll("\\{" + strM76523a + "\\}", String.valueOf(c17628a.f65369j));
                }
                String strReplaceAll2 = strReplaceAll.replaceAll("\\{opdptype\\}", !c17628a.f65368i ? "1" : "0");
                j = c17628a.f65370k;
                j2 = c17628a.f65371l;
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (j <= 0) {
                    j = jCurrentTimeMillis;
                }
                if (j2 <= 0) {
                    j2 = jCurrentTimeMillis;
                }
                String strValueOf = String.valueOf(j);
                String strValueOf2 = String.valueOf(j2);
                StringBuilder sb = new StringBuilder();
                String str28 = strM78190a3;
                sb.append(j / 1000);
                sb.append(str14);
                strM78193a3 = m78193a(m78193a(strReplaceAll2, "__TS__", sb.toString(), linkedHashMap), "__TS_MSEC__", j + str14, linkedHashMap);
                i = c17628a.f65378s;
                if (i == 2 && i != 5) {
                    strM78193a4 = m78193a(m78193a(strM78193a3, "__END_TS__", (j2 / 1000) + str14, linkedHashMap), "__END_TS_MSEC__", j2 + str14, linkedHashMap);
                } else {
                    strM78193a4 = m78193a(m78193a(strM78193a3, "__END_TS__", m78190a(c17525g, "__END_TS__", "__END_TS__"), linkedHashMap), "__END_TS_MSEC__", m78190a(c17525g, "__END_TS_MSEC__", "__END_TS_MSEC__"), linkedHashMap);
                }
                if (c17628a.f65378s != 2) {
                    float[] fArr = c17628a.f65372m;
                    if (fArr == null || fArr.length != 3) {
                        str15 = str10;
                    } else if (fArr[0] > 0.0f || fArr[1] > 0.0f || fArr[2] > 0.0f) {
                        strM78190a4 = AbstractC19212g.m78189a(new StringBuilder(), (int) (fArr[0] * 100.0f), str14);
                        strM78190a5 = AbstractC19212g.m78189a(new StringBuilder(), (int) (fArr[1] * 100.0f), str14);
                        String strM78189a11 = AbstractC19212g.m78189a(new StringBuilder(), (int) (fArr[2] * 100.0f), str14);
                        strM78193a5 = m78193a(m78193a(m78193a(strM78193a4, "__M_X_ACC__", strM78190a4, linkedHashMap), "__M_Y_ACC__", strM78190a5, linkedHashMap), "__M_Z_ACC__", strM78189a11, linkedHashMap);
                        strM78190a6 = strM78189a11;
                        str15 = str10;
                    } else {
                        str15 = str10;
                    }
                    strM78190a4 = m78190a(c17525g, "__M_X_ACC__", str15);
                    strM78190a5 = m78190a(c17525g, "__M_Y_ACC__", str15);
                    strM78190a6 = m78190a(c17525g, "__M_Z_ACC__", str15);
                    strM78193a5 = m78193a(m78193a(m78193a(strM78193a4, "__M_X_ACC__", strM78190a4, linkedHashMap), "__M_Y_ACC__", strM78190a5, linkedHashMap), "__M_Z_ACC__", strM78190a6, linkedHashMap);
                } else {
                    str15 = str10;
                    strM78190a4 = m78190a(c17525g, "__M_X_ACC__", "__M_X_ACC__");
                    strM78190a5 = m78190a(c17525g, "__M_Y_ACC__", "__M_Y_ACC__");
                    strM78190a6 = m78190a(c17525g, "__M_Z_ACC__", "__M_Z_ACC__");
                    strM78193a5 = m78193a(m78193a(m78193a(strM78193a4, "__M_X_ACC__", strM78190a4, linkedHashMap), "__M_Y_ACC__", strM78190a5, linkedHashMap), "__M_Z_ACC__", strM78190a6, linkedHashMap);
                }
                if (c17628a.f65378s != 5) {
                    str16 = strM78190a4;
                    str17 = strM78190a5;
                    if (c17628a.f65376q > 0) {
                        String strM78193a12 = m78193a(m78193a(m78193a(m78193a(strM78193a5, "__TURN_X__", String.valueOf(c17628a.f65373n), linkedHashMap), "__TURN_Y__", String.valueOf(c17628a.f65374o), linkedHashMap), "__TURN_Z__", String.valueOf(c17628a.f65375p), linkedHashMap), "__TURN_T__", String.valueOf(c17628a.f65376q), linkedHashMap);
                        long j3 = c17628a.f65377r;
                        strM78193a6 = m78193a(strM78193a12, "__TURN_T_5__", j3 >= 0 ? String.valueOf(j3) : m78190a(c17525g, "__TURN_T_5__", str15), linkedHashMap);
                    } else {
                        strM78193a6 = m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a5, "__TURN_X__", m78190a(c17525g, "__TURN_X__", str15), linkedHashMap), "__TURN_Y__", m78190a(c17525g, "__TURN_Y__", str15), linkedHashMap), "__TURN_Z__", m78190a(c17525g, "__TURN_Z__", str15), linkedHashMap), "__TURN_T__", m78190a(c17525g, "__TURN_T__", str15), linkedHashMap), "__TURN_T_5__", m78190a(c17525g, "__TURN_T_5__", str15), linkedHashMap);
                    }
                } else {
                    str16 = strM78190a4;
                    str17 = strM78190a5;
                    strM78193a6 = m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a5, "__TURN_X__", m78190a(c17525g, "__TURN_X__", "__TURN_X__"), linkedHashMap), "__TURN_Y__", m78190a(c17525g, "__TURN_Y__", "__TURN_Y__"), linkedHashMap), "__TURN_Z__", m78190a(c17525g, "__TURN_Z__", "__TURN_Z__"), linkedHashMap), "__TURN_T__", m78190a(c17525g, "__TURN_T__", "__TURN_T__"), linkedHashMap), "__TURN_T_5__", m78190a(c17525g, "__TURN_T_5__", "__TURN_T_5__"), linkedHashMap);
                }
                if (abstractC18074c == null) {
                    str18 = abstractC18074c.f66765a;
                    if (abstractC18074c instanceof AbstractC18079h) {
                        str19 = ((AbstractC18079h) abstractC18074c).f67010o0;
                        c17639l2 = c17639l;
                    } else {
                        c17639l2 = c17639l;
                        str19 = str14;
                    }
                } else {
                    c17639l2 = c17639l;
                    str18 = str14;
                    str19 = str18;
                }
                String str29 = c17639l2.f65413b;
                String str30 = c17639l2.f65414c;
                C18016a c18016a = c17639l2.f65412a;
                boolean z3 = c17525g == null;
                C18240c c18240c = new C18240c(null, String.valueOf(66));
                c18240c.f67763a = "1004731";
                c18240c.f67764b = str29;
                c18240c.f67765c = str30;
                c18240c.m77297a(c18016a);
                c18240c.f67774l = str19;
                c18240c.f67775m = str18;
                c18240c.f67776n = str4;
                c18240c.f67777o = str28;
                c18240c.f67778p = strM78189a3;
                c18240c.f67779q = strM78190a2;
                c18240c.f67780r = strM78189a4;
                c18240c.f67781s = strValueOf;
                c18240c.f67782t = strValueOf2;
                c18240c.f67783u = str;
                c18240c.f67784v = String.valueOf(2);
                c18240c.f67785w = strM78189a5;
                c18240c.f67786x = str23;
                c18240c.f67787y = str26;
                c18240c.f67788z = str25;
                c18240c.f67743A = str24;
                c18240c.f67744B = !z3 ? "2" : "1";
                c18240c.f67745C = !z ? "1" : "2";
                c18240c.f67746D = str16;
                c18240c.f67747E = str17;
                c18240c.f67748F = strM78190a6;
                AbstractC19029h.m77931a(c18240c);
                return strM78193a6;
            }
            str6 = "__C_UP_X_DT__";
            str7 = "__C_DOWN_Y_DT__";
            str13 = "__RE_C_DOWN_X_DT__";
            str8 = "__RE_C_UP_X_DT__";
            c17525g = c17525g2;
            str9 = "__C_UP_Y_DT__";
            str12 = "__RE_C_DOWN_Y_DT__";
            str11 = "__RE_C_UP_Y_DT__";
            str10 = "-999";
        }
        String strM78190a9 = m78190a(c17525g, "__C_DOWN_X__", "__C_DOWN_X__");
        String str31 = str9;
        String strM78190a10 = m78190a(c17525g, "__C_DOWN_Y__", "__C_DOWN_Y__");
        String str32 = str6;
        strM78190a2 = m78190a(c17525g, "__C_UP_X__", "__C_UP_X__");
        String str33 = str7;
        String strM78190a11 = m78190a(c17525g, "__C_UP_Y__", "__C_UP_Y__");
        String str34 = str13;
        String strM78193a13 = m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(m78193a(strM78193a, "__C_DOWN_X__", strM78190a9, linkedHashMap), "__C_DOWN_Y__", strM78190a10, linkedHashMap), "__C_UP_X__", strM78190a2, linkedHashMap), "__C_UP_Y__", strM78190a11, linkedHashMap), "__RE_C_DOWN_X__", m78190a(c17525g, "__RE_C_DOWN_X__", "__RE_C_DOWN_X__"), linkedHashMap), "__RE_C_DOWN_Y__", m78190a(c17525g, "__RE_C_DOWN_Y__", "__RE_C_DOWN_Y__"), linkedHashMap), "__RE_C_UP_X__", m78190a(c17525g, "__RE_C_UP_X__", "__RE_C_UP_X__"), linkedHashMap), "__RE_C_UP_Y__", m78190a(c17525g, "__RE_C_UP_Y__", "__RE_C_UP_Y__"), linkedHashMap), "__C_DOWN_X_DT__", m78190a(c17525g, "__C_DOWN_X_DT__", "__C_DOWN_X_DT__"), linkedHashMap), str33, m78190a(c17525g, str33, str33), linkedHashMap), str32, m78190a(c17525g, str32, str32), linkedHashMap), str31, m78190a(c17525g, str31, str31), linkedHashMap), str34, m78190a(c17525g, str34, str34), linkedHashMap);
        String str35 = str12;
        String strM78193a14 = m78193a(strM78193a13, str35, m78190a(c17525g, str35, str35), linkedHashMap);
        String str36 = str8;
        String strM78193a15 = m78193a(strM78193a14, str36, m78190a(c17525g, str36, str36), linkedHashMap);
        String str37 = str11;
        strM78193a2 = m78193a(strM78193a15, str37, m78190a(c17525g, str37, str37), linkedHashMap);
        strM78189a4 = strM78190a11;
        strM78190a3 = strM78190a9;
        strM78189a3 = strM78190a10;
        String strM78193a112 = m78193a(strM78193a2, "{__DPLINK_TYPE__}", String.valueOf(i9), linkedHashMap);
        String strM76523a2 = AbstractC17571i.m76523a(new StringBuilder(), AbstractC19251o.f71020g, "_ptype");
        c17628a = c17628a3;
        if (c17628a.f65368i) {
        }
        if (c17628a.f65369j != -1) {
        }
        String strReplaceAll22 = strReplaceAll.replaceAll("\\{opdptype\\}", !c17628a.f65368i ? "1" : "0");
        j = c17628a.f65370k;
        j2 = c17628a.f65371l;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (j <= 0) {
        }
        if (j2 <= 0) {
        }
        String strValueOf3 = String.valueOf(j);
        String strValueOf22 = String.valueOf(j2);
        StringBuilder sb2 = new StringBuilder();
        String str282 = strM78190a3;
        sb2.append(j / 1000);
        sb2.append(str14);
        strM78193a3 = m78193a(m78193a(strReplaceAll22, "__TS__", sb2.toString(), linkedHashMap), "__TS_MSEC__", j + str14, linkedHashMap);
        i = c17628a.f65378s;
        if (i == 2) {
            strM78193a4 = m78193a(m78193a(strM78193a3, "__END_TS__", m78190a(c17525g, "__END_TS__", "__END_TS__"), linkedHashMap), "__END_TS_MSEC__", m78190a(c17525g, "__END_TS_MSEC__", "__END_TS_MSEC__"), linkedHashMap);
        }
        if (c17628a.f65378s != 2) {
        }
        if (c17628a.f65378s != 5) {
        }
        if (abstractC18074c == null) {
        }
        String str292 = c17639l2.f65413b;
        String str302 = c17639l2.f65414c;
        C18016a c18016a2 = c17639l2.f65412a;
        if (c17525g == null) {
        }
        C18240c c18240c2 = new C18240c(null, String.valueOf(66));
        c18240c2.f67763a = "1004731";
        c18240c2.f67764b = str292;
        c18240c2.f67765c = str302;
        c18240c2.m77297a(c18016a2);
        c18240c2.f67774l = str19;
        c18240c2.f67775m = str18;
        c18240c2.f67776n = str4;
        c18240c2.f67777o = str282;
        c18240c2.f67778p = strM78189a3;
        c18240c2.f67779q = strM78190a2;
        c18240c2.f67780r = strM78189a4;
        c18240c2.f67781s = strValueOf3;
        c18240c2.f67782t = strValueOf22;
        c18240c2.f67783u = str;
        c18240c2.f67784v = String.valueOf(2);
        c18240c2.f67785w = strM78189a5;
        c18240c2.f67786x = str23;
        c18240c2.f67787y = str26;
        c18240c2.f67788z = str25;
        c18240c2.f67743A = str24;
        c18240c2.f67744B = !z3 ? "2" : "1";
        c18240c2.f67745C = !z ? "1" : "2";
        c18240c2.f67746D = str16;
        c18240c2.f67747E = str17;
        c18240c2.f67748F = strM78190a6;
        AbstractC19029h.m77931a(c18240c2);
        return strM78193a6;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m78194a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("__SLD__") || str.contains("__DOWN_X__") || str.contains("__RE_DOWN_X__") || str.contains("__DOWN_Y__") || str.contains("__RE_DOWN_Y__") || str.contains("__UP_X__") || str.contains("__RE_UP_X__") || str.contains("__UP_Y__") || str.contains("__RE_UP_Y__") || str.contains("__DOWN_X_DT__") || str.contains("__RE_DOWN_X_DT__") || str.contains("__DOWN_Y_DT__") || str.contains("__RE_DOWN_Y_DT__") || str.contains("__UP_X_DT__") || str.contains("__RE_UP_X_DT__") || str.contains("__UP_Y_DT__") || str.contains("__RE_UP_Y_DT__");
    }
}
