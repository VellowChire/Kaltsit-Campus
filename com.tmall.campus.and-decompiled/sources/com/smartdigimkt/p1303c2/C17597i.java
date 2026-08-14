package com.smartdigimkt.p1303c2;

import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.p1396r1.C18707r0;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: renamed from: com.smartdigimkt.c2.i */
/* JADX INFO: loaded from: classes6.dex */
public final class C17597i implements InterfaceC18331m {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17599k f65266a;

    public C17597i(C17599k c17599k) {
        this.f65266a = c17599k;
    }

    @Override // com.smartdigimkt.p1372n2.InterfaceC18331m
    /* JADX INFO: renamed from: a */
    public final void mo76466a(int i, int i2) {
        boolean z;
        C17589a c17589a;
        boolean z2 = true;
        switch (i2) {
            case 27:
                C17599k c17599k = this.f65266a;
                C18016a c18016a = c17599k.f65248c;
                z = c18016a.f66605r.f66856U0 == 2;
                if (!z) {
                    AbstractC18332n.m77343a(c17599k.f65259n, true, c18016a, false);
                }
                z2 = z;
                break;
            case 28:
                if (this.f65266a.f65269q < 2) {
                    z = false;
                    z2 = z;
                } else {
                    z = false;
                }
                break;
            case 29:
                if (this.f65266a.f65269q < 1) {
                    z = false;
                    z2 = z;
                } else {
                    z = false;
                }
                break;
            case 30:
                z = false;
                break;
            case 31:
                if (this.f65266a.f65270r < 1) {
                    z = false;
                    z2 = z;
                } else {
                    z = false;
                }
                break;
            default:
                z = false;
                z2 = z;
                break;
        }
        if (z2 && (c17589a = this.f65266a.f65250e) != null) {
            c17589a.mo76567a(i, i2);
        }
        if (z) {
            RedPacketPage redPacketPage = this.f65266a.f65268p;
            if (redPacketPage != null) {
                AbstractC19107d.m78052a(redPacketPage);
                C18707r0 c18707r0 = this.f65266a.f65253h;
                if (c18707r0 != null) {
                    c18707r0.m77570a(false);
                }
            }
            this.f65266a.f65259n.setVisibility(0);
            this.f65266a.f65259n.setOnClickListener(new ViewOnClickListenerC17596h(this));
        }
    }
}
