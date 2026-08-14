package com.kwad.components.p890ad.reward.presenter;

import androidx.annotation.Nullable;
import com.kwad.components.core.p1001j.C13761a;
import com.kwad.components.core.p1001j.C13763c;
import com.kwad.sdk.core.local.C15069a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15133b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.internal.api.SceneImpl;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C13412g extends C13385b implements C13761a.a {
    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        boolean zM68550LZ = C15069a.m68550LZ();
        C14994c.m68247d("RewardInnerAdLoadPresenter", "onBind localCheckResult: " + zM68550LZ);
        SceneImpl sceneImpl = this.mAdTemplate.mAdScene;
        if (sceneImpl == null || !zM68550LZ) {
            return;
        }
        C13761a.m63945a(sceneImpl, this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    public final void onError(int i, String str) {
        List<C13761a.a> listM61092hd = this.f57143uj.m61092hd();
        if (listM61092hd != null) {
            Iterator<C13761a.a> it = listM61092hd.iterator();
            while (it.hasNext()) {
                it.next().onError(i, str);
            }
        }
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    public final void onRequestResult(int i) {
        List<C13761a.a> listM61092hd = this.f57143uj.m61092hd();
        if (listM61092hd != null) {
            Iterator<C13761a.a> it = listM61092hd.iterator();
            while (it.hasNext()) {
                it.next().onRequestResult(i);
            }
        }
    }

    @Override // com.kwad.components.core.p1001j.C13761a.a
    /* JADX INFO: renamed from: e */
    public final void mo60131e(@Nullable List<C13763c> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        C14994c.m68247d("RewardInnerAdLoadPresenter", "onInnerAdLoad: " + list.size());
        AdTemplate adTemplate = list.get(0).getAdTemplate();
        boolean zM69052df = C15133b.m69052df(adTemplate);
        List<C13761a.a> listM61092hd = this.f57143uj.m61092hd();
        if (zM69052df) {
            C15069a.m68559g(C15133b.m69049dc(adTemplate), C15133b.m69050dd(adTemplate));
            if (listM61092hd != null) {
                Iterator<C13761a.a> it = listM61092hd.iterator();
                while (it.hasNext()) {
                    it.next().mo60131e(list);
                }
            }
        }
    }
}
