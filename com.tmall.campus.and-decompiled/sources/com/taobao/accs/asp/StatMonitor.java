package com.taobao.accs.asp;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.accs.utl.ALog;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
class StatMonitor {
    private static final String MODULE_NAME = "APreferences";
    private static final String TAG = "StatMonitor";
    private static boolean isAppMonitorValid = true;

    public static class Performance {
        private static final String DIMENSION_NAME = "name";
        private static final String DIMENSION_RESULT = "result";
        private static final String DIMENSION_TYPE = "type";
        private static final String MEASURE_COST_TIME = "costTime";
        private static final String MONITOR_POINT = "performance";
        private static boolean isRegistered = false;
        long costTime;
        String name;
        int result;
        int type;

        public Performance(String str, int i) {
            this.name = str;
            this.type = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean register() {
            if (!StatMonitor.isAppMonitorValid) {
                return false;
            }
            synchronized (this) {
                if (isRegistered) {
                    return true;
                }
                try {
                    DimensionSet dimensionSetCreate = DimensionSet.create();
                    dimensionSetCreate.addDimension("name");
                    dimensionSetCreate.addDimension("type");
                    dimensionSetCreate.addDimension("result");
                    MeasureSet measureSetCreate = MeasureSet.create();
                    measureSetCreate.addMeasure(MEASURE_COST_TIME);
                    AppMonitor.register(StatMonitor.MODULE_NAME, MONITOR_POINT, measureSetCreate, dimensionSetCreate, true);
                    isRegistered = true;
                } catch (Exception e) {
                    ALog.m78455e(StatMonitor.TAG, "[Performance][register]register fail.", e, new Object[0]);
                }
                return isRegistered;
            }
        }

        public void commit() {
            if (StatMonitor.isAppMonitorValid) {
                AThreadPool.submitSingleTask(new Runnable() { // from class: com.taobao.accs.asp.StatMonitor.Performance.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (Performance.this.register()) {
                            ALog.m78457i(StatMonitor.TAG, "[commit]", "Performance", Performance.this.toString());
                            try {
                                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                                dimensionValueSetCreate.setValue("name", Performance.this.name);
                                dimensionValueSetCreate.setValue("type", String.valueOf(Performance.this.type));
                                dimensionValueSetCreate.setValue("result", String.valueOf(Performance.this.result));
                                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                                measureValueSetCreate.setValue(Performance.MEASURE_COST_TIME, Performance.this.costTime);
                                AppMonitor.Stat.commit(StatMonitor.MODULE_NAME, Performance.MONITOR_POINT, dimensionValueSetCreate, measureValueSetCreate);
                            } catch (Exception e) {
                                ALog.m78455e(StatMonitor.TAG, "[Performance][commit]commit fail.", e, new Object[0]);
                            }
                        }
                    }
                });
            }
        }

        public String toString() {
            return "[Performance]name=" + this.name + SymbolExpUtil.SYMBOL_COMMA + "type=" + this.type + SymbolExpUtil.SYMBOL_COMMA + "result=" + this.result + SymbolExpUtil.SYMBOL_COMMA + MEASURE_COST_TIME + "=" + this.costTime;
        }
    }

    public static class IpcStat {
        private static final String DIMENSION_RESULT = "result";
        private static final String DIMENSION_TYPE = "type";
        private static final String MEASURE_COST_TIME = "costTime";
        private static final String MONITOR_POINT = "ipcStat";
        private static boolean isRegistered = false;
        long costTime;
        int result;
        final int type;

        public IpcStat(int i) {
            this.type = i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean register() {
            if (!StatMonitor.isAppMonitorValid) {
                return false;
            }
            synchronized (this) {
                if (isRegistered) {
                    return true;
                }
                try {
                    DimensionSet dimensionSetCreate = DimensionSet.create();
                    dimensionSetCreate.addDimension("type");
                    dimensionSetCreate.addDimension("result");
                    MeasureSet measureSetCreate = MeasureSet.create();
                    measureSetCreate.addMeasure(MEASURE_COST_TIME);
                    AppMonitor.register(StatMonitor.MODULE_NAME, MONITOR_POINT, measureSetCreate, dimensionSetCreate, true);
                    isRegistered = true;
                } catch (Exception e) {
                    ALog.m78455e(StatMonitor.TAG, "[IpcStat][register]register fail.", e, new Object[0]);
                }
                return isRegistered;
            }
        }

        public void commit() {
            if (StatMonitor.isAppMonitorValid) {
                AThreadPool.submitSingleTask(new Runnable() { // from class: com.taobao.accs.asp.StatMonitor.IpcStat.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (IpcStat.this.register()) {
                            ALog.m78457i(StatMonitor.TAG, "[commit]", "IpcStat", IpcStat.this.toString());
                            try {
                                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                                dimensionValueSetCreate.setValue("type", String.valueOf(IpcStat.this.type));
                                dimensionValueSetCreate.setValue("result", String.valueOf(IpcStat.this.result));
                                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                                measureValueSetCreate.setValue(IpcStat.MEASURE_COST_TIME, IpcStat.this.costTime);
                                AppMonitor.Stat.commit(StatMonitor.MODULE_NAME, IpcStat.MONITOR_POINT, dimensionValueSetCreate, measureValueSetCreate);
                            } catch (Exception e) {
                                ALog.m78455e(StatMonitor.TAG, "[IpcStat][commit]commit fail.", e, new Object[0]);
                            }
                        }
                    }
                });
            }
        }

        public String toString() {
            return "[IpcStat]type=" + this.type + SymbolExpUtil.SYMBOL_COMMA + "result=" + this.result + SymbolExpUtil.SYMBOL_COMMA + MEASURE_COST_TIME + "=" + this.costTime;
        }
    }

    public static class SizeAlarm {
        static final long ALARM_SIZE = 5120;
        private static final String DIMENSION_KEY = "key";
        private static final String DIMENSION_NAME = "name";
        private static final String DIMENSION_VALUE = "value";
        private static final String MEASURE_KEY_SIZE = "keySize";
        private static final String MEASURE_VALUE_SIZE = "valueSize";
        private static final String MONITOR_POINT = "sizeAlarm";
        private static boolean isRegistered = false;
        String key;
        long keySize;
        String name;
        String value;
        long valueSize;

        public SizeAlarm(String str) {
            this.name = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean register() {
            if (!StatMonitor.isAppMonitorValid) {
                return false;
            }
            synchronized (this) {
                if (isRegistered) {
                    return true;
                }
                try {
                    DimensionSet dimensionSetCreate = DimensionSet.create();
                    dimensionSetCreate.addDimension("name");
                    dimensionSetCreate.addDimension("key");
                    dimensionSetCreate.addDimension("value");
                    MeasureSet measureSetCreate = MeasureSet.create();
                    measureSetCreate.addMeasure(MEASURE_KEY_SIZE);
                    measureSetCreate.addMeasure(MEASURE_VALUE_SIZE);
                    AppMonitor.register(StatMonitor.MODULE_NAME, MONITOR_POINT, measureSetCreate, dimensionSetCreate, true);
                    isRegistered = true;
                } catch (Exception e) {
                    ALog.m78455e(StatMonitor.TAG, "[IpcStat][register]register fail.", e, new Object[0]);
                }
                return isRegistered;
            }
        }

        public void commit() {
            if (StatMonitor.isAppMonitorValid) {
                AThreadPool.submitSingleTask(new Runnable() { // from class: com.taobao.accs.asp.StatMonitor.SizeAlarm.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (SizeAlarm.this.register()) {
                            ALog.m78457i(StatMonitor.TAG, "[commit]", "SizeAlarm", SizeAlarm.this.toString());
                            try {
                                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                                dimensionValueSetCreate.setValue("name", SizeAlarm.this.name);
                                dimensionValueSetCreate.setValue("key", SizeAlarm.this.key);
                                dimensionValueSetCreate.setValue("value", SizeAlarm.this.value);
                                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                                measureValueSetCreate.setValue(SizeAlarm.MEASURE_KEY_SIZE, SizeAlarm.this.keySize);
                                measureValueSetCreate.setValue(SizeAlarm.MEASURE_VALUE_SIZE, SizeAlarm.this.valueSize);
                                AppMonitor.Stat.commit(StatMonitor.MODULE_NAME, SizeAlarm.MONITOR_POINT, dimensionValueSetCreate, measureValueSetCreate);
                            } catch (Exception e) {
                                ALog.m78455e(StatMonitor.TAG, "[IpcStat][commit]commit fail.", e, new Object[0]);
                            }
                        }
                    }
                });
            }
        }

        public String toString() {
            return "[SizeAlarm]name=" + this.name + SymbolExpUtil.SYMBOL_COMMA + "key=" + this.key + SymbolExpUtil.SYMBOL_COMMA + "value=" + this.value + SymbolExpUtil.SYMBOL_COMMA + MEASURE_KEY_SIZE + "=" + this.keySize + SymbolExpUtil.SYMBOL_COMMA + MEASURE_VALUE_SIZE + "=" + this.valueSize;
        }
    }
}
