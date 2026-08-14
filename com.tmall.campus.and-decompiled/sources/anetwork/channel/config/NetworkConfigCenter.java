package anetwork.channel.config;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Pair;
import anet.channel.AwcnConfig;
import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.statist.RequestStatistic;
import anet.channel.strategy.utils.Utils;
import anet.channel.thread.ThreadPoolExecutorFactory;
import anet.channel.util.ABSwitchUtils;
import anet.channel.util.ALog;
import anet.channel.util.HttpUrl;
import anetwork.channel.cache.CacheConfig;
import anetwork.channel.cache.CacheManager;
import anetwork.channel.http.NetworkSdkSetting;
import com.alipay.sdk.p048m.p069k.C3719b;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class NetworkConfigCenter {
    public static volatile IRemoteConfig iRemoteConfig = null;
    public static volatile boolean isHttpCacheEnable = true;
    public static volatile boolean isHttpSessionEnable = true;
    public static volatile boolean isRemoteNetworkServiceEnable = true;
    public static volatile boolean isSSLEnabled = true;
    public static volatile boolean isSpdyEnabled = true;
    public static volatile int serviceBindWaitTime = 5;
    public static volatile List<CacheConfig> httpCacheConfigs = new CopyOnWriteArrayList();
    public static volatile boolean isAllowHttpIpRetry = false;
    public static volatile long cacheFlag = 0;
    public static volatile boolean isBgRequestForbidden = false;
    public static volatile ConcurrentHashMap<String, List<String>> urlWhiteListMap = null;
    public static volatile CopyOnWriteArrayList<String> bizWhiteList = null;
    public static final List<String> ALLOW_ALL_PATH = new ArrayList();
    public static volatile int requestStatisticSampleRate = 10000;
    public static volatile boolean isResponseBufferEnable = true;
    public static volatile boolean isGetSessionAsyncEnable = false;
    public static volatile int bgForbidRequestThreshold = 60000;
    public static volatile CopyOnWriteArrayList<String> monitorRequestList = null;
    public static volatile CopyOnWriteArrayList<String> monitorRequestBizList = null;
    public static volatile ConcurrentHashMap<String, List<String>> degradeListMap = null;
    public static volatile ConcurrentHashMap<String, List<String>> allowFastDegradeUrlList = null;
    public static volatile boolean isFastDegradeEnable = true;
    public static volatile boolean isRequestDelayRetryForNoNetwork = true;
    public static volatile boolean isBindServiceOptimize = false;
    public static volatile boolean isChannelLocalInstanceEnable = false;
    public static volatile boolean isWidgetLocalInstanceEnable = false;
    public static volatile boolean isAllowSpdyWhenBindServiceFailed = true;
    public static volatile boolean isLongRequestMonitorEnable = true;
    public static volatile boolean isAllowAddABHeaderInMtop = false;
    public static volatile long multiPathTriggerTime = 1500;
    public static volatile CopyOnWriteArrayList<String> multiPathWhiteBiz = null;
    public static volatile ConcurrentHashMap<String, List<String>> multiPathWhiteURL = null;
    public static volatile CopyOnWriteArrayList<Pair<String, String>> multiPathWhiteBizAb = null;
    public static volatile ConcurrentHashMap<String, List<Pair<String, String>>> multiPathWhiteURLAb = null;
    public static volatile CopyOnWriteArrayList<String> multiPathABConfig = null;
    public static volatile boolean isMultiPathOpened = true;
    public static volatile boolean isMultiPathABEnable = false;
    public static volatile boolean isBodyTimeoutCheckerABEnable = false;
    public static volatile int sessionConnectWaitTime = 3000;
    public static volatile int httpSessionConnectWaitTime = 1000;
    public static volatile boolean sessionFastTimeoutEnable = false;
    public static volatile long networkChangeThresholdTime = 30000;
    public static volatile boolean isMPQuicOpened = true;
    public static volatile boolean isNetworkDiagnosisOpened = true;
    public static volatile boolean isCookieDisable = false;
    public static volatile CopyOnWriteArrayList<String> falcoIdWhiteList = null;
    public static volatile boolean falcoIdEnable = true;
    public static volatile boolean isNetworkAnalysisMonitor = true;
    public static volatile boolean isInitConfigAsync = false;

    public static void init() {
        isInitConfigAsync = AwcnConfig.isLaunchOptV1Opened();
        if (isInitConfigAsync) {
            ThreadPoolExecutorFactory.submitScheduledTask(new Runnable() { // from class: anetwork.channel.config.NetworkConfigCenter.1
                @Override // java.lang.Runnable
                public void run() {
                    NetworkConfigCenter.doInitTask();
                }
            });
        } else {
            doInitTask();
        }
    }

    public static void doInitTask() {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext());
        cacheFlag = defaultSharedPreferences.getLong("Cache.Flag", 0L);
        isChannelLocalInstanceEnable = defaultSharedPreferences.getBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", false);
        isWidgetLocalInstanceEnable = defaultSharedPreferences.getBoolean("WIDGET_LOCAL_INSTANCE_ENABLE", false);
        isAllowSpdyWhenBindServiceFailed = defaultSharedPreferences.getBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", true);
        isAllowAddABHeaderInMtop = defaultSharedPreferences.getBoolean("ALLOW_ADD_AB_HEADER_IN_MTOP", true);
        isMultiPathOpened = defaultSharedPreferences.getBoolean("MULTI_PATH_ENABLE", true);
        isNetworkDiagnosisOpened = defaultSharedPreferences.getBoolean("NETWORK_DIAGNOSIS_ENABLE", true);
        setMultiPathWhiteBiz(defaultSharedPreferences.getString("MULTI_PATH_WHITE_BIZ", ""));
        setMultiPathWhiteURL(defaultSharedPreferences.getString("MULTI_PATH_WHITE_URL", ""));
        setMultiPathAbWhiteList(defaultSharedPreferences.getString("MULTI_PATH_WHITE_AB", ""));
        multiPathTriggerTime = defaultSharedPreferences.getLong("MULTI_PATH_TRIGGER_TIME", 1500L);
        networkChangeThresholdTime = defaultSharedPreferences.getLong("NETWORK_CHANGE_THRESHOLD_TIME", 30000L);
        isNetworkAnalysisMonitor = defaultSharedPreferences.getBoolean("NETWORK_ANALYSIS_MONITOR", true);
        falcoIdEnable = defaultSharedPreferences.getBoolean("network_falco_id_enable", true);
        setFalcoIdWhiteList(defaultSharedPreferences.getString("network_falco_id_white_list", ""));
        sessionConnectWaitTime = defaultSharedPreferences.getInt("network_session_wait_time", 3000);
        httpSessionConnectWaitTime = defaultSharedPreferences.getInt("network_http_session_wait_time", 1000);
        setHttpCacheConfigs(defaultSharedPreferences.getString("network_http_cache_config", ""));
        isMPQuicOpened = defaultSharedPreferences.getBoolean("NETWORK_MP_QUIC_ENABLE", true);
        AwcnConfig.setMPQuicUserSwitch(isMPQuicOpened);
    }

    public static boolean isSSLEnabled() {
        return isSSLEnabled;
    }

    public static void setSpdyEnabled(boolean z) {
        ALog.m357i("anet.NetworkConfigCenter", "[setSpdyEnabled]", null, "enable", Boolean.valueOf(z));
        isSpdyEnabled = z;
    }

    public static boolean isSpdyEnabled() {
        return isSpdyEnabled;
    }

    public static int getServiceBindWaitTime() {
        return serviceBindWaitTime;
    }

    public static void setRemoteNetworkServiceEnable(boolean z) {
        isRemoteNetworkServiceEnable = z;
    }

    public static boolean isRemoteNetworkServiceEnable() {
        return isRemoteNetworkServiceEnable;
    }

    public static void setRemoteConfig(IRemoteConfig iRemoteConfig2) {
        if (iRemoteConfig != null) {
            iRemoteConfig.unRegister();
        }
        if (iRemoteConfig2 != null) {
            iRemoteConfig2.register();
        }
        iRemoteConfig = iRemoteConfig2;
    }

    public static boolean isHttpSessionEnable() {
        return isHttpSessionEnable;
    }

    public static boolean isAllowHttpIpRetry() {
        return isHttpSessionEnable && isAllowHttpIpRetry;
    }

    public static boolean isHttpCacheEnable() {
        return isHttpCacheEnable;
    }

    public static void setHttpCacheEnable(boolean z) {
        isHttpCacheEnable = z;
    }

    public static void setCacheFlag(long j) {
        if (j != cacheFlag) {
            ALog.m357i("anet.NetworkConfigCenter", "set cache flag", null, "old", Long.valueOf(cacheFlag), AtomString.ATOM_new, Long.valueOf(j));
            cacheFlag = j;
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
            editorEdit.putLong("Cache.Flag", cacheFlag);
            editorEdit.apply();
            CacheManager.clearAllCache();
        }
    }

    public static CopyOnWriteArrayList<String> setArrayList(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                if (!TextUtils.isEmpty(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            return copyOnWriteArrayList;
        } catch (Exception e) {
            ALog.m355e("anet.NetworkConfigCenter", "[seArraytList] error", null, e, new Object[0]);
            return null;
        }
    }

    public static CopyOnWriteArrayList<String> setArrayListCheckIp(JSONArray jSONArray) {
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                String string = jSONArray.getString(i);
                if (Utils.checkHostValidAndNotIp(string)) {
                    copyOnWriteArrayList.add(string);
                }
            }
            return copyOnWriteArrayList;
        } catch (Exception e) {
            ALog.m355e("anet.NetworkConfigCenter", "[setArrayListCheckIp] error", null, e, new Object[0]);
            return null;
        }
    }

    public static ConcurrentHashMap<String, List<String>> setArrayListAllMatch(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, List<String>> concurrentHashMap = new ConcurrentHashMap<>();
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object obj = jSONObject.get(next);
                try {
                    if (AtomString.ATOM__star_.equals(obj)) {
                        concurrentHashMap.put(next, ALLOW_ALL_PATH);
                    } else if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        int length = jSONArray.length();
                        ArrayList arrayList = new ArrayList(length);
                        for (int i = 0; i < length; i++) {
                            Object obj2 = jSONArray.get(i);
                            if (obj2 instanceof String) {
                                arrayList.add((String) obj2);
                            }
                        }
                        if (!arrayList.isEmpty()) {
                            concurrentHashMap.put(next, arrayList);
                        }
                    }
                } catch (JSONException unused) {
                }
            }
        } catch (JSONException e) {
            ALog.m355e("anet.NetworkConfigCenter", "setArrayListAllMatch failed", null, e, new Object[0]);
        }
        return concurrentHashMap;
    }

    public static boolean isHostInArrayList(String str, List<String> list) {
        if (list == null) {
            return false;
        }
        return list.contains(str);
    }

    public static boolean isHostInArrayListAllMatch(String str, List<String> list) {
        if (list == null) {
            return false;
        }
        return list == ALLOW_ALL_PATH || list.contains(str);
    }

    public static void updateWhiteListMap(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        }
        urlWhiteListMap = setArrayListAllMatch(str);
    }

    public static void updateBizWhiteList(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.NetworkConfigCenter", "updateRequestWhiteList", null, "White List", str);
        }
        bizWhiteList = setArrayList(str);
    }

    public static boolean isUrlInWhiteList(HttpUrl httpUrl) {
        if (httpUrl == null) {
            return false;
        }
        return isHostInArrayListAllMatch(httpUrl.path(), urlWhiteListMap.get(httpUrl.host()));
    }

    public static boolean isBizInWhiteList(String str) {
        return isHostInArrayList(str, bizWhiteList);
    }

    public static int getRequestStatisticSampleRate() {
        return requestStatisticSampleRate;
    }

    public static void setRequestStatisticSampleRate(int i) {
        requestStatisticSampleRate = i;
    }

    public static boolean isBgRequestForbidden() {
        return isBgRequestForbidden;
    }

    public static void setBgRequestForbidden(boolean z) {
        isBgRequestForbidden = z;
    }

    public static boolean isResponseBufferEnable() {
        return isResponseBufferEnable;
    }

    public static void setResponseBufferEnable(boolean z) {
        isResponseBufferEnable = z;
    }

    public static boolean isGetSessionAsyncEnable() {
        return isGetSessionAsyncEnable;
    }

    public static void setGetSessionAsyncEnable(boolean z) {
        isGetSessionAsyncEnable = z;
    }

    public static int getBgForbidRequestThreshold() {
        return bgForbidRequestThreshold;
    }

    public static void setBgForbidRequestThreshold(int i) {
        bgForbidRequestThreshold = i;
    }

    public static void setMonitorRequestList(String str) {
        if (TextUtils.isEmpty(str)) {
            monitorRequestList = null;
        }
        try {
            monitorRequestList = setArrayListCheckIp(new JSONObject(str).getJSONArray("host"));
        } catch (JSONException e) {
            ALog.m355e("anet.NetworkConfigCenter", "setMonitorRequestList failed", null, e, new Object[0]);
        }
    }

    public static boolean isRequestInMonitorList(RequestStatistic requestStatistic) {
        if (requestStatistic == null) {
            return false;
        }
        return isHostInArrayList(requestStatistic.host, monitorRequestList);
    }

    public static void setDegradeRequestList(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.NetworkConfigCenter", "setDegradeRequestList", null, "Degrade List", str);
        }
        degradeListMap = setArrayListAllMatch(str);
    }

    public static boolean isUrlInDegradeList(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        if (httpUrl == null || (concurrentHashMap = degradeListMap) == null) {
            return false;
        }
        return isHostInArrayListAllMatch(httpUrl.path(), concurrentHashMap.get(httpUrl.host()));
    }

    public static boolean isRequestDelayRetryForNoNetwork() {
        return isRequestDelayRetryForNoNetwork;
    }

    public static void setRequestDelayRetryForNoNetwork(boolean z) {
        isRequestDelayRetryForNoNetwork = z;
    }

    public static boolean isBindServiceOptimize() {
        return isBindServiceOptimize;
    }

    public static void setBindServiceOptimize(boolean z) {
        isBindServiceOptimize = z;
    }

    public static void setChannelLocalInstanceEnable(boolean z) {
        isChannelLocalInstanceEnable = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("CHANNEL_LOCAL_INSTANCE_ENABLE", isChannelLocalInstanceEnable);
        editorEdit.apply();
    }

    public static boolean isChannelLocalInstanceEnable() {
        return isChannelLocalInstanceEnable;
    }

    public static void setWidgetLocalInstanceEnable(boolean z) {
        isWidgetLocalInstanceEnable = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("WIDGET_LOCAL_INSTANCE_ENABLE", isWidgetLocalInstanceEnable);
        editorEdit.apply();
    }

    public static boolean isWidgetLocalInstanceEnable() {
        return isWidgetLocalInstanceEnable;
    }

    public static void setAllowSpdyWhenBindServiceFailed(boolean z) {
        isAllowSpdyWhenBindServiceFailed = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_SPDY_WHEN_BIND_SERVICE_FAILED", isAllowSpdyWhenBindServiceFailed);
        editorEdit.apply();
    }

    public static boolean isAllowSpdyWhenBindServiceFailed() {
        return isAllowSpdyWhenBindServiceFailed;
    }

    public static boolean isLongRequestMonitorEnable() {
        return isLongRequestMonitorEnable;
    }

    public static void setLongRequestMonitorEnable(boolean z) {
        isLongRequestMonitorEnable = z;
    }

    public static void setAllowAddABHeaderInMtop(boolean z) {
        isAllowAddABHeaderInMtop = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("ALLOW_ADD_AB_HEADER_IN_MTOP", isAllowAddABHeaderInMtop);
        editorEdit.apply();
    }

    public static void setMultiPathTriggerTime(long j) {
        multiPathTriggerTime = j;
    }

    public static long getMultiPathTriggerTime() {
        return multiPathTriggerTime;
    }

    public static void setNetworkChangeThresholdTime(long j) {
        networkChangeThresholdTime = j;
    }

    public static long getNetworkChangeThresholdTime() {
        return networkChangeThresholdTime;
    }

    public static boolean isMultiPathOpened() {
        return isMultiPathOpened;
    }

    public static boolean isMultiPathABEnable() {
        return isMultiPathABEnable || !(multiPathABConfig == null || multiPathABConfig.isEmpty());
    }

    public static void setMultiPathABEnable(boolean z) {
        isMultiPathABEnable = z;
    }

    public static void setBodyTimeoutCheckerABEnable(boolean z) {
        isBodyTimeoutCheckerABEnable = z;
    }

    public static boolean isBodyTimeoutCheckerABEnable() {
        return isBodyTimeoutCheckerABEnable;
    }

    public static void setMultiPathWhiteURL(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.NetworkConfigCenter", "setMultiPathWhiteURL", null, "White List", str);
        }
        multiPathWhiteURL = setArrayListAllMatch(str);
    }

    public static boolean isMultiPathBizInWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return isMultiPathBizInWhiteListDefault(str) || isMultiPathBizInWhiteListAB(str);
    }

    public static boolean isMultiPathBizInWhiteListDefault(String str) {
        if (isMultiPathABEnable) {
            return isHostInArrayList(str, multiPathWhiteBiz);
        }
        return false;
    }

    public static boolean isMultiPathBizInWhiteListAB(String str) {
        CopyOnWriteArrayList<Pair<String, String>> copyOnWriteArrayList = multiPathWhiteBizAb;
        if (copyOnWriteArrayList == null) {
            return false;
        }
        for (Pair<String, String> pair : copyOnWriteArrayList) {
            if (str.equalsIgnoreCase((String) pair.first)) {
                return multiPathABConfig != null && multiPathABConfig.contains(pair.second);
            }
        }
        return false;
    }

    public static boolean isMultiPathUrlInWhiteList(HttpUrl httpUrl) {
        if (httpUrl == null) {
            return false;
        }
        return isMultiPathUrlInWhiteListDefault(httpUrl) || isMultiPathUrlInWhiteListAb(httpUrl);
    }

    public static boolean isMultiPathUrlInWhiteListDefault(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        if (isMultiPathABEnable && (concurrentHashMap = multiPathWhiteURL) != null) {
            return isHostInArrayListAllMatch(httpUrl.path(), concurrentHashMap.get(httpUrl.host()));
        }
        return false;
    }

    public static boolean isMultiPathUrlInWhiteListAb(HttpUrl httpUrl) {
        List<Pair<String, String>> list;
        ConcurrentHashMap<String, List<Pair<String, String>>> concurrentHashMap = multiPathWhiteURLAb;
        if (concurrentHashMap == null || (list = concurrentHashMap.get(httpUrl.host())) == null) {
            return false;
        }
        for (Pair<String, String> pair : list) {
            if (httpUrl.path().startsWith((String) pair.first)) {
                return multiPathABConfig != null && multiPathABConfig.contains(pair.second);
            }
        }
        return false;
    }

    public static void setMultiPathWhiteBiz(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.NetworkConfigCenter", "setMultiPathWhiteBiz", null, "White List", str);
        }
        multiPathWhiteBiz = setArrayList(str);
    }

    public static void setMultiPathAbWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            multiPathWhiteBizAb = null;
            multiPathWhiteURLAb = null;
            multiPathABConfig = null;
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            ConcurrentHashMap<String, List<Pair<String, String>>> concurrentHashMap = new ConcurrentHashMap<>();
            CopyOnWriteArrayList<Pair<String, String>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            CopyOnWriteArrayList<String> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                String string = jSONObject.getString("ab");
                if (!TextUtils.isEmpty(string)) {
                    Boolean boolIsABGlobalFeatureOpened = ABSwitchUtils.isABGlobalFeatureOpened(GlobalAppRuntimeInfo.getContext(), "network_multi_path_" + string);
                    if (boolIsABGlobalFeatureOpened != null && boolIsABGlobalFeatureOpened.booleanValue()) {
                        copyOnWriteArrayList2.add(string);
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("url");
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                Object obj = jSONObjectOptJSONObject.get(next);
                                if (obj instanceof JSONArray) {
                                    JSONArray jSONArray2 = (JSONArray) obj;
                                    int length = jSONArray2.length();
                                    List<Pair<String, String>> arrayList = concurrentHashMap.get(next);
                                    if (arrayList == null) {
                                        arrayList = new ArrayList<>(length);
                                    }
                                    for (int i2 = 0; i2 < length; i2++) {
                                        arrayList.add(Pair.create(jSONArray2.getString(i2), string));
                                    }
                                    if (!arrayList.isEmpty()) {
                                        concurrentHashMap.put(next, arrayList);
                                    }
                                }
                            }
                        }
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(C3719b.f5131l);
                        if (jSONArrayOptJSONArray != null) {
                            for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                String string2 = jSONArrayOptJSONArray.getString(i3);
                                if (!string2.isEmpty()) {
                                    copyOnWriteArrayList.add(Pair.create(string2, string));
                                }
                            }
                        }
                    }
                }
            }
            multiPathWhiteBizAb = copyOnWriteArrayList;
            multiPathWhiteURLAb = concurrentHashMap;
            multiPathABConfig = copyOnWriteArrayList2;
        } catch (Exception e) {
            ALog.m355e("anet.NetworkConfigCenter", "parse failed", null, e, new Object[0]);
        }
    }

    public static void setMonitorRequestBizList(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.NetworkConfigCenter", "setMonitorRequestBizList", null, "White List", str);
        }
        monitorRequestBizList = setArrayList(str);
    }

    public static boolean isBizInMonitorRequestList(String str) {
        return isHostInArrayListAllMatch(str, monitorRequestBizList);
    }

    public static boolean isCookieDisable() {
        return isCookieDisable;
    }

    public static void setCookieDisable(boolean z) {
        isCookieDisable = z;
    }

    public static void setNetworkDiagnosisOpened(boolean z) {
        isNetworkDiagnosisOpened = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("NETWORK_DIAGNOSIS_ENABLE", isNetworkDiagnosisOpened);
        editorEdit.apply();
    }

    public static void setAllowFastDegradeUrlList(String str) {
        if (ALog.isPrintLog(2)) {
            ALog.m357i("anet.NetworkConfigCenter", "updateWhiteUrlList", null, "White List", str);
        }
        allowFastDegradeUrlList = setArrayListAllMatch(str);
    }

    public static boolean isAllowFastDegrade(HttpUrl httpUrl) {
        ConcurrentHashMap<String, List<String>> concurrentHashMap;
        if (isFastDegradeEnable && (concurrentHashMap = allowFastDegradeUrlList) != null && concurrentHashMap.size() > 0) {
            return isHostInArrayListAllMatch(httpUrl.path(), concurrentHashMap.get(httpUrl.host()));
        }
        return false;
    }

    public static boolean isMPQuicOpened() {
        return isMPQuicOpened;
    }

    public static void setFalcoIdWhiteList(String str) {
        falcoIdWhiteList = setArrayList(str);
    }

    public static boolean isFalcoIdWhiteList(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return isHostInArrayList(str, falcoIdWhiteList) || isHostInArrayList(AtomString.ATOM__star_, falcoIdWhiteList);
    }

    public static void setFalcoIdEnable(boolean z) {
        falcoIdEnable = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("network_falco_id_enable", falcoIdEnable);
        editorEdit.apply();
    }

    public static void setNetworkAnalysisMonitor(boolean z) {
        isNetworkAnalysisMonitor = z;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putBoolean("NETWORK_ANALYSIS_MONITOR", isNetworkAnalysisMonitor);
        editorEdit.apply();
    }

    public static boolean isNetworkAnalysisMonitor() {
        return isNetworkAnalysisMonitor;
    }

    public static boolean isFalcoIdEnable() {
        return falcoIdEnable;
    }

    public static void setSessionConnectWaitTime(int i) {
        sessionConnectWaitTime = i;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putInt("network_session_wait_time", sessionConnectWaitTime);
        editorEdit.apply();
    }

    public static int getSessionConnectWaitTime() {
        if (sessionFastTimeoutEnable) {
            return (int) (sessionConnectWaitTime * anet.channel.util.Utils.getNetworkTimeFactor());
        }
        return 3000;
    }

    public static void setHttpSessionConnectWaitTime(int i) {
        httpSessionConnectWaitTime = i;
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(NetworkSdkSetting.getContext()).edit();
        editorEdit.putInt("network_http_session_wait_time", httpSessionConnectWaitTime);
        editorEdit.apply();
    }

    public static int getHttpSessionConnectWaitTime() {
        return httpSessionConnectWaitTime;
    }

    public static void setSessionFastTimeoutEnable(boolean z) {
        sessionFastTimeoutEnable = z;
    }

    public static List<CacheConfig> getHttpCacheConfigs() {
        return httpCacheConfigs;
    }

    public static void setHttpCacheConfigs(String str) {
        if (TextUtils.isEmpty(str)) {
            httpCacheConfigs.clear();
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                copyOnWriteArrayList.add(CacheConfig.create(jSONArray.getJSONObject(i)));
            }
        } catch (Exception e) {
            ALog.m355e("anet.NetworkConfigCenter", "[setCacheConfigs]error.", null, e, new Object[0]);
        }
        httpCacheConfigs = copyOnWriteArrayList;
    }

    public static boolean isInitConfigAsync() {
        return isInitConfigAsync;
    }
}
