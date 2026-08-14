package com.smartdigimkt.p1320e5;

import com.anythink.core.common.inner.p124b.C4691b;
import com.smartdigimkt.p1306c5.C17620a;
import com.smartdigimkt.p1306c5.C17623d;
import com.smartdigimkt.p1308d0.C17633f;
import com.smartdigimkt.p1332g4.AbstractC17996b;
import com.smartdigimkt.p1359l1.InterfaceC18169f;
import com.smartdigimkt.p1371n1.AbstractC18305d;

/* JADX INFO: renamed from: com.smartdigimkt.e5.j */
/* JADX INFO: loaded from: classes6.dex */
public final class C17808j implements InterfaceC18169f {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ AbstractC18305d f65924a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17620a f65925b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ C17809k f65926c;

    public C17808j(C17809k c17809k, AbstractC18305d abstractC18305d, C17620a c17620a) {
        this.f65926c = c17809k;
        this.f65924a = abstractC18305d;
        this.f65925b = c17620a;
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: a */
    public final void mo76784a() {
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: b */
    public final void mo76786b() {
        if (!this.f65924a.mo77338d()) {
            this.f65925b.m76588a(AbstractC17996b.m77003a(C4691b.f13849d, "load fill but ad not ready."));
            this.f65926c.m76592d(this.f65925b);
            return;
        }
        C17623d c17623d = new C17623d();
        c17623d.f65345a = this.f65924a;
        C17620a c17620a = this.f65925b;
        c17620a.f65337r = c17623d;
        this.f65926c.m76593e(c17620a);
    }

    @Override // com.smartdigimkt.p1359l1.InterfaceC18169f
    /* JADX INFO: renamed from: a */
    public final void mo76785a(C17633f c17633f) {
        if (c17633f != null) {
            this.f65925b.m76588a(AbstractC17996b.m77003a("10010", c17633f.m76608a()));
        } else {
            this.f65925b.m76588a(AbstractC17996b.m77003a("10010", "The ad load failed."));
        }
        this.f65926c.m76592d(this.f65925b);
    }
}
