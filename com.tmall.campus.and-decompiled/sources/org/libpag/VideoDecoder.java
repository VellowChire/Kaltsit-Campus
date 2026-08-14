package org.libpag;

import org.extra.tools.AbstractC25671a;

/* JADX INFO: loaded from: classes8.dex */
public abstract class VideoDecoder {
    static {
        AbstractC25671a.m86683b("pag");
    }

    public static native void RegisterSoftwareDecoderFactory(long j);

    public static native void SetMaxHardwareDecoderCount(int i);
}
