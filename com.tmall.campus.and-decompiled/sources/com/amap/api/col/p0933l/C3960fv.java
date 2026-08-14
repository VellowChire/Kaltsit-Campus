package com.amap.api.col.p0933l;

import android.content.Context;
import android.os.Build;
import com.byazt.p545nl.PluginConstants;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.3l.fv */
/* JADX INFO: compiled from: AAIDCreateRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C3960fv extends C3966ga {

    /* JADX INFO: renamed from: a */
    public String f6927a;

    /* JADX INFO: renamed from: b */
    public String f6928b;

    /* JADX INFO: renamed from: c */
    public String f6929c;

    /* JADX INFO: renamed from: d */
    public String f6930d;

    /* JADX INFO: renamed from: e */
    public String f6931e;

    /* JADX INFO: renamed from: f */
    public String f6932f;

    /* JADX INFO: renamed from: g */
    public String f6933g;

    /* JADX INFO: renamed from: h */
    public String f6934h;

    /* JADX INFO: renamed from: i */
    public String f6935i;

    /* JADX INFO: renamed from: j */
    public byte[] f6936j;

    public C3960fv(Context context) {
        super(context);
    }

    @Override // com.amap.api.col.p0933l.AbstractC4020ia
    public final byte[] getEntityBytes() {
        byte[] bArr = this.f6936j;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", AtomString.ATOM_EXT_create);
            jSONObject.put("package_name", C3945fg.m4290c(this.f6983k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", MUSConfig.ANDROID);
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, "4.3.2");
            String strM4584a = C3961fw.m4584a();
            this.f6927a = strM4584a;
            jSONObject.put("t1", strM4584a);
            String strM4588b = C3961fw.m4588b();
            this.f6928b = strM4588b;
            jSONObject.put("t2", strM4588b);
            String strM4591c = C3961fw.m4591c();
            this.f6929c = strM4591c;
            jSONObject.put("t3", strM4591c);
            String strM4592d = C3961fw.m4592d();
            this.f6930d = strM4592d;
            jSONObject.put("s1", strM4592d);
            String strM4593e = C3961fw.m4593e();
            this.f6931e = strM4593e;
            jSONObject.put("s2", strM4593e);
            String strM4594f = C3961fw.m4594f();
            this.f6932f = strM4594f;
            jSONObject.put("s3", strM4594f);
            String strM4595g = C3961fw.m4595g();
            this.f6933g = strM4595g;
            jSONObject.put("s4", strM4595g);
            jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C3961fw.m4585a(this.f6983k));
            jSONObject.put("android_id", C3948fj.m4416j(this.f6983k));
            jSONObject.put("hostname", C3961fw.m4596h());
            String strM4433z = C3948fj.m4433z(this.f6983k);
            this.f6934h = strM4433z;
            jSONObject.put("gaid", strM4433z);
            String strM4410g = C3948fj.m4410g(this.f6983k);
            this.f6935i = strM4410g;
            jSONObject.put("oaid", strM4410g);
            this.f6936j = C3961fw.m4587a(C3957fs.m4548d(jSONObject.toString().getBytes(SymbolExpUtil.CHARSET_UTF8)), C3957fs.m4543c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
        } catch (Throwable unused) {
        }
        return this.f6936j;
    }
}
