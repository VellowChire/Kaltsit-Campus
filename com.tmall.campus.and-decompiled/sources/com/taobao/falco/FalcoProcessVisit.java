package com.taobao.falco;

import com.taobao.falco.FalcoEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoProcessVisit implements FalcoEnvironment.EnvironmentType {
    public int processId = -1;
    public String processName = "";
    public long processStart = -1;
    public int processRecovery = -1;

    public String toString() {
        return "processId=" + this.processId + ", processName=" + this.processName + ", processStart=" + this.processStart + ", processRecovery=" + this.processRecovery;
    }
}
