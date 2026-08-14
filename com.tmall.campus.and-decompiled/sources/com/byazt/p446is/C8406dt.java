package com.byazt.p446is;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.ClickSlideUpView;
import com.byazt.p797yu.SlideUpView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 71})
public class C8406dt extends C8405cz<ClickSlideUpView> {
    @Override // com.byazt.p446is.C8405cz
    /* JADX INFO: renamed from: dt */
    public void mo38493dt() {
    }

    public C8406dt(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        super(context, dynamicBaseWidget, c7043mj);
        m38495vf(c7043mj);
    }

    /* JADX INFO: renamed from: vf */
    private void m38495vf(C7043mj c7043mj) {
        this.f37019vf = new ClickSlideUpView(this.f37015a);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C11201y.m54956vf(this.f37015a, c7043mj.m27175sh());
        this.f37019vf.setLayoutParams(layoutParams);
        this.f37019vf.setSlideText(this.f37016dt.m27151jr());
        SlideUpView slideUpView = this.f37019vf;
        if (slideUpView instanceof ClickSlideUpView) {
            ((ClickSlideUpView) slideUpView).setButtonText(this.f37016dt.m27141fo());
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
