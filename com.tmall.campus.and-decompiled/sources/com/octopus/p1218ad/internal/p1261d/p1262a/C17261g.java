package com.octopus.p1218ad.internal.p1261d.p1262a;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: com.octopus.ad.internal.d.a.g */
/* JADX INFO: compiled from: TotalSizeLruDiskUsage.java */
/* JADX INFO: loaded from: classes6.dex */
public class C17261g extends AbstractC17259e {

    /* JADX INFO: renamed from: a */
    private final long f63820a;

    @Override // com.octopus.p1218ad.internal.p1261d.p1262a.AbstractC17259e, com.octopus.p1218ad.internal.p1261d.p1262a.InterfaceC17255a
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ void mo75205a(File file) throws IOException {
        super.mo75205a(file);
    }

    public C17261g(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.f63820a = j;
    }

    @Override // com.octopus.p1218ad.internal.p1261d.p1262a.AbstractC17259e
    /* JADX INFO: renamed from: a */
    public boolean mo75219a(File file, long j, int i) {
        return j <= this.f63820a;
    }
}
