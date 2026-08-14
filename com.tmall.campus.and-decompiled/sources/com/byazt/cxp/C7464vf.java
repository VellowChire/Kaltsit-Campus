package com.byazt.cxp;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ckr.C7388vf;
import com.byazt.cxp.C7461dt;
import com.byazt.orr.C9363vf;
import com.byazt.p254ad.C6963vf;
import com.byazt.p346eh.C7632vf;
import com.byazt.p481ki.C8625vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11121g;
import com.byazt.p817zn.C11135p;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11137pw;
import com.byazt.p817zn.C11143tn;
import com.byazt.p817zn.C11146ww;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.xjb.C10735vf;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.cxp.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE, 16})
public class C7464vf {

    /* JADX INFO: renamed from: a */
    public static boolean f31573a = false;

    /* JADX INFO: renamed from: dt */
    public static volatile String f31574dt = null;

    /* JADX INFO: renamed from: t */
    public static AtomicBoolean f31575t = new AtomicBoolean(false);

    /* JADX INFO: renamed from: vf */
    public static long f31576vf = -1;

    /* JADX INFO: renamed from: vf */
    public static void m31830vf() {
        if (f31576vf > -1) {
            return;
        }
        f31576vf = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m31825a() {
        if (f31573a) {
            return true;
        }
        if (f31576vf == -1) {
            return false;
        }
        boolean z = SystemClock.elapsedRealtime() - f31576vf > 60000;
        f31573a = z;
        return z;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m31829vf(Context context, int i) {
        return m31823a(context, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x0386 A[Catch: all -> 0x002f, TryCatch #1 {all -> 0x002f, blocks: (B:3:0x0009, B:5:0x0026, B:12:0x0033, B:15:0x0044, B:17:0x004e, B:20:0x0055, B:27:0x0072, B:29:0x007c, B:32:0x0083, B:37:0x0094, B:40:0x00a1, B:42:0x00ab, B:45:0x00b2, B:50:0x00c7, B:53:0x00d3, B:57:0x00ea, B:59:0x00f4, B:62:0x00fb, B:67:0x0114, B:70:0x01b1, B:72:0x01bb, B:75:0x01c2, B:80:0x01db, B:82:0x029f, B:85:0x02ac, B:87:0x02b6, B:90:0x02bd, B:98:0x02d3, B:100:0x02dd, B:103:0x02e4, B:111:0x02fa, B:113:0x0304, B:116:0x030b, B:124:0x0321, B:126:0x032b, B:130:0x0333, B:138:0x0349, B:140:0x0353, B:145:0x0364, B:148:0x0374, B:150:0x0382, B:152:0x038d, B:154:0x03a0, B:155:0x03a5, B:157:0x03b4, B:158:0x03b9, B:162:0x03d5, B:161:0x03d2, B:151:0x0386, B:141:0x0357, B:144:0x0361, B:131:0x0337, B:135:0x0342, B:117:0x030f, B:121:0x031a, B:104:0x02e8, B:108:0x02f3, B:91:0x02c1, B:95:0x02cc, B:76:0x01c6, B:79:0x01d8, B:63:0x00ff, B:66:0x0111, B:54:0x00db, B:46:0x00b6, B:49:0x00c4, B:33:0x0087, B:36:0x0091, B:21:0x0059, B:24:0x006b), top: B:168:0x0009, inners: #0 }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static JSONObject m31823a(Context context, int i) {
        Object objM31690l;
        String strM31716z;
        String strM31680fo;
        String strM31682g;
        String strM31713y;
        String strM31684h;
        String strM31692mj;
        String strM31710w;
        String strM31685i;
        String strM31683g;
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
            C9363vf c9363vf = new C9363vf();
            boolean z = (c9363vf.m44251a() && c9363vf.m44252t()) ? false : true;
            boolean z2 = !m31825a();
            C7461dt.a aVar = new C7461dt.a();
            Object obj = null;
            if (z2 && (strM31683g = C7461dt.m31667vf().m31683g(null)) != null) {
                if (TextUtils.isEmpty(strM31683g)) {
                    strM31683g = null;
                }
                jSONObject.put("imei", strM31683g);
            } else {
                String strM54189vf = DeviceUtils.m54189vf(Boolean.valueOf(c9363vf.m44253vf()));
                jSONObject.put("imei", strM54189vf);
                if (strM54189vf == null) {
                    strM54189vf = "";
                }
                aVar.m31725vf(strM54189vf);
            }
            if (z2 && (strM31685i = C7461dt.m31667vf().m31685i()) != null) {
                if (TextUtils.isEmpty(strM31685i)) {
                    strM31685i = null;
                }
                jSONObject.put("android_id", strM31685i);
            } else {
                String strM54172a = DeviceUtils.m54172a();
                jSONObject.put("android_id", strM54172a);
                if (strM54172a == null) {
                    strM54172a = "";
                }
                aVar.m31718a(strM54172a);
            }
            jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, m31827t());
            if (z2 && (strM31710w = C7461dt.m31667vf().m31710w()) != null) {
                if (TextUtils.isEmpty(strM31710w)) {
                    strM31710w = null;
                }
                jSONObject.put("ssid", strM31710w);
            } else {
                String ssid = interfaceC9811ju.getSSID(Boolean.valueOf(z));
                jSONObject.put("ssid", ssid);
                if (ssid == null) {
                    ssid = "";
                }
                aVar.m31724t(ssid);
            }
            if (C7461dt.m31667vf().m31694mj(i)) {
                jSONObject.put("wifi_mac", interfaceC9811ju.getAsyncWifiMac());
            } else {
                jSONObject.put("wifi_mac", interfaceC9811ju.getWifiMac(Boolean.valueOf(z)));
            }
            if (z2 && (strM31692mj = C7461dt.m31667vf().m31692mj()) != null) {
                if (TextUtils.isEmpty(strM31692mj)) {
                    strM31692mj = null;
                }
                jSONObject.put("imsi", strM31692mj);
            } else {
                String imsi = interfaceC9811ju.getImsi(Boolean.valueOf(c9363vf.m44253vf()));
                jSONObject.put("imsi", imsi);
                if (imsi == null) {
                    imsi = "";
                }
                aVar.m31719dt(imsi);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(System.currentTimeMillis() - SystemClock.elapsedRealtime());
            jSONObject.put("boot", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(SystemClock.elapsedRealtime());
            jSONObject.put("power_on_time", sb2.toString());
            jSONObject.put("rom_version", interfaceC9811ju.getRomInfo());
            jSONObject.put("rom_new_version", C11137pw.m54596h());
            jSONObject.put("sys_compiling_time", interfaceC9811ju.getCompilingTime());
            jSONObject.put("type", interfaceC9811ju.getDeviceType(z2));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, Build.MANUFACTURER);
            jSONObject.put("model", interfaceC9811ju.getDeviceModel());
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put(Constants.KEY_CONN_TYPE, DeviceUtils.m54175dt());
            if (z2 && (strM31684h = C7461dt.m31667vf().m31684h()) != null) {
                if (TextUtils.isEmpty(strM31684h)) {
                    strM31684h = null;
                }
                jSONObject.put("mac", strM31684h);
            } else {
                String macAddress = interfaceC9811ju.getMacAddress(Boolean.valueOf(c9363vf.m44251a()));
                jSONObject.put("mac", macAddress);
                if (macAddress == null) {
                    macAddress = "";
                }
                aVar.m31722i(macAddress);
            }
            int[] iArrM54259t = C11112ab.m54259t(context);
            jSONObject.put("screen_width", iArrM54259t[0]);
            jSONObject.put("screen_height", iArrM54259t[1]);
            jSONObject.put("oaid", interfaceC9824t.getOAID(z2));
            jSONObject.put("oaid_source", C11135p.m54460vf());
            jSONObject.put("free_space", C11121g.f50982vf);
            jSONObject.put("locale_language", interfaceC9811ju.getLocalLanguage());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.m54180i() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.m54193vf() ? 1 : 0);
            jSONObject.put("cpu_num", C11136po.m54501h());
            jSONObject.put("cpu_max_freq", C11136po.m54518lg());
            jSONObject.put("cpu_min_freq", C11136po.m54531qa());
            jSONObject.put("battery_remaining_pct", (int) DeviceUtils.C11110vf.m54201a(context));
            jSONObject.put("is_charging", DeviceUtils.C11110vf.m54202vf(context));
            jSONObject.put("total_mem", C11136po.m54515l());
            jSONObject.put("total_space", String.valueOf(C11136po.m54484cz()));
            jSONObject.put("free_space_in", String.valueOf(C11136po.m54544tn()));
            jSONObject.put("sdcard_size", String.valueOf(C11136po.m54479c()));
            jSONObject.put("rooted", C11136po.m54481cp());
            if (!C7461dt.m31667vf().m31694mj(i)) {
                jSONObject.put("enable_assisted_clicking", DeviceUtils.m54196w());
            }
            if (z2 && (strM31713y = C7461dt.m31667vf().m31713y()) != null) {
                if (TextUtils.isEmpty(strM31713y)) {
                    strM31713y = null;
                }
                jSONObject.put("mnc", strM31713y);
            } else {
                String mnc = interfaceC9811ju.getMnc();
                jSONObject.put("mnc", mnc);
                if (mnc == null) {
                    mnc = "";
                }
                aVar.m31727w(mnc);
            }
            if (z2 && (strM31682g = C7461dt.m31667vf().m31682g()) != null) {
                if (TextUtils.isEmpty(strM31682g)) {
                    strM31682g = null;
                }
                jSONObject.put("mcc", strM31682g);
            } else {
                String mcc = interfaceC9811ju.getMcc();
                jSONObject.put("mcc", mcc);
                if (mcc == null) {
                    mcc = "";
                }
                aVar.m31723mj(mcc);
            }
            if (z2 && (strM31680fo = C7461dt.m31667vf().m31680fo()) != null) {
                if (TextUtils.isEmpty(strM31680fo)) {
                    strM31680fo = null;
                }
                jSONObject.put("mnc_2", strM31680fo);
            } else {
                String mnc2 = interfaceC9811ju.getMnc2();
                jSONObject.put("mnc_2", mnc2);
                if (mnc2 == null) {
                    mnc2 = "";
                }
                aVar.m31728y(mnc2);
            }
            if (z2 && (strM31716z = C7461dt.m31667vf().m31716z()) != null) {
                if (!TextUtils.isEmpty(strM31716z)) {
                    obj = strM31716z;
                }
                jSONObject.put("mcc_2", obj);
            } else {
                String mcc2 = interfaceC9811ju.getMcc2();
                jSONObject.put("mcc_2", mcc2);
                if (mcc2 == null) {
                    mcc2 = "";
                }
                aVar.m31721g(mcc2);
            }
            if (z2 && (objM31690l = C7461dt.m31667vf().m31690l()) != null) {
                jSONObject.put("download_channel", objM31690l);
            } else {
                String strM31147g = C7388vf.m31147g();
                jSONObject.put("download_channel", strM31147g);
                aVar.m31720fo(strM31147g != null ? strM31147g : "");
            }
            aVar.m31726vf();
            jSONObject.put("is_app_log_con", C6963vf.m26561vf());
            if (z2) {
                String strM31689ju = C7461dt.m31667vf().m31689ju();
                if (!TextUtils.isEmpty(strM31689ju)) {
                    jSONObject.put("applog_did", strM31689ju);
                } else {
                    jSONObject.put("applog_did", interfaceC9824t.getDid());
                }
                jSONObject.put("sec_did", C7632vf.m33057a());
                long jM54178g = DeviceUtils.m54178g();
                if (jM54178g != -1) {
                    jSONObject.put("client_global_did", jM54178g);
                }
                jSONObject.put("sys_vol", DeviceUtils.m54177fo());
                Object objM54316fo = C11117e.m54316fo();
                if (objM54316fo != null) {
                    jSONObject.put("ud", objM54316fo);
                }
                try {
                    jSONObject.put("device_score", Double.parseDouble(C8625vf.m39967vf().m39969vf("DeviceRate", "bytebench_value", C10735vf.m52726dt())));
                } catch (NumberFormatException unused) {
                    jSONObject.put("device_score", -1);
                }
                DeviceUtils.m54192vf(jSONObject);
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            m31831vf(i, th);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private static void m31831vf(int i, Throwable th) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("type", Integer.valueOf(i));
            C10944h.m53426vf().m53489vf("b_ad_req", jSONObject, th);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m31833vf(JSONObject jSONObject, int i) throws JSONException {
        if (!C7463t.m31802vf().m31819vf(i)) {
            m31824a(jSONObject);
            return;
        }
        JSONArray jSONArrayM31691lg = C7461dt.m31667vf().m31691lg();
        if (jSONArrayM31691lg != null) {
            if (jSONArrayM31691lg.length() > 0) {
                jSONObject.put("scheme_success_list", jSONArrayM31691lg);
            }
            if (f31575t.get()) {
                return;
            }
            f31575t.set(true);
            C10182i.m49719a(new AbstractRunnableC10183mj("tt-scheme") { // from class: com.byazt.cxp.vf.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        C7464vf.m31824a(null);
                    } catch (Exception unused) {
                    }
                    C7464vf.f31575t.set(false);
                }
            });
            return;
        }
        m31824a(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static void m31824a(JSONObject jSONObject) throws JSONException {
        Set<String> setM52421xd = C9390c.m44357a().m52421xd();
        if (setM52421xd == null || setM52421xd.size() <= 0) {
            return;
        }
        Map<String, Boolean> mapM54684vf = C11146ww.m54684vf(259200000L);
        final JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (Map.Entry<String, Boolean> entry : mapM54684vf.entrySet()) {
            String key = entry.getKey();
            if (setM52421xd.contains(key)) {
                String scheme = Uri.parse(key).getScheme();
                if (entry.getValue().booleanValue()) {
                    jSONArray.put(scheme);
                } else {
                    jSONArray2.put(scheme);
                }
            }
        }
        if (jSONObject != null && jSONArray.length() > 0) {
            jSONObject.put("scheme_success_list", jSONArray);
        }
        if (jSONObject != null && jSONArray2.length() > 0) {
            jSONObject.put("scheme_fail_list", jSONArray2);
        }
        if (jSONObject == null) {
            C7461dt.m31667vf().m31708vf(jSONArray);
        } else {
            C10182i.m49719a(new AbstractRunnableC10183mj("tt-scheme-save") { // from class: com.byazt.cxp.vf.2
                @Override // java.lang.Runnable
                public void run() {
                    C7461dt.m31667vf().m31708vf(jSONArray);
                }
            });
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String[] m31834vf(int i) {
        try {
            return ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getNewIpAddrs(!m31825a());
        } catch (Exception unused) {
            return new String[]{"", ""};
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m31828vf(String str, int i) {
        return C11143tn.m54632a(str);
    }

    /* JADX INFO: renamed from: t */
    public static String m31827t() {
        if (!TextUtils.isEmpty(f31574dt)) {
            return f31574dt;
        }
        String strM31702vf = C7461dt.m31667vf().m31702vf((String) null);
        f31574dt = strM31702vf;
        return strM31702vf;
    }
}
