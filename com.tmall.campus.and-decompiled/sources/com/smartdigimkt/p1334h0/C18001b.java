package com.smartdigimkt.p1334h0;

import android.media.MediaCodec;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.h0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18001b {

    /* JADX INFO: renamed from: a */
    public byte[] f66561a;

    /* JADX INFO: renamed from: b */
    public int[] f66562b;

    /* JADX INFO: renamed from: c */
    public int[] f66563c;

    /* JADX INFO: renamed from: d */
    public final MediaCodec.CryptoInfo f66564d;

    /* JADX INFO: renamed from: e */
    public final C18000a f66565e;

    public C18001b() {
        int i = AbstractC19100t.f70365a;
        MediaCodec.CryptoInfo cryptoInfo = i >= 16 ? new MediaCodec.CryptoInfo() : null;
        this.f66564d = cryptoInfo;
        this.f66565e = i >= 24 ? new C18000a(cryptoInfo) : null;
    }

    /* JADX INFO: renamed from: a */
    public final void m77005a(int i, int[] iArr, int[] iArr2, byte[] bArr, byte[] bArr2, int i2, int i3, int i4) {
        this.f66562b = iArr;
        this.f66563c = iArr2;
        this.f66561a = bArr2;
        int i5 = AbstractC19100t.f70365a;
        if (i5 >= 16) {
            MediaCodec.CryptoInfo cryptoInfo = this.f66564d;
            cryptoInfo.numSubSamples = i;
            cryptoInfo.numBytesOfClearData = iArr;
            cryptoInfo.numBytesOfEncryptedData = iArr2;
            cryptoInfo.key = bArr;
            cryptoInfo.iv = bArr2;
            cryptoInfo.mode = i2;
            if (i5 >= 24) {
                C18000a.m77004a(this.f66565e, i3, i4);
            }
        }
    }
}
