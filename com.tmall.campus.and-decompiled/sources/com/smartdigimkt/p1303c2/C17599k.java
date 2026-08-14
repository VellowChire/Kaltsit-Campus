package com.smartdigimkt.p1303c2;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.C18073b;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1396r1.C18707r0;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RedPacketPage;

/* JADX INFO: renamed from: com.smartdigimkt.c2.k */
/* JADX INFO: loaded from: classes6.dex */
public final class C17599k extends AbstractC17592d {

    /* JADX INFO: renamed from: p */
    public RedPacketPage f65268p;

    /* JADX INFO: renamed from: q */
    public int f65269q;

    /* JADX INFO: renamed from: r */
    public int f65270r;

    public C17599k(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC17953e interfaceC17953e, int i, ViewGroup viewGroup) {
        super(context, abstractC18074c, c18016a, interfaceC17953e, i, viewGroup);
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76570a(RelativeLayout relativeLayout) {
        if (!AbstractC19080z.m77992b(this.f65247b, this.f65248c)) {
            m76571a(false);
        }
        int i = this.f65248c.f66605r.f66859V0;
        this.f65269q = i / 10;
        this.f65270r = i % 10;
        this.f65268p = new RedPacketPage(this.f65246a);
        new C18330l(this.f65247b, this.f65248c).m77342a(this.f65268p);
        this.f65268p.setOpenIconClickClickAction(this.f65248c.f66605r.f66856U0);
        this.f65268p.setRedPacketClickListener(new C17597i(this));
        AbstractC18074c abstractC18074c = this.f65247b;
        if (abstractC18074c != null) {
            String str = abstractC18074c.f66769c;
            if ((abstractC18074c instanceof C18073b) && !TextUtils.isEmpty(((C18073b) abstractC18074c).f67005j0)) {
                str = ((C18073b) this.f65247b).f67005j0;
            }
            this.f65268p.setAdTitle(!TextUtils.isEmpty(str) ? !TextUtils.isEmpty(this.f65248c.f66605r.f66844Q0) ? this.f65248c.f66605r.f66844Q0.replace("{__sender__}", "") : this.f65246a.getResources().getString(AbstractC19247k.m78322a(this.f65246a, "myoffer_red_packet_title_text", "string"), str) : "");
            this.f65268p.setAdBless(this.f65248c.f66605r.f66847R0);
            if (TextUtils.isEmpty(this.f65247b.f66773e)) {
                this.f65268p.setAdIconUrl(this.f65247b.f66774f);
            } else {
                this.f65268p.setAdIconUrl(this.f65247b.f66773e);
            }
            this.f65268p.setAdNotice(this.f65248c.f66605r.f66853T0, this.f65247b.f66783o);
            RedPacketPage redPacketPage = this.f65268p;
            this.f65248c.f66605r.getClass();
            redPacketPage.setCTAText("");
        }
        relativeLayout.addView(this.f65268p, -1, -1);
        m76573b(this.f65248c.f66605r.f66838O0);
        CountDownView countDownView = this.f65259n;
        if (countDownView != null) {
            AbstractC18332n.m77343a(countDownView, false, this.f65248c, false);
        }
        C18707r0 c18707r0 = this.f65253h;
        if (c18707r0 != null) {
            c18707r0.m77570a(true);
        }
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: d */
    public final void mo76575d() {
        C18707r0 c18707r0 = this.f65253h;
        if (c18707r0 != null) {
            Context context = c18707r0.f68690a.getContext();
            if (!(context instanceof Activity) || context.getResources().getConfiguration().orientation == 1) {
                return;
            }
            ((Activity) context).setRequestedOrientation(1);
            BaseScreenATView baseScreenATView = c18707r0.f68690a;
            int i = baseScreenATView.f69086E;
            int i2 = baseScreenATView.f69087F;
            if (i > i2) {
                int i3 = i + i2;
                int i4 = i3 - i2;
                baseScreenATView.f69087F = i4;
                baseScreenATView.f69086E = i3 - i4;
            }
        }
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76569a(long j) {
        super.mo76569a(j);
        if (this.f65257l >= this.f65258m) {
            this.f65259n.setOnClickListener(new ViewOnClickListenerC17598j(this));
        }
    }
}
