package com.byazt.p446is;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.PressButtonInteractView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C8413l implements InterfaceC8415mj {

    /* JADX INFO: renamed from: vf */
    public PressButtonInteractView f37034vf;

    public C8413l(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        this.f37034vf = new PressButtonInteractView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicBaseWidget.getDynamicHeight(), dynamicBaseWidget.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.f37034vf.setLayoutParams(layoutParams);
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        this.f37034vf.m53666vf();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        this.f37034vf.m53665a();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: dt, reason: merged with bridge method [inline-methods] */
    public PressButtonInteractView mo38491t() {
        return this.f37034vf;
    }
}
