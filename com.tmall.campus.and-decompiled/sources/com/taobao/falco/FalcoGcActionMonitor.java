package com.taobao.falco;

import android.annotation.TargetApi;
import android.os.Debug;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.opentracing.impl.Utils;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.concurrent.TimeUnit;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoGcActionMonitor {
    public static volatile boolean sEnableGcMonitor = false;
    public static volatile boolean sEnableInteractiveMonitor = false;
    public static volatile boolean sEnableWeakMonitor = false;
    public static FalcoSpan sSpan;
    public static final HashSet<WeakGcRecord> sWeakGcRecords = new HashSet<>();
    public static final WeakGcRecord sAccumulatedWeakRecord = new WeakGcRecord();
    public static WeakReference<GcWatcher> sGcWatcher = null;
    public static volatile FalcoInteractiveGcMonitor sInteractiveGcMonitor = null;
    public static boolean sHasRegisteredToUt = false;
    public static SystemGcRecord sLastSystemRecord = null;
    public final SceneContext mSceneContext = new SceneContext();
    public WeakGcRecord mWeakRecord = null;
    public SystemGcRecord mStartRecord = null;
    public boolean mStartAfterFinished = true;
    public volatile boolean mRunning = false;
    public int mRefCount = 0;

    public static long diffLongSafely(long j, long j2) {
        if (j == -1 || j2 == -1) {
            return -1L;
        }
        return j2 - j;
    }

    public static /* synthetic */ int access$404(FalcoGcActionMonitor falcoGcActionMonitor) {
        int i = falcoGcActionMonitor.mRefCount + 1;
        falcoGcActionMonitor.mRefCount = i;
        return i;
    }

    public static /* synthetic */ int access$406(FalcoGcActionMonitor falcoGcActionMonitor) {
        int i = falcoGcActionMonitor.mRefCount - 1;
        falcoGcActionMonitor.mRefCount = i;
        return i;
    }

    public static void init(boolean z, boolean z2, boolean z3) {
        sEnableGcMonitor = z;
        sEnableInteractiveMonitor = z2;
        sEnableWeakMonitor = z3;
        if (!sEnableGcMonitor) {
            ALog.m356e("falco.gc", "[init] monitor not enabled", null, new Object[0]);
            return;
        }
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer != null) {
            sSpan = falcoTracer.buildSpan("falco_gc", "gc").withStartTimestamp(System.currentTimeMillis()).start("MobileService");
        } else {
            ALog.m356e("falco.gc", "[constructor] tracer is null", null, new Object[0]);
            sSpan = null;
        }
        if (sEnableWeakMonitor) {
            sWeakGcRecords.add(sAccumulatedWeakRecord);
            sGcWatcher = new WeakReference<>(new GcWatcher());
        }
        if (sEnableInteractiveMonitor) {
            sInteractiveGcMonitor = new FalcoInteractiveGcMonitor();
            sInteractiveGcMonitor.init();
        }
    }

    public void setTopic(String str) {
        this.mSceneContext.topic = str;
    }

    public void setSimpleTopic(String str) {
        this.mSceneContext.simpleTopic = str;
    }

    public void setTopicFalcoId(String str) {
        this.mSceneContext.topicFalcoId = str;
    }

    public void setFromPageName(String str) {
        this.mSceneContext.fromPageName = str;
    }

    public void setFromPageUrl(String str) {
        this.mSceneContext.fromPageUrl = str;
    }

    public void setPageName(String str) {
        this.mSceneContext.pageName = str;
    }

    public void setPageUrl(String str) {
        this.mSceneContext.pageUrl = str;
    }

    public long getRecordStartTimestamp() {
        SystemGcRecord systemGcRecord = this.mStartRecord;
        if (systemGcRecord != null) {
            return systemGcRecord.timeStamp;
        }
        return -1L;
    }

    public void start() {
        if (sEnableGcMonitor) {
            this.mRunning = true;
            ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.1
                @Override // java.lang.Runnable
                public void run() {
                    FalcoGcActionMonitor.this.doStart();
                }
            });
            sInteractiveGcMonitor.onGcMonitorStart(this.mSceneContext.topic);
        }
    }

    public FalcoGcActionMonitor addRuntimeReference() {
        if (sEnableGcMonitor && this.mRunning) {
            ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.2
                @Override // java.lang.Runnable
                public void run() {
                    FalcoGcActionMonitor.access$404(FalcoGcActionMonitor.this);
                }
            });
        }
        return this;
    }

    public void stageOnceDelayedDefault() {
        stageOnceDelayed(3);
    }

    public void stageOnceDelayed(final int i) {
        if (sEnableGcMonitor && this.mRunning) {
            ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.3
                @Override // java.lang.Runnable
                public void run() {
                    FalcoGcActionMonitor.this.doStageOnceDelayed(i);
                }
            });
            sInteractiveGcMonitor.onGcMonitorFinish(this.mSceneContext.topic);
        }
    }

    public void recycle() {
        if (sEnableGcMonitor && this.mRunning) {
            final WeakGcRecord weakGcRecord = this.mWeakRecord;
            ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.4
                @Override // java.lang.Runnable
                public void run() {
                    FalcoGcActionMonitor.access$406(FalcoGcActionMonitor.this);
                    if (FalcoGcActionMonitor.this.mRefCount < 0) {
                        FalcoGcActionMonitor.this.mRefCount = 0;
                    }
                    if (FalcoGcActionMonitor.this.mRefCount == 0) {
                        FalcoGcActionMonitor.this.mRunning = false;
                        FalcoGcActionMonitor.this.mStartAfterFinished = true;
                        WeakGcRecord weakGcRecord2 = weakGcRecord;
                        if (weakGcRecord2.waitingTaskCount <= 0) {
                            FalcoGcActionMonitor.sWeakGcRecords.remove(weakGcRecord);
                        } else {
                            weakGcRecord2.shouldBeRemoved = true;
                        }
                    }
                }
            });
        }
    }

    public void finishDelayedDefault() {
        finishDelayed(3);
    }

    public void finishDelayed(final int i) {
        if (sEnableGcMonitor && this.mRunning) {
            this.mRunning = false;
            ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.5
                @Override // java.lang.Runnable
                public void run() {
                    FalcoGcActionMonitor.this.doFinishDelayed(i);
                }
            });
            sInteractiveGcMonitor.onGcMonitorFinish(this.mSceneContext.topic);
        }
    }

    public void tickOnce() {
        if (sEnableGcMonitor) {
            final SceneContext sceneContextSaveSceneContext = saveSceneContext();
            ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.6
                @Override // java.lang.Runnable
                public void run() {
                    FalcoGcActionMonitor.commitGcRecord(SceneIdentifier.getProcessStartTime(), System.currentTimeMillis(), sceneContextSaveSceneContext, FalcoGcActionMonitor.getRecentGcRecord(), FalcoGcActionMonitor.sAccumulatedWeakRecord);
                }
            });
            sInteractiveGcMonitor.onGcMonitorTickOnce(this.mSceneContext.topic);
        }
    }

    public final void doStart() {
        if (this.mStartAfterFinished) {
            this.mWeakRecord = new WeakGcRecord();
        } else {
            WeakGcRecord weakGcRecord = this.mWeakRecord;
            weakGcRecord.gcMaxRate = -1.0d;
            weakGcRecord.gcExceedCount = -1L;
            weakGcRecord.gcMaxUsed = -1L;
            weakGcRecord.gcMaxTotal = -1L;
        }
        this.mStartAfterFinished = false;
        this.mStartRecord = getRecentGcRecord();
        sWeakGcRecords.add(this.mWeakRecord);
    }

    public final void doStageOnceDelayed(int i) {
        final SceneContext sceneContextSaveSceneContext = saveSceneContext();
        final WeakGcRecord weakGcRecord = this.mWeakRecord;
        final SystemGcRecord systemGcRecord = this.mStartRecord;
        weakGcRecord.waitingTaskCount++;
        ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.7
            @Override // java.lang.Runnable
            public void run() {
                SystemGcRecord recentGcRecord = FalcoGcActionMonitor.getRecentGcRecord();
                FalcoGcActionMonitor.commitGcRecord(systemGcRecord.timeStamp, recentGcRecord.timeStamp, sceneContextSaveSceneContext, FalcoGcActionMonitor.diffGcRecord(systemGcRecord, recentGcRecord), weakGcRecord);
                WeakGcRecord weakGcRecord2 = weakGcRecord;
                int i2 = weakGcRecord2.waitingTaskCount - 1;
                weakGcRecord2.waitingTaskCount = i2;
                if (i2 > 0 || !weakGcRecord2.shouldBeRemoved) {
                    return;
                }
                FalcoGcActionMonitor.sWeakGcRecords.remove(weakGcRecord);
            }
        }, i, TimeUnit.SECONDS);
    }

    public final void doFinishDelayed(int i) {
        this.mStartAfterFinished = true;
        final SceneContext sceneContextSaveSceneContext = saveSceneContext();
        final WeakGcRecord weakGcRecord = this.mWeakRecord;
        final SystemGcRecord systemGcRecord = this.mStartRecord;
        ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.8
            @Override // java.lang.Runnable
            public void run() {
                FalcoGcActionMonitor.sWeakGcRecords.remove(weakGcRecord);
                SystemGcRecord recentGcRecord = FalcoGcActionMonitor.getRecentGcRecord();
                FalcoGcActionMonitor.commitGcRecord(systemGcRecord.timeStamp, recentGcRecord.timeStamp, sceneContextSaveSceneContext, FalcoGcActionMonitor.diffGcRecord(systemGcRecord, recentGcRecord), weakGcRecord);
            }
        }, i, TimeUnit.SECONDS);
    }

    public final SceneContext saveSceneContext() {
        SceneContext sceneContext = new SceneContext();
        SceneContext sceneContext2 = this.mSceneContext;
        String str = sceneContext2.topic;
        if (str == null) {
            str = "";
        }
        sceneContext.topic = str;
        String str2 = sceneContext2.simpleTopic;
        if (str2 != null) {
            str = str2;
        }
        sceneContext.simpleTopic = str;
        String str3 = sceneContext2.topicFalcoId;
        if (str3 == null) {
            str3 = "";
        }
        sceneContext.topicFalcoId = str3;
        String str4 = sceneContext2.fromPageName;
        if (str4 == null) {
            str4 = "";
        }
        sceneContext.fromPageName = str4;
        String str5 = sceneContext2.fromPageUrl;
        if (str5 == null) {
            str5 = "";
        }
        sceneContext.fromPageUrl = str5;
        String str6 = sceneContext2.pageName;
        if (str6 == null) {
            str6 = "";
        }
        sceneContext.pageName = str6;
        String str7 = sceneContext2.pageUrl;
        sceneContext.pageUrl = str7 != null ? str7 : "";
        return sceneContext;
    }

    public static void commitGcRecord(long j, long j2, SceneContext sceneContext, SystemGcRecord systemGcRecord, WeakGcRecord weakGcRecord) {
        String strFalcoId;
        if (systemGcRecord.gcCount <= 0) {
            String str = sceneContext.simpleTopic + "|no gc happened at " + sceneContext.pageName;
            FalcoSpan falcoSpan = sSpan;
            if (falcoSpan != null) {
                falcoSpan.releaseLog(str);
                return;
            }
            ALog.m356e("falco.gc", "[commitGcRecord] " + str, null, new Object[0]);
            return;
        }
        String strFalcoId2 = FalcoUtils.falcoId();
        FalcoEnvironmentImpl globalInstance = FalcoEnvironmentImpl.getGlobalInstance();
        if (globalInstance == null) {
            strFalcoId = "";
        } else {
            strFalcoId = globalInstance.falcoId();
        }
        registerToUtIfNot();
        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
        dimensionValueSetCreate.setValue("falcoId", strFalcoId2);
        dimensionValueSetCreate.setValue("envFalcoId", strFalcoId);
        dimensionValueSetCreate.setValue("topic", sceneContext.topic);
        dimensionValueSetCreate.setValue("topicFalcoId", sceneContext.topicFalcoId);
        dimensionValueSetCreate.setValue("fromPageName", sceneContext.fromPageName);
        dimensionValueSetCreate.setValue("fromPageUrl", Utils.urlEncode(sceneContext.fromPageUrl));
        dimensionValueSetCreate.setValue("pageName", sceneContext.pageName);
        dimensionValueSetCreate.setValue("pageUrl", Utils.urlEncode(sceneContext.pageUrl));
        MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
        measureValueSetCreate.setValue("gcActionS", j);
        measureValueSetCreate.setValue("gcActionE", j2);
        measureValueSetCreate.setValue("gcExceedCount", weakGcRecord.gcExceedCount);
        measureValueSetCreate.setValue("gcMaxUsed", weakGcRecord.gcMaxUsed);
        measureValueSetCreate.setValue("gcMaxTotal", weakGcRecord.gcMaxTotal);
        measureValueSetCreate.setValue("gcCount", systemGcRecord.gcCount);
        measureValueSetCreate.setValue("gcTime", systemGcRecord.gcTime);
        measureValueSetCreate.setValue("bytesAllocated", systemGcRecord.bytesAllocated);
        measureValueSetCreate.setValue("bytesFreed", systemGcRecord.bytesFreed);
        measureValueSetCreate.setValue("blockingGcCount", systemGcRecord.blockingGcCount);
        measureValueSetCreate.setValue("blockingGcTime", systemGcRecord.blockingGcTime);
        AppMonitorAdapter.commitStat("falco", "falco_gc", dimensionValueSetCreate, measureValueSetCreate);
        StringBuilder sb = new StringBuilder(sceneContext.simpleTopic);
        sb.append("|");
        sb.append("falcoId=");
        sb.append(strFalcoId2);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append("gcTimeInterval=");
        sb.append(j2 - j);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append("gcCount=");
        sb.append(systemGcRecord.gcCount);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append("gcTime=");
        sb.append(systemGcRecord.gcTime);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        if (systemGcRecord.blockingGcCount > 0) {
            sb.append("blockingGcCount=");
            sb.append(systemGcRecord.blockingGcCount);
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
            sb.append("blockingGcTime=");
            sb.append(systemGcRecord.blockingGcTime);
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        if (weakGcRecord.gcExceedCount > 0) {
            sb.append("gcExceedCount=");
            sb.append(weakGcRecord.gcExceedCount);
            sb.append(SymbolExpUtil.SYMBOL_COMMA);
        }
        sb.append("gcMaxUsed=");
        sb.append(weakGcRecord.gcMaxUsed);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append("gcMaxTotal=");
        sb.append(weakGcRecord.gcMaxTotal);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append("bytesAllocated=");
        sb.append(systemGcRecord.bytesAllocated);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append("bytesFreed=");
        sb.append(systemGcRecord.bytesFreed);
        sb.append(SymbolExpUtil.SYMBOL_COMMA);
        sb.append("pageName=");
        sb.append(sceneContext.pageName);
        String string = sb.toString();
        FalcoSpan falcoSpan2 = sSpan;
        if (falcoSpan2 != null) {
            falcoSpan2.releaseLog(string);
        } else {
            ALog.m356e("falco.gc", string, null, new Object[0]);
        }
    }

    public static void registerToUtIfNot() {
        if (sHasRegisteredToUt) {
            return;
        }
        sHasRegisteredToUt = true;
        DimensionSet dimensionSetCreate = DimensionSet.create();
        dimensionSetCreate.addDimension("falcoId");
        dimensionSetCreate.addDimension("envFalcoId");
        dimensionSetCreate.addDimension("topic");
        dimensionSetCreate.addDimension("topicFalcoId");
        dimensionSetCreate.addDimension("fromPageName");
        dimensionSetCreate.addDimension("fromPageUrl");
        dimensionSetCreate.addDimension("pageName");
        dimensionSetCreate.addDimension("pageUrl");
        MeasureSet measureSetCreate = MeasureSet.create();
        measureSetCreate.addMeasure("gcActionS");
        measureSetCreate.addMeasure("gcActionE");
        measureSetCreate.addMeasure("gcExceedCount");
        measureSetCreate.addMeasure("gcMaxUsed");
        measureSetCreate.addMeasure("gcMaxTotal");
        measureSetCreate.addMeasure("gcCount");
        measureSetCreate.addMeasure("gcTime");
        measureSetCreate.addMeasure("bytesAllocated");
        measureSetCreate.addMeasure("bytesFreed");
        measureSetCreate.addMeasure("blockingGcCount");
        measureSetCreate.addMeasure("blockingGcTime");
        AppMonitorAdapter.register("falco", "falco_gc", measureSetCreate, dimensionSetCreate);
    }

    public static SystemGcRecord diffGcRecord(SystemGcRecord systemGcRecord, SystemGcRecord systemGcRecord2) {
        SystemGcRecord systemGcRecord3 = new SystemGcRecord();
        systemGcRecord3.timeStamp = diffLongSafely(systemGcRecord.timeStamp, systemGcRecord2.timeStamp);
        systemGcRecord3.gcCount = diffLongSafely(systemGcRecord.gcCount, systemGcRecord2.gcCount);
        systemGcRecord3.gcTime = diffLongSafely(systemGcRecord.gcTime, systemGcRecord2.gcTime);
        systemGcRecord3.bytesAllocated = diffLongSafely(systemGcRecord.bytesAllocated, systemGcRecord2.bytesAllocated);
        systemGcRecord3.bytesFreed = diffLongSafely(systemGcRecord.bytesFreed, systemGcRecord2.bytesFreed);
        systemGcRecord3.blockingGcCount = diffLongSafely(systemGcRecord.blockingGcCount, systemGcRecord2.blockingGcCount);
        systemGcRecord3.blockingGcTime = diffLongSafely(systemGcRecord.blockingGcTime, systemGcRecord2.blockingGcTime);
        return systemGcRecord3;
    }

    public static SystemGcRecord getRecentGcRecord() {
        SystemGcRecord systemGcRecord = sLastSystemRecord;
        if (systemGcRecord != null && System.currentTimeMillis() - systemGcRecord.timeStamp < 500) {
            return systemGcRecord;
        }
        SystemGcRecord currentGcRecord = getCurrentGcRecord();
        sLastSystemRecord = currentGcRecord;
        return currentGcRecord;
    }

    public static SystemGcRecord getCurrentGcRecord() {
        SystemGcRecord systemGcRecord = new SystemGcRecord();
        systemGcRecord.timeStamp = System.currentTimeMillis();
        systemGcRecord.gcCount = parseRuntimeStat("art.gc.gc-count");
        systemGcRecord.gcTime = parseRuntimeStat("art.gc.gc-time");
        systemGcRecord.bytesAllocated = parseRuntimeStat("art.gc.bytes-allocated");
        systemGcRecord.bytesFreed = parseRuntimeStat("art.gc.bytes-freed");
        systemGcRecord.blockingGcCount = parseRuntimeStat("art.gc.blocking-gc-count");
        systemGcRecord.blockingGcTime = parseRuntimeStat("art.gc.blocking-gc-time");
        return systemGcRecord;
    }

    @TargetApi(23)
    public static long parseRuntimeStat(String str) {
        try {
            String runtimeStat = Debug.getRuntimeStat(str);
            if (TextUtils.isEmpty(runtimeStat)) {
                return -1L;
            }
            return Long.parseLong(runtimeStat);
        } catch (Exception e) {
            ALog.m355e("falco.gc", "[parseRuntimeStat] error", null, e, new Object[0]);
            return -1L;
        }
    }

    public static void handleGc() {
        HashSet<WeakGcRecord> hashSet = sWeakGcRecords;
        if (hashSet.isEmpty()) {
            return;
        }
        Runtime runtime = Runtime.getRuntime();
        long jMaxMemory = runtime.maxMemory();
        long jFreeMemory = runtime.totalMemory() - runtime.freeMemory();
        double d = jFreeMemory / jMaxMemory;
        boolean z = d > 0.75d;
        for (WeakGcRecord weakGcRecord : hashSet) {
            if (z) {
                if (weakGcRecord.gcExceedCount == -1) {
                    weakGcRecord.gcExceedCount = 0L;
                }
                weakGcRecord.gcExceedCount++;
            }
            if (d > weakGcRecord.gcMaxRate) {
                weakGcRecord.gcMaxRate = d;
                weakGcRecord.gcMaxTotal = jMaxMemory;
                weakGcRecord.gcMaxUsed = jFreeMemory;
            }
        }
    }

    public static final class SceneContext {
        public String fromPageName;
        public String fromPageUrl;
        public String pageName;
        public String pageUrl;
        public String simpleTopic;
        public String topic;
        public String topicFalcoId;

        public SceneContext() {
        }
    }

    public static final class SystemGcRecord {
        public long blockingGcCount;
        public long blockingGcTime;
        public long bytesAllocated;
        public long bytesFreed;
        public long gcCount;
        public long gcTime;
        public long timeStamp;

        public SystemGcRecord() {
            this.timeStamp = -1L;
            this.gcCount = -1L;
            this.gcTime = -1L;
            this.bytesAllocated = -1L;
            this.bytesFreed = -1L;
            this.blockingGcCount = -1L;
            this.blockingGcTime = -1L;
        }
    }

    public static final class WeakGcRecord {
        public long gcExceedCount;
        public double gcMaxRate;
        public long gcMaxTotal;
        public long gcMaxUsed;
        public boolean shouldBeRemoved;
        public int waitingTaskCount;

        public WeakGcRecord() {
            this.gcMaxRate = -1.0d;
            this.gcExceedCount = -1L;
            this.gcMaxUsed = -1L;
            this.gcMaxTotal = -1L;
            this.waitingTaskCount = 0;
            this.shouldBeRemoved = false;
        }
    }

    public static final class GcWatcher {
        public GcWatcher() {
        }

        public void finalize() throws Throwable {
            super.finalize();
            ThreadPoolExecutorFactory.submitFalcoScreenShotTask(new Runnable() { // from class: com.taobao.falco.FalcoGcActionMonitor.GcWatcher.1
                @Override // java.lang.Runnable
                public void run() {
                    FalcoGcActionMonitor.handleGc();
                }
            });
            WeakReference unused = FalcoGcActionMonitor.sGcWatcher = new WeakReference(new GcWatcher());
        }
    }
}
