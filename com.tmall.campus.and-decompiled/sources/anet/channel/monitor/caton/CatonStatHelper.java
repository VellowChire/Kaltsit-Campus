package anet.channel.monitor.caton;

import anet.channel.appmonitor.AppMonitor;
import anet.channel.statist.CatonFgTotalStatistic;
import anet.channel.statist.CatonTotalStatistic;
import anet.channel.util.ALog;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class CatonStatHelper {
    public static String curEndTime;
    public static String curStartTime;
    public static AtomicBoolean isNetworkChange = new AtomicBoolean(false);
    public static AtomicInteger catonCount = new AtomicInteger(0);
    public static volatile ScheduledExecutorService executorService = null;
    public static volatile ScheduledFuture<?> future = null;
    public static String fgStartTime = null;
    public static String fgEndTime = null;
    public static AtomicBoolean isFgNetworkChange = new AtomicBoolean(false);
    public static AtomicInteger fgCatonCount = new AtomicInteger(0);

    public static void updateNetworkChange(boolean z) {
        isNetworkChange.set(z);
        isFgNetworkChange.set(z);
    }

    public static void updateCatonCount() {
        catonCount.incrementAndGet();
        fgCatonCount.incrementAndGet();
    }

    public static synchronized void commitCatonStat() {
        try {
            String curTime = getCurTime();
            curStartTime = curTime;
            fgStartTime = curTime;
            if (executorService == null) {
                executorService = Executors.newSingleThreadScheduledExecutor();
            }
            future = executorService.scheduleAtFixedRate(new Runnable() { // from class: anet.channel.monitor.caton.CatonStatHelper.1
                @Override // java.lang.Runnable
                public void run() {
                    CatonStatHelper.curEndTime = CatonStatHelper.getCurTime();
                    CatonTotalStatistic catonTotalStatistic = new CatonTotalStatistic(CatonStatHelper.curStartTime, CatonStatHelper.curEndTime, CatonStatHelper.isNetworkChange.get(), CatonStatHelper.catonCount.get());
                    ALog.m356e("awcn.CatonStatHelper", "commitCatonStat ", null, new Object[0]);
                    AppMonitor.getInstance().commitStat(catonTotalStatistic);
                    CatonStatHelper.forward(CatonStatHelper.curEndTime);
                }
            }, 100L, 100L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void commitFgCatonStat() {
        String curTime = getCurTime();
        fgEndTime = curTime;
        CatonFgTotalStatistic catonFgTotalStatistic = new CatonFgTotalStatistic("fg", fgStartTime, fgEndTime, isFgNetworkChange.get(), fgCatonCount.get(), diffTime(fgStartTime, curTime));
        ALog.m356e("awcn.CatonStatHelper", "commitFgCatonStat ", null, new Object[0]);
        AppMonitor.getInstance().commitStat(catonFgTotalStatistic);
        fgForward();
    }

    public static synchronized void shutdownThread() {
        if (executorService != null && future != null) {
            future.cancel(true);
            executorService.shutdown();
            executorService = null;
        }
    }

    public static void fgForward() {
        isFgNetworkChange.set(false);
        fgCatonCount.set(0);
        fgStartTime = null;
        fgEndTime = null;
    }

    public static void forward(String str) {
        isNetworkChange.set(false);
        catonCount.set(0);
        curStartTime = str;
        curEndTime = null;
    }

    public static String getCurTime() {
        return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());
    }

    public static synchronized double diffTime(String str, String str2) {
        double time = -1.0d;
        if (str != null && str2 != null) {
            if (!str.isEmpty() && !str2.isEmpty()) {
                try {
                    SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
                    time = ((simpleDateFormat.parse(str2).getTime() - simpleDateFormat.parse(str).getTime()) * 1.0d) / 60000.0d;
                } catch (ParseException e) {
                    ALog.m356e("awcn.CatonStatHelper", "diffTime parse fail, e " + e.toString(), null, new Object[0]);
                } catch (Exception e2) {
                    ALog.m356e("awcn.CatonStatHelper", "diffTime fail, e " + e2.toString(), null, new Object[0]);
                }
                return time;
            }
        }
        return -1.0d;
    }
}
