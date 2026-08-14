package com.kwad.components.core.p976e.p981e;

import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.mvp.Presenter;

/* JADX INFO: renamed from: com.kwad.components.core.e.e.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13613b extends Presenter {

    /* JADX INFO: renamed from: RM */
    protected C13614c f58750RM;
    protected AdInfo mAdInfo;

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        C13614c c13614c = (C13614c) m70400SB();
        this.f58750RM = c13614c;
        this.mAdInfo = C15136e.m69168eO(c13614c.f58752RL.getAdTemplate());
    }
}
