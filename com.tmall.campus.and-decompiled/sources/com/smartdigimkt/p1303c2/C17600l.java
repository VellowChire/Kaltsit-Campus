package com.smartdigimkt.p1303c2;

import com.smartdigimkt.p1372n2.InterfaceC18331m;

/* JADX INFO: renamed from: com.smartdigimkt.c2.l */
/* JADX INFO: loaded from: classes6.dex */
public final class C17600l implements InterfaceC18331m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewOnClickListenerC17601m f65271a;

    public C17600l(ViewOnClickListenerC17601m viewOnClickListenerC17601m) {
        this.f65271a = viewOnClickListenerC17601m;
    }

    @Override // com.smartdigimkt.p1372n2.InterfaceC18331m
    /* JADX INFO: renamed from: a */
    public final void mo76466a(int i, int i2) {
        switch (i2) {
            case 36:
                break;
            case 37:
                if (this.f65271a.f65273b.f65277r < 2) {
                    return;
                }
                break;
            case 38:
                if (this.f65271a.f65273b.f65277r < 3) {
                    return;
                }
                break;
            default:
                return;
        }
        C17589a c17589a = this.f65271a.f65273b.f65250e;
        if (c17589a != null) {
            c17589a.mo76567a(i, i2);
        }
    }
}
