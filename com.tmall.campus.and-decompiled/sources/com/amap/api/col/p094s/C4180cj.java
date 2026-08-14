package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Build;
import com.byazt.p545nl.PluginConstants;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.cj */
/* JADX INFO: compiled from: AAIDRemapRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4180cj extends C4182cl {

    /* JADX INFO: renamed from: a */
    public String f8583a;

    /* JADX INFO: renamed from: b */
    public String f8584b;

    /* JADX INFO: renamed from: c */
    public String f8585c;

    /* JADX INFO: renamed from: d */
    public String f8586d;

    /* JADX INFO: renamed from: e */
    public String f8587e;

    /* JADX INFO: renamed from: f */
    public String f8588f;

    /* JADX INFO: renamed from: g */
    public String f8589g;

    /* JADX INFO: renamed from: h */
    public String f8590h;

    /* JADX INFO: renamed from: i */
    public String f8591i;

    /* JADX INFO: renamed from: j */
    public byte[] f8592j;

    public C4180cj(Context context) {
        super(context);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: g */
    public final byte[] mo5810g() {
        byte[] bArr = this.f8592j;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "remap");
            jSONObject.put("package_name", C4161br.m5922c(this.f8598k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", MUSConfig.ANDROID);
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, "4.3.2");
            String strM6207a = C4178ch.m6207a();
            this.f8583a = strM6207a;
            jSONObject.put("t1", strM6207a);
            jSONObject.put("old_t1", C4175ce.m6192g(this.f8598k));
            String strM6211b = C4178ch.m6211b();
            this.f8584b = strM6211b;
            jSONObject.put("t2", strM6211b);
            jSONObject.put("old_t2", C4175ce.m6194h(this.f8598k));
            String strM6214c = C4178ch.m6214c();
            this.f8585c = strM6214c;
            jSONObject.put("t3", strM6214c);
            jSONObject.put("old_t3", C4175ce.m6196i(this.f8598k));
            String strM6215d = C4178ch.m6215d();
            this.f8586d = strM6215d;
            jSONObject.put("s1", strM6215d);
            jSONObject.put("old_s1", C4175ce.m6198j(this.f8598k));
            String strM6216e = C4178ch.m6216e();
            this.f8587e = strM6216e;
            jSONObject.put("s2", strM6216e);
            jSONObject.put("old_s2", C4175ce.m6200k(this.f8598k));
            String strM6217f = C4178ch.m6217f();
            this.f8588f = strM6217f;
            jSONObject.put("s3", strM6217f);
            jSONObject.put("old_s3", C4175ce.m6202l(this.f8598k));
            String strM6218g = C4178ch.m6218g();
            this.f8589g = strM6218g;
            jSONObject.put("s4", strM6218g);
            jSONObject.put("old_s4", C4175ce.m6204m(this.f8598k));
            jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C4178ch.m6208a(this.f8598k));
            jSONObject.put("android_id", C4165bv.m6040j(this.f8598k));
            jSONObject.put("hostname", C4178ch.m6219h());
            String strM6053u = C4165bv.m6053u(this.f8598k);
            this.f8590h = strM6053u;
            jSONObject.put("gaid", strM6053u);
            jSONObject.put("old_gaid", C4175ce.m6206n(this.f8598k));
            String strM6035g = C4165bv.m6035g(this.f8598k);
            this.f8591i = strM6035g;
            jSONObject.put("oaid", strM6035g);
            jSONObject.put("old_oaid", C4175ce.m6182b(this.f8598k));
            jSONObject.put("aaid", C4175ce.m6184c(this.f8598k));
            jSONObject.put("resetToken", C4175ce.m6190f(this.f8598k));
            jSONObject.put("uabc", C4175ce.m6188e(this.f8598k));
            this.f8592j = C4178ch.m6210a(C4174cd.m6172d(jSONObject.toString().getBytes(SymbolExpUtil.CHARSET_UTF8)), C4174cd.m6167c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
        } catch (Throwable unused) {
        }
        return this.f8592j;
    }
}
