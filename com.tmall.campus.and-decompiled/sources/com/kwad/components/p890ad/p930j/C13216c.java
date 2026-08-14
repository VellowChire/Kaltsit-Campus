package com.kwad.components.p890ad.p930j;

import android.content.Context;
import androidx.annotation.Nullable;
import com.kwad.components.core.offline.p1008a.p1011c.InterfaceC13780a;
import com.kwad.components.offline.api.core.adlive.IAdLiveOfflineView;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.ad.j.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C13216c {
    @Nullable
    /* JADX INFO: renamed from: a */
    public static IAdLiveOfflineView m60546a(InterfaceC13780a interfaceC13780a, Context context, int i) {
        try {
            return interfaceC13780a.getView(context, i);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
            ServiceProvider.reportSdkCaughtException(th);
            return null;
        }
    }
}
