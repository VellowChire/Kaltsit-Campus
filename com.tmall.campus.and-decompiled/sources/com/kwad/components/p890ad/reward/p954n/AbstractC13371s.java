package com.kwad.components.p890ad.reward.p954n;

import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.IdRes;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.n.s */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13371s extends AbstractC13356d {

    /* JADX INFO: renamed from: wT */
    protected ViewGroup f57118wT;

    /* JADX INFO: renamed from: a */
    public final void m61503a(ViewGroup viewGroup, @IdRes int i, @IdRes int i2) {
        if (this.f57118wT != null) {
            return;
        }
        ViewStub viewStub = (ViewStub) viewGroup.findViewById(i);
        if (viewStub != null) {
            this.f57118wT = (ViewGroup) viewStub.inflate();
        } else {
            this.f57118wT = (ViewGroup) viewGroup.findViewById(i2);
        }
    }

    @Override // com.kwad.components.p890ad.reward.p954n.AbstractC13356d
    /* JADX INFO: renamed from: ib */
    public ViewGroup mo60933ib() {
        return this.f57118wT;
    }
}
