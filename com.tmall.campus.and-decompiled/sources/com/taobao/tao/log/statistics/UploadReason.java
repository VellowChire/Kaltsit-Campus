package com.taobao.tao.log.statistics;

/* JADX INFO: loaded from: classes6.dex */
public enum UploadReason {
    UNKNOWN(0),
    SERVER_PULL(1),
    LOCAL_PUSH(2);

    private int value;

    UploadReason(int v) {
        this.value = v;
    }

    public String getValue() {
        return String.valueOf(this.value);
    }
}
