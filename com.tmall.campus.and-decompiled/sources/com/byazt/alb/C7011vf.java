package com.byazt.alb;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.byazt.p270ay.C7057vf;
import com.byazt.p505ln.C8819lg;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p743wj.InterfaceC10458vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.alb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_OFFER_SEND_TIME, 16})
public class C7011vf extends C7057vf {
    public C7011vf(Context context) {
        super(context);
    }

    @Override // com.byazt.p270ay.C7057vf
    /* JADX INFO: renamed from: z */
    public void mo26955z(String str) {
        C8819lg.m41043vf(this.f35222a, str, new InterfaceC10458vf<Bitmap>() { // from class: com.byazt.alb.vf.1
            @Override // com.byazt.p743wj.InterfaceC10458vf
            /* JADX INFO: renamed from: vf, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
            public void mo26956vf(Bitmap bitmap) {
                C7011vf.this.m27546a(new BitmapDrawable(C7011vf.this.f35222a.getResources(), bitmap));
            }
        }, 320);
    }
}
