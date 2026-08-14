package com.kwad.components.p890ad.reward.p948k;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14046am;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p947j.C13302b;
import com.kwad.sdk.core.adlog.p1103c.C14554b;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C13324p extends C14046am {

    /* JADX INFO: renamed from: Cc */
    private long f56782Cc;

    /* JADX INFO: renamed from: Cd */
    private String f56783Cd;

    /* JADX INFO: renamed from: ua */
    private WeakReference<C13290g> f56784ua;

    public C13324p(C13290g c13290g, String str, long j, C15229b c15229b) {
        super(c15229b);
        this.f56783Cd = str;
        this.f56782Cc = j;
        if (c13290g != null) {
            this.f56784ua = new WeakReference<>(c13290g);
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.C14046am
    /* JADX INFO: renamed from: b */
    public final void mo61224b(boolean z, AdTemplate adTemplate, @Nullable JSONObject jSONObject, @Nullable C14554b c14554b) {
        C13302b.m61172a(z, adTemplate, null, c14554b);
    }

    @Override // com.kwad.components.core.webview.jshandler.C14046am
    /* JADX INFO: renamed from: a */
    public final void mo61222a(@NonNull C14046am.b bVar) {
        if (m61221b(bVar)) {
            return;
        }
        super.mo61222a(bVar);
    }

    /* JADX INFO: renamed from: b */
    private boolean m61221b(C14046am.b bVar) {
        WeakReference<C13290g> weakReference;
        if (bVar.getActionType() != 140 || !C14969e.m68094FZ() || !m61220ab(bVar.m65061yv()) || (weakReference = this.f56784ua) == null || weakReference.get() == null) {
            return false;
        }
        final C13290g c13290g = this.f56784ua.get();
        C15599by.runOnUiThreadDelay(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.k.p.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                c13290g.m61042E(C13324p.this.f56783Cd);
            }
        }, 1500L);
        return true;
    }

    /* JADX INFO: renamed from: ab */
    private static boolean m61220ab(String str) {
        try {
            return new JSONObject(str).optInt("elementType") == 18;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.C14046am
    /* JADX INFO: renamed from: a */
    public final void mo61223a(C14554b c14554b) {
        super.mo61223a(c14554b);
        WeakReference<C13290g> weakReference = this.f56784ua;
        if (weakReference != null && weakReference.get() != null) {
            c14554b.m67222aC(this.f56784ua.get().f56633sz.getPlayDuration());
            return;
        }
        long j = this.f56782Cc;
        if (j > 0) {
            c14554b.m67222aC(j);
        }
    }
}
