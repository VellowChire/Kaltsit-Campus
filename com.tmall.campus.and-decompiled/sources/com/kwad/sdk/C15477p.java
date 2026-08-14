package com.kwad.sdk;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.model.SDKInitMsg;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import com.kwai.adclient.kscommerciallogger.model.C15673a;
import com.kwai.adclient.kscommerciallogger.model.C15676d;

/* JADX INFO: renamed from: com.kwad.sdk.p */
/* JADX INFO: loaded from: classes5.dex */
public final class C15477p {
    private static int aGM;

    /* JADX INFO: renamed from: ap */
    public static void m70460ap(long j) {
        final long jCurrentTimeMillis = j > 0 ? System.currentTimeMillis() - j : -1L;
        aGM++;
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.p.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66780a(ILoggerReporter.Category.APM_LOG, C15673a.buy, new SDKInitMsg().setLaunchIntervalTime(jCurrentTimeMillis).setInitCount(C15477p.aGM).setInitStatus(0));
            }
        });
    }

    /* JADX INFO: renamed from: aq */
    public static void m70461aq(final long j) {
        if (j > 10000) {
            j = -1;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.p.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66780a(ILoggerReporter.Category.APM_LOG, C15673a.buy, new SDKInitMsg().setTotalDurationTime(j).setInitCount(C15477p.aGM).setInitStatus(1));
            }
        });
    }

    /* JADX INFO: renamed from: ar */
    public static void m70462ar(final long j) {
        if (j > 10000) {
            j = -1;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.p.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66780a(ILoggerReporter.Category.APM_LOG, C15673a.buy, new SDKInitMsg().setTotalDurationTime(j).setInitCount(C15477p.aGM).setInitStatus(6));
            }
        });
    }

    /* JADX INFO: renamed from: as */
    public static void m70463as(final long j) {
        if (j > 10000) {
            j = -1;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.p.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66780a(ILoggerReporter.Category.APM_LOG, C15673a.buy, new SDKInitMsg().setTotalDurationTime(j).setInitCount(C15477p.aGM).setInitStatus(3));
            }
        });
    }

    /* JADX INFO: renamed from: at */
    public static void m70464at(final long j) {
        if (j > 10000) {
            j = -1;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.p.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66780a(ILoggerReporter.Category.APM_LOG, C15673a.buy, new SDKInitMsg().setTotalDurationTime(j).setInitCount(C15477p.aGM).setInitStatus(4));
            }
        });
    }

    /* JADX INFO: renamed from: au */
    public static void m70465au(final long j) {
        if (j > 10000) {
            j = -1;
        }
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.p.6
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66780a(ILoggerReporter.Category.APM_LOG, C15673a.buy, new SDKInitMsg().setTotalDurationTime(j).setInitCount(C15477p.aGM).setInitStatus(5));
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m70459a(final C15676d c15676d, final String str) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.p.7
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66780a(ILoggerReporter.Category.ERROR_LOG, c15676d, new SDKInitMsg().setInitCount(C15477p.aGM).setErrorReason(str).setInitStatus(2));
            }
        });
    }
}
