package com.byazt.p506lp;

import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.C7892fo;
import com.byazt.p430ib.AbstractC8243gn;
import com.byazt.p430ib.C8253ot;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.InputStream;

/* JADX INFO: renamed from: com.byazt.lp.fo */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1475, 88})
public class C8840fo extends AbstractC7890cz {

    /* JADX INFO: renamed from: vf */
    public AbstractC8243gn f39207vf;

    public C8840fo(AbstractC8243gn abstractC8243gn) {
        this.f39207vf = abstractC8243gn;
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: vf */
    public long mo34899vf() {
        AbstractC8243gn abstractC8243gn = this.f39207vf;
        if (abstractC8243gn != null) {
            return abstractC8243gn.mo27028a();
        }
        return -1L;
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: a */
    public String mo34895a() {
        try {
            return this.f39207vf.m37431w();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.byazt.p378fv.AbstractC7890cz, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        AbstractC8243gn abstractC8243gn = this.f39207vf;
        if (abstractC8243gn != null) {
            abstractC8243gn.close();
        }
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: t */
    public InputStream mo34898t() {
        AbstractC8243gn abstractC8243gn = this.f39207vf;
        if (abstractC8243gn != null) {
            return abstractC8243gn.m37429dt();
        }
        return null;
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: dt */
    public byte[] mo34896dt() {
        try {
            return this.f39207vf.m37430i();
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.byazt.p378fv.AbstractC7890cz
    /* JADX INFO: renamed from: i */
    public C7892fo mo34897i() {
        C8253ot c8253otMo27030vf;
        AbstractC8243gn abstractC8243gn = this.f39207vf;
        if (abstractC8243gn == null || (c8253otMo27030vf = abstractC8243gn.mo27030vf()) == null) {
            return null;
        }
        return new C7892fo(c8253otMo27030vf.toString(), c8253otMo27030vf.m37526vf(), c8253otMo27030vf.m37524a(), c8253otMo27030vf.m37525t() != null ? c8253otMo27030vf.m37525t().name() : null);
    }
}
