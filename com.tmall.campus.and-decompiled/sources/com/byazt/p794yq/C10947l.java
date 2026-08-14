package com.byazt.p794yq;

import com.byazt.p312cu.InterfaceC7430i;
import com.byazt.p312cu.InterfaceC7431t;
import com.byazt.p312cu.InterfaceC7433w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p682tq.AbstractC10149vf;
import com.byazt.p720vi.AbstractC10337dt;
import com.byazt.p720vi.C10338i;
import com.byazt.p809zf.C11065a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.io.IOException;

/* JADX INFO: renamed from: com.byazt.yq.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 737, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C10947l implements InterfaceC7433w {

    /* JADX INFO: renamed from: vf */
    public C10338i f50034vf;

    public C10947l(C10338i c10338i) {
        this.f50034vf = c10338i;
    }

    @Override // com.byazt.p312cu.InterfaceC7433w
    /* JADX INFO: renamed from: vf */
    public void mo31343vf(String str) {
        C10338i c10338i = this.f50034vf;
        if (c10338i != null) {
            c10338i.m50510vf(str);
        }
    }

    @Override // com.byazt.p312cu.InterfaceC7433w
    /* JADX INFO: renamed from: vf */
    public void mo31345vf(String str, byte[] bArr) {
        C10338i c10338i = this.f50034vf;
        if (c10338i != null) {
            c10338i.m50521vf(str, bArr);
        }
    }

    @Override // com.byazt.p312cu.InterfaceC7433w
    /* JADX INFO: renamed from: vf */
    public void mo31344vf(String str, String str2) {
        C10338i c10338i = this.f50034vf;
        if (c10338i != null) {
            c10338i.m50504a(str, str2);
        }
    }

    @Override // com.byazt.p312cu.InterfaceC7433w
    /* JADX INFO: renamed from: a */
    public void mo31340a(String str) {
        C10338i c10338i = this.f50034vf;
        if (c10338i != null) {
            c10338i.m50519t(str);
        }
    }

    @Override // com.byazt.p312cu.InterfaceC7433w
    /* JADX INFO: renamed from: vf */
    public InterfaceC7430i mo31341vf() {
        C10338i c10338i = this.f50034vf;
        if (c10338i == null) {
            return null;
        }
        return new C10953z(c10338i.mo50499vf());
    }

    @Override // com.byazt.p312cu.InterfaceC7433w
    /* JADX INFO: renamed from: vf */
    public void mo31342vf(final InterfaceC7431t interfaceC7431t) {
        C10338i c10338i = this.f50034vf;
        if (c10338i != null) {
            c10338i.m50520vf(new AbstractC10149vf() { // from class: com.byazt.yq.l.1
                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28623vf(AbstractC10337dt abstractC10337dt, C11065a c11065a) {
                    if (interfaceC7431t != null) {
                        interfaceC7431t.mo31336vf(new C10951w(abstractC10337dt), new C10948mj(c11065a));
                    }
                }

                @Override // com.byazt.p682tq.AbstractC10149vf
                /* JADX INFO: renamed from: vf */
                public void mo28624vf(AbstractC10337dt abstractC10337dt, IOException iOException) {
                    if (interfaceC7431t != null) {
                        interfaceC7431t.mo31337vf(new C10951w(abstractC10337dt), iOException);
                    }
                }
            });
        }
    }
}
