package com.byazt.p744wk;

import com.byazt.cxp.C7462i;
import com.byazt.p271az.C7058a;
import com.byazt.p271az.C7118vf;
import com.byazt.p278bf.C7176vf;
import com.byazt.p399gv.C8075y;
import com.byazt.p575oy.InterfaceC9408p;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.wk.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SIDX_AUDIO_WINDOW_SIZE, 16})
public class C10465vf implements InterfaceC9408p.a {

    /* JADX INFO: renamed from: a */
    public int f47633a;

    /* JADX INFO: renamed from: vf */
    public InterfaceC9408p.a f47634vf;

    public C10465vf(InterfaceC9408p.a aVar) {
        this.f47634vf = aVar;
    }

    /* JADX INFO: renamed from: vf */
    public void m51069vf(int i) {
        this.f47633a = i;
    }

    @Override // com.byazt.p575oy.InterfaceC9408p.a
    /* JADX INFO: renamed from: vf */
    public void mo38803vf(int i, String str, C7058a c7058a) {
        InterfaceC9408p.a aVar = this.f47634vf;
        if (aVar != null) {
            aVar.mo38803vf(i, str, c7058a);
        }
    }

    @Override // com.byazt.p575oy.InterfaceC9408p.a
    /* JADX INFO: renamed from: vf */
    public void mo38804vf(final C7118vf c7118vf, final C7058a c7058a) {
        C7176vf.m29412vf(c7118vf);
        int i = this.f47633a;
        boolean z = i == 3 || i == 4;
        if (!z || (C7462i.m31753vf().m31767l() & 1) != 1) {
            if (this.f47634vf != null) {
                Runnable runnable = new Runnable() { // from class: com.byazt.wk.vf.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C10465vf.this.f47634vf.mo38804vf(c7118vf, c7058a);
                    }
                };
                if (z) {
                    C8075y.m36205vf(runnable);
                    return;
                } else {
                    C8075y.m36203t(runnable);
                    return;
                }
            }
            return;
        }
        InterfaceC9408p.a aVar = this.f47634vf;
        if (aVar != null) {
            aVar.mo38804vf(c7118vf, c7058a);
        }
    }
}
