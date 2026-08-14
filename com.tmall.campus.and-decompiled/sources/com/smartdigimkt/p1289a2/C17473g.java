package com.smartdigimkt.p1289a2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1409t1.C18955h;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: renamed from: com.smartdigimkt.a2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17473g extends AnimatorListenerAdapter {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17474h f65007a;

    public C17473g(C17474h c17474h) {
        this.f65007a = c17474h;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        RelativeLayout relativeLayout = this.f65007a.f65008a.f65009a.f69625a;
        if (relativeLayout != null) {
            relativeLayout.setVisibility(8);
        }
        RelativeLayout relativeLayout2 = this.f65007a.f65008a.f65009a.f69626b;
        if (relativeLayout2 != null) {
            relativeLayout2.setAlpha(1.0f);
            this.f65007a.f65008a.f65009a.f69626b.setVisibility(0);
        }
        RedPacketPage redPacketPage = this.f65007a.f65008a.f65009a;
        TextView textView = redPacketPage.f69638n;
        if (textView == null) {
            return;
        }
        C18955h c18955h = redPacketPage.f69639o;
        if (c18955h != null) {
            c18955h.stop();
        }
        C18955h c18955h2 = new C18955h(textView);
        redPacketPage.f69639o = c18955h2;
        c18955h2.f70021e = 0.85f;
        c18955h2.start();
    }
}
