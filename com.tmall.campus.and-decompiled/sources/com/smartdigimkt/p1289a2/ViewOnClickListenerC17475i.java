package com.smartdigimkt.p1289a2;

import android.animation.ValueAnimator;
import android.view.View;
import com.smartdigimkt.p1372n2.InterfaceC18331m;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: renamed from: com.smartdigimkt.a2.i */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17475i implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ RedPacketPage f65009a;

    public ViewOnClickListenerC17475i(RedPacketPage redPacketPage) {
        this.f65009a = redPacketPage;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        InterfaceC18331m interfaceC18331m = this.f65009a.f69644t;
        if (interfaceC18331m != null) {
            interfaceC18331m.mo76466a(14, 27);
        }
        this.f65009a.stopAnimation();
        RedPacketPage redPacketPage = this.f65009a;
        if (redPacketPage.f69643s == 1) {
            redPacketPage.f69634j.setVisibility(8);
            this.f65009a.f69637m.setVisibility(0);
            RedPacketPage redPacketPage2 = this.f65009a;
            redPacketPage2.f69640p = ValueAnimator.ofInt(0, redPacketPage2.f69642r.size() - 1);
            this.f65009a.f69640p.setDuration(r5.f69642r.size() * 80);
            this.f65009a.f69640p.setRepeatCount(1);
            this.f65009a.f69640p.addUpdateListener(new C17471e(this));
            this.f65009a.f69640p.addListener(new C17474h(this));
            this.f65009a.f69640p.start();
        }
    }
}
