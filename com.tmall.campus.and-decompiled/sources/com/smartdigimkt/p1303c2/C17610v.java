package com.smartdigimkt.p1303c2;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.RPSecondEndCardView;
import com.smartdigimkt.sdk.basead.p1406ui.simpleview.SimplePlayer;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: renamed from: com.smartdigimkt.c2.v */
/* JADX INFO: loaded from: classes6.dex */
public final class C17610v extends AbstractC17592d {

    /* JADX INFO: renamed from: p */
    public ViewGroup f65287p;

    /* JADX INFO: renamed from: q */
    public SimplePlayer f65288q;

    /* JADX INFO: renamed from: r */
    public RPSecondEndCardView f65289r;

    /* JADX INFO: renamed from: s */
    public boolean f65290s;

    /* JADX INFO: renamed from: t */
    public int f65291t;

    public C17610v(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC17953e interfaceC17953e, int i, ViewGroup viewGroup) {
        super(context, abstractC18074c, c18016a, interfaceC17953e, i, viewGroup);
        this.f65290s = false;
        this.f65291t = 1;
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76570a(RelativeLayout relativeLayout) {
        String str;
        if (!AbstractC19080z.m77992b(this.f65247b, this.f65248c)) {
            m76571a(false);
        }
        this.f65287p = relativeLayout;
        AbstractC18075d abstractC18075d = this.f65247b.f66791w;
        if (abstractC18075d != null) {
            str = abstractC18075d.f66868Y0;
            this.f65291t = abstractC18075d.f66865X0;
        } else {
            str = "";
        }
        m76573b(this.f65248c.f66605r.f66838O0);
        CountDownView countDownView = this.f65259n;
        Context context = this.f65246a;
        countDownView.setCountDownEndDrawable(AbstractC19107d.m78048a(context, AbstractC19247k.m78322a(context, "myoffer_base_skip_icon", "drawable")));
        SimplePlayer simplePlayer = new SimplePlayer(this.f65246a);
        this.f65288q = simplePlayer;
        relativeLayout.addView(simplePlayer, -1, -1);
        this.f65288q.load(str, true);
        this.f65288q.setSimplePlayerViewListener(new C17605q(this));
        this.f65288q.setOnClickListener(new ViewOnClickListenerC17606r(this));
        RPSecondEndCardView rPSecondEndCardView = new RPSecondEndCardView(this.f65246a);
        this.f65289r = rPSecondEndCardView;
        if (abstractC18075d != null) {
            rPSecondEndCardView.setAdTitle(abstractC18075d.f66873a1);
            this.f65289r.setAdIcon(abstractC18075d.f66870Z0);
            this.f65289r.setAdPoster(abstractC18075d.f66876b1);
            String str2 = abstractC18075d.f66879c1;
            if (!TextUtils.isEmpty(str2)) {
                this.f65289r.setCTAText(str2);
            } else if (this.f65247b.f66783o == 4) {
                this.f65289r.setCTAText(this.f65246a.getResources().getString(AbstractC19247k.m78322a(this.f65246a, "myoffer_rp_second_hint_link4_text", "string")));
            }
        }
        this.f65289r.setBackgroundColor(Color.parseColor("#CC000000"));
        View viewInflate = LayoutInflater.from(this.f65246a).inflate(AbstractC19247k.m78322a(this.f65246a, "myoffer_include_4_element", DinamicConstant.DEFAULT_TEMPLATE_TYPE), (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(12);
        relativeLayout.addView(viewInflate, layoutParams);
        new C18330l(this.f65247b, this.f65248c).m77342a(relativeLayout);
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76569a(long j) {
        super.mo76569a(j);
        if (this.f65257l >= this.f65258m) {
            AbstractC18332n.m77343a(this.f65259n, true, this.f65248c, false);
            this.f65259n.setOnClickListener(new ViewOnClickListenerC17609u(this));
        }
    }
}
