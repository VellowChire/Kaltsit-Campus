package com.amap.api.col.p0933l;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.col.p0933l.AbstractC4020ia;
import com.amap.api.col.p0933l.C4016hx;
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

/* JADX INFO: renamed from: com.amap.api.col.3l.fh */
/* JADX INFO: compiled from: AuthConfigManager.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3946fh {

    /* JADX INFO: renamed from: D */
    public static volatile boolean f6692D = false;

    /* JADX INFO: renamed from: a */
    public static int f6694a = -1;

    /* JADX INFO: renamed from: b */
    public static String f6695b = "";

    /* JADX INFO: renamed from: c */
    public static Context f6696c = null;

    /* JADX INFO: renamed from: k */
    public static String f6704k = "6";

    /* JADX INFO: renamed from: l */
    public static String f6705l = "4";

    /* JADX INFO: renamed from: m */
    public static String f6706m = "9";

    /* JADX INFO: renamed from: n */
    public static String f6707n = "8";

    /* JADX INFO: renamed from: o */
    public static volatile boolean f6708o = true;

    /* JADX INFO: renamed from: p */
    public static Vector<e> f6709p = new Vector<>();

    /* JADX INFO: renamed from: q */
    public static Map<String, Integer> f6710q = new HashMap();

    /* JADX INFO: renamed from: r */
    public static String f6711r = null;

    /* JADX INFO: renamed from: s */
    public static long f6712s = 0;

    /* JADX INFO: renamed from: d */
    public static volatile boolean f6697d = false;

    /* JADX INFO: renamed from: t */
    public static volatile ConcurrentHashMap<String, g> f6713t = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: u */
    public static volatile ConcurrentHashMap<String, Long> f6714u = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: v */
    public static volatile ConcurrentHashMap<String, d> f6715v = new ConcurrentHashMap<>(8);

    /* JADX INFO: renamed from: w */
    public static boolean f6716w = false;

    /* JADX INFO: renamed from: x */
    public static boolean f6717x = false;

    /* JADX INFO: renamed from: e */
    public static int f6698e = 5000;

    /* JADX INFO: renamed from: f */
    public static boolean f6699f = true;

    /* JADX INFO: renamed from: g */
    public static boolean f6700g = false;

    /* JADX INFO: renamed from: y */
    public static int f6718y = 3;

    /* JADX INFO: renamed from: h */
    public static boolean f6701h = true;

    /* JADX INFO: renamed from: i */
    public static boolean f6702i = false;

    /* JADX INFO: renamed from: z */
    public static int f6719z = 3;

    /* JADX INFO: renamed from: j */
    public static boolean f6703j = false;

    /* JADX INFO: renamed from: A */
    public static ConcurrentHashMap<String, Boolean> f6689A = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: B */
    public static ConcurrentHashMap<String, Boolean> f6690B = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: C */
    public static ArrayList<C4016hx.a> f6691C = new ArrayList<>();

    /* JADX INFO: renamed from: E */
    public static Queue<C4016hx.c> f6693E = new LinkedList();

    /* JADX INFO: renamed from: com.amap.api.col.3l.fh$a */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo4346a(b bVar);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fh$f */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class f {

        /* JADX INFO: renamed from: a */
        public static boolean f6748a = true;

        /* JADX INFO: renamed from: b */
        public static boolean f6749b = false;

        /* JADX INFO: renamed from: c */
        public static boolean f6750c = true;

        /* JADX INFO: renamed from: d */
        public static int f6751d = 0;

        /* JADX INFO: renamed from: e */
        public static boolean f6752e = false;

        /* JADX INFO: renamed from: f */
        public static int f6753f;
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fh$g */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class g {

        /* JADX INFO: renamed from: a */
        public long f6754a;

        /* JADX INFO: renamed from: b */
        public String f6755b;

        public g(Long l, String str) {
            this.f6754a = 0L;
            this.f6755b = "";
            this.f6754a = l.longValue();
            this.f6755b = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4307a(Context context, String str) {
        C3945fg.m4285a(context, str);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fh$b */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class b {

        /* JADX INFO: renamed from: a */
        @Deprecated
        public JSONObject f6724a;

        /* JADX INFO: renamed from: b */
        @Deprecated
        public JSONObject f6725b;

        /* JADX INFO: renamed from: c */
        public String f6726c;

        /* JADX INFO: renamed from: d */
        public int f6727d = -1;

        /* JADX INFO: renamed from: e */
        public long f6728e = 0;

        /* JADX INFO: renamed from: f */
        public JSONObject f6729f;

        /* JADX INFO: renamed from: g */
        public a f6730g;

        /* JADX INFO: renamed from: h */
        public C25887b f6731h;

        /* JADX INFO: renamed from: i */
        public boolean f6732i;

        /* JADX INFO: renamed from: com.amap.api.col.3l.fh$b$a */
        /* JADX INFO: compiled from: AuthConfigManager.java */
        public static class a {

            /* JADX INFO: renamed from: a */
            public boolean f6733a;

            /* JADX INFO: renamed from: b */
            public boolean f6734b;

            /* JADX INFO: renamed from: c */
            public JSONObject f6735c;
        }

        /* JADX INFO: renamed from: com.amap.api.col.3l.fh$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: AuthConfigManager.java */
        public static class C25887b {

            /* JADX INFO: renamed from: a */
            public boolean f6736a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4319a(String str, boolean z) {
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
    public static b m4298a(Context context, C3956fr c3956fr, String str, Map<String, String> map) {
        return m4321b(context, c3956fr, str, map);
    }

    /* JADX INFO: renamed from: b */
    public static b m4321b(Context context, C3956fr c3956fr, String str, Map<String, String> map) {
        return m4299a(context, c3956fr, str, map, null, null, null);
    }

    /* JADX INFO: renamed from: a */
    public static b m4297a(Context context, C3956fr c3956fr, String str, String str2, String str3, String str4) {
        return m4299a(context, c3956fr, str, null, str2, str3, str4);
    }

    /* JADX INFO: renamed from: a */
    public static void m4302a(Context context) {
        if (context != null) {
            f6696c = context.getApplicationContext();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x019f  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b m4299a(Context context, C3956fr c3956fr, String str, Map<String, String> map, String str2, String str3, String str4) {
        String str5;
        String str6;
        String str7;
        String str8;
        String strM4329c;
        C4021ib c4021ibM4966a;
        byte[] bArr;
        Object obj;
        Object obj2;
        b bVar;
        b bVar2;
        String str9;
        String str10;
        boolean zIsEmpty;
        String str11;
        b bVar3;
        Object obj3 = "result";
        String str12 = "ver";
        String str13 = ApiConstants.ApiField.INFO;
        b bVar4 = new b();
        bVar4.f6729f = new JSONObject();
        if (context != null) {
            f6696c = context.getApplicationContext();
        }
        m4336e();
        String strM4528a = null;
        try {
            m4309a(c3956fr);
            new C4012ht();
            zIsEmpty = TextUtils.isEmpty(str);
            try {
                if (zIsEmpty) {
                    strM4329c = str;
                } else {
                    try {
                        strM4329c = m4329c(str);
                    } catch (C3944ff e2) {
                        e = e2;
                        throw e;
                    } catch (Throwable unused) {
                        throw new C3944ff(AMapException.ERROR_UNKNOWN);
                    }
                }
                try {
                    m4334d(context);
                    m4337e(context);
                    str5 = "result";
                    str11 = strM4329c;
                    bVar3 = bVar4;
                    str6 = "ver";
                    str12 = "at";
                    str7 = "infocode";
                    str8 = ApiConstants.ApiField.INFO;
                    str13 = DinamicConstant.LOWER_PREFIX;
                } catch (C3944ff e3) {
                    e = e3;
                    throw e;
                } catch (Throwable unused2) {
                    throw new C3944ff(AMapException.ERROR_UNKNOWN);
                }
                try {
                    c4021ibM4966a = C4012ht.m4966a(new c(context, c3956fr, str11, map, str2, str3, str4));
                } catch (C3944ff e4) {
                    throw e4;
                } catch (Throwable unused3) {
                    throw new C3944ff(AMapException.ERROR_UNKNOWN);
                }
            } catch (C3944ff e5) {
                e = e5;
                c4021ibM4966a = null;
                bArr = null;
                bVar = obj3;
                bVar.f6726c = e.m4271a();
                m4303a(context, c3956fr, e.m4271a());
                C3987gv.m4783a(c3956fr, "/v3/iasdkauth", e);
                bVar2 = bVar;
                String str14 = strM4329c;
                if (bArr != null) {
                }
            } catch (IllegalBlockSizeException e6) {
                e = e6;
                c4021ibM4966a = null;
                bArr = null;
                obj2 = obj3;
                m4306a(context, c3956fr, e);
                bVar2 = obj2;
                String str142 = strM4329c;
                if (bArr != null) {
                }
            } catch (Throwable th) {
                th = th;
                c4021ibM4966a = null;
                bArr = null;
                obj = obj3;
                C3987gv.m4789b(th, str12, str13);
                m4306a(context, c3956fr, th);
                bVar2 = obj;
                String str1422 = strM4329c;
                if (bArr != null) {
                }
            }
        } catch (C3944ff e7) {
            e = e7;
            str5 = "result";
            str6 = "ver";
            str7 = "infocode";
            str8 = ApiConstants.ApiField.INFO;
            obj3 = bVar4;
            str12 = "at";
            str13 = DinamicConstant.LOWER_PREFIX;
            strM4329c = str;
        } catch (IllegalBlockSizeException e8) {
            e = e8;
            str5 = "result";
            str6 = "ver";
            str7 = "infocode";
            str8 = ApiConstants.ApiField.INFO;
            obj3 = bVar4;
            str12 = "at";
            str13 = DinamicConstant.LOWER_PREFIX;
            strM4329c = str;
        } catch (Throwable th2) {
            th = th2;
            str5 = "result";
            str6 = "ver";
            str7 = "infocode";
            str8 = ApiConstants.ApiField.INFO;
            obj3 = bVar4;
            str12 = "at";
            str13 = DinamicConstant.LOWER_PREFIX;
            strM4329c = str;
        }
        if (zIsEmpty) {
            return bVar3;
        }
        if (c4021ibM4966a != null) {
            try {
                bArr = c4021ibM4966a.f7381a;
                try {
                    try {
                        Map<String, List<String>> map2 = c4021ibM4966a.f7382b;
                        if (map2 != null && map2.containsKey("lct")) {
                            List<String> list = map2.get("lct");
                            List<String> list2 = map2.get("lct-info");
                            bVar3.f6728e = m4296a(list);
                            String strM4324b = m4324b(list2);
                            if (bVar3.f6728e != 0 && c3956fr != null) {
                                String strM4505a = c3956fr.m4505a();
                                if (!TextUtils.isEmpty(strM4505a)) {
                                    m4311a(strM4505a, bVar3.f6728e, strM4324b);
                                }
                            }
                        }
                    } catch (Throwable th3) {
                        th3.printStackTrace();
                        C3987gv.m4789b(th3, str12, "lct");
                    }
                } catch (C3944ff e9) {
                    e = e9;
                    bVar = bVar3;
                    bVar.f6726c = e.m4271a();
                    m4303a(context, c3956fr, e.m4271a());
                    C3987gv.m4783a(c3956fr, "/v3/iasdkauth", e);
                    bVar2 = bVar;
                } catch (IllegalBlockSizeException e10) {
                    e = e10;
                    obj2 = bVar3;
                    m4306a(context, c3956fr, e);
                    bVar2 = obj2;
                } catch (Throwable th4) {
                    th = th4;
                    obj = bVar3;
                    C3987gv.m4789b(th, str12, str13);
                    m4306a(context, c3956fr, th);
                    bVar2 = obj;
                }
            } catch (C3944ff e11) {
                e = e11;
                bArr = null;
                bVar = bVar3;
                bVar.f6726c = e.m4271a();
                m4303a(context, c3956fr, e.m4271a());
                C3987gv.m4783a(c3956fr, "/v3/iasdkauth", e);
                bVar2 = bVar;
            } catch (IllegalBlockSizeException e12) {
                e = e12;
                bArr = null;
                obj2 = bVar3;
                m4306a(context, c3956fr, e);
                bVar2 = obj2;
            } catch (Throwable th5) {
                th = th5;
                bArr = null;
                obj = bVar3;
                C3987gv.m4789b(th, str12, str13);
                m4306a(context, c3956fr, th);
                bVar2 = obj;
            }
        } else {
            bArr = null;
        }
        byte[] bArr2 = new byte[16];
        byte[] bArr3 = new byte[bArr.length - 16];
        System.arraycopy(bArr, 0, bArr2, 0, 16);
        System.arraycopy(bArr, 16, bArr3, 0, bArr.length - 16);
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, C3957fs.m4543c("EQUVT"));
        Cipher cipher = Cipher.getInstance(C3957fs.m4543c("CQUVTL0NCQy9QS0NTNVBhZGRpbmc"));
        cipher.init(2, secretKeySpec, new IvParameterSpec(C3957fs.m4544c()));
        strM4528a = C3957fs.m4528a(cipher.doFinal(bArr3));
        bVar2 = bVar3;
        String str14222 = strM4329c;
        if (bArr != null) {
            return bVar2;
        }
        if (TextUtils.isEmpty(strM4528a)) {
            strM4528a = C3957fs.m4528a(bArr);
        }
        String str15 = strM4528a;
        if (TextUtils.isEmpty(str15)) {
            m4303a(context, c3956fr, "result is null");
        }
        try {
            JSONObject jSONObject = new JSONObject(str15);
            if (jSONObject.has("status")) {
                int i = jSONObject.getInt("status");
                if (i == 1) {
                    f6694a = 1;
                } else if (i == 0) {
                    if (c4021ibM4966a == null) {
                        str9 = "authcsid";
                        str10 = "authgsid";
                    } else {
                        str9 = c4021ibM4966a.f7383c;
                        str10 = c4021ibM4966a.f7384d;
                    }
                    C3957fs.m4531a(context, str9, str10, jSONObject);
                    f6694a = 0;
                    String str16 = str8;
                    if (jSONObject.has(str16)) {
                        f6695b = jSONObject.getString(str16);
                    }
                    String string = "";
                    String str17 = str7;
                    if (jSONObject.has(str17)) {
                        string = jSONObject.getString(str17);
                    }
                    C3987gv.m4785a(c3956fr, "/v3/iasdkauth", f6695b, str10, str9, string);
                    if (f6694a == 0) {
                        bVar2.f6726c = f6695b;
                        return bVar2;
                    }
                }
                String str18 = str6;
                try {
                    if (jSONObject.has(str18)) {
                        bVar2.f6727d = jSONObject.getInt(str18);
                    }
                } catch (Throwable th6) {
                    C3984gs.m4765a(th6, str12, str13);
                }
                String str19 = str5;
                if (C3957fs.m4535a(jSONObject, str19)) {
                    JSONObject jSONObject2 = jSONObject.getJSONObject(str19);
                    m4305a(context, c3956fr, str14222, bVar2, jSONObject2);
                    try {
                        JSONObject jSONObject3 = jSONObject2.getJSONObject("15K");
                        boolean zM4319a = m4319a(jSONObject3.optString("isTargetAble"), false);
                        if (!m4319a(jSONObject3.optString("able"), false)) {
                            C3950fl.m4452a();
                            C3950fl.m4454b(context);
                        } else {
                            C3950fl.m4452a().m4458a(context, zM4319a);
                        }
                    } catch (Throwable unused4) {
                    }
                }
            }
        } catch (Throwable th7) {
            C3984gs.m4765a(th7, str12, str13);
        }
        return bVar2;
    }

    /* JADX INFO: renamed from: b */
    public static String m4324b(List<String> list) {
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
    public static long m4296a(List<String> list) {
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
    public static void m4305a(Context context, C3956fr c3956fr, String str, b bVar, JSONObject jSONObject) throws JSONException {
        String str2;
        String str3;
        String str4;
        boolean zM4319a;
        Context context2;
        String[] strArr;
        b.a aVar = new b.a();
        aVar.f6733a = false;
        aVar.f6734b = false;
        bVar.f6730g = aVar;
        try {
            String[] strArrSplit = str.split(";");
            if (strArrSplit != null && strArrSplit.length > 0) {
                int length = strArrSplit.length;
                int i = 0;
                while (i < length) {
                    String str5 = strArrSplit[i];
                    if (jSONObject.has(str5)) {
                        strArr = strArrSplit;
                        bVar.f6729f.putOpt(str5, jSONObject.get(str5));
                    } else {
                        strArr = strArrSplit;
                    }
                    i++;
                    strArrSplit = strArr;
                }
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "at", "co");
        }
        if (C3957fs.m4535a(jSONObject, "16H")) {
            try {
                bVar.f6732i = m4319a(jSONObject.getJSONObject("16H").optString("able"), false);
            } catch (Throwable th2) {
                C3984gs.m4765a(th2, "AuthConfigManager", "load 16H");
            }
        }
        if (C3957fs.m4535a(jSONObject, "11K")) {
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("11K");
                aVar.f6733a = m4319a(jSONObject2.getString("able"), false);
                if (jSONObject2.has(TLogConstant.TLOG_MODULE_OFF)) {
                    aVar.f6735c = jSONObject2.getJSONObject(TLogConstant.TLOG_MODULE_OFF);
                }
            } catch (Throwable th3) {
                C3984gs.m4765a(th3, "AuthConfigManager", "load 11K");
            }
        }
        if (C3957fs.m4535a(jSONObject, "145")) {
            try {
                bVar.f6724a = jSONObject.getJSONObject("145");
            } catch (Throwable th4) {
                C3984gs.m4765a(th4, "AuthConfigManager", "load 145");
            }
        }
        if (C3957fs.m4535a(jSONObject, "14D")) {
            try {
                bVar.f6725b = jSONObject.getJSONObject("14D");
            } catch (Throwable th5) {
                C3984gs.m4765a(th5, "AuthConfigManager", "load 14D");
            }
        }
        if (C3957fs.m4535a(jSONObject, "151")) {
            try {
                JSONObject jSONObject3 = jSONObject.getJSONObject("151");
                b.C25887b c25887b = new b.C25887b();
                if (jSONObject3 != null) {
                    c25887b.f6736a = m4319a(jSONObject3.optString("able"), false);
                }
                bVar.f6731h = c25887b;
            } catch (Throwable th6) {
                C3984gs.m4765a(th6, "AuthConfigManager", "load 151");
            }
        }
        if (C3957fs.m4535a(jSONObject, "17S")) {
            try {
                JSONObject jSONObject4 = jSONObject.getJSONObject("17S");
                if (jSONObject4 != null && (zM4319a = m4319a(jSONObject4.optString("able"), false)) != f6708o) {
                    f6708o = zM4319a;
                    if (context != null) {
                        SharedPreferences.Editor editorM4888a = C4001hi.m4888a(context, "open_common");
                        C4001hi.m4896a(editorM4888a, "a2", zM4319a);
                        C4001hi.m4891a(editorM4888a);
                    }
                }
                if (jSONObject4 == null) {
                    str2 = "ustv";
                    str3 = "ust";
                    str4 = "umv";
                } else {
                    boolean zM4319a2 = m4319a(jSONObject4.optString("static_enable"), true);
                    boolean zM4319a3 = m4319a(jSONObject4.optString("static_ip_direct_enable"), false);
                    int iOptInt = jSONObject4.optInt("static_timeout", 5) * 1000;
                    int iOptInt2 = jSONObject4.optInt("static_retry", 3);
                    str2 = "ustv";
                    try {
                        boolean zM4319a4 = m4319a(jSONObject4.optString("bgp_enable"), true);
                        str3 = "ust";
                        try {
                            boolean zM4319a5 = m4319a(jSONObject4.optString("bgp_ip_direct_enable"), false);
                            str4 = "umv";
                            try {
                                int iOptInt3 = jSONObject4.optInt("bgp_retry", 3);
                                boolean zM4319a6 = m4319a(jSONObject4.optString("perf_data_upload_enable"), false);
                                if (zM4319a2 != f6699f || zM4319a3 != f6700g || iOptInt != f6698e || iOptInt2 != f6718y || zM4319a4 != f6701h || zM4319a5 != f6702i || iOptInt3 != f6719z || zM4319a6 != f6703j) {
                                    f6699f = zM4319a2;
                                    f6700g = zM4319a3;
                                    f6698e = iOptInt;
                                    f6718y = iOptInt2;
                                    f6701h = zM4319a4;
                                    f6702i = zM4319a5;
                                    f6719z = iOptInt3;
                                    f6703j = zM4319a6;
                                    if (context != null) {
                                        SharedPreferences.Editor editorM4888a2 = C4001hi.m4888a(context, "open_common");
                                        C4001hi.m4896a(editorM4888a2, "a13", zM4319a2);
                                        C4001hi.m4896a(editorM4888a2, "a6", zM4319a4);
                                        C4001hi.m4896a(editorM4888a2, "a7", zM4319a3);
                                        C4001hi.m4893a(editorM4888a2, "a8", iOptInt);
                                        C4001hi.m4893a(editorM4888a2, "a9", iOptInt2);
                                        C4001hi.m4896a(editorM4888a2, "a10", zM4319a5);
                                        C4001hi.m4893a(editorM4888a2, "a11", iOptInt3);
                                        C4001hi.m4896a(editorM4888a2, "a12", zM4319a6);
                                        C4001hi.m4891a(editorM4888a2);
                                    }
                                }
                                C4016hx.m5010b();
                                C4016hx.m5010b();
                                C4016hx.m5010b();
                                C4016hx.m5010b();
                                C4016hx.m5010b();
                            } catch (Throwable th7) {
                                th = th7;
                                C3984gs.m4765a(th, "AuthConfigManager", "load 17S");
                            }
                        } catch (Throwable th8) {
                            th = th8;
                            str4 = "umv";
                            C3984gs.m4765a(th, "AuthConfigManager", "load 17S");
                            if (C3957fs.m4535a(jSONObject, "15K")) {
                            }
                            if (C3957fs.m4535a(jSONObject, "183")) {
                            }
                            if (C3957fs.m4535a(jSONObject, "17I")) {
                            }
                            if (C3957fs.m4535a(jSONObject, "1A4")) {
                            }
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str3 = "ust";
                        str4 = "umv";
                        C3984gs.m4765a(th, "AuthConfigManager", "load 17S");
                        if (C3957fs.m4535a(jSONObject, "15K")) {
                        }
                        if (C3957fs.m4535a(jSONObject, "183")) {
                        }
                        if (C3957fs.m4535a(jSONObject, "17I")) {
                        }
                        if (C3957fs.m4535a(jSONObject, "1A4")) {
                        }
                    }
                }
            } catch (Throwable th10) {
                th = th10;
                str2 = "ustv";
            }
        }
        if (C3957fs.m4535a(jSONObject, "15K")) {
            try {
                JSONObject jSONObject5 = jSONObject.getJSONObject("15K");
                if (jSONObject5 != null) {
                    boolean zM4319a7 = m4319a(jSONObject5.optString("ucf"), f.f6748a);
                    boolean zM4319a8 = m4319a(jSONObject5.optString("fsv2"), f.f6749b);
                    boolean zM4319a9 = m4319a(jSONObject5.optString("usc"), f.f6750c);
                    String str6 = str4;
                    int iOptInt4 = jSONObject5.optInt(str6, f.f6751d);
                    String str7 = str3;
                    boolean zM4319a10 = m4319a(jSONObject5.optString(str7), f.f6752e);
                    String str8 = str2;
                    int iOptInt5 = jSONObject5.optInt(str8, f.f6753f);
                    if (zM4319a7 == f.f6748a && zM4319a8 == f.f6749b && zM4319a9 == f.f6750c && iOptInt4 == f.f6751d && zM4319a10 == f.f6752e && iOptInt5 == f.f6751d) {
                        context2 = context;
                    } else {
                        f.f6748a = zM4319a7;
                        f.f6749b = zM4319a8;
                        f.f6750c = zM4319a9;
                        f.f6751d = iOptInt4;
                        f.f6752e = zM4319a10;
                        f.f6753f = iOptInt5;
                        context2 = context;
                        try {
                            SharedPreferences.Editor editorM4888a3 = C4001hi.m4888a(context2, "open_common");
                            C4001hi.m4896a(editorM4888a3, "ucf", f.f6748a);
                            C4001hi.m4896a(editorM4888a3, "fsv2", f.f6749b);
                            C4001hi.m4896a(editorM4888a3, "usc", f.f6750c);
                            C4001hi.m4893a(editorM4888a3, str6, f.f6751d);
                            C4001hi.m4896a(editorM4888a3, str7, f.f6752e);
                            C4001hi.m4893a(editorM4888a3, str8, f.f6753f);
                            C4001hi.m4891a(editorM4888a3);
                        } catch (Throwable unused) {
                        }
                    }
                }
            } catch (Throwable th11) {
                context2 = context;
                C3984gs.m4765a(th11, "AuthConfigManager", "load 15K");
            }
        }
        if (C3957fs.m4535a(jSONObject, "183")) {
            try {
                C4015hw.m4986a(c3956fr, jSONObject.getJSONObject("183"));
            } catch (Throwable th12) {
                C3984gs.m4765a(th12, "AuthConfigManager", "load 183");
            }
        }
        if (C3957fs.m4535a(jSONObject, "17I")) {
            try {
                JSONObject jSONObject6 = jSONObject.getJSONObject("17I");
                boolean zM4319a11 = m4319a(jSONObject6.optString("na"), false);
                boolean zM4319a12 = m4319a(jSONObject6.optString("aa"), false);
                C3972gg.f7028d = zM4319a11;
                C3972gg.f7029e = zM4319a12;
                SharedPreferences.Editor editorM4888a4 = C4001hi.m4888a(context2, "open_common");
                C4001hi.m4896a(editorM4888a4, "a4", zM4319a11);
                C4001hi.m4896a(editorM4888a4, "a5", zM4319a12);
                C4001hi.m4891a(editorM4888a4);
            } catch (Throwable th13) {
                C3984gs.m4765a(th13, "AuthConfigManager", "load 17I");
            }
        }
        if (C3957fs.m4535a(jSONObject, "1A4")) {
            try {
                JSONObject jSONObject7 = jSONObject.getJSONObject("1A4");
                String strOptString = jSONObject7.optString("ada");
                boolean zM4319a13 = m4319a(strOptString, C3959fu.f6925c);
                long jOptLong = jSONObject7.optLong("iv", C3959fu.f6923a);
                C3959fu.f6926d = zM4319a13;
                C3959fu.f6924b = jOptLong;
                SharedPreferences.Editor editorM4888a5 = C4001hi.m4888a(context2, "open_common");
                C4001hi.m4895a(editorM4888a5, "a16", strOptString);
                C4001hi.m4894a(editorM4888a5, "a17", jOptLong);
                C4001hi.m4891a(editorM4888a5);
            } catch (Throwable th14) {
                C3984gs.m4765a(th14, "AuthConfigManager", "load 1A4");
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4306a(Context context, C3956fr c3956fr, Throwable th) {
        m4303a(context, c3956fr, th.getMessage());
    }

    /* JADX INFO: renamed from: a */
    public static void m4314a(String str, boolean z, boolean z2, boolean z3) {
        if (TextUtils.isEmpty(str) || f6696c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("url", str);
        map.put("downLevel", String.valueOf(z));
        map.put("ant", C3948fj.m4422n(f6696c) == 0 ? "0" : "1");
        if (z3) {
            map.put("type", z ? f6706m : f6707n);
        } else {
            map.put("type", z ? f6704k : f6705l);
        }
        map.put("status", z2 ? "0" : "1");
        String string = new JSONObject((Map<?, ?>) map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            C4028ii c4028ii = new C4028ii(f6696c, "core", "2.0", "O002");
            c4028ii.m5087a(string);
            C4029ij.m5093a(c4028ii, f6696c);
        } catch (C3944ff unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4310a(C4016hx.c cVar) {
        if (cVar == null || f6696c == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("serverip", cVar.f7309c);
        map.put("hostname", cVar.f7311e);
        map.put(FileProvider.ATTR_PATH, cVar.f7310d);
        map.put("csid", cVar.f7307a);
        map.put("degrade", String.valueOf(cVar.f7308b.m5067a()));
        map.put("errorcode", String.valueOf(cVar.f7319m));
        map.put("errorsubcode", String.valueOf(cVar.f7320n));
        map.put("connecttime", String.valueOf(cVar.f7314h));
        map.put("writetime", String.valueOf(cVar.f7315i));
        map.put("readtime", String.valueOf(cVar.f7316j));
        map.put("datasize", String.valueOf(cVar.f7318l));
        map.put("totaltime", String.valueOf(cVar.f7312f));
        String string = new JSONObject((Map<?, ?>) map).toString();
        "--埋点--".concat(String.valueOf(string));
        C4016hx.m5010b();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            C4028ii c4028ii = new C4028ii(f6696c, "core", "2.0", "O008");
            c4028ii.m5087a(string);
            C4029ij.m5093a(c4028ii, f6696c);
        } catch (C3944ff unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4303a(Context context, C3956fr c3956fr, String str) {
        HashMap map = new HashMap();
        map.put("amap_sdk_auth_fail", "1");
        map.put("amap_sdk_auth_fail_type", str);
        map.put("amap_sdk_name", c3956fr.m4505a());
        map.put("amap_sdk_version", c3956fr.m4508c());
        String string = new JSONObject((Map<?, ?>) map).toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            C4028ii c4028ii = new C4028ii(context, "core", "2.0", "O001");
            c4028ii.m5087a(string);
            C4029ij.m5093a(c4028ii, context);
        } catch (C3944ff unused) {
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fh$c */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class c extends AbstractC4013hu {

        /* JADX INFO: renamed from: d */
        public String f6737d;

        /* JADX INFO: renamed from: e */
        public Map<String, String> f6738e;

        /* JADX INFO: renamed from: f */
        public String f6739f;

        /* JADX INFO: renamed from: g */
        public String f6740g;

        /* JADX INFO: renamed from: h */
        public String f6741h;

        @Override // com.amap.api.col.p0933l.AbstractC4013hu
        /* JADX INFO: renamed from: c */
        public final byte[] mo4349c() {
            return null;
        }

        public c(Context context, C3956fr c3956fr, String str, Map<String, String> map, String str2, String str3, String str4) {
            super(context, c3956fr);
            this.f6737d = str;
            this.f6738e = map;
            this.f6739f = str2;
            this.f6740g = str3;
            this.f6741h = str4;
            setHttpProtocol(AbstractC4020ia.c.HTTPS);
            setDegradeAbility(AbstractC4020ia.a.FIX);
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final Map<String, String> getRequestHead() {
            if (TextUtils.isEmpty(this.f6741h)) {
                return null;
            }
            HashMap map = new HashMap();
            map.put("host", this.f6741h);
            return map;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getURL() {
            return m4348a("https://restsdk.amap.com/v3/iasdkauth", this.f6739f);
        }

        @Override // com.amap.api.col.p0933l.AbstractC3951fm, com.amap.api.col.p0933l.AbstractC4020ia
        public final String getIPV6URL() {
            return m4348a("https://dualstack-arestapi.amap.com/v3/iasdkauth", this.f6740g);
        }

        /* JADX INFO: renamed from: a */
        public static String m4348a(String str, String str2) {
            try {
                return !TextUtils.isEmpty(str2) ? Uri.parse(str).buildUpon().encodedAuthority(str2).build().toString() : str;
            } catch (Throwable unused) {
                return str;
            }
        }

        @Override // com.amap.api.col.p0933l.AbstractC4013hu
        /* JADX INFO: renamed from: e */
        public final String mo4351e() {
            return DXMonitorConstant.DX_MONITOR_VERSION;
        }

        @Override // com.amap.api.col.p0933l.AbstractC4020ia
        public final String getIPDNSName() {
            if (!TextUtils.isEmpty(this.f6741h)) {
                return this.f6741h;
            }
            return super.getIPDNSName();
        }

        @Override // com.amap.api.col.p0933l.AbstractC4013hu
        /* JADX INFO: renamed from: d */
        public final byte[] mo4350d() {
            String strM4427t = C3948fj.m4427t(((AbstractC4013hu) this).f7255a);
            if (!TextUtils.isEmpty(strM4427t)) {
                strM4427t = C3952fn.m4467b(new StringBuilder(strM4427t).reverse().toString());
            }
            HashMap map = new HashMap();
            map.put("authkey", TextUtils.isEmpty(this.f6737d) ? "" : this.f6737d);
            map.put("plattype", "android");
            map.put("ccver", "1");
            map.put(InnoMain.INNO_KEY_PRODUCT, ((AbstractC4013hu) this).f7256b.m4505a());
            map.put("version", ((AbstractC4013hu) this).f7256b.m4507b());
            map.put("output", "json");
            StringBuilder sb = new StringBuilder();
            sb.append(Build.VERSION.SDK_INT);
            map.put("androidversion", sb.toString());
            map.put("deviceId", strM4427t);
            map.put("manufacture", Build.MANUFACTURER);
            Map<String, String> map2 = this.f6738e;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.f6738e);
            }
            map.put("abitype", C3957fs.m4525a(((AbstractC4013hu) this).f7255a));
            map.put("ext", ((AbstractC4013hu) this).f7256b.m4509d());
            return C3957fs.m4537a(C3957fs.m4527a(map));
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4317a() {
        e eVarM4300a;
        if (f6696c != null) {
            m4345i();
            if (!m4332c()) {
                return false;
            }
            if (m4328b()) {
                return true;
            }
        }
        return f6708o && (eVarM4300a = m4300a(f6696c, "IPV6_CONFIG_NAME", "open_common")) != null && eVarM4300a.m4356a() < 5;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m4320a(InetAddress inetAddress) {
        return inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress() || inetAddress.isAnyLocalAddress();
    }

    /* JADX INFO: renamed from: i */
    public static void m4345i() {
        try {
            Context context = f6696c;
            if (context != null) {
                String strM4426s = C3948fj.m4426s(context);
                if (!TextUtils.isEmpty(f6711r) && !TextUtils.isEmpty(strM4426s) && f6711r.equals(strM4426s) && System.currentTimeMillis() - f6712s < 60000) {
                    return;
                }
                if (!TextUtils.isEmpty(strM4426s)) {
                    f6711r = strM4426s;
                }
            } else if (System.currentTimeMillis() - f6712s < 10000) {
                return;
            }
            f6712s = System.currentTimeMillis();
            f6710q.clear();
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (!networkInterface.getInterfaceAddresses().isEmpty()) {
                    String displayName = networkInterface.getDisplayName();
                    Iterator<InterfaceAddress> it = networkInterface.getInterfaceAddresses().iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        InetAddress address = it.next().getAddress();
                        if (address instanceof Inet6Address) {
                            if (!m4320a((Inet6Address) address)) {
                                i |= 2;
                            }
                        } else if (address instanceof Inet4Address) {
                            Inet4Address inet4Address = (Inet4Address) address;
                            if (!m4320a(inet4Address) && !inet4Address.getHostAddress().startsWith(C3957fs.m4543c("FMTkyLjE2OC40My4"))) {
                                i |= 1;
                            }
                        }
                    }
                    if (i != 0) {
                        if (displayName != null && displayName.startsWith("wlan")) {
                            f6710q.put("WIFI", Integer.valueOf(i));
                        } else if (displayName != null && displayName.startsWith("rmnet")) {
                            f6710q.put("MOBILE", Integer.valueOf(i));
                        }
                    }
                }
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "at", "ipstack");
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m4328b() {
        Integer num;
        Context context = f6696c;
        if (context == null) {
            return false;
        }
        String strM4426s = C3948fj.m4426s(context);
        return (TextUtils.isEmpty(strM4426s) || (num = f6710q.get(strM4426s.toUpperCase())) == null || num.intValue() != 2) ? false : true;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m4332c() {
        Integer num;
        Context context = f6696c;
        if (context == null) {
            return false;
        }
        String strM4426s = C3948fj.m4426s(context);
        return (TextUtils.isEmpty(strM4426s) || (num = f6710q.get(strM4426s.toUpperCase())) == null || num.intValue() < 2) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static void m4333d() {
        try {
            e eVarM4300a = m4300a(f6696c, "IPV6_CONFIG_NAME", "open_common");
            String strM4524a = C3957fs.m4524a(System.currentTimeMillis(), "yyyyMMdd");
            if (!strM4524a.equals(eVarM4300a.f6746b)) {
                eVarM4300a.m4357a(strM4524a);
                eVarM4300a.f6747c.set(0);
            }
            eVarM4300a.f6747c.incrementAndGet();
            m4308a(f6696c, "IPV6_CONFIG_NAME", "open_common", eVarM4300a);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m4325b(Context context) {
        if (context == null) {
            return;
        }
        f6708o = C4001hi.m4897a(context, "open_common", "a2", true);
    }

    /* JADX INFO: renamed from: c */
    public static void m4330c(Context context) {
        if (context == null) {
            return;
        }
        f6699f = C4001hi.m4897a(context, "open_common", "a13", true);
        f6701h = C4001hi.m4897a(context, "open_common", "a6", true);
        f6700g = C4001hi.m4897a(context, "open_common", "a7", false);
        f6698e = C4001hi.m4886a(context, "open_common", "a8", 5000);
        f6718y = C4001hi.m4886a(context, "open_common", "a9", 3);
        f6702i = C4001hi.m4897a(context, "open_common", "a10", false);
        f6719z = C4001hi.m4886a(context, "open_common", "a11", 3);
        f6703j = C4001hi.m4897a(context, "open_common", "a12", false);
    }

    /* JADX INFO: renamed from: a */
    public static void m4308a(Context context, String str, String str2, e eVar) {
        if (eVar == null || TextUtils.isEmpty(eVar.f6745a)) {
            return;
        }
        String strM4358b = eVar.m4358b();
        if (TextUtils.isEmpty(strM4358b) || context == null) {
            return;
        }
        SharedPreferences.Editor editorM4888a = C4001hi.m4888a(context, str2);
        editorM4888a.putString(str, strM4358b);
        C4001hi.m4891a(editorM4888a);
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fh$e */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class e {

        /* JADX INFO: renamed from: a */
        public String f6745a;

        /* JADX INFO: renamed from: b */
        public String f6746b;

        /* JADX INFO: renamed from: c */
        public AtomicInteger f6747c;

        public e(String str, String str2, int i) {
            this.f6745a = str;
            this.f6746b = str2;
            this.f6747c = new AtomicInteger(i);
        }

        /* JADX INFO: renamed from: a */
        public final void m4357a(String str) {
            this.f6746b = str;
        }

        /* JADX INFO: renamed from: a */
        public final int m4356a() {
            AtomicInteger atomicInteger = this.f6747c;
            if (atomicInteger == null) {
                return 0;
            }
            return atomicInteger.get();
        }

        /* JADX INFO: renamed from: b */
        public final String m4358b() {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("a", this.f6745a);
                jSONObject.put("f", this.f6746b);
                jSONObject.put(IAdInterListener.AdReqParam.HEIGHT, this.f6747c.get());
                return jSONObject.toString();
            } catch (Throwable unused) {
                return "";
            }
        }

        /* JADX INFO: renamed from: b */
        public static e m4353b(String str) {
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

    /* JADX INFO: renamed from: e */
    public static void m4336e() {
        if (f6697d) {
            return;
        }
        try {
            Context context = f6696c;
            if (context == null) {
                return;
            }
            f6697d = true;
            C3950fl.m4452a().m4457a(context);
            m4325b(context);
            m4330c(context);
            f.f6748a = C4001hi.m4897a(context, "open_common", "ucf", f.f6748a);
            f.f6749b = C4001hi.m4897a(context, "open_common", "fsv2", f.f6749b);
            f.f6750c = C4001hi.m4897a(context, "open_common", "usc", f.f6750c);
            f.f6751d = C4001hi.m4886a(context, "open_common", "umv", f.f6751d);
            f.f6752e = C4001hi.m4897a(context, "open_common", "ust", f.f6752e);
            f.f6753f = C4001hi.m4886a(context, "open_common", "ustv", f.f6753f);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: com.amap.api.col.3l.fh$d */
    /* JADX INFO: compiled from: AuthConfigManager.java */
    public static class d {

        /* JADX INFO: renamed from: a */
        public C3956fr f6742a;

        /* JADX INFO: renamed from: b */
        public String f6743b;

        /* JADX INFO: renamed from: c */
        public a f6744c;

        public d() {
        }

        public /* synthetic */ d(byte b) {
            this();
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m4301a(String str) {
        d dVar;
        if (!f6715v.containsKey(str) || (dVar = f6715v.get(str)) == null) {
            return null;
        }
        return dVar.f6743b;
    }

    /* JADX INFO: renamed from: b */
    public static C3956fr m4322b(String str) {
        d dVar = f6715v.get(str);
        if (dVar != null) {
            return dVar.f6742a;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static String m4329c(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str + ";15K;16H;17I;1A4;17S;183";
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m4304a(Context context, C3956fr c3956fr, String str, a aVar) {
        if (context == null || c3956fr == null) {
            return;
        }
        try {
            if (f6696c == null) {
                f6696c = context.getApplicationContext();
            }
            String strM4505a = c3956fr.m4505a();
            if (TextUtils.isEmpty(strM4505a)) {
                return;
            }
            m4309a(c3956fr);
            if (f6715v == null) {
                f6715v = new ConcurrentHashMap<>(8);
            }
            if (f6714u == null) {
                f6714u = new ConcurrentHashMap<>(8);
            }
            if (f6713t == null) {
                f6713t = new ConcurrentHashMap<>(8);
            }
            if (!f6715v.containsKey(strM4505a)) {
                d dVar = new d((byte) 0);
                dVar.f6742a = c3956fr;
                dVar.f6743b = str;
                dVar.f6744c = aVar;
                f6715v.put(strM4505a, dVar);
                f6713t.put(strM4505a, new g(Long.valueOf(C4001hi.m4887a(f6696c, "open_common", strM4505a, 0L)), C4001hi.m4900b(f6696c, "open_common", strM4505a + "lct-info", "")));
                m4334d(f6696c);
                m4337e(f6696c);
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "at", "rglc");
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized boolean m4318a(String str, long j) {
        boolean z = false;
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            g gVarM4339f = m4339f(str);
            long jLongValue = 0;
            if (j != (gVarM4339f != null ? gVarM4339f.f6754a : 0L)) {
                if (f6714u != null && f6714u.containsKey(str)) {
                    jLongValue = f6714u.get(str).longValue();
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
    public static synchronized void m4327b(String str, boolean z) {
        m4313a(str, z, (String) null, (String) null, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m4313a(final String str, boolean z, final String str2, final String str3, final String str4) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (f6714u == null) {
                f6714u = new ConcurrentHashMap<>(8);
            }
            f6714u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
            if (f6715v == null) {
                return;
            }
            if (f6715v.containsKey(str)) {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (z) {
                    C4015hw.m4993a(true, str);
                }
                C4047ja.m5149a().m5156a(new AbstractRunnableC4048jb() { // from class: com.amap.api.col.3l.fh.1
                    @Override // com.amap.api.col.p0933l.AbstractRunnableC4048jb
                    public final void runTask() {
                        d dVar = (d) C3946fh.f6715v.get(str);
                        if (dVar == null) {
                            return;
                        }
                        a aVar = dVar.f6744c;
                        b bVarM4297a = C3946fh.m4297a(C3946fh.f6696c, dVar.f6742a, dVar.f6743b, str2, str3, str4);
                        if (bVarM4297a == null || aVar == null) {
                            return;
                        }
                        aVar.mo4346a(bVarM4297a);
                    }
                });
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "at", "lca");
        }
    }

    /* JADX INFO: renamed from: d */
    public static synchronized boolean m4335d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (f6715v == null) {
                return false;
            }
            if (f6714u == null) {
                f6714u = new ConcurrentHashMap<>(8);
            }
            if (f6715v.containsKey(str) && !f6714u.containsKey(str)) {
                f6714u.put(str, Long.valueOf(SystemClock.elapsedRealtime()));
                return true;
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "at", "cslct");
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public static synchronized void m4338e(String str) {
        if (f6714u == null) {
            return;
        }
        if (f6714u.containsKey(str)) {
            f6714u.remove(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static synchronized g m4339f(String str) {
        try {
            if (f6713t == null) {
                f6713t = new ConcurrentHashMap<>(8);
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "at", "glcut");
        }
        if (f6713t.containsKey(str)) {
            return f6713t.get(str);
        }
        return new g(0L, "");
    }

    /* JADX INFO: renamed from: a */
    public static synchronized void m4311a(String str, long j, String str2) {
        try {
            if (f6715v != null && f6715v.containsKey(str)) {
                if (f6713t == null) {
                    f6713t = new ConcurrentHashMap<>(8);
                }
                f6713t.put(str, new g(Long.valueOf(j), str2));
                Context context = f6696c;
                if (context != null) {
                    SharedPreferences.Editor editorM4888a = C4001hi.m4888a(context, "open_common");
                    C4001hi.m4894a(editorM4888a, str, j);
                    C4001hi.m4895a(editorM4888a, str + "lct-info", str2);
                    C4001hi.m4891a(editorM4888a);
                }
            }
        } catch (Throwable th) {
            C3984gs.m4765a(th, "at", "ucut");
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4309a(C3956fr c3956fr) {
        if (c3956fr != null) {
            try {
                if (TextUtils.isEmpty(c3956fr.m4505a())) {
                    return;
                }
                String strM4508c = c3956fr.m4508c();
                if (TextUtils.isEmpty(strM4508c)) {
                    strM4508c = c3956fr.m4507b();
                }
                if (TextUtils.isEmpty(strM4508c)) {
                    return;
                }
                C3972gg.m4702a(c3956fr.m4505a(), strM4508c);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m4334d(Context context) {
        try {
            if (f6716w) {
                return;
            }
            C3972gg.f7028d = C4001hi.m4897a(context, "open_common", "a4", true);
            C3972gg.f7029e = C4001hi.m4897a(context, "open_common", "a5", true);
            f6716w = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m4337e(Context context) {
        try {
            if (f6717x) {
                return;
            }
            C3959fu.f6926d = m4319a(C4001hi.m4900b(context, "open_common", "a16", ""), true);
            C3959fu.f6924b = C4001hi.m4887a(context, "open_common", "a17", C3959fu.f6923a);
            f6717x = true;
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4316a(boolean z, String str) {
        try {
            "--markHostNameFailed---hostname=".concat(String.valueOf(str));
            C4016hx.m5010b();
            if (f6699f || z) {
                if ((f6702i || !z) && !TextUtils.isEmpty(str)) {
                    if (!z) {
                        if (f6689A.get(str) != null) {
                            return;
                        }
                        f6689A.put(str, Boolean.TRUE);
                        m4312a(m4323b(str, "a14"), "open_common");
                        return;
                    }
                    if (f6690B.get(str) != null) {
                        return;
                    }
                    f6690B.put(str, Boolean.TRUE);
                    m4312a(m4323b(str, "a15"), "open_common");
                }
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4312a(String str, String str2) {
        e eVarM4300a = m4300a(f6696c, str, str2);
        String strM4524a = C3957fs.m4524a(System.currentTimeMillis(), "yyyyMMdd");
        if (!strM4524a.equals(eVarM4300a.f6746b)) {
            eVarM4300a.m4357a(strM4524a);
            eVarM4300a.f6747c.set(0);
        }
        eVarM4300a.f6747c.incrementAndGet();
        m4308a(f6696c, str, str2, eVarM4300a);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m4342g(String str) {
        e eVarM4300a;
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            if (f6699f && f6689A.get(str) == null) {
                Context context = f6696c;
                if (context == null || (eVarM4300a = m4300a(context, m4323b(str, "a14"), "open_common")) == null) {
                    return true;
                }
                if (eVarM4300a.m4356a() < f6718y) {
                    return true;
                }
            }
            return false;
        } catch (Throwable unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m4344h(String str) {
        e eVarM4300a;
        try {
            if (!TextUtils.isEmpty(str) && f6702i && f6690B.get(str) == null) {
                Context context = f6696c;
                if (context == null || (eVarM4300a = m4300a(context, m4323b(str, "a15"), "open_common")) == null) {
                    return true;
                }
                if (eVarM4300a.m4356a() < f6719z) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static String m4323b(String str, String str2) {
        return str2 + "_" + C3952fn.m4465a(str.getBytes());
    }

    /* JADX INFO: renamed from: b */
    public static void m4326b(C4016hx.c cVar) {
        synchronized (f6691C) {
            boolean z = false;
            for (int i = 0; i < f6691C.size(); i++) {
                try {
                    C4016hx.a aVar = f6691C.get(i);
                    if (cVar.f7309c.equals(aVar.f7296b) && cVar.f7310d.equals(aVar.f7299e)) {
                        int i2 = cVar.f7319m;
                        int i3 = aVar.f7300f;
                        if (i2 == i3) {
                            z = true;
                            if (i3 == 1) {
                                aVar.f7303i = ((((long) aVar.f7304j.get()) * aVar.f7303i) + cVar.f7312f) / ((long) (aVar.f7304j.get() + 1));
                            }
                            aVar.f7304j.getAndIncrement();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (!z) {
                f6691C.add(new C4016hx.a(cVar));
            }
            C4016hx.m5010b();
        }
    }

    /* JADX INFO: renamed from: f */
    public static C4016hx.a m4340f() {
        if (f6692D) {
            return null;
        }
        synchronized (f6691C) {
            try {
                if (f6692D) {
                    return null;
                }
                Collections.sort(f6691C);
                if (f6691C.size() <= 0) {
                    return null;
                }
                C4016hx.a aVarClone = f6691C.get(0).clone();
                f6692D = true;
                return aVarClone;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m4315a(boolean z, C4016hx.a aVar) {
        if (!f6692D || aVar == null) {
            return;
        }
        synchronized (f6691C) {
            if (z) {
                try {
                    Iterator<C4016hx.a> it = f6691C.iterator();
                    while (it.hasNext()) {
                        C4016hx.a next = it.next();
                        if (next.f7296b.equals(aVar.f7296b) && next.f7299e.equals(aVar.f7299e) && next.f7300f == aVar.f7300f) {
                            if (next.f7304j == aVar.f7304j) {
                                it.remove();
                                C4016hx.m5010b();
                            } else {
                                next.f7304j.set(next.f7304j.get() - aVar.f7304j.get());
                                C4016hx.m5010b();
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            f6692D = false;
            C4016hx.m5010b();
            for (C4016hx.a aVar2 : f6691C) {
                String str = aVar2.f7299e;
                Objects.toString(aVar2.f7304j);
                C4016hx.m5010b();
            }
            C4016hx.m5010b();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m4331c(C4016hx.c cVar) {
        if (cVar != null && f6703j) {
            synchronized (f6693E) {
                f6693E.offer(cVar);
                C4016hx.m5010b();
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public static C4016hx.c m4341g() {
        synchronized (f6693E) {
            try {
                C4016hx.c cVarPoll = f6693E.poll();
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
    public static synchronized e m4300a(Context context, String str, String str2) {
        e eVar;
        if (!TextUtils.isEmpty(str)) {
            for (int i = 0; i < f6709p.size(); i++) {
                eVar = f6709p.get(i);
                if (eVar != null && str.equals(eVar.f6745a)) {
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
            e eVarM4353b = e.m4353b(C4001hi.m4900b(context, str2, str, ""));
            String strM4524a = C3957fs.m4524a(System.currentTimeMillis(), "yyyyMMdd");
            if (eVarM4353b == null) {
                eVarM4353b = new e(str, strM4524a, 0);
            }
            if (!strM4524a.equals(eVarM4353b.f6746b)) {
                eVarM4353b.m4357a(strM4524a);
                eVarM4353b.f6747c.set(0);
            }
            f6709p.add(eVarM4353b);
            return eVarM4353b;
        }
        eVar = null;
        if (eVar == null) {
        }
    }
}
