package com.nirvana.tools.logger.model;

/* JADX INFO: loaded from: classes6.dex */
public class ACMRecord {
    public static final int FLAG_ALL = -1;
    public static final int UPLOAD_FLAG_FAILED = 1;
    public static final int UPLOAD_FLAG_NONE = 0;
    public static final int UPLOAD_FLAG_SUCCEED = 2;
    public static final int UPLOAD_STRATEGY_ALL_NETWORK = 2;
    public static final int UPLOAD_STRATEGY_ONLY_WIFI = 1;
    private String content;

    /* JADX INFO: renamed from: id */
    private long f62216id;
    private long timestamp = System.currentTimeMillis();
    private int strategy = 2;
    private int uploadCount = 0;
    private int uploadFlag = 0;

    public String getContent() {
        return this.content;
    }

    public long getId() {
        return this.f62216id;
    }

    public int getStrategy() {
        return this.strategy;
    }

    public long getTimestamp() {
        return this.timestamp;
    }

    public int getUploadCount() {
        return this.uploadCount;
    }

    public int getUploadFlag() {
        return this.uploadFlag;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setId(long j) {
        this.f62216id = j;
    }

    public void setStrategy(int i) {
        this.strategy = i;
    }

    public void setTimestamp(long j) {
        this.timestamp = j;
    }

    public void setUploadCount(int i) {
        this.uploadCount = i;
    }

    public void setUploadFlag(int i) {
        this.uploadFlag = i;
    }
}
