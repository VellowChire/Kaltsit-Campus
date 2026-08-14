package com.smartdigimkt.p1365m1;

import com.smartdigimkt.p1396r1.C18696p3;
import com.smartdigimkt.p1438y0.InterfaceC19215b;

/* JADX INFO: renamed from: com.smartdigimkt.m1.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18219m implements InterfaceC19215b {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ DialogC18220n f67646a;

    public C18219m(DialogC18220n dialogC18220n) {
        this.f67646a = dialogC18220n;
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77278a(String str) {
        try {
            AbstractC18213g abstractC18213g = this.f67646a.f67652f;
            if (abstractC18213g != null) {
                ((C18696p3) abstractC18213g).mo77278a(str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77279a(String str, boolean z) {
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    public final void close() {
        this.f67646a.dismiss();
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77277a() {
        this.f67646a.dismiss();
    }

    @Override // com.smartdigimkt.p1438y0.InterfaceC19215b
    /* JADX INFO: renamed from: a */
    public final void mo77280a(boolean z) {
        try {
            this.f67646a.f67651e.setVisibility(z ? 4 : 0);
        } catch (Throwable unused) {
        }
    }
}
