package com.taobao.themis.kernel.preload;

import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: UniAppDocumentLoadInfo.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class UniAppDocumentLoadInfo {
    public boolean isStreamType;

    @Nullable
    public byte[] loadData;

    @Nullable
    public Integer streamLoadId;

    public final void setStreamType(boolean z) {
        this.isStreamType = z;
    }

    @Nullable
    public final Integer getStreamLoadId() {
        return this.streamLoadId;
    }

    public final void setStreamLoadId(@Nullable Integer num) {
        this.streamLoadId = num;
    }

    public final void setLoadData(@Nullable byte[] bArr) {
        this.loadData = bArr;
    }
}
