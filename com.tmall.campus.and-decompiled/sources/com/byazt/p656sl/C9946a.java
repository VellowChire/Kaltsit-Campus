package com.byazt.p656sl;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p479kg.C8607vf;
import com.byazt.p479kg.InterfaceC8602a;
import com.byazt.p536na.C9080dt;
import com.byazt.p600qa.C9549fo;
import com.byazt.p600qa.C9551i;
import com.byazt.p600qa.C9552ju;
import com.byazt.p659sp.C9973mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.huawei.hms.adapter.internal.CommonCode;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.HashMap;
import kotlin.text.Typography;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.sl.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 78, 63})
public class C9946a {

    /* JADX INFO: renamed from: vf */
    public static final String[] f44795vf = {"ab_version", "device_brand", "language", "os_api", CommonCode.MapKey.HAS_RESOLUTION, "google_aid", "build_serial", "carrier", "install_id", "package", "app_version", "device_model", "udid", "density_dpi", "aliyun_uuid", "mcc_mnc", "sim_region", "ab_client", "ab_group", "ab_feature", "device_id", "openudid", "clientudid", oO00OOOo.OooO0OO};

    /* JADX INFO: renamed from: a */
    public static final String[] f44794a = {"ab_version", "device_brand", "language", "os_api", CommonCode.MapKey.HAS_RESOLUTION, "google_aid", "build_serial", "carrier", "iid", "app_name", NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, "device_type", AlipayConstant.SSO_ALIPAY_UUID_KEY, "dpi", "aliyun_uuid", "mcc_mnc", "sim_region", "ab_client", "ab_group", "ab_feature", "device_id", "openudid", "clientudid", oO00OOOo.OooO0OO};

    /* JADX INFO: renamed from: vf */
    public static String m48017vf(Context context, JSONObject jSONObject, String str, boolean z, InterfaceC8602a interfaceC8602a) {
        HashMap<String, String> mapM39814vf;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        HashMap map = new HashMap(f44795vf.length + 10);
        int i = 0;
        while (true) {
            String[] strArr = f44795vf;
            if (i >= strArr.length) {
                break;
            }
            String strOptString = jSONObject.optString(strArr[i], null);
            if (!TextUtils.isEmpty(strOptString)) {
                map.put(f44794a[i], strOptString);
            }
            i++;
        }
        if (interfaceC8602a != null) {
            try {
                mapM39814vf = interfaceC8602a.m39814vf(context);
            } catch (Exception e) {
                C9549fo.m45783a(e);
            }
        } else {
            mapM39814vf = null;
        }
        if (C9552ju.m45803t(context) && mapM39814vf != null) {
            map.putAll(mapM39814vf);
        }
        try {
            HashMap<String, String> mapM39815vf = C8607vf.m39841t() == null ? null : C8607vf.m39841t().m39815vf();
            if (mapM39815vf != null) {
                map.putAll(mapM39815vf);
            }
        } catch (Exception e2) {
            C9549fo.m45783a(e2);
        }
        if (C8607vf.f38163t.size() > 0) {
            map.putAll(C8607vf.f38163t);
        }
        if (z) {
            map.put("ssmix", "a");
        }
        String strM45791vf = C9551i.m45791vf(context);
        if (!TextUtils.isEmpty(strM45791vf)) {
            map.put("ac", strM45791vf);
        }
        String str2 = (String) C8607vf.m39842vf("tweaked_channel", "");
        if (TextUtils.isEmpty(str2)) {
            str2 = (String) C8607vf.m39842vf("channel", "");
        }
        if (!TextUtils.isEmpty(str2)) {
            map.put("channel", str2);
        }
        String strOptString2 = jSONObject.optString("os_version", null);
        if (strOptString2 != null && strOptString2.length() > 10) {
            strOptString2 = strOptString2.substring(0, 10);
        }
        map.put("os_version", strOptString2);
        map.put("_rticket", String.valueOf(System.currentTimeMillis()));
        map.put("device_platform", "android");
        int iIntValue = ((Integer) C8607vf.m39842vf("version_code", -1)).intValue();
        if (iIntValue != -1) {
            map.put("version_code", String.valueOf(iIntValue));
        }
        int iIntValue2 = ((Integer) C8607vf.m39842vf("manifest_version_code", -1)).intValue();
        if (iIntValue2 != -1) {
            map.put("manifest_version_code", String.valueOf(iIntValue2));
        }
        int iIntValue3 = ((Integer) C8607vf.m39842vf("update_version_code", -1)).intValue();
        if (iIntValue3 != -1) {
            map.put("update_version_code", String.valueOf(iIntValue3));
        }
        String strM48127vf = C9973mj.m48127vf(jSONObject.optJSONObject("oaid"));
        if (!TextUtils.isEmpty(strM48127vf)) {
            map.put("oaid", strM48127vf);
        }
        String strOptString3 = jSONObject.optString("cdid");
        if (!TextUtils.isEmpty(strOptString3)) {
            map.put("cdid", strOptString3);
        }
        if (!str.endsWith("/")) {
            str = str + "/";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str.indexOf(63) >= 0 ? Typography.amp : '?');
        return C9552ju.m45808vf(sb.toString(), map, "UTF-8");
    }

    /* JADX INFO: renamed from: vf */
    public static String[] m48018vf(C9080dt c9080dt, Context context, JSONObject jSONObject) {
        String str;
        String[] strArrM45835a = c9080dt.m42582mj().m45835a();
        String[] strArr = new String[strArrM45835a.length];
        if (C8607vf.m39853y()) {
            str = "?tt_data=a";
        } else {
            str = "?";
        }
        for (int i = 0; i < strArrM45835a.length; i++) {
            String strM48017vf = m48017vf(context, jSONObject, strArrM45835a[i] + str, true, C8607vf.m39832dt());
            strArr[i] = strM48017vf;
            strArr[i] = C9948vf.m48031vf(strM48017vf, C9948vf.f44798a);
        }
        return strArr;
    }
}
