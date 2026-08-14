package com.smartdigimkt.p1303c2;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1396r1.C18707r0;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RPSecondEndCardView;
import com.smartdigimkt.sdk.basead.p1406ui.simpleview.SimplePlayer;

/* JADX INFO: renamed from: com.smartdigimkt.c2.u */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17609u implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C17610v f65286a;

    public ViewOnClickListenerC17609u(C17610v c17610v) {
        this.f65286a = c17610v;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        C17610v c17610v = this.f65286a;
        CountDownView countDownView = c17610v.f65259n;
        Context context = c17610v.f65246a;
        countDownView.setCountDownEndDrawable(AbstractC19107d.m78048a(context, AbstractC19247k.m78322a(context, "myoffer_base_close_icon", "drawable")));
        this.f65286a.f65259n.setOnClickListener(new ViewOnClickListenerC17607s(this));
        SimplePlayer simplePlayer = this.f65286a.f65288q;
        if (simplePlayer != null) {
            simplePlayer.stopVideo();
        }
        C18707r0 c18707r0 = this.f65286a.f65253h;
        if (c18707r0 != null) {
            c18707r0.m77570a(true);
        }
        RPSecondEndCardView rPSecondEndCardView = this.f65286a.f65289r;
        if (rPSecondEndCardView != null && rPSecondEndCardView.getParent() == null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            C17610v c17610v2 = this.f65286a;
            c17610v2.f65287p.addView(c17610v2.f65289r, 1, layoutParams);
            this.f65286a.f65289r.setSecondECClickListener(new C17608t(this));
        }
        C17610v c17610v3 = this.f65286a;
        AbstractC18332n.m77343a(c17610v3.f65259n, true, c17610v3.f65248c, false);
        this.f65286a.m76571a(true);
    }
}
