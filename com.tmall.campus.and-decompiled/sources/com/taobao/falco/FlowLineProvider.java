package com.taobao.falco;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.analysis.p1452v3.FalcoGlobal;
import com.taobao.analysis.scene.SceneIdentifier;
import com.taobao.analysis.util.ThreadPoolExecutorFactory;
import com.taobao.android.autosize.TBDeviceUtils;
import com.taobao.application.common.Apm$OnAppLaunchListener;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import com.taobao.aranger.constant.Constants;
import com.taobao.falco.FalcoEnvironmentImpl;
import com.taobao.flowcustoms.afc.utils.AfcFlowStatusHelper;
import com.taobao.opentracing.impl.Utils;

/* JADX INFO: loaded from: classes6.dex */
public class FlowLineProvider implements AfcFlowStatusHelper.IAfcFlowStatusListener, Apm$OnAppLaunchListener, IApmEventListener {
    public final FalcoEnvironmentImpl mEnv;
    public volatile boolean mIsRegisteredUt;
    public volatile boolean mIsReportUt;
    public volatile Record mRecord;

    public FlowLineProvider(FalcoEnvironmentImpl falcoEnvironmentImpl) {
        FalcoDevicePortrait falcoDevicePortrait = new FalcoDevicePortrait();
        falcoDevicePortrait.deviceModel = Build.MODEL;
        falcoDevicePortrait.deviceBrand = Build.BRAND;
        FalcoLaunchVisit falcoLaunchVisit = new FalcoLaunchVisit();
        falcoLaunchVisit.launchType = "COLD";
        falcoLaunchVisit.isFirstLaunch = 1;
        falcoLaunchVisit.launchStatus = 0;
        this.mEnv = falcoEnvironmentImpl;
        this.mRecord = new Record(falcoDevicePortrait, new FalcoProcessVisit(), falcoLaunchVisit, new FalcoFlowSession());
    }

    public void init(boolean z) {
        this.mIsReportUt = z;
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.FlowLineProvider.1
            @Override // java.lang.Runnable
            public void run() {
                FlowLineProvider.this.triggerOnceManually();
            }
        });
        ApmManager.addAppLaunchListener(this);
        ApmManager.addApmEventListener(this);
        AfcFlowStatusHelper.registerFlowStatusListener(this);
    }

    public FalcoDevicePortrait devicePortrait() {
        return this.mRecord.devicePortrait;
    }

    public FalcoProcessVisit processVisit() {
        return this.mRecord.processVisit;
    }

    public FalcoLaunchVisit launchVisit() {
        return this.mRecord.launchVisit;
    }

    public FalcoFlowSession flowSession() {
        return this.mRecord.flowSession;
    }

    @Override // com.taobao.application.common.IApmEventListener
    public void onEvent(int i) {
        if (i == 1) {
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.FlowLineProvider.3
                @Override // java.lang.Runnable
                public void run() {
                    FlowLineProvider.this.doUpdateLaunchLeave(jCurrentTimeMillis);
                }
            });
        }
    }

    @Override // com.taobao.application.common.IAppLaunchListener
    public void onLaunchChanged(final int i, final int i2) {
        if (i2 != 1) {
            return;
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ThreadPoolExecutorFactory.submitFalcoEnvTask(new Runnable() { // from class: com.taobao.falco.FlowLineProvider.4
            @Override // java.lang.Runnable
            public void run() {
                FlowLineProvider.this.doUpdateLaunchVisit(i, i2, jCurrentTimeMillis);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void triggerOnceManually() {
        Record record = this.mRecord;
        FalcoFlowSession falcoFlowSession = record.flowSession;
        FalcoDevicePortrait falcoDevicePortrait = record.devicePortrait;
        FalcoDevicePortrait falcoDevicePortrait2 = new FalcoDevicePortrait();
        falcoDevicePortrait2.deviceType = obtainDeviceType();
        falcoDevicePortrait2.deviceLevel = obtainDeviceLevel();
        falcoDevicePortrait2.deviceModel = falcoDevicePortrait.deviceModel;
        falcoDevicePortrait2.deviceBrand = falcoDevicePortrait.deviceBrand;
        FalcoLaunchVisit falcoLaunchVisit = new FalcoLaunchVisit();
        falcoLaunchVisit.launchType = "COLD";
        falcoLaunchVisit.launchStart = SceneIdentifier.getProcessStartTime();
        falcoLaunchVisit.installation = SceneIdentifier.getInstallType();
        falcoLaunchVisit.isFirstLaunch = 1;
        falcoLaunchVisit.launchStatus = SceneIdentifier.isAppBackground() ? 1 : 0;
        falcoLaunchVisit.lastColdStart = this.mEnv.getStorageLong("env_last_cold_launch_time");
        Record record2 = new Record(falcoDevicePortrait2, obtainProcessVisit(), falcoLaunchVisit, falcoFlowSession);
        this.mEnv.log("DevicePortrait Init|falcoId=" + record2.falcoId + ", " + record2.devicePortrait);
        this.mEnv.log("ProcessVisit Init|falcoId=" + record2.falcoId + ", " + record2.processVisit);
        this.mEnv.log("LaunchVisit Init|falcoId=" + record2.falcoId + ", " + record2.launchVisit);
        updateRecord(record2, "");
        this.mEnv.notify(record2.devicePortrait, record2.processVisit, record2.launchVisit);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void doUpdateLaunchVisit(int i, int i2, long j) {
        Object[] objArr;
        Object[] objArr2;
        Record record = this.mRecord;
        boolean zEquals = "COLD".equals(FalcoLifecycleActionMonitor.launchType);
        if (zEquals) {
            this.mEnv.updateStorageLong("env_last_cold_launch_time", j);
        }
        FalcoLaunchVisit falcoLaunchVisit = new FalcoLaunchVisit();
        falcoLaunchVisit.launchType = FalcoLifecycleActionMonitor.launchType;
        falcoLaunchVisit.launchStart = FalcoLifecycleActionMonitor.launchTimestamp;
        falcoLaunchVisit.installation = SceneIdentifier.getInstallType();
        falcoLaunchVisit.isFirstLaunch = zEquals ? 1 : 0;
        falcoLaunchVisit.launchStatus = SceneIdentifier.isAppBackground() ? 1 : 0;
        falcoLaunchVisit.systemRecovery = FalcoLifecycleActionMonitor.launchSystemRecovery ? 1 : 0;
        falcoLaunchVisit.lastColdStart = record.launchVisit.lastColdStart;
        FalcoDevicePortrait falcoDevicePortrait = record.devicePortrait;
        if (TextUtils.isEmpty(falcoDevicePortrait.deviceType) || TextUtils.isEmpty(falcoDevicePortrait.deviceLevel)) {
            FalcoDevicePortrait falcoDevicePortrait2 = new FalcoDevicePortrait();
            falcoDevicePortrait2.deviceType = TextUtils.isEmpty(falcoDevicePortrait.deviceType) ? obtainDeviceType() : falcoDevicePortrait.deviceType;
            falcoDevicePortrait2.deviceLevel = TextUtils.isEmpty(falcoDevicePortrait.deviceLevel) ? obtainDeviceLevel() : falcoDevicePortrait.deviceLevel;
            falcoDevicePortrait2.deviceModel = falcoDevicePortrait.deviceModel;
            falcoDevicePortrait2.deviceBrand = falcoDevicePortrait.deviceBrand;
            falcoDevicePortrait = falcoDevicePortrait2;
            objArr = true;
        } else {
            objArr = false;
        }
        FalcoProcessVisit falcoProcessVisitObtainProcessVisit = record.processVisit;
        if (falcoProcessVisitObtainProcessVisit.processId <= 0 || TextUtils.isEmpty(falcoProcessVisitObtainProcessVisit.processName) || falcoProcessVisitObtainProcessVisit.processStart <= 0 || falcoProcessVisitObtainProcessVisit.processRecovery < 0) {
            falcoProcessVisitObtainProcessVisit = obtainProcessVisit();
            falcoProcessVisitObtainProcessVisit.processRecovery = FalcoLifecycleActionMonitor.processSystemRecovery ? 1 : 0;
            objArr2 = true;
        } else {
            objArr2 = false;
        }
        Record record2 = new Record(falcoDevicePortrait, falcoProcessVisitObtainProcessVisit, falcoLaunchVisit, record.flowSession);
        updateRecord(record2, "LaunchVisit Update|falcoId=" + record2.falcoId + ", " + falcoLaunchVisit);
        this.mEnv.notify(falcoLaunchVisit);
        if (objArr != false) {
            this.mEnv.log("DevicePortrait Update|falcoId=" + record2.falcoId + ", " + falcoDevicePortrait);
            this.mEnv.notify(falcoDevicePortrait);
        }
        if (objArr2 == true) {
            this.mEnv.log("ProcessVisit Update|falcoId=" + record2.falcoId + ", " + falcoProcessVisitObtainProcessVisit);
            this.mEnv.notify(falcoProcessVisitObtainProcessVisit);
        }
    }

    public final void doUpdateLaunchLeave(long j) {
        Record record = this.mRecord;
        FalcoLaunchVisit falcoLaunchVisit = record.launchVisit;
        FalcoLaunchVisit falcoLaunchVisit2 = new FalcoLaunchVisit();
        falcoLaunchVisit2.launchType = falcoLaunchVisit.launchType;
        falcoLaunchVisit2.launchStart = falcoLaunchVisit.launchStart;
        falcoLaunchVisit2.launchLeave = j;
        falcoLaunchVisit2.installation = falcoLaunchVisit.installation;
        falcoLaunchVisit2.isFirstLaunch = falcoLaunchVisit.isFirstLaunch;
        falcoLaunchVisit2.systemRecovery = falcoLaunchVisit.systemRecovery;
        falcoLaunchVisit2.lastColdStart = falcoLaunchVisit.lastColdStart;
        falcoLaunchVisit2.launchStatus = 1;
        Record record2 = new Record(record.devicePortrait, record.processVisit, falcoLaunchVisit2, record.flowSession);
        updateRecord(record2, "LaunchVisit Update|falcoId=" + record2.falcoId + ", launchLeave=" + falcoLaunchVisit2.launchLeave);
        this.mEnv.notify(falcoLaunchVisit2);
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
                str2 = "launchLeave";
                str3 = "falco_visit";
                str4 = "launchURL";
                str5 = "falco";
                str6 = "launchType";
            } else {
                this.mIsRegisteredUt = true;
                MeasureSet measureSetCreate = MeasureSet.create();
                measureSetCreate.addMeasure("processId");
                measureSetCreate.addMeasure("processStart");
                measureSetCreate.addMeasure("launchStart");
                measureSetCreate.addMeasure("launchLeave");
                measureSetCreate.addMeasure("isFirstLaunch");
                measureSetCreate.addMeasure("launchStatus");
                measureSetCreate.addMeasure("systemRecovery");
                measureSetCreate.addMeasure("lastColdStart");
                str2 = "launchLeave";
                DimensionSet dimensionSetCreate = DimensionSet.create();
                dimensionSetCreate.addDimension("falcoId");
                dimensionSetCreate.addDimension("afcId");
                dimensionSetCreate.addDimension("afcType");
                dimensionSetCreate.addDimension(Constants.PARAM_PROCESS_NAME);
                dimensionSetCreate.addDimension("launchType");
                dimensionSetCreate.addDimension("launchURL");
                dimensionSetCreate.addDimension("installation");
                str3 = "falco_visit";
                str4 = "launchURL";
                str5 = "falco";
                str6 = "launchType";
                AppMonitorAdapter.register(str5, str3, measureSetCreate, dimensionSetCreate, true);
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            record2 = record;
            String str7 = str3;
            measureValueSetCreate.setValue("processId", record2.processVisit.processId);
            measureValueSetCreate.setValue("processStart", record2.processVisit.processStart);
            measureValueSetCreate.setValue("launchStart", record2.launchVisit.launchStart);
            measureValueSetCreate.setValue(str2, record2.launchVisit.launchLeave);
            measureValueSetCreate.setValue("isFirstLaunch", record2.launchVisit.isFirstLaunch);
            measureValueSetCreate.setValue("launchStatus", record2.launchVisit.launchStatus);
            measureValueSetCreate.setValue("systemRecovery", record2.launchVisit.systemRecovery);
            measureValueSetCreate.setValue("lastColdStart", record2.launchVisit.lastColdStart);
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("falcoId", record2.falcoId);
            dimensionValueSetCreate.setValue("afcId", Utils.urlEncode(record2.flowSession.afcId));
            dimensionValueSetCreate.setValue("afcType", record2.flowSession.afcType);
            dimensionValueSetCreate.setValue(Constants.PARAM_PROCESS_NAME, record2.processVisit.processName);
            dimensionValueSetCreate.setValue(str6, record2.launchVisit.launchType);
            dimensionValueSetCreate.setValue(str4, Utils.urlEncode(record2.flowSession.sourceUrl));
            dimensionValueSetCreate.setValue("installation", record2.launchVisit.installation);
            AppMonitorAdapter.commitStat(str5, str7, dimensionValueSetCreate, measureValueSetCreate);
        } else {
            record2 = record;
        }
        this.mEnv.log(str);
        this.mEnv.update(FalcoEnvironmentImpl.Category.FLOW_LINE, record2.falcoId);
    }

    public static String obtainDeviceType() {
        Context contextRetrieveContext = FalcoGlobal.retrieveContext();
        if (contextRetrieveContext == null) {
            return "";
        }
        if (TBDeviceUtils.isFoldDevice(contextRetrieveContext)) {
            return "fold";
        }
        if (TBDeviceUtils.isFlipDevice(contextRetrieveContext)) {
            return "flip";
        }
        if (TBDeviceUtils.isTablet(contextRetrieveContext)) {
            return "pad";
        }
        return "phone";
    }

    public static String obtainDeviceLevel() {
        int deviceLevel = SceneIdentifier.getDeviceLevel();
        if (deviceLevel == 1) {
            return "high";
        }
        if (deviceLevel == 2) {
            return "middle";
        }
        if (deviceLevel != 3) {
            return "";
        }
        return "low";
    }

    public static FalcoProcessVisit obtainProcessVisit() {
        String currentProcess = FalcoUtils.getCurrentProcess(FalcoGlobal.retrieveContext());
        FalcoProcessVisit falcoProcessVisit = new FalcoProcessVisit();
        falcoProcessVisit.processId = SceneIdentifier.getProcessId();
        if (currentProcess == null) {
            currentProcess = "";
        }
        falcoProcessVisit.processName = currentProcess;
        falcoProcessVisit.processStart = SceneIdentifier.getProcessStartTime();
        return falcoProcessVisit;
    }

    public static final class Record {
        public final FalcoDevicePortrait devicePortrait;
        public final String falcoId = FalcoUtils.falcoId();
        public final FalcoFlowSession flowSession;
        public final FalcoLaunchVisit launchVisit;
        public final FalcoProcessVisit processVisit;

        public Record(FalcoDevicePortrait falcoDevicePortrait, FalcoProcessVisit falcoProcessVisit, FalcoLaunchVisit falcoLaunchVisit, FalcoFlowSession falcoFlowSession) {
            this.devicePortrait = falcoDevicePortrait;
            this.processVisit = falcoProcessVisit;
            this.launchVisit = falcoLaunchVisit;
            this.flowSession = falcoFlowSession;
        }
    }
}
