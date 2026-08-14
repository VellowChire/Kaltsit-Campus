package com.byazt.p579pc;

import com.byazt.eoy.InterfaceC7667t;
import com.byazt.gmr.C8002mj;
import com.byazt.gmr.C8003t;
import com.byazt.p500lg.C8787i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.uwb.C10284w;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.pc.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 73})
public class C9441i implements InterfaceC7667t {

    /* JADX INFO: renamed from: vf */
    public final C10284w f42111vf = new C10284w();

    /* JADX INFO: renamed from: com.byazt.pc.i$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo45096vf(boolean z);
    }

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        C10556t.m51582vf(this.f42111vf, c10552vf.m51531t(), c10552vf.m51525a(), map2);
        C8002mj c8002mj = new C8002mj(this.f42111vf.mo28284lg(), this.f42111vf.getContext(), this.f42111vf, map2);
        c8002mj.m35738vf(this.f42111vf.m50314g());
        m45095vf(c8002mj, map2, c10552vf).mo35721vf(map2);
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private C8003t m45095vf(C8002mj c8002mj, final Map<String, Object> map, final C10552vf c10552vf) {
        C10284w c10284w = this.f42111vf;
        C8003t c8003t = new C8003t(c8002mj, c10284w, c10284w.m50314g(), this.f42111vf.mo28227h(), this.f42111vf.getContext(), map, true);
        c8003t.m35759a(this.f42111vf.m50321z());
        c8003t.m35767vf(this.f42111vf.m50313fo());
        c8003t.m35764vf(this.f42111vf.m50316l());
        c8003t.m35766vf(this.f42111vf.m50318qa());
        c8003t.m35760t(this.f42111vf.m50317mj());
        c8003t.m35765vf(new vf() { // from class: com.byazt.pc.i.1
            @Override // com.byazt.p579pc.C9441i.vf
            /* JADX INFO: renamed from: vf */
            public void mo45096vf(boolean z) {
                if (z) {
                    C10556t.m51587vf((Map<String, Object>) map, C8787i.f38997t);
                    c10552vf.m51526a(map);
                } else {
                    c10552vf.m51527a(map, null);
                }
            }
        });
        return c8003t;
    }
}
