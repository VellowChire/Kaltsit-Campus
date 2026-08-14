package p007cj.mobile.p013jt.common.task;

import android.content.Context;
import android.os.Build;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.amap.api.services.district.DistrictSearchQuery;
import com.anythink.core.common.p157m.C4902f;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import java.util.Random;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.p013jt.common.cryptor.C2148d;
import p007cj.mobile.p013jt.common.cryptor.C2149e;
import p007cj.mobile.p013jt.common.log.C2168a;
import p007cj.mobile.p013jt.common.net.C2175g;
import p007cj.mobile.p013jt.common.net.C2179k;
import p007cj.mobile.p013jt.common.net.InterfaceC2172d;
import p007cj.mobile.p013jt.common.utils.C2310e1;
import p007cj.mobile.p013jt.common.utils.C2313f1;
import p007cj.mobile.p013jt.common.utils.C2317h;
import p007cj.mobile.p013jt.common.utils.C2323j;
import p007cj.mobile.p013jt.common.utils.C2326k;
import p007cj.mobile.p013jt.common.utils.C2336n0;
import p007cj.mobile.p013jt.common.utils.C2345r0;
import p007cj.mobile.p013jt.common.utils.C2359y0;
import p007cj.mobile.p013jt.core.AdSettings;
import p007cj.mobile.p013jt.core.JuTuiAdSdk;
import p007cj.mobile.p013jt.core.JuTuiAdSlot;
import p007cj.mobile.p013jt.core.modle.C2502u;
import p007cj.mobile.p015wm.common.utils.ErrorInfo;

/* JADX INFO: renamed from: cj.mobile.jt.common.task.e */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2280e extends C2179k {

    /* JADX INFO: renamed from: d */
    public final Context f3182d;

    /* JADX INFO: renamed from: e */
    public InterfaceC2281f f3183e;

    /* JADX INFO: renamed from: f */
    public C2502u f3184f;

    /* JADX INFO: renamed from: g */
    public final C2278c f3185g;

    public AbstractC2280e(InterfaceC2281f interfaceC2281f) {
        this(JuTuiAdSdk.getAppContext(), interfaceC2281f);
    }

    /* JADX INFO: renamed from: c */
    public static String m1449c() {
        if (AdSettings.f3493r == null || !AdSettings.f3486k) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator it = AdSettings.f3493r.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static String m1450d() {
        if (C2317h.f3269a.isEmpty() && C2317h.f3269a.isEmpty()) {
            String strM1560a = C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "install_scheme_list");
            C2168a.m1335a("---checkSchemeListWhenRequestAd =>" + strM1560a);
            if (!C2310e1.m1476a(strM1560a)) {
                synchronized (C2317h.class) {
                    try {
                        if (C2317h.f3269a.isEmpty()) {
                            C2317h.f3269a = new ArrayList(Arrays.asList(strM1560a.split(SymbolExpUtil.SYMBOL_COMMA)));
                        }
                    } finally {
                    }
                }
            }
        }
        ArrayList arrayList = C2317h.f3269a;
        StringBuilder sb = new StringBuilder();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x0272 A[Catch: all -> 0x00a1, Exception -> 0x00a4, TRY_LEAVE, TryCatch #4 {all -> 0x00a1, blocks: (B:3:0x000b, B:5:0x0069, B:7:0x0096, B:12:0x00a7, B:13:0x00b3, B:15:0x00b6, B:17:0x00b9, B:18:0x00bc, B:20:0x00c2, B:22:0x00d3, B:23:0x00d7, B:25:0x00ed, B:26:0x00f1, B:28:0x0107, B:29:0x010b, B:30:0x0124, B:32:0x012c, B:34:0x0137, B:36:0x013f, B:39:0x0152, B:42:0x015a, B:44:0x0162, B:46:0x016d, B:48:0x0175, B:50:0x017d, B:51:0x018d, B:53:0x0195, B:54:0x019b, B:57:0x01a3, B:59:0x01a9, B:62:0x01b7, B:64:0x01bf, B:65:0x01c4, B:67:0x01cc, B:69:0x01d4, B:74:0x01e5, B:76:0x01eb, B:79:0x01fd, B:81:0x0207, B:82:0x0210, B:84:0x0218, B:86:0x0227, B:88:0x022d, B:90:0x0237, B:92:0x0246, B:91:0x023a, B:85:0x021b, B:72:0x01dd, B:73:0x01e3, B:78:0x01fa, B:56:0x01a1, B:41:0x0158, B:61:0x01b4, B:93:0x0249, B:95:0x0261, B:98:0x02ac, B:106:0x02cb, B:108:0x02f2, B:110:0x02f8, B:117:0x0308, B:119:0x033e, B:120:0x0348, B:122:0x036c, B:101:0x02c1, B:97:0x0272, B:103:0x02c6, B:104:0x02c7, B:105:0x02c8, B:124:0x03b7, B:126:0x03d8), top: B:135:0x000b, inners: #8 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String m1451a(Context context) {
        C2323j c2323j;
        String strM1496b;
        String strM1496b2;
        String strM1482a;
        String str;
        String str2;
        C2326k.f3291a = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                jSONObject.put("version", "1.0");
                jSONObject.put(C3770a.f5518t, JuTuiAdSdk.getVersionName());
                jSONObject.put("st", "2");
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("id", AdSettings.getAppId());
                jSONObject2.put("name", C2317h.m1495b(context));
                jSONObject2.put("bundle", C2317h.m1497c(context));
                jSONObject2.put("ver", C2317h.m1499d(context));
                JSONArray jSONArray = new JSONArray();
                jSONArray.put("1");
                jSONObject2.put("cat", jSONArray);
                jSONObject.put("app", jSONObject2);
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("deviceType", 1);
                    jSONObject3.put("w", C2313f1.m1488e(context));
                    jSONObject3.put(IAdInterListener.AdReqParam.HEIGHT, C2313f1.m1487d(context));
                    jSONObject3.put("ppi", C2313f1.m1485c(context));
                    if (C2310e1.m1476a(C2313f1.f3258j)) {
                        C2313f1.f3258j = Locale.getDefault().getLanguage();
                    }
                    jSONObject3.put("language", C2313f1.f3258j);
                    jSONObject3.put("os", 1);
                    synchronized (C2323j.class) {
                        c2323j = C2323j.f3283b;
                    }
                    if (c2323j == null) {
                        C2323j.m1509a(context);
                    }
                    if (C2323j.m1510b() != null) {
                        C2323j.m1510b().getClass();
                        if (C2310e1.m1476a(C2313f1.f3257i)) {
                            C2313f1.f3257i = Build.BRAND;
                        }
                        jSONObject3.put("brand", C2313f1.f3257i);
                        C2323j.m1510b().getClass();
                        if (C2310e1.m1476a(C2313f1.f3256h)) {
                            C2313f1.f3256h = Build.MODEL;
                        }
                        jSONObject3.put("model", C2313f1.f3256h);
                        C2323j.m1510b().getClass();
                        if (C2310e1.m1476a(C2313f1.f3254f)) {
                            C2313f1.f3254f = Build.VERSION.RELEASE;
                        }
                        jSONObject3.put("osv", C2313f1.f3254f);
                        C2323j.m1510b().getClass();
                        jSONObject3.put("connectionType", C2310e1.m1477b(C2345r0.m1545b()));
                        try {
                            if (C2310e1.m1476a(AdSettings.f3491p)) {
                                C2323j.m1510b().getClass();
                                if (AdSettings.f3483h) {
                                    if (C2310e1.m1476a(C2313f1.f3250b)) {
                                        C2313f1.f3250b = C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_oaid_encode"));
                                    }
                                    str = C2313f1.f3250b;
                                } else {
                                    str = "";
                                }
                            } else {
                                str = AdSettings.f3491p;
                            }
                            if (C2310e1.m1476a(AdSettings.f3492q)) {
                                C2323j.m1510b().getClass();
                                if (AdSettings.f3483h) {
                                    if (C2310e1.m1476a(C2313f1.f3251c)) {
                                        if (C2310e1.m1476a(C2313f1.f3250b)) {
                                            C2313f1.f3250b = C2148d.m1315a(C2359y0.m1560a(JuTuiAdSdk.getAppContext(), "last_oaid_encode"));
                                        }
                                        String str3 = C2313f1.f3250b;
                                        if (!C2310e1.m1476a(str3)) {
                                            C2313f1.f3251c = C2149e.m1317a(str3);
                                        }
                                    }
                                    str2 = C2313f1.f3251c;
                                } else {
                                    str2 = "";
                                }
                            } else {
                                str2 = AdSettings.f3492q;
                            }
                            if (!C2310e1.m1476a(str)) {
                                jSONObject3.put("oaid", str);
                                jSONObject3.put("oaid_md5", str2);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                        String str4 = AdSettings.f3489n;
                        if (!C2310e1.m1476a(str4)) {
                            jSONObject3.put("mac", str4);
                        }
                        try {
                            if (C2310e1.m1476a(AdSettings.f3490o)) {
                                C2323j c2323jM1510b = C2323j.m1510b();
                                if (AdSettings.f3482g) {
                                    strM1482a = C2313f1.m1482a(c2323jM1510b.f3285a);
                                } else {
                                    c2323jM1510b.getClass();
                                    strM1482a = "";
                                }
                            } else {
                                strM1482a = AdSettings.f3490o;
                            }
                            if (!C2310e1.m1476a(strM1482a)) {
                                jSONObject3.put("androidid", strM1482a);
                                jSONObject3.put("androidid_md5", C2149e.m1317a(strM1482a));
                            }
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                        if (!C2310e1.m1476a(C2323j.m1508a())) {
                            jSONObject3.put("appstore_version", C2323j.m1508a());
                        }
                        if (C2310e1.m1476a(C2323j.f3284c)) {
                            strM1496b = C2317h.m1496b(JuTuiAdSdk.getAppContext(), "com.huawei.hwid");
                            C2323j.f3284c = strM1496b;
                        } else {
                            strM1496b = C2323j.f3284c;
                        }
                        if (!C2310e1.m1476a(strM1496b)) {
                            if (C2310e1.m1476a(C2323j.f3284c)) {
                                strM1496b2 = C2317h.m1496b(JuTuiAdSdk.getAppContext(), "com.huawei.hwid");
                                C2323j.f3284c = strM1496b2;
                            } else {
                                strM1496b2 = C2323j.f3284c;
                            }
                            jSONObject3.put("hw_hms", strM1496b2);
                        }
                    }
                    C2336n0.m1536b().m1539e();
                    C2336n0.m1536b().getClass();
                    if (C2310e1.m1476a(C2336n0.m1537c())) {
                        C2336n0.m1536b().getClass();
                        if (!C2310e1.m1476a(C2336n0.m1538d())) {
                            JSONObject jSONObject4 = new JSONObject();
                            C2336n0.m1536b().getClass();
                            jSONObject4.put(DistrictSearchQuery.KEYWORDS_COUNTRY, C2336n0.m1534a());
                            C2336n0.m1536b().getClass();
                            jSONObject4.put("lat", C2336n0.m1537c());
                            C2336n0.m1536b().getClass();
                            jSONObject4.put(C4902f.f15101D, C2336n0.m1538d());
                            jSONObject3.put("geo", jSONObject4);
                        }
                        try {
                            jSONObject3.put("ua", C2313f1.m1489f(context));
                            jSONObject3.put("carrier", C2313f1.m1483b(context));
                        } catch (Exception e3) {
                            e3.printStackTrace();
                        }
                    }
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                jSONObject.put("dev", jSONObject3);
                JSONObject jSONObject5 = new JSONObject();
                jSONObject5.put("applist", m1449c());
                jSONObject5.put("schemelist", m1450d());
                jSONObject.put("user", jSONObject5);
                C2502u c2502u = this.f3184f;
                JuTuiAdSlot juTuiAdSlotM1702a = (c2502u == null || c2502u.m1702a() == null) ? null : this.f3184f.m1702a();
                if (juTuiAdSlotM1702a != null) {
                    JSONObject jSONObject6 = new JSONObject();
                    jSONObject6.put(MUSMonitor.MODULE_MEASURE_KEY_COUNT, Math.max(1, juTuiAdSlotM1702a.getMaxAdNum()));
                    jSONObject6.put("id", 1);
                    jSONObject6.put("tagid", juTuiAdSlotM1702a.getSlotId());
                    jSONObject6.put("dplink", 1);
                    jSONObject6.put("adType", juTuiAdSlotM1702a.getAdType());
                    if (juTuiAdSlotM1702a.getAdType() == 5) {
                        jSONObject6.put("shakable", juTuiAdSlotM1702a.isShakeAble());
                    }
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put(IAdInterListener.AdReqParam.HEIGHT, juTuiAdSlotM1702a.getHeight());
                    jSONObject7.put("w", juTuiAdSlotM1702a.getWidth());
                    jSONObject6.put("image", jSONObject7);
                    jSONObject.put("imp", jSONObject6);
                }
                if (juTuiAdSlotM1702a != null) {
                    String strM1448a = m1448a(AdSettings.getAppId(), juTuiAdSlotM1702a.getSlotId());
                    jSONObject.put("id", strM1448a);
                    jSONObject.put("auth", C2149e.m1317a(strM1448a + AdSettings.getToken()));
                }
                String string = jSONObject.toString();
                C2326k.m1523b();
                C2168a.m1335a("tojson use ==>" + C2326k.m1522a());
                return string;
            } catch (Throwable th) {
                jSONObject.toString();
                C2326k.m1523b();
                C2168a.m1335a("tojson use ==>" + C2326k.m1522a());
                throw th;
            }
        } catch (JSONException e5) {
            e5.printStackTrace();
            String string2 = jSONObject.toString();
            C2326k.m1523b();
            C2168a.m1335a("tojson use ==>" + C2326k.m1522a());
            return string2;
        } catch (Exception e6) {
            e6.printStackTrace();
            String string3 = jSONObject.toString();
            C2326k.m1523b();
            C2168a.m1335a("tojson use ==>" + C2326k.m1522a());
            return string3;
        }
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo1441b(C2175g c2175g);

    public AbstractC2280e(Context context, InterfaceC2281f interfaceC2281f) {
        this.f3185g = new C2278c();
        this.f3182d = C2317h.m1491a(context);
        m1452a(interfaceC2281f);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1453a(C2175g c2175g) {
        if (c2175g == null) {
            InterfaceC2172d interfaceC2172d = this.f3075b;
            new IllegalArgumentException("no response");
            ((C2279d) interfaceC2172d).m1446a(this, 7);
            return true;
        }
        if (c2175g.f3065a != 200) {
            InterfaceC2172d interfaceC2172d2 = this.f3075b;
            new IllegalArgumentException("code is " + c2175g.f3065a);
            ((C2279d) interfaceC2172d2).m1446a(this, 7);
            return true;
        }
        if (c2175g.f3066b != null) {
            return false;
        }
        InterfaceC2172d interfaceC2172d3 = this.f3075b;
        new IllegalArgumentException("data is null");
        ((C2279d) interfaceC2172d3).m1446a(this, 7);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final void m1452a(InterfaceC2281f interfaceC2281f) {
        this.f3075b = new C2279d(this);
        if (interfaceC2281f != null) {
            this.f3183e = interfaceC2281f;
        } else {
            this.f3183e = this.f3185g;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m1448a(String str, String str2) {
        try {
            return new BigInteger("10" + ("00000000".substring(0, 8 - str.length()) + str) + ("00000000".substring(0, 8 - str2.length()) + str2) + System.currentTimeMillis() + String.valueOf(new Random().nextInt(ErrorInfo.Code.WM_900000) + 100000)).toString(36);
        } catch (Exception unused) {
            return "";
        }
    }
}
