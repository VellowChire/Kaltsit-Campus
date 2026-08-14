package com.byazt.p644rz;

import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.InterfaceC7893g;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.rz.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 150, 80})
public class C9861w implements InterfaceC7893g {

    /* JADX INFO: renamed from: vf */
    public int f44308vf;

    /* JADX INFO: renamed from: vf */
    public void m47413vf(int i) {
        this.f44308vf = i;
    }

    @Override // com.byazt.p378fv.InterfaceC7893g
    /* JADX INFO: renamed from: vf */
    public AbstractC7901qa mo29013vf(InterfaceC7893g.vf vfVar) throws IOException {
        IOException iOException;
        AbstractC7894h abstractC7894hMo34909vf = vfVar.mo34909vf();
        if (C9858mj.m47384vf().m47385vf(this.f44308vf).m47370a() != null) {
            C9858mj.m47384vf().m47385vf(this.f44308vf).m47370a().m47407i();
        }
        String string = abstractC7894hMo34909vf.mo34911a().toString();
        String strM47376vf = C9858mj.m47384vf().m47385vf(this.f44308vf).m47376vf(string);
        if (!string.equals(strM47376vf)) {
            abstractC7894hMo34909vf = abstractC7894hMo34909vf.mo34914mj().m34927vf(strM47376vf).m34920a();
        }
        AbstractC7901qa abstractC7901qaMo34910vf = null;
        try {
            iOException = null;
            abstractC7901qaMo34910vf = vfVar.mo34910vf(abstractC7894hMo34909vf);
        } catch (Exception e) {
            iOException = new IOException(e.getMessage());
            C9858mj.m47384vf().m47385vf(this.f44308vf).m47379vf(abstractC7894hMo34909vf, e);
        }
        C9858mj.m47384vf().m47385vf(this.f44308vf).m47378vf(abstractC7894hMo34909vf, abstractC7901qaMo34910vf);
        if (iOException == null) {
            return abstractC7901qaMo34910vf == null ? vfVar.mo34910vf(abstractC7894hMo34909vf) : abstractC7901qaMo34910vf;
        }
        throw iOException;
    }
}
