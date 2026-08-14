package com.byazt.p794yq;

import android.text.TextUtils;
import com.byazt.p468js.C8572t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ski.C9944a;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.yq.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, 73})
public class C10945i {
    /* JADX INFO: renamed from: vf */
    public static boolean m53498vf(String str, double d) {
        JSONObject jSONObjectM52414wh = C9390c.m44357a().m52414wh();
        if (jSONObjectM52414wh != null && !TextUtils.isEmpty(str)) {
            try {
                double dOptDouble = jSONObjectM52414wh.optDouble(str, d);
                if (dOptDouble >= 1.0d || dOptDouble < 0.0d || C8572t.f37927vf.contains(str)) {
                    return true;
                }
                return C9944a.m48004vf((float) dOptDouble, false);
            } catch (Throwable th) {
                C8826qa.m41126t("sample throwable:" + th.getMessage());
            }
        }
        return true;
    }
}
