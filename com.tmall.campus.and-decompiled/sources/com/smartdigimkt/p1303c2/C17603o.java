package com.smartdigimkt.p1303c2;

import android.content.Context;
import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.smartdigimkt.p1330g2.InterfaceC17953e;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1372n2.AbstractC18332n;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1396r1.C18707r0;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.component.CTAButtonLayout;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.c2.o */
/* JADX INFO: loaded from: classes6.dex */
public final class C17603o extends AbstractC17592d {

    /* JADX INFO: renamed from: p */
    public SecondEndCardView f65275p;

    /* JADX INFO: renamed from: q */
    public C18330l f65276q;

    /* JADX INFO: renamed from: r */
    public int f65277r;

    /* JADX INFO: renamed from: s */
    public boolean f65278s;

    /* JADX INFO: renamed from: t */
    public boolean f65279t;

    /* JADX INFO: renamed from: u */
    public View f65280u;

    public C17603o(Context context, AbstractC18074c abstractC18074c, C18016a c18016a, InterfaceC17953e interfaceC17953e, int i, ViewGroup viewGroup) {
        super(context, abstractC18074c, c18016a, interfaceC17953e, i, viewGroup);
        this.f65277r = 1;
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76570a(RelativeLayout relativeLayout) {
        View view;
        if (!AbstractC19080z.m77992b(this.f65247b, this.f65248c)) {
            m76571a(false);
        }
        this.f65280u = this.f65252g;
        this.f65277r = this.f65248c.f66605r.f66862W0;
        SecondEndCardView secondEndCardView = new SecondEndCardView(this.f65246a);
        this.f65275p = secondEndCardView;
        secondEndCardView.setAdTitle(this.f65247b.f66769c);
        this.f65275p.setAdDesc(this.f65247b.f66771d);
        if (TextUtils.isEmpty(this.f65247b.f66773e)) {
            this.f65275p.setAdIcon(this.f65247b.f66774f);
        } else {
            this.f65275p.setAdIcon(this.f65247b.f66773e);
        }
        if (TextUtils.isEmpty(this.f65247b.f66776h)) {
            SecondEndCardView secondEndCardView2 = this.f65275p;
            Context context = this.f65246a;
            secondEndCardView2.setCTAText(context.getString(AbstractC19080z.m77984a(context, this.f65247b)));
        } else {
            this.f65275p.setCTAText(this.f65247b.f66776h);
        }
        boolean z = this.f65251f != 1;
        this.f65278s = z;
        this.f65275p.addComplianceElements(!z);
        if (!this.f65278s) {
            this.f65275p.setBackgroundColor(Color.parseColor("#CC000000"));
        }
        C18707r0 c18707r0 = this.f65253h;
        View subCloseView = (c18707r0 == null || (view = c18707r0.f68690a.f69049m) == null || !(view instanceof CTAButtonLayout)) ? null : ((CTAButtonLayout) view).getSubCloseView();
        if (subCloseView == null) {
            subCloseView = m76572b();
        }
        if (subCloseView != null) {
            if ((subCloseView instanceof TextView) && TextUtils.isEmpty(this.f65248c.f66605r.f66891g1)) {
                ((TextView) subCloseView).setText(AbstractC19247k.m78322a(this.f65246a, "myoffer_sub_close_default_skip_text", "string"));
            }
            if (subCloseView instanceof ImageView) {
                subCloseView.setBackgroundResource(AbstractC19247k.m78322a(this.f65246a, "myoffer_base_skip_icon", "drawable"));
            }
            subCloseView.setOnClickListener(new ViewOnClickListenerC17601m(this, relativeLayout));
        }
        this.f65279t = false;
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: c */
    public final View mo76574c() {
        return this.f65280u;
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76568a() {
        this.f65279t = true;
    }

    @Override // com.smartdigimkt.p1303c2.AbstractC17592d
    /* JADX INFO: renamed from: a */
    public final void mo76569a(long j) {
        super.mo76569a(j);
        if (this.f65257l >= this.f65258m) {
            AbstractC18332n.m77343a(this.f65259n, true, this.f65248c, false);
            this.f65259n.setOnClickListener(new ViewOnClickListenerC17602n(this));
        }
    }
}
