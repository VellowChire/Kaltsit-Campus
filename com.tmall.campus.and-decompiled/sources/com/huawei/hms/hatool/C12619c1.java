package com.huawei.hms.hatool;

import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.huawei.hms.hatool.c1 */
/* JADX INFO: loaded from: classes5.dex */
public class C12619c1 extends AbstractC12650n {

    /* JADX INFO: renamed from: b */
    public String f53275b = "";

    /* JADX INFO: renamed from: c */
    public String f53276c = "";

    /* JADX INFO: renamed from: d */
    public String f53277d = "";

    /* JADX INFO: renamed from: e */
    public String f53278e = "";

    /* JADX INFO: renamed from: f */
    public String f53279f = "";

    /* JADX INFO: renamed from: g */
    public String f53280g;

    @Override // com.huawei.hms.hatool.InterfaceC12660s
    /* JADX INFO: renamed from: a */
    public JSONObject mo56739a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("androidid", this.f53384a);
        jSONObject.put("oaid", this.f53280g);
        jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, this.f53279f);
        jSONObject.put("upid", this.f53278e);
        jSONObject.put("imei", this.f53275b);
        jSONObject.put("sn", this.f53276c);
        jSONObject.put("udid", this.f53277d);
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public void m56740b(String str) {
        this.f53275b = str;
    }

    /* JADX INFO: renamed from: c */
    public void m56741c(String str) {
        this.f53280g = str;
    }

    /* JADX INFO: renamed from: d */
    public void m56742d(String str) {
        this.f53276c = str;
    }

    /* JADX INFO: renamed from: e */
    public void m56743e(String str) {
        this.f53277d = str;
    }

    /* JADX INFO: renamed from: f */
    public void m56744f(String str) {
        this.f53278e = str;
    }

    /* JADX INFO: renamed from: g */
    public void m56745g(String str) {
        this.f53279f = str;
    }
}
