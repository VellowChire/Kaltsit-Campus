package com.taobao.falco;

import com.taobao.falco.FalcoEnvironment;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoFlowSession implements FalcoEnvironment.EnvironmentType {
    public String afcId = "";
    public String afcType = "";
    public String sourceUrl = "";

    public String toString() {
        return "afcId=" + this.afcId + ", sourceUrl=" + this.sourceUrl;
    }
}
