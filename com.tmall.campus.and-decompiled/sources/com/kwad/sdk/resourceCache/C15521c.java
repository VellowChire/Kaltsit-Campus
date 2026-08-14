package com.kwad.sdk.resourceCache;

import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.resourceCache.model.WarmUpReportMessage;
import com.kwad.sdk.resourceCache.model.WarmUpResponse;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15621i;
import com.kwai.adclient.kscommerciallogger.model.C15673a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.resourceCache.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15521c {
    /* JADX INFO: renamed from: b */
    public static void m70647b(final WarmUpResponse.ResourceItem resourceItem, final int i) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.resourceCache.c.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66799d((AbstractC14472a) new WarmUpReportMessage().setDownloadStatus(1).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url), false);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public static void m70648c(final WarmUpResponse.ResourceItem resourceItem, final int i) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.resourceCache.c.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66799d((AbstractC14472a) new WarmUpReportMessage().setDownloadStatus(4).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url), false);
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public static void m70649d(final WarmUpResponse.ResourceItem resourceItem, final int i) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.resourceCache.c.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66799d((AbstractC14472a) new WarmUpReportMessage().setDownloadStatus(2).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url), false);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m70643a(final WarmUpResponse.ResourceItem resourceItem, final int i, int i2, final String str) {
        final int i3 = 0;
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.resourceCache.c.4
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66799d((AbstractC14472a) new WarmUpReportMessage().setDownloadStatus(3).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url).setErrorCode(i3).setErrorMsg(str), true);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m70644a(final WarmUpResponse.ResourceItem resourceItem, final int i, final String str) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.resourceCache.c.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66799d((AbstractC14472a) new WarmUpReportMessage().setDownloadStatus(5).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url).setZipFileMd5(str), false);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m70645a(final WarmUpResponse.ResourceItem resourceItem, final int i, final String str, final int i2) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.resourceCache.c.6
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C14471c.m66799d((AbstractC14472a) new WarmUpReportMessage().setDownloadStatus(6).setResourceType(i).setResourceKey(resourceItem.resourceKey).setUrl(resourceItem.url).setZipFileMd5(str).setErrorCode(i2), true);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m70646a(final List<WarmUpResponse.ResourceItem> list, final List<WarmUpResponse.ResourceItem> list2, final int i) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.resourceCache.c.7
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                try {
                    C14471c.m66792b(ILoggerReporter.Category.APM_LOG, C15673a.buy, new WarmUpReportMessage().setFreeDisk(i).setConfigItems(C15548ac.m70812Y(new ArrayList(list)).toString()).setLocalItems(C15548ac.m70812Y(new ArrayList(list2)).toString()));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        });
    }
}
