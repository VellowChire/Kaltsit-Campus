package com.taobao.orange.model;

import android.os.Build;
import android.text.TextUtils;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeMonitor;
import com.taobao.orange.util.OrangeUtils;
import com.taobao.orange.util.SPUtil;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class NameSpaceDO implements Serializable {
    public static final int HIGH_INIT = 0;
    public static final int HIGH_LAZY = 1;
    public static final String LEVEL_DEFAULT = "DEFAULT";
    public static final String LEVEL_HIGH = "HIGH";
    private static final String TAG = "NameSpaceDO";
    public static final String TYPE_CUSTOM = "CUSTOM";
    public static final String TYPE_STANDARD = "STANDARD";
    private static final long serialVersionUID = -4740785816043854483L;
    public List<CandidateDO> candidates;
    private String changeVersion;
    public transient CandidateDO curCandidateDO;
    public transient boolean hasChanged;
    public Integer highLazy = 0;
    public String loadLevel;
    public String md5;
    public String name;
    public String resourceId;
    public String type;
    public String version;

    public boolean checkValid(ConfigDO configDO, boolean z) {
        int iIntValue = ((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "enableChangeVersion", 1)).intValue();
        boolean z2 = false;
        if (iIntValue > 0 && skipCheckConfigValid(configDO, z)) {
            if (configDO != null) {
                OLog.m78562e(TAG, "skipCheckConfigValid", "name", configDO.name, "changeVersion", this.changeVersion, "version", this.version, "localChangeVersion", configDO.getChangeVersion(), "localVersion", configDO.getCurVersion());
            }
            return false;
        }
        long j = 0;
        long j2 = configDO == null ? 0L : OrangeUtils.parseLong(configDO.getCurVersion());
        boolean z3 = (configDO == null || configDO.candidate == null) ? false : true;
        if (configDO != null && !z3) {
            j = OrangeUtils.parseLong(configDO.version);
        }
        long j3 = OrangeUtils.parseLong(this.version);
        List<CandidateDO> list = this.candidates;
        if (list != null && !list.isEmpty()) {
            if (OLog.isPrintLog(0)) {
                OLog.m78564v(TAG, "checkCandidates start", WeexContainerFragment.KEY_CONFIG, this.name, "candidates.size", Integer.valueOf(this.candidates.size()));
            }
            for (int i = 0; i < this.candidates.size(); i++) {
                CandidateDO candidateDO = this.candidates.get(i);
                if (OLog.isPrintLog(0)) {
                    OLog.m78564v(TAG, "checkCandidate start", "index", Integer.valueOf(i), candidateDO);
                }
                if (candidateDO.checkValid() && candidateDO.checkMatch(this.name)) {
                    if (z3 && OrangeUtils.parseLong(candidateDO.version) == j2) {
                        if (OLog.isPrintLog(1)) {
                            OLog.m78560d(TAG, "checkCandidate match but no version update", new Object[0]);
                        }
                        return false;
                    }
                    if (OLog.isPrintLog(1)) {
                        OLog.m78560d(TAG, "checkCandidate match", "localV", Long.valueOf(j2), "remoteV", candidateDO.version);
                    }
                    this.curCandidateDO = candidateDO;
                    return true;
                }
            }
            if (OLog.isPrintLog(1)) {
                OLog.m78560d(TAG, "checkCandidates finish", "not any match");
            }
        }
        if (iIntValue <= 0 ? j3 > j : j3 != j) {
            z2 = true;
        }
        if (!z2 && OLog.isPrintLog(1)) {
            OLog.m78560d(TAG, "checkValid", "no version update");
        }
        return z2;
    }

    private boolean skipCheckConfigValid(ConfigDO configDO, boolean z) {
        boolean z2;
        if (z) {
            z2 = z;
        } else {
            String str = (String) SPUtil.getFromSharePreference(GlobalOrange.context, "appVersion", "");
            String str2 = (String) SPUtil.getFromSharePreference(GlobalOrange.context, "osVersion", "");
            if (TextUtils.equals(str, GlobalOrange.appVersion) && TextUtils.equals(str2, String.valueOf(Build.VERSION.SDK_INT))) {
                if (configDO != null && configDO.getConfigStatus() == 2) {
                    OLog.m78562e(TAG, "skipCheckConfigValid update failed config", "name", configDO.name, "localVersion", configDO.getCurVersion(), "localChangeVersion", configDO.getChangeVersion(), "changeVersion", this.changeVersion);
                    OrangeMonitor.commitCount("ext_config_check", "config_update_fail_counts", configDO.name, 1.0d);
                    z2 = true;
                }
                z2 = z;
            } else {
                if (configDO != null) {
                    configDO.setConfigStatus(2);
                    OLog.m78562e(TAG, "skipCheckConfigValid localEnvironment changed", new Object[0]);
                    z2 = true;
                }
                z2 = z;
            }
        }
        long j = configDO == null ? 0L : OrangeUtils.parseLong(configDO.getChangeVersion());
        return ((j == 0 && OrangeUtils.parseLong(this.changeVersion) == 0) || j < OrangeUtils.parseLong(this.changeVersion) || z2) ? false : true;
    }

    public String getChangeVersion() {
        return this.changeVersion;
    }

    public void setChangeVersion(String str) {
        this.changeVersion = str;
    }

    public String toString() {
        return String.format("NameSpaceDO{level:'%s', name:'%s', verison:'%s'}", this.loadLevel, this.name, this.version);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        NameSpaceDO nameSpaceDO = (NameSpaceDO) obj;
        String str = this.loadLevel;
        if (str == null ? nameSpaceDO.loadLevel != null : !str.equals(nameSpaceDO.loadLevel)) {
            return false;
        }
        String str2 = this.md5;
        if (str2 == null ? nameSpaceDO.md5 != null : !str2.equals(nameSpaceDO.md5)) {
            return false;
        }
        String str3 = this.name;
        if (str3 == null ? nameSpaceDO.name != null : !str3.equals(nameSpaceDO.name)) {
            return false;
        }
        String str4 = this.resourceId;
        if (str4 == null ? nameSpaceDO.resourceId != null : !str4.equals(nameSpaceDO.resourceId)) {
            return false;
        }
        String str5 = this.version;
        if (str5 == null ? nameSpaceDO.version != null : !str5.equals(nameSpaceDO.version)) {
            return false;
        }
        if (getChangeVersion() == null ? nameSpaceDO.getChangeVersion() != null : !getChangeVersion().equals(nameSpaceDO.getChangeVersion())) {
            return false;
        }
        List<CandidateDO> list = this.candidates;
        List<CandidateDO> list2 = nameSpaceDO.candidates;
        return list != null ? list.equals(list2) : list2 == null;
    }
}
