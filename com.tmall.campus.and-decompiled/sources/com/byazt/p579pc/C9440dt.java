package com.byazt.p579pc;

import com.byazt.eoy.InterfaceC7667t;
import com.byazt.gmr.C8006y;
import com.byazt.p500lg.C8790w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p753wt.C10552vf;
import com.byazt.uwb.C10277dt;
import com.byazt.wuu.C10556t;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.pc.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START, 71})
public class C9440dt implements InterfaceC7667t {

    /* JADX INFO: renamed from: vf */
    public final C10277dt f42107vf = new C10277dt();

    /* JADX INFO: renamed from: com.byazt.pc.dt$vf */
    public interface vf {
        /* JADX INFO: renamed from: vf */
        void mo45094vf(boolean z);
    }

    @Override // com.byazt.eoy.InterfaceC7667t
    /* JADX INFO: renamed from: vf */
    public boolean mo33290vf(Map<String, Object> map, Map<String, Object> map2, C10552vf c10552vf) {
        C10556t.m51582vf(this.f42107vf, c10552vf.m51531t(), c10552vf.m51525a(), map2);
        if (!m45093vf(map2)) {
            C10556t.m51587vf(map2, C8790w.f39004dt);
            c10552vf.m51527a(map2, null);
            return true;
        }
        m45092vf(map2, c10552vf).mo35721vf(new HashMap());
        return true;
    }

    /* JADX INFO: renamed from: vf */
    private C8006y m45092vf(final Map<String, Object> map, final C10552vf c10552vf) {
        C10277dt c10277dt = this.f42107vf;
        C8006y c8006y = new C8006y(c10277dt, c10277dt.getContext(), this.f42107vf.m50292a(), this.f42107vf.m50297t(), map, c10552vf, this.f42107vf.m50293dt(), true);
        c8006y.m35815vf(new vf() { // from class: com.byazt.pc.dt.1
            @Override // com.byazt.p579pc.C9440dt.vf
            /* JADX INFO: renamed from: vf */
            public void mo45094vf(boolean z) {
                if (z) {
                    C10556t.m51587vf((Map<String, Object>) map, C8790w.f39010t);
                    c10552vf.m51526a(map);
                } else {
                    c10552vf.m51527a(map, null);
                }
            }
        });
        return c8006y;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m45093vf(Map<String, Object> map) {
        return (C10556t.m51574vf(this.f42107vf, map) == null || this.f42107vf.getContext() == null || this.f42107vf.mo28112A_() == null) ? false : true;
    }
}
