package com.alibaba.sdk.android.oss;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ClientConfiguration {
    public String ipWithHeader;
    public String mUserAgentMark;
    public String proxyHost;
    public int proxyPort;
    public int maxConcurrentRequest = 5;
    public int socketTimeout = 60000;
    public int connectionTimeout = 60000;
    public long max_log_size = 5242880;
    public int maxErrorRetry = 2;
    public List<String> customCnameExcludeList = new ArrayList();
    public boolean httpDnsEnable = true;
    public boolean checkCRC64 = false;
    public boolean pathStyleAccessEnable = false;
    public boolean customPathPrefixEnable = false;

    public static ClientConfiguration getDefaultConf() {
        return new ClientConfiguration();
    }

    public int getMaxConcurrentRequest() {
        return this.maxConcurrentRequest;
    }

    public void setMaxConcurrentRequest(int i) {
        this.maxConcurrentRequest = i;
    }

    public int getSocketTimeout() {
        return this.socketTimeout;
    }

    public void setSocketTimeout(int i) {
        this.socketTimeout = i;
    }

    public int getConnectionTimeout() {
        return this.connectionTimeout;
    }

    public void setConnectionTimeout(int i) {
        this.connectionTimeout = i;
    }

    public long getMaxLogSize() {
        return this.max_log_size;
    }

    public int getMaxErrorRetry() {
        return this.maxErrorRetry;
    }

    public void setMaxErrorRetry(int i) {
        this.maxErrorRetry = i;
    }

    public List<String> getCustomCnameExcludeList() {
        return Collections.unmodifiableList(this.customCnameExcludeList);
    }

    public String getProxyHost() {
        return this.proxyHost;
    }

    public int getProxyPort() {
        return this.proxyPort;
    }

    public String getCustomUserMark() {
        return this.mUserAgentMark;
    }

    public boolean isHttpDnsEnable() {
        return this.httpDnsEnable;
    }

    public boolean isCheckCRC64() {
        return this.checkCRC64;
    }

    public String getIpWithHeader() {
        return this.ipWithHeader;
    }

    public boolean isPathStyleAccessEnable() {
        return this.pathStyleAccessEnable;
    }

    public boolean isCustomPathPrefixEnable() {
        return this.customPathPrefixEnable;
    }
}
