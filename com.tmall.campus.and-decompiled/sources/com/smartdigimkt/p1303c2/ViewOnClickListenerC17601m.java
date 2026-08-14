package com.smartdigimkt.p1303c2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1372n2.C18330l;
import com.smartdigimkt.p1396r1.C18707r0;
import com.smartdigimkt.p1423v3.AbstractC19107d;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.CountDownView;
import com.smartdigimkt.sdk.basead.p1406ui.component.emdcardimprove.SecondEndCardView;

/* JADX INFO: renamed from: com.smartdigimkt.c2.m */
/* JADX INFO: loaded from: classes6.dex */
public final class ViewOnClickListenerC17601m implements View.OnClickListener {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ViewGroup f65272a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ C17603o f65273b;

    public ViewOnClickListenerC17601m(C17603o c17603o, RelativeLayout relativeLayout) {
        this.f65273b = c17603o;
        this.f65272a = relativeLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        CountDownView countDownView;
        C18707r0 c18707r0 = this.f65273b.f65253h;
        if (c18707r0 != null) {
            c18707r0.m77570a(true);
        }
        SecondEndCardView secondEndCardView = this.f65273b.f65275p;
        if (secondEndCardView != null && secondEndCardView.getParent() == null) {
            C17603o c17603o = this.f65273b;
            if (c17603o.f65278s) {
                ViewGroup viewGroup = c17603o.f65252g;
                if (viewGroup != null) {
                    viewGroup.setVisibility(4);
                    if (this.f65273b.f65252g.getParent() instanceof ViewGroup) {
                        ((ViewGroup) this.f65273b.f65252g.getParent()).addView(this.f65273b.f65275p, -1, -1);
                    }
                }
            } else {
                this.f65272a.addView(c17603o.f65275p, -1, -1);
            }
            C17603o c17603o2 = this.f65273b;
            c17603o2.f65280u = c17603o2.f65275p;
            c17603o2.f65276q = new C18330l(c17603o2.f65247b, c17603o2.f65248c);
            C17603o c17603o3 = this.f65273b;
            c17603o3.f65276q.m77342a(c17603o3.f65275p);
            this.f65273b.f65275p.setSecondECClickListener(new C17600l(this));
        }
        C17603o c17603o4 = this.f65273b;
        c17603o4.m76573b(c17603o4.f65248c.f66605r.f66841P0);
        C17603o c17603o5 = this.f65273b;
        if (c17603o5.f65278s && (countDownView = c17603o5.f65259n) != null) {
            AbstractC19107d.m78052a(countDownView);
            ViewGroup.LayoutParams layoutParams = this.f65273b.f65259n.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(layoutParams.width, layoutParams.height);
            layoutParams2.addRule(11);
            layoutParams2.setMargins(0, AbstractC19247k.m78321a(this.f65273b.f65246a, 8.0f), AbstractC19247k.m78321a(this.f65273b.f65246a, 8.0f), 0);
            C17603o c17603o6 = this.f65273b;
            c17603o6.f65275p.addCloseView(c17603o6.f65259n, layoutParams2);
        }
        this.f65273b.m76571a(true);
    }
}
