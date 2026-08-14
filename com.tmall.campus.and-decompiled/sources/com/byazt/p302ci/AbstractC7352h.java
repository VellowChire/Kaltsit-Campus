package com.byazt.p302ci;

import com.byazt.p297cd.C7333vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.ci.h */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1097, 417})
public abstract class AbstractC7352h<V, O> implements InterfaceC7354ju<V, O> {

    /* JADX INFO: renamed from: vf */
    public final List<C7333vf<V>> f31037vf;

    public AbstractC7352h(List<C7333vf<V>> list) {
        this.f31037vf = list;
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: t */
    public List<C7333vf<V>> mo31023t() {
        return this.f31037vf;
    }

    @Override // com.byazt.p302ci.InterfaceC7354ju
    /* JADX INFO: renamed from: a */
    public boolean mo31022a() {
        return this.f31037vf.isEmpty() || (this.f31037vf.size() == 1 && this.f31037vf.get(0).m30954i());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.f31037vf.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(this.f31037vf.toArray()));
        }
        return sb.toString();
    }
}
