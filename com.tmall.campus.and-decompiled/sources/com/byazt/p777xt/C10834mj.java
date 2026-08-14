package com.byazt.p777xt;

import com.byazt.p265ar.C7047y;
import com.byazt.p505ln.C8826qa;
import com.byazt.p641rw.InterfaceC9849a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p691tz.AbstractRunnableC10183mj;
import com.byazt.p762xc.C10653ju;
import com.byazt.p823zt.C11196i;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.xt.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 313, 120})
public class C10834mj implements InterfaceC10838y {

    /* JADX INFO: renamed from: vf */
    public InterfaceC9849a f49356vf;

    @Override // com.byazt.p777xt.InterfaceC10838y
    /* JADX INFO: renamed from: vf */
    public void mo52951vf(InterfaceC9849a interfaceC9849a) {
        this.f49356vf = interfaceC9849a;
    }

    @Override // com.byazt.p777xt.InterfaceC10838y
    /* JADX INFO: renamed from: vf */
    public void mo52952vf(final C10653ju c10653ju) {
        if (c10653ju.m51999h() == 1) {
            m52949a(c10653ju);
        } else {
            C11196i.m54935vf(new AbstractRunnableC10183mj("dynamicparse") { // from class: com.byazt.xt.mj.1
                @Override // java.lang.Runnable
                public void run() {
                    C10834mj.this.m52949a(c10653ju);
                }
            }, 5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m52949a(C10653ju c10653ju) {
        try {
            JSONObject jSONObjectM52000i = c10653ju.m52000i();
            JSONObject jSONObject = new JSONObject(jSONObjectM52000i.optString("template_Plugin"));
            JSONObject jSONObjectOptJSONObject = jSONObjectM52000i.optJSONObject("creative");
            C7047y c7047yM52962vf = new C10837w(jSONObject, jSONObjectOptJSONObject, jSONObjectM52000i.optJSONObject("AdSize"), new JSONObject(jSONObjectM52000i.optString("diff_template_Plugin"))).m52962vf(c10653ju.m51995dt(), c10653ju.m52003l(), jSONObjectOptJSONObject.optDouble("score_exact_i18n"), jSONObjectOptJSONObject.optString("comment_num_i18n"), c10653ju);
            try {
                JSONObject jSONObject2 = new JSONObject(jSONObjectOptJSONObject.optString("dynamic_creative"));
                c7047yM52962vf.m27482vf(jSONObject2.optString("color"));
                c7047yM52962vf.m27485vf(jSONObject2.optJSONArray("material_center"));
            } catch (Throwable unused) {
            }
            this.f49356vf.mo45758vf(c7047yM52962vf);
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
    }
}
