package com.taobao.orange.cache;

import android.text.TextUtils;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.orange.GlobalOrange;
import com.taobao.orange.OThreadFactory;
import com.taobao.orange.candidate.MultiAnalyze;
import com.taobao.orange.model.CandidateDO;
import com.taobao.orange.model.IndexDO;
import com.taobao.orange.model.NameSpaceDO;
import com.taobao.orange.util.FileUtil;
import com.taobao.orange.util.OLog;
import com.taobao.orange.util.OrangeUtils;
import com.taobao.orange.util.SPUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class IndexCache {
    public volatile IndexDO mIndex = new IndexDO();
    public Map<String, Set<String>> candidateNamespace = new HashMap();

    public void load() {
        IndexDO indexDO = (IndexDO) FileUtil.restoreObject("orange.index");
        if (indexDO == null) {
            OLog.m78566w("IndexCache", "load fail", new Object[0]);
            try {
                FileUtil.clearCacheFile();
            } catch (Throwable th) {
                OLog.m78561e("IndexCache", "load clean cache exception", th, new Object[0]);
            }
        } else {
            if (OLog.isPrintLog(2)) {
                OLog.m78563i("IndexCache", MUSEvent.ON_LOAD, "indexDO", OrangeUtils.formatIndexDO(indexDO));
            }
            this.candidateNamespace = getCandidateNamespace(indexDO);
            this.mIndex = indexDO;
        }
        updateOrangeHeader();
    }

    public List<String> cache(IndexDO indexDO) {
        if (GlobalOrange.indexDiff > 0) {
            if (!TextUtils.isEmpty(indexDO.baseVersion) && !"0".equals(indexDO.baseVersion)) {
                return diffCache(indexDO);
            }
            OLog.m78562e("IndexCache", "cache", "baseVersion is empty");
        }
        Map<String, NameSpaceDO> mergedNamespaceMap = formatMergedNamespaceMap(this.mIndex.mergedNamespaces);
        Map<String, NameSpaceDO> mergedNamespaceMap2 = formatMergedNamespaceMap(indexDO.mergedNamespaces);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(mergedNamespaceMap.keySet());
        arrayList.removeAll(mergedNamespaceMap2.keySet());
        for (Map.Entry<String, NameSpaceDO> entry : mergedNamespaceMap2.entrySet()) {
            NameSpaceDO nameSpaceDO = mergedNamespaceMap.get(entry.getKey());
            NameSpaceDO value = entry.getValue();
            if (nameSpaceDO == null) {
                value.hasChanged = true;
            } else {
                boolean z = !value.equals(nameSpaceDO);
                if (z && OLog.isPrintLog(2)) {
                    OLog.m78563i("IndexCache", "cache", "compare change NameSpaceDO", OrangeUtils.formatNamespaceDO(value));
                }
                value.hasChanged = z;
            }
        }
        this.candidateNamespace = getCandidateNamespace(indexDO);
        this.mIndex = indexDO;
        updateOrangeHeader();
        OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.IndexCache.1
            @Override // java.lang.Runnable
            public void run() {
                FileUtil.persistObject(IndexCache.this.mIndex, "orange.index");
            }
        });
        return arrayList;
    }

    public final List<String> diffCache(IndexDO indexDO) {
        OLog.m78562e("IndexCache", "diffCache", "diff index, baseVersion = " + indexDO.baseVersion);
        ArrayList arrayList = new ArrayList();
        Map<String, NameSpaceDO> mergedNamespaceMap = formatMergedNamespaceMap(this.mIndex.mergedNamespaces);
        Map<String, NameSpaceDO> mergedNamespaceMap2 = formatMergedNamespaceMap(indexDO.mergedNamespaces);
        List<String> list = indexDO.offlineNamespaces;
        if (list != null && list.size() > 0) {
            Iterator<String> it = indexDO.offlineNamespaces.iterator();
            while (it.hasNext()) {
                mergedNamespaceMap.remove(it.next());
            }
            arrayList.addAll(indexDO.offlineNamespaces);
        }
        for (Map.Entry<String, NameSpaceDO> entry : mergedNamespaceMap2.entrySet()) {
            NameSpaceDO nameSpaceDO = mergedNamespaceMap.get(entry.getKey());
            NameSpaceDO value = entry.getValue();
            if (nameSpaceDO == null) {
                value.hasChanged = true;
            } else {
                boolean z = !value.equals(nameSpaceDO);
                if (z && OLog.isPrintLog(2)) {
                    OLog.m78563i("IndexCache", "diffCache", "compare change NameSpaceDO", OrangeUtils.formatNamespaceDO(value));
                }
                value.hasChanged = z;
            }
        }
        for (Map.Entry<String, NameSpaceDO> entry2 : mergedNamespaceMap.entrySet()) {
            if (!mergedNamespaceMap2.containsKey(entry2.getKey())) {
                mergedNamespaceMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        indexDO.mergedNamespaces.clear();
        indexDO.mergedNamespaces.addAll(new ArrayList(mergedNamespaceMap2.values()));
        this.candidateNamespace = getCandidateNamespace(indexDO);
        this.mIndex = indexDO;
        updateOrangeHeader();
        OThreadFactory.executeDisk(new Runnable() { // from class: com.taobao.orange.cache.IndexCache.2
            @Override // java.lang.Runnable
            public void run() {
                FileUtil.persistObject(IndexCache.this.mIndex, "orange.index");
            }
        });
        OLog.m78562e("IndexCache", "diffCache", "success");
        return arrayList;
    }

    public final Map<String, Set<String>> getCandidateNamespace(IndexDO indexDO) {
        if (indexDO == null) {
            return null;
        }
        HashMap map = new HashMap();
        for (NameSpaceDO nameSpaceDO : indexDO.mergedNamespaces) {
            List<CandidateDO> list = nameSpaceDO.candidates;
            if (list != null && !list.isEmpty()) {
                Iterator<CandidateDO> it = nameSpaceDO.candidates.iterator();
                while (it.hasNext()) {
                    for (String str : MultiAnalyze.complie(it.next().match, false).getKeySet()) {
                        Set hashSet = (Set) map.get(str);
                        if (hashSet == null) {
                            hashSet = new HashSet();
                            map.put(str, hashSet);
                        }
                        hashSet.add(nameSpaceDO.name);
                    }
                }
            }
        }
        if (OLog.isPrintLog(1)) {
            OLog.m78560d("IndexCache", "getCandidateNamespace", "result", map);
        }
        return map;
    }

    public final Map<String, NameSpaceDO> formatMergedNamespaceMap(List<NameSpaceDO> list) {
        HashMap map = new HashMap();
        if (list != null && !list.isEmpty()) {
            for (NameSpaceDO nameSpaceDO : list) {
                map.put(nameSpaceDO.name, nameSpaceDO);
            }
        }
        return map;
    }

    public final void updateOrangeHeader() {
        StringBuilder sb = new StringBuilder();
        sb.append("appKey");
        sb.append("=");
        sb.append(GlobalOrange.appKey);
        sb.append("&");
        sb.append("appVersion");
        sb.append("=");
        sb.append(GlobalOrange.appVersion);
        sb.append("&");
        sb.append("clientAppIndexVersion");
        sb.append("=");
        sb.append(getAppIndexVersion());
        OLog.m78563i("IndexCache", "updateOrangeHeader", "reqOrangeHeaderDiff", sb.toString());
        GlobalOrange.reqOrangeHeaderDiff = sb.toString();
        sb.append("&");
        sb.append("clientVersionIndexVersion");
        sb.append("=");
        sb.append(getVersionIndexVersion());
        OLog.m78563i("IndexCache", "updateOrangeHeader", "reqOrangeHeader", sb.toString());
        GlobalOrange.reqOrangeHeader = sb.toString();
    }

    public IndexDO getIndex() {
        return this.mIndex;
    }

    public Set<NameSpaceDO> getAllNameSpaces() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(this.mIndex.mergedNamespaces);
        return hashSet;
    }

    public Set<NameSpaceDO> getHighInitNameSpaces() {
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.highLazy.intValue() == 0) {
                hashSet.add(nameSpaceDO);
            }
        }
        return hashSet;
    }

    public Set<NameSpaceDO> getNotHighInitNameSpaces() {
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.highLazy.intValue() != 0) {
                hashSet.add(nameSpaceDO);
            }
        }
        return hashSet;
    }

    public Set<NameSpaceDO> getUpdateNameSpaces(Set<String> set) {
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.hasChanged) {
                if (NameSpaceDO.LEVEL_HIGH.equals(nameSpaceDO.loadLevel)) {
                    hashSet.add(nameSpaceDO);
                } else if (set != null && set.contains(nameSpaceDO.name)) {
                    hashSet.add(nameSpaceDO);
                }
            }
        }
        return hashSet;
    }

    public Set<NameSpaceDO> getUpdateNameSpacesByUsedList(Set<String> set) {
        Set<String> setFromSharePreference = SPUtil.getSetFromSharePreference(GlobalOrange.context, "key_used_list", new HashSet());
        setFromSharePreference.add("orange");
        HashSet hashSet = new HashSet();
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (nameSpaceDO.hasChanged && (setFromSharePreference.contains(nameSpaceDO.name) || (set != null && set.contains(nameSpaceDO.name)))) {
                hashSet.add(nameSpaceDO);
            }
        }
        return hashSet;
    }

    public NameSpaceDO getNameSpace(String str) {
        long jNanoTime = System.nanoTime();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (NameSpaceDO nameSpaceDO : this.mIndex.mergedNamespaces) {
            if (str.equals(nameSpaceDO.name)) {
                OLog.m78560d("IndexCache", "time (getNameSpace)", "time: " + String.valueOf((System.nanoTime() - jNanoTime) / 1000));
                return nameSpaceDO;
            }
        }
        OLog.m78560d("IndexCache", "time (getNameSpace)", "time: " + String.valueOf((System.nanoTime() - jNanoTime) / 1000));
        return null;
    }

    public String getCdnUrl() {
        if (TextUtils.isEmpty(this.mIndex.cdn)) {
            return null;
        }
        return GlobalOrange.schema + "://" + this.mIndex.cdn;
    }

    public String getAppIndexVersion() {
        return this.mIndex.appIndexVersion == null ? "0" : this.mIndex.appIndexVersion;
    }

    public String getVersionIndexVersion() {
        return this.mIndex.versionIndexVersion == null ? "0" : this.mIndex.versionIndexVersion;
    }
}
