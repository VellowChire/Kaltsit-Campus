package android.taobao.windvane.extra.storage;

import android.taobao.windvane.config.WVCommonConfig;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class ResponseContext {
    public String html;
    public int htmlLength;
    public String url;
    public boolean enable = false;
    public String rule = "";
    public String version = "0";
    public long expiredTime = 0;
    public boolean noStorageCache = false;
    public int priority = 0;

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }

    @NonNull
    public String getRule() {
        String str = this.rule;
        return str == null ? "" : str;
    }

    public void setRule(String str) {
        this.rule = str;
    }

    public String getVersion() {
        String str = this.version;
        return str == null ? "0" : str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public long getExpiredTime() {
        return this.expiredTime;
    }

    public void setExpiredTime(long j) {
        this.expiredTime = j;
    }

    public String getHtml() {
        String str = this.html;
        return str == null ? "" : str;
    }

    public void setHtml(String str) {
        this.html = str;
        if (str != null) {
            this.htmlLength = str.length();
        }
    }

    public String getUrl() {
        if (this.html == null) {
            return "";
        }
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public boolean isExpired() {
        return System.currentTimeMillis() > this.expiredTime;
    }

    public int getHtmlLength() {
        return this.htmlLength;
    }

    public boolean isNoStorageCache() {
        return this.noStorageCache;
    }

    public void setNoStorageCache(boolean z) {
        this.noStorageCache = z;
    }

    public boolean isHtmlEmpty() {
        return getHtmlLength() == 0;
    }

    public int getPriority() {
        return this.priority;
    }

    public void setPriority(int i) {
        if (i < 0) {
            i = 0;
        }
        this.priority = i;
    }

    public static long getDefaultExpiredTime() {
        return System.currentTimeMillis() + (((long) (WVCommonConfig.commonConfig.firstChunkMaxAgeDays * 86400)) * 1000);
    }
}
