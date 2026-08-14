package com.kwad.sdk.core.imageloader.core.assist;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes5.dex */
public class FailReason {
    private final Throwable cause;
    private final FailType type;

    public enum FailType {
        IO_ERROR,
        DECODING_ERROR,
        NETWORK_DENIED,
        OUT_OF_MEMORY,
        UNKNOWN
    }

    public FailReason(FailType failType, Throwable th) {
        this.type = failType;
        this.cause = th;
    }

    public FailType getType() {
        return this.type;
    }

    public Throwable getCause() {
        return this.cause;
    }

    public String toString() {
        return "FailReason{type=" + this.type + ", cause=" + this.cause + DinamicTokenizer.TokenRBR;
    }
}
