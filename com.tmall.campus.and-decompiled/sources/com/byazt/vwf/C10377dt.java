package com.byazt.vwf;

import com.byazt.p423hv.C8168a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p765xf.InterfaceC10697fo;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.vwf.dt */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, 71})
public class C10377dt implements InterfaceC10697fo {

    /* JADX INFO: renamed from: vf */
    public final C8168a f47117vf;

    public C10377dt(C8168a c8168a) {
        this.f47117vf = c8168a;
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public List<String> getCustomAppList() {
        return this.f47117vf.m36992vf();
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public List<String> getCustomDevImeis() {
        return this.f47117vf.m36988a();
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public boolean isCanUseOaid() {
        return this.f47117vf.m36991t();
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public boolean isLimitPersonalAds() {
        return this.f47117vf.m36989dt();
    }

    @Override // com.byazt.p765xf.InterfaceC10697fo
    public boolean isProgrammaticRecommend() {
        return this.f47117vf.m36990i();
    }
}
