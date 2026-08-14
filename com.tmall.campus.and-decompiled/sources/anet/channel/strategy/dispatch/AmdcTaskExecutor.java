package anet.channel.strategy.dispatch;

import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.dispatch.HttpDispatcher;
import anet.channel.strategy.utils.AmdcThreadPoolExecutor;
import anet.channel.util.ALog;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class AmdcTaskExecutor {
    public static Random random = new Random();
    public Map<String, Object> cachedParams;
    public AtomicBoolean firstRequest = new AtomicBoolean(true);

    /* JADX WARN: Removed duplicated region for block: B:22:0x0051 A[Catch: all -> 0x0032, TryCatch #0 {all -> 0x0032, blocks: (B:5:0x0018, B:9:0x0029, B:22:0x0051, B:39:0x0162, B:16:0x0039, B:18:0x0041, B:20:0x0049, B:23:0x00ae, B:25:0x00b2, B:27:0x00c0, B:29:0x00c8, B:31:0x00d9, B:30:0x00cf, B:32:0x0106, B:34:0x0126, B:35:0x0129, B:37:0x0136, B:38:0x013c), top: B:45:0x0018, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void addTask(boolean z, Map<String, Object> map, int i, boolean z2, boolean z3, int i2) {
        int iNextInt;
        try {
            map.put("Env", GlobalAppRuntimeInfo.getEnv());
            synchronized (this) {
                try {
                    boolean zIsAllowForceAmdcEnable = AwcnConfig.isAllowForceAmdcEnable();
                    if (!zIsAllowForceAmdcEnable || (!z2 && !z3 && !this.firstRequest.compareAndSet(true, false))) {
                        if (!zIsAllowForceAmdcEnable && z3 && (i == HttpDispatcher.AmdcConditionType.LAUNCH_AMDC.ordinal() || i == HttpDispatcher.AmdcConditionType.NETWORK_CHANGE_AMDC.ordinal() || i == HttpDispatcher.AmdcConditionType.VPN_AMDC.ordinal())) {
                            AmdcTask amdcTask = new AmdcTask(z, map, i2);
                            amdcTask.isVpnProxy.set(z2);
                            amdcTask.isForceSend.set(z3);
                            amdcTask.statusChangeType.set(i);
                            amdcTask.isForceUpdate.set(true);
                            AmdcThreadPoolExecutor.submitTask(amdcTask);
                            ALog.m356e("awcn.AmdcThreadPoolExecutor", "[ap] addTask, first or vpn amdc request! ", null, "params", map, "isVpnProxy", Boolean.valueOf(z2), "isForceSend", Boolean.valueOf(z3), "isAllowForceAmdc", Boolean.valueOf(zIsAllowForceAmdcEnable), "cacheFlag", Integer.valueOf(i2));
                        } else {
                            Map<String, Object> map2 = this.cachedParams;
                            if (map2 == null) {
                                this.cachedParams = map;
                                AmdcTask amdcTask2 = new AmdcTask(z, i2);
                                amdcTask2.statusChangeType.set(i);
                                if (zIsAllowForceAmdcEnable && this.firstRequest.compareAndSet(true, false)) {
                                    amdcTask2.isForceUpdate.set(true);
                                    iNextInt = 0;
                                } else {
                                    iNextInt = random.nextInt(3000) + 2000;
                                }
                                ALog.m356e("awcn.AmdcThreadPoolExecutor", "[ap] merge amdc first amdc request", null, "delay", Integer.valueOf(iNextInt), "isAllowForceAmdc", Boolean.valueOf(zIsAllowForceAmdcEnable), "cacheFlag", Integer.valueOf(i2));
                                AmdcThreadPoolExecutor.scheduleTask(amdcTask2, iNextInt);
                            } else {
                                Set set = (Set) map2.get("hosts");
                                Set set2 = (Set) map.get("hosts");
                                if (map.get("Env") != this.cachedParams.get("Env")) {
                                    this.cachedParams = map;
                                } else if (set.size() + set2.size() <= 40) {
                                    set2.addAll(set);
                                    this.cachedParams = map;
                                } else {
                                    ALog.m356e("awcn.AmdcThreadPoolExecutor", "[ap] merge amdc not first amdc request", null, "isAllowForceAmdc", Boolean.valueOf(zIsAllowForceAmdcEnable), "cacheFlag", Integer.valueOf(i2));
                                    AmdcThreadPoolExecutor.submitTask(new AmdcTask(z, map, i2));
                                }
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception unused) {
        }
    }

    public class AmdcTask implements Runnable {
        public Map<String, Object> params;
        public AtomicBoolean isForceCellular = new AtomicBoolean();
        public AtomicBoolean isVpnProxy = new AtomicBoolean();
        public AtomicBoolean isForceSend = new AtomicBoolean();
        public AtomicBoolean isForceUpdate = new AtomicBoolean();
        public AtomicInteger statusChangeType = new AtomicInteger();
        public AtomicInteger cacheFlag = new AtomicInteger();

        public AmdcTask(boolean z, Map<String, Object> map, int i) {
            this.params = map;
            this.isForceCellular.set(z);
            this.cacheFlag.set(i);
        }

        public AmdcTask(boolean z, int i) {
            this.isForceCellular.set(z);
            this.cacheFlag.set(i);
        }

        @Override // java.lang.Runnable
        public void run() {
            Map<String, Object> map;
            try {
                ALog.m356e("awcn.AmdcThreadPoolExecutor", "[ap] amdc task run, isVpnProxy=" + this.isVpnProxy.get(), null, new Object[0]);
                Map<String, Object> map2 = this.params;
                if (map2 == null) {
                    synchronized (AmdcTaskExecutor.class) {
                        map = AmdcTaskExecutor.this.cachedParams;
                        AmdcTaskExecutor.this.cachedParams = null;
                    }
                    map2 = map;
                }
                if (!NetworkStatusHelper.isConnected()) {
                    ALog.m356e("awcn.AmdcThreadPoolExecutor", "amdc task not isConnected", null, new Object[0]);
                    return;
                }
                if (GlobalAppRuntimeInfo.getEnv() != map2.get("Env")) {
                    ALog.m359w("awcn.AmdcThreadPoolExecutor", "task's env changed", null, new Object[0]);
                    return;
                }
                AmdcStatistic amdcStatistic = new AmdcStatistic();
                amdcStatistic.startTime = System.currentTimeMillis();
                amdcStatistic.seqNo = "AMDC" + DispatchCore.seq.incrementAndGet();
                amdcStatistic.launchCacheFlag = this.cacheFlag.get();
                Map mapBuildParamMap = DispatchParamBuilder.buildParamMap(map2, amdcStatistic);
                amdcStatistic.buildParamEndTime = System.currentTimeMillis();
                amdcStatistic.buildParamTime = System.currentTimeMillis() - amdcStatistic.startTime;
                amdcStatistic.isForceCellular = this.isForceCellular.get();
                amdcStatistic.isVpnProxy = this.isVpnProxy.get();
                amdcStatistic.isForceSend = this.isForceSend.get();
                amdcStatistic.isForceUpdate = this.isForceUpdate.get();
                amdcStatistic.statusChangeType = this.statusChangeType.get();
                DispatchCore.sendRequest(mapBuildParamMap, amdcStatistic);
            } catch (Exception e) {
                ALog.m355e("awcn.AmdcThreadPoolExecutor", "[ap] exec amdc task failed.", null, e, new Object[0]);
            }
        }
    }
}
