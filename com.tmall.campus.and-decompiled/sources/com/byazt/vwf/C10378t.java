package com.byazt.vwf;

import com.byazt.p423hv.C8169t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p765xf.InterfaceC10700mj;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.vwf.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_DECODER_START_TIME, 15})
public class C10378t implements InterfaceC10700mj {

    /* JADX INFO: renamed from: vf */
    public final C8169t f47118vf;

    public C10378t(C8169t c8169t) {
        this.f47118vf = c8169t;
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getUserId() {
        return this.f47118vf.m36993a();
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getChannel() {
        return this.f47118vf.m36997t();
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getSubChannel() {
        return this.f47118vf.m36994dt();
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public int getAge() {
        return this.f47118vf.m36995i();
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getGender() {
        return this.f47118vf.m36999w();
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public String getUserValueGroup() {
        return this.f47118vf.m36996mj();
    }

    @Override // com.byazt.p765xf.InterfaceC10700mj
    public Map<String, String> getCustomInfos() {
        return this.f47118vf.m36998vf();
    }
}
