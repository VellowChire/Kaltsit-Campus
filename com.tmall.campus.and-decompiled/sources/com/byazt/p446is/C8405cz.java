package com.byazt.p446is;

import android.content.Context;
import android.widget.FrameLayout;
import com.byazt.p265ar.C7043mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p758wy.DynamicBaseWidget;
import com.byazt.p797yu.SlideUpView;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.is.cz */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_GET_MASTER_CLOCK_BY_PTS, MediaPlayer.MEDIA_PLAYER_OPTION_PREPARE_CACHE_MS})
public class C8405cz<E extends SlideUpView> implements InterfaceC8415mj<E> {

    /* JADX INFO: renamed from: a */
    public Context f37015a;

    /* JADX INFO: renamed from: dt */
    public C7043mj f37016dt;

    /* JADX INFO: renamed from: i */
    public int f37017i;

    /* JADX INFO: renamed from: t */
    public DynamicBaseWidget f37018t;

    /* JADX INFO: renamed from: vf */
    public SlideUpView f37019vf;

    public C8405cz(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj, int i) {
        this.f37017i = i;
        this.f37015a = context;
        this.f37018t = dynamicBaseWidget;
        this.f37016dt = c7043mj;
        mo38493dt();
    }

    public C8405cz(Context context, DynamicBaseWidget dynamicBaseWidget, C7043mj c7043mj) {
        this(context, dynamicBaseWidget, c7043mj, 0);
    }

    /* JADX INFO: renamed from: dt */
    public void mo38493dt() {
        this.f37019vf = new SlideUpView(this.f37015a, this.f37016dt.m27158m());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) C11201y.m54956vf(this.f37015a, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) C11201y.m54956vf(this.f37015a, 100 - this.f37017i);
        this.f37019vf.setLayoutParams(layoutParams);
        try {
            this.f37019vf.setGuideText(this.f37016dt.m27151jr());
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: vf */
    public void mo38492vf() {
        this.f37019vf.mo53598vf();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: a */
    public void mo38489a() {
        this.f37019vf.mo53597a();
    }

    @Override // com.byazt.p446is.InterfaceC8415mj
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public E mo38491t() {
        return (E) this.f37019vf;
    }
}
