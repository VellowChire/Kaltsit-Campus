package com.kwad.components.p890ad.reward;

import android.os.Looper;
import androidx.annotation.Nullable;
import com.kwad.components.core.playable.PlayableSource;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13282j;
import com.kwad.components.p890ad.reward.p942e.InterfaceC13286n;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15599by;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13254a {

    /* JADX INFO: renamed from: rU */
    private final Set<InterfaceC13282j> f56490rU;

    public /* synthetic */ C13254a(byte b) {
        this();
    }

    private C13254a() {
        this.f56490rU = new HashSet();
    }

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.a$a */
    public static class a {

        /* JADX INFO: renamed from: rY */
        private static final C13254a f56497rY = new C13254a(0);
    }

    /* JADX INFO: renamed from: gs */
    public static C13254a m60886gs() {
        return a.f56497rY;
    }

    /* JADX INFO: renamed from: a */
    public final void m60888a(InterfaceC13282j interfaceC13282j) {
        if (interfaceC13282j != null) {
            this.f56490rU.add(interfaceC13282j);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m60890b(InterfaceC13282j interfaceC13282j) {
        this.f56490rU.remove(interfaceC13282j);
    }

    private static boolean isMainThread() {
        return Looper.getMainLooper() == Looper.myLooper();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m60884b(PlayableSource playableSource, @Nullable InterfaceC13286n interfaceC13286n) {
        if (this.f56490rU.size() == 0) {
            return;
        }
        Iterator<InterfaceC13282j> it = this.f56490rU.iterator();
        while (it.hasNext()) {
            it.next().mo60059a(playableSource, interfaceC13286n);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m60889a(PlayableSource playableSource) {
        m60892c(playableSource, null);
    }

    /* JADX INFO: renamed from: c */
    public final void m60892c(final PlayableSource playableSource, @Nullable final InterfaceC13286n interfaceC13286n) {
        if (isMainThread()) {
            m60884b(playableSource, interfaceC13286n);
        } else {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.a.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13254a.this.m60884b(playableSource, interfaceC13286n);
                }
            });
        }
    }

    /* JADX INFO: renamed from: gt */
    public final void m60893gt() {
        if (isMainThread()) {
            m60887gu();
        } else {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.a.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13254a.this.m60893gt();
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m60891b(final PlayableSource playableSource) {
        if (isMainThread()) {
            m60885c(playableSource);
        } else {
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.a.3
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C13254a.this.m60885c(playableSource);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m60885c(PlayableSource playableSource) {
        if (this.f56490rU.size() == 0) {
            return;
        }
        Iterator<InterfaceC13282j> it = this.f56490rU.iterator();
        while (it.hasNext()) {
            it.next().mo60061dr();
        }
    }

    /* JADX INFO: renamed from: gu */
    private void m60887gu() {
        if (this.f56490rU.size() == 0) {
            return;
        }
        Iterator<InterfaceC13282j> it = this.f56490rU.iterator();
        while (it.hasNext()) {
            it.next().mo60060dq();
        }
    }
}
