package com.taobao.falco;

import com.taobao.falco.FalcoEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoMemoryInfo implements FalcoEnvironment.EnvironmentType {
    public long memTotal = -1;
    public long memFree = -1;
    public long appMemUsage = -1;
    public long nativeHeapSize = -1;
    public long javaMemUsage = -1;
    public long javaMemTotal = -1;
    public long javaMemMax = -1;
    public int isLowMemory = -1;

    public String toString() {
        return "memTotal=" + this.memTotal + ", memFree=" + this.memFree + ", appMemUsage=" + this.appMemUsage + ", nativeHeapSize=" + this.nativeHeapSize + ", javaMemUsage=" + this.javaMemUsage + ", javaMemTotal=" + this.javaMemTotal + ", javaMemMax=" + this.javaMemMax + ", isLowMemory=" + this.isLowMemory;
    }
}
