package com.byazt.p737wd;

import android.view.MotionEvent;
import android.view.View;
import com.byazt.p395gq.C8046dt;
import com.byazt.p446is.InterfaceC8421y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p823zt.C11201y;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;

/* JADX INFO: renamed from: com.byazt.wd.y */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 849, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME})
public class ViewOnTouchListenerC10417y implements View.OnTouchListener {

    /* JADX INFO: renamed from: a */
    public final boolean f47398a;

    /* JADX INFO: renamed from: dt */
    public float f47399dt;

    /* JADX INFO: renamed from: i */
    public float f47400i;

    /* JADX INFO: renamed from: mj */
    public float f47401mj;

    /* JADX INFO: renamed from: t */
    public final int f47402t = 10;

    /* JADX INFO: renamed from: vf */
    public final InterfaceC8421y f47403vf;

    /* JADX INFO: renamed from: w */
    public float f47404w;

    public ViewOnTouchListenerC10417y(InterfaceC8421y interfaceC8421y, boolean z) {
        this.f47403vf = interfaceC8421y;
        this.f47398a = z;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        InterfaceC8421y interfaceC8421y;
        InterfaceC8421y interfaceC8421y2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f47399dt = motionEvent.getX();
            this.f47400i = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.f47400i);
        } else if (action == 1) {
            this.f47404w = motionEvent.getX();
            this.f47401mj = motionEvent.getY();
            new StringBuilder(", mEndY: ").append(this.f47401mj);
            if (!this.f47398a && (interfaceC8421y2 = this.f47403vf) != null) {
                interfaceC8421y2.mo38487vf();
            } else {
                float f = this.f47404w - this.f47399dt;
                float f2 = this.f47401mj - this.f47400i;
                if (C11201y.m54951a(C8046dt.getContext(), Math.abs((float) Math.sqrt((f * f) + (f2 * f2)))) > 10.0f && (interfaceC8421y = this.f47403vf) != null) {
                    interfaceC8421y.mo38487vf();
                }
            }
        }
        return true;
    }
}
