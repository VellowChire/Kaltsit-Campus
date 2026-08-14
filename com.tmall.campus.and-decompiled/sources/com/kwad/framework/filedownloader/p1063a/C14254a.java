package com.kwad.framework.filedownloader.p1063a;

import com.kwad.framework.filedownloader.p1068f.C14291c;

/* JADX INFO: renamed from: com.kwad.framework.filedownloader.a.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C14254a implements C14291c.a {
    @Override // com.kwad.framework.filedownloader.p1068f.C14291c.a
    /* JADX INFO: renamed from: ab */
    public final int mo65602ab(long j) {
        if (j < 1048576) {
            return 1;
        }
        if (j < 5242880) {
            return 2;
        }
        if (j < 52428800) {
            return 3;
        }
        return j < 104857600 ? 4 : 5;
    }
}
