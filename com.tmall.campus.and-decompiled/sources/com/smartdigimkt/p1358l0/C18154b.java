package com.smartdigimkt.p1358l0;

import android.media.MediaCodec;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1420v0.AbstractC19100t;

/* JADX INFO: renamed from: com.smartdigimkt.l0.b */
/* JADX INFO: loaded from: classes6.dex */
public final class C18154b extends Exception {
    public C18154b(C17775s c17775s, C18158f c18158f, int i) {
        super("Decoder init failed: [" + i + "], " + c17775s, c18158f);
        String str = c17775s.f65788f;
        Math.abs(i);
    }

    public C18154b(C17775s c17775s, Exception exc, String str) {
        super("Decoder init failed: " + str + ", " + c17775s, exc);
        String str2 = c17775s.f65788f;
        if (AbstractC19100t.f70365a < 21 || !(exc instanceof MediaCodec.CodecException)) {
            return;
        }
        ((MediaCodec.CodecException) exc).getDiagnosticInfo();
    }
}
