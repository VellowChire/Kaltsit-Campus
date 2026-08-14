package com.alibaba.sdk.android.oss.common.utils;

import com.alibaba.sdk.android.oss.common.OSSLog;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class HttpdnsMini {
    public static HttpdnsMini instance;
    public ConcurrentMap<String, HostObject> hostManager = new ConcurrentHashMap();
    public ExecutorService pool = Executors.newFixedThreadPool(5);

    public static HttpdnsMini getInstance() {
        if (instance == null) {
            synchronized (HttpdnsMini.class) {
                try {
                    if (instance == null) {
                        instance = new HttpdnsMini();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public String getIpByHostAsync(String str) {
        HostObject hostObject = this.hostManager.get(str);
        if (hostObject == null || hostObject.isExpired()) {
            OSSLog.logDebug("[httpdnsmini] - refresh host: " + str);
            this.pool.submit(new QueryHostTask(str));
        }
        if (hostObject == null || !hostObject.isStillAvailable()) {
            return null;
        }
        return hostObject.getIp();
    }

    public class HostObject {
        public String hostName;

        /* JADX INFO: renamed from: ip */
        public String f4419ip;
        public long queryTime;
        public long ttl;

        public HostObject() {
        }

        public String toString() {
            return "[hostName=" + getHostName() + ", ip=" + this.f4419ip + ", ttl=" + getTtl() + ", queryTime=" + this.queryTime + "]";
        }

        public boolean isExpired() {
            return getQueryTime() + this.ttl < System.currentTimeMillis() / 1000;
        }

        public boolean isStillAvailable() {
            return (getQueryTime() + this.ttl) + 600 > System.currentTimeMillis() / 1000;
        }

        public String getIp() {
            return this.f4419ip;
        }

        public void setIp(String str) {
            this.f4419ip = str;
        }

        public String getHostName() {
            return this.hostName;
        }

        public void setHostName(String str) {
            this.hostName = str;
        }

        public long getTtl() {
            return this.ttl;
        }

        public void setTtl(long j) {
            this.ttl = j;
        }

        public long getQueryTime() {
            return this.queryTime;
        }

        public void setQueryTime(long j) {
            this.queryTime = j;
        }
    }

    public class QueryHostTask implements Callable<String> {
        public boolean hasRetryed = false;
        public String hostName;

        public QueryHostTask(String str) {
            this.hostName = str;
        }

        /* JADX WARN: Removed duplicated region for block: B:50:0x0166  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x016e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x0171 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // java.util.concurrent.Callable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String call() throws Throwable {
            InputStream inputStream;
            HttpURLConnection httpURLConnection;
            InputStream inputStream2;
            BufferedReader bufferedReader;
            StringBuilder sb;
            String str = "https://203.107.1.1/181345/d?host=" + this.hostName;
            OSSLog.logDebug("[httpdnsmini] - buildUrl: " + str);
            InputStream inputStream3 = null;
            try {
                try {
                    httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                    httpURLConnection.setConnectTimeout(10000);
                    httpURLConnection.setReadTimeout(10000);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e = e2;
                inputStream = null;
            } catch (Throwable th) {
                th = th;
            }
            if (httpURLConnection.getResponseCode() != 200) {
                OSSLog.logError("[httpdnsmini] - responseCodeNot 200, but: " + httpURLConnection.getResponseCode());
                inputStream2 = null;
            } else {
                inputStream2 = httpURLConnection.getInputStream();
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, "UTF-8"));
                    sb = new StringBuilder();
                } catch (Exception e3) {
                    inputStream = inputStream2;
                    e = e3;
                    try {
                        if (OSSLog.isEnableLog()) {
                            e.printStackTrace();
                            OSSLog.logThrowable2Local(e);
                        }
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (this.hasRetryed) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        inputStream3 = inputStream;
                        if (inputStream3 != null) {
                            try {
                                inputStream3.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th3) {
                    inputStream3 = inputStream2;
                    th = th3;
                    if (inputStream3 != null) {
                    }
                    throw th;
                }
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    if (this.hasRetryed) {
                        return null;
                    }
                    this.hasRetryed = true;
                    return call();
                }
                JSONObject jSONObject = new JSONObject(sb.toString());
                String string = jSONObject.getString("host");
                long j = jSONObject.getLong(RemoteMessageConst.TTL);
                JSONArray jSONArray = jSONObject.getJSONArray("ips");
                OSSLog.logDebug("[httpdnsmini] - ips:" + jSONArray.toString());
                if (string != null && jSONArray.length() > 0) {
                    if (j == 0) {
                        j = 30;
                    }
                    HostObject hostObject = HttpdnsMini.this.new HostObject();
                    String string2 = jSONArray.getString(0);
                    hostObject.setHostName(string);
                    hostObject.setTtl(j);
                    hostObject.setIp(string2);
                    hostObject.setQueryTime(System.currentTimeMillis() / 1000);
                    OSSLog.logDebug("[httpdnsmini] - resolve result:" + hostObject.toString());
                    if (HttpdnsMini.this.hostManager.size() < 100) {
                        HttpdnsMini.this.hostManager.put(this.hostName, hostObject);
                    }
                    if (inputStream2 != null) {
                        try {
                            inputStream2.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    return string2;
                }
            }
            if (inputStream2 != null) {
                inputStream2.close();
            }
            if (this.hasRetryed) {
            }
        }
    }
}
