package com.taobao.aranger.mit;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.aranger.logs.IPCLog;
import com.taobao.aranger.utils.IPCThreadCaller;

/* JADX INFO: loaded from: classes6.dex */
public class IPCMonitor {
    public static boolean isAppMonitorValid = true;

    public static class IpcState {
        public static boolean isRegistered = false;
        public long costTime;
        public long dataSize;
        public int degrade;
        public long invokeTime;
        public String methodName;
        public int result;
        public String serviceName;
        public int type;

        public IpcState(int i) {
            this.type = i;
        }

        public void setServiceName(String str) {
            this.serviceName = str;
        }

        public void setMethodName(String str) {
            this.methodName = str;
        }

        public void setResult(int i) {
            this.result = i;
        }

        public void setCostTime(long j) {
            this.costTime = j;
        }

        public void setInvokeTime(long j) {
            this.invokeTime = j;
        }

        public void setDataSize(long j) {
            this.dataSize = j;
        }

        public void setDegrade(boolean z) {
            this.degrade = z ? 1 : 0;
        }

        public final boolean register() {
            if (!IPCMonitor.isAppMonitorValid) {
                return false;
            }
            synchronized (this) {
                if (isRegistered) {
                    return true;
                }
                try {
                    DimensionSet dimensionSetCreate = DimensionSet.create();
                    dimensionSetCreate.addDimension("type");
                    dimensionSetCreate.addDimension("degrade");
                    dimensionSetCreate.addDimension("result");
                    dimensionSetCreate.addDimension("serviceName");
                    dimensionSetCreate.addDimension("methodName");
                    MeasureSet measureSetCreate = MeasureSet.create();
                    measureSetCreate.addMeasure("costTime");
                    measureSetCreate.addMeasure("invokeTime");
                    measureSetCreate.addMeasure("dataSize");
                    AppMonitor.register("ARanger", "ipcState", measureSetCreate, dimensionSetCreate, true);
                    isRegistered = true;
                } catch (Exception e) {
                    IPCLog.m78545e("IPCMonitor", "[register][AppMonitor register]", e, new Object[0]);
                }
                return isRegistered;
            }
        }

        public void commit() {
            if (IPCMonitor.isAppMonitorValid) {
                IPCThreadCaller.post(false, true, new Runnable() { // from class: com.taobao.aranger.mit.IPCMonitor.IpcState.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (IpcState.this.register()) {
                            IPCLog.m78547i("IPCMonitor", "[commit]", "IpcState", IpcState.this.toString());
                            try {
                                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                                dimensionValueSetCreate.setValue("type", String.valueOf(IpcState.this.type));
                                dimensionValueSetCreate.setValue("degrade", String.valueOf(IpcState.this.degrade));
                                dimensionValueSetCreate.setValue("result", String.valueOf(IpcState.this.result));
                                dimensionValueSetCreate.setValue("serviceName", IpcState.this.serviceName);
                                dimensionValueSetCreate.setValue("methodName", IpcState.this.methodName);
                                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                                measureValueSetCreate.setValue("costTime", IpcState.this.costTime);
                                measureValueSetCreate.setValue("invokeTime", IpcState.this.invokeTime);
                                measureValueSetCreate.setValue("dataSize", IpcState.this.dataSize);
                                AppMonitor.Stat.commit("ARanger", "ipcState", dimensionValueSetCreate, measureValueSetCreate);
                            } catch (Exception e) {
                                IPCLog.m78545e("IPCMonitor", "[commit][AppMonitor Stat commit]", e, new Object[0]);
                            }
                        }
                    }
                });
            }
        }

        public String toString() {
            return "IpcState{serviceName='" + this.serviceName + DinamicTokenizer.TokenSQ + ", methodName='" + this.methodName + DinamicTokenizer.TokenSQ + ", type=" + this.type + ", result=" + this.result + ", degrade=" + this.degrade + ", costTime=" + this.costTime + ", invokeTime=" + this.invokeTime + ", dataSize=" + this.dataSize + DinamicTokenizer.TokenRBR;
        }
    }
}
