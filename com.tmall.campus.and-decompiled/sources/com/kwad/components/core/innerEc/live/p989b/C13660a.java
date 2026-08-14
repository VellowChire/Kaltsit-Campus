package com.kwad.components.core.innerEc.live.p989b;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.innerEc.C13637f;
import com.kwad.components.core.innerEc.live.config.C13687b;
import com.kwad.components.core.innerEc.live.end.C13704b;
import com.kwad.components.core.innerEc.live.p989b.p990a.C13662b;
import com.kwad.components.core.innerEc.live.p989b.p991b.C13663a;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13664a;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13665b;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13666c;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13667d;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13668e;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13669f;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13670g;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13671h;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13672i;
import com.kwad.components.core.innerEc.live.p989b.p992c.C13673j;
import com.kwad.components.core.innerEc.live.p993c.C13680a;
import com.kwad.components.core.innerEc.live.p994d.C13698b;
import com.kwad.components.core.innerEc.live.p999i.C13718e;
import com.kwad.components.core.innerEc.live.slide.LiveDetailActivity;
import com.kwad.components.core.innerEc.live.video.p1000a.C13725b;
import com.kwad.components.core.innerEc.logger.C13753a;
import com.kwad.components.core.p1005n.AbstractC13775c;
import com.kwad.components.core.p974c.C13579f;
import com.kwad.components.core.widget.p1048a.C14204b;
import com.kwad.components.offline.api.core.adInnerEc.fullAdLive.ILiveBindOwner;
import com.kwad.sdk.C14385R;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdResultData;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.scene.URLPackage;
import com.kwad.sdk.mvp.Presenter;
import com.kwad.sdk.utils.C15548ac;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.b.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13660a extends AbstractC13775c {

    /* JADX INFO: renamed from: Uy */
    private int f58881Uy = 0;

    /* JADX INFO: renamed from: Uz */
    private String f58882Uz;
    private AdResultData mAdResultData;
    private AdTemplate mAdTemplate;

    public C13660a() {
        setRetainInstance(true);
    }

    /* JADX INFO: renamed from: iH */
    public final AdResultData m63500iH() {
        return this.mAdResultData;
    }

    @Override // com.kwad.components.core.proxy.C13918h, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.mAdResultData = C13579f.m63023oU().m63025d(getArguments().getInt(LiveDetailActivity.KEY_AD_RESULT_CACHE_IDX, 0), true);
        C14994c.m68247d("LiveDetailFragment", this + "onCreate:" + this.mAdResultData);
        AdResultData adResultData = this.mAdResultData;
        if (adResultData == null) {
            C14994c.m68247d("LiveDetailFragment", this + "onViewCreated: mAdResultData is null");
            return;
        }
        AdTemplate firstAdTemplate = adResultData.getFirstAdTemplate();
        this.mAdTemplate = firstAdTemplate;
        C13753a.m63909aT(firstAdTemplate);
    }

    @Override // com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        C14994c.m68247d("LiveDetailFragment", this + "onViewCreated:" + bundle);
        if (getArguments() == null) {
            C14994c.m68249e("LiveDetailFragment", "bundle is null");
            return;
        }
        AdTemplate adTemplate = this.mAdTemplate;
        if (adTemplate == null) {
            C14994c.m68247d("LiveDetailFragment", this + "onViewCreated: mAdTemplate is null");
            return;
        }
        this.f58882Uz = C13718e.m63765g(adTemplate, this.f58881Uy);
        C13753a.m63910aU(this.mAdTemplate);
        super.onViewCreated(view, bundle);
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13775c, com.kwad.sdk.api.core.fragment.KsFragment, com.kwad.sdk.api.core.fragment.AbstractIFragmentLifecycle, com.kwad.sdk.api.core.fragment.IFragmentLifecycle
    public final void onDestroyView() {
        super.onDestroyView();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13775c
    public final void onActivityDestroy() {
        super.onActivityDestroy();
        C14994c.m68247d("LiveDetailFragment", this + "onActivityDestroy:");
        this.mPresenter = null;
    }

    @Override // com.kwad.components.core.proxy.C13918h
    /* JADX INFO: renamed from: rI */
    public final int mo63501rI() {
        return C14385R.layout.ksad_live_play_fragment_layout;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.p1005n.AbstractC13775c
    /* JADX INFO: renamed from: rJ, reason: merged with bridge method [inline-methods] */
    public C13662b mo63499an() {
        C13662b c13662b = new C13662b();
        ILiveBindOwner iLiveBindOwnerM63450a = C13637f.m63450a(getActivity().getApplication(), this.f58882Uz, m63498rK(), new C13663a());
        c13662b.f58889UD = iLiveBindOwnerM63450a;
        c13662b.mAdResultData = this.mAdResultData;
        c13662b.f58888UC = this;
        c13662b.f58902UR = new C13698b();
        C14994c.m68247d("LiveDetailFragment", "jky onCreateCallerContext: callerContext.mTKLoadObserve is: " + c13662b.f58902UR);
        if (iLiveBindOwnerM63450a != null) {
            c13662b.f58894UI = new C13725b(iLiveBindOwnerM63450a.getLivePlayer());
            c13662b.f58893UH = iLiveBindOwnerM63450a.getLongConnection();
        }
        c13662b.f58896UK = new C13704b();
        c13662b.f58893UH.init();
        c13662b.f58891UF = new C13687b(this.mAdTemplate);
        c13662b.f58892UG = new C13704b();
        c13662b.f58890UE = new C14204b(this, this.f59381oC, 70);
        c13662b.mAdTemplate = this.mAdTemplate;
        c13662b.f58895UJ = new C13680a(getActivity(), c13662b);
        return c13662b;
    }

    /* JADX INFO: renamed from: rK */
    private String m63498rK() {
        JSONObject jSONObject = new JSONObject();
        C15548ac.putValue(jSONObject, URLPackage.KEY_AUTHOR_ID, C13718e.m63763aN(this.mAdTemplate));
        return jSONObject.toString();
    }

    @Override // com.kwad.components.core.p1005n.AbstractC13775c
    @NonNull
    public final Presenter onCreatePresenter() {
        C14994c.m68247d("LiveDetailFragment", this + "onCreatePresenter:");
        Presenter presenter = new Presenter();
        presenter.m70401a(new C13668e());
        presenter.m70401a(new C13667d());
        presenter.m70401a(new C13672i());
        presenter.m70401a(new C13665b());
        presenter.m70401a(new C13666c());
        presenter.m70401a(new C13670g());
        presenter.m70401a(new C13671h());
        presenter.m70401a(new C13664a());
        presenter.m70401a(new C13673j());
        presenter.m70401a(new C13669f());
        return presenter;
    }
}
