package com.taobao.themis.kernel.metaInfo.manifest;

import java.io.Serializable;
import java.util.List;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: AppManifest.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class QueryPass implements Serializable {

    @Nullable
    private List<String> allow;

    @Nullable
    private List<String> ignore;

    @Nullable
    public final List<String> getAllow() {
        return this.allow;
    }

    public final void setAllow(@Nullable List<String> list) {
        this.allow = list;
    }

    @Nullable
    public final List<String> getIgnore() {
        return this.ignore;
    }

    public final void setIgnore(@Nullable List<String> list) {
        this.ignore = list;
    }
}
