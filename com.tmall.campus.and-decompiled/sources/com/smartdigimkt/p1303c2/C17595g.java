package com.smartdigimkt.p1303c2;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1396r1.C18707r0;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;
import com.smartdigimkt.sdk.basead.p1406ui.GuideToClickView;
import com.smartdigimkt.sdk.basead.p1406ui.simpleview.SimpleCircleView;

/* JADX INFO: renamed from: com.smartdigimkt.c2.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C17595g extends AbstractC17592d {

    /* JADX INFO: renamed from: p */
    public GuideToClickView f65263p;

    /* JADX INFO: renamed from: q */
    public SimpleCircleView f65264q;

    public C17595g(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC17953e interfaceC17953e, int i, ViewGroup viewGroup) {
        super(context, abstractC18074c, c18016a, interfaceC17953e, i, viewGroup);
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76568a() {
        GuideToClickView guideToClickView = this.f65263p;
        if (guideToClickView != null) {
            AbstractC19107d.m78052a(guideToClickView);
        }
        SimpleCircleView simpleCircleView = this.f65264q;
        if (simpleCircleView != null) {
            AbstractC19107d.m78052a(simpleCircleView);
        }
        this.f65255j = false;
        this.f65256k = null;
        CountDownView countDownView = this.f65259n;
        if (countDownView != null) {
            countDownView.refresh(this.f65258m);
            this.f65259n.setOnClickListener(new ViewOnClickListenerC17594f(this));
        }
        C18707r0 c18707r0 = this.f65253h;
        if (c18707r0 != null) {
            c18707r0.m77570a(false);
        }
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76570a(RelativeLayout relativeLayout) {
        if (!AbstractC19080z.m77992b(this.f65247b, this.f65248c)) {
            m76571a(false);
        }
        this.f65264q = new SimpleCircleView(this.f65246a);
        GuideToClickView guideToClickView = new GuideToClickView(this.f65246a);
        this.f65263p = guideToClickView;
        guideToClickView.hideBackground();
        relativeLayout.addView(this.f65264q, -1, -1);
        relativeLayout.addView(this.f65263p, -1, -1);
        m76573b(this.f65248c.f66605r.f66838O0);
        this.f65263p.setOnClickListener(new ViewOnClickListenerC17593e(this));
        C18707r0 c18707r0 = this.f65253h;
        if (c18707r0 != null) {
            c18707r0.m77570a(true);
        }
    }
}
