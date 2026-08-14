package com.smartdigimkt.p1338h4;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.location.Location;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4559i;
import com.anythink.core.common.p157m.C4902f;
import com.smartdigimkt.p1305c4.C17619f;
import com.smartdigimkt.p1311d3.C17722m;
import com.smartdigimkt.p1318e3.C17795b;
import com.smartdigimkt.p1318e3.C17796c;
import com.smartdigimkt.p1337h3.C18019d;
import com.smartdigimkt.p1424v4.C19111d;
import com.smartdigimkt.p1430w4.C19181a;
import com.smartdigimkt.p1440y2.AbstractC19230h;
import com.smartdigimkt.p1440y2.C19229g;
import com.smartdigimkt.p1441y3.C19233c;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import com.smartdigimkt.p1442y4.AbstractC19245i;
import com.smartdigimkt.p1442y4.AbstractC19246j;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.p1442y4.AbstractC19252p;
import com.smartdigimkt.p1442y4.C19262z;
import com.smartdigimkt.sdk.api.SDMSDK;
import com.smartdigimkt.sdk.api.SDMUserDeviceInfo;
import com.smartdigimkt.sdk.core.bridge.entity.AppInfoEntity;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.h4.a */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18020a {

    /* JADX INFO: renamed from: a */
    public static int f66621a = -1;

    /* JADX INFO: renamed from: b */
    public static int f66622b = -1;

    /* JADX INFO: renamed from: a */
    public static JSONObject m77025a(int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        NetworkInfo networkInfo;
        String strValueOf;
        String str6;
        ConcurrentHashMap concurrentHashMap;
        C19181a c19181aM78058a;
        AbstractC19244h.m78307w(C19229g.m78213f().m78225d());
        JSONObject jSONObject = new JSONObject();
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (contextM78225d == null) {
            contextM78225d = C19233c.m78233a().f70912i;
        }
        try {
            jSONObject.put("adx_sdk_ver", SDMSDK.getInstance().getSDKVersion());
            int i2 = 2;
            if (AbstractC19244h.m78255C()) {
                AppInfoEntity appInfoEntity = AbstractC19244h.f70959e0;
                jSONObject.put("sdk_ver", appInfoEntity != null ? appInfoEntity.getMediationVersion() : AbstractC19246j.m78316a());
                jSONObject.put("is_only_adx", 2);
            } else {
                jSONObject.put("sdk_ver", AbstractC19246j.m78316a());
                jSONObject.put("is_only_adx", 1);
            }
            jSONObject.put("cpu", AbstractC19244h.m78290o());
            jSONObject.put("platform", 1);
            jSONObject.put("os_platform", 1);
            if (C19229g.m78213f().m78221a("os_vn")) {
                str = "";
            } else {
                if (TextUtils.isEmpty(AbstractC19244h.f70974m)) {
                    AbstractC19244h.f70974m = Build.VERSION.RELEASE;
                }
                str = AbstractC19244h.f70974m;
            }
            jSONObject.put("os_vn", str);
            jSONObject.put("os_vc", AbstractC19244h.m78302u());
            jSONObject.put("package_name", AbstractC19244h.m78293p(contextM78225d));
            jSONObject.put("app_vn", AbstractC19244h.m78305v(contextM78225d));
            jSONObject.put("app_vc", AbstractC19244h.m78303u(contextM78225d));
            jSONObject.put("brand", AbstractC19244h.m78304v());
            jSONObject.put("model", AbstractC19244h.m78301t());
            jSONObject.put("screen", AbstractC19244h.m78297r(contextM78225d));
            jSONObject.put("network_type", AbstractC19244h.m78291o(contextM78225d));
            if (C19229g.m78213f().m78221a("mnc")) {
                str2 = "";
            } else {
                if (contextM78225d == null) {
                    C19229g.m78213f().m78225d();
                }
                try {
                    str2 = !C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a() ? "" : AbstractC19244h.f70992v;
                } catch (Exception unused) {
                    str2 = "";
                }
            }
            jSONObject.put("mnc", str2);
            if (C19229g.m78213f().m78221a("mcc")) {
                str3 = "";
            } else {
                if (contextM78225d == null) {
                    C19229g.m78213f().m78225d();
                }
                try {
                    str3 = !C17796c.m76781a(C19229g.m78213f().m78225d()).m76782a() ? "" : AbstractC19244h.f70990u;
                } catch (Exception unused2) {
                    str3 = "";
                }
            }
            jSONObject.put("mcc", str3);
            jSONObject.put("language", AbstractC19244h.m78289n(contextM78225d));
            jSONObject.put("timezone", AbstractC19244h.m78311y());
            if (AbstractC19244h.f70988t == null) {
                synchronized (AbstractC19244h.f70961f0) {
                    try {
                        if (AbstractC19244h.f70988t == null) {
                            C19229g.m78213f().getClass();
                        }
                        if (AbstractC19244h.f70988t == null) {
                            AbstractC19244h.f70988t = "";
                        }
                    } finally {
                    }
                }
            }
            jSONObject.put("gp_ver", AbstractC19244h.f70988t);
            jSONObject.put("ua", AbstractC19244h.m78292p());
            jSONObject.put("orient", AbstractC19244h.m78310y(contextM78225d));
            jSONObject.put("system", 1);
            if (C19229g.m78213f().f70870e) {
                jSONObject.put("upid", C17796c.m76781a(contextM78225d).m76782a() ? C19229g.m78213f().m78229i() : "");
                jSONObject.put("ps_id", C19229g.m78213f().m78227g());
                jSONObject.put(C4902f.f15108K, C19229g.m78213f().f70878m);
                jSONObject.put(C4902f.f15109L, C19229g.m78213f().f70880o);
                jSONObject.put(C4902f.f15106I, AbstractC19230h.f70892a + "" + C17796c.m76781a(contextM78225d).f65897b);
                if (C19229g.m78213f().f70886u) {
                    C19229g.m78213f().getClass();
                    str4 = "3";
                } else {
                    C19229g.m78213f().getClass();
                    str4 = "4";
                }
                jSONObject.put(C4902f.f15155ae, str4);
                C17795b c17795bM78226e = C19229g.m78213f().m78226e();
                if (c17795bM78226e != null) {
                    c17795bM78226e.fillRequestDeviceData(jSONObject, i);
                }
                String strM78309x = AbstractC19244h.m78309x();
                if (!TextUtils.isEmpty(strM78309x)) {
                    jSONObject.put(C4902f.f15156af, Integer.parseInt(strM78309x));
                }
                if ((i & 4) == 4 && (c19181aM78058a = C19111d.m78055c().m78058a()) != null) {
                    try {
                        JSONObject jSONObject2 = c19181aM78058a.f70643N;
                        if (jSONObject2 != null) {
                            jSONObject.put("a_c", jSONObject2);
                        }
                    } catch (Exception unused3) {
                    }
                }
                if ((i & 16) == 16 && (concurrentHashMap = C17722m.m76626b().f65598d) != null && !concurrentHashMap.isEmpty()) {
                    for (Map.Entry entry : concurrentHashMap.entrySet()) {
                        String str7 = (String) entry.getKey();
                        String str8 = (String) entry.getValue();
                        if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                            jSONObject.put(str7, str8);
                        }
                    }
                }
                if ((i & 64) == 64) {
                    jSONObject.put("isroot", AbstractC19244h.m78306w());
                    jSONObject.put("isagent", AbstractC19244h.m78265b("isagent") ? "" : AbstractC19252p.m78351b(contextM78225d));
                    jSONObject.put(C4902f.f15137aM, AbstractC19244h.m78283k(contextM78225d));
                    jSONObject.put(C4902f.f15138aN, AbstractC19244h.m78285l(contextM78225d));
                    if ((!(C19111d.m78055c().m78058a().f70644O == 1)) || AbstractC19244h.m78265b(C4902f.f15139aO)) {
                        str5 = "";
                    } else {
                        try {
                            ConnectivityManager connectivityManager = (ConnectivityManager) contextM78225d.getSystemService("connectivity");
                            if (connectivityManager != null && (networkInfo = connectivityManager.getNetworkInfo(17)) != null) {
                                if (networkInfo.isConnected()) {
                                    str5 = "1";
                                }
                            }
                        } catch (Exception unused4) {
                        }
                        str5 = "2";
                    }
                    jSONObject.put(C4902f.f15139aO, str5);
                    if (AbstractC19244h.m78265b(C4902f.f15140aP)) {
                        strValueOf = "";
                    } else {
                        try {
                            Intent intentRegisterReceiver = contextM78225d.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
                            int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
                            boolean z = intExtra == 2 || intExtra == 5;
                            int intExtra2 = intentRegisterReceiver.getIntExtra("plugged", -1);
                            boolean z2 = intExtra2 == 2;
                            boolean z3 = intExtra2 == 1;
                            if (z && (z2 || z3)) {
                                i2 = 1;
                            }
                        } catch (Throwable unused5) {
                        }
                        strValueOf = String.valueOf(i2);
                    }
                    jSONObject.put(C4902f.f15140aP, strValueOf);
                    jSONObject.put("battery", AbstractC19244h.m78265b("battery") ? "" : AbstractC19252p.m78349a(contextM78225d));
                    if (AbstractC19244h.m78265b(C4902f.f15142aR)) {
                        str6 = "";
                    } else {
                        if (AbstractC19244h.f70936M == null) {
                            AbstractC19244h.f70936M = AbstractC19247k.m78335b() ? "1" : "0";
                        }
                        str6 = AbstractC19244h.f70936M;
                    }
                    jSONObject.put(C4902f.f15142aR, str6);
                }
                if ((i & 128) == 128) {
                    JSONArray[] jSONArrayArrM76630c = C17722m.m76626b().m76630c();
                    JSONArray jSONArray = jSONArrayArrM76630c[0];
                    if (jSONArray != null && jSONArray.length() > 0) {
                        jSONObject.put(C4902f.f15163am, jSONArray);
                    }
                    JSONArray jSONArray2 = jSONArrayArrM76630c[1];
                    if (jSONArray2 != null && jSONArray2.length() > 0) {
                        jSONObject.put(C4902f.f15215bl, jSONArray2);
                    }
                }
                jSONObject.put(C4902f.f15209bf, AbstractC19245i.m78315c(AbstractC19244h.m78267c(contextM78225d)));
                jSONObject.put(C4902f.f15210bg, AbstractC19245i.m78315c(AbstractC19244h.m78264b(contextM78225d)));
            }
            jSONObject.put("app_id", C19229g.m78213f().m78214a());
            C17619f.m76584a().m76587b(C19229g.m78213f().m78225d(), jSONObject);
        } catch (Throwable unused6) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public static void m77029b(JSONObject jSONObject) {
        SDMUserDeviceInfo sDMUserDeviceInfo = AbstractC19230h.f70895d;
        if (sDMUserDeviceInfo != null) {
            String devGaid = sDMUserDeviceInfo.getDevGaid();
            String devImei = sDMUserDeviceInfo.getDevImei();
            String devOaid = sDMUserDeviceInfo.getDevOaid();
            JSONObject jSONObject2 = new JSONObject();
            if (!TextUtils.isEmpty(devGaid)) {
                jSONObject2.put("set_gaid", devGaid);
            }
            if (!TextUtils.isEmpty(devImei)) {
                jSONObject2.put("set_imei", devImei);
            }
            if (!TextUtils.isEmpty(devOaid)) {
                jSONObject2.put("set_oaid", devOaid);
            }
            jSONObject.put(C4902f.f15105H, jSONObject2);
            String devUID2Token = sDMUserDeviceInfo.getDevUID2Token();
            if (TextUtils.isEmpty(devUID2Token)) {
                return;
            }
            jSONObject.put(C4902f.f15178bA, devUID2Token);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m77026a(int i, List list) {
        String str;
        JSONObject jSONObject;
        String strValueOf;
        JSONObject jSONObject2 = new JSONObject();
        Context contextM78225d = C19229g.m78213f().m78225d();
        if (contextM78225d == null) {
            contextM78225d = C19233c.m78233a().f70912i;
        }
        C19181a c19181aM78058a = C19111d.m78055c().m78058a();
        String str2 = "";
        if (c19181aM78058a != null) {
            try {
                str = c19181aM78058a.f70680t;
            } catch (Throwable unused) {
            }
        } else {
            str = "";
        }
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObject = new JSONObject(str);
            } catch (Exception unused2) {
            }
            if (!jSONObject.isNull("a")) {
                boolean z = jSONObject.optInt("a") == 1;
                jSONObject2.put("android_id", z ? AbstractC19244h.m78260a(contextM78225d) : "");
                jSONObject2.put("gaid", AbstractC19244h.m78294q());
                C17795b c17795bM78226e = C19229g.m78213f().m78226e();
                if (c17795bM78226e != null) {
                    c17795bM78226e.fillRequestData(jSONObject2, c19181aM78058a, i);
                }
                C19229g.m78213f().getClass();
                jSONObject2.put("is_cn_sdk", "1");
                String strM78299s = AbstractC19244h.m78299s(contextM78225d);
                Location location = AbstractC19230h.f70893b;
                if (location != null) {
                    jSONObject2.put("lat", location.getLatitude());
                    jSONObject2.put(C4902f.f15101D, location.getLongitude());
                }
                try {
                    strValueOf = String.valueOf(AbstractC19230h.f70894c);
                } catch (Throwable unused3) {
                    strValueOf = null;
                }
                if (!TextUtils.isEmpty(strValueOf)) {
                    jSONObject2.put(C4902f.f15102E, Integer.parseInt(strValueOf));
                }
                if (TextUtils.isEmpty(strM78299s)) {
                    strM78299s = "";
                }
                jSONObject2.put("it_src", strM78299s);
                jSONObject2.put(C4902f.f15154ad, 1);
                m77027a(contextM78225d, jSONObject2);
                m77029b(jSONObject2);
                String strM78259a = AbstractC19244h.m78259a();
                if (!TextUtils.isEmpty(strM78259a)) {
                    jSONObject2.put("amazon_id", strM78259a);
                }
                int iM78263b = AbstractC19244h.m78263b();
                if (iM78263b > 0) {
                    jSONObject2.put(C4902f.f15172av, iM78263b);
                }
                if ((i & 64) == 64) {
                    String strM78286m = AbstractC19244h.m78286m();
                    if (!TextUtils.isEmpty(strM78286m)) {
                        jSONObject2.put("bld_type", strM78286m);
                    }
                    String strM78284l = AbstractC19244h.m78284l();
                    if (!TextUtils.isEmpty(strM78284l)) {
                        jSONObject2.put("bld_tags", strM78284l);
                    }
                    String strM78288n = AbstractC19244h.m78288n();
                    if (!TextUtils.isEmpty(strM78288n)) {
                        jSONObject2.put("bld_user", strM78288n);
                    }
                    String strM78281j = AbstractC19244h.m78281j();
                    if (!TextUtils.isEmpty(strM78281j)) {
                        jSONObject2.put("bld_radio", strM78281j);
                    }
                    String strM78269d = AbstractC19244h.m78269d();
                    if (!TextUtils.isEmpty(strM78269d)) {
                        jSONObject2.put("bld_bootloader", strM78269d);
                    }
                    String strM78274g = AbstractC19244h.m78274g();
                    if (!TextUtils.isEmpty(strM78274g)) {
                        jSONObject2.put("bld_hardware", strM78274g);
                    }
                    String strM78277h = AbstractC19244h.m78277h();
                    if (!TextUtils.isEmpty(strM78277h)) {
                        jSONObject2.put("bld_host", strM78277h);
                    }
                    String strM78271e = AbstractC19244h.m78271e();
                    if (!TextUtils.isEmpty(strM78271e)) {
                        jSONObject2.put("bld_codename", strM78271e);
                    }
                    String strM78279i = AbstractC19244h.m78279i();
                    if (!TextUtils.isEmpty(strM78279i)) {
                        jSONObject2.put("bld_incremental", strM78279i);
                    }
                    String strM78282k = AbstractC19244h.m78282k();
                    if (!TextUtils.isEmpty(strM78282k)) {
                        jSONObject2.put("bld_serial", strM78282k);
                    }
                    String strM78273f = AbstractC19244h.m78273f();
                    if (!TextUtils.isEmpty(strM78273f)) {
                        jSONObject2.put("bld_display", strM78273f);
                    }
                    if (!AbstractC19244h.m78257E()) {
                        if (AbstractC19244h.f70948Y == null) {
                            try {
                                AbstractC19244h.f70948Y = String.valueOf(1);
                            } catch (Throwable unused4) {
                                AbstractC19244h.f70948Y = "";
                            }
                        }
                        str2 = AbstractC19244h.f70948Y;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        jSONObject2.put("bld_version_codes", str2);
                    }
                    String strM78266c = AbstractC19244h.m78266c();
                    if (!TextUtils.isEmpty(strM78266c)) {
                        jSONObject2.put("bld_board", strM78266c);
                    }
                }
                if (list != null && list.contains(C4559i.ab.f11308a)) {
                    jSONObject2.put("s_c", AbstractC19244h.m78308x(contextM78225d));
                    jSONObject2.put("u_a", AbstractC19244h.m78300t(contextM78225d));
                    jSONObject2.put(C4902f.f15126aB, AbstractC19244h.m78270e(contextM78225d));
                    jSONObject2.put("d_s", AbstractC19244h.m78276h(contextM78225d));
                    try {
                        jSONObject2.put(C4902f.f15128aD, Integer.parseInt(AbstractC19244h.m78283k(contextM78225d)));
                        jSONObject2.put(C4902f.f15129aE, Integer.parseInt(AbstractC19244h.m78285l(contextM78225d)));
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
                String strM78296r = AbstractC19244h.m78296r();
                if (!TextUtils.isEmpty(strM78296r)) {
                    jSONObject2.put("ip_v4", strM78296r);
                }
                String strM78298s = AbstractC19244h.m78298s();
                if (!TextUtils.isEmpty(strM78298s)) {
                    jSONObject2.put("ip_v6", strM78298s);
                }
                C17619f.m76584a().m76586a(C19229g.m78213f().m78225d(), jSONObject2);
            }
        }
        return jSONObject2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r5v0, types: [org.json.JSONObject] */
    /* JADX INFO: renamed from: a */
    public static void m77027a(Context context, JSONObject jSONObject) {
        ?? r1;
        int i = f66621a;
        if (i == -1) {
            boolean zM78369a = C19262z.m78368a().m78369a(context);
            boolean zM78370b = C19262z.m78368a().m78370b(context);
            ?? r3 = zM78370b ? 2 : zM78369a;
            if (zM78369a && zM78370b) {
                r3 = 3;
            }
            if (r3 > 0) {
                jSONObject.put(C4902f.f15104G, r3);
            }
            f66621a = r3;
        } else if (i > 0) {
            jSONObject.put(C4902f.f15104G, i);
        }
        int i2 = f66622b;
        if (i2 != -1) {
            if (i2 == 1) {
                jSONObject.put(C4902f.f15103F, i2);
                return;
            }
            return;
        }
        C19262z c19262zM78368a = C19262z.m78368a();
        synchronized (c19262zM78368a) {
            if (c19262zM78368a.f71043a.indexOfKey(3) >= 0) {
                r1 = c19262zM78368a.f71043a.get(3);
            } else {
                c19262zM78368a.f71043a.put(3, true);
                r1 = 1;
            }
        }
        if (r1 == 1) {
            jSONObject.put(C4902f.f15103F, r1);
        }
        f66622b = r1;
    }

    /* JADX INFO: renamed from: a */
    public static void m77028a(JSONObject jSONObject) {
        try {
            C18019d c18019dM78312z = AbstractC19244h.m78312z();
            JSONObject jSONObject2 = new JSONObject();
            int i = 1;
            if (c18019dM78312z.f66618b != 1) {
                i = 0;
            }
            jSONObject2.put("has_sdk", i);
            jSONObject2.put("sdk_ver", String.valueOf(c18019dM78312z.f66619c));
            jSONObject2.put("sdk_api_ver", String.valueOf(c18019dM78312z.f66620d));
            jSONObject2.put("open_app_id", AbstractC19244h.m78253A());
            jSONObject.put(C4902f.f15164an, jSONObject2);
        } catch (Throwable unused) {
        }
    }
}
