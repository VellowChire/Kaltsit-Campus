package com.byazt.p619qz;

import com.byazt.p271az.C7088k;
import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11124i;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qz.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1365, 73})
public class C9684i extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public WeakReference<C9397gn> f43412vf;

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    public C9684i(C9397gn c9397gn) {
        this.f43412vf = new WeakReference<>(c9397gn);
    }

    /* JADX INFO: renamed from: vf */
    public static void m46233vf(C8213cz c8213cz, final C9397gn c9397gn) {
        c8213cz.m37275vf("openPrivacy", new AbstractC8214dt.a() { // from class: com.byazt.qz.i.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C9684i(c9397gn);
            }
        });
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        C9397gn c9397gn;
        C7088k c7088kM44626y;
        WeakReference<C9397gn> weakReference = this.f43412vf;
        if (weakReference == null || (c9397gn = weakReference.get()) == null || (c7088kM44626y = c9397gn.m44626y()) == null) {
            return;
        }
        C11124i.m54369vf(c8232w.getContext(), c7088kM44626y);
        c9397gn.m44534fj();
    }
}
