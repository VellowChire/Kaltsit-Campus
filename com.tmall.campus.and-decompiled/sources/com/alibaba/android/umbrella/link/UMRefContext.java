package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class UMRefContext {
    public final String linkId;

    public UMRefContext(@NonNull String str) {
        this.linkId = str;
    }

    @NonNull
    public String getLinkId() {
        return this.linkId;
    }

    public String toString() {
        return this.linkId;
    }
}
