package com.smartdigimkt.p1303c2;

import com.smartdigimkt.p1372n2.InterfaceC18331m;

/* JADX INFO: renamed from: com.smartdigimkt.c2.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C17608t implements InterfaceC18331m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnClickListenerC17609u f65285a;

    public C17608t(ViewOnClickListenerC17609u viewOnClickListenerC17609u) {
        this.f65285a = viewOnClickListenerC17609u;
    }

    @Override // com.smartdigimkt.p1372n2.InterfaceC18331m
    /* JADX INFO: renamed from: a */
    public final void mo76466a(int i, int i2) {
        switch (i2) {
            case 33:
            case 35:
                if (this.f65285a.f65286a.f65291t < 2) {
                    return;
                }
                break;
            case 34:
                break;
            default:
                return;
        }
        C17589a c17589a = this.f65285a.f65286a.f65250e;
        if (c17589a != null) {
            c17589a.mo76567a(i, i2);
        }
    }
}
