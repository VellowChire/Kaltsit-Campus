package com.kwad.sdk.collector;

import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.C15630r;
import com.kwad.sdk.utils.C15637y;
import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.kwad.sdk.collector.e */
/* JADX INFO: loaded from: classes5.dex */
public final class C14454e {
    /* JADX INFO: renamed from: dm */
    public static String m66697dm(String str) {
        try {
            return new String(C14537c.m67038LN().encode(C15630r.m71415o(C15637y.m71453X(new File(str)))));
        } catch (IOException e) {
            C14994c.printStackTrace(e);
            return null;
        }
    }
}
