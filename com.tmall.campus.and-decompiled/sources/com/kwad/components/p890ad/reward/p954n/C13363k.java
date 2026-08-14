package com.kwad.components.p890ad.reward.p954n;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.kwad.components.core.widget.KSCornerImageView;
import com.kwad.components.core.widget.KsStyledTextButton;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.model.C13343a;
import com.kwad.components.p890ad.widget.KsPriceView;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.imageloader.KSImageLoader;
import com.kwad.sdk.core.response.helper.SlideConvertHelper;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.widget.InterfaceC15645d;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.k */
/* JADX INFO: loaded from: classes5.dex */
public final class C13363k extends AbstractC13356d implements InterfaceC15645d {

    /* JADX INFO: renamed from: DC */
    private TextView f57046DC;

    /* JADX INFO: renamed from: DD */
    private TextView f57047DD;

    /* JADX INFO: renamed from: DE */
    private View f57048DE;

    /* JADX INFO: renamed from: DX */
    private ViewStub f57049DX;

    /* JADX INFO: renamed from: DY */
    private ViewGroup f57050DY;

    /* JADX INFO: renamed from: DZ */
    private KsStyledTextButton f57051DZ;

    /* JADX INFO: renamed from: Dz */
    private KsPriceView f57052Dz;

    /* JADX INFO: renamed from: Ea */
    private KsStyledTextButton f57053Ea;

    /* JADX INFO: renamed from: fM */
    private TextView f57054fM;

    /* JADX INFO: renamed from: kO */
    private TextView f57055kO;

    /* JADX INFO: renamed from: ov */
    private KSCornerImageView f57056ov;

    /* JADX INFO: renamed from: uj */
    private C13290g f57057uj;

    public C13363k(C13290g c13290g, ViewStub viewStub) {
        this.f57049DX = viewStub;
        this.f57057uj = c13290g;
    }

    public C13363k(C13290g c13290g, ViewGroup viewGroup) {
        this.f57050DY = viewGroup;
        this.f57057uj = c13290g;
    }

    public final void hide() {
        ViewGroup viewGroup = this.f57050DY;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ib */
    public final ViewGroup mo60933ib() {
        return this.f57050DY;
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: a */
    public final void mo60932a(C13370r c13370r) {
        super.mo60932a(c13370r);
        m61464a(c13370r.getAdTemplate(), C13343a.m61292V(c13370r.getAdTemplate()));
    }

    /* JADX INFO: renamed from: a */
    private void m61464a(AdTemplate adTemplate, C13343a c13343a) {
        KSImageLoader.loadAppIcon(this.f57056ov, c13343a.m61295hA(), adTemplate, 8);
        this.f57055kO.setText(c13343a.getTitle());
        this.f57054fM.setText(c13343a.m61296hB());
        int dimensionPixelSize = this.f57050DY.getResources().getDimensionPixelSize(C14385R.dimen.ksad_reward_jinniu_end_origin_text_size);
        this.f57052Dz.getConfig().m62948aE(dimensionPixelSize).m62950aG(dimensionPixelSize).m62949aF(this.f57050DY.getResources().getColor(C14385R.color.ksad_jinniu_end_origin_color));
        this.f57052Dz.m62940d(c13343a.getPrice(), c13343a.getOriginPrice(), true);
        String strM61301is = c13343a.m61301is();
        this.f57048DE.setVisibility(TextUtils.isEmpty(strM61301is) ? 8 : 0);
        if (strM61301is != null) {
            this.f57046DC.setText(strM61301is);
        }
        this.f57047DD.setText(c13343a.m61302it());
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59076a(View view) {
        m61465f(view, true);
    }

    @Override // com.kwad.sdk.widget.InterfaceC15645d
    /* JADX INFO: renamed from: a */
    public final void mo59077a(View view, float f, float f2, float f3, float f4) {
        if (SlideConvertHelper.m68772a(this.f57057uj.mAdTemplate, f, f2, f3, f4)) {
            m61465f(view, false);
        }
    }

    /* JADX INFO: renamed from: f */
    private void m61465f(View view, boolean z) {
        if (view.equals(this.f57053Ea)) {
            this.f57057uj.m61046a(2, view.getContext(), z ? 38 : 153, 1);
        } else if (view.equals(this.f57051DZ)) {
            this.f57057uj.m61046a(2, view.getContext(), z ? 37 : 153, 1);
        } else if (view.equals(this.f57050DY)) {
            this.f57057uj.m61046a(2, view.getContext(), z ? 2 : 153, 2);
        }
    }
}
