package com.p1580ut.mini;

import android.app.Activity;
import com.alibaba.analytics.utils.Logger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes8.dex */
class UTPagePropertiesHelper {
    private static final int CACHE_BUFFER = 10;
    private static final int CACHE_MAX = 20;
    private static final String TAG = "UTPagePropertiesHelper";
    private static Map<Long, PageRule> mPvidPageRuleMap = new ConcurrentHashMap();
    private static Map<Long, Map<String, String>> mPvidPropertiesByRuleMap = new ConcurrentHashMap();

    public static class PageRule {
        public ArrayList<Integer> eventIdList;
        public int pageHashCode = 0;
        public ArrayList<String> propertyKeyList;
    }

    public static synchronized void setPageSessionPropertiesRule(Activity activity, ArrayList<Integer> arrayList, ArrayList<String> arrayList2) {
        try {
            if (activity == null) {
                return;
            }
            try {
                long utPvid = UTPvidHelper.getUtPvid();
                PageRule pageRule = new PageRule();
                pageRule.pageHashCode = activity.hashCode();
                if (arrayList != null) {
                    pageRule.eventIdList = new ArrayList<>(arrayList);
                } else {
                    pageRule.eventIdList = null;
                }
                if (arrayList2 != null) {
                    pageRule.propertyKeyList = new ArrayList<>(arrayList2);
                } else {
                    pageRule.propertyKeyList = null;
                }
                mPvidPageRuleMap.put(Long.valueOf(utPvid), pageRule);
                updatePageProperties(UTPageHitHelper.getInstance().getPageAllProperties(activity));
                clear(utPvid);
            } catch (Exception e) {
                Logger.m1867e(TAG, e, new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void updatePageProperties(Object obj) {
        long utPvid;
        PageRule pageRule;
        String str;
        try {
            try {
                utPvid = UTPvidHelper.getUtPvid();
                pageRule = mPvidPageRuleMap.get(Long.valueOf(utPvid));
            } catch (Exception e) {
                Logger.m1867e(TAG, e, new Object[0]);
            }
            if (pageRule != null && pageRule.eventIdList != null && pageRule.propertyKeyList != null) {
                Activity activity = obj instanceof Activity ? (Activity) obj : null;
                if (activity != null && pageRule.pageHashCode == activity.hashCode()) {
                    Map<String, String> pageAllProperties = UTPageHitHelper.getInstance().getPageAllProperties(activity);
                    if (pageAllProperties == null) {
                        mPvidPropertiesByRuleMap.remove(Long.valueOf(utPvid));
                        return;
                    }
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    for (String str2 : pageRule.propertyKeyList) {
                        if (pageAllProperties.containsKey(str2) && (str = pageAllProperties.get(str2)) != null) {
                            concurrentHashMap.put(str2, str);
                        }
                    }
                    mPvidPropertiesByRuleMap.put(Long.valueOf(utPvid), concurrentHashMap);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public static synchronized void updateEventProperties(int i, Map<String, String> map) {
        long utPvid;
        PageRule pageRule;
        ArrayList<Integer> arrayList;
        try {
            utPvid = UTPvidHelper.getUtPvid();
            pageRule = mPvidPageRuleMap.get(Long.valueOf(utPvid));
        } catch (Exception e) {
            Logger.m1867e(TAG, e, new Object[0]);
        }
        if (pageRule != null && (arrayList = pageRule.eventIdList) != null && pageRule.propertyKeyList != null && arrayList.contains(Integer.valueOf(i))) {
            Map<String, String> map2 = mPvidPropertiesByRuleMap.get(Long.valueOf(utPvid));
            if (map2 == null) {
                return;
            }
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String key = entry.getKey();
                if (!map.containsKey(key)) {
                    map.put(key, entry.getValue());
                }
            }
        }
    }

    private static synchronized void clear(long j) {
        try {
            try {
                if (mPvidPageRuleMap.size() > 20) {
                    long j2 = j - 10;
                    Iterator<Map.Entry<Long, PageRule>> it = mPvidPageRuleMap.entrySet().iterator();
                    while (it.hasNext()) {
                        if (it.next().getKey().longValue() < j2) {
                            it.remove();
                        }
                    }
                }
                if (mPvidPropertiesByRuleMap.size() > 20) {
                    long j3 = j - 10;
                    Iterator<Map.Entry<Long, Map<String, String>>> it2 = mPvidPropertiesByRuleMap.entrySet().iterator();
                    while (it2.hasNext()) {
                        if (it2.next().getKey().longValue() < j3) {
                            it2.remove();
                        }
                    }
                }
            } catch (Exception e) {
                Logger.m1867e(TAG, e, new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
