package com.byazt.p371fn;

import com.byazt.p388gh.C7973t;
import com.byazt.p651sg.C9915vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fn.ju */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 3})
public class C7852ju extends AbstractC7856vf {
    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        String rawCacheKey = c7973t.getRawCacheKey();
        InterfaceC10777a interfaceC10777aM35591h = c7973t.m35591h();
        byte[] bArrM47904vf = C9915vf.m47904vf(c7973t);
        if (bArrM47904vf == null) {
            c7973t.m35605vf(new C7858y(1006, "not image cache", null));
            return;
        }
        c7973t.m35605vf(new C7846a(bArrM47904vf, null));
        if (interfaceC10777aM35591h.isRawMemoryCache()) {
            c7973t.m35593ju().m35648a(interfaceC10777aM35591h).mo41684vf(rawCacheKey, bArrM47904vf);
        }
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "spec_file_cache";
    }
}
