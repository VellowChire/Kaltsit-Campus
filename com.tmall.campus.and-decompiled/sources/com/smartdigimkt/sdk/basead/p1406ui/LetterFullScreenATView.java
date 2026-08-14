package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1287a0.C17465g;
import com.smartdigimkt.p1287a0.RunnableC17464f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1396r1.C18600d3;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18592c3;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class LetterFullScreenATView extends FullScreenATView {

    /* JADX INFO: renamed from: K0 */
    public C17465g f69271K0;

    /* JADX INFO: renamed from: L0 */
    public int f69272L0;

    /* JADX INFO: renamed from: M0 */
    public final int f69273M0;

    /* JADX INFO: renamed from: N0 */
    public final int f69274N0;

    /* JADX INFO: renamed from: O0 */
    public final int f69275O0;

    /* JADX INFO: renamed from: P0 */
    public int f69276P0;

    /* JADX INFO: renamed from: Q0 */
    public int f69277Q0;

    public LetterFullScreenATView(Context context) {
        super(context);
        this.f69272L0 = AbstractC19247k.m78321a(getContext(), 13.0f);
        this.f69273M0 = AbstractC19247k.m78321a(getContext(), 60.0f);
        this.f69274N0 = AbstractC19247k.m78321a(getContext(), 53.0f);
        this.f69275O0 = AbstractC19247k.m78321a(getContext(), 17.0f);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: F */
    public final void mo77748F() {
        if (mo77756b(this.f69095N)) {
            super.mo77748F();
        } else {
            getPanelView().setVisibility(8);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public final boolean mo77756b(int i) {
        if (this.f69039c.m77085j()) {
            return false;
        }
        return (TextUtils.isEmpty(this.f69039c.f66773e) && TextUtils.isEmpty(this.f69039c.f66769c) && TextUtils.isEmpty(this.f69039c.f66771d)) ? false : true;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        AbstractC18075d abstractC18075d;
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_letter_full_screen", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        setGravity(13);
        C18016a c18016a = this.f69038b;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || abstractC18075d.f66883e != 0) {
            return;
        }
        setOnClickListener(new ViewOnClickListenerC18592c3(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public int getPanelViewTypeForShowEndCard() {
        return this.f69095N;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        int i = (this.f69276P0 * 2) / 3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, i, 0, 0);
        return layoutParams;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: m */
    public final void mo77760m() {
        super.mo77760m();
        C17465g c17465g = new C17465g(getContext());
        this.f69271K0 = c17465g;
        c17465g.m76470a(this.f69039c, this.f69038b, new C18600d3(this));
        this.f69271K0.m76469a(this, this.f69109e0.getId());
        this.f69271K0.m76468a(this.f69086E - (this.f69272L0 * 2));
        this.f69276P0 = (this.f69086E - (this.f69272L0 * 2)) - (this.f69275O0 * 2);
        if (!mo77756b(this.f69095N)) {
            C17465g c17465g2 = this.f69271K0;
            int i = c17465g2.f64993i;
            this.f69277Q0 = i;
            this.f69276P0 = ((this.f69276P0 + c17465g2.f64992h) - i) - i;
        }
        this.f69049m = this.f69271K0.f64985a;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawColor(1140850688);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: p */
    public final void mo77763p() {
        this.f69095N = 109;
        PanelView panelView = getPanelView();
        if (panelView != null) {
            panelView.setLayoutType(this.f69095N);
            ((LinearLayout.LayoutParams) panelView.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_iv_banner_icon", "id")).getLayoutParams()).bottomMargin = AbstractC19247k.m78321a(getContext(), 30.0f);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: r */
    public final void mo77765r() {
        this.f69272L0 = (this.f69086E - ((int) (((double) ((this.f69087F - this.f69274N0) - this.f69273M0)) * 0.49714285714285716d))) / 2;
        super.mo77765r();
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69109e0.getLayoutParams();
        int i = this.f69275O0;
        layoutParams.setMargins(i, this.f69273M0, i, this.f69274N0);
        int i2 = this.f69272L0;
        setPadding(i2, 0, i2, 0);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: w */
    public final void mo77770w() {
        super.mo77770w();
        Drawable bgDrawable = this.f69111g0.getBgDrawable();
        if (bgDrawable != null) {
            setBackgroundDrawable(bgDrawable);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.FullScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: y */
    public final void mo77772y() {
        PanelView panelView;
        this.f69111g0.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        if (!AbstractC19080z.m77991b(this.f69039c) && (panelView = getPanelView()) != null) {
            panelView.setVisibility(0);
        }
        this.f69109e0.addView(this.f69111g0, 0);
        if (mo77756b(this.f69095N)) {
            PanelView panelView2 = getPanelView();
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) panelView2.getLayoutParams();
            layoutParams.addRule(3, this.f69111g0.getId());
            layoutParams.height = -2;
            layoutParams.bottomMargin = this.f69271K0.f64993i;
            layoutParams.addRule(12, 0);
            int iM78321a = AbstractC19247k.m78321a(getContext(), 30.0f);
            C17465g c17465g = this.f69271K0;
            panelView2.setPadding(0, iM78321a, 0, (((c17465g.f64993i / 129) * 69) + c17465g.f64992h) - layoutParams.bottomMargin);
            panelView2.setBackgroundColor(-1);
            this.f69111g0.getLayoutParams().height = this.f69276P0;
        } else {
            ((RelativeLayout.LayoutParams) this.f69111g0.getLayoutParams()).bottomMargin = this.f69277Q0;
            this.f69111g0.getLayoutParams().height = this.f69276P0;
            BaseEndCardView baseEndCardView = this.f69111g0;
            C17465g c17465g2 = this.f69271K0;
            baseEndCardView.setPadding(0, 0, 0, (c17465g2.f64992h - this.f69277Q0) - c17465g2.f64993i);
            mo77759l();
        }
        C17465g c17465g3 = this.f69271K0;
        RelativeLayout relativeLayout = this.f69109e0;
        if (c17465g3.f64990f || c17465g3.f64991g) {
            return;
        }
        c17465g3.f64990f = true;
        relativeLayout.postDelayed(new RunnableC17464f(c17465g3, relativeLayout), 2000L);
    }

    public LetterFullScreenATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, int i, int i2) {
        super(context, c18016a, abstractC18074c, str, i, i2);
        this.f69272L0 = AbstractC19247k.m78321a(getContext(), 13.0f);
        this.f69273M0 = AbstractC19247k.m78321a(getContext(), 60.0f);
        this.f69274N0 = AbstractC19247k.m78321a(getContext(), 53.0f);
        this.f69275O0 = AbstractC19247k.m78321a(getContext(), 17.0f);
        if (this.f69051o != null) {
            HashMap map = new HashMap();
            map.put("screen_style", 1);
            this.f69051o.m76932a(map);
        }
    }
}
