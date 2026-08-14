package com.taobao.falco;

import com.taobao.falco.FalcoEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoStorageInfo implements FalcoEnvironment.EnvironmentType {
    public long diskTotal = -1;
    public long diskFree = -1;

    public String toString() {
        return "diskTotal=" + this.diskTotal + ", diskFree=" + this.diskFree;
    }
}
