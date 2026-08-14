package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Build;
import com.byazt.p545nl.PluginConstants;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.fy */
/* JADX INFO: compiled from: AAIDRemapRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3963fy extends C3966ga {

    /* JADX INFO: renamed from: a */
    public String f6943a;

    /* JADX INFO: renamed from: b */
    public String f6944b;

    /* JADX INFO: renamed from: c */
    public String f6945c;

    /* JADX INFO: renamed from: d */
    public String f6946d;

    /* JADX INFO: renamed from: e */
    public String f6947e;

    /* JADX INFO: renamed from: f */
    public String f6948f;

    /* JADX INFO: renamed from: g */
    public String f6949g;

    /* JADX INFO: renamed from: h */
    public String f6950h;

    /* JADX INFO: renamed from: i */
    public String f6951i;

    /* JADX INFO: renamed from: j */
    public byte[] f6952j;

    public C3963fy(Context context) {
        super(context);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final byte[] getEntityBytes() {
        byte[] bArr = this.f6952j;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", "remap");
            jSONObject.put("package_name", C3945fg.m4290c(this.f6983k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", MUSConfig.ANDROID);
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, "4.3.2");
            String strM4584a = C3961fw.m4584a();
            this.f6943a = strM4584a;
            jSONObject.put("t1", strM4584a);
            jSONObject.put("old_t1", C3958ft.m4569g(this.f6983k));
            String strM4588b = C3961fw.m4588b();
            this.f6944b = strM4588b;
            jSONObject.put("t2", strM4588b);
            jSONObject.put("old_t2", C3958ft.m4571h(this.f6983k));
            String strM4591c = C3961fw.m4591c();
            this.f6945c = strM4591c;
            jSONObject.put("t3", strM4591c);
            jSONObject.put("old_t3", C3958ft.m4573i(this.f6983k));
            String strM4592d = C3961fw.m4592d();
            this.f6946d = strM4592d;
            jSONObject.put("s1", strM4592d);
            jSONObject.put("old_s1", C3958ft.m4575j(this.f6983k));
            String strM4593e = C3961fw.m4593e();
            this.f6947e = strM4593e;
            jSONObject.put("s2", strM4593e);
            jSONObject.put("old_s2", C3958ft.m4577k(this.f6983k));
            String strM4594f = C3961fw.m4594f();
            this.f6948f = strM4594f;
            jSONObject.put("s3", strM4594f);
            jSONObject.put("old_s3", C3958ft.m4579l(this.f6983k));
            String strM4595g = C3961fw.m4595g();
            this.f6949g = strM4595g;
            jSONObject.put("s4", strM4595g);
            jSONObject.put("old_s4", C3958ft.m4581m(this.f6983k));
            jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C3961fw.m4585a(this.f6983k));
            jSONObject.put("android_id", C3948fj.m4416j(this.f6983k));
            jSONObject.put("hostname", C3961fw.m4596h());
            String strM4433z = C3948fj.m4433z(this.f6983k);
            this.f6950h = strM4433z;
            jSONObject.put("gaid", strM4433z);
            jSONObject.put("old_gaid", C3958ft.m4583n(this.f6983k));
            String strM4410g = C3948fj.m4410g(this.f6983k);
            this.f6951i = strM4410g;
            jSONObject.put("oaid", strM4410g);
            jSONObject.put("old_oaid", C3958ft.m4559b(this.f6983k));
            jSONObject.put("aaid", C3958ft.m4561c(this.f6983k));
            jSONObject.put("resetToken", C3958ft.m4567f(this.f6983k));
            jSONObject.put("uabc", C3958ft.m4565e(this.f6983k));
            this.f6952j = C3961fw.m4587a(C3957fs.m4548d(jSONObject.toString().getBytes(SymbolExpUtil.CHARSET_UTF8)), C3957fs.m4543c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
        } catch (Throwable unused) {
        }
        return this.f6952j;
    }
}
