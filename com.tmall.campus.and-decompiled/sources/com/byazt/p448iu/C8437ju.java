package com.byazt.p448iu;

import com.byazt.p302ci.InterfaceC7354ju;
import com.byazt.p320dd.AbstractC7487t;
import com.byazt.p433if.C8317w;
import com.byazt.p433if.C8318y;
import com.byazt.p527mr.C8965cz;
import com.byazt.p527mr.InterfaceC8978t;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.iu.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1111, 3})
public class C8437ju implements InterfaceC8442t {

    /* JADX INFO: renamed from: a */
    public final InterfaceC7354ju<Float, Float> f37132a;

    /* JADX INFO: renamed from: vf */
    public final String f37133vf;

    public C8437ju(String str, InterfaceC7354ju<Float, Float> interfaceC7354ju) {
        this.f37133vf = str;
        this.f37132a = interfaceC7354ju;
    }

    /* JADX INFO: renamed from: vf */
    public String m38572vf() {
        return this.f37133vf;
    }

    /* JADX INFO: renamed from: a */
    public InterfaceC7354ju<Float, Float> m38571a() {
        return this.f37132a;
    }

    @Override // com.byazt.p448iu.InterfaceC8442t
    /* JADX INFO: renamed from: vf */
    public InterfaceC8978t mo31034vf(C8318y c8318y, C8317w c8317w, AbstractC7487t abstractC7487t) {
        return new C8965cz(c8318y, abstractC7487t, this);
    }
}
