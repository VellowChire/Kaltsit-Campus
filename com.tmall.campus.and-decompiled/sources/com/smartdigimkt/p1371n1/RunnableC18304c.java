package com.smartdigimkt.p1371n1;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1320e5.C17808j;
import com.smartdigimkt.p1359l1.InterfaceC18169f;

/* JADX INFO: renamed from: com.smartdigimkt.n1.c */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18304c implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC18169f f67882a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ AbstractC18305d f67883b;

    public RunnableC18304c(AbstractC18305d abstractC18305d, C17808j c17808j) {
        this.f67883b = abstractC18305d;
        this.f67882a = c17808j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f67883b.mo77338d()) {
            InterfaceC18169f interfaceC18169f = this.f67882a;
            if (interfaceC18169f != null) {
                interfaceC18169f.mo76786b();
                return;
            }
            return;
        }
        InterfaceC18169f interfaceC18169f2 = this.f67882a;
        if (interfaceC18169f2 != null) {
            interfaceC18169f2.mo76785a(new C17633f(C4691b.f13854i, C4691b.f13816D));
        }
    }
}
