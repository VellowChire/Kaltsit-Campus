package anet.channel.encode;

import anet.channel.AwcnConfig;
import anet.channel.util.ALog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class ZstdAttributes implements Serializable {
    private String dictKey;
    private boolean isAbandon;
    private boolean isCanUpdate;
    private boolean isExpired;
    private boolean isFileExpired;
    public long lastZstdLinkDictTime;
    public String matchPath;
    private long time;
    private long ttl;
    private long ttlThreshold;
    public long zstdDictFailCount;
    public long zstdDictFailStartTime;

    public ZstdAttributes(String str, String str2, String str3) {
        this.time = -1L;
        this.ttl = 31536000L;
        this.ttlThreshold = -1L;
        this.isExpired = false;
        this.isFileExpired = false;
        this.isCanUpdate = true;
        this.isAbandon = false;
        this.lastZstdLinkDictTime = -1L;
        this.zstdDictFailStartTime = -1L;
        this.zstdDictFailCount = 0L;
        this.matchPath = null;
        this.dictKey = str2;
        this.time = System.currentTimeMillis();
        this.ttlThreshold = AwcnConfig.getZstdTtl(str3);
        this.matchPath = str;
    }

    public ZstdAttributes(String str, String str2, long j, String str3, long j2) {
        this.time = -1L;
        this.ttlThreshold = -1L;
        this.isExpired = false;
        this.isFileExpired = false;
        this.isCanUpdate = true;
        this.isAbandon = false;
        this.lastZstdLinkDictTime = -1L;
        this.zstdDictFailStartTime = -1L;
        this.zstdDictFailCount = 0L;
        this.matchPath = null;
        this.dictKey = str2;
        this.ttl = j;
        this.time = System.currentTimeMillis();
        this.ttlThreshold = AwcnConfig.getZstdTtl(str3);
        this.lastZstdLinkDictTime = j2;
        this.matchPath = str;
    }

    public synchronized boolean isExpired(String str, String str2) {
        try {
            if (this.ttlThreshold <= 0) {
                this.ttlThreshold = AwcnConfig.getZstdTtl(str);
            }
            long j = this.ttlThreshold;
            if (j > 0 && this.ttl > j) {
                this.ttl = j;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            double d = ((jCurrentTimeMillis - this.time) * 1.0d) / 1000.0d;
            long j2 = this.ttl;
            boolean z = d >= ((double) j2);
            this.isExpired = z;
            if (z) {
                ALog.m356e("awcn.ZstdAttributes", "[zstd-d] remove, isExpired=true!", str2, RemoteMessageConst.TTL, Long.valueOf(j2), "time", Long.valueOf(this.time), "curTime", Long.valueOf(jCurrentTimeMillis), "isFileExpired", Boolean.valueOf(this.isFileExpired));
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.isExpired;
    }

    public boolean isFileExpired() {
        return this.isFileExpired;
    }

    public synchronized void setFileExpired(boolean z) {
        this.isFileExpired = z;
    }

    public long getTime() {
        return this.time;
    }

    public synchronized void setCanUpdate(boolean z) {
        this.isCanUpdate = z;
    }

    public boolean isCanUpdate() {
        return this.isCanUpdate;
    }

    public synchronized void setAbandon(boolean z) {
        this.isAbandon = z;
    }

    public boolean isAbandon() {
        return this.isAbandon;
    }

    public synchronized void setTtl(long j) {
        this.ttl = j;
    }

    public String getDictKey() {
        return this.dictKey;
    }
}
