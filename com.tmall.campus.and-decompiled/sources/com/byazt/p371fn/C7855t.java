package com.byazt.p371fn;

import android.text.TextUtils;
import com.byazt.p388gh.C7973t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p772xn.InterfaceC10789jq;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fn.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_COLOR_SPACE, 15})
public class C7855t extends AbstractC7856vf {
    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public void mo34653vf(C7973t c7973t) {
        if (TextUtils.isEmpty(c7973t.getMemoryCacheKey())) {
            InterfaceC10789jq interfaceC10789jqM35651i = c7973t.m35593ju().m35651i();
            c7973t.m35586a(interfaceC10789jqM35651i.mo44234vf(c7973t));
            c7973t.m35603vf(interfaceC10789jqM35651i.mo44233a(c7973t));
        }
        c7973t.m35605vf(new C7854mj());
    }

    @Override // com.byazt.p371fn.InterfaceC7849g
    /* JADX INFO: renamed from: vf */
    public String mo34652vf() {
        return "generate_key";
    }
}
