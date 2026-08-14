package com.meishu.sdk.meishu_ad.reward;

import android.media.MediaPlayer;
import com.meishu.sdk.C15841R;
import com.meishu.sdk.core.safe.C16032h;
import com.meishu.sdk.meishu_ad.nativ.InterfaceC16232e;

/* JADX INFO: renamed from: com.meishu.sdk.meishu_ad.reward.g */
/* JADX INFO: compiled from: FullScreenMediaView.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16256g extends C16032h {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ FullScreenMediaView f60777a;

    public C16256g(FullScreenMediaView fullScreenMediaView) {
        this.f60777a = fullScreenMediaView;
    }

    @Override // com.meishu.sdk.core.safe.C16032h
    /* JADX INFO: renamed from: a */
    public void mo71783a(MediaPlayer mediaPlayer) {
        this.f60777a.f60757d = mediaPlayer;
        mediaPlayer.setVideoScalingMode(1);
        this.f60777a.f60767n = true;
        FullScreenMediaView fullScreenMediaView = this.f60777a;
        if (fullScreenMediaView.f60769p) {
            fullScreenMediaView.m72119e();
        } else {
            fullScreenMediaView.f60755b.m71670b(C15841R.id.ms_controlbar_video_play_button).m71672d(0);
            fullScreenMediaView.f60755b.m71670b(C15841R.id.ms_center_play_button).m71672d(0);
            fullScreenMediaView.f60755b.m71670b(C15841R.id.ms_controlbar_video_pause_button).m71672d(8);
            fullScreenMediaView.f60756c.m72108a(0);
            fullScreenMediaView.f60756c.setmTotalTime(fullScreenMediaView.f60757d.getDuration());
            if (fullScreenMediaView.f60768o.hasMessages(1)) {
                fullScreenMediaView.f60768o.removeMessages(1);
            }
        }
        this.f60777a.f60756c.setVisibility(0);
        this.f60777a.f60769p = false;
        InterfaceC16232e interfaceC16232e = this.f60777a.f60760g;
        if (interfaceC16232e != null) {
            interfaceC16232e.onVideoLoaded();
        }
    }
}
