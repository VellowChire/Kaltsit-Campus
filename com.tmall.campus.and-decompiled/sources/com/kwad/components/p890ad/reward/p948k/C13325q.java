package com.kwad.components.p890ad.reward.p948k;

import android.content.DialogInterface;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.p976e.p980d.C13606a;
import com.kwad.components.core.p976e.p980d.C13609d;
import com.kwad.components.core.webview.jshandler.C14095z;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p940c.C13262a;
import com.kwad.components.p890ad.reward.p940c.C13263b;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.core.webview.C15229b;
import com.kwad.sdk.core.webview.p1139d.p1140a.InterfaceC15249a;
import com.kwad.sdk.core.webview.p1139d.p1141b.C15252a;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.k.q */
/* JADX INFO: loaded from: classes5.dex */
public final class C13325q extends C14095z {

    /* JADX INFO: renamed from: Cf */
    private WeakReference<C13290g> f56787Cf;

    /* JADX INFO: renamed from: zV */
    private long f56788zV;

    public C13325q(@NonNull C15229b c15229b, @Nullable C13609d c13609d, @Nullable C13290g c13290g, long j, @Nullable InterfaceC15249a interfaceC15249a, @Nullable DialogInterface.OnDismissListener onDismissListener) {
        super(c15229b, c13609d, interfaceC15249a, onDismissListener);
        this.f56788zV = j;
        if (c13290g != null) {
            this.f56787Cf = new WeakReference<>(c13290g);
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.C14095z
    /* JADX INFO: renamed from: kN */
    public final void mo61226kN() {
        super.mo61226kN();
        if (this.apJ != null) {
            C13262a.m60954ih().m60959e(this.apJ.getAdTemplate(), C13263b.STATUS_NONE);
        }
    }

    @Override // com.kwad.components.core.webview.jshandler.C14095z
    /* JADX INFO: renamed from: a */
    public final C13606a.a mo61225a(C13606a.a aVar, C15252a c15252a, AdTemplate adTemplate) {
        long playDuration;
        WeakReference<C13290g> weakReference = this.f56787Cf;
        if (weakReference != null && weakReference.get() != null) {
            playDuration = this.f56787Cf.get().f56633sz.getPlayDuration();
        } else {
            playDuration = this.f56788zV;
            if (playDuration <= 0) {
                playDuration = 0;
            }
        }
        return super.mo61225a(aVar, c15252a, adTemplate).m63199E(playDuration);
    }
}
