package com.smartdigimkt.p1334h0;

import android.media.MediaCodec;

/* JADX INFO: renamed from: com.smartdigimkt.h0.a */
/* JADX INFO: loaded from: classes6.dex */
public final class C18000a {

    /* JADX INFO: renamed from: a */
    public final MediaCodec.CryptoInfo f66559a;

    /* JADX INFO: renamed from: b */
    public final MediaCodec.CryptoInfo.Pattern f66560b = new MediaCodec.CryptoInfo.Pattern(0, 0);

    public C18000a(MediaCodec.CryptoInfo cryptoInfo) {
        this.f66559a = cryptoInfo;
    }

    /* JADX INFO: renamed from: a */
    public static void m77004a(C18000a c18000a, int i, int i2) {
        c18000a.f66560b.set(i, i2);
        c18000a.f66559a.setPattern(c18000a.f66560b);
    }
}
