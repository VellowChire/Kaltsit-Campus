package com.smartdigimkt.p1433x1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.smartdigimkt.sdk.basead.p1406ui.WrapRoundImageView;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.viewpager.VpMainImgAnimatorView;

/* JADX INFO: renamed from: com.smartdigimkt.x1.a */
/* JADX INFO: loaded from: classes6.dex */
public final class HandlerC19192a extends Handler {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ VpMainImgAnimatorView f70767a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC19192a(VpMainImgAnimatorView vpMainImgAnimatorView, Looper looper) {
        super(looper);
        this.f70767a = vpMainImgAnimatorView;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        VpMainImgAnimatorView vpMainImgAnimatorView;
        WrapRoundImageView wrapRoundImageView;
        if (message.what != 100 || (wrapRoundImageView = (vpMainImgAnimatorView = this.f70767a).f69607a) == null || vpMainImgAnimatorView.f69608b == null) {
            return;
        }
        if (vpMainImgAnimatorView.f69611e == 0) {
            wrapRoundImageView.post(new RunnableC19193b(vpMainImgAnimatorView));
        } else {
            vpMainImgAnimatorView.m77816a();
        }
    }
}
