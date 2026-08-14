package com.byazt.p619qz;

import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11124i;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qz.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1365, 71})
public class C9683dt extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f43410vf;

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    /* JADX INFO: renamed from: vf */
    public static void m46232vf(C8213cz c8213cz, final C9397gn c9397gn) {
        c8213cz.m37275vf("adInfoDialog", new AbstractC8214dt.a() { // from class: com.byazt.qz.dt.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C9683dt(c9397gn);
            }
        });
    }

    public C9683dt(C9397gn c9397gn) {
        this.f43410vf = new WeakReference<>(c9397gn);
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C7088k c7088kM44626y;
        C9420y.m44864qa().m44877bp();
        C9397gn c9397gn = this.f43410vf.get();
        if (c9397gn == null || (c7088kM44626y = c9397gn.m44626y()) == null) {
            return;
        }
        C11124i.m54371vf(c8232w.getContext(), c7088kM44626y.m28300mi());
    }
}
