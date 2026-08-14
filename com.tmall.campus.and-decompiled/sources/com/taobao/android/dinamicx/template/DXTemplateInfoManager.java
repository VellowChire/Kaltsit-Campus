package com.taobao.android.dinamicx.template;

import android.text.TextUtils;
import android.util.LruCache;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.dinamicx.DinamicXEngine;
import com.taobao.android.dinamicx.config.DXConfigCenter;
import com.taobao.android.dinamicx.log.DXLog;
import com.taobao.android.dinamicx.log.DXRemoteLog;
import com.taobao.android.dinamicx.model.DXLongSparseArray;
import com.taobao.android.dinamicx.template.download.DXIOUtils;
import com.taobao.android.dinamicx.template.download.DXTemplateItem;
import com.taobao.android.dinamicx.template.download.DXTemplatePackageInfo;
import com.taobao.android.dinamicx.template.loader.DXFileManager;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class DXTemplateInfoManager {
    private static final int EXIST_IN_ASSETS = 2;
    private static final int EXIST_IN_FILES = 1;
    private static final int EXIST_IN_NO = -1;
    private static final int EXIST_IN_UNKNOW = 0;
    private final Map<String, Map<String, Set<Long>>> dirtyVersionsFromDB;
    private final LruCache<String, Integer> existCache;
    private ConcurrentHashMap<String, JSONObject> presetTemplateInfos;
    private final DXLongSparseArray<DXDowngradeTableInfo> templateInfoCache;
    private final Map<String, Set<Long>> templateNameEngineIdMap;
    private final Map<String, Map<String, LinkedList<DXTemplateItem>>> templatesInfoFromDB;

    private DXTemplateInfoManager() {
        this.presetTemplateInfos = new ConcurrentHashMap<>();
        this.dirtyVersionsFromDB = new HashMap();
        this.templatesInfoFromDB = new HashMap();
        this.templateInfoCache = new DXLongSparseArray<>();
        this.templateNameEngineIdMap = new HashMap();
        this.existCache = new LruCache<>(100);
    }

    public static class SingletonHolder {
        private static final DXTemplateInfoManager INSTANCE = new DXTemplateInfoManager();

        private SingletonHolder() {
        }
    }

    public static DXTemplateInfoManager getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void putPresetTemplateInfo(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        this.presetTemplateInfos.put(str, jSONObject);
    }

    public boolean needLoadPresetTemplateInfo(String str) {
        return !TextUtils.isEmpty(str) && this.presetTemplateInfos.get(str) == null;
    }

    public void clearPresetTemplateInfo(String str) {
        this.presetTemplateInfos.remove(str);
    }

    public class DXDowngradeTableInfo {
        Map<String, LinkedList<DXTemplateItem>> downgradeTableInfo;

        private DXDowngradeTableInfo() {
            this.downgradeTableInfo = new HashMap();
        }
    }

    private void syncTable(String str, long j, DXTemplateItem dXTemplateItem) {
        LinkedList<DXTemplateItem> linkedList;
        synchronized (this.templateInfoCache) {
            try {
                DXDowngradeTableInfo dXDowngradeTableInfo = this.templateInfoCache.get(j);
                if (dXDowngradeTableInfo == null) {
                    dXDowngradeTableInfo = new DXDowngradeTableInfo();
                    this.templateInfoCache.put(j, dXDowngradeTableInfo);
                }
                linkedList = dXDowngradeTableInfo.downgradeTableInfo.get(dXTemplateItem.name);
                if (linkedList == null) {
                    Map<String, LinkedList<DXTemplateItem>> map = this.templatesInfoFromDB.get(str);
                    if (map == null || map.get(dXTemplateItem.name) == null) {
                        syncMainTable(str, dXTemplateItem);
                    }
                    Map<String, LinkedList<DXTemplateItem>> map2 = this.templatesInfoFromDB.get(str);
                    if (map2 != null) {
                        LinkedList<DXTemplateItem> linkedList2 = map2.get(dXTemplateItem.name);
                        if (linkedList2 == null) {
                            dXDowngradeTableInfo.downgradeTableInfo.put(dXTemplateItem.name, new LinkedList<>());
                        } else {
                            dXDowngradeTableInfo.downgradeTableInfo.put(dXTemplateItem.name, new LinkedList<>(linkedList2));
                        }
                    }
                }
            } finally {
            }
        }
        if (linkedList == null) {
            synchronized (this.templateNameEngineIdMap) {
                try {
                    String str2 = str + dXTemplateItem.name;
                    Set<Long> set = this.templateNameEngineIdMap.get(str2);
                    if (set == null) {
                        HashSet hashSet = new HashSet();
                        hashSet.add(Long.valueOf(j));
                        this.templateNameEngineIdMap.put(str2, hashSet);
                    } else {
                        set.add(Long.valueOf(j));
                    }
                } finally {
                }
            }
        }
    }

    private void syncMainTable(String str, DXTemplateItem dXTemplateItem) {
        LinkedList<DXTemplateItem> linkedListQueryTemplates;
        synchronized (this.templatesInfoFromDB) {
            try {
                Map<String, LinkedList<DXTemplateItem>> map = this.templatesInfoFromDB.get(str);
                if (map == null) {
                    map = new HashMap<>();
                    this.templatesInfoFromDB.put(str, map);
                }
                if (map.get(dXTemplateItem.name) == null) {
                    if (DXConfigCenter.isFilterDirtyTemplate()) {
                        linkedListQueryTemplates = DXTemplateDBManager.getInstance().queryWithDirtyColumn(str, dXTemplateItem);
                        filterDirtyList(str, dXTemplateItem.name, linkedListQueryTemplates);
                    } else {
                        linkedListQueryTemplates = DXTemplateDBManager.getInstance().queryTemplates(str, dXTemplateItem);
                    }
                    DXTemplateItem dXTemplateItemFindPresetTemplate = findPresetTemplate(str, dXTemplateItem);
                    if (dXTemplateItemFindPresetTemplate != null) {
                        insertTemplate(linkedListQueryTemplates, dXTemplateItemFindPresetTemplate);
                    }
                    map.put(dXTemplateItem.name, linkedListQueryTemplates);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void filterDirtyList(@Nullable String str, @Nullable String str2, @Nullable LinkedList<DXTemplateItem> linkedList) {
        if (linkedList == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        synchronized (this.dirtyVersionsFromDB) {
            try {
                Map<String, Set<Long>> map = this.dirtyVersionsFromDB.get(str);
                if (map == null) {
                    map = new HashMap<>();
                    this.dirtyVersionsFromDB.put(str, map);
                }
                Set<Long> hashSet = map.get(str2);
                if (hashSet == null) {
                    hashSet = new HashSet<>();
                }
                Iterator<DXTemplateItem> it = linkedList.iterator();
                while (it.hasNext()) {
                    DXTemplateItem next = it.next();
                    if (next.isDirty) {
                        it.remove();
                        hashSet.add(Long.valueOf(next.version));
                    }
                }
                map.put(str2, hashSet);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private int toInt(Integer num) {
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    private boolean isParamsValid(String str, long j, DXTemplateItem dXTemplateItem) {
        return j != 0 && DXTemplateNamePathUtil.isValid(str, dXTemplateItem);
    }

    private DXTemplateItem findPresetTemplate(String str, DXTemplateItem dXTemplateItem) {
        JSONObject jSONObject = this.presetTemplateInfos.get(str);
        if (jSONObject == null || jSONObject.isEmpty()) {
            return findPresetTemplateByAssetsList(str, dXTemplateItem);
        }
        return findPresetTemplateByInfoFile(str, dXTemplateItem, jSONObject);
    }

    private DXTemplateItem findPresetTemplateByInfoFile(String str, DXTemplateItem dXTemplateItem, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject.getJSONObject(dXTemplateItem.name);
        if (jSONObject2 == null || jSONObject2.isEmpty()) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78478i("DXTemplateInfoManager", str + '|' + dXTemplateItem.name + "无内置");
            }
            return null;
        }
        long longValue = jSONObject2.getLongValue("version");
        if (longValue <= 0) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78483w("DXTemplateInfoManager", str + '|' + dXTemplateItem.name + "内置索引文件版本号非数字或版本号小于1");
            }
            return null;
        }
        String string = jSONObject2.getString(DXTemplateNamePathUtil.DX_MAIN_TEMPLATE_NAME);
        if (TextUtils.isEmpty(string)) {
            if (DinamicXEngine.isDebug()) {
                DXLog.m78483w("DXTemplateInfoManager", str + '|' + dXTemplateItem.name + "内置索引文件缺少主模板路径");
            }
            return null;
        }
        DXTemplateItem dXTemplateItem2 = new DXTemplateItem();
        dXTemplateItem2.name = dXTemplateItem.name;
        dXTemplateItem2.version = longValue;
        dXTemplateItem2.isPreset = true;
        DXTemplatePackageInfo dXTemplatePackageInfo = new DXTemplatePackageInfo();
        dXTemplateItem2.packageInfo = dXTemplatePackageInfo;
        dXTemplatePackageInfo.mainFilePath = string;
        JSONObject jSONObject3 = jSONObject2.getJSONObject("other");
        if (jSONObject3 != null && !jSONObject3.isEmpty()) {
            dXTemplateItem2.packageInfo.initSubFilePathDict();
            for (String str2 : jSONObject3.keySet()) {
                dXTemplateItem2.packageInfo.subFilePathDict.put(str2, jSONObject3.getString(str2));
            }
        }
        return dXTemplateItem2;
    }

    private DXTemplateItem findPresetTemplateByAssetsList(String str, DXTemplateItem dXTemplateItem) {
        StringBuilder sb = new StringBuilder(DXFileManager.getInstance().getAssetsPath());
        sb.append(str);
        sb.append(DXTemplateNamePathUtil.DIR);
        sb.append(dXTemplateItem.name);
        long jFindMaxVersion = DXTemplateNamePathUtil.findMaxVersion(DXIOUtils.getAssetsFileNameList(sb.toString()));
        if (jFindMaxVersion < 0) {
            return null;
        }
        DXTemplateItem dXTemplateItem2 = new DXTemplateItem();
        dXTemplateItem2.name = dXTemplateItem.name;
        dXTemplateItem2.version = jFindMaxVersion;
        sb.append(DXTemplateNamePathUtil.DIR);
        sb.append(jFindMaxVersion);
        String string = sb.toString();
        String[] assetsFileNameList = DXIOUtils.getAssetsFileNameList(string);
        if (assetsFileNameList != null) {
            HashMap map = new HashMap();
            for (String str2 : assetsFileNameList) {
                map.put(str2, string + DXTemplateNamePathUtil.DIR + str2);
            }
            String str3 = map.get(DXTemplateNamePathUtil.DX_MAIN_TEMPLATE_NAME);
            if (TextUtils.isEmpty(str3)) {
                return null;
            }
            map.remove(DXTemplateNamePathUtil.DX_MAIN_TEMPLATE_NAME);
            dXTemplateItem2.isPreset = true;
            DXTemplatePackageInfo dXTemplatePackageInfo = new DXTemplatePackageInfo();
            dXTemplateItem2.packageInfo = dXTemplatePackageInfo;
            dXTemplatePackageInfo.subFilePathDict = map.isEmpty() ? null : map;
            dXTemplateItem2.packageInfo.mainFilePath = str3;
        }
        return dXTemplateItem2;
    }

    public boolean isTemplateExist(String str, DXTemplateItem dXTemplateItem) {
        if (DXTemplateNamePathUtil.isValid(str, dXTemplateItem)) {
            String str2 = str + dXTemplateItem.getIdentifier();
            synchronized (this.existCache) {
                try {
                    int i = toInt(this.existCache.get(str2));
                    if (i == -1) {
                        return false;
                    }
                    if (i == 0) {
                        Map<String, LinkedList<DXTemplateItem>> map = this.templatesInfoFromDB.get(str);
                        if (map == null || map.get(dXTemplateItem.name) == null) {
                            syncMainTable(str, dXTemplateItem);
                        }
                        Map<String, LinkedList<DXTemplateItem>> map2 = this.templatesInfoFromDB.get(str);
                        if (map2 != null) {
                            LinkedList<DXTemplateItem> linkedList = map2.get(dXTemplateItem.name);
                            if (linkedList != null && !linkedList.isEmpty()) {
                                for (DXTemplateItem dXTemplateItem2 : linkedList) {
                                    if (dXTemplateItem2.version == dXTemplateItem.version) {
                                        if (dXTemplateItem2.isPreset) {
                                            dXTemplateItem.isPreset = true;
                                            this.existCache.put(str2, 2);
                                        } else {
                                            dXTemplateItem.isPreset = false;
                                            this.existCache.put(str2, 1);
                                        }
                                        return true;
                                    }
                                }
                                this.existCache.put(str2, -1);
                                return false;
                            }
                            this.existCache.put(str2, -1);
                            return false;
                        }
                        this.existCache.put(str2, -1);
                        return false;
                    }
                    if (i == 1) {
                        dXTemplateItem.isPreset = false;
                        return true;
                    }
                    if (i == 2) {
                        dXTemplateItem.isPreset = true;
                        return true;
                    }
                } finally {
                }
            }
        }
        return false;
    }

    public boolean isTemplateDirty(String str, DXTemplateItem dXTemplateItem) {
        if (!DXTemplateNamePathUtil.isValid(str, dXTemplateItem)) {
            return false;
        }
        synchronized (this.dirtyVersionsFromDB) {
            try {
                Map<String, Set<Long>> map = this.dirtyVersionsFromDB.get(str);
                if (map == null) {
                    return false;
                }
                Set<Long> set = map.get(dXTemplateItem.name);
                if (set == null) {
                    return false;
                }
                return set.contains(Long.valueOf(dXTemplateItem.version));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public Set<Long> getTemplateVersions(String str, long j, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (this.templateInfoCache) {
            try {
                LinkedList<DXTemplateItem> linkedList = this.templateInfoCache.get(j).downgradeTableInfo.get(str2);
                if (linkedList == null) {
                    return null;
                }
                if (linkedList.size() == 0) {
                    return null;
                }
                HashSet hashSet = new HashSet();
                for (DXTemplateItem dXTemplateItem : linkedList) {
                    if (dXTemplateItem != null) {
                        hashSet.add(Long.valueOf(dXTemplateItem.version));
                    }
                }
                return hashSet;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public DXTemplateItem getAvailableTemplate(String str, long j, DXTemplateItem dXTemplateItem) {
        Collection<String> collection;
        if (isParamsValid(str, j, dXTemplateItem)) {
            syncTable(str, j, dXTemplateItem);
            synchronized (this.templateInfoCache) {
                try {
                    LinkedList<DXTemplateItem> linkedList = this.templateInfoCache.get(j).downgradeTableInfo.get(dXTemplateItem.name);
                    if (linkedList != null) {
                        if (linkedList.size() == 0) {
                            return null;
                        }
                        Iterator<DXTemplateItem> itDescendingIterator = linkedList.descendingIterator();
                        long j2 = -1;
                        while (itDescendingIterator.hasNext()) {
                            DXTemplateItem next = itDescendingIterator.next();
                            long j3 = next.version;
                            long j4 = dXTemplateItem.version;
                            if (j3 != j4) {
                                if (next.isPreset) {
                                    j2 = j3;
                                }
                                if (j3 >= j4) {
                                    next = null;
                                } else if (j3 < j2) {
                                    return null;
                                }
                            }
                            if (next != null && ((collection = dXTemplateItem.skipVersions) == null || !collection.contains(String.valueOf(next.version)))) {
                                return next;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return null;
    }

    public DXTemplateItem getPresetTemplate(String str, long j, DXTemplateItem dXTemplateItem) {
        if (!isParamsValid(str, j, dXTemplateItem)) {
            return null;
        }
        syncTable(str, j, dXTemplateItem);
        synchronized (this.templateInfoCache) {
            try {
                Iterator<DXTemplateItem> itDescendingIterator = this.templateInfoCache.get(j).downgradeTableInfo.get(dXTemplateItem.name).descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    DXTemplateItem next = itDescendingIterator.next();
                    if (next.isPreset && next.version <= dXTemplateItem.version) {
                        return next;
                    }
                }
                return null;
            } finally {
            }
        }
    }

    public DXTemplateItem getSelfOrPresetTemplate(String str, long j, DXTemplateItem dXTemplateItem) {
        Collection<String> collection;
        if (isParamsValid(str, j, dXTemplateItem)) {
            syncTable(str, j, dXTemplateItem);
            synchronized (this.templateInfoCache) {
                try {
                    Iterator<DXTemplateItem> itDescendingIterator = this.templateInfoCache.get(j).downgradeTableInfo.get(dXTemplateItem.name).descendingIterator();
                    while (itDescendingIterator.hasNext()) {
                        DXTemplateItem next = itDescendingIterator.next();
                        long j2 = next.version;
                        long j3 = dXTemplateItem.version;
                        if (j2 != j3 && (!next.isPreset || j2 >= j3)) {
                            next = null;
                        }
                        if (next != null && ((collection = dXTemplateItem.skipVersions) == null || !collection.contains(String.valueOf(next.version)))) {
                            return next;
                        }
                    }
                } finally {
                }
            }
        }
        return null;
    }

    public void removeTemplate(String str, DXTemplateItem dXTemplateItem) {
        removeTemplate(str, dXTemplateItem, true, false);
    }

    public void removeTemplate(String str, DXTemplateItem dXTemplateItem, boolean z, boolean z2) {
        HashSet hashSet;
        LinkedList<DXTemplateItem> linkedList;
        if (DXTemplateNamePathUtil.isValid(str, dXTemplateItem)) {
            synchronized (this.templatesInfoFromDB) {
                try {
                    Map<String, LinkedList<DXTemplateItem>> map = this.templatesInfoFromDB.get(str);
                    if (map == null || map.get(dXTemplateItem.name) == null) {
                        syncMainTable(str, dXTemplateItem);
                    }
                    Map<String, LinkedList<DXTemplateItem>> map2 = this.templatesInfoFromDB.get(str);
                    if (map2 != null) {
                        LinkedList<DXTemplateItem> linkedList2 = map2.get(dXTemplateItem.name);
                        if (linkedList2 == null) {
                            map2.put(dXTemplateItem.name, new LinkedList<>());
                        } else if (!z2) {
                            linkedList2.remove(dXTemplateItem);
                        } else {
                            Iterator<DXTemplateItem> it = linkedList2.iterator();
                            while (it.hasNext()) {
                                DXTemplateItem next = it.next();
                                if (next.getName().equals(dXTemplateItem.getName()) && next.getVersion() == dXTemplateItem.version) {
                                    it.remove();
                                }
                            }
                        }
                    }
                } finally {
                }
            }
            synchronized (this.existCache) {
                this.existCache.put(str + dXTemplateItem.getIdentifier(), -1);
            }
            synchronized (this.templateNameEngineIdMap) {
                try {
                    Set<Long> set = this.templateNameEngineIdMap.get(str + dXTemplateItem.name);
                    hashSet = (set == null || set.isEmpty()) ? null : new HashSet(set);
                } finally {
                }
            }
            if (hashSet != null && !hashSet.isEmpty()) {
                synchronized (this.templateInfoCache) {
                    try {
                        Iterator it2 = hashSet.iterator();
                        while (it2.hasNext()) {
                            DXDowngradeTableInfo dXDowngradeTableInfo = this.templateInfoCache.get(((Long) it2.next()).longValue());
                            if (dXDowngradeTableInfo != null && (linkedList = dXDowngradeTableInfo.downgradeTableInfo.get(dXTemplateItem.name)) != null) {
                                linkedList.remove(dXTemplateItem);
                            }
                        }
                    } finally {
                    }
                }
            }
            if (z) {
                DXTemplateDBManager.getInstance().deleteTemplateItem(str, dXTemplateItem);
            }
        }
    }

    public void updateTemplate(String str, long j, DXTemplateItem dXTemplateItem) {
        HashSet hashSet;
        if (isParamsValid(str, j, dXTemplateItem)) {
            synchronized (this.templatesInfoFromDB) {
                try {
                    Map<String, LinkedList<DXTemplateItem>> map = this.templatesInfoFromDB.get(str);
                    if (map == null || map.get(dXTemplateItem.name) == null) {
                        syncMainTable(str, dXTemplateItem);
                    }
                    Map<String, LinkedList<DXTemplateItem>> map2 = this.templatesInfoFromDB.get(str);
                    if (map2 != null) {
                        LinkedList<DXTemplateItem> linkedList = map2.get(dXTemplateItem.name);
                        if (linkedList == null) {
                            linkedList = new LinkedList<>();
                            map2.put(dXTemplateItem.name, linkedList);
                        }
                        if (!insertTemplate(linkedList, dXTemplateItem)) {
                            return;
                        }
                    }
                    synchronized (this.existCache) {
                        this.existCache.put(str + dXTemplateItem.getIdentifier(), 1);
                    }
                    synchronized (this.templateNameEngineIdMap) {
                        try {
                            Set<Long> set = this.templateNameEngineIdMap.get(str + dXTemplateItem.name);
                            hashSet = (set == null || set.isEmpty()) ? null : new HashSet(set);
                        } finally {
                        }
                    }
                    if (hashSet == null || hashSet.isEmpty()) {
                        return;
                    }
                    synchronized (this.templateInfoCache) {
                        try {
                            Iterator it = hashSet.iterator();
                            while (it.hasNext()) {
                                DXDowngradeTableInfo dXDowngradeTableInfo = this.templateInfoCache.get(((Long) it.next()).longValue());
                                if (dXDowngradeTableInfo != null) {
                                    insertTemplate(dXDowngradeTableInfo.downgradeTableInfo.get(dXTemplateItem.name), dXTemplateItem);
                                }
                            }
                        } finally {
                        }
                    }
                } finally {
                }
            }
        }
    }

    public static boolean isEnableDirtyStoragePerf(String str) {
        return DXConfigCenter.isEnableDirtyStoragePerf(str);
    }

    public void updateTemplateDirty(String str, List<DXTemplateItem> list) {
        List<DXTemplateItem> listFilterValidTemplates = filterValidTemplates(str, list);
        if (listFilterValidTemplates == null || listFilterValidTemplates.isEmpty()) {
            return;
        }
        if (!isEnableDirtyStoragePerf(str)) {
            Iterator<DXTemplateItem> it = listFilterValidTemplates.iterator();
            while (it.hasNext()) {
                removeTemplate(str, it.next(), false, true);
            }
        }
        synchronized (this.dirtyVersionsFromDB) {
            try {
                for (DXTemplateItem dXTemplateItem : listFilterValidTemplates) {
                    Map<String, Set<Long>> map = this.dirtyVersionsFromDB.get(str);
                    if (map == null) {
                        map = new HashMap<>();
                        this.dirtyVersionsFromDB.put(str, map);
                    }
                    Set<Long> hashSet = map.get(dXTemplateItem.name);
                    if (hashSet == null) {
                        hashSet = new HashSet<>();
                        map.put(dXTemplateItem.name, hashSet);
                    }
                    hashSet.add(Long.valueOf(dXTemplateItem.version));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public List<DXTemplateItem> filterValidTemplates(String str, List<DXTemplateItem> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (DXTemplateItem dXTemplateItem : list) {
            if (DXTemplateNamePathUtil.isValid(str, dXTemplateItem)) {
                arrayList.add(dXTemplateItem);
            }
        }
        return arrayList;
    }

    public synchronized int downgradeTemplate(String str, long j, DXTemplateItem dXTemplateItem) {
        try {
            if (isParamsValid(str, j, dXTemplateItem)) {
                syncTable(str, j, dXTemplateItem);
                LinkedList<DXTemplateItem> linkedList = this.templateInfoCache.get(j).downgradeTableInfo.get(dXTemplateItem.name);
                int size = linkedList.size();
                Iterator<DXTemplateItem> itDescendingIterator = linkedList.descendingIterator();
                while (itDescendingIterator.hasNext()) {
                    DXTemplateItem next = itDescendingIterator.next();
                    if (dXTemplateItem.version == next.version) {
                        if (next.isPreset) {
                            if (DinamicXEngine.isDebug()) {
                                DXLog.m78478i("DXTemplateInfoManager", str + '|' + dXTemplateItem.name + "内置被降级，无法再降级");
                            }
                            itDescendingIterator.remove();
                            return 2;
                        }
                        if (size == 1 && DinamicXEngine.isDebug()) {
                            DXLog.m78478i("DXTemplateInfoManager", str + '|' + dXTemplateItem.name + "无内置情况，无法再降级");
                        }
                        itDescendingIterator.remove();
                        return 1;
                    }
                }
            }
            return 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    public DXTemplatePackageInfo getPackageInfo(String str, DXTemplateItem dXTemplateItem) {
        LinkedList<DXTemplateItem> linkedList;
        if (DXTemplateNamePathUtil.isValid(str, dXTemplateItem)) {
            synchronized (this.templatesInfoFromDB) {
                try {
                    Map<String, LinkedList<DXTemplateItem>> map = this.templatesInfoFromDB.get(str);
                    if (map == null || map.get(dXTemplateItem.name) == null) {
                        syncMainTable(str, dXTemplateItem);
                    }
                    Map<String, LinkedList<DXTemplateItem>> map2 = this.templatesInfoFromDB.get(str);
                    if (map2 != null && (linkedList = map2.get(dXTemplateItem.name)) != null) {
                        if (linkedList.size() == 0) {
                            return null;
                        }
                        Iterator<DXTemplateItem> itDescendingIterator = linkedList.descendingIterator();
                        while (itDescendingIterator.hasNext()) {
                            DXTemplateItem next = itDescendingIterator.next();
                            if (next.version == dXTemplateItem.version) {
                                return next.packageInfo;
                            }
                        }
                    }
                } finally {
                }
            }
        }
        return null;
    }

    public synchronized void clearTemplateInfoCache(long j) {
        if (j != 0) {
            this.templateInfoCache.remove(j);
        }
    }

    public boolean insertTemplate(LinkedList<DXTemplateItem> linkedList, DXTemplateItem dXTemplateItem) {
        if (linkedList == null || dXTemplateItem == null) {
            return false;
        }
        long j = dXTemplateItem.version;
        int size = linkedList.size();
        if (size == 0) {
            linkedList.add(dXTemplateItem);
            return true;
        }
        if (linkedList.getLast() != null && j > linkedList.getLast().version) {
            linkedList.add(dXTemplateItem);
            return true;
        }
        Iterator<DXTemplateItem> itDescendingIterator = linkedList.descendingIterator();
        itDescendingIterator.next();
        int i = size - 2;
        while (itDescendingIterator.hasNext()) {
            if (itDescendingIterator.next().version < j) {
                linkedList.add(i + 1, dXTemplateItem);
                return true;
            }
            i--;
        }
        linkedList.addFirst(dXTemplateItem);
        return true;
    }

    public static boolean removeWhenFileIsInvalid(String str, DXTemplateItem dXTemplateItem, String str2) {
        getInstance().removeTemplate(str, dXTemplateItem);
        StringBuilder sb = new StringBuilder();
        sb.append(str2);
        sb.append(" removeTemplate ");
        sb.append(dXTemplateItem == null ? "null" : dXTemplateItem.getIdentifier());
        DXRemoteLog.remoteLoge(sb.toString());
        return true;
    }
}
