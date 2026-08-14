package com.taobao.orange.candidate;

import android.os.Build;
import android.os.RemoteException;
import android.text.TextUtils;
import com.taobao.orange.ConfigCenter;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.ICandidateCompare;
import com.taobao.orange.OCandidate;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.SPUtil;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class MultiAnalyze {
    private static final String JOINER_CHAR = "&";
    private static final String TAG = "MultiAnalyze";
    public static Map<String, OCandidate> candidateMap = new ConcurrentHashMap();
    public List<UnitAnalyze> unitAnalyzes = new ArrayList();

    public static void initBuildInCandidates() {
        OCandidate[] oCandidateArr = {new OCandidate("app_ver", GlobalOrange.appVersion, (Class<? extends ICandidateCompare>) VersionCompare.class), new OCandidate("os_ver", String.valueOf(Build.VERSION.SDK_INT), (Class<? extends ICandidateCompare>) IntCompare.class), new OCandidate("m_fac", String.valueOf(Build.MANUFACTURER), (Class<? extends ICandidateCompare>) StringCompare.class), new OCandidate("m_brand", String.valueOf(Build.BRAND), (Class<? extends ICandidateCompare>) StringCompare.class), new OCandidate("m_model", String.valueOf(Build.MODEL), (Class<? extends ICandidateCompare>) StringCompare.class), new OCandidate("did_hash", GlobalOrange.deviceId, (Class<? extends ICandidateCompare>) HashCompare.class)};
        OLog.m78560d(TAG, "initBuildInCandidates", new Object[0]);
        int iIntValue = ((Integer) SPUtil.getFromSharePreference(GlobalOrange.context, "enableChangeVersion", 1)).intValue();
        if (iIntValue > 0) {
            initLocalEnvironment();
        }
        addCandidate(iIntValue == 0, oCandidateArr);
    }

    public static void addCandidate(OCandidate... oCandidateArr) {
        addCandidate(true, oCandidateArr);
    }

    public static void addCandidate(boolean z, OCandidate... oCandidateArr) {
        HashSet hashSet = new HashSet();
        for (OCandidate oCandidate : oCandidateArr) {
            if (OLog.isPrintLog(1)) {
                OLog.m78560d(TAG, "addCandidate", "candidate", oCandidate);
            }
            String key = oCandidate.getKey();
            OCandidate oCandidate2 = candidateMap.get(key);
            if (oCandidate2 != null && oCandidate2.compare(oCandidate)) {
                OLog.m78566w(TAG, "addCandidate exist same", new Object[0]);
                return;
            }
            if (oCandidate2 != null) {
                OLog.m78566w(TAG, "addCandidate", "update baseCandidate", oCandidate2);
            }
            candidateMap.put(key, oCandidate);
            hashSet.add(key);
        }
        ConfigCenter.getInstance().rematchNamespace(hashSet, z);
    }

    private static void initLocalEnvironment() {
        String str = (String) SPUtil.getFromSharePreference(GlobalOrange.context, "appVersion", "");
        String str2 = (String) SPUtil.getFromSharePreference(GlobalOrange.context, "osVersion", "");
        if (TextUtils.isEmpty(str)) {
            SPUtil.saveToSharePreference(GlobalOrange.context, "appVersion", GlobalOrange.appVersion);
        }
        if (TextUtils.isEmpty(str2)) {
            SPUtil.saveToSharePreference(GlobalOrange.context, "osVersion", String.valueOf(Build.VERSION.SDK_INT));
        }
    }

    public static MultiAnalyze complie(String str, boolean z) {
        return new MultiAnalyze(str, z);
    }

    private MultiAnalyze(String str, boolean z) {
        for (String str2 : str.split("&")) {
            this.unitAnalyzes.add(UnitAnalyze.complie(str2));
        }
        if (z && OLog.isPrintLog(0)) {
            OLog.m78564v(TAG, "parse start", "unitAnalyzes", this.unitAnalyzes);
        }
    }

    public boolean match() throws RemoteException {
        for (UnitAnalyze unitAnalyze : this.unitAnalyzes) {
            OCandidate oCandidate = candidateMap.get(unitAnalyze.key);
            if (oCandidate == null) {
                if (OLog.isPrintLog(3)) {
                    OLog.m78566w(TAG, "match fail", "key", unitAnalyze.key, "reason", "no found local Candidate");
                }
                return false;
            }
            if (!unitAnalyze.match(oCandidate.getClientVal(), oCandidate.getCompare())) {
                return false;
            }
        }
        return true;
    }

    public Set<String> getKeySet() {
        HashSet hashSet = new HashSet();
        Iterator<UnitAnalyze> it = this.unitAnalyzes.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().key);
        }
        return hashSet;
    }
}
