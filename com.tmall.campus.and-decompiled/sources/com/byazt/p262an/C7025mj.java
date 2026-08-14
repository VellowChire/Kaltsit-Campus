package com.byazt.p262an;

import com.byazt.bdp.C7165mj;
import com.byazt.bdp.C7166t;
import com.byazt.p430ib.AbstractC8256qa;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8263ww;
import com.byazt.p430ib.InterfaceC8236c;
import com.byazt.p430ib.InterfaceC8242g;
import com.byazt.p430ib.InterfaceC8245i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.IOException;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.an.mj */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, 120})
public final class C7025mj implements InterfaceC8236c.vf {

    /* JADX INFO: renamed from: a */
    public final C7165mj f28514a;

    /* JADX INFO: renamed from: dt */
    public final C7166t f28515dt;

    /* JADX INFO: renamed from: fo */
    public final int f28516fo;

    /* JADX INFO: renamed from: g */
    public final int f28517g;

    /* JADX INFO: renamed from: i */
    public final int f28518i;

    /* JADX INFO: renamed from: l */
    public int f28519l;

    /* JADX INFO: renamed from: mj */
    public final InterfaceC8245i f28520mj;

    /* JADX INFO: renamed from: t */
    public final InterfaceC7026t f28521t;

    /* JADX INFO: renamed from: vf */
    public final List<InterfaceC8236c> f28522vf;

    /* JADX INFO: renamed from: w */
    public final C8263ww f28523w;

    /* JADX INFO: renamed from: y */
    public final AbstractC8256qa f28524y;

    /* JADX INFO: renamed from: z */
    public final int f28525z;

    public C7025mj(List<InterfaceC8236c> list, C7165mj c7165mj, InterfaceC7026t interfaceC7026t, C7166t c7166t, int i, C8263ww c8263ww, InterfaceC8245i interfaceC8245i, AbstractC8256qa abstractC8256qa, int i2, int i3, int i4) {
        this.f28522vf = list;
        this.f28515dt = c7166t;
        this.f28514a = c7165mj;
        this.f28521t = interfaceC7026t;
        this.f28518i = i;
        this.f28523w = c8263ww;
        this.f28520mj = interfaceC8245i;
        this.f28524y = abstractC8256qa;
        this.f28517g = i2;
        this.f28516fo = i3;
        this.f28525z = i4;
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC8242g m27007i() {
        return this.f28515dt;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c.vf
    /* JADX INFO: renamed from: a */
    public int mo27005a() {
        return this.f28517g;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c.vf
    /* JADX INFO: renamed from: t */
    public int mo27009t() {
        return this.f28516fo;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c.vf
    /* JADX INFO: renamed from: dt */
    public int mo27006dt() {
        return this.f28525z;
    }

    /* JADX INFO: renamed from: w */
    public C7165mj m27013w() {
        return this.f28514a;
    }

    /* JADX INFO: renamed from: mj */
    public InterfaceC7026t m27008mj() {
        return this.f28521t;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c.vf
    public InterfaceC8245i call() {
        return this.f28520mj;
    }

    /* JADX INFO: renamed from: y */
    public AbstractC8256qa m27014y() {
        return this.f28524y;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c.vf
    /* JADX INFO: renamed from: vf */
    public C8263ww mo27012vf() {
        return this.f28523w;
    }

    @Override // com.byazt.p430ib.InterfaceC8236c.vf
    /* JADX INFO: renamed from: vf */
    public C8250mg mo27010vf(C8263ww c8263ww) throws IOException {
        return m27011vf(c8263ww, this.f28514a, this.f28521t, this.f28515dt);
    }

    /* JADX INFO: renamed from: vf */
    public C8250mg m27011vf(C8263ww c8263ww, C7165mj c7165mj, InterfaceC7026t interfaceC7026t, C7166t c7166t) throws IOException {
        if (this.f28518i >= this.f28522vf.size()) {
            throw new AssertionError();
        }
        this.f28519l++;
        if (this.f28521t != null && !this.f28515dt.m29340vf(c8263ww.m37661vf())) {
            throw new IllegalStateException("network interceptor " + this.f28522vf.get(this.f28518i - 1) + " must retain the same host and port");
        }
        if (this.f28521t != null && this.f28519l > 1) {
            throw new IllegalStateException("network interceptor " + this.f28522vf.get(this.f28518i - 1) + " must call proceed() exactly once");
        }
        C7025mj c7025mj = new C7025mj(this.f28522vf, c7165mj, interfaceC7026t, c7166t, this.f28518i + 1, c8263ww, this.f28520mj, this.f28524y, this.f28517g, this.f28516fo, this.f28525z);
        InterfaceC8236c interfaceC8236c = this.f28522vf.get(this.f28518i);
        C8250mg c8250mgMo26978vf = interfaceC8236c.mo26978vf(c7025mj);
        if (interfaceC7026t != null && this.f28518i + 1 < this.f28522vf.size() && c7025mj.f28519l != 1) {
            throw new IllegalStateException("network interceptor " + interfaceC8236c + " must call proceed() exactly once");
        }
        if (c8250mgMo26978vf == null) {
            throw new NullPointerException("interceptor " + interfaceC8236c + " returned a null response");
        }
        if (c8250mgMo26978vf.m37493y() != null) {
            return c8250mgMo26978vf;
        }
        throw new IllegalStateException("interceptor " + interfaceC8236c + " returned a response with no body");
    }
}
