package com.byazt.p752ws;

import com.byazt.ogx.C9285a;
import com.byazt.p271az.C7081h;
import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p505ln.C8826qa;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9416vf;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p794yq.C10944h;
import com.byazt.sql.C9992vf;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.ws.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, TTAdConstant.VALUE_CLICK_AREA_OTHER, 120})
public class C10527mj extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f48015vf;

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static void m51459vf(C8213cz c8213cz, final C9397gn c9397gn) {
        c8213cz.m37275vf("commonConvert", new AbstractC8214dt.a() { // from class: com.byazt.ws.mj.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C10527mj(c9397gn);
            }
        });
    }

    public C10527mj(C9397gn c9397gn) {
        this.f48015vf = new WeakReference<>(c9397gn);
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        WeakReference<C9397gn> weakReference;
        C9992vf c9992vfM28290ls;
        JSONObject jSONObjectM48236a;
        C9420y.m44864qa().m44877bp();
        JSONObject jSONObject2 = new JSONObject();
        C7088k c7088kM44827vf = null;
        try {
            try {
                weakReference = this.f48015vf;
            } finally {
                C10944h.m53426vf().m53484vf("commonConvert", "js", 0, jSONObject2);
                C9285a.m43852vf().m43856dt(null);
            }
        } catch (Exception e) {
            C8826qa.m41139vf(e);
        }
        if (weakReference == null) {
            C10944h.m53426vf().m53484vf("commonConvert", "js", 1, jSONObject2);
            C9285a.m43852vf().m43856dt(null);
            return;
        }
        C9397gn c9397gn = weakReference.get();
        if (c9397gn == null) {
            m37285t();
            C10944h.m53426vf().m53484vf("commonConvert", "js", 2, jSONObject2);
            C9285a.m43852vf().m43856dt(null);
            return;
        }
        if (jSONObject == null) {
            C10944h.m53426vf().m53484vf("commonConvert", "js", 3, jSONObject2);
            C9285a.m43852vf().m43856dt(null);
            return;
        }
        c7088kM44827vf = C9416vf.m44827vf(jSONObject);
        int iOptInt = jSONObject.optInt("j_live_saas_param_interaction_type", -1);
        int iOptInt2 = jSONObject.optInt("j_download_adapter_mode", 0);
        int iOptInt3 = jSONObject.optInt("j_common_convert_source", 0);
        if (c7088kM44827vf == null) {
            C10944h.m53426vf().m53484vf("commonConvert", "js", 4, jSONObject2);
            C9285a.m43852vf().m43856dt(c7088kM44827vf);
            return;
        }
        c7088kM44827vf.m28478vf(true);
        jSONObject2.putOpt("live_interaction_type", Integer.valueOf(c7088kM44827vf.mo28235i()));
        jSONObject2.putOpt("ext", c7088kM44827vf.mo28488w_());
        if (c7088kM44827vf.mo28407tn() == null && (c9992vfM28290ls = c7088kM44827vf.m28290ls()) != null && (jSONObjectM48236a = c9992vfM28290ls.m48236a()) != null) {
            c7088kM44827vf.m28441vf(C7081h.m28000vf(jSONObjectM48236a));
        }
        c9397gn.m44608vf(iOptInt3, c7088kM44827vf, iOptInt, iOptInt2);
        try {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("code", 200);
            m37286vf(jSONObject3);
        } catch (Exception e2) {
            C8826qa.m41136vf("xeasy", e2.getMessage());
        }
    }
}
