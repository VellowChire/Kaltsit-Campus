package com.byazt.p377fu;

import android.app.Dialog;
import com.byazt.p271az.C7084if;
import com.byazt.p271az.C7088k;
import com.byazt.p331dq.InterfaceC7545vf;
import com.byazt.p334dt.C7555a;
import com.byazt.p580pd.InterfaceC9446vf;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.yly.C10935a;
import com.byazt.yly.InterfaceC10936vf;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.fu.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 493, 16})
public class C7888vf implements InterfaceC9446vf {

    /* JADX INFO: renamed from: vf */
    public final C7088k f33785vf;

    @Override // com.byazt.p580pd.InterfaceC9446vf
    /* JADX INFO: renamed from: vf */
    public boolean mo34884vf(String str, Dialog dialog) {
        return false;
    }

    public C7888vf(C7088k c7088k) {
        this.f33785vf = c7088k;
    }

    @Override // com.byazt.p580pd.InterfaceC9446vf
    /* JADX INFO: renamed from: vf */
    public boolean mo34883vf(C9907w c9907w, String str, Dialog dialog) {
        if (!"7:1".equals(c9907w.getId())) {
            return false;
        }
        C10944h.m53426vf().m53441a(new InterfaceC7545vf() { // from class: com.byazt.fu.vf.1
            @Override // com.byazt.p331dq.InterfaceC7545vf
            /* JADX INFO: renamed from: vf */
            public InterfaceC10936vf mo27576vf() throws Exception {
                C10935a c10935aM53397vf = C10935a.m53374a().m53397vf("stats_feedback_cannot_close");
                if (C7888vf.this.f33785vf != null) {
                    c10935aM53397vf.m53399w(C7888vf.this.f33785vf.mo28151cp()).m53401y(C7888vf.this.f33785vf.mo28488w_());
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("render_control", C7084if.m28049a(C7888vf.this.f33785vf));
                    jSONObject.put("ad_info", C7888vf.this.f33785vf.m28300mi());
                    jSONObject.put("render_sequence", C7084if.m28049a(C7888vf.this.f33785vf));
                    c10935aM53397vf.m53378a(jSONObject.toString());
                }
                return c10935aM53397vf;
            }
        }, "stats_feedback_cannot_close");
        return true;
    }

    /* JADX INFO: renamed from: vf */
    public static void m34889vf(C7555a c7555a, C7088k c7088k) {
        if (c7555a == null || c7088k == null) {
            return;
        }
        c7555a.addInterceptor(new C7888vf(c7088k));
    }
}
