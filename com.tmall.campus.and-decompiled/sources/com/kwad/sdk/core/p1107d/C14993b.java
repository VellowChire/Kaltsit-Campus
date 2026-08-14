package com.kwad.sdk.core.p1107d;

import android.util.Log;
import com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a;

/* JADX INFO: renamed from: com.kwad.sdk.core.d.b */
/* JADX INFO: loaded from: classes5.dex */
final class C14993b implements InterfaceC14992a {
    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: v */
    public final void mo65526v(String str, String str2) {
        if (C14994c.aSP && C14991a.f59609pe.booleanValue()) {
            Log.v(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: v */
    public final void mo65527v(String str, String str2, boolean z) {
        Log.v(str, str2);
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: d */
    public final void mo65523d(String str, String str2) {
        if (C14994c.aSP && C14991a.f59609pe.booleanValue()) {
            Log.d(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: i */
    public final void mo65525i(String str, String str2) {
        if (C14994c.aSP) {
            Log.i(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: w */
    public final void mo65528w(String str, String str2) {
        if (C14994c.aSP) {
            Log.w(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: w */
    public final void mo65529w(String str, String str2, boolean z) {
        if (z) {
            Log.w(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    /* JADX INFO: renamed from: e */
    public final void mo65524e(String str, String str2) {
        if (C14994c.aSP) {
            Log.e(str, str2);
        }
    }

    @Override // com.kwad.sdk.core.p1107d.p1108a.InterfaceC14992a
    public final void printStackTraceOnly(Throwable th) {
        if (C14994c.aSP && C14991a.f59609pe.booleanValue() && th != null) {
            th.printStackTrace();
        }
    }
}
