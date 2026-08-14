package com.byazt.p539nd;

import com.byazt.p271az.C7088k;
import com.byazt.p399gv.C8075y;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.nd.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 24, 80})
public class C9128w<T> implements InterfaceC9124i<T> {

    /* JADX INFO: renamed from: vf */
    public final InterfaceC9124i<T> f40508vf;

    public C9128w(InterfaceC9124i<T> interfaceC9124i) {
        this.f40508vf = interfaceC9124i;
    }

    @Override // com.byazt.p539nd.InterfaceC9124i
    /* JADX INFO: renamed from: vf */
    public void mo36810vf(final T t, final boolean z, final C7088k c7088k) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.nd.w.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                if (C9128w.this.f40508vf != null) {
                    C9128w.this.f40508vf.mo36810vf(t, z, c7088k);
                }
            }
        });
    }

    @Override // com.byazt.p539nd.InterfaceC9124i
    /* JADX INFO: renamed from: vf */
    public void mo36809vf(final T t) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.nd.w.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                if (C9128w.this.f40508vf != null) {
                    C9128w.this.f40508vf.mo36809vf(t);
                }
            }
        });
    }

    @Override // com.byazt.p539nd.InterfaceC9124i
    /* JADX INFO: renamed from: vf */
    public void mo36808vf(final int i, final String str) {
        C8075y.m36205vf(new Runnable() { // from class: com.byazt.nd.w.3
            @Override // java.lang.Runnable
            public void run() {
                if (C9128w.this.f40508vf != null) {
                    C9128w.this.f40508vf.mo36808vf(i, str);
                }
            }
        });
    }
}
