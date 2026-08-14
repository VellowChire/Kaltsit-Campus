package com.byazt.p446is;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.ClickSlideUpView;
import com.byazt.p797yu.ClickSlideUpView2;
import com.byazt.p797yu.SlideUpView;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 73})
public class C8410i extends C8405cz<ClickSlideUpView> {
    @Override // com.byazt.p446is.C8405cz
    /* JADX INFO: renamed from: dt */
    public void mo38493dt() {
    }

    public C8410i(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        super(context, dynamicBaseWidget, c7043mj);
        m38504vf(c7043mj);
    }

    /* JADX INFO: renamed from: vf */
    private void m38504vf(C7043mj c7043mj) {
        this.f37019vf = new ClickSlideUpView2(this.f37015a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.f37019vf.setLayoutParams(layoutParams);
        SlideUpView slideUpView = this.f37019vf;
        if (slideUpView instanceof ClickSlideUpView2) {
            ((ClickSlideUpView2) slideUpView).setButtonText(this.f37016dt.m27151jr());
        }
    }

    @Override // com.byazt.p446is.C8405cz, com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        this.f37019vf.mo53598vf();
    }

    @Override // com.byazt.p446is.C8405cz, com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        this.f37019vf.mo53597a();
    }
}
