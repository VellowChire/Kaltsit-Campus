package com.byazt.wbk;

import android.text.TextUtils;
import com.byazt.p399gv.C8069ju;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.kwad.sdk.api.KsAdSDK;
import com.p1274qq.p1275e.comm.managers.status.SDKStatus;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.wbk.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 725, 73})
public class C10407i {

    /* JADX INFO: renamed from: a */
    public static String f47330a;

    /* JADX INFO: renamed from: dt */
    public static int f47331dt;

    /* JADX INFO: renamed from: t */
    public static String f47332t;

    /* JADX INFO: renamed from: vf */
    public static String f47333vf;

    /* JADX INFO: renamed from: vf */
    public static void m50865vf() {
        if (m50858a() && C9420y.m44864qa().m44930s() && m50859dt()) {
            C9420y.m44864qa().m44892fj();
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m50858a() {
        return C9414td.f41929dt >= 7000;
    }

    /* JADX INFO: renamed from: t */
    public static boolean m50864t() {
        return C9414td.f41929dt >= 7300;
    }

    /* JADX INFO: renamed from: dt */
    public static boolean m50859dt() {
        JSONObject jSONObjectM52266fw = C9390c.m44357a().m52266fw();
        return jSONObjectM52266fw == null || jSONObjectM52266fw.optInt("can_req_plugin", 1) == 1;
    }

    /* JADX INFO: renamed from: i */
    public static int m50861i() {
        try {
            JSONObject jSONObjectM52266fw = C9390c.m44357a().m52266fw();
            if (jSONObjectM52266fw != null) {
                return jSONObjectM52266fw.optInt("load_pl_conf", 0);
            }
            return 0;
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: t */
    private static int m50863t(String str) {
        try {
            JSONObject jSONObjectM52266fw = C9390c.m44357a().m52266fw();
            if (jSONObjectM52266fw != null) {
                return jSONObjectM52266fw.optInt(str, 0);
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m50868vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        boolean z = m50863t("use_dex_load_".concat(String.valueOf(str))) == 1;
        "gdt".equals(str);
        return z;
    }

    /* JADX INFO: renamed from: w */
    public static String m50869w() {
        if (!TextUtils.isEmpty(f47330a)) {
            return f47330a;
        }
        try {
            AtomicBoolean atomicBoolean = KsAdSDK.sHasInit;
            Object objInvoke = KsAdSDK.class.getMethod("getSDKVersion", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                String str = (String) objInvoke;
                f47330a = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: mj */
    public static String m50862mj() {
        if (!TextUtils.isEmpty(f47333vf)) {
            return f47333vf;
        }
        try {
            Object objInvoke = SDKStatus.class.getMethod("getIntegrationSDKVersion", new Class[0]).invoke(null, new Object[0]);
            if (objInvoke instanceof String) {
                String str = (String) objInvoke;
                f47333vf = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    public static String m50870y() {
        if (!TextUtils.isEmpty(f47332t)) {
            return f47332t;
        }
        try {
            Object obj = Class.forName("com.miui.zeus.mimo.sdk.BuildConfig").getField("VERSION_NAME").get(null);
            if (obj instanceof String) {
                String str = (String) obj;
                f47332t = str;
                return str;
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public static int m50860g() {
        if (f47331dt == 0) {
            f47331dt = C8069ju.m36168t("com.byted.mixed");
        }
        return f47331dt;
    }

    /* JADX INFO: renamed from: vf */
    public static void m50867vf(String str, String str2, int i) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            InterfaceC10409vf interfaceC10409vf = (InterfaceC10409vf) C9619dt.getService("adapter_dex");
            if (interfaceC10409vf != null) {
                Map<String, Map<String, Object>> adnStatusMap = interfaceC10409vf.getAdnStatusMap();
                Map<String, Object> concurrentHashMap = adnStatusMap.get(str);
                if (concurrentHashMap == null) {
                    concurrentHashMap = new ConcurrentHashMap<>();
                    adnStatusMap.put(str, concurrentHashMap);
                } else {
                    Object obj = concurrentHashMap.get(str2);
                    int iIntValue = obj == null ? 0 : ((Integer) obj).intValue();
                    if (iIntValue != 0 && iIntValue >= i) {
                        return;
                    }
                }
                concurrentHashMap.put(str2, Integer.valueOf(i));
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m50866vf(String str, int i) {
        m50867vf("common_dex", str, i);
    }

    /* JADX INFO: renamed from: a */
    public static int m50857a(String str) {
        try {
            InterfaceC10409vf interfaceC10409vf = (InterfaceC10409vf) C9619dt.getService("adapter_dex");
            if (interfaceC10409vf == null) {
                return -1;
            }
            Map<String, Map<String, Object>> adnStatusMap = interfaceC10409vf.getAdnStatusMap();
            if (adnStatusMap == null) {
                return 0;
            }
            Map<String, Object> map = adnStatusMap.get("common_dex");
            int iIntValue = map != null ? ((Integer) map.get("dex_status")).intValue() : 0;
            Map<String, Object> map2 = str == null ? null : adnStatusMap.get(str);
            return iIntValue + (map2 != null ? ((Integer) map2.get("dex_status")).intValue() : 0);
        } catch (Throwable unused) {
            return -1;
        }
    }
}
