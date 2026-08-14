package com.byazt.kva;

import android.os.Build;
import android.text.TextUtils;
import com.byazt.p290bv.C7282a;
import com.byazt.p505ln.C8816jq;
import com.byazt.p505ln.C8831vf;
import com.byazt.p505ln.C8832w;
import com.byazt.p545nl.PluginConstants;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p595pw.C9530i;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9811ju;
import com.byazt.p634rp.InterfaceC9824t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p691tz.C10182i;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10338i;
import com.byazt.p809zf.C11065a;
import com.byazt.p817zn.C11136po;
import com.byazt.p817zn.DeviceUtils;
import com.kwad.sdk.api.core.RequestParamsUtils;
import com.meizu.cloud.pushsdk.notification.model.TimeDisplaySetting;
import com.mobile.auth.gatewayauth.Constant;
import com.taobao.accs.common.Constants;
import java.io.IOException;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.kva.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1143, 63})
public class C8728a extends AbstractRunnableC10183mj {
    private C8728a() {
        super("PluginSettingsFetchTask");
    }

    /* JADX INFO: renamed from: com.byazt.kva.a$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 1143, 108})
    public static class vf {

        /* JADX INFO: renamed from: vf */
        public static final C8728a f38699vf = new C8728a();
    }

    /* JADX INFO: renamed from: a */
    public static C8728a m40437a() {
        return vf.f38699vf;
    }

    /* JADX INFO: renamed from: t */
    public void m40440t() {
        if (C8816jq.m41021vf(C9390c.getContext())) {
            C10182i.m49719a(this);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C10338i c10338iM53991a = C9530i.m45672vf().m45673a().m53991a();
        c10338iM53991a.m50510vf(C11136po.m54588z("/api/ad/union/sdk/settings/plugins"));
        c10338iM53991a.m50504a(RequestParamsUtils.USER_AGENT_KEY, ((InterfaceC9811ju) C9619dt.getService("device_info_new")).getWebViewUA(false));
        c10338iM53991a.m50523vf(C8831vf.m41167vf(m40438dt()));
        c10338iM53991a.m50520vf(new AbstractC10149vf() { // from class: com.byazt.kva.a.1
            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                if (c11065a == null || !c11065a.m53977g() || TextUtils.isEmpty(c11065a.m53978i())) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(c11065a.m53978i());
                    if (jSONObject.optInt("cypher") == 3) {
                        String strM41161t = C8831vf.m41161t(jSONObject.optString("message"));
                        if (TextUtils.isEmpty(strM41161t)) {
                            return;
                        }
                        C8729t.m40463vf().m40483vf(new JSONObject(strM41161t).optJSONArray("plugins"));
                    }
                } catch (JSONException unused) {
                }
            }

            @Override // com.byazt.p682tq.AbstractC10149vf
            /* JADX INFO: renamed from: vf */
            public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                try {
                    Iterator<String> itKeys = C9420y.m44864qa().m44964xj().keys();
                    while (itKeys.hasNext()) {
                        C8729t.m40463vf().m40481vf(itKeys.next(), 1007);
                    }
                } catch (Throwable unused) {
                }
            }
        });
    }

    /* JADX INFO: renamed from: dt */
    private JSONObject m40438dt() {
        JSONObject jSONObject = new JSONObject();
        try {
            C9619dt.getService("device_info_new");
            InterfaceC9824t interfaceC9824t = (InterfaceC9824t) C9619dt.getService("embed_applog");
            jSONObject.put("oaid", interfaceC9824t.getOAID(false));
            jSONObject.put(Constants.KEY_CONN_TYPE, C8816jq.m41016a(C9390c.getContext()));
            jSONObject.put("os", 1);
            jSONObject.put("os_api", Build.VERSION.SDK_INT);
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, C9414td.f41932i);
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, "7.6.1.1");
            jSONObject.put("package_name", C11136po.m54582y());
            jSONObject.put("app_version", C11136po.m54494fo());
            jSONObject.put("app_code", C11136po.m54497g());
            jSONObject.put(Constant.LOGIN_ACTIVITY_VENDOR_KEY, Build.MANUFACTURER);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            String strM44925ot = C9420y.m44864qa().m44925ot();
            jSONObject.put(TimeDisplaySetting.TIME_DISPLAY_SETTING, jCurrentTimeMillis);
            jSONObject.put("app_id", strM44925ot);
            String strConcat = "";
            if (strM44925ot != null) {
                strConcat = strM44925ot.concat(String.valueOf(jCurrentTimeMillis)).concat(C9414td.f41932i);
            }
            jSONObject.put("req_sign", C8832w.m41168a(strConcat));
            jSONObject.put("channel", C9414td.f41937y);
            jSONObject.put("applog_did", interfaceC9824t.getDid());
            jSONObject.put("imei", DeviceUtils.m54189vf((Boolean) null));
            jSONObject.put("source", 1);
            jSONObject.put("device_abi", C7282a.m30267vf());
            jSONObject.put("plugins", m40439i());
            jSONObject.put("csj_type", C9420y.m44864qa().m44920mp() ? 1 : 0);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: i */
    private JSONObject m40439i() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObjectM44964xj = C9420y.m44864qa().m44964xj();
        boolean zM52424xq = C9390c.m44357a().m52424xq();
        if (jSONObjectM44964xj != null) {
            Iterator<String> itKeys = jSONObjectM44964xj.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    JSONObject jSONObjectOptJSONObject = jSONObjectM44964xj.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        jSONObjectOptJSONObject.put("plugin_update_network", C9420y.m44864qa().m44928pw().m41954vf(next));
                    }
                    if (zM52424xq && next.equals("com.byted.live.lite")) {
                        jSONObject.putOpt(C8729t.m40443a(), jSONObjectOptJSONObject);
                    } else {
                        jSONObject.putOpt(next, jSONObjectOptJSONObject);
                    }
                }
            }
        }
        return jSONObject;
    }
}
