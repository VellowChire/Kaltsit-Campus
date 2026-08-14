package com.kwad.components.p890ad.adbit;

import android.os.SystemClock;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;

/* JADX INFO: renamed from: com.kwad.components.ad.adbit.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13022c {
    /* JADX INFO: renamed from: a */
    public static void m59015a(boolean z, boolean z2) {
        int i = z2 ? 1 : 2;
        try {
            C13023d c13023dM59016R = C13023d.m59016R();
            c13023dM59016R.f54953bG = i;
            c13023dM59016R.f54955bI = z ? AbstractC3792c.f5671c : AbstractC3792c.f5672d;
            m59014a(c13023dM59016R);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m59013a(long j, boolean z, boolean z2) {
        int i = z2 ? 1 : 2;
        try {
            C13023d c13023dM59017S = C13023d.m59017S();
            c13023dM59017S.f54953bG = i;
            c13023dM59017S.f54954bH = SystemClock.elapsedRealtime() - j;
            c13023dM59017S.f54955bI = z ? AbstractC3792c.f5671c : AbstractC3792c.f5672d;
            m59014a(c13023dM59017S);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m59014a(final C13023d c13023d) {
        GlobalThreadPools.m69226Oi().execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.adbit.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66831z(c13023d);
            }
        });
    }
}
