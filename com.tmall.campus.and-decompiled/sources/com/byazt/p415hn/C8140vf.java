package com.byazt.p415hn;

import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p610qo.C9619dt;
import com.byazt.p634rp.InterfaceC9804fj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.C10181g;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.hn.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1759, 16})
public class C8140vf {

    /* JADX INFO: renamed from: a */
    public static boolean f35373a = false;

    /* JADX INFO: renamed from: vf */
    public static volatile boolean f35374vf = false;

    /* JADX INFO: renamed from: vf */
    public static void m36745vf() {
        if (f35373a) {
            return;
        }
        f35373a = true;
        C10181g c10181g = C10181g.f45999a;
        c10181g.m49707vf(11);
        c10181g.m49688dt(C9414td.m44760vf());
        c10181g.m49705t(true);
        c10181g.m49710vf(true);
        c10181g.m49680a(true);
    }

    /* JADX INFO: renamed from: a */
    public static void m36744a() {
        JSONObject jSONObjectM52333my = C9390c.m44357a().m52333my();
        if (jSONObjectM52333my == null) {
            return;
        }
        ((InterfaceC9804fj) C9619dt.getService("thread_service")).updateSettings(jSONObjectM52333my);
        f35374vf = jSONObjectM52333my.optBoolean("can_set_crash", true);
    }
}
