package com.smartdigimkt.sdk.basead.p1406ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.smartdigimkt.p1337h3.C18016a;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1372n2.C18338t;
import com.smartdigimkt.p1396r1.C18765z2;
import com.smartdigimkt.p1419v.AbstractC19080z;
import com.smartdigimkt.p1442y4.AbstractC19247k;
import com.smartdigimkt.sdk.basead.p1406ui.animplayerview.BasePlayerView;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes6.dex */
public class HalfScreenATView extends BaseScreenATView {
    public static final String TAG = "HalfScreenATView";

    /* JADX INFO: renamed from: A0 */
    public View f69269A0;

    /* JADX INFO: renamed from: B0 */
    public int f69270B0;

    public HalfScreenATView(Context context) {
        super(context);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: B */
    public final void mo77744B() {
        C18338t c18338t = this.f69122r0;
        if (c18338t != null) {
            c18338t.f67966c = this.f69095N;
            c18338t.f67975l = new C18765z2(this);
            c18338t.m77352a(getContext(), this.f69269A0);
        }
    }

    /* JADX INFO: renamed from: J */
    public int mo77789J() {
        int i = this.f69270B0;
        if (i != 1) {
            return i != 2 ? 104 : 103;
        }
        return 107;
    }

    /* JADX INFO: renamed from: K */
    public void mo77790K() {
        int i;
        int i2;
        int i3;
        int iM78321a;
        int i4;
        int i5;
        int iM78321a2;
        View viewFindViewById;
        View viewFindViewById2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f69110f0.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f69109e0.getLayoutParams();
        int i6 = layoutParams2.leftMargin;
        int i7 = layoutParams2.rightMargin;
        int i8 = layoutParams2.topMargin;
        int i9 = layoutParams2.bottomMargin;
        BasePlayerView basePlayerView = this.f69050n.f70819h;
        RelativeLayout.LayoutParams layoutParams3 = basePlayerView != null ? (RelativeLayout.LayoutParams) basePlayerView.getLayoutParams() : null;
        int iM78339e = AbstractC19247k.m78339e(getContext());
        if (iM78339e <= 0) {
            iM78339e = AbstractC19247k.m78321a(getContext(), 32.0f);
        }
        int i10 = this.f69270B0;
        if (i10 == 1) {
            if (this.f69085D == 2) {
                i2 = (this.f69087F - i8) - i9;
                i3 = (int) (i2 * 1.75f);
                iM78321a = AbstractC19247k.m78321a(getContext(), 120.0f);
                if (i8 < iM78339e) {
                    layoutParams2.topMargin = (int) (iM78339e * 1.1f);
                }
                layoutParams2.width = i3;
                this.f69109e0.setLayoutParams(layoutParams2);
            } else if (this.f69039c.m77085j() || this.f69127w0 <= this.f69128x0) {
                i3 = (this.f69086E - i6) - i7;
                i2 = (int) (i3 / 0.5714286f);
                int i11 = this.f69087F;
                int i12 = iM78339e * 4;
                if (i11 - i2 < i12) {
                    i2 = i11 - i12;
                }
                iM78321a = AbstractC19247k.m78321a(getContext(), 240.0f);
            } else {
                i3 = (this.f69086E - i6) - i7;
                i2 = (int) (i3 / 1.032258f);
                iM78321a = AbstractC19247k.m78321a(getContext(), 120.0f);
            }
            this.f69088G = i3;
            this.f69089H = i2;
        } else {
            if (i10 != 2) {
                View viewFindViewById3 = this.f69110f0.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById3 != null ? ((RelativeLayout.LayoutParams) viewFindViewById3.getLayoutParams()).topMargin : 0;
                if (this.f69085D == 1) {
                    i3 = (this.f69086E - i6) - i7;
                    float f = i3;
                    i4 = (int) (f / 1.032258f);
                    this.f69088G = i3;
                    int i13 = (int) (f / 2.0f);
                    this.f69089H = i13;
                    iM78321a = (i4 - i13) + i;
                } else {
                    if (i8 < iM78339e) {
                        i8 = (int) (iM78339e * 1.1f);
                        layoutParams2.topMargin = i8;
                    }
                    i2 = (this.f69087F - i8) - i9;
                    i3 = (int) (i2 * 1.032258f);
                    this.f69088G = i3;
                    int i14 = (int) (i3 / 2.0f);
                    this.f69089H = i14;
                    iM78321a = (i2 - i14) + i;
                    layoutParams2.width = i3;
                    this.f69109e0.setLayoutParams(layoutParams2);
                }
            } else {
                if (this.f69085D != 1) {
                    if (i8 < iM78339e) {
                        i8 = (int) (iM78339e * 1.1f);
                        layoutParams2.topMargin = i8;
                    }
                    i2 = (this.f69087F - i8) - i9;
                    i3 = (int) (i2 * 1.6f);
                    if (this.f69122r0 != null && (iM78321a2 = this.f69086E - (AbstractC19247k.m78321a(getContext(), 116.0f) * 2)) < i3) {
                        i2 = (int) (iM78321a2 / 1.6f);
                        i3 = iM78321a2;
                    }
                    this.f69089H = i2;
                    int i15 = (int) (i2 * 0.56f);
                    this.f69088G = i15;
                    i5 = i3 - i15;
                    layoutParams2.width = i3;
                    this.f69109e0.setLayoutParams(layoutParams2);
                    iM78321a = i2;
                    layoutParams2.width = i3;
                    layoutParams2.height = i2;
                    this.f69109e0.setLayoutParams(layoutParams2);
                    if (layoutParams3 != null && basePlayerView != null) {
                        layoutParams3.width = this.f69088G;
                        layoutParams3.height = this.f69089H;
                        basePlayerView.setLayoutParams(layoutParams3);
                    }
                    layoutParams.width = i5;
                    layoutParams.height = iM78321a;
                    this.f69110f0.setLayoutParams(layoutParams);
                    if (this.f69270B0 == 2 || this.f69085D != 2) {
                        viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_guide2click_container", "id"));
                        if (viewFindViewById != null && layoutParams3 != null) {
                            viewFindViewById.setLayoutParams(layoutParams3);
                        }
                        viewFindViewById2 = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_guide2click_mask", "id"));
                        if (viewFindViewById2 != null || layoutParams3 == null) {
                        }
                        viewFindViewById2.setLayoutParams(layoutParams3);
                        return;
                    }
                    return;
                }
                View viewFindViewById4 = this.f69110f0.findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById4 != null ? ((RelativeLayout.LayoutParams) viewFindViewById4.getLayoutParams()).topMargin : 0;
                i3 = (this.f69086E - i6) - i7;
                float f2 = i3;
                i4 = (int) (f2 / 0.5714286f);
                int i16 = this.f69087F;
                int i17 = iM78339e * 4;
                if (i16 - i4 < i17) {
                    i4 = i16 - i17;
                }
                iM78321a = (int) (f2 / 1.8181819f);
                this.f69088G = i3;
                this.f69089H = (i4 - iM78321a) + i;
            }
            i2 = i4;
        }
        i5 = i3;
        layoutParams2.width = i3;
        layoutParams2.height = i2;
        this.f69109e0.setLayoutParams(layoutParams2);
        if (layoutParams3 != null) {
            layoutParams3.width = this.f69088G;
            layoutParams3.height = this.f69089H;
            basePlayerView.setLayoutParams(layoutParams3);
        }
        layoutParams.width = i5;
        layoutParams.height = iM78321a;
        this.f69110f0.setLayoutParams(layoutParams);
        if (this.f69270B0 == 2) {
        }
        viewFindViewById = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_guide2click_container", "id"));
        if (viewFindViewById != null) {
            viewFindViewById.setLayoutParams(layoutParams3);
        }
        viewFindViewById2 = findViewById(AbstractC19247k.m78322a(getContext(), "myoffer_guide2click_mask", "id"));
        if (viewFindViewById2 != null) {
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: a */
    public final void mo77721a() {
        super.mo77721a();
        if ((!AbstractC19080z.m77988a(this.f69039c)) || this.f69039c.m77085j()) {
            this.f69270B0 = 1;
        } else if (this.f69039c.m77085j() || this.f69127w0 <= this.f69128x0) {
            this.f69270B0 = 2;
        } else {
            this.f69270B0 = 3;
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public boolean mo77756b(int i) {
        if (this.f69039c.m77085j()) {
            return false;
        }
        return (i == 107 && this.f69038b.f66605r.f66883e == 0) ? false : true;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    /* JADX INFO: renamed from: d */
    public void mo77712d() {
        int i = this.f69270B0;
        if (i == 1) {
            this.f69269A0 = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_half_screen_empty_info", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this, isAttachRoot());
        } else if (i != 2) {
            this.f69269A0 = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_half_screen_horizontal", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this, isAttachRoot());
        } else {
            this.f69269A0 = LayoutInflater.from(getContext()).inflate(AbstractC19247k.m78322a(getContext(), "myoffer_half_screen_vertical", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this, isAttachRoot());
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public int getATViewType() {
        return 2;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public void getMaterialRealSize() {
        int i;
        int i2;
        super.getMaterialRealSize();
        AbstractC18074c abstractC18074c = this.f69039c;
        if (abstractC18074c.f66782n != 1 || (i = abstractC18074c.f66749K) <= 0 || (i2 = abstractC18074c.f66750L) <= 0) {
            return;
        }
        this.f69127w0 = i;
        this.f69128x0 = i2;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    public int getPanelViewTypeForShowEndCard() {
        return this.f69095N;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView, com.smartdigimkt.sdk.basead.p1406ui.BaseATView
    public RelativeLayout.LayoutParams getSpecialNoteViewLayoutParams() {
        RelativeLayout relativeLayout = this.f69109e0;
        if (relativeLayout == null || this.f69110f0 == null) {
            return super.getSpecialNoteViewLayoutParams();
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f69110f0.getLayoutParams();
        int i = (layoutParams.height * 2) / 3;
        BasePlayerView basePlayerView = this.f69050n.f70819h;
        if (basePlayerView != null) {
            i = (((RelativeLayout.LayoutParams) basePlayerView.getLayoutParams()).height * 2) / 3;
        } else {
            BaseEndCardView baseEndCardView = this.f69111g0;
            if (baseEndCardView != null) {
                i = (((RelativeLayout.LayoutParams) baseEndCardView.getLayoutParams()).height * 2) / 3;
            }
        }
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(11);
        layoutParams3.setMargins(0, i, (this.f69270B0 == 2 && this.f69085D == 2) ? layoutParams2.width : 0, 0);
        return layoutParams3;
    }

    public boolean isAttachRoot() {
        return true;
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: l */
    public final void mo77759l() {
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: p */
    public final void mo77763p() {
        this.f69095N = mo77789J();
        if (getPanelView() != null) {
            getPanelView().setLayoutType(this.f69095N);
            if (mo77756b(this.f69095N)) {
                mo77748F();
            } else {
                getPanelView().setVisibility(8);
            }
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: r */
    public void mo77765r() {
        super.mo77765r();
        try {
            mo77790K();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: u */
    public final void mo77768u() {
        m77751I();
        mo77757c(1);
    }

    @Override // com.smartdigimkt.sdk.basead.p1406ui.BaseScreenATView
    /* JADX INFO: renamed from: y */
    public void mo77772y() {
        BaseEndCardView baseEndCardView;
        PanelView panelView = this.f69110f0;
        if (panelView != null) {
            panelView.notifyHalfScreenEndCardShow();
        }
        BasePlayerView basePlayerView = this.f69050n.f70819h;
        if (this.f69109e0 == null || (baseEndCardView = this.f69111g0) == null || baseEndCardView.getParent() != null || basePlayerView == null) {
            return;
        }
        this.f69109e0.addView(this.f69111g0, 1, basePlayerView.getLayoutParams());
    }

    public HalfScreenATView(Context context, C18016a c18016a, AbstractC18074c abstractC18074c, String str, int i, int i2) {
        super(context, c18016a, abstractC18074c, str, i, i2);
        setId(AbstractC19247k.m78322a(getContext(), "myoffer_half_screen_view_id", "id"));
    }
}
