package com.byazt.bhf;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p271az.C7088k;
import com.byazt.p575oy.C9390c;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p817zn.C11112ab;
import com.byazt.sto.C10012vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_SAVED_HOST_TIME, 1155})
public class SplashClickBar extends FrameLayout {

    /* JADX INFO: renamed from: a */
    public int f30048a;

    /* JADX INFO: renamed from: dt */
    public int f30049dt;

    /* JADX INFO: renamed from: g */
    public SplashClickBarBtn f30050g;

    /* JADX INFO: renamed from: i */
    public int f30051i;

    /* JADX INFO: renamed from: mj */
    public boolean f30052mj;

    /* JADX INFO: renamed from: t */
    public int f30053t;

    /* JADX INFO: renamed from: vf */
    public int f30054vf;

    /* JADX INFO: renamed from: w */
    public String f30055w;

    /* JADX INFO: renamed from: y */
    public int f30056y;

    public SplashClickBar(Context context, C7088k c7088k) {
        super(context);
        m29530vf(context, c7088k);
    }

    /* JADX INFO: renamed from: vf */
    public void m29530vf(Context context, C7088k c7088k) {
        setClipChildren(false);
        SplashClickBarBtn splashClickBarBtn = new SplashClickBarBtn(getContext(), c7088k);
        this.f30050g = splashClickBarBtn;
        addView(splashClickBarBtn);
        this.f30050g.setClipChildren(false);
    }

    /* JADX INFO: renamed from: vf */
    public void m29531vf(C7088k c7088k) {
        this.f30054vf = c7088k.m28128ac();
        this.f30048a = c7088k.m28141bt();
        this.f30053t = c7088k.m28419ut();
        this.f30049dt = c7088k.m28138bm();
        this.f30051i = c7088k.m28417uj();
        this.f30055w = c7088k.m28398tb();
        this.f30056y = c7088k.m28247il();
        this.f30052mj = c7088k.m28374rx();
        SplashClickBarBtn splashClickBarBtn = this.f30050g;
        if (splashClickBarBtn != null) {
            splashClickBarBtn.setShakeValue(c7088k.m28193fb());
            this.f30050g.setDeepShakeValue(c7088k.m28147cf());
            this.f30050g.setWriggleValue(c7088k.m28207fx());
            this.f30050g.setTwistConfig(c7088k.m28508xn());
            this.f30050g.setShakeInteractConf(c7088k.m28130am());
            this.f30050g.setTwistInteractConf(c7088k.m28250iu());
            this.f30050g.setCalculationTwistMethod(c7088k.m28338pb());
            this.f30050g.setCalculationMethod(c7088k.m28137bh());
        }
        this.f30050g.m29566vf(c7088k.m28373rp());
        if (this.f30051i == 1 && this.f30052mj) {
            setVisibility(8);
        } else {
            setVisibility(0);
        }
    }

    public void setBtnLayout(boolean z) {
        int i;
        int iM54256t;
        int i2 = this.f30048a + 150;
        if (this.f30054vf <= i2 && this.f30056y != 4) {
            this.f30054vf = i2;
        }
        if (z) {
            i = this.f30053t;
        } else {
            i = this.f30049dt;
        }
        if (i < 0) {
            i = 0;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f30050g.getLayoutParams();
        if (layoutParams == null) {
            return;
        }
        int i3 = this.f30056y;
        if (i3 != 4) {
            if (i3 == 5) {
                layoutParams.height = -50;
                layoutParams.width = -50;
                iM54256t = C11112ab.m54256t(getContext(), 10.0f);
            } else if (i3 == 7) {
                layoutParams.height = -50;
                layoutParams.width = -50;
                iM54256t = C11112ab.m54256t(getContext(), 20.0f);
            } else {
                layoutParams.height = C11112ab.m54256t(C9390c.getContext(), this.f30048a);
                layoutParams.width = C11112ab.m54256t(C9390c.getContext(), this.f30054vf);
            }
            i += iM54256t;
        } else {
            layoutParams.height = -50;
            layoutParams.width = -50;
        }
        layoutParams.bottomMargin = C11112ab.m54256t(C9390c.getContext(), i);
        layoutParams.gravity = 81;
        this.f30050g.setLayoutParams(layoutParams);
    }

    /* JADX INFO: renamed from: vf */
    public void m29532vf(C10012vf c10012vf) {
        this.f30050g.m29567vf(c10012vf);
    }
}
