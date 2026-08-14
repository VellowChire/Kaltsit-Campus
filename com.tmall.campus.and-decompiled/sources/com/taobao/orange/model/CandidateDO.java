package com.taobao.orange.model;

import android.text.TextUtils;
import com.taobao.orange.candidate.MultiAnalyze;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public class CandidateDO implements Serializable {
    private static final String TAG = "CandidateDO";
    public String match;
    public String md5;
    public String resourceId;
    public String version;

    public boolean checkValid() {
        if (!TextUtils.isEmpty(this.resourceId) && !TextUtils.isEmpty(this.match) && !TextUtils.isEmpty(this.version)) {
            return true;
        }
        OLog.m78566w(TAG, "lack param", new Object[0]);
        return false;
    }

    public boolean checkMatch(String str) {
        try {
            MultiAnalyze multiAnalyzeComplie = MultiAnalyze.complie(this.match, true);
            boolean zMatch = multiAnalyzeComplie.match();
            if (multiAnalyzeComplie.unitAnalyzes.size() == 1 && "did_hash".equals(multiAnalyzeComplie.unitAnalyzes.get(0).key)) {
                String str2 = String.format("%s:%s:%s", str, this.version, this.match);
                if (zMatch) {
                    OrangeMonitor.commitSuccess("OrangeConfig", "did_hash", str2);
                } else {
                    OrangeMonitor.commitFail("OrangeConfig", "did_hash", str2, null, null);
                }
            }
            return zMatch;
        } catch (Exception e) {
            OLog.m78561e(TAG, "checkMatch", e, new Object[0]);
            return false;
        }
    }

    public String toString() {
        return String.format("CandidateDO{match:'%s', verison:'%s'}", this.match, this.version);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        CandidateDO candidateDO = (CandidateDO) obj;
        String str = this.resourceId;
        if (str == null ? candidateDO.resourceId != null : !str.equals(candidateDO.resourceId)) {
            return false;
        }
        String str2 = this.match;
        if (str2 == null ? candidateDO.match != null : !str2.equals(candidateDO.match)) {
            return false;
        }
        String str3 = this.version;
        String str4 = candidateDO.version;
        return str3 != null ? str3.equals(str4) : str4 == null;
    }
}
