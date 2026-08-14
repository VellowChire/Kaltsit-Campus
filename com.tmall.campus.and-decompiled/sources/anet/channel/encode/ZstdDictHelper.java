package anet.channel.encode;

import anet.channel.AwcnConfig;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.encode.ZstdResponseHelper;
import anet.channel.statist.LaunchLoadZstdObject;
import anet.channel.statist.ZstdLinkStatistic;
import anet.channel.strategy.dispatch.DispatchZstdDictEvent;
import anet.channel.util.ALog;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ZstdDictHelper {
    public static HashMap<String, ZstdAttributes> zstdAttributesMap;
    public static LruCache<String, byte[]> zstdDcitLruCache;

    public enum ZstdDictOverMaxLenType {
        NO_OVER_MAX_LEN,
        OVER_MAX_PRE_LEN,
        OVER_MAX_SUM_LEN
    }

    public static synchronized void loadZstdAttributesMap() {
        try {
            HashMap<String, ZstdAttributes> map = zstdAttributesMap;
            if (map == null || map.isEmpty()) {
                File file = FileHelper.getFile("init_load", "awcn_zstd_config_dir/", "zstd_config", "[zstd-d]");
                LaunchLoadZstdObject launchLoadZstdObject = new LaunchLoadZstdObject("init_load");
                HashMap<String, ZstdAttributes> map2 = (HashMap) FileHelper.loadFile(launchLoadZstdObject, "init_load", file, "[zstd-d]");
                zstdAttributesMap = map2;
                if (map2 == null) {
                    ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] loadZstdAttributesMap zstdAttributesMap is null!", null, new Object[0]);
                    return;
                }
                Iterator<Map.Entry<String, ZstdAttributes>> it = map2.entrySet().iterator();
                while (it.hasNext()) {
                    launchLoadZstdObject.indexList += "[" + it.next().getKey() + "]";
                }
                launchLoadZstdObject.indexList += "-[" + launchLoadZstdObject.flag + "]";
                AppMonitor.getInstance().commitStat(launchLoadZstdObject);
            }
        } finally {
        }
    }

    public static synchronized void loadFile(String str) {
        try {
            HashMap<String, ZstdAttributes> map = zstdAttributesMap;
            if (map == null || map.isEmpty()) {
                zstdAttributesMap = (HashMap) FileHelper.loadFile(str, FileHelper.getFile(str, "awcn_zstd_config_dir/", "zstd_config", "[zstd-d]"), "[zstd-d]");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized ZstdAttributes getZstdAttributesByUrlKey(String str, String str2) {
        if (str != null) {
            if (!str.isEmpty()) {
                loadFile(str2);
                HashMap<String, ZstdAttributes> map = zstdAttributesMap;
                if (map != null && !map.isEmpty()) {
                    ZstdAttributes zstdAttributes = zstdAttributesMap.get(str);
                    if (zstdAttributes != null) {
                        return zstdAttributes;
                    }
                    ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getZstdAttributesByUrlKey zstdAttributes null! urlKey=" + str, str2, new Object[0]);
                    return null;
                }
                ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getZstdAttributesByUrlKey zstdAttributesMap null! urlKey=" + str, str2, new Object[0]);
                return null;
            }
        }
        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getZstdAttributesByUrlKey urlKey null!", str2, new Object[0]);
        return null;
    }

    public static synchronized void updateMatchPath(ZstdResponseHelper.UseAsDictionary useAsDictionary, String str, String str2) {
        ZstdAttributes zstdAttributesByUrlKey;
        if (useAsDictionary != null) {
            if (useAsDictionary.matchPath != null && (zstdAttributesByUrlKey = getZstdAttributesByUrlKey(str, str2)) != null) {
                zstdAttributesByUrlKey.matchPath = useAsDictionary.matchPath;
                ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] updateMatchPath! urlKey=" + str, str2, "matchPath", zstdAttributesByUrlKey.matchPath);
            }
        }
    }

    public static synchronized void updateZstdDictFail(String str, String str2) {
        ZstdAttributes zstdAttributesByUrlKey = getZstdAttributesByUrlKey(str, str2);
        if (zstdAttributesByUrlKey == null) {
            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] updateZstdDictFail zstdAttributes null! urlKey=" + str, str2, new Object[0]);
            return;
        }
        long j = zstdAttributesByUrlKey.zstdDictFailCount + 1;
        zstdAttributesByUrlKey.zstdDictFailCount = j;
        if (j > AwcnConfig.getZstdDictFailCount()) {
            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] updateZstdDictFail ! force remove dict file! zstdDictFailCount=" + zstdAttributesByUrlKey.zstdDictFailCount, str2, "urlKey", str);
            forceRemove(str, str2);
        }
        if (zstdAttributesByUrlKey.zstdDictFailStartTime == -1 || System.currentTimeMillis() - zstdAttributesByUrlKey.zstdDictFailStartTime > AwcnConfig.getZstdDictFailIntervalTime()) {
            zstdAttributesByUrlKey.zstdDictFailStartTime = System.currentTimeMillis();
            zstdAttributesByUrlKey.zstdDictFailCount = 1L;
            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] updateZstdDictFail ! zstdDictFailTime > " + AwcnConfig.getZstdDictFailIntervalTime(), str2, "urlKey", str);
        }
    }

    public static synchronized boolean isCanUpdate(String str, String str2) {
        HashMap<String, ZstdAttributes> map;
        ZstdAttributes zstdAttributesByUrlKey = getZstdAttributesByUrlKey(str, str2);
        boolean z = false;
        if (zstdAttributesByUrlKey != null && (map = zstdAttributesMap) != null && !map.isEmpty()) {
            if (System.currentTimeMillis() - zstdAttributesByUrlKey.getTime() < AwcnConfig.getZstdDictProtectUpdateTime()) {
                ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] isCanUpdate, not can update! this file is protection period! ", str2, "urlKey", str, "protectUpdateTime", Long.valueOf(AwcnConfig.getZstdDictProtectUpdateTime()));
                return false;
            }
            String dictKey = zstdAttributesByUrlKey.getDictKey();
            if (dictKey != null && !dictKey.isEmpty()) {
                Iterator<Map.Entry<String, ZstdAttributes>> it = zstdAttributesMap.entrySet().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z = true;
                        break;
                    }
                    Map.Entry<String, ZstdAttributes> next = it.next();
                    ZstdAttributes value = next.getValue();
                    String key = next.getKey();
                    if (value != null && !str.equalsIgnoreCase(key) && dictKey.equalsIgnoreCase(value.getDictKey()) && !value.isCanUpdate()) {
                        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] isCanUpdate, not update! have key=" + key + " isCanUpdate false! ", str2, "urlKey", str, "dictKey", dictKey);
                        break;
                    }
                }
                return z;
            }
            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] isCanUpdate, dictKey is null , ", str2, "urlKey", str);
            return true;
        }
        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] isCanUpdate, curZstdAttributes  or zstdAttributesMap is null , ", str2, "urlKey", str);
        return true;
    }

    public static synchronized boolean isAbandon(String str, String str2, String str3) {
        boolean z = true;
        if (str2 != null) {
            if (!str2.isEmpty()) {
                HashMap<String, ZstdAttributes> map = zstdAttributesMap;
                if (map != null && !map.isEmpty()) {
                    Iterator<Map.Entry<String, ZstdAttributes>> it = zstdAttributesMap.entrySet().iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                        Map.Entry<String, ZstdAttributes> next = it.next();
                        ZstdAttributes value = next.getValue();
                        String key = next.getKey();
                        if (value != null && !str.equalsIgnoreCase(key) && str2.equalsIgnoreCase(value.getDictKey()) && value.isAbandon()) {
                            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] isAbandon, abandon! have key=" + key + " abandon true! ", str3, "urlKey", str, "dictKey", str2);
                            break;
                        }
                    }
                    return z;
                }
                ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] isAbandon, curZstdAttributes  or zstdAttributesMap is null , ", str3, "urlKey", str);
                return false;
            }
        }
        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] isAbandon, dictKey is null , ", str3, "urlKey", str);
        return false;
    }

    public static synchronized String getDictKeyByZstdAttributes(String str, ZstdAttributes zstdAttributes, String str2) {
        if (zstdAttributes == null) {
            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getDictKeyByZstdAttributes zstdAttributes null!", str2, new Object[0]);
            return null;
        }
        removeExpired(str, str2);
        if (!zstdAttributes.isExpired(str, str2) && !zstdAttributes.isFileExpired()) {
            String dictKey = zstdAttributes.getDictKey();
            if (dictKey != null && !dictKey.isEmpty()) {
                return dictKey;
            }
            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getDictKeyByZstdAttributes dictKey null!", str2, new Object[0]);
            return null;
        }
        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getDictKeyByZstdAttributes zstdAttributes isExpired!", str2, "isFileExpired", Boolean.valueOf(zstdAttributes.isFileExpired()));
        return null;
    }

    public static synchronized byte[] getDictByUrlKey(String str, String str2, String str3) {
        if (str2 == null) {
            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getDictByUrlKey dictKey null!", str3, new Object[0]);
            return null;
        }
        if (zstdDcitLruCache == null) {
            zstdDcitLruCache = new LruCache<>();
        }
        byte[] bArr = zstdDcitLruCache.get(str2);
        if (bArr == null) {
            File file = FileHelper.getFile(str3, "awcn_zstd_dict_dir/", str2, "[zstd-d]");
            if (file != null && file.exists()) {
                ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getDictByUrlKey file=" + file.getName(), str3, new Object[0]);
                LaunchLoadZstdObject launchLoadZstdObject = new LaunchLoadZstdObject("load_dict");
                byte[] fileToByteArray = FileHelper.readFileToByteArray(launchLoadZstdObject, str3, file, "[zstd-d]");
                launchLoadZstdObject.dictFile = str;
                AppMonitor.getInstance().commitStat(launchLoadZstdObject);
                bArr = fileToByteArray;
            }
            if (bArr == null) {
                removeZstdAttributes(str3, str);
                removeDictLruCache(str3, str2);
                FileHelper.updateConfigFile(str3);
                ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getDictByUrlKey file null", str3, new Object[0]);
            }
        }
        return bArr;
    }

    public static class LruCache<K, V> extends LinkedHashMap<K, V> {
        public long dictSumLen;

        public LruCache() {
            super(AwcnConfig.getZstdDictMaxCount(), 0.75f, true);
            this.dictSumLen = 0L;
        }

        public ZstdDictOverMaxLenType getOverMaxLenType(long j, String str) {
            if (j > 0) {
                if (j > AwcnConfig.getZstdPerDictMaxLength()) {
                    ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getOverMaxLenType, dictLen=" + j + " > " + AwcnConfig.getZstdPerDictMaxLength(), str, new Object[0]);
                    return ZstdDictOverMaxLenType.OVER_MAX_PRE_LEN;
                }
                long j2 = this.dictSumLen + j;
                if (j2 > AwcnConfig.getZstdDictMaxLength()) {
                    ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getOverMaxLenType, sumLen=" + j2 + " > " + AwcnConfig.getZstdDictMaxLength(), str, new Object[0]);
                    return ZstdDictOverMaxLenType.OVER_MAX_SUM_LEN;
                }
                this.dictSumLen += j;
            }
            return ZstdDictOverMaxLenType.NO_OVER_MAX_LEN;
        }

        @Override // java.util.LinkedHashMap
        public boolean removeEldestEntry(Map.Entry<K, V> entry) {
            return size() > AwcnConfig.getZstdDictMaxCount();
        }
    }

    public static synchronized void storage(String str, String str2, String str3, ZstdAttributes zstdAttributes, byte[] bArr, File file, String str4, ZstdLinkStatistic zstdLinkStatistic) {
        if (str3 != null) {
            try {
                if (!str3.isEmpty() && bArr != null && str != null) {
                    if (zstdDcitLruCache == null) {
                        zstdDcitLruCache = new LruCache<>();
                    }
                    if (zstdAttributesMap == null) {
                        HashMap<String, ZstdAttributes> map = (HashMap) FileHelper.loadFile(str4, FileHelper.getFile(str4, "awcn_zstd_config_dir/", "zstd_config", "[zstd-d]"), "[zstd-d]");
                        zstdAttributesMap = map;
                        if (map == null) {
                            zstdAttributesMap = new HashMap<>();
                        }
                    }
                    ZstdDictOverMaxLenType overMaxLenType = zstdDcitLruCache.getOverMaxLenType(bArr.length, str4);
                    if (overMaxLenType == ZstdDictOverMaxLenType.OVER_MAX_PRE_LEN) {
                        zstdLinkStatistic.overMaxLenType = 1;
                        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] storageDcit getOverMaxLenType=1! dict length =" + bArr.length, str4, new Object[0]);
                    } else if (overMaxLenType == ZstdDictOverMaxLenType.OVER_MAX_SUM_LEN) {
                        zstdLinkStatistic.overMaxLenType = 2;
                        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] storageDcit getOverMaxLenType=2! dict length =" + bArr.length, str4, new Object[0]);
                        if (forceRemove(str, str4)) {
                            zstdDcitLruCache.put(str3, bArr);
                            if (zstdAttributes == null) {
                                zstdAttributes = new ZstdAttributes(str2, str3, str);
                            }
                            zstdAttributesMap.put(str, zstdAttributes);
                            FileHelper.storageFileByFileName(str4, file, str3, str);
                        }
                    } else if (overMaxLenType == ZstdDictOverMaxLenType.NO_OVER_MAX_LEN) {
                        zstdLinkStatistic.overMaxLenType = 0;
                        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] storageDcit getOverMaxLenType=0! dict length =" + bArr.length, str4, new Object[0]);
                        zstdDcitLruCache.put(str3, bArr);
                        if (zstdAttributes == null) {
                            zstdAttributes = new ZstdAttributes(str2, str3, str);
                        }
                        zstdAttributesMap.put(str, zstdAttributes);
                        FileHelper.storageFileByFileName(str4, file, str3, str);
                    }
                }
            } finally {
            }
        }
    }

    public static synchronized void removeExpired(String str, String str2) {
        FileHelper.removeFile(str, str2, false);
    }

    public static synchronized boolean forceRemove(String str, String str2) {
        return FileHelper.removeFile(str, str2, true);
    }

    public static synchronized void removeZstdAttributes(String str, String str2) {
        if (str2 != null) {
            try {
                if (!str2.isEmpty()) {
                    HashMap<String, ZstdAttributes> map = zstdAttributesMap;
                    if (map != null && !map.isEmpty()) {
                        zstdAttributesMap.remove(str2);
                    }
                    ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] removeZstdAttributes! urlKey=" + str2, str, new Object[0]);
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] removeZstdAttributes null!", str, new Object[0]);
    }

    public static synchronized void removeDictLruCache(String str, String str2) {
        if (str2 != null) {
            try {
                if (!str2.isEmpty()) {
                    LruCache<String, byte[]> lruCache = zstdDcitLruCache;
                    if (lruCache != null && !lruCache.isEmpty()) {
                        byte[] bArr = zstdDcitLruCache.get(str2);
                        if (bArr != null && bArr.length > 0) {
                            zstdDcitLruCache.dictSumLen -= (long) bArr.length;
                        }
                        zstdDcitLruCache.remove(str2);
                    }
                    ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] removeDictLruCache! dictKey=" + str2, str, new Object[0]);
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] removeDictLruCache null!", str, new Object[0]);
    }

    public static synchronized List<String> getUrlKeyByDictKey(String str, String str2) {
        if (str != null) {
            if (!str.isEmpty()) {
                loadFile(str2);
                HashMap<String, ZstdAttributes> map = zstdAttributesMap;
                if (map != null && !map.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator<Map.Entry<String, ZstdAttributes>> it = zstdAttributesMap.entrySet().iterator();
                    while (it.hasNext()) {
                        String key = it.next().getKey();
                        ZstdAttributes zstdAttributes = zstdAttributesMap.get(key);
                        if (zstdAttributes != null && str.equalsIgnoreCase(zstdAttributes.getDictKey())) {
                            arrayList.add(key);
                        }
                    }
                    return arrayList;
                }
                ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getUrlKeyByDictKey zstdAttributesMap null! dictKey=" + str, str2, new Object[0]);
                return null;
            }
        }
        ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] getUrlKeyByDictKey dictKey null", str2, new Object[0]);
        return null;
    }

    public static DispatchZstdDictEvent getDispatchZstdDictEvent(String str, boolean z, String str2, String str3, String str4, String str5) {
        ZstdAttributes zstdAttributesByUrlKey;
        if (str4 != null && (zstdAttributesByUrlKey = getZstdAttributesByUrlKey(str, str5)) != null && !zstdAttributesByUrlKey.isCanUpdate()) {
            zstdAttributesByUrlKey.setAbandon(true);
            ALog.m356e("awcn.ZstdDictHelper", "[zstd-d] dict using, not can update, set dict abandon", str5, new Object[0]);
        }
        boolean zEqualsIgnoreCase = "zstd-d".equalsIgnoreCase(str2);
        if (str3 == null && str4 == null && !zEqualsIgnoreCase) {
            return null;
        }
        return new DispatchZstdDictEvent(z, str, str2, str3, str4);
    }
}
