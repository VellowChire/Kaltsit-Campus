package com.taobao.falco;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.StatFs;
import anet.channel.util.ALog;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.taobao.analysis.p1452v3.FalcoGlobal;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.application.common.Apm$OnAppLaunchListener;
import com.taobao.application.common.ApmManager;
import com.taobao.falco.FalcoEnvironmentImpl;
import com.taobao.metrickit.event.EventCenter;
import com.taobao.metrickit.event.IEventListener;
import com.taobao.monitor.impl.common.APMContext;
import com.taobao.monitor.impl.trace.BatteryDispatcher;
import com.taobao.monitor.impl.trace.IDispatcher;
import java.io.File;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class SystemLoadProvider implements IEventListener, BatteryDispatcher.BatteryListener, Apm$OnAppLaunchListener, Runnable {
    public final FalcoEnvironmentImpl mEnv;
    public boolean mIsMemInfoStarted;
    public volatile boolean mIsRegisteredUt;
    public volatile boolean mIsReportCpu;
    public volatile boolean mIsReportUt;
    public volatile Record mRecord;

    public static int obtainBatteryState(int i, int i2) {
        return i <= 0 ? i : i2 == 100 ? 2 : 1;
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void screenChanged(String str) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorRegister(String str, int i, long j) {
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void sensorUnRegister(String str) {
    }

    public SystemLoadProvider(FalcoEnvironmentImpl falcoEnvironmentImpl) {
        FalcoCPUInfo falcoCPUInfo = new FalcoCPUInfo();
        falcoCPUInfo.cpuCores = Runtime.getRuntime().availableProcessors();
        this.mEnv = falcoEnvironmentImpl;
        this.mRecord = new Record(falcoCPUInfo, new FalcoMemoryInfo(), new FalcoStorageInfo(), new FalcoBatteryInfo());
    }

    public void init(boolean z, boolean z2) {
        this.mIsReportUt = z;
        this.mIsReportCpu = z2;
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.SystemLoadProvider.1
            @Override // java.lang.Runnable
            public void run() {
                SystemLoadProvider.this.triggerOnceManually();
            }
        });
        ApmManager.addAppLaunchListener(this);
    }

    public FalcoCPUInfo cpuInfo() {
        return this.mRecord.cpuInfo;
    }

    public FalcoMemoryInfo memoryInfo() {
        return this.mRecord.memoryInfo;
    }

    public FalcoStorageInfo storageInfo() {
        return this.mRecord.storageInfo;
    }

    public FalcoBatteryInfo batteryInfo() {
        return this.mRecord.batteryInfo;
    }

    @Override // com.taobao.application.common.IAppLaunchListener
    public void onLaunchChanged(int i, int i2) {
        if (i != 0) {
            return;
        }
        if (i2 == 1) {
            IDispatcher<?> dispatcher = APMContext.getDispatcher("BATTERY_DISPATCHER");
            if (dispatcher == null) {
                ALog.m356e("falco.env", "[init] register battery listener error", null, new Object[0]);
                return;
            } else {
                dispatcher.addListener(this);
                return;
            }
        }
        if (i2 == 4) {
            if (!this.mIsReportCpu) {
                ALog.m356e("falco.env", "[onLaunchChanged] cpu listener not enabled", null, new Object[0]);
                return;
            }
            try {
                EventCenter eventCenter = EventCenter.getInstance();
                if (eventCenter == null) {
                    ALog.m356e("falco.env", "[onLaunchChanged] register cpu/power listener error: EventCenter is null", null, new Object[0]);
                } else {
                    eventCenter.addObserver(15, this);
                    eventCenter.addObserver(81, this);
                    eventCenter.addObserver(92, this);
                    eventCenter.addObserver(93, this);
                }
            } catch (Exception e) {
                ALog.m355e("falco.env", "[onLaunchChanged] register cpu/power listener error", null, e, new Object[0]);
            }
        }
    }

    @Override // com.taobao.monitor.impl.trace.BatteryDispatcher.BatteryListener
    public void batteryChanged(final float f, final int i, final int i2) {
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.SystemLoadProvider.6
            @Override // java.lang.Runnable
            public void run() {
                SystemLoadProvider.this.doUpdateBatteryInfo(f, i, i2);
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.mIsMemInfoStarted) {
            return;
        }
        doUpdateMemoryInfo(null);
        ThreadPoolExecutorFactory.submitFalcoEnvTask(this, 10000L, TimeUnit.MILLISECONDS);
    }

    public final void triggerOnceManually() {
        Record record = new Record(this.mRecord.cpuInfo, obtainMemoryInfo(), obtainStorageInfo(), obtainBatteryInfo());
        this.mEnv.log("CpuInfo Init|falcoId=" + record.falcoId + ", " + record.cpuInfo);
        this.mEnv.log("MemoryInfo Init|falcoId=" + record.falcoId + ", " + record.memoryInfo);
        this.mEnv.log("StorageInfo Init|falcoId=" + record.falcoId + ", " + record.storageInfo);
        this.mEnv.log("BatteryInfo Init|falcoId=" + record.falcoId + ", " + record.batteryInfo);
        updateRecord(record, "");
        this.mEnv.notify(record.cpuInfo, record.memoryInfo, record.storageInfo, record.batteryInfo);
        ThreadPoolExecutorFactory.submitFalcoEnvTask(this, 10000L, TimeUnit.MILLISECONDS);
    }

    public final void doUpdateMemoryInfo(Map<String, ?> map) {
        Record record = this.mRecord;
        FalcoMemoryInfo falcoMemoryInfoObtainMemoryInfo = obtainMemoryInfo();
        if (map != null) {
            long jLongValue = safeLongFrom(map.get("pss"), -1L).longValue();
            long jLongValue2 = safeLongFrom(map.get("nativeHeapSize"), -1L).longValue();
            falcoMemoryInfoObtainMemoryInfo.appMemUsage = jLongValue > 0 ? jLongValue >> 20 : -1L;
            falcoMemoryInfoObtainMemoryInfo.nativeHeapSize = jLongValue2 > 0 ? jLongValue2 >> 20 : -1L;
        }
        Record record2 = new Record(record.cpuInfo, falcoMemoryInfoObtainMemoryInfo, record.storageInfo, record.batteryInfo);
        this.mEnv.log("MemoryInfo Update|falcoId=" + record2.falcoId + ", " + record2.memoryInfo);
        updateRecord(record2, "");
        this.mEnv.notify(record2.memoryInfo);
    }

    public final void doUpdateBatteryInfo(float f, int i, int i2) {
        Record record = this.mRecord;
        FalcoBatteryInfo falcoBatteryInfo = record.batteryInfo;
        int iObtainBatteryState = obtainBatteryState(i, i2);
        int i3 = (int) (f * 10.0f);
        int iIsPowerSaveMode = isPowerSaveMode();
        if (iObtainBatteryState == falcoBatteryInfo.batteryState && i2 == falcoBatteryInfo.batteryLevel && i3 == falcoBatteryInfo.temperature && iIsPowerSaveMode == falcoBatteryInfo.lowPowerMode) {
            return;
        }
        FalcoBatteryInfo falcoBatteryInfo2 = new FalcoBatteryInfo();
        falcoBatteryInfo2.batteryState = iObtainBatteryState;
        falcoBatteryInfo2.batteryLevel = i2;
        falcoBatteryInfo2.lowPowerMode = iIsPowerSaveMode;
        falcoBatteryInfo2.temperature = i3;
        Record record2 = new Record(record.cpuInfo, record.memoryInfo, record.storageInfo, falcoBatteryInfo2);
        updateRecord(record2, "BatteryInfo Update|falcoId=" + record2.falcoId + ", " + falcoBatteryInfo2);
        this.mEnv.notify(falcoBatteryInfo2);
    }

    public static FalcoMemoryInfo obtainMemoryInfo() {
        ActivityManager activityManager;
        FalcoMemoryInfo falcoMemoryInfo = new FalcoMemoryInfo();
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext != null && (activityManager = (ActivityManager) contextRetrieveContext.getSystemService("activity")) != null) {
            try {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                falcoMemoryInfo.memTotal = memoryInfo.totalMem >> 20;
                falcoMemoryInfo.memFree = memoryInfo.availMem >> 20;
                falcoMemoryInfo.isLowMemory = memoryInfo.lowMemory ? 1 : 0;
            } catch (Exception e) {
                ALog.m355e("falco.env", "[obtainMemoryInfo] error", null, e, new Object[0]);
            }
            Runtime runtime = Runtime.getRuntime();
            long j = runtime.totalMemory();
            falcoMemoryInfo.javaMemTotal = j >> 20;
            falcoMemoryInfo.javaMemUsage = (j - runtime.freeMemory()) >> 20;
            falcoMemoryInfo.javaMemMax = runtime.maxMemory() >> 20;
        }
        return falcoMemoryInfo;
    }

    public static FalcoStorageInfo obtainStorageInfo() {
        File parentFile;
        FalcoStorageInfo falcoStorageInfo = new FalcoStorageInfo();
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext != null && (parentFile = contextRetrieveContext.getCacheDir().getParentFile()) != null) {
            try {
                StatFs statFs = new StatFs(parentFile.getAbsolutePath());
                long blockCountLong = statFs.getBlockCountLong() * statFs.getBlockSizeLong();
                long availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
                falcoStorageInfo.diskTotal = blockCountLong >> 20;
                falcoStorageInfo.diskFree = availableBlocksLong >> 20;
            } catch (Exception e) {
                ALog.m355e("falco.env", "[obtainStorageInfo] error", null, e, new Object[0]);
            }
        }
        return falcoStorageInfo;
    }

    public static FalcoBatteryInfo obtainBatteryInfo() {
        FalcoBatteryInfo falcoBatteryInfo = new FalcoBatteryInfo();
        falcoBatteryInfo.lowPowerMode = isPowerSaveMode();
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext != null) {
            try {
                updateBatteryInfo(falcoBatteryInfo, contextRetrieveContext.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")));
            } catch (Exception e) {
                ALog.m355e("falco.env", "[obtainBatteryInfo] error", null, e, new Object[0]);
            }
        }
        return falcoBatteryInfo;
    }

    public static int isPowerSaveMode() {
        PowerManager powerManager;
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext == null || (powerManager = (PowerManager) contextRetrieveContext.getSystemService("power")) == null) {
            return -1;
        }
        return powerManager.isPowerSaveMode() ? 1 : 0;
    }

    public static void updateBatteryInfo(FalcoBatteryInfo falcoBatteryInfo, Intent intent) {
        if (intent == null) {
            return;
        }
        int intExtra = intent.getIntExtra(DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        int intExtra3 = intent.getIntExtra("temperature", -1);
        int intExtra4 = intent.getIntExtra("plugged", -1);
        if (intExtra != -1 && intExtra2 != -1) {
            falcoBatteryInfo.batteryLevel = (int) ((intExtra / intExtra2) * 100.0f);
        }
        if (intExtra3 != -1) {
            falcoBatteryInfo.temperature = intExtra3;
        }
        falcoBatteryInfo.batteryState = obtainBatteryState(intExtra4, falcoBatteryInfo.batteryLevel);
    }

    public final void updateRecord(Record record, String str) {
        Record record2;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        this.mRecord = record;
        if (this.mIsReportUt) {
            if (this.mIsRegisteredUt) {
                str2 = "appCpuUsage";
                str3 = "falco_sysload";
                str4 = "falcoId";
                str5 = "falco";
                str6 = "temperature";
            } else {
                this.mIsRegisteredUt = true;
                MeasureSet measureSetCreate = MeasureSet.create();
                measureSetCreate.addMeasure("cpuCores");
                measureSetCreate.addMeasure("deviceCpuUsage");
                measureSetCreate.addMeasure("appCpuUsage");
                measureSetCreate.addMeasure("memTotal");
                measureSetCreate.addMeasure("memFree");
                measureSetCreate.addMeasure("javaMemUsage");
                measureSetCreate.addMeasure("isLowMemory");
                measureSetCreate.addMeasure("diskTotal");
                measureSetCreate.addMeasure("diskFree");
                measureSetCreate.addMeasure("batteryState");
                measureSetCreate.addMeasure("batteryLevel");
                measureSetCreate.addMeasure("lowPowerMode");
                measureSetCreate.addMeasure("temperature");
                str2 = "appCpuUsage";
                DimensionSet dimensionSetCreate = DimensionSet.create();
                dimensionSetCreate.addDimension("falcoId");
                str3 = "falco_sysload";
                str4 = "falcoId";
                str5 = "falco";
                str6 = "temperature";
                AppMonitorAdapter.register(str5, str3, measureSetCreate, dimensionSetCreate, true);
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            record2 = record;
            String str7 = str3;
            measureValueSetCreate.setValue("cpuCores", record2.cpuInfo.cpuCores);
            measureValueSetCreate.setValue("deviceCpuUsage", record2.cpuInfo.deviceCpuUsage);
            measureValueSetCreate.setValue(str2, record2.cpuInfo.appCpuUsage);
            measureValueSetCreate.setValue("memTotal", record2.memoryInfo.memTotal);
            measureValueSetCreate.setValue("memFree", record2.memoryInfo.memFree);
            measureValueSetCreate.setValue("javaMemUsage", record2.memoryInfo.javaMemUsage);
            measureValueSetCreate.setValue("isLowMemory", record2.memoryInfo.isLowMemory);
            measureValueSetCreate.setValue("diskTotal", record2.storageInfo.diskTotal);
            measureValueSetCreate.setValue("diskFree", record2.storageInfo.diskFree);
            measureValueSetCreate.setValue("batteryState", record2.batteryInfo.batteryState);
            measureValueSetCreate.setValue("batteryLevel", record2.batteryInfo.batteryLevel);
            measureValueSetCreate.setValue("lowPowerMode", record2.batteryInfo.lowPowerMode);
            measureValueSetCreate.setValue(str6, record2.batteryInfo.temperature);
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue(str4, record2.falcoId);
            AppMonitorAdapter.commitStat(str5, str7, dimensionValueSetCreate, measureValueSetCreate);
        } else {
            record2 = record;
        }
        this.mEnv.log(str);
        this.mEnv.update(FalcoEnvironmentImpl.Category.SYSTEM_LOAD, record2.falcoId);
    }

    public static Long safeLongFrom(Object obj, long j) {
        if (obj instanceof Long) {
            return (Long) obj;
        }
        return Long.valueOf(j);
    }

    public static final class Record {
        public final FalcoBatteryInfo batteryInfo;
        public final FalcoCPUInfo cpuInfo;
        public final String falcoId = FalcoUtils.falcoId();
        public final FalcoMemoryInfo memoryInfo;
        public final FalcoStorageInfo storageInfo;

        public Record(FalcoCPUInfo falcoCPUInfo, FalcoMemoryInfo falcoMemoryInfo, FalcoStorageInfo falcoStorageInfo, FalcoBatteryInfo falcoBatteryInfo) {
            this.cpuInfo = falcoCPUInfo;
            this.memoryInfo = falcoMemoryInfo;
            this.storageInfo = falcoStorageInfo;
            this.batteryInfo = falcoBatteryInfo;
        }
    }
}
