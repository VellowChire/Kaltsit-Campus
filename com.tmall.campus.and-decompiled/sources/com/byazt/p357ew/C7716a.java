package com.byazt.p357ew;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p283bm.C7247i;
import com.byazt.p357ew.InterfaceC7717vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ew.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1179, 63})
public class C7716a {
    /* JADX INFO: renamed from: vf */
    public static String m33684vf(String str, JSONObject jSONObject) {
        InterfaceC7717vf interfaceC7717vfM29962t;
        InterfaceC7717vf.vf vfVarMo26504vf;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                return (!str.startsWith("${") || !str.endsWith(C3781i.f5608d) || (interfaceC7717vfM29962t = C7247i.m29957vf().m29962t()) == null || (vfVarMo26504vf = interfaceC7717vfM29962t.mo26504vf(str.substring(2, str.length() + (-1)))) == null) ? str : (String) vfVarMo26504vf.mo26506vf(jSONObject);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: vf */
    public static Object m33683vf(Object obj, JSONObject jSONObject) {
        if (obj == null) {
            return null;
        }
        String strValueOf = String.valueOf(obj);
        if (TextUtils.isEmpty(strValueOf)) {
            return null;
        }
        return (strValueOf.startsWith("${") && strValueOf.endsWith(C3781i.f5608d)) ? m33684vf(strValueOf, jSONObject) : obj;
    }
}
