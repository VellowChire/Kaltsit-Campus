package com.taobao.falco;

import com.taobao.falco.FalcoEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoDevicePortrait implements FalcoEnvironment.EnvironmentType {
    public String deviceType = "";
    public String deviceLevel = "";
    public String deviceModel = "";
    public String deviceBrand = "";

    public String toString() {
        return "deviceType=" + this.deviceType + ", deviceLevel=" + this.deviceLevel + ", deviceModel=" + this.deviceModel + ", deviceBrand=" + this.deviceBrand;
    }
}
