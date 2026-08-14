package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1287a0.C17465g;
import com.smartdigimkt.p1287a0.RunnableC17464f;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1343i3.AbstractC18075d;
import com.smartdigimkt.p1396r1.C18616f3;
import com.smartdigimkt.p1396r1.ViewOnClickListenerC18608e3;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.taobao.android.dinamic.DinamicConstant;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class LetterHalfScreenATView extends HalfScreenATView {

    /* JADX INFO: renamed from: C0 */
    public C17465g f69278C0;

    /* JADX INFO: renamed from: D0 */
    public int f69279D0;

    /* JADX INFO: renamed from: E0 */
    public int f69280E0;

    public LetterHalfScreenATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: F */
    public final void mo77748F() {
        if (mo77756b(this.f69095N)) {
            super.mo77748F();
        } else {
            getPanelView().setVisibility(8);
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.HalfScreenATView
    /* JADX INFO: renamed from: J */
    public final int mo77789J() {
        return 109;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.smartdigimkt.sdk.basead.p1406ui.HalfScreenATView
    /* JADX INFO: renamed from: K */
    public final void mo77790K() {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69110f0.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f69109e0.getLayoutParams();
        BasePlayerView basePlayerView = this.f69050n.f70819h;
        RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) basePlayerView.getLayoutParams();
        int i = this.f69086E;
        int i2 = (i - layoutParams2.leftMargin) - layoutParams2.rightMargin;
        int i3 = this.f69279D0 * 2;
        int i4 = i2 - i3;
        this.f69088G = i4;
        this.f69089H = i4;
        this.f69278C0.m76468a(i - i3);
        int i5 = this.f69278C0.f64992h;
        layoutParams2.width = -1;
        layoutParams2.height = -2;
        this.f69109e0.setLayoutParams(layoutParams2);
        layoutParams3.width = this.f69088G;
        layoutParams3.height = this.f69089H;
        basePlayerView.setLayoutParams(layoutParams3);
        layoutParams.width = -1;
        layoutParams.height = -2;
        layoutParams.topMargin = this.f69089H;
        layoutParams.bottomMargin = this.f69278C0.f64993i;
        this.f69110f0.setLayoutParams(layoutParams);
        PanelView panelView = this.f69110f0;
        panelView.setPadding(panelView.getPaddingLeft(), this.f69110f0.getPaddingTop(), this.f69110f0.getPaddingRight(), AbstractC19247k.m78321a(getContext(), 9.0f) + (i5 - this.f69278C0.f64993i));
        if (!mo77756b(this.f69095N)) {
            C17465g c17465g = this.f69278C0;
            int i6 = c17465g.f64993i;
            layoutParams3.bottomMargin = i6;
            layoutParams3.height = (this.f69089H + c17465g.f64992h) - (i6 * 2);
            basePlayerView.setLayoutParams(layoutParams3);
            int paddingLeft = basePlayerView.getPaddingLeft();
            int paddingTop = basePlayerView.getPaddingTop();
            int paddingRight = basePlayerView.getPaddingRight();
            C17465g c17465g2 = this.f69278C0;
            basePlayerView.setPadding(paddingLeft, paddingTop, paddingRight, c17465g2.f64992h - (c17465g2.f64993i * 2));
        }
        this.f69280E0 = layoutParams3.height;
        C17465g c17465g3 = this.f69278C0;
        RelativeLayout relativeLayout = this.f69109e0;
        if (c17465g3.f64990f || c17465g3.f64991g) {
            return;
        }
        c17465g3.f64990f = true;
        relativeLayout.postDelayed(new RunnableC17464f(c17465g3, relativeLayout), 2000L);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.HalfScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public final boolean mo77756b(int i) {
        if (this.f69039c.m77085j()) {
            return false;
        }
        return (TextUtils.isEmpty(this.f69039c.f66773e) && TextUtils.isEmpty(this.f69039c.f66769c) && TextUtils.isEmpty(this.f69039c.f66771d)) ? false : true;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.HalfScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo77712d() {
        this.f69279D0 = AbstractC19247k.m78321a(getContext(), 38.0f);
        LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_half_screen_letter_vertical", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this);
        int i = this.f69279D0;
        setPadding(i, 0, i, 0);
        setBackgroundResource(AbstractC19247k.m78322a(getContext(), "dailog_background_color", "color"));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.HalfScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        int i = (this.f69280E0 * 2) / 3;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.setMargins(0, i, 0, 0);
        return layoutParams;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: m */
    public final void mo77760m() {
        super.mo77760m();
        C17465g c17465g = new C17465g(getContext());
        this.f69278C0 = c17465g;
        c17465g.m76469a((RelativeLayout) this.f69109e0.getParent(), this.f69109e0.getId());
        C17465g c17465g2 = this.f69278C0;
        this.f69049m = c17465g2.f64985a;
        c17465g2.m76470a(this.f69039c, this.f69038b, new C18616f3(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.HalfScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: r */
    public final void mo77765r() {
        AbstractC18075d abstractC18075d;
        super.mo77765r();
        C18016a c18016a = this.f69038b;
        if (c18016a == null || (abstractC18075d = c18016a.f66605r) == null || abstractC18075d.f66883e != 0) {
            return;
        }
        this.f69109e0.setOnClickListener(new ViewOnClickListenerC18608e3(this));
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: v */
    public final void mo77769v() {
        super.mo77769v();
        C17465g c17465g = this.f69278C0;
        if (c17465g != null) {
            c17465g.m76467a();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.HalfScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: y */
    public final void mo77772y() {
        BasePlayerView basePlayerView = this.f69050n.f70819h;
        if (basePlayerView != null) {
            this.f69111g0.setPadding(basePlayerView.getPaddingLeft(), basePlayerView.getPaddingTop(), basePlayerView.getPaddingRight(), basePlayerView.getPaddingBottom());
        }
        super.mo77772y();
    }

    public LetterHalfScreenATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, int i, int i2) {
        super(context, c18016a, abstractC18074c, str, i, i2);
        if (this.f69051o != null) {
            HashMap map = new HashMap();
            map.put("screen_style", 1);
            this.f69051o.m76932a(map);
        }
    }
}
