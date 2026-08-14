package com.taobao.tao.log.statistics;

import com.taobao.tao.log.TLogConstant;

/* JADX INFO: loaded from: classes6.dex */
public enum UploadFileType {
    UNKNOWN(0, "UNKNOWN", "application/x-unknown"),
    LOG(1, TLogConstant.MODEL, "application/x-tlog"),
    UDF(2, "USER_UPLOAD", "application/x-udf"),
    METHOD_TRACE(3, "METHOD_TRACE", "application/x-perf-methodtrace"),
    HEAP_DUMP(4, "HEAP_DUMP", "application/x-perf-heapdump");

    private final String contentType;
    private final String name;
    private final int value;

    UploadFileType(int v, String n, String type) {
        this.value = v;
        this.name = n;
        this.contentType = type;
    }

    public String getValue() {
        return String.valueOf(this.value);
    }

    public String getName() {
        return this.name;
    }

    public String getContentType() {
        return this.contentType;
    }
}
