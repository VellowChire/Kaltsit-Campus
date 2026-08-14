package com.amap.api.col.p094s;

import android.content.Context;
import android.os.Build;
import com.byazt.p545nl.PluginConstants;
import com.taobao.android.weex_framework.common.MUSConfig;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import mtopsdk.common.util.SymbolExpUtil;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.amap.api.col.s.cg */
/* JADX INFO: compiled from: AAIDCreateRequest.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C4177cg extends C4182cl {

    /* JADX INFO: renamed from: a */
    public String f8567a;

    /* JADX INFO: renamed from: b */
    public String f8568b;

    /* JADX INFO: renamed from: c */
    public String f8569c;

    /* JADX INFO: renamed from: d */
    public String f8570d;

    /* JADX INFO: renamed from: e */
    public String f8571e;

    /* JADX INFO: renamed from: f */
    public String f8572f;

    /* JADX INFO: renamed from: g */
    public String f8573g;

    /* JADX INFO: renamed from: h */
    public String f8574h;

    /* JADX INFO: renamed from: i */
    public String f8575i;

    /* JADX INFO: renamed from: j */
    public byte[] f8576j;

    public C4177cg(Context context) {
        super(context);
    }

    @Override // com.amap.api.col.p094s.AbstractC4218du
    /* JADX INFO: renamed from: g */
    public final byte[] mo5810g() {
        byte[] bArr = this.f8576j;
        if (bArr != null) {
            return bArr;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("method", AtomString.ATOM_EXT_create);
            jSONObject.put("package_name", C4161br.m5922c(this.f8598k));
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("os_type", MUSConfig.ANDROID);
            jSONObject.put(PluginConstants.KEY_SDK_VERSION, "4.3.2");
            String strM6207a = C4178ch.m6207a();
            this.f8567a = strM6207a;
            jSONObject.put("t1", strM6207a);
            String strM6211b = C4178ch.m6211b();
            this.f8568b = strM6211b;
            jSONObject.put("t2", strM6211b);
            String strM6214c = C4178ch.m6214c();
            this.f8569c = strM6214c;
            jSONObject.put("t3", strM6214c);
            String strM6215d = C4178ch.m6215d();
            this.f8570d = strM6215d;
            jSONObject.put("s1", strM6215d);
            String strM6216e = C4178ch.m6216e();
            this.f8571e = strM6216e;
            jSONObject.put("s2", strM6216e);
            String strM6217f = C4178ch.m6217f();
            this.f8572f = strM6217f;
            jSONObject.put("s3", strM6217f);
            String strM6218g = C4178ch.m6218g();
            this.f8573g = strM6218g;
            jSONObject.put("s4", strM6218g);
            jSONObject.put(AlipayConstant.SSO_ALIPAY_UUID_KEY, C4178ch.m6208a(this.f8598k));
            jSONObject.put("android_id", C4165bv.m6040j(this.f8598k));
            jSONObject.put("hostname", C4178ch.m6219h());
            String strM6053u = C4165bv.m6053u(this.f8598k);
            this.f8574h = strM6053u;
            jSONObject.put("gaid", strM6053u);
            String strM6035g = C4165bv.m6035g(this.f8598k);
            this.f8575i = strM6035g;
            jSONObject.put("oaid", strM6035g);
            this.f8576j = C4178ch.m6210a(C4174cd.m6172d(jSONObject.toString().getBytes(SymbolExpUtil.CHARSET_UTF8)), C4174cd.m6167c("YWDR1a2R2WEd0M3RXdHRocg==").getBytes());
        } catch (Throwable unused) {
        }
        return this.f8576j;
    }
}
