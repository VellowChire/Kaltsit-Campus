package com.byazt.p446is;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7040fo;
import com.byazt.p265ar.C7043mj;
import com.byazt.p395gq.C8046dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.ClickSlideUpShakeView;
import com.byazt.p797yu.ShakeAnimationView;
import com.byazt.p797yu.ShakeClickView;
import com.byazt.p797yu.SlideUpView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.w */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, 80})
public class C8420w extends C8405cz<ClickSlideUpShakeView> implements InterfaceC8414lg {
    @Override // com.byazt.p446is.C8405cz
    /* JADX INFO: renamed from: dt */
    public void mo38493dt() {
    }

    public C8420w(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj, C7040fo c7040fo, boolean z, int i) {
        super(context, dynamicBaseWidget, c7043mj);
        this.f37015a = context;
        this.f37016dt = c7043mj;
        this.f37018t = dynamicBaseWidget;
        m38515vf(c7040fo, c7043mj, z, i);
    }

    /* JADX INFO: renamed from: vf */
    private void m38515vf(C7040fo c7040fo, C7043mj c7043mj, boolean z, int i) {
        int iM27175sh;
        this.f37019vf = new ClickSlideUpShakeView(this.f37015a, c7040fo, z, i);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) C11201y.m54956vf(this.f37015a, 300.0f));
        layoutParams.gravity = 81;
        Context context = this.f37015a;
        if (c7043mj.m27175sh() > 0) {
            iM27175sh = c7043mj.m27175sh();
        } else {
            iM27175sh = C8046dt.m36050vf() ? 0 : 120;
        }
        layoutParams.bottomMargin = (int) C11201y.m54956vf(context, iM27175sh);
        this.f37019vf.setLayoutParams(layoutParams);
        this.f37019vf.setClipChildren(false);
        this.f37019vf.setSlideText(this.f37016dt.m27151jr());
        SlideUpView slideUpView = this.f37019vf;
        if (slideUpView instanceof ClickSlideUpShakeView) {
            ((ClickSlideUpShakeView) slideUpView).setShakeText(this.f37016dt.m27165o());
            final ShakeClickView shakeView = ((ClickSlideUpShakeView) this.f37019vf).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new ShakeAnimationView.InterfaceC10986vf() { // from class: com.byazt.is.w.1
                    @Override // com.byazt.p797yu.ShakeAnimationView.InterfaceC10986vf
                    /* JADX INFO: renamed from: vf */
                    public void mo38503vf(boolean z2) {
                        if (C8420w.this.f37018t.getDynamicClickListener() != null) {
                            C8420w.this.f37018t.getDynamicClickListener().mo39737vf(z2, C8420w.this);
                        }
                        shakeView.performClick();
                    }
                });
                shakeView.setOnClickListener((View.OnClickListener) this.f37018t.getDynamicClickListener());
            }
        }
    }

    @Override // com.byazt.p446is.InterfaceC8414lg
    /* JADX INFO: renamed from: i */
    public void mo38502i() {
        if (this.f37019vf.getParent() != null) {
            ((ViewGroup) this.f37019vf.getParent()).setVisibility(8);
        }
    }
}
