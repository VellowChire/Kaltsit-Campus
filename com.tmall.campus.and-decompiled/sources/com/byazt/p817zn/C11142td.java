package com.byazt.p817zn;

import com.byazt.p271az.C7088k;
import com.byazt.p505ln.C8810e;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.td */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 84})
public class C11142td {
    /* JADX INFO: renamed from: vf */
    public static void m54630vf(JSONObject jSONObject, C7088k c7088k) {
        if (jSONObject == null || c7088k == null) {
            return;
        }
        try {
            JSONObject jSONObjectM40991vf = C8810e.m40988vf().m40991vf(c7088k.m28315n());
            if (jSONObjectM40991vf != null && jSONObjectM40991vf.has("click_calculation_type")) {
                iOptInt = Math.abs(System.currentTimeMillis() - jSONObjectM40991vf.optLong("click_calculation_time", 0L)) <= 2000 ? jSONObjectM40991vf.optInt("click_calculation_type", 0) : 0;
                C8810e.m40988vf().m40989a(c7088k.m28315n());
            }
            int iM28137bh = c7088k.m28137bh();
            int iM28338pb = c7088k.m28338pb();
            jSONObject.put("calculation_method", iM28137bh);
            jSONObject.put("calculation_method_twist", iM28338pb);
            jSONObject.put("click_calculation_type", iOptInt);
        } catch (Throwable unused) {
        }
    }
}
