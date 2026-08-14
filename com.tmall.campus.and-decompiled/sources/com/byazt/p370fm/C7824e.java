package com.byazt.p370fm;

import android.content.Context;
import com.byazt.p271az.C7088k;
import com.byazt.p364fe.C7762a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.fm.e */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 29, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_INIT_MTU})
public class C7824e extends C7836pw {
    public C7824e(Context context, C7088k c7088k, C7762a c7762a, int i) {
        super(context, c7088k, c7762a, i);
    }

    @Override // com.byazt.p370fm.C7836pw, com.byazt.p370fm.C7835p
    public void initExpressView(Context context, C7088k c7088k, C7762a c7762a) {
        this.f33559dt = "draw_ad";
        NativeExpressDrawVideoView nativeExpressDrawVideoView = new NativeExpressDrawVideoView(context, c7088k, c7762a, "draw_ad");
        ((C7835p) this).f33576vf = nativeExpressDrawVideoView;
        m34592vf(nativeExpressDrawVideoView, this.f33573t);
    }

    @Override // com.byazt.p370fm.AbstractC7819a, com.byazt.p649se.AbstractC9899h
    public void setCanInterruptVideoPlay(boolean z) {
        NativeExpressView nativeExpressView = ((C7835p) this).f33576vf;
        if (nativeExpressView != null) {
            ((NativeExpressVideoView) nativeExpressView).setCanInterruptVideoPlay(z);
        }
    }
}
