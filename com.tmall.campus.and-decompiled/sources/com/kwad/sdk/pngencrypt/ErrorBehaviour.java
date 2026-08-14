package com.kwad.sdk.pngencrypt;

/* JADX INFO: loaded from: classes5.dex */
public enum ErrorBehaviour {
    STRICT(0),
    LENIENT1_CRC(1),
    LENIENT2_ANCILLARY(3),
    SUPER_LENIENT(5);


    /* JADX INFO: renamed from: c */
    final int f59700c;

    ErrorBehaviour(int i) {
        this.f59700c = i;
    }
}
