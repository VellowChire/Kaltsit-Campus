package com.byazt.p371fn;

import com.byazt.p388gh.C7973t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fn.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7853l extends AbstractC7856vf {
    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        byte[] bArrMo41681vf = c7973t.m35593ju().m35648a(c7973t.m35591h()).mo41681vf(c7973t.getRawCacheKey());
        if (bArrMo41681vf == null) {
            if (c7973t.m35590g()) {
                c7973t.m35605vf(new C7852ju());
                return;
            } else {
                c7973t.m35605vf(new C7857w());
                return;
            }
        }
        c7973t.m35605vf(new C7846a(bArrMo41681vf, null));
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "raw_cache";
    }
}
