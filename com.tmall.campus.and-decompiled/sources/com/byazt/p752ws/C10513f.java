package com.byazt.p752ws;

import android.text.TextUtils;
import com.byazt.bfq.InterfaceC7193i;
import com.byazt.p271az.C7075fj;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8219i;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p468js.C8567dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.f */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 85})
public class C10513f extends AbstractC8219i<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public final C9397gn f47992vf;

    public C10513f(C9397gn c9397gn) {
        this.f47992vf = c9397gn;
    }

    /* JADX INFO: renamed from: vf */
    public static void m51443vf(C8213cz c8213cz, C9397gn c9397gn) {
        c8213cz.m37276vf("sendLog", (AbstractC8219i<?, ?>) new C10513f(c9397gn));
    }

    @Override // com.byazt.p429ia.AbstractC8219i
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public JSONObject mo34650vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        long j;
        JSONObject jSONObjectM44551ju;
        InterfaceC7193i interfaceC7193i;
        JSONObject jSONObject2 = new JSONObject();
        try {
            if (jSONObject != null) {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("extJson");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("category");
                    String strOptString2 = jSONObjectOptJSONObject.optString("tag");
                    String strOptString3 = jSONObjectOptJSONObject.optString("label");
                    if (!this.f47992vf.m44623w(strOptString3)) {
                        jSONObject2.put("code", 1);
                        jSONObject2.put("msg", "is not reportclickother");
                        return jSONObject2;
                    }
                    C7088k c7088kM44626y = this.f47992vf.m44626y();
                    if (C7075fj.m27848a(c7088kM44626y) && TextUtils.equals(strOptString3, "track")) {
                        jSONObject2.put("code", 1);
                        jSONObject2.put("msg", "track is not send");
                        return jSONObject2;
                    }
                    long j2 = 0;
                    try {
                        j = Long.parseLong(jSONObjectOptJSONObject.optString("value"));
                    } catch (Exception unused) {
                        j = 0;
                    }
                    if (j == 0 && c7088kM44626y != null) {
                        try {
                            j = Long.parseLong(c7088kM44626y.mo28171dt());
                        } catch (Exception unused2) {
                        }
                    }
                    try {
                        j2 = Long.parseLong(jSONObjectOptJSONObject.optString("ext_value"));
                    } catch (Exception unused3) {
                    }
                    long j3 = j2;
                    JSONObject jSONObject3 = new JSONObject();
                    String strOptString4 = jSONObjectOptJSONObject.optString("extra");
                    if (!TextUtils.isEmpty(strOptString4)) {
                        try {
                            jSONObject3 = new JSONObject(strOptString4);
                        } catch (Exception unused4) {
                        }
                    }
                    this.f47992vf.m44614vf(strOptString3, jSONObject3);
                    if ("click".equals(strOptString3)) {
                        jSONObjectM44551ju = this.f47992vf.m44551ju(jSONObject3);
                        WeakReference<InterfaceC7193i> weakReferenceM44535fo = this.f47992vf.m44535fo();
                        if (weakReferenceM44535fo != null && (interfaceC7193i = weakReferenceM44535fo.get()) != null) {
                            interfaceC7193i.mo29482a();
                        }
                    } else {
                        jSONObjectM44551ju = jSONObject3;
                    }
                    String strM44599vf = this.f47992vf.m44599vf(strOptString2, strOptString3);
                    String strOptString5 = jSONObjectM44551ju.optString("log_extra");
                    if (c7088kM44626y != null && strOptString3.contains("sanfang") && TextUtils.isEmpty(strOptString5)) {
                        jSONObjectM44551ju.putOpt("log_extra", c7088kM44626y.mo28488w_());
                    }
                    C8567dt.m39508vf(strOptString, strM44599vf, strOptString3, j, j3, jSONObjectM44551ju, this.f47992vf.m44564po());
                    jSONObject2.put("code", 0);
                } else {
                    jSONObject2.put("code", 1);
                    jSONObject2.put("msg", "extJson is null");
                }
            } else {
                jSONObject2.put("code", 1);
                jSONObject2.put("msg", "params is null");
            }
        } catch (Throwable th) {
            C8826qa.m41139vf(th);
            jSONObject2.put("code", 1);
            jSONObject2.put("msg", "exception: " + th.getMessage());
        }
        return jSONObject2;
    }
}
