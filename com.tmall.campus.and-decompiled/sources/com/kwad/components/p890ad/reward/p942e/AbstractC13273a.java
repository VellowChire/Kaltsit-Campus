package com.kwad.components.p890ad.reward.p942e;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.e.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13273a implements InterfaceC13279g {
    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    public int getPriority() {
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC13279g interfaceC13279g) {
        return getPriority() - interfaceC13279g.getPriority();
    }
}
