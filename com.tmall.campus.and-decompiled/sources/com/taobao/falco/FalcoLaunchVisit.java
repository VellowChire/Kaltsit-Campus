package com.taobao.falco;

import com.taobao.falco.FalcoEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoLaunchVisit implements FalcoEnvironment.EnvironmentType {
    public String launchType = "";
    public long launchStart = -1;
    public long launchLeave = -1;
    public String installation = "";
    public int isFirstLaunch = -1;
    public int launchStatus = -1;
    public int systemRecovery = -1;
    public long lastColdStart = -1;

    public String toString() {
        return "launchType=" + this.launchType + ", launchStart=" + this.launchStart + ", launchLeave=" + this.launchLeave + ", installType=" + this.installation + ", isFirstLaunch=" + this.isFirstLaunch + ", launchStatus=" + this.launchStatus + ", systemRecovery=" + this.systemRecovery + ", lastColdStart=" + this.lastColdStart;
    }
}
