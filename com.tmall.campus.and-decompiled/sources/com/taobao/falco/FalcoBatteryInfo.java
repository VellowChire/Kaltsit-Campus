package com.taobao.falco;

import com.taobao.falco.FalcoEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoBatteryInfo implements FalcoEnvironment.EnvironmentType {
    public int batteryState = -1;
    public int batteryLevel = -1;
    public int lowPowerMode = -1;
    public int temperature = -1;

    public String toString() {
        return "batteryState=" + this.batteryState + ", batteryLevel=" + this.batteryLevel + ", lowPowerMode=" + this.lowPowerMode + ", temperature=" + this.temperature;
    }
}
