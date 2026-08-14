package com.byazt.p568on;

import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.C9907w;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.on.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1708, 16})
public class C9323vf extends AbstractC9896dt {

    /* JADX INFO: renamed from: vf */
    public final C9321a f41310vf;

    public C9323vf(C9321a c9321a) {
        this.f41310vf = c9321a;
    }

    @Override // com.byazt.p649se.AbstractC9896dt
    public List<C9907w> getFilterWords() {
        C9321a c9321a = this.f41310vf;
        if (c9321a == null) {
            return null;
        }
        return c9321a.m44044vf();
    }
}
