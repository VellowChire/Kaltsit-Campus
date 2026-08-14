package com.byazt.yly;

import android.os.Build;
import android.text.TextUtils;
import com.ali.user.open.tbauth.TbAuthConstants;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.mad.C8890a;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8826qa;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.C11143tn;
import com.byazt.p817zn.DeviceUtils;
import com.byazt.yly.C10935a;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.MUSAppMonitor;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yly.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_UNIFIED_SECURITY_GET_WUA_FAILED, 63})
public class C10935a<T extends C10935a> implements InterfaceC10936vf {

    /* JADX INFO: renamed from: a */
    public String f49796a;

    /* JADX INFO: renamed from: fo */
    public String f49798fo;

    /* JADX INFO: renamed from: h */
    public String f49800h;

    /* JADX INFO: renamed from: i */
    public String f49801i;

    /* JADX INFO: renamed from: ju */
    public String f49802ju;

    /* JADX INFO: renamed from: l */
    public String f49803l;

    /* JADX INFO: renamed from: lg */
    public String f49804lg;

    /* JADX INFO: renamed from: t */
    public String f49806t;

    /* JADX INFO: renamed from: vf */
    public String f49807vf;

    /* JADX INFO: renamed from: y */
    public String f49809y;

    /* JADX INFO: renamed from: z */
    public String f49810z;

    /* JADX INFO: renamed from: dt */
    public String f49797dt = C9414td.f41932i;

    /* JADX INFO: renamed from: w */
    public long f49808w = System.currentTimeMillis() / 1000;

    /* JADX INFO: renamed from: mj */
    public int f49805mj = 0;

    /* JADX INFO: renamed from: g */
    public int f49799g = 0;

    /* JADX INFO: renamed from: jq */
    private T m53376jq() {
        return this;
    }

    /* JADX INFO: renamed from: a */
    public static C10935a<C10935a> m53374a() {
        return new C10935a<>();
    }

    @Override // com.byazt.yly.InterfaceC10936vf
    /* JADX INFO: renamed from: vf */
    public JSONObject mo53398vf() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(getType())) {
                jSONObject.put("type", getType());
            }
            if (!TextUtils.isEmpty(m53380dt())) {
                jSONObject.put("rit", m53380dt());
            }
            if (!TextUtils.isEmpty(m53386i())) {
                jSONObject.put("creative_id", m53386i());
            }
            if (!TextUtils.isEmpty(m53400w())) {
                jSONObject.put("ad_sdk_version", m53400w());
            }
            if (!TextUtils.isEmpty(m53402y())) {
                jSONObject.put("app_version", m53402y());
            } else {
                jSONObject.put("app_version", C11136po.m54494fo());
            }
            if (m53382g() > 0) {
                jSONObject.put("timestamp", m53382g());
            }
            if (m53381fo() > 0) {
                jSONObject.put("adtype", m53381fo());
            }
            if (!TextUtils.isEmpty(m53403z())) {
                jSONObject.put("req_id", m53403z());
            }
            jSONObject.put("error_code", m53388l());
            if (!TextUtils.isEmpty(m53387ju())) {
                jSONObject.put(MUSAppMonitor.ERROR_MSG, m53387ju());
            }
            if (!TextUtils.isEmpty(m53384h())) {
                jSONObject.put("extra", m53384h());
            }
            if (!TextUtils.isEmpty(m53389lg())) {
                jSONObject.put("image_url", m53389lg());
            }
            if (!TextUtils.isEmpty(m53394t())) {
                jSONObject.put("event_extra", m53394t());
            }
            if (!TextUtils.isEmpty(m53391mj())) {
                jSONObject.put("duration", m53391mj());
            }
            if (!TextUtils.isEmpty(C9420y.m44864qa().m44925ot())) {
                jSONObject.put("appid", C9420y.m44864qa().m44925ot());
            }
            if (!TextUtils.isEmpty(m53392qa())) {
                jSONObject.put("ad_info", m53392qa());
            }
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            jSONObject.put("is_plugin", C9414td.m44760vf());
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(Constants.KEY_CONN_TYPE, C8816jq.m41016a(C9390c.getContext()));
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        try {
            jSONObject.put("device_info", m53375cz());
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: cz */
    private JSONObject m53375cz() {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC9811ju interfaceC9811ju = (InterfaceC9811ju) C9619dt.getService("device_info_new");
            InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
            jSONObject.put("os", 1);
            C8890a.m41310t(jSONObject);
            jSONObject.put("oaid", interfaceC9824t.getOAID(false));
            jSONObject.put("model", interfaceC9811ju.getDeviceModel());
            jSONObject.put("android_id", DeviceUtils.m54172a());
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, Build.MANUFACTURER);
            jSONObject.put("package_name", C11136po.m54582y());
            jSONObject.put("ua", interfaceC9811ju.getWebViewUA(false));
            jSONObject.put("applog_did", interfaceC9824t.getDid());
            jSONObject.put(TbAuthConstants.f4322IP, C11143tn.m54635vf());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public String getType() {
        return this.f49807vf;
    }

    /* JADX INFO: renamed from: vf */
    public T m53397vf(String str) {
        this.f49807vf = str;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: t */
    public String m53394t() {
        return this.f49802ju;
    }

    /* JADX INFO: renamed from: a */
    public T m53378a(String str) {
        this.f49802ju = str;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: dt */
    public String m53380dt() {
        return this.f49796a;
    }

    /* JADX INFO: renamed from: t */
    public T m53393t(String str) {
        this.f49796a = str;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: i */
    public String m53386i() {
        return this.f49806t;
    }

    /* JADX INFO: renamed from: dt */
    public T m53379dt(String str) {
        this.f49806t = str;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: w */
    public String m53400w() {
        return this.f49797dt;
    }

    /* JADX INFO: renamed from: mj */
    public String m53391mj() {
        return this.f49800h;
    }

    /* JADX INFO: renamed from: i */
    public T m53385i(String str) {
        this.f49800h = str;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: y */
    public String m53402y() {
        return this.f49801i;
    }

    /* JADX INFO: renamed from: g */
    public long m53382g() {
        return this.f49808w;
    }

    /* JADX INFO: renamed from: vf */
    public T m53396vf(long j) {
        this.f49808w = j;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: fo */
    public int m53381fo() {
        return this.f49805mj;
    }

    /* JADX INFO: renamed from: vf */
    public T m53395vf(int i) {
        this.f49805mj = i;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: z */
    public String m53403z() {
        return this.f49809y;
    }

    /* JADX INFO: renamed from: w */
    public T m53399w(String str) {
        this.f49809y = str;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: l */
    public int m53388l() {
        return this.f49799g;
    }

    /* JADX INFO: renamed from: a */
    public T m53377a(int i) {
        this.f49799g = i;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: ju */
    public String m53387ju() {
        return this.f49798fo;
    }

    /* JADX INFO: renamed from: mj */
    public T m53390mj(String str) {
        this.f49798fo = str;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: h */
    public String m53384h() {
        return this.f49810z;
    }

    /* JADX INFO: renamed from: y */
    public T m53401y(String str) {
        this.f49810z = str;
        return (T) m53376jq();
    }

    /* JADX INFO: renamed from: lg */
    public String m53389lg() {
        return this.f49803l;
    }

    /* JADX INFO: renamed from: qa */
    public String m53392qa() {
        return this.f49804lg;
    }

    /* JADX INFO: renamed from: g */
    public T m53383g(String str) {
        this.f49804lg = str;
        return (T) m53376jq();
    }
}
