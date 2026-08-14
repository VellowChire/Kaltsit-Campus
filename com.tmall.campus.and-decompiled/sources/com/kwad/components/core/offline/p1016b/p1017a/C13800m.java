package com.kwad.components.core.offline.p1016b.p1017a;

import com.kwad.components.core.C13568a;
import com.kwad.components.offline.api.core.api.IOfflineCompoLogcat;
import com.kwad.sdk.core.p1107d.C14994c;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a.m */
/* JADX INFO: loaded from: classes5.dex */
final class C13800m implements IOfflineCompoLogcat {
    @Override // com.kwad.components.offline.api.core.api.IOfflineCompoLogcat
    public final boolean isLoggable() {
        return C14994c.aSP;
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    /* JADX INFO: renamed from: v */
    public final void mo64025v(String str, String str2) {
        C14994c.m68255v(str, str2);
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    /* JADX INFO: renamed from: v */
    public final void mo64026v(String str, String str2, boolean z) {
        if (z) {
            C14994c.m68243W(str, str2);
        } else {
            C14994c.m68255v(str, str2);
        }
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    /* JADX INFO: renamed from: d */
    public final void mo64021d(String str, String str2) {
        C14994c.m68247d(str, str2);
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    /* JADX INFO: renamed from: i */
    public final void mo64024i(String str, String str2) {
        C14994c.m68254i(str, str2);
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    /* JADX INFO: renamed from: w */
    public final void mo64027w(String str, String str2) {
        C14994c.m68256w(str, str2);
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    /* JADX INFO: renamed from: w */
    public final void mo64028w(String str, String str2, boolean z) {
        if (z || C13568a.f58461pe.booleanValue()) {
            C14994c.m68256w(str, str2);
        }
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    /* JADX INFO: renamed from: e */
    public final void mo64022e(String str, String str2) {
        C14994c.m68249e(str, str2);
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    /* JADX INFO: renamed from: e */
    public final void mo64023e(String str, String str2, Throwable th) {
        C14994c.m68250e(str, str2, th);
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    public final void printStackTraceOnly(Throwable th) {
        C14994c.printStackTraceOnly(th);
    }

    @Override // com.kwad.components.offline.api.core.api.ILogcat
    public final void printStackTrace(Throwable th) {
        C14994c.printStackTrace(th);
    }
}
