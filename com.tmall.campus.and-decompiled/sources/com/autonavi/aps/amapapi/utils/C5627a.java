package com.autonavi.aps.amapapi.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.amap.api.col.p0933l.C3946fh;
import com.amap.api.col.p0933l.C3956fr;
import com.amap.api.col.p0933l.C3957fs;
import com.amap.api.col.p0933l.C3987gv;
import com.amap.api.col.p0933l.C4027ih;
import com.amap.api.col.p0933l.C4029ij;
import com.byazt.p549nr.BaseConstants;
import com.kuaishou.weapon.p887p0.C12930bg;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.utils.a */
/* JADX INFO: compiled from: AuthUtil.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5627a {

    /* JADX INFO: renamed from: h */
    private static volatile boolean f20836h = false;

    /* JADX INFO: renamed from: i */
    private static boolean f20837i = true;

    /* JADX INFO: renamed from: j */
    private static int f20838j = 1000;

    /* JADX INFO: renamed from: k */
    private static int f20839k = 200;

    /* JADX INFO: renamed from: l */
    private static boolean f20840l = false;

    /* JADX INFO: renamed from: m */
    private static int f20841m = 20;

    /* JADX INFO: renamed from: n */
    private static int f20842n = 0;

    /* JADX INFO: renamed from: o */
    private static volatile int f20843o = 0;

    /* JADX INFO: renamed from: p */
    private static boolean f20844p = true;

    /* JADX INFO: renamed from: q */
    private static boolean f20845q = false;

    /* JADX INFO: renamed from: r */
    private static int f20846r = -1;

    /* JADX INFO: renamed from: s */
    private static long f20847s;

    /* JADX INFO: renamed from: t */
    private static ArrayList<String> f20848t = new ArrayList<>();

    /* JADX INFO: renamed from: u */
    private static ArrayList<String> f20849u = new ArrayList<>();

    /* JADX INFO: renamed from: v */
    private static volatile boolean f20850v = false;

    /* JADX INFO: renamed from: w */
    private static boolean f20851w = true;

    /* JADX INFO: renamed from: x */
    private static long f20852x = 300000;

    /* JADX INFO: renamed from: y */
    private static boolean f20853y = false;

    /* JADX INFO: renamed from: z */
    private static double f20854z = 0.618d;

    /* JADX INFO: renamed from: A */
    private static boolean f20815A = true;

    /* JADX INFO: renamed from: B */
    private static int f20816B = 80;

    /* JADX INFO: renamed from: a */
    static long f20829a = C12930bg.f54279s;

    /* JADX INFO: renamed from: C */
    private static boolean f20817C = false;

    /* JADX INFO: renamed from: D */
    private static boolean f20818D = true;

    /* JADX INFO: renamed from: E */
    private static boolean f20819E = false;

    /* JADX INFO: renamed from: b */
    public static volatile long f20830b = 0;

    /* JADX INFO: renamed from: c */
    static boolean f20831c = false;

    /* JADX INFO: renamed from: F */
    private static boolean f20820F = true;

    /* JADX INFO: renamed from: G */
    private static long f20821G = -1;

    /* JADX INFO: renamed from: H */
    private static boolean f20822H = true;

    /* JADX INFO: renamed from: I */
    private static int f20823I = 1;

    /* JADX INFO: renamed from: J */
    private static boolean f20824J = false;

    /* JADX INFO: renamed from: K */
    private static int f20825K = 5;

    /* JADX INFO: renamed from: L */
    private static boolean f20826L = false;

    /* JADX INFO: renamed from: M */
    private static String f20827M = "CMjAzLjEwNy4xLjEvMTU0MDgxL2Q";

    /* JADX INFO: renamed from: N */
    private static long f20828N = 0;

    /* JADX INFO: renamed from: d */
    public static boolean f20832d = false;

    /* JADX INFO: renamed from: e */
    public static boolean f20833e = false;

    /* JADX INFO: renamed from: f */
    public static int f20834f = 20480;

    /* JADX INFO: renamed from: g */
    public static int f20835g = 10800000;

    /* JADX INFO: renamed from: a */
    public static void m17604a(final Context context) {
        if (f20836h) {
            return;
        }
        f20836h = true;
        C3946fh.m4304a(context, C5628b.m17656c(), C5628b.m17658d(), new C3946fh.a() { // from class: com.autonavi.aps.amapapi.utils.a.1
            @Override // com.amap.api.col.p0933l.C3946fh.a
            /* JADX INFO: renamed from: a */
            public final void mo4346a(C3946fh.b bVar) {
                C5627a.m17610a(context, bVar);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17608a() {
        return f20837i;
    }

    /* JADX INFO: renamed from: b */
    public static int m17612b() {
        return f20839k;
    }

    /* JADX INFO: renamed from: c */
    public static int m17615c() {
        if (f20843o < 0) {
            f20843o = 0;
        }
        return f20843o;
    }

    /* JADX INFO: renamed from: a */
    private static void m17606a(C3946fh.b bVar, SharedPreferences.Editor editor) {
        try {
            C3946fh.b.a aVar = bVar.f6730g;
            if (aVar != null) {
                boolean z = aVar.f6733a;
                f20837i = z;
                C5634h.m17733a(editor, "exception", z);
                JSONObject jSONObject = aVar.f6735c;
                if (jSONObject != null) {
                    f20838j = jSONObject.optInt("fn", f20838j);
                    int iOptInt = jSONObject.optInt("mpn", f20839k);
                    f20839k = iOptInt;
                    if (iOptInt > 500) {
                        f20839k = 500;
                    }
                    if (f20839k < 30) {
                        f20839k = 30;
                    }
                    f20840l = C3946fh.m4319a(jSONObject.optString("igu"), false);
                    f20841m = jSONObject.optInt("ms", f20841m);
                    f20843o = jSONObject.optInt("rot", 0);
                    f20842n = jSONObject.optInt("pms", 0);
                }
                C4027ih.m5082a(f20838j, f20840l, f20841m, f20842n);
                C4029ij.m5095a(f20840l, f20842n);
                C5634h.m17730a(editor, "fn", f20838j);
                C5634h.m17730a(editor, "mpn", f20839k);
                C5634h.m17733a(editor, "igu", f20840l);
                C5634h.m17730a(editor, "ms", f20841m);
                C5634h.m17730a(editor, "rot", f20843o);
                C5634h.m17730a(editor, "pms", f20842n);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AuthUtil", "loadConfigDataUploadException");
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m17607a(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("11G");
            if (jSONObjectOptJSONObject != null) {
                boolean zM4319a = C3946fh.m4319a(jSONObjectOptJSONObject.optString("able"), true);
                f20851w = zM4319a;
                if (zM4319a) {
                    f20852x = jSONObjectOptJSONObject.optInt("c", 300) * 1000;
                }
                f20853y = C3946fh.m4319a(jSONObjectOptJSONObject.optString("fa"), false);
                f20854z = Math.min(1.0d, Math.max(0.2d, jSONObjectOptJSONObject.optDouble("ms", 0.618d)));
                C5634h.m17733a(editor, "ca", f20851w);
                C5634h.m17731a(editor, "ct", f20852x);
                C5634h.m17733a(editor, "11G_fa", f20853y);
                C5634h.m17732a(editor, "11G_ms", String.valueOf(f20854z));
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AuthUtil", "loadConfigDataCacheAble");
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17610a(Context context, C3946fh.b bVar) {
        SharedPreferences.Editor editorM17725a;
        try {
            editorM17725a = C5634h.m17725a(context, "pref");
        } catch (Throwable unused) {
            editorM17725a = null;
        }
        try {
            m17606a(bVar, editorM17725a);
            m17616c(context);
            JSONObject jSONObject = bVar.f6729f;
            if (jSONObject == null) {
                if (editorM17725a != null) {
                    try {
                        C5634h.m17728a(editorM17725a);
                    } catch (Throwable unused2) {
                    }
                }
                return true;
            }
            m17605a(context, jSONObject, editorM17725a);
            m17607a(jSONObject, editorM17725a);
            m17617c(jSONObject, editorM17725a);
            m17620e(jSONObject, editorM17725a);
            m17625g(jSONObject, editorM17725a);
            m17622f(jSONObject, editorM17725a);
            m17626h(jSONObject, editorM17725a);
            m17614b(jSONObject, editorM17725a);
            if (editorM17725a != null) {
                try {
                    C5634h.m17728a(editorM17725a);
                } catch (Throwable unused3) {
                }
            }
            return true;
        } catch (Throwable unused4) {
            if (editorM17725a == null) {
                return false;
            }
            try {
                C5634h.m17728a(editorM17725a);
                return false;
            } catch (Throwable unused5) {
                return false;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m17614b(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("197");
            if (jSONObject2 != null) {
                boolean zM4319a = C3946fh.m4319a(jSONObject2.optString("able"), false);
                C5634h.m17733a(editor, "197a", zM4319a);
                if (zM4319a) {
                    C5634h.m17732a(editor, "197dv", jSONObject2.optString(C3770a.f5518t, ""));
                    C5634h.m17732a(editor, "197tv", jSONObject2.optString("tv", ""));
                } else {
                    C5634h.m17732a(editor, "197dv", "");
                    C5634h.m17732a(editor, "197tv", "");
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m17613b(Context context) {
        if (f20850v) {
            return;
        }
        f20850v = true;
        try {
            f20837i = C5634h.m17734a(context, "pref", "exception", f20837i);
            m17616c(context);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AuthUtil", "loadLastAbleState p1");
        }
        try {
            f20838j = C5634h.m17723a(context, "pref", "fn", f20838j);
            f20839k = C5634h.m17723a(context, "pref", "mpn", f20839k);
            f20840l = C5634h.m17734a(context, "pref", "igu", f20840l);
            f20841m = C5634h.m17723a(context, "pref", "ms", f20841m);
            f20843o = C5634h.m17723a(context, "pref", "rot", 0);
            int iM17723a = C5634h.m17723a(context, "pref", "pms", 0);
            f20842n = iM17723a;
            C4027ih.m5082a(f20838j, f20840l, f20841m, iM17723a);
            C4029ij.m5095a(f20840l, f20842n);
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "AuthUtil", "loadLastAbleState p2");
        }
        try {
            f20851w = C5634h.m17734a(context, "pref", "ca", f20851w);
            f20852x = C5634h.m17724a(context, "pref", "ct", f20852x);
            f20853y = C5634h.m17734a(context, "pref", "11G_fa", f20853y);
            double dDoubleValue = Double.valueOf(C5634h.m17727a(context, "pref", "11G_ms", String.valueOf(f20854z))).doubleValue();
            f20854z = dDoubleValue;
            f20854z = Math.max(0.2d, dDoubleValue);
        } catch (Throwable th3) {
            C5628b.m17647a(th3, "AuthUtil", "loadLastAbleState p3");
        }
        try {
            f20831c = C5634h.m17734a(context, "pref", "fr", f20831c);
        } catch (Throwable th4) {
            C5628b.m17647a(th4, "AuthUtil", "loadLastAbleState p4");
        }
        try {
            f20820F = C5634h.m17734a(context, "pref", "asw", f20820F);
        } catch (Throwable th5) {
            C5628b.m17647a(th5, "AuthUtil", "loadLastAbleState p5");
        }
        try {
            f20821G = C5634h.m17724a(context, "pref", "awsi", f20821G);
        } catch (Throwable th6) {
            C5628b.m17647a(th6, "AuthUtil", "loadLastAbleState p6");
        }
        try {
            f20822H = C5634h.m17734a(context, "pref", "15ua", f20822H);
            f20823I = C5634h.m17723a(context, "pref", "15un", f20823I);
            f20828N = C5634h.m17724a(context, "pref", "15ust", f20828N);
        } catch (Throwable th7) {
            C5628b.m17647a(th7, "AuthUtil", "loadLastAbleState p7");
        }
        try {
            f20824J = C5634h.m17734a(context, "pref", "ok9", f20824J);
            f20825K = C5634h.m17723a(context, "pref", "ok10", f20825K);
            f20827M = C5634h.m17727a(context, "pref", "ok11", f20827M);
        } catch (Throwable th8) {
            C5628b.m17647a(th8, "AuthUtil", "loadLastAbleState p8");
        }
        try {
            f20832d = C5634h.m17734a(context, "pref", "17ya", false);
            f20833e = C5634h.m17734a(context, "pref", "17ym", false);
            f20835g = C5634h.m17723a(context, "pref", "17yi", 2) * BaseConstants.Time.HOUR;
            f20834f = C5634h.m17723a(context, "pref", "17yx", 100) * 1024;
        } catch (Throwable th9) {
            C5628b.m17647a(th9, "AuthUtil", "loadLastAbleState p9");
        }
        try {
            f20830b = C5635i.m17762b();
            f20829a = C5634h.m17724a(context, "pref", "13S_at", f20829a);
            f20818D = C5634h.m17734a(context, "pref", "13S_nla", f20818D);
            f20815A = C5634h.m17734a(context, "pref", "13J_able", f20815A);
            f20816B = C5634h.m17723a(context, "pref", "13J_c", f20816B);
        } catch (Throwable th10) {
            C5628b.m17647a(th10, "AuthUtil", "loadLastAbleState p10");
        }
        C3946fh.m4325b(context);
        try {
            String strM17727a = C5634h.m17727a(context, "pref", "13S_mlpl", (String) null);
            if (!TextUtils.isEmpty(strM17727a)) {
                f20819E = m17611a(context, new JSONArray(C3957fs.m4543c(strM17727a)));
            }
        } catch (Throwable th11) {
            C5628b.m17647a(th11, "AuthUtil", "loadLastAbleState p11");
        }
        try {
            boolean zM17734a = C5634h.m17734a(context, "pref", "197a", false);
            String strM17727a2 = C5634h.m17727a(context, "pref", "197dv", "");
            String strM17727a3 = C5634h.m17727a(context, "pref", "197tv", "");
            if (zM17734a && C5628b.f20856a.equals(strM17727a2)) {
                for (String str : C5628b.f20857b) {
                    if (str.equals(strM17727a3)) {
                        C5628b.f20856a = strM17727a3;
                    }
                }
            }
        } catch (Throwable th12) {
            C5628b.m17647a(th12, "AuthUtil", "loadLastAbleState p12");
        }
    }

    /* JADX INFO: renamed from: d */
    public static long m17618d() {
        return f20852x;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m17621e() {
        return f20851w;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m17609a(long j) {
        if (!f20851w) {
            return false;
        }
        long jM17741a = C5635i.m17741a() - j;
        long j2 = f20852x;
        return j2 < 0 || jM17741a < j2;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m17623f() {
        return f20853y;
    }

    /* JADX INFO: renamed from: g */
    public static double m17624g() {
        return f20854z;
    }

    /* JADX INFO: renamed from: c */
    public static void m17616c(Context context) {
        try {
            C3956fr c3956frM17656c = C5628b.m17656c();
            c3956frM17656c.m4506a(f20837i);
            C3987gv.m4780a(context, c3956frM17656c);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m17627h() {
        return f20815A;
    }

    /* JADX INFO: renamed from: i */
    public static int m17628i() {
        return f20816B;
    }

    /* JADX INFO: renamed from: c */
    private static void m17617c(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13J");
            if (jSONObjectOptJSONObject != null) {
                boolean zM4319a = C3946fh.m4319a(jSONObjectOptJSONObject.optString("able"), true);
                f20815A = zM4319a;
                if (zM4319a) {
                    f20816B = jSONObjectOptJSONObject.optInt("c", f20816B);
                }
                C5634h.m17733a(editor, "13J_able", f20815A);
                C5634h.m17730a(editor, "13J_c", f20816B);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "AuthUtil", "loadConfigDataGpsGeoAble");
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m17629j() {
        return f20818D;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m17630k() {
        return f20819E;
    }

    /* JADX INFO: renamed from: a */
    private static void m17605a(Context context, JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13S");
            if (jSONObjectOptJSONObject != null) {
                try {
                    long jOptInt = jSONObjectOptJSONObject.optInt("at", SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE) * 60000;
                    f20829a = jOptInt;
                    C5634h.m17731a(editor, "13S_at", jOptInt);
                } catch (Throwable th) {
                    C5628b.m17647a(th, "AuthUtil", "requestSdkAuthInterval");
                }
                m17619d(jSONObjectOptJSONObject, editor);
                try {
                    boolean zM4319a = C3946fh.m4319a(jSONObjectOptJSONObject.optString("nla"), true);
                    f20818D = zM4319a;
                    C5634h.m17733a(editor, "13S_nla", zM4319a);
                } catch (Throwable unused) {
                }
                try {
                    boolean zM4319a2 = C3946fh.m4319a(jSONObjectOptJSONObject.optString("asw"), true);
                    f20820F = zM4319a2;
                    C5634h.m17733a(editor, "asw", zM4319a2);
                } catch (Throwable unused2) {
                }
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mlpl");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && context != null) {
                        C5634h.m17732a(editor, "13S_mlpl", C3957fs.m4539b(jSONArrayOptJSONArray.toString()));
                        f20819E = m17611a(context, jSONArrayOptJSONArray);
                    } else {
                        f20819E = false;
                        C5634h.m17729a(editor, "13S_mlpl");
                    }
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable th2) {
            C5628b.m17647a(th2, "AuthUtil", "loadConfigAbleStatus");
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m17611a(Context context, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0 && context != null) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        if (C5635i.m17766b(context, jSONArray.getString(i))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m17631l() {
        return f20831c;
    }

    /* JADX INFO: renamed from: d */
    private static void m17619d(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean zM4319a = C3946fh.m4319a(jSONObject.optString("re"), false);
            f20831c = zM4319a;
            C5634h.m17733a(editor, "fr", zM4319a);
        } catch (Throwable th) {
            C5628b.m17647a(th, "AuthUtil", "checkReLocationAble");
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m17632m() {
        return f20820F;
    }

    /* JADX INFO: renamed from: n */
    public static long m17633n() {
        return f20821G;
    }

    /* JADX INFO: renamed from: e */
    private static void m17620e(JSONObject jSONObject, SharedPreferences.Editor editor) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15O");
            if (jSONObjectOptJSONObject != null) {
                if (C3946fh.m4319a(jSONObjectOptJSONObject.optString("able"), false) && ((jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("fl")) == null || jSONArrayOptJSONArray.length() <= 0 || jSONArrayOptJSONArray.toString().contains(Build.MANUFACTURER))) {
                    f20821G = jSONObjectOptJSONObject.optInt("iv", 30) * 1000;
                } else {
                    f20821G = -1L;
                }
                C5634h.m17731a(editor, "awsi", f20821G);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: o */
    public static boolean m17634o() {
        return f20826L;
    }

    /* JADX INFO: renamed from: p */
    public static boolean m17635p() {
        return f20824J;
    }

    /* JADX INFO: renamed from: q */
    public static String m17636q() {
        return C3957fs.m4543c(f20827M);
    }

    /* JADX INFO: renamed from: f */
    private static void m17622f(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("17Y");
            if (jSONObject2 != null) {
                boolean zM4319a = C3946fh.m4319a(jSONObject2.optString("able"), false);
                f20832d = zM4319a;
                C5634h.m17733a(editor, "17ya", zM4319a);
                boolean zM4319a2 = C3946fh.m4319a(jSONObject2.optString("mup"), false);
                f20833e = zM4319a2;
                C5634h.m17733a(editor, "17ym", zM4319a2);
                int iOptInt = jSONObject2.optInt("max", 20);
                if (iOptInt > 0) {
                    C5634h.m17730a(editor, "17yx", iOptInt);
                    f20834f = iOptInt * 1024;
                }
                int iOptInt2 = jSONObject2.optInt("inv", 3);
                if (iOptInt2 > 0) {
                    C5634h.m17730a(editor, "17yi", iOptInt2);
                    f20835g = iOptInt2 * BaseConstants.Time.HOUR;
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m17625g(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15U");
            if (jSONObjectOptJSONObject != null) {
                boolean zM4319a = C3946fh.m4319a(jSONObjectOptJSONObject.optString("able"), true);
                int iOptInt = jSONObjectOptJSONObject.optInt("yn", f20823I);
                f20828N = jSONObjectOptJSONObject.optLong("sysTime", f20828N);
                C5634h.m17733a(editor, "15ua", zM4319a);
                C5634h.m17730a(editor, "15un", iOptInt);
                C5634h.m17731a(editor, "15ust", f20828N);
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m17626h(JSONObject jSONObject, SharedPreferences.Editor editor) {
        int i;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("17J");
            if (jSONObjectOptJSONObject != null) {
                boolean zM4319a = C3946fh.m4319a(jSONObjectOptJSONObject.optString("able"), false);
                f20824J = zM4319a;
                C5634h.m17733a(editor, "ok9", zM4319a);
                if (zM4319a) {
                    String strOptString = jSONObjectOptJSONObject.optString("auth");
                    String strOptString2 = jSONObjectOptJSONObject.optString("ht");
                    f20827M = strOptString2;
                    C5634h.m17732a(editor, "ok11", strOptString2);
                    C3946fh.m4319a(strOptString, false);
                    f20826L = C3946fh.m4319a(jSONObjectOptJSONObject.optString("nr"), false);
                    String strOptString3 = jSONObjectOptJSONObject.optString("tm");
                    if (TextUtils.isEmpty(strOptString3) || (i = Integer.parseInt(strOptString3)) <= 0 || i >= 20) {
                        return;
                    }
                    f20825K = i;
                    C5634h.m17730a(editor, "ok10", i);
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: r */
    public static boolean m17637r() {
        return f20822H && f20823I > 0;
    }

    /* JADX INFO: renamed from: s */
    public static int m17638s() {
        return f20823I;
    }

    /* JADX INFO: renamed from: t */
    public static long m17639t() {
        return f20828N;
    }
}
