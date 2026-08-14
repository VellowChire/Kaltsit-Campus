package com.byazt.p817zn;

import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.zn.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 104, 3})
public class C11126ju {
    /* JADX INFO: renamed from: vf */
    public static boolean m54400vf() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObjectM52229ce = C9390c.m44357a().m52229ce();
        if (jSONObjectM52229ce == null) {
            return false;
        }
        return jCurrentTimeMillis >= jSONObjectM52229ce.optLong("start", 1707480000000L) && jCurrentTimeMillis <= jSONObjectM52229ce.optLong("end", 1707498000000L);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54399a() {
        JSONObject jSONObjectM52229ce = C9390c.m44357a().m52229ce();
        return jSONObjectM52229ce != null && m54400vf() && jSONObjectM52229ce.optInt("force_drop", 0) == 1;
    }
}
