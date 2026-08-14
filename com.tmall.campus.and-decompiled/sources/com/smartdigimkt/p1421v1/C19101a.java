package com.smartdigimkt.p1421v1;

import android.animation.Animator;
import android.os.Handler;
import com.smartdigimkt.p1415u1.AbstractC19007g;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.redpacket.RedPacketAnimatorView;

/* JADX INFO: renamed from: com.smartdigimkt.v1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C19101a extends AbstractC19007g {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RedPacketAnimatorView f70370a;

    public C19101a(RedPacketAnimatorView redPacketAnimatorView) {
        this.f70370a = redPacketAnimatorView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Handler handler = this.f70370a.f69557g;
        if (handler != null) {
            handler.removeMessages(100);
            this.f70370a.f69557g.sendEmptyMessageDelayed(100, 500L);
        }
    }
}
