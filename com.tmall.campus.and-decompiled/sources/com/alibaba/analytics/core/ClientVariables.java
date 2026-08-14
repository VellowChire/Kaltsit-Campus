package com.alibaba.analytics.core;

import android.content.Context;
import android.os.SystemClock;

/* JADX INFO: loaded from: classes2.dex */
public class ClientVariables {
    public static ClientVariables mInstance;
    public volatile String appKey;
    public volatile Context mContext = null;
    public volatile boolean mIs1010AutoTrackClosed = false;
    public volatile boolean mIsAliyunOSPlatform = false;
    public volatile String mOutsideTTID = null;
    public boolean bInitUTServer = false;
    public long mTimestampElapsedRealtime = SystemClock.elapsedRealtime();
    public String mTimestamp = "" + System.currentTimeMillis();

    public void setToAliyunOSPlatform() {
        this.mIsAliyunOSPlatform = true;
    }

    public boolean isAliyunOSPlatform() {
        return this.mIsAliyunOSPlatform;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public void setAppKey(String str) {
        this.appKey = str;
    }

    public static ClientVariables getInstance() {
        if (mInstance == null) {
            synchronized (ClientVariables.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new ClientVariables();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public Context getContext() {
        return this.mContext;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void set1010AutoTrackClose() {
        this.mIs1010AutoTrackClosed = true;
    }

    public boolean is1010AutoTrackClosed() {
        return this.mIs1010AutoTrackClosed;
    }

    public void setOutsideTTID(String str) {
        this.mOutsideTTID = str;
    }

    public String getOutsideTTID() {
        return this.mOutsideTTID;
    }

    public String getTimestamp() {
        return this.mTimestamp;
    }

    public long getTimestampElapsedRealtime() {
        return this.mTimestampElapsedRealtime;
    }

    public void setInitUTServer() {
        this.bInitUTServer = true;
    }

    public boolean isInitUTServer() {
        return this.bInitUTServer;
    }
}
