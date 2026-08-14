package com.taobao.themis.kernel.metaInfo.manifest;

import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppManifest.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class Cache implements Serializable {

    @Nullable
    private String expires;
    private long maxAge = 604800;

    @Nullable
    public final String getExpires() {
        return this.expires;
    }

    public final void setExpires(@Nullable String str) {
        this.expires = str;
    }

    public final long getMaxAge() {
        return this.maxAge;
    }

    public final void setMaxAge(long j) {
        this.maxAge = j;
    }
}
