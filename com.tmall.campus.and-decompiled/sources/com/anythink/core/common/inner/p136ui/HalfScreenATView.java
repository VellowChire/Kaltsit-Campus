package com.anythink.core.common.inner.p136ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import com.anythink.core.common.inner.p123a.C4688a;
import com.anythink.core.common.p121h.AbstractC4681w;
import com.anythink.core.common.p121h.C4682x;
import com.anythink.core.common.p202v.C5202p;
import com.taobao.android.dinamic.DinamicConstant;

/* JADX INFO: loaded from: classes2.dex */
public class HalfScreenATView extends BaseScreenATView {
    public static final String TAG = "HalfScreenATView";

    /* JADX INFO: renamed from: K */
    protected View f14263K;

    /* JADX INFO: renamed from: L */
    protected final int f14264L;

    /* JADX INFO: renamed from: M */
    protected final int f14265M;

    /* JADX INFO: renamed from: N */
    protected final int f14266N;

    /* JADX INFO: renamed from: O */
    protected int f14267O;

    public boolean isAttachRoot() {
        return true;
    }

    public HalfScreenATView(Context context) {
        super(context);
        this.f14264L = 1;
        this.f14265M = 2;
        this.f14266N = 3;
    }

    public HalfScreenATView(Context context, C4682x c4682x, AbstractC4681w abstractC4681w, String str, int i, int i2) {
        super(context, c4682x, abstractC4681w, str, i, i2);
        this.f14264L = 1;
        this.f14265M = 2;
        this.f14266N = 3;
        setId(C5202p.m14641a(getContext(), "myoffer_half_screen_view_id", "id"));
    }

    /* JADX INFO: renamed from: y */
    private int m11148y() {
        int i = this.f14267O;
        if (i != 1) {
            return i != 2 ? 4 : 3;
        }
        return 7;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: h */
    public void mo11080h() {
        super.mo11080h();
        if (this.f14087g.m10527u() != 1 || this.f14087g.m10454G() <= 0 || this.f14087g.m10456H() <= 0) {
            return;
        }
        this.f14119G = this.f14087g.m10454G();
        this.f14120H = this.f14087g.m10456H();
    }

    /* JADX INFO: renamed from: z */
    private boolean m11149z() {
        return this.f14119G <= this.f14120H;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView, com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: d */
    public final void mo11049d() {
        super.mo11049d();
        if (!C4688a.m10857a(this.f14087g)) {
            this.f14267O = 1;
        } else if (m11149z()) {
            this.f14267O = 2;
        } else {
            this.f14267O = 3;
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseATView
    /* JADX INFO: renamed from: a */
    public void mo11027a() {
        int i = this.f14267O;
        if (i == 1) {
            this.f14263K = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_half_screen_empty_info", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this, isAttachRoot());
        } else if (i == 2) {
            this.f14263K = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_half_screen_vertical", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this, isAttachRoot());
        } else {
            this.f14263K = LayoutInflater.from(getContext()).inflate(C5202p.m14641a(getContext(), "myoffer_half_screen_horizontal", DinamicConstant.DEFAULT_TEMPLATE_TYPE), this, isAttachRoot());
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: b */
    public void mo11074b() {
        int i;
        int i2;
        int i3;
        int iM14640a;
        int i4;
        int i5;
        int i6;
        int i7;
        int iM14640a2;
        super.mo11074b();
        try {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f14143w.getLayoutParams();
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f14142v.getLayoutParams();
            int i8 = layoutParams2.leftMargin;
            int i9 = layoutParams2.rightMargin;
            int i10 = layoutParams2.topMargin;
            int i11 = layoutParams2.bottomMargin;
            View viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_player_view_id", "id"));
            RelativeLayout.LayoutParams layoutParams3 = viewFindViewById != null ? (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams() : null;
            int iM14658b = C5202p.m14658b(getContext());
            if (iM14658b <= 0) {
                iM14658b = C5202p.m14640a(getContext(), 32.0f);
            }
            int i12 = this.f14267O;
            if (i12 == 1) {
                if (this.f14129b == 2) {
                    i2 = (this.f14131d - i10) - i11;
                    i3 = (int) (i2 * 1.75f);
                    iM14640a = C5202p.m14640a(getContext(), 120.0f);
                    if (i10 < iM14658b) {
                        layoutParams2.topMargin = (int) (iM14658b * 1.1f);
                    }
                    layoutParams2.width = i3;
                    this.f14142v.setLayoutParams(layoutParams2);
                } else {
                    if (m11149z()) {
                        i6 = (this.f14130c - i8) - i9;
                        i7 = (int) (i6 / 0.5714286f);
                        int i13 = this.f14131d;
                        int i14 = iM14658b * 4;
                        if (i13 - i7 < i14) {
                            i7 = i13 - i14;
                        }
                        iM14640a2 = C5202p.m14640a(getContext(), 240.0f);
                    } else {
                        i6 = (this.f14130c - i8) - i9;
                        i7 = (int) (i6 / 1.032258f);
                        iM14640a2 = C5202p.m14640a(getContext(), 120.0f);
                    }
                    int i15 = i7;
                    int i16 = i6;
                    i2 = i15;
                    if (this.nativeTemplateRatio == 2) {
                        i2 = (this.f14130c - i8) - i9;
                        iM14640a = C5202p.m14640a(getContext(), 120.0f);
                        i3 = i2;
                    } else {
                        i3 = i16;
                        iM14640a = iM14640a2;
                    }
                }
                this.f14132l = i3;
                this.f14133m = i2;
            } else {
                if (i12 != 2) {
                    View viewFindViewById2 = this.f14143w.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_view_blank", "id"));
                    i = viewFindViewById2 != null ? ((RelativeLayout.LayoutParams) viewFindViewById2.getLayoutParams()).topMargin : 0;
                    if (this.f14129b == 1) {
                        int i17 = this.f14130c;
                        int i18 = (i17 - i8) - i9;
                        int i19 = (int) (i18 / 1.032258f);
                        this.f14132l = i18;
                        int i20 = (int) (i18 / 2.0f);
                        this.f14133m = i20;
                        i4 = (i19 - i20) + i;
                        if (this.nativeTemplateRatio == 2) {
                            i3 = (i17 - i8) - i9;
                            i2 = ((int) (i3 / 0.6666667f)) - i;
                            this.f14132l = i3;
                            this.f14133m = i3;
                            iM14640a = (i2 - i3) + i;
                        } else {
                            i3 = i18;
                            i5 = i3;
                            i2 = i19;
                        }
                    } else {
                        if (i10 < iM14658b) {
                            i10 = (int) (iM14658b * 1.1f);
                            layoutParams2.topMargin = i10;
                        }
                        i2 = (this.f14131d - i10) - i11;
                        i3 = (int) (i2 * 1.032258f);
                        this.f14132l = i3;
                        int i21 = (int) (i3 / 2.0f);
                        this.f14133m = i21;
                        iM14640a = (i2 - i21) + i;
                        layoutParams2.width = i3;
                        this.f14142v.setLayoutParams(layoutParams2);
                    }
                } else if (this.f14129b == 1) {
                    View viewFindViewById3 = this.f14143w.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_view_blank", "id"));
                    i = viewFindViewById3 != null ? ((RelativeLayout.LayoutParams) viewFindViewById3.getLayoutParams()).topMargin : 0;
                    i3 = (this.f14130c - i8) - i9;
                    float f = i3;
                    int i22 = (int) (f / 0.5714286f);
                    if (this.nativeTemplateRatio == 2) {
                        i22 = ((int) (f / 0.6451613f)) - i;
                    }
                    int i23 = this.f14131d;
                    int i24 = iM14658b * 4;
                    if (i23 - i22 < i24) {
                        i22 = i23 - i24;
                    }
                    int i25 = (int) (f / 1.8181819f);
                    this.f14132l = i3;
                    this.f14133m = (i22 - i25) + i;
                    i4 = i25;
                    i2 = i22;
                    i5 = i3;
                } else {
                    if (i10 < iM14658b) {
                        i10 = (int) (iM14658b * 1.1f);
                        layoutParams2.topMargin = i10;
                    }
                    i2 = (this.f14131d - i10) - i11;
                    i3 = (int) (i2 * 1.6f);
                    this.f14133m = i2;
                    int i26 = (int) (i2 * 0.56f);
                    this.f14132l = i26;
                    i5 = i3 - i26;
                    layoutParams2.width = i3;
                    this.f14142v.setLayoutParams(layoutParams2);
                    i4 = i2;
                }
                layoutParams2.width = i3;
                layoutParams2.height = i2;
                this.f14142v.setLayoutParams(layoutParams2);
                if (layoutParams3 != null && viewFindViewById != null) {
                    layoutParams3.width = this.f14132l;
                    layoutParams3.height = this.f14133m;
                    viewFindViewById.setLayoutParams(layoutParams3);
                }
                layoutParams.width = i5;
                layoutParams.height = i4;
                this.f14143w.setLayoutParams(layoutParams);
            }
            i4 = iM14640a;
            i5 = i3;
            layoutParams2.width = i3;
            layoutParams2.height = i2;
            this.f14142v.setLayoutParams(layoutParams2);
            if (layoutParams3 != null) {
                layoutParams3.width = this.f14132l;
                layoutParams3.height = this.f14133m;
                viewFindViewById.setLayoutParams(layoutParams3);
            }
            layoutParams.width = i5;
            layoutParams.height = i4;
            this.f14143w.setLayoutParams(layoutParams);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: j */
    public void mo11082j() {
        super.mo11082j();
        int i = this.f14267O;
        this.f14136p = i != 1 ? i != 2 ? 4 : 3 : 7;
        if (m11092t() != null) {
            m11092t().setLayoutType(this.f14136p);
            if (mo11073a(this.f14136p)) {
                m11087o();
            } else {
                m11092t().setVisibility(8);
            }
        }
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: g */
    public final int mo11079g() {
        return this.f14136p;
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: a */
    public boolean mo11073a(int i) {
        if (this.f14087g.m10486e()) {
            return false;
        }
        return (i == 7 && this.f14086f.f13661t.m10793q() == 0) ? false : true;
    }

    /* JADX INFO: renamed from: A */
    private boolean m11146A() {
        return !C4688a.m10857a(this.f14087g);
    }

    /* JADX INFO: renamed from: B */
    private void m11147B() {
        int i;
        int i2;
        int i3;
        int iM14640a;
        int i4;
        int i5;
        int i6;
        int iM14640a2;
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f14143w.getLayoutParams();
        RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f14142v.getLayoutParams();
        int i7 = layoutParams2.leftMargin;
        int i8 = layoutParams2.rightMargin;
        int i9 = layoutParams2.topMargin;
        int i10 = layoutParams2.bottomMargin;
        View viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_player_view_id", "id"));
        RelativeLayout.LayoutParams layoutParams3 = viewFindViewById != null ? (RelativeLayout.LayoutParams) viewFindViewById.getLayoutParams() : null;
        int iM14658b = C5202p.m14658b(getContext());
        if (iM14658b <= 0) {
            iM14658b = C5202p.m14640a(getContext(), 32.0f);
        }
        int i11 = this.f14267O;
        if (i11 == 1) {
            if (this.f14129b == 2) {
                i2 = (this.f14131d - i9) - i10;
                i3 = (int) (i2 * 1.75f);
                iM14640a = C5202p.m14640a(getContext(), 120.0f);
                if (i9 < iM14658b) {
                    layoutParams2.topMargin = (int) (iM14658b * 1.1f);
                }
                layoutParams2.width = i3;
                this.f14142v.setLayoutParams(layoutParams2);
            } else {
                if (m11149z()) {
                    i5 = (this.f14130c - i7) - i8;
                    i6 = (int) (i5 / 0.5714286f);
                    int i12 = this.f14131d;
                    int i13 = iM14658b * 4;
                    if (i12 - i6 < i13) {
                        i6 = i12 - i13;
                    }
                    iM14640a2 = C5202p.m14640a(getContext(), 240.0f);
                } else {
                    i5 = (this.f14130c - i7) - i8;
                    i6 = (int) (i5 / 1.032258f);
                    iM14640a2 = C5202p.m14640a(getContext(), 120.0f);
                }
                if (this.nativeTemplateRatio == 2) {
                    i2 = (this.f14130c - i7) - i8;
                    iM14640a = C5202p.m14640a(getContext(), 120.0f);
                    i3 = i2;
                } else {
                    i3 = i5;
                    i2 = i6;
                    iM14640a = iM14640a2;
                }
            }
            this.f14132l = i3;
            this.f14133m = i2;
        } else {
            if (i11 != 2) {
                View viewFindViewById2 = this.f14143w.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById2 != null ? ((RelativeLayout.LayoutParams) viewFindViewById2.getLayoutParams()).topMargin : 0;
                if (this.f14129b == 1) {
                    int i14 = this.f14130c;
                    int i15 = (i14 - i7) - i8;
                    int i16 = (int) (i15 / 1.032258f);
                    this.f14132l = i15;
                    int i17 = (int) (i15 / 2.0f);
                    this.f14133m = i17;
                    int i18 = (i16 - i17) + i;
                    if (this.nativeTemplateRatio == 2) {
                        i3 = (i14 - i7) - i8;
                        i2 = ((int) (i3 / 0.6666667f)) - i;
                        this.f14132l = i3;
                        this.f14133m = i3;
                        iM14640a = (i2 - i3) + i;
                    } else {
                        i3 = i15;
                        i4 = i3;
                        i2 = i16;
                        iM14640a = i18;
                    }
                } else {
                    if (i9 < iM14658b) {
                        i9 = (int) (iM14658b * 1.1f);
                        layoutParams2.topMargin = i9;
                    }
                    i2 = (this.f14131d - i9) - i10;
                    i3 = (int) (i2 * 1.032258f);
                    this.f14132l = i3;
                    int i19 = (int) (i3 / 2.0f);
                    this.f14133m = i19;
                    iM14640a = (i2 - i19) + i;
                    layoutParams2.width = i3;
                    this.f14142v.setLayoutParams(layoutParams2);
                }
            } else if (this.f14129b == 1) {
                View viewFindViewById3 = this.f14143w.findViewById(C5202p.m14641a(getContext(), "myoffer_panel_view_blank", "id"));
                i = viewFindViewById3 != null ? ((RelativeLayout.LayoutParams) viewFindViewById3.getLayoutParams()).topMargin : 0;
                i3 = (this.f14130c - i7) - i8;
                float f = i3;
                int i20 = (int) (f / 0.5714286f);
                if (this.nativeTemplateRatio == 2) {
                    i20 = ((int) (f / 0.6451613f)) - i;
                }
                int i21 = this.f14131d;
                int i22 = iM14658b * 4;
                if (i21 - i20 < i22) {
                    i20 = i21 - i22;
                }
                iM14640a = (int) (f / 1.8181819f);
                this.f14132l = i3;
                this.f14133m = (i20 - iM14640a) + i;
                i2 = i20;
            } else {
                if (i9 < iM14658b) {
                    i9 = (int) (iM14658b * 1.1f);
                    layoutParams2.topMargin = i9;
                }
                i2 = (this.f14131d - i9) - i10;
                i3 = (int) (i2 * 1.6f);
                this.f14133m = i2;
                int i23 = (int) (i2 * 0.56f);
                this.f14132l = i23;
                i4 = i3 - i23;
                layoutParams2.width = i3;
                this.f14142v.setLayoutParams(layoutParams2);
                iM14640a = i2;
            }
            layoutParams2.width = i3;
            layoutParams2.height = i2;
            this.f14142v.setLayoutParams(layoutParams2);
            if (layoutParams3 != null && viewFindViewById != null) {
                layoutParams3.width = this.f14132l;
                layoutParams3.height = this.f14133m;
                viewFindViewById.setLayoutParams(layoutParams3);
            }
            layoutParams.width = i4;
            layoutParams.height = iM14640a;
            this.f14143w.setLayoutParams(layoutParams);
        }
        i4 = i3;
        layoutParams2.width = i3;
        layoutParams2.height = i2;
        this.f14142v.setLayoutParams(layoutParams2);
        if (layoutParams3 != null) {
            layoutParams3.width = this.f14132l;
            layoutParams3.height = this.f14133m;
            viewFindViewById.setLayoutParams(layoutParams3);
        }
        layoutParams.width = i4;
        layoutParams.height = iM14640a;
        this.f14143w.setLayoutParams(layoutParams);
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: q */
    public void mo11089q() {
        BaseEndCardView baseEndCardView;
        View viewFindViewById = findViewById(C5202p.m14641a(getContext(), "myoffer_player_view_id", "id"));
        if (this.f14142v == null || (baseEndCardView = this.f14144x) == null || baseEndCardView.getParent() != null || viewFindViewById == null) {
            return;
        }
        this.f14142v.addView(this.f14144x, 1, viewFindViewById.getLayoutParams());
    }

    @Override // com.anythink.core.common.inner.p136ui.BaseScreenATView
    /* JADX INFO: renamed from: l */
    public final void mo11084l() {
        super.m11085m();
    }
}
