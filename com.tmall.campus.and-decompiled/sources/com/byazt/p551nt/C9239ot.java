package com.byazt.p551nt;

import android.content.Context;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ali.user.mobile.register.RegistConstants;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.byazt.cxp.C7464vf;
import com.byazt.p420hs.C8155a;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8656w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.C10287a;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11114cp;
import com.byazt.p817zn.C11143tn;
import com.byazt.p817zn.DeviceUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import com.ubixnow.ooooo.oO00OOOo;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;
import java.util.UUID;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: renamed from: com.byazt.nt.ot */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 5})
public class C9239ot {
    /* JADX INFO: renamed from: vf */
    public static JSONObject m43565vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
            jSONObject.put("os", interfaceC9811ju.getOs());
            String strM54189vf = DeviceUtils.m54189vf((Boolean) null);
            jSONObject.put("imei", strM54189vf);
            jSONObject.put("imei_md5", C9222c.m43481vf(strM54189vf));
            jSONObject.put("oaid", interfaceC9824t.getOAID(false));
            jSONObject.put("applog_did", interfaceC9824t.getDid());
            jSONObject.put("device_model", interfaceC9811ju.getDeviceModel());
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, interfaceC9811ju.getVendor());
            jSONObject.put("ua", interfaceC9811ju.getUserAgent());
            jSONObject.put(TbAuthConstants.f4322IP, C11143tn.m54635vf());
            jSONObject.put("package_name", C9238n.m43555vf());
            jSONObject.put("publisher_did", C8157vf.m36867l().m36891jq());
            jSONObject.put("android_id", DeviceUtils.m54172a());
            jSONObject.put("os_version", interfaceC9811ju.getOsVersion());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    public static JSONObject m43566vf(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            jSONObject.put("imei", DeviceUtils.m54189vf((Boolean) null));
            jSONObject.put("android_id", DeviceUtils.m54172a());
            jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C7464vf.m31827t());
            jSONObject.put("ssid", interfaceC9811ju.getSSID(null));
            jSONObject.put("wifi_mac", interfaceC9811ju.getWifiMac(null));
            jSONObject.put("imsi", interfaceC9811ju.getImsi(null));
            StringBuilder sb = new StringBuilder();
            sb.append(SystemClock.elapsedRealtime());
            jSONObject.put("power_on_time", sb.toString());
            jSONObject.put("rom_version", C9241pw.m43590vf());
            jSONObject.put("sys_compiling_time", interfaceC9811ju.getCompilingTime());
            jSONObject.put("type", interfaceC9811ju.getDeviceType(false));
            jSONObject.put("os", interfaceC9811ju.getOs());
            jSONObject.put("os_version", interfaceC9811ju.getOsVersion());
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, interfaceC9811ju.getVendor());
            jSONObject.put("device_model", interfaceC9811ju.getDeviceModel());
            jSONObject.put("language", interfaceC9811ju.getLanguage());
            jSONObject.put(Constants.KEY_CONN_TYPE, C11114cp.m54301vf());
            jSONObject.put("mac", interfaceC9811ju.getMacAddress(null));
            jSONObject.put("screen_width", C8656w.m40039a(context));
            jSONObject.put("screen_height", C8656w.m40043t(context));
            jSONObject.put("oaid", ((InterfaceC9824t) C9619dt.getService("embed_applog")).getOAID(false));
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    public static JSONObject m43562a() {
        JSONObject jSONObject = new JSONObject();
        Context context = C8155a.getContext();
        try {
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            String did = ((InterfaceC9824t) C9619dt.getService("embed_applog")).getDid();
            jSONObject.put("device_id", did);
            if (TextUtils.isEmpty(did)) {
                did = UUID.randomUUID().toString();
            }
            jSONObject.put("user_unique_id", did);
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, C10287a.m50322a());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, C10287a.m50323dt());
            jSONObject.put("os", MUSConfig.ANDROID);
            jSONObject.put("os_version", interfaceC9811ju.getOsVersion());
            jSONObject.put("device_model", interfaceC9811ju.getDeviceModel());
            jSONObject.put(CommonCode.MapKey.HAS_RESOLUTION, C8656w.m40043t(C8155a.getContext()) + "x" + C8656w.m40039a(C8155a.getContext()));
            jSONObject.put("language", interfaceC9811ju.getLanguage());
            jSONObject.put("timezone", interfaceC9811ju.getTimeZoneInt());
            jSONObject.put("access", C9223cp.m43487t());
            jSONObject.put("openudid", DeviceUtils.m54172a());
            jSONObject.put(oO00OOOo.OooO0OO, "5685");
            jSONObject.put("display_name", C9237mj.m43546a());
            jSONObject.put("app_version", C9237mj.m43547vf());
            jSONObject.put("package", C9238n.m43555vf());
            jSONObject.put(RegistConstants.REGION_INFO, Locale.getDefault().getCountry());
            jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
            jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
            jSONObject.put("rom", interfaceC9811ju.getRom());
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            m43567vf(context, jSONObject);
            jSONObject.put("display_density", C11112ab.m54289w());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put("density_dpi", C8656w.m40042i(context));
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("build_serial", interfaceC9811ju.getBuildSerial());
            jSONObject.put("version_code", C9238n.m43548a());
            jSONObject.put("udid", DeviceUtils.m54189vf((Boolean) null));
            jSONObject.put("custom", m43563t());
            String strM54635vf = C11143tn.m54635vf();
            if (TextUtils.isEmpty(strM54635vf)) {
                strM54635vf = HttpProxyCacheServer.PROXY_HOST;
            } else if (strM54635vf.contains(SymbolExpUtil.SYMBOL_COMMA)) {
                strM54635vf = m43564vf(strM54635vf);
            }
            jSONObject.put(TbAuthConstants.f4322IP, strM54635vf);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: vf */
    private static void m43567vf(Context context, JSONObject jSONObject) {
        ArrayList<String> arrayListM43639vf;
        if (context == null || jSONObject == null || (arrayListM43639vf = C9249y.m43639vf(context, "MD5")) == null || arrayListM43639vf.isEmpty()) {
            return;
        }
        try {
            jSONObject.put("sig_hash", Build.MANUFACTURER);
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: t */
    private static JSONObject m43563t() {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
            String strM54189vf = DeviceUtils.m54189vf((Boolean) null);
            jSONObject.put("imei", strM54189vf);
            jSONObject.put("imei_md5", C9222c.m43481vf(strM54189vf));
            jSONObject.put("applog_did", interfaceC9824t.getDid());
            jSONObject.put("publisher_did", C8157vf.m36867l().m36891jq());
            jSONObject.put("android_id", DeviceUtils.m54172a());
            jSONObject.put("oaid", interfaceC9824t.getOAID(false));
            return jSONObject;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    /* JADX INFO: renamed from: vf */
    private static String m43564vf(String str) {
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COMMA);
        if (strArrSplit != null && strArrSplit.length > 0 && !TextUtils.isEmpty(strArrSplit[0])) {
            return strArrSplit[0].trim();
        }
        return HttpProxyCacheServer.PROXY_HOST;
    }
}
