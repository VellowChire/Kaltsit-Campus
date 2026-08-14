package com.google.zxing;

import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class Result {
    public Map<ResultMetadataType, Object> resultMetadata;
    public final String text;

    public Map<ResultMetadataType, Object> getResultMetadata() {
        return this.resultMetadata;
    }

    public String toString() {
        return this.text;
    }
}
