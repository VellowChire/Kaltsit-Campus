package com.kwad.sdk.crash.report.request;

import com.kwad.components.offline.api.BuildConfig;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.crash.report.ReportEvent;
import com.kwad.sdk.crash.utils.C15321c;
import com.taobao.accs.common.Constants;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.crash.report.request.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15310a extends AbstractC15084d {
    public C15310a(List<ReportEvent> list) {
        ReportEvent.StatPackage statPackage;
        ReportEvent.CustomStatEvent customStatEvent;
        putBody(Constants.KEY_EVENT_LIST, list);
        if (C15321c.m69821b(list) || list.get(0) == null || (statPackage = list.get(0).statPackage) == null || (customStatEvent = statPackage.customStatEvent) == null || !"perf-block".equals(customStatEvent.key)) {
            return;
        }
        putBody("versionForKeep", ExceptionMessage.getSdkCrashVersionName(BuildConfig.VERSION_NAME, 1));
    }

    @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
    public String getUrl() {
        return C15352i.m69958ET();
    }
}
