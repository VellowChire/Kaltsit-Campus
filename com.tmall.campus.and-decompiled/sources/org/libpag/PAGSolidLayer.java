package org.libpag;

import org.extra.tools.AbstractC25671a;

/* JADX INFO: loaded from: classes8.dex */
public class PAGSolidLayer extends PAGLayer {
    static {
        AbstractC25671a.m86683b("pag");
        nativeInit();
    }

    public PAGSolidLayer(long j) {
        super(j);
    }

    private static native void nativeInit();

    public native void setSolidColor(int i);

    public native int solidColor();
}
