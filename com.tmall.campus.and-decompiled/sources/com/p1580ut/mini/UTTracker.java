package com.p1580ut.mini;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import com.ali.user.mobile.utils.UTConstans;
import com.alibaba.analytics.core.ClientVariables;
import com.alibaba.analytics.core.config.UTTPKBiz;
import com.alibaba.analytics.core.config.UTTPKItem;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.core.model.UTMCLogFields;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.alibaba.analytics.utils.TaskExecutor;
import com.alibaba.fastjson.JSON;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.p1580ut.mini.UTConstants;
import com.p1580ut.mini.exposure.ExposureUtils;
import com.p1580ut.mini.exposure.TrackerFrameLayout;
import com.p1580ut.mini.module.plugin.UTPlugin;
import com.p1580ut.mini.module.plugin.UTPluginMgr;
import com.p1580ut.mini.module.trackerlistener.UTTrackerListenerMgr;
import com.p1580ut.mini.module.util.ReadonlyMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class UTTracker {
    public static final int PAGE_STATUS_CODE_302 = 1;
    private static final String TAG = "UTTracker";
    private static List<String> s_logfield_cache;
    private static Pattern s_p = Pattern.compile("(\\|\\||[\t\r\n]|\u0001|\u0000)+");
    private String mTrackerId = null;
    private Map<String, String> mGlobalArgsMap = new ConcurrentHashMap();
    private List<String> mGlobalArgsList = Collections.synchronizedList(new ArrayList());
    private String mAppkey = null;

    static {
        s_logfield_cache = null;
        s_logfield_cache = new ArrayList(34);
        for (LogField logField : LogField.values()) {
            s_logfield_cache.add(String.valueOf(logField).toLowerCase());
        }
    }

    public void setTrackId(String str) {
        this.mTrackerId = str;
    }

    public synchronized void setGlobalProperty(String str, String str2) {
        try {
            if (!StringUtils.isEmpty(str) && str2 != null) {
                this.mGlobalArgsMap.put(str, str2);
                if (!this.mGlobalArgsList.contains(str)) {
                    this.mGlobalArgsList.add(str);
                }
            } else {
                Logger.m1868e("setGlobalProperty", "key is null or key is empty or value is null,please check it!");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String getGlobalProperty(String str) {
        if (StringUtils.isEmpty(str)) {
            return null;
        }
        return this.mGlobalArgsMap.get(str);
    }

    public synchronized void removeGlobalProperty(String str) {
        if (!StringUtils.isEmpty(str)) {
            this.mGlobalArgsMap.remove(str);
            this.mGlobalArgsList.remove(str);
        }
    }

    public void send(Map<String, String> map) {
        ReadonlyMap readonlyMap;
        if (!UTAnalytics.getInstance().isInit()) {
            Logger.m1868e(TAG, "send", "Please initialize UT-Analytics first");
            return;
        }
        if (map == null) {
            Logger.m1868e(TAG, "send", "aLogMap is null");
            return;
        }
        try {
            final int iIntValue = Integer.valueOf(map.get(LogField.EVENTID.toString())).intValue();
            if (!map.containsKey(UTEvent.TAG_UTEVENT)) {
                UTTrackerListenerMgr.getInstance().sendEvent(map, iIntValue);
            } else {
                map.remove(UTEvent.TAG_UTEVENT);
            }
            UTTrackerListenerMgr.getInstance().send(this, map);
            final HashMap map2 = new HashMap(map);
            map2.remove(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT);
            ArrayList arrayList = new ArrayList(this.mGlobalArgsList);
            map2.putAll(this.mGlobalArgsMap);
            UTPagePropertiesHelper.updateEventProperties(iIntValue, map2);
            try {
                if (!ClientVariables.getInstance().isInitUTServer()) {
                    LogField logField = LogField.RECORD_TIMESTAMP;
                    if (!map2.containsKey(logField.toString())) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        map2.put(logField.toString(), "" + jCurrentTimeMillis);
                    }
                }
            } catch (Exception unused) {
            }
            if (!StringUtils.isEmpty(this.mTrackerId)) {
                map2.put("_track_id", this.mTrackerId);
            }
            if (ClientVariables.getInstance().isAliyunOSPlatform()) {
                map2.put(UTMCLogFields.ALIYUN_PLATFORM_FLAG.toString(), BQCCameraParam.VALUE_YES);
            }
            String timestamp = ClientVariables.getInstance().getTimestamp();
            if (!StringUtils.isEmpty(timestamp)) {
                map2.put("UTPVID_T", timestamp);
            }
            if (!map.containsKey(UTConstants.PrivateLogFields.FLAG_USE_ALL_MAP_FIELDS)) {
                dropAllIllegalKey(map2);
            } else {
                map2.remove(UTConstants.PrivateLogFields.FLAG_USE_ALL_MAP_FIELDS);
            }
            translateFieldsName(map2);
            fillReserve1Fields(map2);
            fillReservesFields(map2);
            if (iIntValue == 2101 || iIntValue == 2102) {
                map2.put("_priority", "4");
            }
            UTPvidHelper.processOtherPvid(iIntValue, map2);
            if (UTPluginMgr.getInstance().getUTPluginConfigMgr().isOpen()) {
                readonlyMap = new ReadonlyMap(map2);
                String str = map2.get(LogField.PAGE.toString());
                String str2 = map2.get(LogField.ARG1.toString());
                String str3 = map2.get(LogField.ARG2.toString());
                String str4 = map2.get(LogField.ARG3.toString());
                try {
                    Iterator openUTPluginMapIterator = UTPluginMgr.getInstance().getUTPluginConfigMgr().getOpenUTPluginMapIterator();
                    while (openUTPluginMapIterator.hasNext()) {
                        UTPlugin uTPlugin = (UTPlugin) ((Map.Entry) openUTPluginMapIterator.next()).getValue();
                        if (uTPlugin != null) {
                            try {
                                processPluginMap(uTPlugin, map2, str, iIntValue, str2, str3, str4, readonlyMap);
                            } catch (Throwable th) {
                                if (Logger.isDebug()) {
                                    Logger.m1867e(TAG, th, new Object[0]);
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    if (Logger.isDebug()) {
                        Logger.m1867e(TAG, th2, new Object[0]);
                    }
                }
            } else {
                readonlyMap = null;
            }
            if (UTPluginMgr.getInstance().getUTPluginConfigMgr().isAsyncOpen()) {
                final ReadonlyMap readonlyMap2 = readonlyMap == null ? new ReadonlyMap(map2) : readonlyMap;
                final String str5 = map2.get(LogField.PAGE.toString());
                final String str6 = map2.get(LogField.ARG1.toString());
                final String str7 = map2.get(LogField.ARG2.toString());
                final String str8 = map2.get(LogField.ARG3.toString());
                final ArrayList arrayList2 = new ArrayList(arrayList);
                TaskExecutor.getInstance().submit(new Runnable() { // from class: com.ut.mini.UTTracker.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            Iterator openAsyncUTPluginMapIterator = UTPluginMgr.getInstance().getUTPluginConfigMgr().getOpenAsyncUTPluginMapIterator();
                            while (openAsyncUTPluginMapIterator.hasNext()) {
                                UTPlugin uTPlugin2 = (UTPlugin) ((Map.Entry) openAsyncUTPluginMapIterator.next()).getValue();
                                if (uTPlugin2 != null) {
                                    try {
                                        UTTracker.processPluginMap(uTPlugin2, map2, str5, iIntValue, str6, str7, str8, readonlyMap2);
                                    } catch (Throwable th3) {
                                        if (Logger.isDebug()) {
                                            Logger.m1867e(UTTracker.TAG, th3, new Object[0]);
                                        }
                                    }
                                }
                            }
                        } catch (Throwable th4) {
                            if (Logger.isDebug()) {
                                Logger.m1867e(UTTracker.TAG, th4, new Object[0]);
                            }
                        }
                        UTTracker.this.sendLog(map2, iIntValue, arrayList2);
                    }
                });
                return;
            }
            sendLog(map2, iIntValue, arrayList);
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendLog(Map<String, String> map, int i, List<String> list) {
        String str;
        if (i == 2201) {
            try {
                str = map.get(LogField.PAGE.toString());
            } catch (Exception unused) {
                str = "";
            }
            if (RepeatExposurePageMgr.getInstance().isRepeatExposurePage(str)) {
                updateLogMap(map, list);
                RepeatExposureQueueMgr.getInstance().putExposureEvent(map);
                return;
            }
        }
        if (i == 2001) {
            UTPageHitHelper.encodeUtParam(map);
        }
        updateLogMap(map, list);
        UTAnalytics.getInstance().transferLog(map);
    }

    private void updateLogMap(Map<String, String> map, List<String> list) {
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        String str = "";
        String str2 = "";
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            String key = next.getKey();
            if (key != null && key.startsWith("__UT_TMP_ARGS_KEY__")) {
                String strSubstring = key.substring(19);
                String value = next.getValue();
                it.remove();
                if (!map.containsKey(strSubstring)) {
                    str2 = StringUtils.isEmpty(str2) ? strSubstring + "=" + value : str2 + SymbolExpUtil.SYMBOL_COMMA + strSubstring + "=" + value;
                }
            }
        }
        for (String str3 : list) {
            if (map.containsKey(str3)) {
                String strRemove = map.remove(str3);
                str = StringUtils.isEmpty(str) ? str3 + "=" + strRemove : str + SymbolExpUtil.SYMBOL_COMMA + str3 + "=" + strRemove;
            }
        }
        if (!StringUtils.isEmpty(str)) {
            map.put("__UT_GLOBAL_ARGS__", str);
        }
        if (StringUtils.isEmpty(str2)) {
            return;
        }
        map.put("__UT_TMP_ARGS__", str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void processPluginMap(UTPlugin uTPlugin, Map<String, String> map, String str, int i, String str2, String str3, String str4, Map<String, String> map2) {
        Map<String, String> mapOnEventDispatch;
        if (!UTPlugin.isEventIDInRange(uTPlugin.getAttentionEventIds(), i) || (mapOnEventDispatch = uTPlugin.onEventDispatch(str, i, str2, str3, str4, map2)) == null || mapOnEventDispatch.size() <= 0) {
            return;
        }
        Logger.m1865d(TAG, "UTPlugin", uTPlugin.getPluginName(), "PluginArgs", mapOnEventDispatch);
        String str5 = "";
        for (Map.Entry<String, String> entry : mapOnEventDispatch.entrySet()) {
            String key = entry.getKey();
            if (!s_logfield_cache.contains(String.valueOf(key).toLowerCase())) {
                if (UTPluginMgr.getInstance().getUTPluginConfigMgr().isWritableKey(uTPlugin, key)) {
                    map.put(key, entry.getValue());
                }
                if ("utparam-cnt".equals(key)) {
                    str5 = mapOnEventDispatch.get(key);
                }
            }
        }
        if (TextUtils.isEmpty(str5)) {
            return;
        }
        try {
            Map<String, Object> jsonToMap = parseJsonToMap(str5);
            if (jsonToMap != null && jsonToMap.size() >= 1) {
                Iterator<Map.Entry<String, Object>> it = jsonToMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (!UTPluginMgr.getInstance().getUTPluginConfigMgr().isWritableUtparamCnt(uTPlugin, it.next().getKey())) {
                        it.remove();
                    }
                }
                if (jsonToMap.size() < 1) {
                    return;
                }
                String str6 = map.get("utparam-cnt");
                if (TextUtils.isEmpty(str6)) {
                    map.put("utparam-cnt", JSON.toJSONString(jsonToMap));
                    return;
                }
                Map<String, Object> jsonToMap2 = parseJsonToMap(str6);
                if (jsonToMap2 != null && jsonToMap2.size() >= 1) {
                    jsonToMap2.putAll(jsonToMap);
                    map.put("utparam-cnt", JSON.toJSONString(jsonToMap2));
                    return;
                }
                map.put("utparam-cnt", JSON.toJSONString(jsonToMap));
            }
        } catch (Exception e) {
            if (Logger.isDebug()) {
                Logger.m1867e(TAG, e, new Object[0]);
            }
        }
    }

    private static Map<String, Object> parseJsonToMap(String str) {
        try {
            return (Map) JSON.parseObject(str, Map.class);
        } catch (Exception unused) {
            return null;
        }
    }

    private static void dropAllIllegalKey(Map<String, String> map) {
        if (map != null) {
            map.remove(LogField.IMEI.toString());
            map.remove(LogField.IMSI.toString());
            map.remove(LogField.CARRIER.toString());
            map.remove(LogField.ACCESS.toString());
            map.remove(LogField.ACCESS_SUBTYPE.toString());
            map.remove(LogField.CHANNEL.toString());
            map.remove(LogField.LL_USERNICK.toString());
            map.remove(LogField.USERNICK.toString());
            map.remove(LogField.LL_USERID.toString());
            map.remove(LogField.USERID.toString());
            map.remove(LogField.SDKVERSION.toString());
            map.remove(LogField.START_SESSION_TIMESTAMP.toString());
            map.remove(LogField.UTDID.toString());
            map.remove(LogField.SDKTYPE.toString());
            map.remove(LogField.RESERVE2.toString());
            map.remove(LogField.RESERVE3.toString());
            map.remove(LogField.RESERVE4.toString());
            map.remove(LogField.RESERVE5.toString());
            map.remove(LogField.RESERVES.toString());
        }
    }

    private static void translateFieldsName(Map<String, String> map) {
        if (map != null) {
            if (map.containsKey("_field_os")) {
                String str = map.get("_field_os");
                map.remove("_field_os");
                map.put(LogField.OS.toString(), str);
            }
            if (map.containsKey("_field_os_version")) {
                String str2 = map.get("_field_os_version");
                map.remove("_field_os_version");
                map.put(LogField.OSVERSION.toString(), str2);
            }
        }
    }

    private void fillReserve1Fields(Map<String, String> map) {
        map.put(LogField.SDKTYPE.toString(), "mini");
        if (!TextUtils.isEmpty(this.mAppkey)) {
            map.put(LogField.APPKEY.toString(), this.mAppkey);
        } else {
            map.put(LogField.APPKEY.toString(), ClientVariables.getInstance().getAppKey());
        }
    }

    private static void fillReservesFields(Map<String, String> map) {
        HashMap map2 = new HashMap();
        if (map.containsKey("_track_id")) {
            String str = map.get("_track_id");
            map.remove("_track_id");
            if (!StringUtils.isEmpty(str)) {
                map2.put("_tkid", str);
            }
        }
        if (map2.size() > 0) {
            map.put(LogField.RESERVES.toString(), StringUtils.convertMapToString(map2));
        }
        LogField logField = LogField.PAGE;
        if (map.containsKey(logField.toString())) {
            return;
        }
        map.put(logField.toString(), "UT");
    }

    public void pageAppear(Object obj) {
        pageAppear(obj, null, false);
    }

    public void pageAppear(Object obj, String str) {
        pageAppear(obj, str, false);
    }

    public void pageAppearDonotSkip(Object obj) {
        pageAppear(obj, null, true);
    }

    public void pageAppearDonotSkip(Object obj, String str) {
        pageAppear(obj, str, true);
    }

    public void pageAppear(Object obj, String str, boolean z) {
        UTPageHitHelper.getInstance().pageAppear(obj, str, z);
    }

    public void pageDisAppear(Object obj) {
        UTPageHitHelper.getInstance().pageDisAppear(obj, this);
    }

    public void updateNextPageProperties(Map<String, String> map) {
        UTTrackerListenerMgr.getInstance().updateNextPageProperties(this, map);
        UTPageHitHelper.getInstance().updateNextPageProperties(map);
    }

    public void updateNextPageTmpProperties(Map<String, String> map) {
        removeIllegalTmpProperties(map);
        UTPageHitHelper.getInstance().updateNextPageTmpProperties(map);
    }

    public void updateNextPageUtparam(String str) {
        UTTrackerListenerMgr.getInstance().updateNextPageUtparam(str);
        UTPageHitHelper.getInstance().updateNextPageUtparam(str);
    }

    public void updateNextPageUtparamCnt(String str) {
        UTPageHitHelper.getInstance().updateNextPageUtparamCnt(str);
    }

    public void setPageStatusCode(Object obj, int i) {
        UTPageHitHelper.getInstance().setPageStatusCode(obj, i);
    }

    public void updatePageName(Object obj, String str) {
        UTTrackerListenerMgr.getInstance().updatePageName(this, obj, str);
        UTPageHitHelper.getInstance().updatePageName(obj, str);
    }

    public void updatePageProperties(Object obj, Map<String, String> map) {
        Logger.m1865d(TAG, "updatePageProperties", map);
        UTTrackerListenerMgr.getInstance().updatePageProperties(this, obj, map);
        UTPageHitHelper.getInstance().updatePageProperties(obj, map);
        UTTrackerListenerMgr.getInstance().updatePagePropertiesEnd(this, obj);
    }

    public void updatePageTmpProperties(Object obj, Map<String, String> map) {
        Logger.m1865d(TAG, "updatePageTmpProperties", map);
        removeIllegalTmpProperties(map);
        UTPageHitHelper.getInstance().updatePageTmpProperties(obj, map);
    }

    public Map<String, String> getPageProperties(Object obj) {
        return UTPageHitHelper.getInstance().getPageProperties(obj);
    }

    public void updatePageUtparam(Object obj, String str) {
        UTTrackerListenerMgr.getInstance().updatePageUtparam(obj, str);
        UTPageHitHelper.getInstance().updatePageUtparam(obj, str);
    }

    public void updatePageStatus(Object obj, UTPageStatus uTPageStatus) {
        UTTrackerListenerMgr.getInstance().updatePageStatus(obj);
        UTPageHitHelper.getInstance().updatePageStatus(obj, uTPageStatus);
    }

    public void skipPageBack(Activity activity) {
        UTPageHitHelper.getInstance().skipBack(activity);
    }

    public void skipNextPageBack() {
        UTPageHitHelper.getInstance().skipNextPageBack();
    }

    @Deprecated
    public void skipPageBackForever(Activity activity, boolean z) {
        UTPageHitHelper.getInstance().skipBackForever(activity, z);
    }

    public String getPageSpmUrl(Activity activity) {
        return UTPageHitHelper.getInstance().getPageSpmUrl(activity);
    }

    public String getPageSpmPre(Activity activity) {
        return UTPageHitHelper.getInstance().getPageSpmPre(activity);
    }

    public Map<String, String> getPageAllProperties(Activity activity) {
        return UTPageHitHelper.getInstance().getPageAllProperties(activity);
    }

    public String getPageScmPre(Activity activity) {
        return UTPageHitHelper.getInstance().getPageScmPre(activity);
    }

    public void updatePageUrl(Object obj, Uri uri) {
        UTTrackerListenerMgr.getInstance().updatePageUrl(obj, uri);
        UTPageHitHelper.getInstance().updatePageUrl(obj, uri);
    }

    public void addTPKItem(UTTPKItem uTTPKItem) {
        UTTPKBiz.getInstance().addTPKItem(uTTPKItem);
    }

    public void addTPKCache(String str, String str2) {
        UTTPKBiz.getInstance().addTPKCache(str, str2);
    }

    public void skipPage(Object obj) {
        UTTrackerListenerMgr.getInstance().skipPage(obj);
        UTPageHitHelper.getInstance().skipPage(obj);
    }

    public void setAppKey(String str) {
        this.mAppkey = str;
    }

    public void setH5Url(String str) {
        if (str != null) {
            UTVariables.getInstance().setH5Url(str);
        }
    }

    public void setPageSessionPropertiesRule(Activity activity, ArrayList<Integer> arrayList, ArrayList<String> arrayList2) {
        UTPagePropertiesHelper.setPageSessionPropertiesRule(activity, arrayList, arrayList2);
    }

    public void setExposureTag(View view, String str, String str2, Map<String, String> map) {
        ExposureUtils.setExposure(view, str, str2, map);
    }

    public void setExposureSpmAB(View view, String str, String str2) {
        ExposureUtils.setExposureSpmAB(view, str, str2);
    }

    public void setExposureSpmCD(View view, String str, String str2) {
        ExposureUtils.setExposureSpmCD(view, str, str2);
    }

    public void refreshExposureData() {
        TrackerFrameLayout.refreshExposureData();
    }

    public void refreshExposureData(String str) {
        TrackerFrameLayout.refreshExposureData(str);
    }

    public void refreshExposureDataByViewId(String str, String str2) {
        TrackerFrameLayout.refreshExposureDataByViewId(str, str2);
    }

    public void commitExposureData() {
        TrackerFrameLayout.commitExposureData();
    }

    public void setCommitImmediatelyExposureBlock(String str) {
        TrackerFrameLayout.setCommitImmediatelyExposureBlock(str);
    }

    private void removeIllegalTmpProperties(Map<String, String> map) {
        if (map != null) {
            map.remove(UTConstans.Args.UT_SPM);
            map.remove("spm-cnt");
            map.remove("spm-url");
            map.remove("spm-pre");
            map.remove("utparam-cnt");
            map.remove("utparam-url");
            map.remove("utparam-pre");
        }
    }
}
