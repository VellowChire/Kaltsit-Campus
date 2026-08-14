package com.kwad.sdk.core.videocache.p1129a;

/* JADX INFO: renamed from: com.kwad.sdk.core.videocache.a.g */
/* JADX INFO: loaded from: classes5.dex */
public final class C15185g extends AbstractC15183e {
    private final long maxSize;

    public C15185g(long j) {
        if (j <= 0) {
            throw new IllegalArgumentException("Max size must be positive number!");
        }
        this.maxSize = j;
    }

    @Override // com.kwad.sdk.core.videocache.p1129a.AbstractC15183e
    /* JADX INFO: renamed from: aQ */
    public final boolean mo69343aQ(long j) {
        return j <= this.maxSize;
    }
}
