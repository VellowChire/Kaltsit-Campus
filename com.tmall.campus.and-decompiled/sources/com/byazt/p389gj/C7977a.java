package com.byazt.p389gj;

import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.gj.a */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 57, 63})
public class C7977a implements InterfaceC7893g.vf {

    /* JADX INFO: renamed from: a */
    public AbstractC7894h f34475a;

    /* JADX INFO: renamed from: t */
    public int f34476t = 0;

    /* JADX INFO: renamed from: vf */
    public List<InterfaceC7893g> f34477vf;

    public C7977a(List<InterfaceC7893g> list, AbstractC7894h abstractC7894h) {
        this.f34477vf = list;
        this.f34475a = abstractC7894h;
    }

    @Override // com.byazt.p378fv.InterfaceC7893g.vf
    /* JADX INFO: renamed from: vf */
    public AbstractC7894h mo34909vf() {
        return this.f34475a;
    }

    @Override // com.byazt.p378fv.InterfaceC7893g.vf
    /* JADX INFO: renamed from: vf */
    public AbstractC7901qa mo34910vf(AbstractC7894h abstractC7894h) throws IOException {
        this.f34475a = abstractC7894h;
        int i = this.f34476t + 1;
        this.f34476t = i;
        return this.f34477vf.get(i).mo29013vf(this);
    }
}
