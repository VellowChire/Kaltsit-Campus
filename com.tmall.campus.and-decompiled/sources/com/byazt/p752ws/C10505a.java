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

/* JADX INFO: renamed from: com.byazt.ws.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 63})
public class C10505a extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: a */
    public String f47973a;

    /* JADX INFO: renamed from: vf */
    public SSWebView f47974vf;

    /* JADX INFO: renamed from: vf */
    public static void m51427vf(C8213cz c8213cz, SSWebView sSWebView, String str) {
        c8213cz.m37276vf("start_twist_observer", (AbstractC8219i<?, ?>) new C10505a(sSWebView, str));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        return m51428t();
    }

    public C10505a(SSWebView sSWebView, String str) {
        this.f47974vf = sSWebView;
        this.f47973a = str;
    }

    /* JADX INFO: renamed from: t */
    public JSONObject m51428t() {
        JSONObject jSONObject = new JSONObject();
        try {
            if (C9420y.m44864qa().m44873a(C9390c.getContext()) && this.f47974vf != null) {
                jSONObject.put("code", 0);
                jSONObject.put("codeMsg", "success");
                this.f47974vf.m41257vf(2, C9420y.m44864qa().m44888dt());
                return jSONObject;
            }
            jSONObject.put("code", -1);
            jSONObject.put("codeMsg", "unavailable");
        } catch (Throwable unused) {
        }
        return jSONObject;
    }
}
