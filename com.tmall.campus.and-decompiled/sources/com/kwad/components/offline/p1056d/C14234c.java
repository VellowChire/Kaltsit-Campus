package com.kwad.components.offline.p1056d;

import com.kwad.components.offline.api.obiwan.IObiwanLogcat;
import com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a;

/* JADX INFO: renamed from: com.kwad.components.offline.d.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14234c implements InterfaceC14992a {
    private final IObiwanLogcat axS;

    public C14234c(IObiwanLogcat iObiwanLogcat) {
        this.axS = iObiwanLogcat;
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: v */
    public final void mo65526v(String str, String str2) {
        this.axS.mo64025v(str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: v */
    public final void mo65527v(String str, String str2, boolean z) {
        this.axS.mo64026v(str, str2, true);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: d */
    public final void mo65523d(String str, String str2) {
        this.axS.mo64021d(str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: i */
    public final void mo65525i(String str, String str2) {
        this.axS.mo64024i(str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: w */
    public final void mo65528w(String str, String str2) {
        this.axS.mo64027w(str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: w */
    public final void mo65529w(String str, String str2, boolean z) {
        this.axS.mo64028w(str, str2, z);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: e */
    public final void mo65524e(String str, String str2) {
        this.axS.mo64022e(str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    public final void printStackTraceOnly(Throwable th) {
        this.axS.printStackTraceOnly(th);
    }
}
