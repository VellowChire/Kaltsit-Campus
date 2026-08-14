package com.kwad.components.p890ad.p894c;

import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.kwad.components.core.p1005n.AbstractC13776d;
import com.kwad.components.offline.api.p1051tk.model.StyleTemplate;
import com.kwad.components.p890ad.p894c.C13042b;
import com.kwad.components.p890ad.p894c.p898d.C13051c;
import com.kwad.components.p890ad.p894c.p899e.C13053a;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.api.KsAdVideoPlayConfig;
import com.kwad.sdk.api.KsBannerAd;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.helper.C15134c;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdMatrixInfo;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import com.kwad.sdk.mvp.Presenter;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.c.i */
/* JADX INFO: loaded from: classes5.dex */
public final class C13059i extends AbstractC13776d<C13042b> {

    /* JADX INFO: renamed from: bS */
    private KsAdVideoPlayConfig f55077bS;

    /* JADX INFO: renamed from: bT */
    private List<AdTemplate> f55078bT;

    /* JADX INFO: renamed from: bV */
    private KsBannerAd.BannerAdInteractionListener f55079bV;

    /* JADX INFO: renamed from: bW */
    private InterfaceC13048d f55080bW;
    private Context context;

    /* JADX INFO: renamed from: cp */
    private C13056f f55081cp;
    private AdInfo mAdInfo;
    private AdResultData mAdResultData;
    private SceneImpl mAdScene;
    private AdTemplate mAdTemplate;
    private long mStartRenderTime;

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: a */
    public final void mo59078a(@NonNull ViewGroup viewGroup) {
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: al */
    public final boolean mo59081al() {
        return true;
    }

    public C13059i(Context context, AdResultData adResultData, KsAdVideoPlayConfig ksAdVideoPlayConfig) {
        super(context);
        this.mStartRenderTime = -1L;
        this.context = context;
        this.mAdResultData = adResultData;
        AdTemplate adTemplateM69145r = C15134c.m69145r(adResultData);
        this.mAdTemplate = adTemplateM69145r;
        this.mAdScene = adTemplateM69145r.mAdScene;
        this.f55078bT = this.mAdResultData.getAdTemplateList();
        this.f55077bS = ksAdVideoPlayConfig;
        m63965tp();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d, com.kwad.sdk.widget.KSFrameLayout
    /* JADX INFO: renamed from: ae */
    public final void mo59080ae() {
        this.mStartRenderTime = SystemClock.elapsedRealtime();
        super.mo59080ae();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    /* JADX INFO: renamed from: am, reason: merged with bridge method [inline-methods] */
    public C13042b mo59082an() {
        C13056f c13056f = new C13056f(this.f59332oC, (int) (C14969e.m68178Kd() * 100.0f));
        this.f55081cp = c13056f;
        c13056f.m65462Aa();
        C13042b c13042b = new C13042b();
        c13042b.m59057a(this.mAdResultData);
        c13042b.m59056a(this.f55079bV);
        c13042b.setBannerUpdateAdResultDataListener(this.f55080bW);
        c13042b.mAdScene = this.mAdScene;
        c13042b.f54975bQ = (FrameLayout) findViewById(C14385R.id.ksad_banner_base_content);
        c13042b.f54982bX = m59213c(this.mAdTemplate);
        c13042b.f54978bT = this.f55078bT;
        c13042b.mContext = this.context;
        c13042b.f54977bS = this.f55077bS;
        c13042b.f54979bU = this.mStartRenderTime;
        c13042b.m59055a(new C13042b.a() { // from class: com.kwad.components.ad.c.i.1
            @Override // com.kwad.components.p890ad.p894c.C13042b.a
            /* JADX INFO: renamed from: ad */
            public final void mo59063ad() {
                C13059i.this.mPresenter.m70402a(new C13051c(), true);
            }
        });
        return c13042b;
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    @NonNull
    public final Presenter onCreatePresenter() {
        return m59210a(getContext(), this.mAdTemplate);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final void initData() {
        this.mAdInfo = C15136e.m69168eO(this.mAdTemplate);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13776d
    public final int getLayoutId() {
        return C14385R.layout.ksad_banner_base;
    }

    /* JADX INFO: renamed from: a */
    private static Presenter m59210a(Context context, AdTemplate adTemplate) {
        C15136e.m69168eO(adTemplate);
        Presenter presenter = new Presenter();
        if (C13042b.m59054a(adTemplate)) {
            presenter.m70401a(new C13053a(context));
        } else {
            presenter.m70401a(new C13051c());
        }
        return presenter;
    }

    public final void setBannerAdListener(KsBannerAd.BannerAdInteractionListener bannerAdInteractionListener) {
        this.f55079bV = bannerAdInteractionListener;
    }

    public final void setBannerUpdateAdResultDataListener(InterfaceC13048d interfaceC13048d) {
        this.f55080bW = interfaceC13048d;
    }

    /* JADX INFO: renamed from: c */
    private static StyleTemplate m59213c(AdTemplate adTemplate) {
        AdMatrixInfo.MatrixTemplate matrixTemplateM69139t = C15133b.m69139t(adTemplate, C15133b.m69114eo(adTemplate));
        StyleTemplate styleTemplate = new StyleTemplate();
        if (matrixTemplateM69139t != null) {
            styleTemplate.templateId = matrixTemplateM69139t.templateId;
            styleTemplate.templateMd5 = matrixTemplateM69139t.templateMd5;
            styleTemplate.templateUrl = matrixTemplateM69139t.templateUrl;
            styleTemplate.templateVersionCode = (int) matrixTemplateM69139t.templateVersionCode;
        }
        return styleTemplate;
    }
}
