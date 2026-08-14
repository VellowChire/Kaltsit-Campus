package com.alibaba.appmonitor.sample;

import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.TableName;
import com.alibaba.analytics.utils.Logger;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@TableName("ap_alarm")
public class AlarmConfig extends AMConifg {

    @Column("scp")
    public int successSampling = 0;

    @Column("fcp")
    public int failSampling = 0;

    public boolean isSampled(int i, String str, String str2, Boolean bool, Map<String, String> map) {
        ArrayList<String> arrayList = new ArrayList<>(2);
        arrayList.add(str);
        arrayList.add(str2);
        return sampling(i, arrayList, bool.booleanValue());
    }

    public final boolean sampling(int i, ArrayList<String> arrayList, boolean z) {
        if (arrayList == null || arrayList.size() == 0) {
            return checkSelfSampling(i, z);
        }
        String strRemove = arrayList.remove(0);
        if (isContains(strRemove)) {
            return ((AlarmConfig) getNext(strRemove)).sampling(i, arrayList, z);
        }
        return checkSelfSampling(i, z);
    }

    public final boolean checkSelfSampling(int i, boolean z) {
        if (z) {
            Logger.m1871sd("AlarmConfig", "samplingSeed", Integer.valueOf(i), "sampling", Integer.valueOf(this.successSampling));
            return i < this.successSampling;
        }
        Logger.m1871sd("AlarmConfig", "samplingSeed", Integer.valueOf(i), "sampling", Integer.valueOf(this.failSampling));
        return i < this.failSampling;
    }

    @Override // com.alibaba.appmonitor.sample.AMConifg
    public void setSampling(int i) {
        this.successSampling = i;
        this.failSampling = i;
    }

    public String toString() {
        return "AlarmConfig{module=" + this.module + ", monitorPoint=" + this.monitorPoint + ", offline=" + this.offline + ", failSampling=" + this.failSampling + ", successSampling=" + this.successSampling + DinamicTokenizer.TokenRBR;
    }
}
