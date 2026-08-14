package com.byazt.p794yq;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.ali.user.mobile.register.RegistConstants;
import com.byakv.p250z.TTEncryptUtils;
import com.byazt.ckr.C7388vf;
import com.byazt.mad.C8890a;
import com.byazt.p254ad.C6963vf;
import com.byazt.p312cu.InterfaceC7433w;
import com.byazt.p376ft.InterfaceC7873a;
import com.byazt.p376ft.InterfaceC7882y;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8828t;
import com.byazt.p505ln.C8831vf;
import com.byazt.p530mv.C8998vf;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9809i;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.p817zn.C11117e;
import com.byazt.p817zn.C11128lg;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11143tn;
import com.byazt.p817zn.DeviceUtils;
import com.huawei.hms.adapter.internal.CommonCode;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.ubixnow.ooooo.oO00OOOo;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p007cj.mobile.utils.Common;

/* JADX INFO: renamed from: com.byazt.yq.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, 16})
public class C10950vf implements InterfaceC7882y {

    /* JADX INFO: renamed from: vf */
    public static final C10950vf f50040vf = new C10950vf();

    /* JADX INFO: renamed from: a */
    public long f50041a;

    /* JADX INFO: renamed from: dt */
    public String f50042dt;

    /* JADX INFO: renamed from: t */
    public int f50043t;

    private C10950vf() {
    }

    /* JADX INFO: renamed from: vf */
    public String m53505vf(Context context) {
        try {
            if (DeviceUtils.m54174a(context)) {
                return "tv";
            }
            if (DeviceUtils.m54195vf(context)) {
                return "android_pad";
            }
            return "android";
        } catch (Throwable unused) {
            return "android";
        }
    }

    @SuppressLint({"HardwareIds"})
    /* JADX INFO: renamed from: vf */
    private JSONObject m53503vf(List<InterfaceC7873a> list, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        Context context = C9390c.getContext();
        try {
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            if (z) {
                jSONObject.put(PluginConstants.KEY_SDK_VERSION, C9414td.f41932i);
                jSONObject.put("display_name", C7388vf.m31154w());
                jSONObject.put("app_version", C7388vf.m31148i());
                jSONObject.put("package", C11136po.m54582y());
                jSONObject.put(RegistConstants.REGION_INFO, Locale.getDefault().getCountry());
                jSONObject.put("tz_name", Calendar.getInstance().getTimeZone().getID());
                jSONObject.put("tz_offset", Calendar.getInstance().getTimeZone().getOffset(System.currentTimeMillis()) / 1000);
                ArrayList<String> arrayListM41152vf = C8828t.m41152vf(context, "MD5");
                if (arrayListM41152vf != null && !arrayListM41152vf.isEmpty()) {
                    jSONObject.put("sig_hash", arrayListM41152vf.get(0));
                }
                jSONObject.put("version_code", C11136po.m54497g());
            }
            jSONObject.put("ua", interfaceC9811ju.getWebViewUA(false));
            C8890a.m41313vf(context, jSONObject);
            jSONObject.put("openudid", DeviceUtils.m54172a());
            jSONObject.put("oaid", ((InterfaceC9824t) C9619dt.getService("embed_applog")).getOAID(false));
            jSONObject.put("ad_sdk_version", C9414td.f41932i);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            jSONObject.put("is_plugin", C9414td.m44760vf());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("client_ipv4", C11143tn.m54632a((String) null));
            jSONObject2.put("client_ipv6", C11143tn.m54631a());
            jSONObject.put("custom", jSONObject2);
            jSONObject.put("sim_op", interfaceC9811ju.getSimOperator());
            jSONObject.put(ProtocolConst.KEY_ROOT, z2 ? 1 : 0);
            jSONObject.put("timezone", interfaceC9811ju.getTimeZoneInt());
            jSONObject.put("access", C8816jq.m41019mj(context));
            jSONObject.put("os", MUSConfig.ANDROID);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            if (TextUtils.isEmpty(this.f50042dt)) {
                this.f50042dt = m53505vf(context);
            }
            jSONObject.put("device_type", this.f50042dt);
            jSONObject.put("device_model", interfaceC9811ju.getDeviceModel());
            jSONObject.put("device_brand", Build.BRAND);
            jSONObject.put("device_manufacturer", Build.MANUFACTURER);
            jSONObject.put("language", Locale.getDefault().getLanguage());
            jSONObject.put(CommonCode.MapKey.HAS_RESOLUTION, C11112ab.m54244i(context) + "x" + C11112ab.m54234dt(context));
            jSONObject.put("display_density", m53502vf(interfaceC9811ju.getDisplayDpi()));
            jSONObject.put("density_dpi", interfaceC9811ju.getDisplayDpi());
            jSONObject.put("device_id", C11128lg.m54407vf());
            int iM26552t = C6963vf.m26552t(list, C8998vf.m42105dt(Common.csjStr));
            if (iM26552t != 0) {
                jSONObject.put(oO00OOOo.OooO0OO, String.valueOf(iM26552t));
            } else {
                jSONObject.put(oO00OOOo.OooO0OO, "1371");
            }
            jSONObject.put("rom", interfaceC9811ju.getRom());
            jSONObject.put("cpu_abi", Build.CPU_ABI);
            jSONObject.put("build_serial", interfaceC9811ju.getBuildSerial());
            jSONObject.put("ut", this.f50043t);
            jSONObject.put("uid", this.f50041a);
            jSONObject.put("locale_language", interfaceC9811ju.getLocalLanguage());
            jSONObject.put("screen_bright", Math.ceil(DeviceUtils.m54180i() * 10.0f) / 10.0d);
            jSONObject.put("is_screen_off", !DeviceUtils.m54193vf() ? 1 : 0);
            jSONObject.put("download_channel", C7388vf.m31147g());
            jSONObject.put("mnc", interfaceC9811ju.getMnc());
            jSONObject.put("mcc", interfaceC9811ju.getMcc());
            jSONObject.put("pan_code_serial", MUSAppMonitor.AvailErrorCode.TEMPLATE_ERROR);
        } catch (Throwable th) {
            C8826qa.m41125dt("log_net", th.getMessage());
        }
        return jSONObject;
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: vf */
    public JSONObject mo34852vf(List<InterfaceC7873a> list, boolean z) {
        if (list != null && !list.isEmpty()) {
            JSONObject jSONObject = new JSONObject();
            boolean z2 = false;
            try {
                m53504vf(list.get(0));
                JSONArray jSONArray = new JSONArray();
                Iterator<InterfaceC7873a> it = list.iterator();
                while (it.hasNext()) {
                    JSONObject jSONObjectMo34749mj = it.next().mo34749mj();
                    if (TextUtils.equals("pangle_live_sdk_monitor", jSONObjectMo34749mj.optString("event"))) {
                        if (!z2) {
                            z2 = true;
                        }
                        jSONObjectMo34749mj.putOpt("nt", Integer.valueOf(C8816jq.m41020t(C9390c.getContext())));
                    }
                    jSONArray.put(jSONObjectMo34749mj);
                }
                jSONObject.put(ProtocolConst.VAL_POSITION_HEADER, m53503vf(list, z2, z));
                jSONObject.put("event_v3", jSONArray);
                jSONObject.put("magic_tag", "ss_app_log");
                jSONObject.put("_gen_time", System.currentTimeMillis());
                return jSONObject;
            } catch (JSONException e) {
                C8826qa.m41126t(e.getMessage());
            }
        }
        return null;
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: vf */
    public byte[] mo34855vf(JSONObject jSONObject, int i) throws Throwable {
        byte[] bArrM53501a = m53501a(jSONObject);
        if (bArrM53501a == null) {
            return null;
        }
        InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
        if (i > 3 && interfaceC9809iM54313a != null) {
            byte[] bArrEncrypt = interfaceC9809iM54313a.encrypt(bArrM53501a);
            if (bArrEncrypt != null) {
                return bArrEncrypt;
            }
            C10944h.m53426vf().m53460vf(3, -1L, "applog", interfaceC9809iM54313a.getSpecificArmorLoadStatus());
            return bArrEncrypt;
        }
        return TTEncryptUtils.m26483vf(bArrM53501a, bArrM53501a.length);
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: a */
    public byte[] mo34845a(JSONObject jSONObject, int i) throws Throwable {
        byte[] bArrM53501a = m53501a(jSONObject);
        InterfaceC9809i interfaceC9809iM54313a = C11117e.m54313a();
        if (bArrM53501a == null || interfaceC9809iM54313a == null || !interfaceC9809iM54313a.getArmorLoadStatus() || i <= 3) {
            return null;
        }
        byte[] bArrEncrypt = interfaceC9809iM54313a.encrypt(bArrM53501a);
        if (bArrEncrypt != null) {
            return bArrEncrypt;
        }
        C10944h.m53426vf().m53460vf(3, -1L, "stats", interfaceC9809iM54313a.getSpecificArmorLoadStatus());
        return bArrEncrypt;
    }

    /* JADX INFO: renamed from: a */
    private byte[] m53501a(JSONObject jSONObject) throws Throwable {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (jSONObject == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Exception e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
        } catch (IOException e2) {
            C8826qa.m41139vf(e2);
        }
        try {
            gZIPOutputStream.write(jSONObject.toString().getBytes());
            gZIPOutputStream.close();
        } catch (Exception e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            C8826qa.m41139vf(e);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException e4) {
                    C8826qa.m41139vf(e4);
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: vf */
    public boolean mo34854vf() {
        return C9420y.m44864qa().m44923oi();
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: a */
    public String mo34844a() {
        return C11136po.m54529pw();
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: t */
    public long mo34851t() {
        long jM52422xj = C9390c.m44357a().m52422xj();
        if (jM52422xj < 0 || jM52422xj == 2147483647L) {
            return 5000L;
        }
        return jM52422xj;
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: dt */
    public int mo34846dt() {
        int iM52350po = C9390c.m44357a().m52350po();
        if (iM52350po < 0 || iM52350po == Integer.MAX_VALUE) {
            return 10;
        }
        return iM52350po;
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: i */
    public InterfaceC7433w mo34849i() {
        return new C10947l(C9530i.m45672vf().m45673a().m53991a());
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: w */
    public String mo34856w() {
        return C11136po.m54492e();
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: mj */
    public String mo34850mj() {
        return C11136po.m54516l("/api/ad/union/sdk/stats/batch/");
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: y */
    public boolean mo34857y() {
        return C9414td.m44760vf();
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: vf */
    public JSONObject mo34853vf(JSONObject jSONObject) {
        if (C9390c.m44357a().m52400us() == 1) {
            return new JSONObject();
        }
        return C8831vf.m41167vf(jSONObject);
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: g */
    public JSONObject mo34848g() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", C11128lg.m54407vf());
            return jSONObject;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m53504vf(InterfaceC7873a interfaceC7873a) {
        String strOptString;
        if (interfaceC7873a == null) {
            return;
        }
        JSONObject jSONObjectMo34749mj = interfaceC7873a.mo34749mj();
        JSONObject jSONObjectOptJSONObject = jSONObjectMo34749mj.optJSONObject("params");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("log_extra", "");
        } else {
            strOptString = jSONObjectMo34749mj.optString("log_extra", "");
        }
        long jM54576w = C11136po.m54576w(strOptString);
        int iM54521mj = C11136po.m54521mj(strOptString);
        if (jM54576w == 0) {
            jM54576w = this.f50041a;
        }
        this.f50041a = jM54576w;
        if (iM54521mj == 0) {
            iM54521mj = this.f50043t;
        }
        this.f50043t = iM54521mj;
    }

    /* JADX INFO: renamed from: vf */
    public static String m53502vf(int i) {
        if (i == 120) {
            return "ldpi";
        }
        if (i == 160) {
            return "mdpi";
        }
        if (i == 240) {
            return "hdpi";
        }
        if (i == 320) {
            return "xhdpi";
        }
        if (i == 480) {
            return "xxhdpi";
        }
        if (i != 640) {
            return "mdpi";
        }
        return "xxxhdpi";
    }

    @Override // com.byazt.p376ft.InterfaceC7882y
    /* JADX INFO: renamed from: fo */
    public int mo34847fo() {
        return C9390c.m44357a().m52387tb() ? 4 : 3;
    }
}
