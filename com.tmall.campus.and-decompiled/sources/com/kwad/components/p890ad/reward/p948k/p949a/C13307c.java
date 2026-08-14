package com.kwad.components.p890ad.reward.p948k.p949a;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14079j;
import com.kwad.components.core.webview.jshandler.InterfaceC14085p;
import com.kwad.components.core.webview.tachikoma.C14177i;
import com.kwad.components.core.webview.tachikoma.p1045d.C14160c;
import com.kwad.components.p890ad.reward.p940c.C13262a;
import com.kwad.components.p890ad.reward.p940c.C13263b;
import com.kwad.components.p890ad.reward.p940c.C13267f;
import com.kwad.components.p890ad.reward.p940c.InterfaceC13265d;
import com.kwad.sdk.components.InterfaceC14529t;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13307c extends C14160c implements InterfaceC13309e {

    /* JADX INFO: renamed from: Cl */
    private C13305a f56761Cl;

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a
    /* JADX INFO: renamed from: jk */
    public final C14177i mo61194jk() {
        this.f56761Cl = (C13305a) this.auC;
        return new C13308d(this.f56761Cl.m61184kO(), this.f56761Cl.f59500Cj, getContext());
    }

    /* JADX INFO: renamed from: a */
    public final void m61193a(C13263b c13263b) {
        C13305a c13305a = this.f56761Cl;
        if (c13305a != null) {
            c13305a.m61183b(c13263b);
        }
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59201a(@Nullable C15252a c15252a) {
        super.mo59201a(c15252a);
        C13305a c13305a = this.f56761Cl;
        if (c13305a == null || c13305a.m61184kO() == null) {
            return;
        }
        this.f56761Cl.m61184kO().f56632sy.mo60066dc();
    }

    @Override // com.kwad.components.core.webview.tachikoma.p1045d.AbstractC14158a, com.kwad.components.core.webview.tachikoma.InterfaceC14178j
    /* JADX INFO: renamed from: a */
    public final void mo59192a(InterfaceC14529t interfaceC14529t, C15229b c15229b) {
        super.mo59192a(interfaceC14529t, c15229b);
        interfaceC14529t.mo65540c(new C13267f(new InterfaceC13265d() { // from class: com.kwad.components.ad.reward.k.a.c.1
            @Override // com.kwad.components.p890ad.reward.p940c.InterfaceC13265d
            /* JADX INFO: renamed from: a */
            public final void mo60872a(C13263b c13263b) {
                C14994c.m68247d("RewardTKDialogFragmentPresenter", "onUpdateExtraReward : " + c13263b.m60962ik());
                C13307c.this.m61193a(c13263b);
            }
        }));
        interfaceC14529t.mo65540c(new C14079j(new InterfaceC14085p() { // from class: com.kwad.components.ad.reward.k.a.c.2
            @Override // com.kwad.components.core.webview.jshandler.InterfaceC14085p
            /* JADX INFO: renamed from: a */
            public final void mo60733a(C14079j c14079j, String str) {
                if (TextUtils.equals(str, "getExtraReward")) {
                    c14079j.m65121a(C13262a.m60954ih().m60960ii());
                    C13262a.m60954ih().m60957a(c14079j);
                }
            }
        }));
    }
}
