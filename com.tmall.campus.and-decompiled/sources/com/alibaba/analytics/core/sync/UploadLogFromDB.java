package com.alibaba.analytics.core.sync;

import android.os.SystemClock;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.config.SystemConfigMgr;
import com.alibaba.analytics.core.ipv6.TnetIpv6Manager;
import com.alibaba.analytics.core.logbuilder.LogAssemble;
import com.alibaba.analytics.core.model.Log;
import com.alibaba.analytics.core.network.NetworkUtil;
import com.alibaba.analytics.core.sip.TnetSipManager;
import com.alibaba.analytics.core.store.LogStoreMgr;
import com.alibaba.analytics.core.sync.UploadLog;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.MutiProcessLock;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UploadLogFromDB extends UploadLog {
    public static UploadLogFromDB mInstance;
    public volatile boolean bRunning = false;
    public int mWinSize = -1;
    public int mFactor = 0;
    public float mAveragePackageSize = 200.0f;
    public int mUploadByteSize = 0;
    public long mUploadCount = 0;
    public boolean hasSuccess = false;
    public int mUploadIndex = -1;
    public boolean firstLaunch = true;
    public boolean bForceCloseSession = true;

    public static UploadLogFromDB getInstance() {
        if (mInstance == null) {
            synchronized (UploadLogFromDB.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new UploadLogFromDB();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void upload() {
        try {
            if (Variables.getInstance().isAllServiceClosed()) {
                Logger.m1873w("UploadLogFromDB", "isAllServiceClosed");
            } else {
                uploadEventLog();
            }
        } catch (Throwable th) {
            Logger.m1867e("UploadLogFromDB", th, new Object[0]);
        }
        try {
            IUploadExcuted iUploadExcuted = this.mIUploadExcuted;
            if (iUploadExcuted != null) {
                iUploadExcuted.onUploadExcuted(this.mUploadCount);
            }
        } catch (Throwable th2) {
            Logger.m1867e("UploadLogFromDB", th2, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void uploadEventLog() {
        Logger.m1863d();
        if (!NetworkUtil.isConnectInternet(Variables.getInstance().getContext())) {
            Logger.m1865d("UploadLogFromDB", "Network is Disconnected");
            return;
        }
        UploadLog.NetworkStatus networkStatus = UploadLog.NetworkStatus.ALL;
        UploadLog.NetworkStatus networkStatus2 = this.mAllowedNetworkStatus;
        if (networkStatus != networkStatus2 && networkStatus2 != getNetworkStatus()) {
            Logger.m1873w("UploadLogFromDB", "current networkstatus", getNetworkStatus(), "mAllowedNetworkStatus", this.mAllowedNetworkStatus);
            return;
        }
        if (this.bRunning) {
            return;
        }
        this.bRunning = true;
        try {
            this.mUploadCount = 0L;
        } finally {
            try {
            } finally {
            }
        }
        if (!MutiProcessLock.lock(Variables.getInstance().getContext())) {
            Logger.m1865d("UploadLogFromDB", "Other Process is Uploading, break");
            return;
        }
        List<Log> list = LogStoreMgr.getInstance().get(getLogCount());
        if (list != null && list.size() != 0) {
            if (this.mUploadIndex <= 0) {
                this.mUploadIndex = this.mMaxUploadTimes;
            }
            Logger.m1865d("UploadLogFromDB", "mUploadIndex", Integer.valueOf(this.mUploadIndex), "mMaxUploadTimes", Integer.valueOf(this.mMaxUploadTimes));
            if (uploadLogs(list, this.mUploadIndex == this.mMaxUploadTimes)) {
                this.mUploadIndex = this.mMaxUploadTimes;
            } else {
                int i = this.mUploadIndex - 1;
                this.mUploadIndex = i;
                if (i > 0) {
                    UploadQueueMgr.getInstance().add("i");
                } else {
                    this.mUploadIndex = this.mMaxUploadTimes;
                }
            }
            return;
        }
        Logger.m1865d("UploadLogFromDB", "logs is null");
        this.mUploadIndex = this.mMaxUploadTimes;
        this.bRunning = false;
    }

    public final boolean uploadLogs(List<Log> list, boolean z) throws Exception {
        byte[] packRequest;
        BizResponse bizResponseSendRequest;
        Logger.m1865d("UploadLogFromDB", "firstRequest", Boolean.valueOf(z), "firstLaunch", Boolean.valueOf(this.firstLaunch));
        this.firstLaunch = false;
        Map<String, String> mapBuildEventRequestMap = buildEventRequestMap(list);
        if (mapBuildEventRequestMap == null || mapBuildEventRequestMap.size() == 0) {
            Logger.m1865d("UploadLogFromDB", "postDataMap is null");
            this.bRunning = false;
            return true;
        }
        if (!Variables.getInstance().isHttpService()) {
            if (this.bForceCloseSession && z && TnetHostPortMgrCenter.getInstance().getSipSampleType() == 2 && TnetHostPortMgrCenter.getInstance().getSipNetwork() == 0 && TnetSipManager.getInstance().getSipCount() == 0 && TnetSipManager.getInstance().getAmdcSipNumber() > 0) {
                Logger.m1865d("UploadLogFromDB", "forceCloseSession");
                TnetUtil.forceCloseSession();
                this.bForceCloseSession = false;
            }
            if (TnetUtil.shouldCreateSession()) {
                TnetHostPort tnetHostPort = TnetHostPortMgrCenter.getInstance().getTnetHostPort();
                Logger.m1865d("UploadLogFromDB", "CreateSession tnet host", tnetHostPort.getHost(), "port", Integer.valueOf(tnetHostPort.getPort()), "type", Integer.valueOf(tnetHostPort.getType()));
                if (tnetHostPort.getType() == 1) {
                    TnetIpv6Manager.getInstance().setIpv6Connection(true);
                } else {
                    TnetIpv6Manager.getInstance().setIpv6Connection(false);
                }
            } else {
                TnetHostPort tnetHostPortTemp = TnetHostPortMgrCenter.getInstance().getTnetHostPortTemp();
                Logger.m1865d("UploadLogFromDB", "TempSession tnet host", tnetHostPortTemp.getHost(), "port", Integer.valueOf(tnetHostPortTemp.getPort()), "type", Integer.valueOf(tnetHostPortTemp.getType()));
            }
        } else {
            TnetIpv6Manager.getInstance().setIpv6Connection(false);
        }
        try {
            packRequest = BizRequest.getPackRequest(mapBuildEventRequestMap, z);
        } catch (Exception e) {
            Logger.m1868e(null, e.toString());
            packRequest = null;
        }
        if (packRequest == null) {
            reduceWindowSize();
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (Variables.getInstance().isHttpService()) {
            bizResponseSendRequest = UrlWrapper.sendRequest(packRequest);
        } else {
            bizResponseSendRequest = TnetUtil.sendRequest(packRequest);
            bizResponseSendRequest.firstRequest = z;
        }
        boolean zIsSuccess = bizResponseSendRequest.isSuccess();
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        long j = jElapsedRealtime2 - jElapsedRealtime;
        calPackPackageWindowSize(Boolean.valueOf(zIsSuccess), j);
        TnetHostPortMgrCenter.getInstance().response(bizResponseSendRequest);
        if (zIsSuccess) {
            Variables.getInstance().turnOnSelfMonitor();
            this.hasSuccess = true;
            this.mUploadCount += (long) LogStoreMgr.getInstance().delete(list);
            try {
                parserConfig(bizResponseSendRequest.data);
            } catch (Exception unused) {
            }
        }
        Logger.m1869i("UploadLogFromDB", "isSendSuccess", Boolean.valueOf(zIsSuccess), "upload log count", Integer.valueOf(list.size()), "upload consume", Long.valueOf(j), "delete consume", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
        try {
            Thread.sleep(100L);
        } catch (Throwable th) {
            Logger.m1872w("UploadLogFromDB", th, new Object[0]);
        }
        return false;
    }

    public final Map<String, String> buildEventRequestMap(List<Log> list) {
        HashMap map = null;
        List<Log> listAddToDelayList = null;
        map = null;
        if (list != null && list.size() != 0) {
            HashMap map2 = new HashMap();
            ArrayList arrayList = null;
            int length = 0;
            for (int i = 0; i < list.size(); i++) {
                Log log = list.get(i);
                if (length > 5242880) {
                    listAddToDelayList = addToDelayList(listAddToDelayList, log);
                    Logger.m1865d("UploadLogFromDB", "log delay to upload because totalUploadSize Exceed. log", log, "totalUploadSize", Integer.valueOf(length));
                } else if (SystemConfigMgr.getInstance().enableDelayLog() && SystemConfigMgr.getInstance().checkDelayLog(LogAssemble.disassemble(log.getContent()))) {
                    listAddToDelayList = addToDelayList(listAddToDelayList, log);
                    if (list.get(i).priority.compareToIgnoreCase("3") >= 0) {
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(list.get(i));
                    }
                    Logger.m1865d("UploadLogFromDB", "log delay to upload because delay config. log", log);
                } else {
                    StringBuilder sb = (StringBuilder) map2.get(log.eventId);
                    if (sb == null) {
                        sb = new StringBuilder();
                        map2.put(log.eventId, sb);
                    } else {
                        sb.append((char) 1);
                        length++;
                    }
                    String content = list.get(i).getContent();
                    sb.append(content);
                    length += content.length();
                }
            }
            if (listAddToDelayList != null) {
                list.removeAll(listAddToDelayList);
            }
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((Log) arrayList.get(i2)).priority = "2";
                }
                LogStoreMgr.getInstance().updateLogPriority(arrayList);
            }
            map = new HashMap();
            this.mUploadByteSize = length;
            for (String str : map2.keySet()) {
                map.put(str, ((StringBuilder) map2.get(str)).toString());
            }
            if (list.size() > 0) {
                this.mAveragePackageSize = this.mUploadByteSize / list.size();
            }
            Logger.m1865d("UploadLogFromDB", "averagePackageSize", Float.valueOf(this.mAveragePackageSize), "mUploadByteSize", Integer.valueOf(this.mUploadByteSize), MUSMonitor.MODULE_MEASURE_KEY_COUNT, Integer.valueOf(list.size()));
        }
        return map;
    }

    public final List<Log> addToDelayList(List<Log> list, Log log) {
        if (list == null) {
            list = new ArrayList<>();
        }
        list.add(log);
        return list;
    }

    public final void reduceWindowSize() {
        int i = this.mWinSize / 2;
        this.mWinSize = i;
        if (i < 1) {
            this.mWinSize = 1;
            this.mFactor = 0;
        } else if (i > 350) {
            this.mWinSize = 350;
        }
        Logger.m1865d("UploadLogFromDB", "winsize", Integer.valueOf(this.mWinSize));
    }

    public final int calPackPackageWindowSize(Boolean bool, long j) {
        if (j < 0) {
            return this.mWinSize;
        }
        float f = this.mUploadByteSize / j;
        if (!bool.booleanValue()) {
            this.mWinSize /= 2;
            this.mFactor++;
        } else {
            if (j > 45000) {
                return this.mWinSize;
            }
            this.mWinSize = (int) ((((double) (f * 45000.0f)) / ((double) this.mAveragePackageSize)) - ((double) this.mFactor));
        }
        int i = this.mWinSize;
        if (i < 1) {
            this.mWinSize = 1;
            this.mFactor = 0;
        } else if (i > 350) {
            this.mWinSize = 350;
        }
        Logger.m1865d("UploadLogFromDB", "winsize", Integer.valueOf(this.mWinSize));
        return this.mWinSize;
    }

    public int getLogCount() {
        if (this.mWinSize == -1) {
            initWinSize();
        }
        return this.mWinSize;
    }

    public void initWinSize() {
        String networkType = NetworkUtil.getNetworkType();
        if ("Wi-Fi".equalsIgnoreCase(networkType)) {
            this.mWinSize = 50;
        } else if (!"4G".equalsIgnoreCase(networkType) && "3G".equalsIgnoreCase(networkType)) {
            this.mWinSize = 30;
        } else {
            this.mWinSize = 40;
        }
        this.mFactor = 0;
    }
}
