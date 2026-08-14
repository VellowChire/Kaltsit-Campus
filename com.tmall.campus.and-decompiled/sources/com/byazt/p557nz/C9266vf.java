package com.byazt.p557nz;

import android.content.Context;
import android.view.ViewGroup;
import com.alibaba.wireless.security.SecExceptionCode;
import com.byazt.ivl.C8460w;
import com.byazt.p664sv.RecyclerView;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.nz.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, SecExceptionCode.SEC_ERROR_ATLAS_ENC_UNKNOWN_ERROR, 16})
public class C9266vf extends RecyclerView.AbstractC10042vf<C9264i> {

    /* JADX INFO: renamed from: dt */
    public final float f41158dt;

    /* JADX INFO: renamed from: t */
    public final float f41160t;

    /* JADX INFO: renamed from: vf */
    public final Context f41161vf;

    /* JADX INFO: renamed from: a */
    public final List<C9262a> f41157a = new ArrayList();

    /* JADX INFO: renamed from: i */
    public final List<C9264i> f41159i = new ArrayList();

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: a */
    public long mo43762a(int i) {
        return i;
    }

    public C9266vf(Context context, float f, float f2) {
        this.f41161vf = context;
        this.f41160t = f;
        this.f41158dt = f2;
    }

    /* JADX INFO: renamed from: vf */
    public void m43771vf(List<C9262a> list) {
        this.f41157a.clear();
        this.f41157a.addAll(list);
        m48761t();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public void mo43769vf(C9264i c9264i) {
        super.mo43769vf(c9264i);
        c9264i.m43744xj();
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
    public C9264i mo43766vf(ViewGroup viewGroup, int i) {
        C9264i c9264i = new C9264i(C8460w.m38709l(this.f41161vf));
        this.f41159i.add(c9264i);
        return c9264i;
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
    public void mo43770vf(C9264i c9264i, int i) {
        List<C9262a> list = this.f41157a;
        c9264i.m43743vf(list.get(i % list.size()), (int) this.f41160t, (int) this.f41158dt);
    }

    @Override // com.byazt.p664sv.RecyclerView.AbstractC10042vf
    /* JADX INFO: renamed from: vf */
    public int mo43765vf() {
        return this.f41157a.size();
    }

    /* JADX INFO: renamed from: dt */
    public void m43763dt() {
        Iterator<C9264i> it = this.f41159i.iterator();
        while (it.hasNext()) {
            it.next().m43744xj();
        }
        this.f41159i.clear();
    }
}
