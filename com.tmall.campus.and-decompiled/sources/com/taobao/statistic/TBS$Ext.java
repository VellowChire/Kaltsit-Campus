package com.taobao.statistic;

import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.MapUtils;
import com.alibaba.analytics.utils.StringUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTConstants;
import com.p1580ut.mini.UTHitBuilders;
import com.p1580ut.mini.UTTracker;
import java.util.HashMap;
import java.util.Properties;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public class TBS$Ext {
    public static HashMap<String, TBS$DelayEventObject> mDelayEventObject = new HashMap<>();
    public static Object lCommitEventLockObj = new Object();

    public static void commitEvent(String str, Properties properties) throws IllegalAccessException, InstantiationException {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(str);
        uTCustomHitBuilder.setProperties(MapUtils.convertPropertiesToMap(properties));
        UTTracker defaultTracker = UTAnalytics.getInstance().getDefaultTracker();
        if (defaultTracker != null) {
            defaultTracker.send(uTCustomHitBuilder.build());
        } else {
            Logger.m1873w("TBS", "please call UTAnalytics.getInstance().setAppApplicationInstance() before this method");
        }
    }

    public static void commitEventBegin(String str, Properties properties) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        synchronized (lCommitEventLockObj) {
            try {
                if (mDelayEventObject.size() > 2000) {
                    mDelayEventObject.clear();
                }
                if (mDelayEventObject.containsKey(str)) {
                    mDelayEventObject.remove(str);
                }
                TBS$DelayEventObject tBS$DelayEventObject = new TBS$DelayEventObject();
                tBS$DelayEventObject.setTimestamp(System.currentTimeMillis());
                tBS$DelayEventObject.setProperties(properties);
                tBS$DelayEventObject.setBegin();
                mDelayEventObject.put(str, tBS$DelayEventObject);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void commitEventEnd(String str, Properties properties) {
        if (StringUtils.isEmpty(str)) {
            return;
        }
        synchronized (lCommitEventLockObj) {
            try {
                if (mDelayEventObject.containsKey(str)) {
                    TBS$DelayEventObject tBS$DelayEventObject = mDelayEventObject.get(str);
                    mDelayEventObject.remove(str);
                    if (tBS$DelayEventObject != null && tBS$DelayEventObject.isBegin()) {
                        Properties properties2 = tBS$DelayEventObject.getProperties();
                        HashMap map = new HashMap();
                        if (properties2 != null) {
                            map.putAll(MapUtils.convertPropertiesToMap(properties2));
                        }
                        if (properties != null) {
                            map.putAll(MapUtils.convertPropertiesToMap(properties));
                        }
                        HashMap map2 = new HashMap();
                        map2.put(LogField.EVENTID.toString(), "19999");
                        map2.put(LogField.ARG1.toString(), str);
                        map2.put(LogField.ARG3.toString(), "" + (System.currentTimeMillis() - tBS$DelayEventObject.getTimestamp()));
                        map2.putAll(map);
                        map2.put(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT, BQCCameraParam.VALUE_YES);
                        UTAnalytics.getInstance().getDefaultTracker().send(map2);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void commitEvent(String str, int i) {
        commitEvent(str, i, null, null, null, null);
    }

    public static void commitEvent(String str, int i, Object obj) {
        commitEvent(str, i, obj, null, null, null);
    }

    public static void commitEvent(String str, int i, Object obj, Object obj2) {
        commitEvent(str, i, obj, obj2, null, null);
    }

    public static void commitEvent(String str, int i, Object obj, Object obj2, Object obj3) {
        commitEvent(str, i, obj, obj2, obj3, null);
    }

    public static String _convertStringAToKVSString(String... strArr) {
        if (strArr != null && strArr.length == 0) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (strArr != null && strArr.length > 0) {
            boolean z = false;
            for (int i = 0; i < strArr.length; i++) {
                if (!StringUtils.isEmpty(strArr[i])) {
                    if (z) {
                        stringBuffer.append(SymbolExpUtil.SYMBOL_COMMA);
                    }
                    stringBuffer.append(strArr[i]);
                    z = true;
                }
            }
        }
        return stringBuffer.toString();
    }

    public static void commitEvent(String str, int i, Object obj, Object obj2, Object obj3, String... strArr) {
        String str_convertStringAToKVSString = _convertStringAToKVSString(strArr);
        HashMap map = new HashMap();
        map.put(LogField.PAGE.toString(), str);
        map.put(LogField.EVENTID.toString(), "" + i);
        map.put(LogField.ARG1.toString(), StringUtils.convertObjectToString(obj));
        map.put(LogField.ARG2.toString(), StringUtils.convertObjectToString(obj2));
        map.put(LogField.ARG3.toString(), StringUtils.convertObjectToString(obj3));
        if (str_convertStringAToKVSString != null) {
            map.put(LogField.ARGS.toString(), str_convertStringAToKVSString);
        }
        map.put(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT, BQCCameraParam.VALUE_YES);
        map.put("ut_tbs", "1");
        UTAnalytics.getInstance().getDefaultTracker().send(map);
    }

    public static void commitEvent(int i) {
        commitEvent("Page_Extend", i, null, null, null, null);
    }

    public static void commitEvent(int i, Object obj) {
        commitEvent("Page_Extend", i, obj, null, null, null);
    }

    public static void commitEvent(int i, Object obj, Object obj2) {
        commitEvent("Page_Extend", i, obj, obj2, null, null);
    }

    public static void commitEvent(int i, Object obj, Object obj2, Object obj3) {
        commitEvent("Page_Extend", i, obj, obj2, obj3, null);
    }

    public static void commitEvent(int i, Object obj, Object obj2, Object obj3, String... strArr) {
        commitEvent("Page_Extend", i, obj, obj2, obj3, strArr);
    }
}
