package com.taobao.themis.kernel.preload;

import java.io.Serializable;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManifestZCacheListener.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class ManifestPushInfo implements Serializable {

    @Nullable
    private String appId;
    private int priority = 1;

    @Nullable
    private String version;

    @Nullable
    public final String getAppId() {
        return this.appId;
    }

    public final void setAppId(@Nullable String str) {
        this.appId = str;
    }

    @Nullable
    public final String getVersion() {
        return this.version;
    }

    public final void setVersion(@Nullable String str) {
        this.version = str;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }
}
