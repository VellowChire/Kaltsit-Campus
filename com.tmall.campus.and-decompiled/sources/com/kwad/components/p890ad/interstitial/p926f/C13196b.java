package com.kwad.components.p890ad.interstitial.p926f;

import com.kwad.sdk.mvp.Presenter;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.interstitial.f.b */
/* JADX INFO: loaded from: classes5.dex */
public class C13196b extends Presenter {

    /* JADX INFO: renamed from: mN */
    public C13197c f55998mN;

    @Override // com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public void mo59127ay() {
        super.mo59127ay();
        this.f55998mN = (C13197c) m70400SB();
    }

    /* JADX INFO: renamed from: dY */
    public void mo60324dY() {
        List<Presenter> listM70399SA = m70399SA();
        if (listM70399SA == null) {
            return;
        }
        for (Presenter presenter : listM70399SA) {
            if (presenter instanceof C13196b) {
                ((C13196b) presenter).mo60324dY();
            }
        }
    }

    /* JADX INFO: renamed from: dZ */
    public void mo60325dZ() {
        List<Presenter> listM70399SA = m70399SA();
        if (listM70399SA == null) {
            return;
        }
        for (Presenter presenter : listM70399SA) {
            if (presenter instanceof C13196b) {
                ((C13196b) presenter).mo60325dZ();
            }
        }
    }
}
