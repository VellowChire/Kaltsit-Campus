package com.byazt.p371fn;

import com.byazt.p388gh.C7973t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10777a;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fn.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 71})
public class C7847dt extends AbstractC7856vf {
    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        InterfaceC10777a interfaceC10777aM35591h = c7973t.m35591h();
        if (c7973t.m35590g()) {
            if (interfaceC10777aM35591h.isMemoryCache()) {
                c7973t.m35605vf(new C7848fo());
                return;
            } else if (interfaceC10777aM35591h.isRawMemoryCache()) {
                c7973t.m35605vf(new C7853l());
                return;
            } else {
                c7973t.m35605vf(new C7852ju());
                return;
            }
        }
        if (interfaceC10777aM35591h != null) {
            if (interfaceC10777aM35591h.isMemoryCache()) {
                c7973t.m35605vf(new C7848fo());
                return;
            } else if (interfaceC10777aM35591h.isDiskCache()) {
                c7973t.m35605vf(new C7857w());
                return;
            }
        }
        c7973t.m35605vf(new C7859z());
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "cache_policy";
    }
}
