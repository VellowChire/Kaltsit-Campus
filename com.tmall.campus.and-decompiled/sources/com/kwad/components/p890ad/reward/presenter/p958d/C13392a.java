package com.kwad.components.p890ad.reward.presenter.p958d;

import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.p890ad.reward.C13254a;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13279g;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.components.p890ad.reward.presenter.C13385b;
import com.kwad.components.p890ad.reward.presenter.p958d.p960b.InterfaceC13399c;
import com.kwad.components.p890ad.reward.presenter.p958d.p960b.ViewOnClickListenerC13397a;
import com.kwad.components.p890ad.reward.presenter.p958d.p960b.ViewOnClickListenerC13398b;
import com.kwad.components.p890ad.reward.presenter.p958d.p960b.ViewOnClickListenerC13400d;
import com.kwad.sdk.mvp.Presenter;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.presenter.d.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13392a extends C13385b implements InterfaceC13279g, InterfaceC13282j {
    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: a */
    public final void mo60059a(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dq */
    public final void mo60060dq() {
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    public final int getPriority() {
        return 0;
    }

    public C13392a() {
        mo60055dz();
    }

    /* JADX INFO: renamed from: dz */
    public void mo60055dz() {
        m70401a(new ViewOnClickListenerC13400d());
        m70401a(new ViewOnClickListenerC13397a());
        m70401a(new ViewOnClickListenerC13398b());
    }

    @Override // com.kwad.components.p890ad.reward.presenter.C13385b, com.kwad.sdk.mvp.Presenter
    /* JADX INFO: renamed from: ay */
    public final void mo59127ay() {
        super.mo59127ay();
        m61611ds();
    }

    /* JADX INFO: renamed from: ds */
    private void m61611ds() {
        this.f57143uj.m61068b(this);
        C13254a.m60886gs().m60888a(this);
    }

    @Override // com.kwad.sdk.mvp.Presenter
    public final void onUnbind() {
        super.onUnbind();
        this.f57143uj.m61077c(this);
        C13254a.m60886gs().m60890b(this);
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13279g
    /* JADX INFO: renamed from: dd */
    public final void mo59968dd() {
        m61612fh();
    }

    /* JADX INFO: renamed from: fh */
    private void m61612fh() {
        List<Presenter> listM70399SA = m70399SA();
        if (listM70399SA == null) {
            return;
        }
        for (Object obj : listM70399SA) {
            if (obj instanceof InterfaceC13399c) {
                ((InterfaceC13399c) obj).mo61657ka();
            }
        }
    }

    @Override // com.kwad.components.p890ad.reward.p942e.InterfaceC13282j
    /* JADX INFO: renamed from: dr */
    public final void mo60061dr() {
        m61612fh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(InterfaceC13279g interfaceC13279g) {
        return getPriority() - interfaceC13279g.getPriority();
    }
}
