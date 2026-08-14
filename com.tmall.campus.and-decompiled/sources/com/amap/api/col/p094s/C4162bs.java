package com.amap.api.col.p094s;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.col.p094s.AbstractC4218du;
import com.amap.api.col.p094s.C4215dr;
import com.amap.api.maps.AMapException;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import com.taobao.tao.log.TLogConstant;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InterfaceAddress;
import java.net.NetworkInterface;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Queue;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: renamed from: com.amap.api.col.s.bs */
/* JADX INFO: compiled from: AuthConfigManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4162bs {

    /* JADX INFO: renamed from: D */
    public static volatile boolean f8332D = false;

    /* JADX INFO: renamed from: a */
    public static int f8334a = -1;

    /* JADX INFO: renamed from: b */
    public static String f8335b = "";

    /* JADX INFO: renamed from: c */
    public static Context f8336c = null;

    /* JADX INFO: renamed from: k */
    public static String f8344k = "6";

    /* JADX INFO: renamed from: l */
    public static String f8345l = "4";

    /* JADX INFO: renamed from: m */
    public static String f8346m = "9";

    /* JADX INFO: renamed from: n */
    public static String f8347n = "8";

    /* JADX INFO: renamed from: o */
    public static volatile boolean f8348o = true;

    /* JADX INFO: renamed from: p */
    public static Vector<e> f8349p = new Vector<>();

    /* JADX INFO: renamed from: q */
    public static Map<String, Integer> f8350q = new HashMap();

    /* JADX INFO: renamed from: r */
    public static String f8351r = null;

    /* JADX INFO: renamed from: s */
    public static long f8352s = 0;

    /* JADX INFO: renamed from: d */
    public static volatile boolean f8337d = false;

    /* JADX INFO: renamed from: t */
    public static volatile ConcurrentHashMap<String, g> f8353t = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: u */
    public static volatile ConcurrentHashMap<String, Long> f8354u = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: v */
    public static volatile ConcurrentHashMap<String, d> f8355v = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: w */
    public static boolean f8356w = false;

    /* JADX INFO: renamed from: x */
    public static boolean f8357x = false;

    /* JADX INFO: renamed from: e */
    public static int f8338e = 5000;

    /* JADX INFO: renamed from: f */
    public static boolean f8339f = true;

    /* JADX INFO: renamed from: g */
    public static boolean f8340g = false;

    /* JADX INFO: renamed from: y */
    public static int f8358y = 3;

    /* JADX INFO: renamed from: h */
    public static boolean f8341h = true;

    /* JADX INFO: renamed from: i */
    public static boolean f8342i = false;

    /* JADX INFO: renamed from: z */
    public static int f8359z = 3;

    /* JADX INFO: renamed from: j */
    public static boolean f8343j = false;

    /* JADX INFO: renamed from: A */
    public static ConcurrentHashMap<String, Boolean> f8329A = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: B */
    public static ConcurrentHashMap<String, Boolean> f8330B = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: C */
    public static ArrayList<C4215dr.a> f8331C = new ArrayList<>();

    /* JADX INFO: renamed from: E */
    public static Queue<C4215dr.c> f8333E = new LinkedList();

    /* JADX INFO: renamed from: com.amap.api.col.s.bs$a */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo5976a(b bVar);
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bs$f */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class f {

        /* JADX INFO: renamed from: a */
        public static boolean f8388a = true;

        /* JADX INFO: renamed from: b */
        public static boolean f8389b = false;

        /* JADX INFO: renamed from: c */
        public static boolean f8390c = true;

        /* JADX INFO: renamed from: d */
        public static int f8391d = 0;

        /* JADX INFO: renamed from: e */
        public static boolean f8392e = false;

        /* JADX INFO: renamed from: f */
        public static int f8393f;
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bs$g */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class g {

        /* JADX INFO: renamed from: a */
        public long f8394a;

        /* JADX INFO: renamed from: b */
        public String f8395b;

        public g(Long l, String str) {
            this.f8394a = 0L;
            this.f8395b = "";
            this.f8394a = l.longValue();
            this.f8395b = str;
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bs$b */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Deprecated
        public JSONObject f8364a;

        /* JADX INFO: renamed from: b */
        @Deprecated
        public JSONObject f8365b;

        /* JADX INFO: renamed from: c */
        public String f8366c;

        /* JADX INFO: renamed from: d */
        public int f8367d = -1;

        /* JADX INFO: renamed from: e */
        public long f8368e = 0;

        /* JADX INFO: renamed from: f */
        public JSONObject f8369f;

        /* JADX INFO: renamed from: g */
        public a f8370g;

        /* JADX INFO: renamed from: h */
        public C25890b f8371h;

        /* JADX INFO: renamed from: i */
        public boolean f8372i;

        /* JADX INFO: renamed from: com.amap.api.col.s.bs$b$a */
        /* JADX INFO: compiled from: AuthConfigManager.java */
        public static class a {

            /* JADX INFO: renamed from: a */
            public boolean f8373a;

            /* JADX INFO: renamed from: b */
            public boolean f8374b;

            /* JADX INFO: renamed from: c */
            public JSONObject f8375c;
        }

        /* JADX INFO: renamed from: com.amap.api.col.s.bs$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AuthConfigManager.java */
        public static class C25890b {

            /* JADX INFO: renamed from: a */
            public boolean f8376a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5948a(String str, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return z;
            }
            String[] strArrSplit = URLDecoder.decode(str).split("/");
            return strArrSplit[strArrSplit.length - 1].charAt(4) % 2 == 1;
        } catch (Throwable unused) {
            return z;
        }
    }

    /* JADX INFO: renamed from: a */
    public static b m5929a(Context context, C4173cc c4173cc, String str, String str2, String str3, String str4) {
        return m5950b(context, c4173cc, str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: a */
    public static void m5932a(Context context) {
        if (context != null) {
            f8336c = context.getApplicationContext();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x018b  */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b m5950b(Context context, C4173cc c4173cc, String str, String str2, String str3, String str4) throws C4160bq {
        String str5;
        String str6;
        String str7;
        String strM5958c;
        C4219dv c4219dvM6415a;
        byte[] bArr;
        Object obj;
        Object obj2;
        b bVar;
        b bVar2;
        String str8;
        String str9;
        boolean zIsEmpty;
        b bVar3;
        Object obj3 = "result";
        String str10 = "ver";
        b bVar4 = new b();
        bVar4.f8369f = new JSONObject();
        if (context != null) {
            f8336c = context.getApplicationContext();
        }
        m5962d();
        String strM6153a = null;
        try {
            m5938a(c4173cc);
            new C4212do();
            zIsEmpty = TextUtils.isEmpty(str);
        } catch (C4160bq e2) {
            e = e2;
            str5 = "result";
            str6 = "ver";
            str7 = "infocode";
            obj3 = bVar4;
            str10 = "at";
            strM5958c = str;
        } catch (IllegalBlockSizeException e3) {
            e = e3;
            str5 = "result";
            str6 = "ver";
            str7 = "infocode";
            obj3 = bVar4;
            str10 = "at";
            strM5958c = str;
        } catch (Throwable th) {
            th = th;
            str5 = "result";
            str6 = "ver";
            str7 = "infocode";
            obj3 = bVar4;
            str10 = "at";
            strM5958c = str;
        }
        try {
            if (zIsEmpty) {
                strM5958c = str;
            } else {
                try {
                    strM5958c = m5958c(str);
                } catch (C4160bq e4) {
                    e = e4;
                    throw e;
                } catch (Throwable unused) {
                    throw new C4160bq(AMapException.ERROR_UNKNOWN);
                }
            }
            try {
                m5963d(context);
                m5966e(context);
                str5 = "result";
                bVar3 = bVar4;
                str6 = "ver";
                str10 = "at";
                str7 = "infocode";
            } catch (C4160bq e5) {
                e = e5;
                throw e;
            } catch (Throwable unused2) {
                throw new C4160bq(AMapException.ERROR_UNKNOWN);
            }
            try {
                c4219dvM6415a = C4212do.m6415a(new c(context, c4173cc, strM5958c, str2, str3, str4));
            } catch (C4160bq e6) {
                throw e6;
            } catch (Throwable unused3) {
                throw new C4160bq(AMapException.ERROR_UNKNOWN);
            }
        } catch (C4160bq e7) {
            e = e7;
            c4219dvM6415a = null;
            bArr = null;
            bVar = obj3;
            bVar.f8366c = e.m5905a();
            m5933a(context, c4173cc, e.m5905a());
            C4198da.m6315a(c4173cc, "/v3/iasdkauth", e);
            bVar2 = bVar;
            String str11 = strM5958c;
            if (bArr != null) {
            }
        } catch (IllegalBlockSizeException e8) {
            e = e8;
            c4219dvM6415a = null;
            bArr = null;
            obj2 = obj3;
            m5936a(context, c4173cc, e);
            bVar2 = obj2;
            String str112 = strM5958c;
            if (bArr != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            c4219dvM6415a = null;
            bArr = null;
            obj = obj3;
            C4198da.m6321c(th, str10, DinamicConstant.LOWER_PREFIX);
            m5936a(context, c4173cc, th);
            bVar2 = obj;
            String str1122 = strM5958c;
            if (bArr != null) {
            }
        }
        if (zIsEmpty) {
            return bVar3;
        }
        if (c4219dvM6415a != null) {
            try {
                bArr = c4219dvM6415a.f8874a;
                try {
                    try {
                        Map<String, List<String>> map = c4219dvM6415a.f8875b;
                        if (map != null && map.containsKey("lct")) {
                            List<String> list = map.get("lct");
                            List<String> list2 = map.get("lct-info");
                            bVar3.f8368e = m5928a(list);
                            String strM5953b = m5953b(list2);
                            if (bVar3.f8368e != 0 && c4173cc != null) {
                                String strM6130b = c4173cc.m6130b();
                                if (!TextUtils.isEmpty(strM6130b)) {
                                    m5940a(strM6130b, bVar3.f8368e, strM5953b);
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        C4198da.m6321c(th3, str10, "lct");
                    }
                } catch (C4160bq e9) {
                    e = e9;
                    bVar = bVar3;
                    bVar.f8366c = e.m5905a();
                    m5933a(context, c4173cc, e.m5905a());
                    C4198da.m6315a(c4173cc, "/v3/iasdkauth", e);
                    bVar2 = bVar;
                } catch (IllegalBlockSizeException e10) {
                    e = e10;
                    obj2 = bVar3;
                    m5936a(context, c4173cc, e);
                    bVar2 = obj2;
                } catch (Throwable th4) {
                    th = th4;
                    obj = bVar3;
                    C4198da.m6321c(th, str10, DinamicConstant.LOWER_PREFIX);
                    m5936a(context, c4173cc, th);
                    bVar2 = obj;
                }
            } catch (C4160bq e11) {
                e = e11;
                bArr = null;
                bVar = bVar3;
                bVar.f8366c = e.m5905a();
                m5933a(context, c4173cc, e.m5905a());
                C4198da.m6315a(c4173cc, "/v3/iasdkauth", e);
                bVar2 = bVar;
            } catch (IllegalBlockSizeException e12) {
                e = e12;
                bArr = null;
                obj2 = bVar3;
                m5936a(context, c4173cc, e);
                bVar2 = obj2;
            } catch (Throwable th5) {
                th = th5;
                bArr = null;
                obj = bVar3;
                C4198da.m6321c(th, str10, DinamicConstant.LOWER_PREFIX);
                m5936a(context, c4173cc, th);
                bVar2 = obj;
            }
        } else {
            bArr = null;
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[bArr.length - 16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C4174cd.m6167c("EQUVT"));
        Cipher cipher = Cipher.getInstance(C4174cd.m6167c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
        cipher.init(2, secretKeySpec, new IvParameterSpec(C4174cd.m6168c()));
        strM6153a = C4174cd.m6153a(cipher.doFinal(bArr3));
        bVar2 = bVar3;
        String str11222 = strM5958c;
        if (bArr != null) {
            return bVar2;
        }
        if (TextUtils.isEmpty(strM6153a)) {
            strM6153a = C4174cd.m6153a(bArr);
        }
        String str12 = strM6153a;
        if (TextUtils.isEmpty(str12)) {
            m5933a(context, c4173cc, "result is null");
        }
        try {
            JSONObject jSONObject = new JSONObject(str12);
            if (jSONObject.has("status")) {
                int i = jSONObject.getInt("status");
                if (i == 1) {
                    f8334a = 1;
                } else if (i == 0) {
                    if (c4219dvM6415a == null) {
                        str8 = "authcsid";
                        str9 = "authgsid";
                    } else {
                        str8 = c4219dvM6415a.f8876c;
                        str9 = c4219dvM6415a.f8877d;
                    }
                    C4174cd.m6156a(context, str8, str9, jSONObject);
                    f8334a = 0;
                    if (jSONObject.has(ApiConstants.ApiField.INFO)) {
                        f8335b = jSONObject.getString(ApiConstants.ApiField.INFO);
                    }
                    String string = "";
                    String str13 = str7;
                    if (jSONObject.has(str13)) {
                        string = jSONObject.getString(str13);
                    }
                    C4198da.m6317a(c4173cc, "/v3/iasdkauth", f8335b, str9, str8, string);
                    if (f8334a == 0) {
                        bVar2.f8366c = f8335b;
                        return bVar2;
                    }
                }
                String str14 = str6;
                try {
                    if (jSONObject.has(str14)) {
                        bVar2.f8367d = jSONObject.getInt(str14);
                    }
                } catch (Throwable th6) {
                    C4194cx.m6297a(th6, str10, DinamicConstant.LOWER_PREFIX);
                }
                String str15 = str5;
                if (C4174cd.m6160a(jSONObject, str15)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(str15);
                    m5935a(context, c4173cc, str11222, bVar2, jSONObject2);
                    try {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("15K");
                        boolean zM5948a = m5948a(jSONObject3.optString("isTargetAble"), false);
                        if (!m5948a(jSONObject3.optString("able"), false)) {
                            C4167bx.m6077a();
                            C4167bx.m6079b(context);
                        } else {
                            C4167bx.m6077a().m6083a(context, zM5948a);
                        }
                    } catch (Throwable unused4) {
                    }
                }
            }
        } catch (Throwable th7) {
            C4194cx.m6297a(th7, str10, DinamicConstant.LOWER_PREFIX);
        }
        return bVar2;
    }

    /* JADX INFO: renamed from: b */
    public static String m5953b(List<String> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    String str = list.get(0);
                    return !TextUtils.isEmpty(str) ? str : "";
                }
                return "";
            } catch (Exception unused) {
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static long m5928a(List<String> list) {
        if (list == null) {
            return 0L;
        }
        try {
            if (list.size() <= 0) {
                return 0L;
            }
            String str = list.get(0);
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.valueOf(str).longValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0211 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0307 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02ca A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:182:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m5935a(Context context, C4173cc c4173cc, String str, b bVar, JSONObject jSONObject) throws JSONException {
        String str2;
        String str3;
        String str4;
        boolean zM5948a;
        Context context2;
        String[] strArr;
        b.a aVar = new b.a();
        aVar.f8373a = false;
        aVar.f8374b = false;
        bVar.f8370g = aVar;
        try {
            String[] strArrSplit = str.split(";");
            if (strArrSplit != null && strArrSplit.length > 0) {
                int length = strArrSplit.length;
                int i = 0;
                while (i < length) {
                    String str5 = strArrSplit[i];
                    if (jSONObject.has(str5)) {
                        strArr = strArrSplit;
                        bVar.f8369f.putOpt(str5, jSONObject.get(str5));
                    } else {
                        strArr = strArrSplit;
                    }
                    i++;
                    strArrSplit = strArr;
                }
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "at", "co");
        }
        if (C4174cd.m6160a(jSONObject, "16H")) {
            try {
                bVar.f8372i = m5948a(jSONObject.getJSONObject("16H").optString("able"), false);
            } catch (Throwable th2) {
                C4194cx.m6297a(th2, "AuthConfigManager", "load 16H");
            }
        }
        if (C4174cd.m6160a(jSONObject, "11K")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("11K");
                aVar.f8373a = m5948a(jSONObject2.getString("able"), false);
                if (jSONObject2.has(TLogConstant.TLOG_MODULE_OFF)) {
                    aVar.f8375c = jSONObject2.getJSONObject(TLogConstant.TLOG_MODULE_OFF);
                }
            } catch (Throwable th3) {
                C4194cx.m6297a(th3, "AuthConfigManager", "load 11K");
            }
        }
        if (C4174cd.m6160a(jSONObject, "145")) {
            try {
                bVar.f8364a = jSONObject.getJSONObject("145");
            } catch (Throwable th4) {
                C4194cx.m6297a(th4, "AuthConfigManager", "load 145");
            }
        }
        if (C4174cd.m6160a(jSONObject, "14D")) {
            try {
                bVar.f8365b = jSONObject.getJSONObject("14D");
            } catch (Throwable th5) {
                C4194cx.m6297a(th5, "AuthConfigManager", "load 14D");
            }
        }
        if (C4174cd.m6160a(jSONObject, "151")) {
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject("151");
                b.C25890b c25890b = new b.C25890b();
                if (jSONObject3 != null) {
                    c25890b.f8376a = m5948a(jSONObject3.optString("able"), false);
                }
                bVar.f8371h = c25890b;
            } catch (Throwable th6) {
                C4194cx.m6297a(th6, "AuthConfigManager", "load 151");
            }
        }
        if (C4174cd.m6160a(jSONObject, "17S")) {
            try {
                JSONObject jSONObject4 = jSONObject.getJSONObject("17S");
                if (jSONObject4 != null && (zM5948a = m5948a(jSONObject4.optString("able"), false)) != f8348o) {
                    f8348o = zM5948a;
                    if (context != null) {
                        SharedPreferences.Editor editorM6338a = C4201dd.m6338a(context, "open_common");
                        C4201dd.m6346a(editorM6338a, "a2", zM5948a);
                        C4201dd.m6341a(editorM6338a);
                    }
                }
                if (jSONObject4 == null) {
                    str2 = "ustv";
                    str3 = "ust";
                    str4 = "umv";
                } else {
                    boolean zM5948a2 = m5948a(jSONObject4.optString("static_enable"), true);
                    boolean zM5948a3 = m5948a(jSONObject4.optString("static_ip_direct_enable"), false);
                    int iOptInt = jSONObject4.optInt("static_timeout", 5) * 1000;
                    int iOptInt2 = jSONObject4.optInt("static_retry", 3);
                    str2 = "ustv";
                    try {
                        boolean zM5948a4 = m5948a(jSONObject4.optString("bgp_enable"), true);
                        str3 = "ust";
                        try {
                            boolean zM5948a5 = m5948a(jSONObject4.optString("bgp_ip_direct_enable"), false);
                            str4 = "umv";
                            try {
                                int iOptInt3 = jSONObject4.optInt("bgp_retry", 3);
                                boolean zM5948a6 = m5948a(jSONObject4.optString("perf_data_upload_enable"), false);
                                if (zM5948a2 != f8339f || zM5948a3 != f8340g || iOptInt != f8338e || iOptInt2 != f8358y || zM5948a4 != f8341h || zM5948a5 != f8342i || iOptInt3 != f8359z || zM5948a6 != f8343j) {
                                    f8339f = zM5948a2;
                                    f8340g = zM5948a3;
                                    f8338e = iOptInt;
                                    f8358y = iOptInt2;
                                    f8341h = zM5948a4;
                                    f8342i = zM5948a5;
                                    f8359z = iOptInt3;
                                    f8343j = zM5948a6;
                                    if (context != null) {
                                        SharedPreferences.Editor editorM6338a2 = C4201dd.m6338a(context, "open_common");
                                        C4201dd.m6346a(editorM6338a2, "a13", zM5948a2);
                                        C4201dd.m6346a(editorM6338a2, "a6", zM5948a4);
                                        C4201dd.m6346a(editorM6338a2, "a7", zM5948a3);
                                        C4201dd.m6343a(editorM6338a2, "a8", iOptInt);
                                        C4201dd.m6343a(editorM6338a2, "a9", iOptInt2);
                                        C4201dd.m6346a(editorM6338a2, "a10", zM5948a5);
                                        C4201dd.m6343a(editorM6338a2, "a11", iOptInt3);
                                        C4201dd.m6346a(editorM6338a2, "a12", zM5948a6);
                                        C4201dd.m6341a(editorM6338a2);
                                    }
                                }
                                C4215dr.m6452a();
                                C4215dr.m6452a();
                                C4215dr.m6452a();
                                C4215dr.m6452a();
                                C4215dr.m6452a();
                            } catch (Throwable th7) {
                                th = th7;
                                C4194cx.m6297a(th, "AuthConfigManager", "load 17S");
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str4 = "umv";
                            C4194cx.m6297a(th, "AuthConfigManager", "load 17S");
                            if (C4174cd.m6160a(jSONObject, "15K")) {
                            }
                            if (C4174cd.m6160a(jSONObject, "183")) {
                            }
                            if (C4174cd.m6160a(jSONObject, "17I")) {
                            }
                            if (C4174cd.m6160a(jSONObject, "1A4")) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str3 = "ust";
                        str4 = "umv";
                        C4194cx.m6297a(th, "AuthConfigManager", "load 17S");
                        if (C4174cd.m6160a(jSONObject, "15K")) {
                        }
                        if (C4174cd.m6160a(jSONObject, "183")) {
                        }
                        if (C4174cd.m6160a(jSONObject, "17I")) {
                        }
                        if (C4174cd.m6160a(jSONObject, "1A4")) {
                        }
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                str2 = "ustv";
            }
        }
        if (C4174cd.m6160a(jSONObject, "15K")) {
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject("15K");
                if (jSONObject5 != null) {
                    boolean zM5948a7 = m5948a(jSONObject5.optString("ucf"), f.f8388a);
                    boolean zM5948a8 = m5948a(jSONObject5.optString("fsv2"), f.f8389b);
                    boolean zM5948a9 = m5948a(jSONObject5.optString("usc"), f.f8390c);
                    String str6 = str4;
                    int iOptInt4 = jSONObject5.optInt(str6, f.f8391d);
                    String str7 = str3;
                    boolean zM5948a10 = m5948a(jSONObject5.optString(str7), f.f8392e);
                    String str8 = str2;
                    int iOptInt5 = jSONObject5.optInt(str8, f.f8393f);
                    if (zM5948a7 == f.f8388a && zM5948a8 == f.f8389b && zM5948a9 == f.f8390c && iOptInt4 == f.f8391d && zM5948a10 == f.f8392e && iOptInt5 == f.f8391d) {
                        context2 = context;
                    } else {
                        f.f8388a = zM5948a7;
                        f.f8389b = zM5948a8;
                        f.f8390c = zM5948a9;
                        f.f8391d = iOptInt4;
                        f.f8392e = zM5948a10;
                        f.f8393f = iOptInt5;
                        context2 = context;
                        try {
                            SharedPreferences.Editor editorM6338a3 = C4201dd.m6338a(context2, "open_common");
                            C4201dd.m6346a(editorM6338a3, "ucf", f.f8388a);
                            C4201dd.m6346a(editorM6338a3, "fsv2", f.f8389b);
                            C4201dd.m6346a(editorM6338a3, "usc", f.f8390c);
                            C4201dd.m6343a(editorM6338a3, str6, f.f8391d);
                            C4201dd.m6346a(editorM6338a3, str7, f.f8392e);
                            C4201dd.m6343a(editorM6338a3, str8, f.f8393f);
                            C4201dd.m6341a(editorM6338a3);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable th11) {
                context2 = context;
                C4194cx.m6297a(th11, "AuthConfigManager", "load 15K");
            }
        }
        if (C4174cd.m6160a(jSONObject, "183")) {
            try {
                C4214dq.m6431a(c4173cc, jSONObject.getJSONObject("183"));
            } catch (Throwable th12) {
                C4194cx.m6297a(th12, "AuthConfigManager", "load 183");
            }
        }
        if (C4174cd.m6160a(jSONObject, "17I")) {
            try {
                JSONObject jSONObject6 = jSONObject.getJSONObject("17I");
                boolean zM5948a11 = m5948a(jSONObject6.optString("na"), false);
                boolean zM5948a12 = m5948a(jSONObject6.optString("aa"), false);
                C4183cm.f8602d = zM5948a11;
                C4183cm.f8603e = zM5948a12;
                SharedPreferences.Editor editorM6338a4 = C4201dd.m6338a(context2, "open_common");
                C4201dd.m6346a(editorM6338a4, "a4", zM5948a11);
                C4201dd.m6346a(editorM6338a4, "a5", zM5948a12);
                C4201dd.m6341a(editorM6338a4);
            } catch (Throwable th13) {
                C4194cx.m6297a(th13, "AuthConfigManager", "load 17I");
            }
        }
        if (C4174cd.m6160a(jSONObject, "1A4")) {
            try {
                JSONObject jSONObject7 = jSONObject.getJSONObject("1A4");
                String strOptString = jSONObject7.optString("ada");
                boolean zM5948a13 = m5948a(strOptString, C4176cf.f8565c);
                long jOptLong = jSONObject7.optLong("iv", C4176cf.f8563a);
                C4176cf.f8566d = zM5948a13;
                C4176cf.f8564b = jOptLong;
                SharedPreferences.Editor editorM6338a5 = C4201dd.m6338a(context2, "open_common");
                C4201dd.m6345a(editorM6338a5, "a16", strOptString);
                C4201dd.m6344a(editorM6338a5, "a17", jOptLong);
                C4201dd.m6341a(editorM6338a5);
            } catch (Throwable th14) {
                C4194cx.m6297a(th14, "AuthConfigManager", "load 1A4");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5936a(Context context, C4173cc c4173cc, Throwable th) {
        m5933a(context, c4173cc, th.getMessage());
    }

    /* JADX INFO: renamed from: a */
    public static void m5943a(String str, boolean z, boolean z2, boolean z3) {
        if (TextUtils.isEmpty(str) || f8336c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("downLevel", String.valueOf(z));
        map.put("ant", C4165bv.m6045m(f8336c) == 0 ? "0" : "1");
        if (z3) {
            map.put("type", z ? f8346m : f8347n);
        } else {
            map.put("type", z ? f8344k : f8345l);
        }
        map.put("status", z2 ? "0" : "1");
        String string = new JSONObject((Map<?, ?>) map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            C4224ea c4224ea = new C4224ea(f8336c, "core", "2.0", "O002");
            c4224ea.m6531a(string);
            C4225eb.m6537a(c4224ea, f8336c);
        } catch (C4160bq unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5939a(C4215dr.c cVar) {
        if (cVar == null || f8336c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", cVar.f8814c);
        map.put("hostname", cVar.f8816e);
        map.put(FileProvider.ATTR_PATH, cVar.f8815d);
        map.put("csid", cVar.f8812a);
        map.put("degrade", String.valueOf(cVar.f8813b.m6517a()));
        map.put("errorcode", String.valueOf(cVar.f8824m));
        map.put("errorsubcode", String.valueOf(cVar.f8825n));
        map.put("connecttime", String.valueOf(cVar.f8819h));
        map.put("writetime", String.valueOf(cVar.f8820i));
        map.put("readtime", String.valueOf(cVar.f8821j));
        map.put("datasize", String.valueOf(cVar.f8823l));
        map.put("totaltime", String.valueOf(cVar.f8817f));
        String string = new JSONObject((Map<?, ?>) map).toString();
        "--埋点--".concat(String.valueOf(string));
        C4215dr.m6452a();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            C4224ea c4224ea = new C4224ea(f8336c, "core", "2.0", "O008");
            c4224ea.m6531a(string);
            C4225eb.m6537a(c4224ea, f8336c);
        } catch (C4160bq unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5933a(Context context, C4173cc c4173cc, String str) {
        HashMap map = new HashMap();
        map.put("amap_sdk_auth_fail", "1");
        map.put("amap_sdk_auth_fail_type", str);
        map.put("amap_sdk_name", c4173cc.m6130b());
        map.put("amap_sdk_version", c4173cc.m6132d());
        String string = new JSONObject((Map<?, ?>) map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            C4224ea c4224ea = new C4224ea(context, "core", "2.0", "O001");
            c4224ea.m6531a(string);
            C4225eb.m6537a(c4224ea, context);
        } catch (C4160bq unused) {
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bs$c */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class c extends AbstractC4213dp {

        /* JADX INFO: renamed from: d */
        public String f8377d;

        /* JADX INFO: renamed from: e */
        public Map<String, String> f8378e;

        /* JADX INFO: renamed from: f */
        public String f8379f;

        /* JADX INFO: renamed from: g */
        public String f8380g;

        /* JADX INFO: renamed from: h */
        public String f8381h;

        public c(Context context, C4173cc c4173cc, String str, String str2, String str3, String str4) {
            super(context, c4173cc);
            this.f8377d = str;
            this.f8378e = null;
            this.f8379f = str2;
            this.f8380g = str3;
            this.f8381h = str4;
            m6498a(AbstractC4218du.c.HTTPS);
            m6496a(AbstractC4218du.a.FIX);
        }

        @Override // com.amap.api.col.p094s.AbstractC4218du
        /* JADX INFO: renamed from: f */
        public final Map<String, String> mo5706f() {
            if (TextUtils.isEmpty(this.f8381h)) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("host", this.f8381h);
            return map;
        }

        @Override // com.amap.api.col.p094s.AbstractC4218du
        /* JADX INFO: renamed from: h */
        public final String mo5711h() {
            return m5978a("https://restsdk.amap.com/v3/iasdkauth", this.f8379f);
        }

        @Override // com.amap.api.col.p094s.AbstractC4168by, com.amap.api.col.p094s.AbstractC4218du
        /* JADX INFO: renamed from: a */
        public final String mo5979a() {
            return m5978a("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.f8380g);
        }

        /* JADX INFO: renamed from: a */
        public static String m5978a(String str, String str2) {
            try {
                return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
            } catch (Throwable unused) {
                return str;
            }
        }

        @Override // com.amap.api.col.p094s.AbstractC4213dp
        /* JADX INFO: renamed from: d */
        public final String mo5981d() {
            return DXMonitorConstant.DX_MONITOR_VERSION;
        }

        @Override // com.amap.api.col.p094s.AbstractC4218du
        /* JADX INFO: renamed from: i */
        public final String mo5982i() {
            if (!TextUtils.isEmpty(this.f8381h)) {
                return this.f8381h;
            }
            return super.mo5982i();
        }

        @Override // com.amap.api.col.p094s.AbstractC4213dp
        /* JADX INFO: renamed from: b */
        public final byte[] mo5980b() {
            String strM6048p = C4165bv.m6048p(((AbstractC4213dp) this).f8764a);
            if (!TextUtils.isEmpty(strM6048p)) {
                strM6048p = C4169bz.m6091a(new StringBuilder(strM6048p).reverse().toString());
            }
            HashMap map = new HashMap();
            map.put("authkey", TextUtils.isEmpty(this.f8377d) ? "" : this.f8377d);
            map.put("plattype", "android");
            map.put("ccver", "1");
            map.put(InnoMain.INNO_KEY_PRODUCT, ((AbstractC4213dp) this).f8765b.m6130b());
            map.put("version", ((AbstractC4213dp) this).f8765b.m6131c());
            map.put("output", "json");
            StringBuilder sb = new StringBuilder();
            sb.append(Build.VERSION.SDK_INT);
            map.put("androidversion", sb.toString());
            map.put("deviceId", strM6048p);
            map.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map2 = this.f8378e;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.f8378e);
            }
            map.put("abitype", C4174cd.m6150a(((AbstractC4213dp) this).f8764a));
            map.put("ext", ((AbstractC4213dp) this).f8765b.m6133e());
            return C4174cd.m6162a(C4174cd.m6152a(map));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5946a() {
        e eVarM5930a;
        if (f8336c != null) {
            m5972h();
            if (!m5957b()) {
                return false;
            }
            if (m5974i()) {
                return true;
            }
        }
        return f8348o && (eVarM5930a = m5930a(f8336c, "IPV6_CONFIG_NAME", "open_common")) != null && eVarM5930a.m5987a() < 5;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m5949a(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    /* JADX INFO: renamed from: h */
    public static void m5972h() {
        try {
            Context context = f8336c;
            if (context != null) {
                String strM6047o = C4165bv.m6047o(context);
                if (!TextUtils.isEmpty(f8351r) && !TextUtils.isEmpty(strM6047o) && f8351r.equals(strM6047o) && System.currentTimeMillis() - f8352s < 60000) {
                    return;
                }
                if (!TextUtils.isEmpty(strM6047o)) {
                    f8351r = strM6047o;
                }
            } else if (System.currentTimeMillis() - f8352s < 10000) {
                return;
            }
            f8352s = System.currentTimeMillis();
            f8350q.clear();
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        InetAddress address = it.next().getAddress();
                        if (address instanceof Inet6Address) {
                            if (!m5949a((Inet6Address) address)) {
                                i |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!m5949a(inet4Address) && !inet4Address.getHostAddress().startsWith(C4174cd.m6167c("FMTkyLjE2OC40My4"))) {
                                i |= 1;
                            }
                        }
                    }
                    if (i != 0) {
                        if (displayName != null && displayName.startsWith("wlan")) {
                            f8350q.put("WIFI", Integer.valueOf(i));
                        } else if (displayName != null && displayName.startsWith("rmnet")) {
                            f8350q.put("MOBILE", Integer.valueOf(i));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "at", "ipstack");
        }
    }

    /* JADX INFO: renamed from: i */
    public static boolean m5974i() {
        Integer num;
        Context context = f8336c;
        if (context == null) {
            return false;
        }
        String strM6047o = C4165bv.m6047o(context);
        return (TextUtils.isEmpty(strM6047o) || (num = f8350q.get(strM6047o.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m5957b() {
        Integer num;
        Context context = f8336c;
        if (context == null) {
            return false;
        }
        String strM6047o = C4165bv.m6047o(context);
        return (TextUtils.isEmpty(strM6047o) || (num = f8350q.get(strM6047o.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static void m5959c() {
        try {
            e eVarM5930a = m5930a(f8336c, "IPV6_CONFIG_NAME", "open_common");
            String strM6149a = C4174cd.m6149a(System.currentTimeMillis(), "yyyyMMdd");
            if (!strM6149a.equals(eVarM5930a.f8386b)) {
                eVarM5930a.m5988a(strM6149a);
                eVarM5930a.f8387c.set(0);
            }
            eVarM5930a.f8387c.incrementAndGet();
            m5937a(f8336c, "IPV6_CONFIG_NAME", "open_common", eVarM5930a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m5954b(Context context) {
        if (context == null) {
            return;
        }
        f8348o = C4201dd.m6347a(context, "open_common", "a2", true);
    }

    /* JADX INFO: renamed from: c */
    public static void m5960c(Context context) {
        if (context == null) {
            return;
        }
        f8339f = C4201dd.m6347a(context, "open_common", "a13", true);
        f8341h = C4201dd.m6347a(context, "open_common", "a6", true);
        f8340g = C4201dd.m6347a(context, "open_common", "a7", false);
        f8338e = C4201dd.m6336a(context, "open_common", "a8", 5000);
        f8358y = C4201dd.m6336a(context, "open_common", "a9", 3);
        f8342i = C4201dd.m6347a(context, "open_common", "a10", false);
        f8359z = C4201dd.m6336a(context, "open_common", "a11", 3);
        f8343j = C4201dd.m6347a(context, "open_common", "a12", false);
    }

    /* JADX INFO: renamed from: a */
    public static void m5937a(Context context, String str, String str2, e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.f8385a)) {
            return;
        }
        String strM5989b = eVar.m5989b();
        if (TextUtils.isEmpty(strM5989b) || context == null) {
            return;
        }
        SharedPreferences.Editor editorM6338a = C4201dd.m6338a(context, str2);
        editorM6338a.putString(str, strM5989b);
        C4201dd.m6341a(editorM6338a);
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bs$e */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class e {

        /* JADX INFO: renamed from: a */
        public String f8385a;

        /* JADX INFO: renamed from: b */
        public String f8386b;

        /* JADX INFO: renamed from: c */
        public AtomicInteger f8387c;

        public e(String str, String str2, int i) {
            this.f8385a = str;
            this.f8386b = str2;
            this.f8387c = new AtomicInteger(i);
        }

        /* JADX INFO: renamed from: a */
        public final void m5988a(String str) {
            this.f8386b = str;
        }

        /* JADX INFO: renamed from: a */
        public final int m5987a() {
            AtomicInteger atomicInteger = this.f8387c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        /* JADX INFO: renamed from: b */
        public final String m5989b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.f8385a);
                jSONObject.put("f", this.f8386b);
                jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, this.f8387c.get());
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "";
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m5984b(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                return new e(jSONObject.optString("a"), jSONObject.optString("f"), jSONObject.optInt(IAdInterListener.AdReqParam.HEIGHT));
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m5962d() {
        if (f8337d) {
            return;
        }
        try {
            Context context = f8336c;
            if (context == null) {
                return;
            }
            f8337d = true;
            C4167bx.m6077a().m6082a(context);
            m5954b(context);
            m5960c(context);
            f.f8388a = C4201dd.m6347a(context, "open_common", "ucf", f.f8388a);
            f.f8389b = C4201dd.m6347a(context, "open_common", "fsv2", f.f8389b);
            f.f8390c = C4201dd.m6347a(context, "open_common", "usc", f.f8390c);
            f.f8391d = C4201dd.m6336a(context, "open_common", "umv", f.f8391d);
            f.f8392e = C4201dd.m6347a(context, "open_common", "ust", f.f8392e);
            f.f8393f = C4201dd.m6336a(context, "open_common", "ustv", f.f8393f);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.s.bs$d */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class d {

        /* JADX INFO: renamed from: a */
        public C4173cc f8382a;

        /* JADX INFO: renamed from: b */
        public String f8383b;

        /* JADX INFO: renamed from: c */
        public a f8384c;

        public d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m5931a(String str) {
        d dVar;
        if (!f8355v.containsKey(str) || (dVar = f8355v.get(str)) == null) {
            return null;
        }
        return dVar.f8383b;
    }

    /* JADX INFO: renamed from: b */
    public static C4173cc m5951b(String str) {
        d dVar = f8355v.get(str);
        if (dVar != null) {
            return dVar.f8382a;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m5958c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str + ";15K;16H;17I;1A4;17S;183";
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m5934a(Context context, C4173cc c4173cc, String str, a aVar) {
        if (context == null || c4173cc == null) {
            return;
        }
        try {
            if (f8336c == null) {
                f8336c = context.getApplicationContext();
            }
            String strM6130b = c4173cc.m6130b();
            if (TextUtils.isEmpty(strM6130b)) {
                return;
            }
            m5938a(c4173cc);
            if (f8355v == null) {
                f8355v = new ConcurrentHashMap<>(8);
            }
            if (f8354u == null) {
                f8354u = new ConcurrentHashMap<>(8);
            }
            if (f8353t == null) {
                f8353t = new ConcurrentHashMap<>(8);
            }
            if (!f8355v.containsKey(strM6130b)) {
                d dVar = new d((byte) 0);
                dVar.f8382a = c4173cc;
                dVar.f8383b = str;
                dVar.f8384c = aVar;
                f8355v.put(strM6130b, dVar);
                f8353t.put(strM6130b, new g(Long.valueOf(C4201dd.m6337a(f8336c, "open_common", strM6130b, 0L)), C4201dd.m6350b(f8336c, "open_common", strM6130b + "lct-info", "")));
                m5963d(f8336c);
                m5966e(f8336c);
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "at", "rglc");
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m5947a(String str, long j) {
        boolean z = false;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            g gVarM5968f = m5968f(str);
            long jLongValue = 0;
            if (j != (gVarM5968f != null ? gVarM5968f.f8394a : 0L)) {
                if (f8354u != null && f8354u.containsKey(str)) {
                    jLongValue = f8354u.get(str).longValue();
                }
                if (SystemClock.elapsedRealtime() - jLongValue > 30000) {
                    z = true;
                }
            }
        } catch (Throwable unused) {
        }
        return z;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m5956b(String str, boolean z) {
        m5942a(str, z, (String) null, (String) null, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m5942a(final String str, boolean z, final String str2, final String str3, final String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (f8354u == null) {
                f8354u = new ConcurrentHashMap<>(8);
            }
            f8354u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (f8355v == null) {
                return;
            }
            if (f8355v.containsKey(str)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z) {
                    C4214dq.m6438a(true, str);
                }
                C4242es.m6581a().m6585b(new AbstractRunnableC4243et() { // from class: com.amap.api.col.s.bs.1
                    @Override // com.amap.api.col.p094s.AbstractRunnableC4243et
                    /* JADX INFO: renamed from: a */
                    public final void mo5975a() {
                        d dVar = (d) C4162bs.f8355v.get(str);
                        if (dVar == null) {
                            return;
                        }
                        a aVar = dVar.f8384c;
                        b bVarM5929a = C4162bs.m5929a(C4162bs.f8336c, dVar.f8382a, dVar.f8383b, str2, str3, str4);
                        if (bVarM5929a == null || aVar == null) {
                            return;
                        }
                        aVar.mo5976a(bVarM5929a);
                    }
                });
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "at", "lca");
        }
    }

    /* JADX INFO: renamed from: d */
    public static synchronized boolean m5964d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (f8355v == null) {
                return false;
            }
            if (f8354u == null) {
                f8354u = new ConcurrentHashMap<>(8);
            }
            if (f8355v.containsKey(str) && !f8354u.containsKey(str)) {
                f8354u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                return true;
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "at", "cslct");
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized void m5967e(String str) {
        if (f8354u == null) {
            return;
        }
        if (f8354u.containsKey(str)) {
            f8354u.remove(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static synchronized g m5968f(String str) {
        try {
            if (f8353t == null) {
                f8353t = new ConcurrentHashMap<>(8);
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "at", "glcut");
        }
        if (f8353t.containsKey(str)) {
            return f8353t.get(str);
        }
        return new g(0L, "");
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m5940a(String str, long j, String str2) {
        try {
            if (f8355v != null && f8355v.containsKey(str)) {
                if (f8353t == null) {
                    f8353t = new ConcurrentHashMap<>(8);
                }
                f8353t.put(str, new g(Long.valueOf(j), str2));
                Context context = f8336c;
                if (context != null) {
                    SharedPreferences.Editor editorM6338a = C4201dd.m6338a(context, "open_common");
                    C4201dd.m6344a(editorM6338a, str, j);
                    C4201dd.m6345a(editorM6338a, str + "lct-info", str2);
                    C4201dd.m6341a(editorM6338a);
                }
            }
        } catch (Throwable th) {
            C4194cx.m6297a(th, "at", "ucut");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5938a(C4173cc c4173cc) {
        if (c4173cc != null) {
            try {
                if (TextUtils.isEmpty(c4173cc.m6130b())) {
                    return;
                }
                String strM6132d = c4173cc.m6132d();
                if (TextUtils.isEmpty(strM6132d)) {
                    strM6132d = c4173cc.m6131c();
                }
                if (TextUtils.isEmpty(strM6132d)) {
                    return;
                }
                C4183cm.m6235a(c4173cc.m6130b(), strM6132d);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m5963d(Context context) {
        try {
            if (f8356w) {
                return;
            }
            C4183cm.f8602d = C4201dd.m6347a(context, "open_common", "a4", true);
            C4183cm.f8603e = C4201dd.m6347a(context, "open_common", "a5", true);
            f8356w = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m5966e(Context context) {
        try {
            if (f8357x) {
                return;
            }
            C4176cf.f8566d = m5948a(C4201dd.m6350b(context, "open_common", "a16", ""), true);
            C4176cf.f8564b = C4201dd.m6337a(context, "open_common", "a17", C4176cf.f8563a);
            f8357x = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5945a(boolean z, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            C4215dr.m6452a();
            if (f8339f || z) {
                if ((f8342i || !z) && !TextUtils.isEmpty(str)) {
                    if (!z) {
                        if (f8329A.get(str) != null) {
                            return;
                        }
                        f8329A.put(str, Boolean.TRUE);
                        m5941a(m5952b(str, "a14"), "open_common");
                        return;
                    }
                    if (f8330B.get(str) != null) {
                        return;
                    }
                    f8330B.put(str, Boolean.TRUE);
                    m5941a(m5952b(str, "a15"), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5941a(String str, String str2) {
        e eVarM5930a = m5930a(f8336c, str, str2);
        String strM6149a = C4174cd.m6149a(System.currentTimeMillis(), "yyyyMMdd");
        if (!strM6149a.equals(eVarM5930a.f8386b)) {
            eVarM5930a.m5988a(strM6149a);
            eVarM5930a.f8387c.set(0);
        }
        eVarM5930a.f8387c.incrementAndGet();
        m5937a(f8336c, str, str2, eVarM5930a);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m5971g(String str) {
        e eVarM5930a;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (f8339f && f8329A.get(str) == null) {
                Context context = f8336c;
                if (context == null || (eVarM5930a = m5930a(context, m5952b(str, "a14"), "open_common")) == null) {
                    return true;
                }
                if (eVarM5930a.m5987a() < f8358y) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m5973h(String str) {
        e eVarM5930a;
        try {
            if (!TextUtils.isEmpty(str) && f8342i && f8330B.get(str) == null) {
                Context context = f8336c;
                if (context == null || (eVarM5930a = m5930a(context, m5952b(str, "a15"), "open_common")) == null) {
                    return true;
                }
                if (eVarM5930a.m5987a() < f8359z) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static String m5952b(String str, String str2) {
        return str2 + "_" + C4169bz.m6092a(str.getBytes());
    }

    /* JADX INFO: renamed from: b */
    public static void m5955b(C4215dr.c cVar) {
        synchronized (f8331C) {
            boolean z = false;
            for (int i = 0; i < f8331C.size(); i++) {
                try {
                    C4215dr.a aVar = f8331C.get(i);
                    if (cVar.f8814c.equals(aVar.f8801b) && cVar.f8815d.equals(aVar.f8804e)) {
                        int i2 = cVar.f8824m;
                        int i3 = aVar.f8805f;
                        if (i2 == i3) {
                            z = true;
                            if (i3 == 1) {
                                aVar.f8808i = ((((long) aVar.f8809j.get()) * aVar.f8808i) + cVar.f8817f) / ((long) (aVar.f8809j.get() + 1));
                            }
                            aVar.f8809j.getAndIncrement();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z) {
                f8331C.add(new C4215dr.a(cVar));
            }
            C4215dr.m6452a();
        }
    }

    /* JADX INFO: renamed from: e */
    public static C4215dr.a m5965e() {
        if (f8332D) {
            return null;
        }
        synchronized (f8331C) {
            try {
                if (f8332D) {
                    return null;
                }
                Collections.sort(f8331C);
                if (f8331C.size() <= 0) {
                    return null;
                }
                C4215dr.a aVarClone = f8331C.get(0).clone();
                f8332D = true;
                return aVarClone;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m5944a(boolean z, C4215dr.a aVar) {
        if (!f8332D || aVar == null) {
            return;
        }
        synchronized (f8331C) {
            if (z) {
                try {
                    Iterator<C4215dr.a> it = f8331C.iterator();
                    while (it.hasNext()) {
                        C4215dr.a next = it.next();
                        if (next.f8801b.equals(aVar.f8801b) && next.f8804e.equals(aVar.f8804e) && next.f8805f == aVar.f8805f) {
                            if (next.f8809j == aVar.f8809j) {
                                it.remove();
                                C4215dr.m6452a();
                            } else {
                                next.f8809j.set(next.f8809j.get() - aVar.f8809j.get());
                                C4215dr.m6452a();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            f8332D = false;
            C4215dr.m6452a();
            for (C4215dr.a aVar2 : f8331C) {
                String str = aVar2.f8804e;
                Objects.toString(aVar2.f8809j);
                C4215dr.m6452a();
            }
            C4215dr.m6452a();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m5961c(C4215dr.c cVar) {
        if (cVar != null && f8343j) {
            synchronized (f8333E) {
                f8333E.offer(cVar);
                C4215dr.m6452a();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static C4215dr.c m5969f() {
        synchronized (f8333E) {
            try {
                C4215dr.c cVarPoll = f8333E.poll();
                if (cVarPoll != null) {
                    return cVarPoll;
                }
                return null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0031 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0033  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized e m5930a(Context context, String str, String str2) {
        e eVar;
        if (!TextUtils.isEmpty(str)) {
            for (int i = 0; i < f8349p.size(); i++) {
                eVar = f8349p.get(i);
                if (eVar != null && str.equals(eVar.f8385a)) {
                    break;
                }
            }
            eVar = null;
            if (eVar == null) {
                return eVar;
            }
            if (context == null) {
                return null;
            }
            e eVarM5984b = e.m5984b(C4201dd.m6350b(context, str2, str, ""));
            String strM6149a = C4174cd.m6149a(System.currentTimeMillis(), "yyyyMMdd");
            if (eVarM5984b == null) {
                eVarM5984b = new e(str, strM6149a, 0);
            }
            if (!strM6149a.equals(eVarM5984b.f8386b)) {
                eVarM5984b.m5988a(strM6149a);
                eVarM5984b.f8387c.set(0);
            }
            f8349p.add(eVarM5984b);
            return eVarM5984b;
        }
        eVar = null;
        if (eVar == null) {
        }
    }
}
