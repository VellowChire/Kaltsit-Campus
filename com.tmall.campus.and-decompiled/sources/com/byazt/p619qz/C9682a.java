package com.byazt.p619qz;

import com.byazt.p429ia.AbstractC8214dt;
import com.byazt.p429ia.C8213cz;
import com.byazt.p429ia.C8232w;
import com.byazt.p575oy.C9397gn;
import com.byazt.p675tg.InterfaceC10114vf;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.qz.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1365, 63})
public final class C9682a extends AbstractC8214dt<JSONObject, JSONObject> {

    /* JADX INFO: renamed from: vf */
    public static WeakReference<vf> f43407vf;

    /* JADX INFO: renamed from: a */
    public WeakReference<C9397gn> f43408a;

    /* JADX INFO: renamed from: com.byazt.qz.a$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo35981vf();

        /* JADX INFO: renamed from: vf */
        void mo35982vf(int i);
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: dt */
    public void mo37283dt() {
    }

    private C9682a(C9397gn c9397gn) {
        this.f43408a = new WeakReference<>(c9397gn);
    }

    /* JADX INFO: renamed from: vf */
    public static void m46230vf(C8213cz c8213cz, final C9397gn c9397gn) {
        c8213cz.m37275vf("onClickBrowseCloseCallback", new AbstractC8214dt.a() { // from class: com.byazt.qz.a.1
            @Override // com.byazt.p429ia.AbstractC8214dt.a
            /* JADX INFO: renamed from: vf */
            public AbstractC8214dt mo37291vf() {
                return new C9682a(c9397gn);
            }
        });
    }

    @Override // com.byazt.p429ia.AbstractC8214dt
    /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo37287vf(JSONObject jSONObject, C8232w c8232w) throws Exception {
        WeakReference<vf> weakReference = f43407vf;
        vf vfVar = weakReference != null ? weakReference.get() : null;
        if (this.f43408a == null || jSONObject == null) {
            if (vfVar != null) {
                vfVar.mo35981vf();
                return;
            }
            return;
        }
        int iOptInt = jSONObject.optInt("remainTime", Integer.MIN_VALUE);
        if (iOptInt == Integer.MIN_VALUE) {
            if (vfVar != null) {
                vfVar.mo35981vf();
            }
        } else if (vfVar != null) {
            vfVar.mo35982vf(iOptInt);
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m46231vf(vf vfVar) {
        f43407vf = new WeakReference<>(vfVar);
    }
}
