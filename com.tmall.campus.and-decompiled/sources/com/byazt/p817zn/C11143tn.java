package com.byazt.p817zn;

import android.text.TextUtils;
import com.anythink.core.common.p120g.C4598c;
import com.byazt.cxp.C7461dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.byazt.zn.tn */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 86})
public class C11143tn {

    /* JADX INFO: renamed from: a */
    public static volatile long f51091a;

    /* JADX INFO: renamed from: vf */
    public static volatile String f51092vf;

    /* JADX INFO: renamed from: vf */
    public static String m54635vf() {
        return ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getNewIpAddrs(false)[0];
    }

    /* JADX INFO: renamed from: a */
    public static String m54631a() {
        return ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getNewIpAddrs(false)[1];
    }

    /* JADX INFO: renamed from: t */
    public static String m54634t() {
        Map<String, String> ipInfoMap = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getIpInfoMap(false);
        String str = ipInfoMap != null ? ipInfoMap.get("zaid_ipv6") : null;
        return TextUtils.isEmpty(str) ? "" : str;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONArray m54636vf(InterfaceC9827vf interfaceC9827vf) {
        JSONArray jSONArray = new JSONArray();
        try {
            Map<String, String> ipInfoMap = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getIpInfoMap(false);
            if (ipInfoMap == null) {
                return jSONArray;
            }
            String str = ipInfoMap.get("register_ipv6");
            return !TextUtils.isEmpty(str) ? new JSONArray(str) : jSONArray;
        } catch (Exception e) {
            C8826qa.m41139vf(e);
            return jSONArray;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String[] m54638vf(boolean z, InterfaceC9827vf interfaceC9827vf) {
        String[] strArr = {"", ""};
        try {
            Map<String, String> ipInfoMap = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getIpInfoMap(z);
            if (ipInfoMap != null) {
                strArr[0] = ipInfoMap.get("enc_ipv4");
                strArr[1] = ipInfoMap.get("enc_ipv6");
                return strArr;
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
        }
        return strArr;
    }

    /* JADX INFO: renamed from: vf */
    public static void m54637vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C7461dt.m31667vf().m31700t("dev14", C8831vf.m41160a(str));
        f51092vf = str;
        f51091a = System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: a */
    public static String m54632a(String str) {
        if (!TextUtils.isEmpty(f51092vf) && !DeviceUtils.m54194vf(f51091a, C4598c.f12292a)) {
            return f51092vf;
        }
        String strM31697t = C7461dt.m31667vf().m31697t("dev14", C4598c.f12292a);
        if (TextUtils.isEmpty(strM31697t)) {
            if (str == null) {
                str = m54635vf();
            }
            f51092vf = str;
        } else {
            f51092vf = C8831vf.m41161t(strM31697t);
        }
        f51091a = System.currentTimeMillis();
        return f51092vf;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m54633a(InterfaceC9827vf interfaceC9827vf) {
        String[] strArr = {"", ""};
        Map<String, String> ipInfoMap = ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getIpInfoMap(false);
        if (ipInfoMap != null) {
            strArr[0] = ipInfoMap.get("local_ipv4");
            strArr[1] = ipInfoMap.get("local_ipv6");
        }
        return strArr;
    }
}
