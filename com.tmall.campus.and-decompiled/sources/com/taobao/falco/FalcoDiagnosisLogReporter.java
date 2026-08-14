package com.taobao.falco;

import android.text.TextUtils;
import anet.channel.util.ALog;
import com.taobao.android.IDiagnoseInterface;
import com.taobao.android.diagnose.scene.engine.api.Facts;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class FalcoDiagnosisLogReporter {
    public final String mBizName;
    public long mLastTimestamp = -1;
    public final long mPeriod;

    public FalcoDiagnosisLogReporter(String str, long j) {
        this.mBizName = TextUtils.isEmpty(str) ? "default" : str;
        this.mPeriod = j;
    }

    public void sceneTrigger(Map<String, ?> map) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mLastTimestamp;
        if (j == -1 || jCurrentTimeMillis - j > this.mPeriod) {
            this.mLastTimestamp = jCurrentTimeMillis;
            try {
                Facts facts = new Facts();
                if (map != null) {
                    facts.put(map);
                }
                IDiagnoseInterface.getInstance().sceneTrigger(this.mBizName, facts);
                return;
            } catch (Exception e) {
                ALog.m356e("falco.DiagnosisLogReporter", "sceneTrigger", null, "error", e.toString());
                return;
            }
        }
        ALog.m356e("falco.DiagnosisLogReporter", "sceneTrigger", null, "error", "Reporting frequency limit");
    }
}
