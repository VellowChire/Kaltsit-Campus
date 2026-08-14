package com.kwad.components.p890ad.interstitial.aggregate;

import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.viewpager.widget.PagerAdapter;
import com.kwad.components.p890ad.interstitial.AlertDialogC13186d;
import com.kwad.components.p890ad.interstitial.p926f.C13197c;
import com.kwad.components.p890ad.interstitial.p929h.C13206c;
import com.kwad.components.p890ad.interstitial.report.C13209a;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsInterstitialAd;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.aggregate.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13177a extends PagerAdapter {

    /* JADX INFO: renamed from: ce */
    private final KsAdVideoPlayConfig f55873ce;

    /* JADX INFO: renamed from: lA */
    private b f55874lA;

    /* JADX INFO: renamed from: lB */
    private a f55875lB;

    /* JADX INFO: renamed from: lC */
    private boolean f55876lC;

    /* JADX INFO: renamed from: ls */
    private final KsInterstitialAd.AdInteractionListener f55877ls;

    /* JADX INFO: renamed from: lx */
    private final AlertDialogC13186d f55878lx;

    /* JADX INFO: renamed from: ly */
    private final boolean f55879ly;

    /* JADX INFO: renamed from: lz */
    private boolean f55880lz;
    private AdResultData mAdResultData;
    private final List<AdTemplate> mAdTemplateList;

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.aggregate.a$a */
    public interface a {
        /* JADX INFO: renamed from: dG */
        void mo60180dG();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.interstitial.aggregate.a$b */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo60181a(C13206c c13206c, int i);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean isViewFromObject(@NonNull View view, @NonNull Object obj) {
        return view == obj;
    }

    public C13177a(AdResultData adResultData, AlertDialogC13186d alertDialogC13186d, KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener) {
        this.mAdTemplateList = new ArrayList();
        this.mAdResultData = adResultData;
        this.f55878lx = alertDialogC13186d;
        this.f55873ce = ksAdVideoPlayConfig;
        this.f55877ls = adInteractionListener;
        this.f55879ly = C15132a.m68904cH(C15136e.m69168eO(C15134c.m69145r(adResultData))) == 1;
    }

    public C13177a(AdResultData adResultData, AlertDialogC13186d alertDialogC13186d, KsAdVideoPlayConfig ksAdVideoPlayConfig, KsInterstitialAd.AdInteractionListener adInteractionListener, boolean z) {
        this.mAdTemplateList = new ArrayList();
        this.f55880lz = true;
        this.mAdResultData = adResultData;
        this.f55876lC = z;
        this.f55878lx = alertDialogC13186d;
        this.f55873ce = ksAdVideoPlayConfig;
        this.f55877ls = adInteractionListener;
        this.f55879ly = C15132a.m68904cH(C15136e.m69168eO(C15134c.m69145r(adResultData))) == 1;
    }

    /* JADX INFO: renamed from: d */
    public final void m60178d(List<AdTemplate> list) {
        if (list == null || list.size() <= 0) {
            return;
        }
        this.mAdTemplateList.clear();
        this.mAdTemplateList.addAll(list);
    }

    /* JADX INFO: renamed from: a */
    public final void m60177a(b bVar) {
        this.f55874lA = bVar;
    }

    /* JADX INFO: renamed from: a */
    public final void m60176a(a aVar) {
        this.f55875lB = aVar;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int getCount() {
        return this.mAdTemplateList.size();
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    @NonNull
    public final Object instantiateItem(@NonNull ViewGroup viewGroup, final int i) {
        C13206c c13206c = new C13206c(viewGroup.getContext());
        viewGroup.addView(c13206c);
        c13206c.setAggregateAdView(i > 0);
        c13206c.setAdAggregateClickActionListener(new C13197c.a() { // from class: com.kwad.components.ad.interstitial.aggregate.a.1
            @Override // com.kwad.components.p890ad.interstitial.p926f.C13197c.a
            /* JADX INFO: renamed from: a */
            public final void mo60179a(long j, long j2, boolean z) {
                AdTemplate adTemplate = (AdTemplate) C13177a.this.mAdTemplateList.get(i);
                if (adTemplate == null) {
                    return;
                }
                if (i == 0 && z) {
                    C13209a.m60492eV().m60496b(adTemplate, j, j2);
                }
                if (C13177a.this.f55875lB != null) {
                    C13177a.this.f55875lB.mo60180dG();
                }
            }
        });
        if (i > 0) {
            c13206c.setAggregateShowTriggerType(8);
        }
        if (this.f55880lz) {
            c13206c.mo60194a(this.mAdResultData, this.f55878lx, this.f55873ce, this.f55877ls, i, this.f55876lC);
        } else {
            c13206c.mo60193a(this.mAdResultData, this.f55878lx, this.f55873ce, this.f55877ls, i);
        }
        b bVar = this.f55874lA;
        if (bVar != null) {
            bVar.mo60181a(c13206c, i);
        }
        return c13206c;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void destroyItem(@NonNull ViewGroup viewGroup, int i, Object obj) {
        if (obj instanceof View) {
            viewGroup.removeView((View) obj);
        }
    }
}
