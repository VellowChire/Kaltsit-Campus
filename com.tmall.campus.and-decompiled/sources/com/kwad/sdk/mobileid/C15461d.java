package com.kwad.sdk.mobileid;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.sdk.mobileid.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15461d {
    private String biV;
    private String errorReason;
    private boolean success;

    public C15461d(boolean z, String str) {
        this.success = z;
        this.errorReason = str;
    }

    public final boolean isSuccess() {
        return this.success;
    }

    /* JADX INFO: renamed from: Sm */
    public final String m70379Sm() {
        return this.errorReason;
    }

    /* JADX INFO: renamed from: Sn */
    public final String m70380Sn() {
        return this.biV;
    }

    /* JADX INFO: renamed from: hb */
    public final void m70381hb(String str) {
        this.biV = str;
    }

    public final String toString() {
        return "UaidErrorReason{success=" + this.success + ", errorReason='" + this.errorReason + DinamicTokenizer.TokenSQ + ", extraErrorMsg='" + this.biV + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
