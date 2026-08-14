package com.kwad.components.p890ad.reward;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.core.webview.C14013a;
import com.kwad.components.core.webview.jshandler.C14079j;
import com.kwad.components.core.webview.jshandler.InterfaceC14085p;
import com.kwad.components.p890ad.p932l.C13221b;
import com.kwad.components.p890ad.reward.monitor.C13350d;
import com.kwad.components.p890ad.reward.p940c.C13262a;
import com.kwad.components.p890ad.reward.p940c.C13263b;
import com.kwad.components.p890ad.reward.p940c.C13267f;
import com.kwad.components.p890ad.reward.p940c.InterfaceC13265d;
import com.kwad.components.p890ad.reward.p946i.C13299b;
import com.kwad.components.p890ad.reward.p948k.C13324p;
import com.kwad.sdk.core.response.model.AdTemplate;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.j */
/* JADX INFO: loaded from: classes5.dex */
public final class C13300j extends C13221b {

    /* JADX INFO: renamed from: tZ */
    @Nullable
    private InterfaceC13265d f56747tZ;

    /* JADX INFO: renamed from: ua */
    private WeakReference<C13290g> f56748ua;

    public C13300j(C13290g c13290g, @Nullable JSONObject jSONObject, @Nullable String str) {
        super(jSONObject, null);
        this.f56748ua = new WeakReference<>(c13290g);
    }

    /* JADX INFO: renamed from: a */
    public final void m61165a(@Nullable InterfaceC13265d interfaceC13265d) {
        this.f56747tZ = interfaceC13265d;
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: gH */
    public final void mo60609gH() {
        WeakReference<C13290g> weakReference = this.f56748ua;
        C13350d.m61335a(this.mAdTemplate, (weakReference != null ? weakReference.get() : null) != null, "end_card");
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: gI */
    public final void mo60610gI() {
        WeakReference<C13290g> weakReference = this.f56748ua;
        boolean z = (weakReference != null ? weakReference.get() : null) != null;
        AdTemplate adTemplate = this.mAdTemplate;
        C13350d.m61336a(adTemplate, z, "end_card", mo60595O(adTemplate));
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: gJ */
    public final void mo60611gJ() {
        WeakReference<C13290g> weakReference = this.f56748ua;
        boolean z = (weakReference != null ? weakReference.get() : null) != null;
        AdTemplate adTemplate = this.mAdTemplate;
        C13350d.m61337a(adTemplate, z, "end_card", mo60595O(adTemplate), System.currentTimeMillis() - getLoadTime());
    }

    @Override // com.kwad.components.p890ad.p932l.C13221b
    /* JADX INFO: renamed from: a */
    public final void mo60601a(C14013a c14013a) {
        super.mo60601a(c14013a);
        c14013a.m64923a(new C13299b(this.f56216ff.getContext(), this.mAdTemplate, PlayableSource.ENDCARD_CLICK));
        c14013a.m64923a(new C13267f(new InterfaceC13265d() { // from class: com.kwad.components.ad.reward.j.1
            @Override // com.kwad.components.p890ad.reward.p940c.InterfaceC13265d
            /* JADX INFO: renamed from: a */
            public final void mo60872a(C13263b c13263b) {
                if (C13300j.this.f56747tZ != null) {
                    C13300j.this.f56747tZ.mo60872a(c13263b);
                }
            }
        }));
        c14013a.m64923a(new C14079j(new InterfaceC14085p() { // from class: com.kwad.components.ad.reward.j.2
            @Override // com.kwad.components.core.webview.jshandler.InterfaceC14085p
            /* JADX INFO: renamed from: a */
            public final void mo60733a(C14079j c14079j, String str) {
                if (TextUtils.equals(str, "getExtraReward")) {
                    c14079j.m65121a(C13262a.m60954ih().m60960ii());
                }
            }
        }));
        WeakReference<C13290g> weakReference = this.f56748ua;
        c14013a.m64924b(new C13324p(weakReference != null ? weakReference.get() : null, "native_id", -1L, this.f56217fi));
    }
}
