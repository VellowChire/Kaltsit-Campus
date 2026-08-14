package anetwork.channel.monitor;

import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.detect.DetectHistoryRecord;
import anet.channel.detect.WifiDetector;
import anet.channel.statist.WifiFgDetectStatic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.AppLifecycle;
import anetwork.channel.NetworkCallBack$FinishListener;
import anetwork.channel.NetworkEvent$FinishEvent;
import anetwork.channel.degrade.DegradableNetwork;
import anetwork.channel.entity.RequestImpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class WifiFgDetector {
    public static AtomicInteger seq = new AtomicInteger(1);
    public static AtomicInteger lastDetectType = new AtomicInteger(-1);
    public static CopyOnWriteArraySet<String> requestList = null;
    public static int continueTimeoutCount = 0;
    public static int periodTimeoutCount = 0;
    public static long startTime = -1;
    public static long endTime = -1;
    public static AtomicBoolean isInit = new AtomicBoolean(false);
    public static NetworkStatusHelper.INetworkStatusChangeListener networkStatusChangeListener = new NetworkStatusHelper.INetworkStatusChangeListener() { // from class: anetwork.channel.monitor.WifiFgDetector.1
        @Override // anet.channel.status.NetworkStatusHelper.INetworkStatusChangeListener
        public void onNetworkStatusChanged(NetworkStatusHelper.NetworkStatus networkStatus) {
            WifiFgDetector.startDetect(true);
        }
    };
    public static AppLifecycle.AppLifecycleListener appLifecycleListener = new AppLifecycle.AppLifecycleListener() { // from class: anetwork.channel.monitor.WifiFgDetector.2
        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void background() {
        }

        @Override // anet.channel.util.AppLifecycle.AppLifecycleListener
        public void forground() {
            WifiFgDetector.startDetect(true);
        }
    };

    public interface IOneDetectFinishCb {
        void onRequestFinish(boolean z);
    }

    public static void registerListener() {
        try {
            if (isInit.compareAndSet(false, true)) {
                ALog.m356e("awcn.WifiFgDetector", "registerListener wifiFgDetect", null, new Object[0]);
                NetworkStatusHelper.addStatusChangeListener(networkStatusChangeListener);
                AppLifecycle.registerLifecycleListener(appLifecycleListener);
            }
        } catch (Exception e) {
            ALog.m355e("awcn.WifiFgDetector", "[registerListener] wifiFgDetect error", null, e, new Object[0]);
        }
    }

    public static void updateWifiFgDetect(final int i, final String str, final boolean z, final int i2) {
        ThreadPoolExecutorFactory.submitBackupTask(new Runnable() { // from class: anetwork.channel.monitor.WifiFgDetector.3
            @Override // java.lang.Runnable
            public void run() {
                if (AwcnConfig.isWifiUnavailableUseCellOptOpened()) {
                    if (!z) {
                        WifiFgDetector.clearWifiFgStatus();
                        return;
                    }
                    if (AwcnConfig.isHostInWifiFgForceCellWhiteList(str)) {
                        if (i <= 0 || !z || i2 > 0) {
                            WifiFgDetector.updateWifiFgStatus();
                        } else {
                            WifiFgDetector.clearWifiFgStatus();
                            return;
                        }
                    }
                    WifiFgDetector.startDetect(false);
                }
            }
        });
    }

    public static void startDetect(boolean z) {
        final NetworkStatusHelper.NetworkStatus status = NetworkStatusHelper.getStatus();
        if (!status.isWifi() || GlobalAppRuntimeInfo.isAppBackground()) {
            clearWifiFgStatus();
            ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt][DetectOpt] not wifi or isAppBackground", null, "isWifi", Boolean.valueOf(status.isWifi()), "isAppBackground", Boolean.valueOf(GlobalAppRuntimeInfo.isAppBackground()));
            return;
        }
        String uniqueId = NetworkStatusHelper.getUniqueId(status);
        if ("error".equalsIgnoreCase(uniqueId)) {
            clearWifiFgStatus();
            ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt]startWifiFgDetect uniqueId = error", null, new Object[0]);
        } else if (isNeedDetect(uniqueId, z)) {
            ThreadPoolExecutorFactory.submitHRTask(new Runnable() { // from class: anetwork.channel.monitor.WifiFgDetector.4
                @Override // java.lang.Runnable
                public void run() {
                    ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt][DetectOpt] run startDetect!", null, "requestList", WifiFgDetector.requestList);
                    ArrayList arrayList = new ArrayList();
                    int size = WifiFgDetector.requestList.size();
                    Iterator it = WifiFgDetector.requestList.iterator();
                    while (it.hasNext()) {
                        WifiFgDetector.startOneDetect(status, (String) it.next(), arrayList, size);
                    }
                }
            });
        }
    }

    public static void startOneDetect(final NetworkStatusHelper.NetworkStatus networkStatus, String str, final List<DetectHistoryRecord.DetectRecord> list, int i) {
        final String str2 = "WifiFgDetect" + seq.getAndIncrement();
        final WifiFgDetectStatic wifiFgDetectStatic = new WifiFgDetectStatic(str);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        WifiFgDetectTask.startWifiFgDetectOneTask(str, str2, new IOneDetectFinishCb() { // from class: anetwork.channel.monitor.WifiFgDetector.5
            @Override // anetwork.channel.monitor.WifiFgDetector.IOneDetectFinishCb
            public void onRequestFinish(boolean z) {
                if (!GlobalAppRuntimeInfo.isAppBackground() || z) {
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    String uniqueId = NetworkStatusHelper.getUniqueId(networkStatus);
                    if (z) {
                        WifiDetector.detectWifiFgHistoryRecord.update(uniqueId, true);
                    } else {
                        list.add(WifiDetector.detectWifiFgHistoryRecord.createDetectRecord(false));
                        if (list.size() >= 2) {
                            WifiDetector.detectWifiFgHistoryRecord.update(uniqueId, false);
                        }
                    }
                    WifiFgDetectStatic wifiFgDetectStatic2 = wifiFgDetectStatic;
                    wifiFgDetectStatic2.uniqueId = uniqueId;
                    wifiFgDetectStatic2.detectTime = jCurrentTimeMillis2 - jCurrentTimeMillis;
                    wifiFgDetectStatic.ret = z ? 1 : 0;
                    AppMonitor.getInstance().commitStat(wifiFgDetectStatic);
                    ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt] [DetectOpt] onRequestFinish:", str2, "uniqueId", uniqueId, "enable", Boolean.valueOf(z), "detectRecordList", list);
                }
            }
        });
    }

    public static synchronized boolean isNeedDetect(String str, boolean z) {
        boolean z2;
        try {
            CopyOnWriteArraySet<String> copyOnWriteArraySet = requestList;
            if (copyOnWriteArraySet == null || copyOnWriteArraySet.isEmpty()) {
                CopyOnWriteArraySet<String> copyOnWriteArraySet2 = new CopyOnWriteArraySet<>();
                requestList = copyOnWriteArraySet2;
                copyOnWriteArraySet2.add("https://guide-acs.m.taobao.com/gw/mtop.common.gettimestamp/1.0");
                requestList.add("https://gw.alicdn.com/status.taobao");
            }
            if (z) {
                ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt][DetectOpt] need wifi fg detect, isStatusChangeDetect is true ", null, new Object[0]);
                return true;
            }
            if (WifiDetector.detectWifiFgHistoryRecord == null) {
                WifiDetector.detectWifiFgHistoryRecord = new DetectHistoryRecord("networksdk_wifi_fg_history_records");
            }
            boolean z3 = continueTimeoutCount >= AwcnConfig.getContinueTimeoutCount();
            long j = endTime;
            long j2 = -1;
            if (j != -1) {
                long j3 = startTime;
                if (j3 != -1) {
                    j2 = j - j3;
                }
            }
            boolean z4 = j2 >= AwcnConfig.getPeriodTime() * 1000 && periodTimeoutCount >= AwcnConfig.getPeriodTimeoutCount();
            if (z3 || z4) {
                ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt][DetectOpt] detect condition true", null, "continueTimeoutCount", Integer.valueOf(continueTimeoutCount), "periodTimeoutCount", Integer.valueOf(periodTimeoutCount), "periodTime", Long.valueOf(j2));
                z2 = true;
            } else {
                z2 = false;
            }
            DetectHistoryRecord detectHistoryRecord = WifiDetector.detectWifiFgHistoryRecord;
            if (detectHistoryRecord != null && detectHistoryRecord.isNeedsWifiFgDetect(str, z2)) {
                ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt][DetectOpt] need wifi fg detect, isNeedsWifiFgDetect is true ", null, new Object[0]);
                clearWifiFgStatus();
                return true;
            }
            ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt][DetectOpt] not need wifi fg detect, condition is false", null, "continueTimeoutCount", Integer.valueOf(continueTimeoutCount), "periodTimeoutCount", Integer.valueOf(periodTimeoutCount), "periodTime", Long.valueOf(j2));
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void clearWifiFgStatus() {
        startTime = -1L;
        endTime = -1L;
        continueTimeoutCount = 0;
        periodTimeoutCount = 0;
    }

    public static synchronized void updateWifiFgStatus() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (startTime == -1) {
                startTime = jCurrentTimeMillis;
            }
            endTime = jCurrentTimeMillis;
            continueTimeoutCount++;
            periodTimeoutCount++;
        } catch (Throwable th) {
            throw th;
        }
    }

    public static class WifiFgDetectTask implements NetworkCallBack$FinishListener {
        public IOneDetectFinishCb oneDetectFinishCb;
        public String seq;
        public String url;

        public WifiFgDetectTask(String str, String str2, IOneDetectFinishCb iOneDetectFinishCb) {
            this.url = str;
            this.seq = str2;
            this.oneDetectFinishCb = iOneDetectFinishCb;
        }

        public Future start() {
            String str;
            RequestImpl requestImpl = new RequestImpl(this.url);
            requestImpl.setReadTimeout(AwcnConfig.getDetectReadTimeOut());
            requestImpl.setSeqNo(this.seq);
            if (AwcnConfig.isWifiDetectOptOpened()) {
                if (WifiFgDetector.lastDetectType.get() == 1) {
                    WifiFgDetector.lastDetectType.set(0);
                    str = "long_link";
                } else {
                    WifiFgDetector.lastDetectType.set(1);
                    str = "short_link";
                }
                ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt][DetectOpt] start! ", this.seq, AgooConstants.MESSAGE_FLAG, str);
            } else {
                str = "true";
            }
            requestImpl.setExtProperty("f-wifi-detect-req", str);
            requestImpl.setExtProperty("EnableCookie", "false");
            return new DegradableNetwork(GlobalAppRuntimeInfo.getContext()).asyncSend(requestImpl, null, null, this);
        }

        @Override // anetwork.channel.NetworkCallBack$FinishListener
        public void onFinished(NetworkEvent$FinishEvent networkEvent$FinishEvent, Object obj) {
            int httpCode = networkEvent$FinishEvent.getHttpCode();
            ALog.m356e("awcn.WifiFgDetector", "[wifi fg detect opt][DetectOpt] onFinished", this.seq, "code", Integer.valueOf(httpCode));
            this.oneDetectFinishCb.onRequestFinish((httpCode == -202 || httpCode == -200 || httpCode == -401 || httpCode == -400 || httpCode == -406 || httpCode == -402) ? false : true);
        }

        public static void startWifiFgDetectOneTask(String str, String str2, IOneDetectFinishCb iOneDetectFinishCb) {
            new WifiFgDetectTask(str, str2, iOneDetectFinishCb).start();
        }
    }
}
