package com.byazt.p752ws;

import com.byazt.lrx.SSWebView;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.r */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 474})
public class C10536r extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public String f48026a;

    /* JADX INFO: renamed from: vf */
    public SSWebView f48027vf;

    /* JADX INFO: renamed from: vf */
    public static void m51473vf(C8213cz c8213cz, SSWebView sSWebView, String str) {
        c8213cz.m37276vf("close_wobble_observer", (AbstractC8219i<?, ?>) new C10536r(sSWebView, str));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        return m51474t();
    }

    public C10536r(SSWebView sSWebView, String str) {
        this.f48027vf = sSWebView;
        this.f48026a = str;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m51474t() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (C9420y.m44864qa().m44956vf(C9390c.getContext()) && this.f48027vf != null) {
                jSONObject.put("code", 0);
                jSONObject.put("codeMsg", "success");
                this.f48027vf.m41254O_();
                return jSONObject;
            }
            jSONObject.put("code", -1);
            jSONObject.put("codeMsg", "unavailable");
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
