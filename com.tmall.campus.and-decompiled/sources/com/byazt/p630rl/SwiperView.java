package com.byazt.p630rl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.byazt.p661sr.BaseSwiper;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_MAX_CRYPTO_RETRANSMISSION_TIME_MS, 1095})
public class SwiperView extends BaseSwiper<ViewGroup> {
    public SwiperView(Context context) {
        super(context);
    }

    @Override // com.byazt.p661sr.BaseSwiper
    /* JADX INFO: renamed from: z */
    public View mo47135z(int i) {
        return (ViewGroup) this.f44989vf.get(i);
    }

    @Override // com.byazt.p661sr.BaseSwiper, com.byazt.p518me.ViewPager.InterfaceC8914dt
    /* JADX INFO: renamed from: l */
    public void mo41656l(int i) {
        super.mo41656l(i);
    }

    @Override // com.byazt.p661sr.BaseSwiper, com.byazt.p518me.ViewPager.InterfaceC8914dt
    /* JADX INFO: renamed from: ju */
    public void mo41655ju(int i) {
        super.mo41655ju(i);
    }

    @Override // com.byazt.p661sr.BaseSwiper
    /* JADX INFO: renamed from: vf */
    public View mo47134vf(int i, int i2) {
        if (this.f44989vf.isEmpty()) {
            return new View(getContext());
        }
        View viewMo47135z = mo47135z(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (viewMo47135z instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (viewMo47135z.getParent() instanceof ViewGroup) {
            ((ViewGroup) viewMo47135z.getParent()).removeView(viewMo47135z);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        frameLayout.addView(viewMo47135z, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }
}
