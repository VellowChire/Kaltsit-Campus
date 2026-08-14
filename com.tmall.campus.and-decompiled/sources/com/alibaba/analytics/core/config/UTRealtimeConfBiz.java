package com.alibaba.analytics.core.config;

import android.text.TextUtils;
import com.alibaba.analytics.core.Variables;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.StringUtils;
import com.p1580ut.device.UTDevice;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class UTRealtimeConfBiz extends UTOrangeConfBiz {
    public static UTRealtimeConfBiz s_instance;
    public Map<String, UTTopicItem> mTopicItemMap = new HashMap();
    public int mEffectiveTime = 10;
    public int mSample = 0;
    public int mHashcode = -1;

    public static UTRealtimeConfBiz getInstance() {
        if (s_instance == null) {
            s_instance = new UTRealtimeConfBiz();
        }
        return s_instance;
    }

    public boolean isRealtimeClosed() {
        return Variables.getInstance().isRealtimeServiceClosed() || Variables.getInstance().isHttpService() || Variables.getInstance().isAllServiceClosed();
    }

    public boolean isRealtimeLogSampled() {
        if (isRealtimeClosed()) {
            return false;
        }
        if (Variables.getInstance().getDebugSamplingOption()) {
            return true;
        }
        if (this.mHashcode == -1) {
            String utdid = UTDevice.getUtdid(Variables.getInstance().getContext());
            if (utdid == null || utdid.equals("ffffffffffffffffffffffff")) {
                return false;
            }
            this.mHashcode = Math.abs(StringUtils.hashCode(utdid));
        }
        Logger.m1871sd("", "hashcode", Integer.valueOf(this.mHashcode), "sample", Integer.valueOf(this.mSample));
        return this.mHashcode % 10000 < this.mSample;
    }

    public int getEffectiveTime() {
        return this.mEffectiveTime;
    }

    public void resetRealtimeConf() {
        this.mTopicItemMap.clear();
        this.mEffectiveTime = 10;
        this.mSample = 0;
    }

    public synchronized int getTopicId(Map<String, String> map) {
        String str;
        String str2;
        LogField logField;
        try {
            str = "";
            LogField logField2 = LogField.EVENTID;
            if (map.containsKey(logField2.toString())) {
                str = map.get(logField2.toString());
            }
            LogField logField3 = LogField.PAGE;
            str2 = map.containsKey(logField3.toString()) ? map.get(logField3.toString()) : null;
            logField = LogField.ARG1;
        } catch (Throwable th) {
            throw th;
        }
        return getTopicId(str, str2, map.containsKey(logField.toString()) ? map.get(logField.toString()) : null);
    }

    public final int getTopicId(String str, String str2, String str3) {
        UTTopicItem uTTopicItem;
        if (TextUtils.isEmpty(str) || !this.mTopicItemMap.containsKey(str) || (uTTopicItem = this.mTopicItemMap.get(str)) == null) {
            return 0;
        }
        if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
            return uTTopicItem.getTopicId(str2, str3);
        }
        return 0;
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public void onNonOrangeConfigurationArrive(String str) {
        super.onNonOrangeConfigurationArrive(str);
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public synchronized void onOrangeConfigurationArrive(String str, Map<String, String> map) {
        try {
            Logger.m1865d("", "aGroupname", str, "aConfContent", map);
            resetRealtimeConf();
            for (String str2 : map.keySet()) {
                String str3 = map.get(str2);
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                    if (str2.equals("time")) {
                        int iConvertStringToInt = convertStringToInt(str3);
                        if (iConvertStringToInt >= 3 && iConvertStringToInt <= 20) {
                            this.mEffectiveTime = iConvertStringToInt;
                        }
                    } else if (str2.equals("sample")) {
                        int iConvertStringToInt2 = convertStringToInt(str3);
                        if (iConvertStringToInt2 >= 0 && iConvertStringToInt2 <= 10000) {
                            this.mSample = iConvertStringToInt2;
                        }
                    } else {
                        UTTopicItem json = UTTopicItem.parseJson(str3);
                        if (json != null) {
                            this.mTopicItemMap.put(str2, json);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.alibaba.analytics.core.config.UTOrangeConfBiz
    public String[] getOrangeGroupnames() {
        return new String[]{"ut_realtime"};
    }

    public static class UTTopicItem {
        public Map<String, String> mPageTopicMap = new HashMap();
        public Map<String, String> mArg1TopicMap = new HashMap();
        public int mDefaultTopicId = 0;

        public int getTopicId(String str, String str2) {
            String topicName;
            String topicName2;
            if (!StringUtils.isEmpty(str) && (topicName2 = getTopicName(this.mPageTopicMap, str)) != null) {
                return UTRealtimeConfBiz.convertStringToInt(topicName2);
            }
            if (!StringUtils.isEmpty(str2) && (topicName = getTopicName(this.mArg1TopicMap, str2)) != null) {
                return UTRealtimeConfBiz.convertStringToInt(topicName);
            }
            return this.mDefaultTopicId;
        }

        public final String getTopicName(Map<String, String> map, String str) {
            if (str == null) {
                return null;
            }
            for (String str2 : map.keySet()) {
                if (str2.startsWith("%") && str2.endsWith("%")) {
                    if (str.contains(str2.substring(1, str2.length() - 1))) {
                        return map.get(str2);
                    }
                } else if (str.equals(str2)) {
                    return map.get(str2);
                }
            }
            return null;
        }

        public static UTTopicItem parseJson(String str) {
            try {
                UTTopicItem uTTopicItem = new UTTopicItem();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("tp")) {
                    uTTopicItem.mDefaultTopicId = UTRealtimeConfBiz.convertStringToInt(jSONObject.optString("tp"));
                }
                if (jSONObject.has("pg")) {
                    HashMap map = new HashMap();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("pg");
                    if (jSONObjectOptJSONObject != null) {
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            map.put(next, jSONObjectOptJSONObject.optString(next));
                        }
                    }
                    uTTopicItem.mPageTopicMap = map;
                }
                if (jSONObject.has("arg1")) {
                    HashMap map2 = new HashMap();
                    JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("arg1");
                    if (jSONObjectOptJSONObject2 != null) {
                        Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                        while (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            map2.put(next2, jSONObjectOptJSONObject2.optString(next2));
                        }
                    }
                    uTTopicItem.mArg1TopicMap = map2;
                }
                return uTTopicItem;
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
    }

    public static int convertStringToInt(String str) {
        try {
            return Integer.parseInt(str);
        } catch (Exception e) {
            Logger.m1865d("", e);
            return 0;
        }
    }
}
