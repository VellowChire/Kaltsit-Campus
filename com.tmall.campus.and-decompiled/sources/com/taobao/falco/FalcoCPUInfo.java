package com.taobao.falco;

import com.taobao.falco.FalcoEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoCPUInfo implements FalcoEnvironment.EnvironmentType {
    public int cpuCores = -1;
    public float deviceCpuUsage = -1.0f;
    public float appCpuUsage = -1.0f;

    public String toString() {
        return "cpuCores=" + this.cpuCores + ", deviceCpuUsage=" + this.deviceCpuUsage + ", appCpuUsage=" + this.appCpuUsage;
    }
}
