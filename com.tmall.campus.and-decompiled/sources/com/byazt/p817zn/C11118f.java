package com.byazt.p817zn;

import android.util.Pair;
import com.byazt.cxp.C7465w;
import com.byazt.p378fv.C7898l;
import com.byazt.p505ln.C8826qa;
import com.byazt.p505ln.C8831vf;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p720vi.C10338i;
import com.byazt.p794yq.C10944h;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.f */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 85})
public class C11118f extends C10338i {
    public C11118f(C7898l c7898l) {
        super(c7898l);
    }

    /* JADX INFO: renamed from: vf */
    public void m54339vf(JSONObject jSONObject, String str) {
        Pair<Integer, ?> pairM31847vf;
        Object obj;
        try {
            pairM31847vf = C7465w.m31838vf().m31847vf(jSONObject.toString(), str);
        } catch (Throwable th) {
            C8826qa.m41126t(th.getMessage());
            pairM31847vf = null;
        }
        if (pairM31847vf != null && (obj = pairM31847vf.first) != null) {
            if (((Integer) obj).intValue() == 4) {
                m50521vf("application/octet-stream", (byte[]) pairM31847vf.second);
                m50511vf(true);
                m50504a("x-pglcypher", String.valueOf(pairM31847vf.first));
                return;
            }
            m50523vf((JSONObject) pairM31847vf.second);
            return;
        }
        C10944h.m53426vf().m53460vf(-1, -1L, str, -1);
        m50519t(C8831vf.m41167vf(jSONObject).toString());
    }

    /* JADX INFO: renamed from: a */
    public void m54337a(JSONObject jSONObject, String str) {
        if (C9390c.m44357a().m52218ac()) {
            m54339vf(jSONObject, str);
        } else {
            m50519t(C8831vf.m41167vf(jSONObject).toString());
        }
    }

    /* JADX INFO: renamed from: t */
    public void m54338t(JSONObject jSONObject, String str) {
        if (C9390c.m44357a().m52387tb()) {
            m54339vf(jSONObject, str);
        } else {
            m50519t(C8831vf.m41167vf(jSONObject).toString());
        }
    }
}
