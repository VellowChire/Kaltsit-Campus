package com.smartdigimkt.p1352k0;

import android.util.Log;
import com.smartdigimkt.p1346j0.C18102m;

/* JADX INFO: renamed from: com.smartdigimkt.k0.t */
/* JADX INFO: loaded from: classes6.dex */
public final class C18139t {

    /* JADX INFO: renamed from: a */
    public final String f67393a;

    /* JADX INFO: renamed from: b */
    public final C18102m f67394b;

    /* JADX INFO: renamed from: c */
    public final int f67395c;

    /* JADX INFO: renamed from: d */
    public final byte[] f67396d;

    public C18139t(String str, int i, byte[] bArr, int i2, int i3, byte[] bArr2) {
        int i4 = 1;
        if (!((i == 0) ^ (bArr2 == null))) {
            throw new IllegalArgumentException();
        }
        this.f67393a = str;
        this.f67395c = i;
        this.f67396d = bArr2;
        if (str != null) {
            switch (str) {
                case "cbc1":
                case "cbcs":
                    i4 = 2;
                    break;
                case "cenc":
                case "cens":
                    break;
                default:
                    Log.w("TrackEncryptionBox", "Unsupported protection scheme type '" + str + "'. Assuming AES-CTR crypto mode.");
                    break;
            }
        }
        this.f67394b = new C18102m(i4, bArr, i2, i3);
    }
}
