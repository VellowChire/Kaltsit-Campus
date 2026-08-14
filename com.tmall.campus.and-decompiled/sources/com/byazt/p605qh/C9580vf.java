package com.byazt.p605qh;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3781i;
import com.byazt.p252ab.C6947jq;
import com.byazt.p409hg.C8124vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p789yh.C10907vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qh.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2342, 16})
public class C9580vf {
    /* JADX INFO: renamed from: vf */
    public static String m45927vf(String str, JSONObject jSONObject) {
        C8124vf c8124vfM36529vf;
        if (!TextUtils.isEmpty(str) && jSONObject != null) {
            try {
                if (!str.startsWith("${") || !str.endsWith(C3781i.f5608d) || (c8124vfM36529vf = C8124vf.m36529vf(str.substring(2, str.length() - 1))) == null) {
                    return str;
                }
                Object objM36532vf = c8124vfM36529vf.m36532vf(jSONObject);
                if (objM36532vf instanceof String) {
                    return (String) objM36532vf;
                }
                if (objM36532vf instanceof C10907vf) {
                    return String.valueOf(C6947jq.m26494vf((C10907vf) objM36532vf));
                }
                return String.valueOf(objM36532vf);
            } catch (Throwable th) {
                C8826qa.m41139vf(th);
            }
        }
        return str;
    }
}
