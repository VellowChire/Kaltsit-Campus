package com.taobao.falco;

import android.content.SharedPreferences;
import android.text.TextUtils;
import anet.channel.util.ALog;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.analysis.p1452v3.FalcoGlobalTracer;
import com.taobao.analysis.p1452v3.FalcoSpan;
import com.taobao.analysis.p1452v3.FalcoTracer;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.falco.FalcoEnvironment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import mtopsdk.security.util.SignConstants;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoEnvironmentImpl implements FalcoEnvironment {
    public static volatile FalcoEnvironmentImpl instance;
    public FalcoEnvironmentInjector mInjector;
    public volatile boolean mIsRegisteredUt;
    public boolean mIsReportUt;
    public final SharedPreferences mSp;
    public FalcoSpan mSpan;
    public final FlowLineProvider mFlowLineProvider = new FlowLineProvider(this);
    public final SystemLoadProvider mSystemLoadProvider = new SystemLoadProvider(this);
    public final NetworkInfoProvider mNetworkInfoProvider = new NetworkInfoProvider(this);
    public final List<FalcoEnvironment.OnEnvChangeListener> mListeners = new ArrayList(1);
    public volatile Record mRecord = new Record("", "", "");

    public enum Category {
        SYSTEM_LOAD,
        FLOW_LINE,
        NETWORK
    }

    public static void setGlobalInstance(FalcoEnvironmentImpl falcoEnvironmentImpl) {
        instance = falcoEnvironmentImpl;
    }

    public static FalcoEnvironmentImpl getGlobalInstance() {
        return instance;
    }

    public FalcoEnvironmentImpl(SharedPreferences sharedPreferences) {
        this.mSp = sharedPreferences;
    }

    public void init(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        this.mIsReportUt = z2 || z3 || z4;
        FalcoTracer falcoTracer = FalcoGlobalTracer.get();
        if (falcoTracer != null) {
            this.mSpan = falcoTracer.buildSpan("falco_env", SignConstants.MIDDLE_PARAM_ENV).withStartTimestamp(System.currentTimeMillis()).start("MobileService");
        } else {
            ALog.m356e("falco.env", "[init] tracer is null", null, new Object[0]);
        }
        this.mFlowLineProvider.init(z2);
        this.mNetworkInfoProvider.init(z3);
        this.mSystemLoadProvider.init(z4, z5);
        if (z) {
            FalcoEnvironmentInjector falcoEnvironmentInjector = new FalcoEnvironmentInjector(this);
            this.mInjector = falcoEnvironmentInjector;
            falcoEnvironmentInjector.init();
        }
    }

    public String falcoId() {
        if (this.mIsReportUt) {
            return this.mRecord.falcoId;
        }
        return "";
    }

    @Override // com.taobao.falco.FalcoEnvironment
    public void addOnChangeListener(final FalcoEnvironment.OnEnvChangeListener onEnvChangeListener) {
        if (onEnvChangeListener == null) {
            return;
        }
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.FalcoEnvironmentImpl.1
            @Override // java.lang.Runnable
            public void run() {
                if (FalcoEnvironmentImpl.this.mListeners.contains(onEnvChangeListener)) {
                    return;
                }
                FalcoEnvironmentImpl.this.mListeners.add(onEnvChangeListener);
                try {
                    onEnvChangeListener.onChange(FalcoEnvironmentImpl.this.flowSession(), FalcoEnvironmentImpl.this.processVisit(), FalcoEnvironmentImpl.this.launchVisit(), FalcoEnvironmentImpl.this.batteryInfo(), FalcoEnvironmentImpl.this.networkInfo(), FalcoEnvironmentImpl.this.storageInfo(), FalcoEnvironmentImpl.this.cpuInfo(), FalcoEnvironmentImpl.this.memoryInfo(), FalcoEnvironmentImpl.this.devicePortrait());
                } catch (Exception e) {
                    ALog.m355e("falco.env", "[onChange] error", null, e, new Object[0]);
                }
            }
        });
    }

    @Override // com.taobao.falco.FalcoEnvironment
    public void removeOnChangeListener(final FalcoEnvironment.OnEnvChangeListener onEnvChangeListener) {
        if (onEnvChangeListener == null) {
            return;
        }
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.FalcoEnvironmentImpl.2
            @Override // java.lang.Runnable
            public void run() {
                FalcoEnvironmentImpl.this.mListeners.remove(onEnvChangeListener);
            }
        });
    }

    public FalcoFlowSession flowSession() {
        return this.mFlowLineProvider.flowSession();
    }

    public FalcoProcessVisit processVisit() {
        return this.mFlowLineProvider.processVisit();
    }

    public FalcoLaunchVisit launchVisit() {
        return this.mFlowLineProvider.launchVisit();
    }

    public FalcoBatteryInfo batteryInfo() {
        return this.mSystemLoadProvider.batteryInfo();
    }

    public FalcoNetworkInfo networkInfo() {
        return this.mNetworkInfoProvider.networkInfo();
    }

    public FalcoNetworkMetrics networkMetrics() {
        return this.mNetworkInfoProvider.networkMetrics();
    }

    public FalcoStorageInfo storageInfo() {
        return this.mSystemLoadProvider.storageInfo();
    }

    public FalcoCPUInfo cpuInfo() {
        return this.mSystemLoadProvider.cpuInfo();
    }

    public FalcoMemoryInfo memoryInfo() {
        return this.mSystemLoadProvider.memoryInfo();
    }

    public FalcoDevicePortrait devicePortrait() {
        return this.mFlowLineProvider.devicePortrait();
    }

    public void log(String str) {
        if (this.mSpan == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.mSpan.releaseLog(str);
    }

    public void update(Category category, String str) {
        Record record;
        Record record2 = this.mRecord;
        int i = C205573.$SwitchMap$com$taobao$falco$FalcoEnvironmentImpl$Category[category.ordinal()];
        if (i == 1) {
            record = new Record(record2.visitFalcoId, str, record2.sysLoadFalcoId);
        } else if (i == 2) {
            record = new Record(str, record2.networkFalcoId, record2.sysLoadFalcoId);
        } else if (i != 3) {
            return;
        } else {
            record = new Record(record2.visitFalcoId, record2.networkFalcoId, str);
        }
        this.mRecord = record;
        if (this.mIsReportUt) {
            if (!this.mIsRegisteredUt) {
                this.mIsRegisteredUt = true;
                DimensionSet dimensionSetCreate = DimensionSet.create();
                dimensionSetCreate.addDimension("falcoId");
                dimensionSetCreate.addDimension("visitFalcoId");
                dimensionSetCreate.addDimension("networkFalcoId");
                dimensionSetCreate.addDimension("sysLoadFalcoId");
                MeasureSet measureSetCreate = MeasureSet.create();
                measureSetCreate.addMeasure("value");
                AppMonitorAdapter.register("falco", "falco_global", measureSetCreate, dimensionSetCreate, true);
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("falcoId", record.falcoId);
            dimensionValueSetCreate.setValue("visitFalcoId", record.visitFalcoId);
            dimensionValueSetCreate.setValue("networkFalcoId", record.networkFalcoId);
            dimensionValueSetCreate.setValue("sysLoadFalcoId", record.sysLoadFalcoId);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            measureValueSetCreate.setValue("value", 0.0d);
            AppMonitorAdapter.commitStat("falco", "falco_global", dimensionValueSetCreate, measureValueSetCreate);
        }
        log("GlobalID Update|" + record);
    }

    /* JADX INFO: renamed from: com.taobao.falco.FalcoEnvironmentImpl$3 */
    public static /* synthetic */ class C205573 {
        public static final /* synthetic */ int[] $SwitchMap$com$taobao$falco$FalcoEnvironmentImpl$Category;

        static {
            int[] iArr = new int[Category.values().length];
            $SwitchMap$com$taobao$falco$FalcoEnvironmentImpl$Category = iArr;
            try {
                iArr[Category.NETWORK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$taobao$falco$FalcoEnvironmentImpl$Category[Category.FLOW_LINE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$taobao$falco$FalcoEnvironmentImpl$Category[Category.SYSTEM_LOAD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public void notify(FalcoEnvironment.EnvironmentType... environmentTypeArr) {
        Iterator<FalcoEnvironment.OnEnvChangeListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().onChange(environmentTypeArr);
            } catch (Exception e) {
                ALog.m355e("falco.env", "[notify] error", null, e, new Object[0]);
            }
        }
    }

    public long getStorageLong(String str) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.mSp) == null) {
            return -1L;
        }
        return sharedPreferences.getLong(str, -1L);
    }

    public void updateStorageLong(String str, long j) {
        SharedPreferences sharedPreferences;
        if (TextUtils.isEmpty(str) || (sharedPreferences = this.mSp) == null) {
            return;
        }
        sharedPreferences.edit().putLong(str, j).apply();
    }

    public static final class Record {
        public final String falcoId = FalcoUtils.falcoId();
        public final String networkFalcoId;
        public final String sysLoadFalcoId;
        public final String visitFalcoId;

        public Record(String str, String str2, String str3) {
            this.visitFalcoId = str;
            this.networkFalcoId = str2;
            this.sysLoadFalcoId = str3;
        }

        public String toString() {
            return "falcoId=" + this.falcoId + ", visitFalcoId=" + this.visitFalcoId + ", networkFalcoId=" + this.networkFalcoId + ", sysLoadFalcoId=" + this.sysLoadFalcoId;
        }
    }
}
