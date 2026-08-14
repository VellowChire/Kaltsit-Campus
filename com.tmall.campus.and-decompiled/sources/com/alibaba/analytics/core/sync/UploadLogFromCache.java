package com.alibaba.analytics.core.sync;

import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.UTRealtimeConfBiz;
import com.alibaba.analytics.core.ipv6.TnetIpv6Manager;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.alibaba.analytics.core.sync.UploadLog;
import com.alibaba.analytics.utils.Logger;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UploadLogFromCache extends UploadLog {
    public static UploadLogFromCache mInstance;
    public int mUploadByteSize = 0;
    public boolean hasSuccess = false;
    public int mTNetFailTimes = 0;
    public volatile boolean bRunning = false;
    public List<Log> mCacheLogs = new ArrayList();
    public List<Log> mUploadingLogs = new ArrayList();

    public static UploadLogFromCache getInstance() {
        if (mInstance == null) {
            synchronized (UploadLogFromCache.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UploadLogFromCache();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void addLog(Log log) {
        synchronized (this) {
            try {
                if (this.mCacheLogs.size() >= 300) {
                    for (int i = 99; i >= 0; i--) {
                        this.mCacheLogs.remove(i);
                    }
                }
                this.mCacheLogs.add(log);
            } catch (Throwable th) {
                throw th;
            }
        }
        UploadQueueMgr.getInstance().add(C13009t.f54750k);
    }

    public final void removeUploadingLogs() {
        synchronized (this) {
            this.mCacheLogs.removeAll(this.mUploadingLogs);
            this.mUploadingLogs.clear();
        }
    }

    public void upload() {
        Logger.m1863d();
        try {
            if (UTRealtimeConfBiz.getInstance().isRealtimeClosed()) {
                return;
            }
            uploadEventLog();
        } catch (Throwable th) {
            Logger.m1867e(null, th, new Object[0]);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        r4.bRunning = false;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void uploadEventLog() {
        Logger.m1863d();
        if (NetworkUtil.isConnectInternet(Variables.getInstance().getContext())) {
            UploadLog.NetworkStatus networkStatus = UploadLog.NetworkStatus.ALL;
            UploadLog.NetworkStatus networkStatus2 = this.mAllowedNetworkStatus;
            if (networkStatus != networkStatus2 && networkStatus2 != getNetworkStatus()) {
                Logger.m1873w("network not match,return", "current networkstatus", getNetworkStatus(), "mAllowedNetworkStatus", this.mAllowedNetworkStatus);
                return;
            }
            if (this.bRunning) {
                return;
            }
            this.bRunning = true;
            int i = 0;
            while (true) {
                try {
                    if (i >= this.mMaxUploadTimes) {
                        break;
                    }
                    if (this.mCacheLogs.size() == 0) {
                        break;
                    } else if (uploadByTnet()) {
                        break;
                    } else {
                        i++;
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    public final boolean uploadByTnet() throws Exception {
        byte[] packRequestByRealtime;
        Logger.m1863d();
        Map<String, String> mapBuildEventRequestMap = buildEventRequestMap();
        if (mapBuildEventRequestMap == null || mapBuildEventRequestMap.size() == 0) {
            this.bRunning = false;
            return true;
        }
        try {
            packRequestByRealtime = BizRequest.getPackRequestByRealtime(mapBuildEventRequestMap);
        } catch (Exception e) {
            Logger.m1867e(null, e, new Object[0]);
            packRequestByRealtime = null;
        }
        if (packRequestByRealtime == null) {
            Logger.m1865d("", "packRequest is null");
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TnetUtil.shouldCreateSession()) {
            TnetHostPort tnetHostPort = TnetHostPortMgrCenter.getInstance().getTnetHostPort();
            Logger.m1865d("UploadLogFromCache", "CreateSession tnet host", tnetHostPort.getHost(), "port", Integer.valueOf(tnetHostPort.getPort()), "type", Integer.valueOf(tnetHostPort.getType()));
            if (tnetHostPort.getType() == 1) {
                TnetIpv6Manager.getInstance().setIpv6Connection(true);
            } else {
                TnetIpv6Manager.getInstance().setIpv6Connection(false);
            }
        }
        BizResponse bizResponseSendRequest = TnetUtil.sendRequest(packRequestByRealtime);
        boolean zIsSuccess = bizResponseSendRequest.isSuccess();
        if (zIsSuccess) {
            Variables.getInstance().turnOnSelfMonitor();
            this.hasSuccess = true;
            this.mTNetFailTimes = 0;
            removeUploadingLogs();
            try {
                parserConfig(bizResponseSendRequest.data);
            } catch (Exception e2) {
                Logger.m1865d((String) null, e2);
            }
        } else {
            this.mTNetFailTimes++;
            if (Variables.getInstance().isHttpService()) {
                return true;
            }
        }
        if (Logger.isDebug()) {
            Logger.m1865d("", "isSendSuccess", Boolean.valueOf(zIsSuccess), "cost time", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
        try {
            Thread.sleep(100L);
        } catch (Throwable th) {
            Logger.m1873w(null, "thread sleep interrupted", th);
        }
        return false;
    }

    public final Map<String, String> buildEventRequestMap() {
        int length;
        if (this.mCacheLogs.size() == 0) {
            return null;
        }
        HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                this.mUploadingLogs.clear();
                int effectiveTime = UTRealtimeConfBiz.getInstance().getEffectiveTime() * 1000;
                long jCurrentTimeMillis = System.currentTimeMillis();
                length = 0;
                for (int i = 0; i < this.mCacheLogs.size(); i++) {
                    Log log = this.mCacheLogs.get(i);
                    if (jCurrentTimeMillis - Long.parseLong(log.time) > effectiveTime) {
                        arrayList.add(log);
                    } else {
                        this.mUploadingLogs.add(log);
                        StringBuilder sb = (StringBuilder) map.get("" + log.getTopicId());
                        if (sb == null) {
                            sb = new StringBuilder();
                            map.put("" + log.getTopicId(), sb);
                        } else {
                            sb.append((char) 1);
                            length++;
                        }
                        String content = this.mCacheLogs.get(i).getContent();
                        sb.append(content);
                        length += content.length();
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.mCacheLogs.removeAll(arrayList);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        HashMap map2 = new HashMap();
        this.mUploadByteSize = length;
        for (String str : map.keySet()) {
            map2.put(str, ((StringBuilder) map.get(str)).toString());
        }
        if (Logger.isDebug()) {
            Logger.m1865d("", "mUploadByteSize", Integer.valueOf(this.mUploadByteSize), MUSMonitor.MODULE_MEASURE_KEY_COUNT, Integer.valueOf(this.mUploadingLogs.size()), "timeoutLogs count", Integer.valueOf(arrayList.size()));
        }
        return map2;
    }
}
