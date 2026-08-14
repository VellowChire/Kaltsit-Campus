package com.kwad.sdk.core.network;

import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15081c {
    public int aSW = -1;
    public Exception aSX;
    public String aSY;
    public int code;

    /* JADX INFO: renamed from: Mf */
    public final boolean m68624Mf() {
        return this.code == 200;
    }

    @NonNull
    public final String toString() {
        return "BaseResponse{code=" + this.code + ", rawCode=" + this.aSW + ", rawException=" + this.aSX + ", body='" + this.aSY + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
