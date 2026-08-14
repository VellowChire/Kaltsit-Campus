package anet.channel.status;

import anet.channel.AwcnConfig;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.SessionGetCallback;
import anet.channel.entity.SessionType;
import anet.channel.statist.RequestStatistic;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import anet.channel.util.StringUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import java.util.Random;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import p007cj.mobile.utils.videocache.Pinger;

/* JADX INFO: loaded from: classes.dex */
public class NetworkFullLowLatency {
    public static Random random = new Random();
    public static final String[] PING_HOST = {"heic.alicdn.com", "gw.alicdn.com"};
    public static volatile AtomicBoolean isPinging = new AtomicBoolean(false);
    public static volatile AtomicLong pingReqCount = new AtomicLong(0);
    public static volatile AtomicLong pingingCount = new AtomicLong(0);
    public static volatile ScheduledFuture<?> future = null;
    public static ScheduledThreadPoolExecutor scheduledPingExecutor = null;

    public static boolean isNetFullLowLatencyEnable(RequestStatistic requestStatistic, String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (AwcnConfig.isAllowNetFullLowLatencyEnable() && AwcnConfig.isUrlInLowLatencyWhiteList(str)) {
                if (!str.startsWith("h5.m.taobao.com/taolive/video") && !str.contains("BizName=taobaolive") && !str.contains("bizType=taolive")) {
                    String simOp = NetworkStatusHelper.getSimOp();
                    if (AwcnConfig.isMncBlack(str2, simOp)) {
                        updateStatistic(requestStatistic, str2, jCurrentTimeMillis, "mnc", simOp);
                        return false;
                    }
                    updateStatistic(requestStatistic, str2, jCurrentTimeMillis, Pinger.PING_REQUEST, simOp);
                    return true;
                }
                updateStatistic(requestStatistic, str2, jCurrentTimeMillis, "live", str);
                return false;
            }
            StringBuilder sb = new StringBuilder();
            sb.append("isNetFullLowLatencyEnable = ");
            sb.append(AwcnConfig.isAllowNetFullLowLatencyEnable() ? "true " : "false");
            updateStatistic(requestStatistic, str2, jCurrentTimeMillis, "nowhite", sb.toString());
            return false;
        } catch (Throwable th) {
            updateStatistic(requestStatistic, str2, jCurrentTimeMillis, "error", th.toString());
            return false;
        }
    }

    public static void updateStatistic(RequestStatistic requestStatistic, String str, long j, String str2, String str3) {
        requestStatistic.lowLatencyType = str2;
        requestStatistic.lowLatencyTime = System.currentTimeMillis() - j;
        ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [isNetFullLowLatencyEnable] lowLatencyType=" + str2, str, "lowLatencyTime", Long.valueOf(requestStatistic.lowLatencyTime), "msg", str3);
    }

    public static synchronized void dueToNetFullLowLatency(RequestStatistic requestStatistic, String str, final SessionCenter sessionCenter, final String str2) {
        try {
            ThreadPoolExecutorFactory.submitBackupTask(new Runnable() { // from class: anet.channel.status.NetworkFullLowLatency.1
                @Override // java.lang.Runnable
                public void run() {
                    NetworkFullLowLatency.pingReqCount.incrementAndGet();
                    ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] ping req ++!!", str2, "pingReqCount", Long.valueOf(NetworkFullLowLatency.pingReqCount.get()));
                    if (NetworkFullLowLatency.isPinging.get()) {
                        ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] ping already start!!", str2, "pingReqCount", Long.valueOf(NetworkFullLowLatency.pingReqCount.get()));
                        return;
                    }
                    ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] ping start!!", str2, "pingReqCount", Long.valueOf(NetworkFullLowLatency.pingReqCount.get()));
                    NetworkFullLowLatency.isPinging.set(true);
                    if (sessionCenter == null) {
                        NetworkFullLowLatency.isPinging.set(false);
                        ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] sessionCenter instance is null!!", str2, "pingReqCount", Long.valueOf(NetworkFullLowLatency.pingReqCount.get()));
                        return;
                    }
                    for (String str3 : NetworkFullLowLatency.PING_HOST) {
                        Session sessionBySessionPool = sessionCenter.getSessionBySessionPool(str3, SessionType.LONG_LINK);
                        if (sessionBySessionPool != null) {
                            NetworkFullLowLatency.doTask(str2, sessionBySessionPool);
                            return;
                        }
                    }
                    String[] strArr = NetworkFullLowLatency.PING_HOST;
                    final String strBuildKey = StringUtils.buildKey("https", strArr[NetworkFullLowLatency.random.nextInt(strArr.length)]);
                    sessionCenter.asyncGet(HttpUrl.parse(strBuildKey), SessionType.LONG_LINK, C3774b.f5560a, new SessionGetCallback() { // from class: anet.channel.status.NetworkFullLowLatency.1.1
                        @Override // anet.channel.SessionGetCallback
                        public void onSessionGetSuccess(Session session) {
                            ALog.m356e("anet.NetworkFullLowLatency", "[low latency] onSessionGetSuccess！", str2, "newSession", session.mSeq, "pingReqCount", Long.valueOf(NetworkFullLowLatency.pingReqCount.get()), "url", strBuildKey);
                            if (NetworkFullLowLatency.pingReqCount.get() > 0) {
                                NetworkFullLowLatency.doTask(str2, session);
                            }
                        }

                        @Override // anet.channel.SessionGetCallback
                        public void onSessionGetFail() {
                            NetworkFullLowLatency.isPinging.set(false);
                            ALog.m356e("anet.NetworkFullLowLatency", "[low latency] onSessionGetFail! ", str2, "url", strBuildKey);
                        }
                    });
                }
            });
        } catch (Throwable th) {
            isPinging.set(false);
            ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] fail!!", str2, "error", th);
        }
    }

    public static void doTask(final String str, final Session session) {
        if (scheduledPingExecutor == null) {
            ThreadPoolExecutorFactory.initScheduledPingExecutor();
        }
        future = scheduledPingExecutor.scheduleAtFixedRate(new Runnable() { // from class: anet.channel.status.NetworkFullLowLatency.2
            @Override // java.lang.Runnable
            public void run() {
                NetworkFullLowLatency.pingingCount.incrementAndGet();
                ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [dueToNetFullLowLatency] ping session=" + session.mSeq, str, "pingReqCount", Long.valueOf(NetworkFullLowLatency.pingReqCount.get()), "pingingCount", Long.valueOf(NetworkFullLowLatency.pingingCount.get()));
                session.ping(true, 1000);
            }
        }, 0L, AwcnConfig.getPingTime(), TimeUnit.MILLISECONDS);
    }

    public static synchronized void finishTask(boolean z, String str) {
        if (z) {
            try {
                pingReqCount.decrementAndGet();
                ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [finishTask] ping req --!!", str, "pingReqCount", Long.valueOf(pingReqCount.get()), "pingingCount", Long.valueOf(pingingCount.get()));
            } catch (Throwable th) {
                ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [finishTask] fail!!", str, "error", th);
            }
        }
        if (pingReqCount.get() == 0 || pingingCount.get() == 1000) {
            if (isPinging.get()) {
                isPinging.set(false);
                ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [finishTask] isPinging reset!!", str, "pingReqCount", Long.valueOf(pingReqCount.get()), "pingingCount", Long.valueOf(pingingCount.get()));
            }
            if (scheduledPingExecutor != null && future != null) {
                future.cancel(true);
                scheduledPingExecutor.shutdown();
                scheduledPingExecutor = null;
                future = null;
                pingingCount.set(0L);
                ALog.m356e("anet.NetworkFullLowLatency", "[low latency] [finishTask] ping end!! ", str, "pingReqCount", Long.valueOf(pingReqCount.get()), "pingingCount", Long.valueOf(pingingCount.get()));
            }
        }
    }
}
