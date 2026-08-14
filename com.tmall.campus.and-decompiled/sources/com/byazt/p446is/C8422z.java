package com.byazt.p446is;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.HandLongPressView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.z */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public class C8422z implements InterfaceC8415mj {

    /* JADX INFO: renamed from: vf */
    public HandLongPressView f37054vf;

    public C8422z(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        this.f37054vf = new HandLongPressView(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) C11201y.m54956vf(context, 180.0f), (int) C11201y.m54956vf(context, 180.0f));
        layoutParams.gravity = 17;
        this.f37054vf.setLayoutParams(layoutParams);
        this.f37054vf.setGuideText(c7043mj.m27151jr());
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        this.f37054vf.m53642vf();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        this.f37054vf.m53641a();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: t */
    public ViewGroup mo38491t() {
        return this.f37054vf;
    }
}
