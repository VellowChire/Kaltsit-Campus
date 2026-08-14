package com.p1580ut.mini;

import com.alibaba.analytics.AnalyticsMgr;
import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.Logger;
import com.alibaba.analytics.utils.MapUtils;
import com.alibaba.analytics.utils.StringUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.p1580ut.mini.UTConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class UTHitBuilders {
    private static final String TAG = "UTHitBuilders";

    public static class UTHitBuilder {
        public static final String FIELD_ARG1 = "_field_arg1";
        public static final String FIELD_ARG2 = "_field_arg2";
        public static final String FIELD_ARG3 = "_field_arg3";
        public static final String FIELD_ARGS = "_field_args";
        public static final String FIELD_EVENT_ID = "_field_event_id";
        public static final String FIELD_PAGE = "_field_page";
        private Map<String, String> mHitMap = new HashMap(64);
        private Map<String, String> mTempHitMap = new HashMap(64);

        public UTHitBuilder() {
            if (this.mHitMap.containsKey(FIELD_PAGE)) {
                return;
            }
            this.mHitMap.put(FIELD_PAGE, "UT");
        }

        public UTHitBuilder setProperty(String str, String str2) {
            if (!StringUtils.isEmpty(str) && str2 != null) {
                this.mHitMap.put(str, str2);
            } else {
                Logger.m1868e(UTHitBuilders.TAG, "setProperties key", str, "value", str2);
            }
            return this;
        }

        public UTHitBuilder setProperties(Map<String, String> map) {
            if (map != null) {
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!(key instanceof String)) {
                            Logger.m1868e(UTHitBuilders.TAG, "setProperties key", key, "value", value);
                        } else if (!(value instanceof String)) {
                            Logger.m1868e(UTHitBuilders.TAG, "setProperties key", key, "value", value);
                        } else {
                            setProperty(key, value);
                        }
                    }
                } catch (Exception e) {
                    Logger.m1867e(UTHitBuilders.TAG, e, new Object[0]);
                }
            }
            return this;
        }

        public UTHitBuilder setTmpProperty(String str, String str2) {
            if (!StringUtils.isEmpty(str) && str2 != null) {
                this.mTempHitMap.put(str, str2);
            } else {
                Logger.m1868e(UTHitBuilders.TAG, "setTmpProperty key", str, "value", str2);
            }
            return this;
        }

        public UTHitBuilder setTmpProperties(Map<String, String> map) {
            if (map != null) {
                try {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        String key = entry.getKey();
                        String value = entry.getValue();
                        if (!(key instanceof String)) {
                            Logger.m1868e(UTHitBuilders.TAG, "setProperties key", key, "value", value);
                        } else if (!(value instanceof String)) {
                            Logger.m1868e(UTHitBuilders.TAG, "setProperties key", key, "value", value);
                        } else {
                            setTmpProperty(key, value);
                        }
                    }
                } catch (Exception e) {
                    Logger.m1867e(UTHitBuilders.TAG, e, new Object[0]);
                }
            }
            return this;
        }

        public String getProperty(String str) {
            if (str == null) {
                return null;
            }
            if (this.mHitMap.containsKey(str)) {
                return this.mHitMap.get(str);
            }
            if (this.mTempHitMap.containsKey(str)) {
                return this.mTempHitMap.get(str);
            }
            return null;
        }

        public Map<String, String> build() {
            Map<String, String> map = this.mHitMap;
            map.put(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT, BQCCameraParam.VALUE_YES);
            if (!_checkIlleagleProperty(map)) {
                return null;
            }
            _dropAllIllegalFields(map);
            _translateFieldsName(map);
            if (!map.containsKey(LogField.EVENTID.toString())) {
                return null;
            }
            Map<String, String> map2 = this.mTempHitMap;
            if (map2 != null && map2.size() > 0) {
                _dropAllIllegalFields(this.mTempHitMap);
                for (Map.Entry<String, String> entry : this.mTempHitMap.entrySet()) {
                    String key = entry.getKey();
                    String value = entry.getValue();
                    if (!map.containsKey(key)) {
                        map.put("__UT_TMP_ARGS_KEY__" + key, value);
                    }
                }
            }
            return map;
        }

        private static boolean _checkIlleagleProperty(Map<String, String> map) {
            if (map == null) {
                return true;
            }
            map.remove(null);
            map.remove("");
            if (map.containsKey(LogField.PAGE.toString())) {
                Logger.m1868e("checkIlleagleProperty", "IlleaglePropertyKey(PAGE) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                return false;
            }
            if (map.containsKey(LogField.EVENTID.toString())) {
                Logger.m1868e("checkIlleagleProperty", "IlleaglePropertyKey(EVENTID) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                return false;
            }
            if (map.containsKey(LogField.ARG1.toString())) {
                Logger.m1868e("checkIlleagleProperty", "IlleaglePropertyKey(ARG1) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                return false;
            }
            if (map.containsKey(LogField.ARG2.toString())) {
                Logger.m1868e("checkIlleagleProperty", "IlleaglePropertyKey(ARG2) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
                return false;
            }
            if (!map.containsKey(LogField.ARG3.toString())) {
                return true;
            }
            Logger.m1868e("checkIlleagleProperty", "IlleaglePropertyKey(ARG3) is setted when you call the method setProperty or setProperties ,please use another key to replace it!");
            return false;
        }

        private static void _translateFieldsName(Map<String, String> map) {
            if (map != null) {
                String strRemove = map.remove(FIELD_PAGE);
                if (strRemove != null) {
                    map.put(LogField.PAGE.toString(), strRemove);
                }
                String strRemove2 = map.remove(FIELD_ARG1);
                if (strRemove2 != null) {
                    map.put(LogField.ARG1.toString(), strRemove2);
                }
                String strRemove3 = map.remove(FIELD_ARG2);
                if (strRemove3 != null) {
                    map.put(LogField.ARG2.toString(), strRemove3);
                }
                String strRemove4 = map.remove(FIELD_ARG3);
                if (strRemove4 != null) {
                    map.put(LogField.ARG3.toString(), strRemove4);
                }
                String strRemove5 = map.remove(FIELD_ARGS);
                if (strRemove5 != null) {
                    map.put(LogField.ARGS.toString(), strRemove5);
                }
                String strRemove6 = map.remove(FIELD_EVENT_ID);
                if (strRemove6 != null) {
                    map.put(LogField.EVENTID.toString(), strRemove6);
                }
            }
        }

        private static void _dropAllIllegalFields(Map<String, String> map) {
            if (map != null) {
                map.remove(LogField.PAGE.toString());
                map.remove(LogField.EVENTID.toString());
                map.remove(LogField.ARG1.toString());
                map.remove(LogField.ARG2.toString());
                map.remove(LogField.ARG3.toString());
                map.remove(LogField.ARGS.toString());
            }
        }
    }

    public static class UTCustomHitBuilder extends UTHitBuilder {
        public UTCustomHitBuilder(String str) {
            if (!StringUtils.isEmpty(str)) {
                super.setProperty(UTHitBuilder.FIELD_ARG1, str);
            }
            super.setProperty(UTHitBuilder.FIELD_EVENT_ID, "19999");
            super.setProperty(UTHitBuilder.FIELD_ARG3, "0");
            super.setProperty("_priority", "4");
        }

        public UTCustomHitBuilder setDurationOnEvent(long j) {
            if (j < 0) {
                j = 0;
            }
            super.setProperty(UTHitBuilder.FIELD_ARG3, "" + j);
            return this;
        }

        public UTCustomHitBuilder setEventPage(String str) {
            if (!StringUtils.isEmpty(str)) {
                super.setProperty(UTHitBuilder.FIELD_PAGE, str);
            }
            return this;
        }

        @Override // com.ut.mini.UTHitBuilders.UTHitBuilder
        public Map<String, String> build() {
            Map<String, String> mapBuild = super.build();
            if (mapBuild == null) {
                return mapBuild;
            }
            LogField logField = LogField.PAGE;
            String str = mapBuild.get(logField.toString());
            LogField logField2 = LogField.ARG1;
            String str2 = mapBuild.get(logField2.toString());
            if (str2 == null) {
                return mapBuild;
            }
            mapBuild.remove(logField2.toString());
            mapBuild.remove(logField.toString());
            Map<String, String> mapConvertToUrlEncodedMap = MapUtils.convertToUrlEncodedMap(mapBuild);
            mapConvertToUrlEncodedMap.put(logField2.toString(), str2);
            mapConvertToUrlEncodedMap.put(logField.toString(), str);
            return mapConvertToUrlEncodedMap;
        }
    }

    public static class UTPageHitBuilder extends UTHitBuilder {
        public UTPageHitBuilder(String str) {
            if (!StringUtils.isEmpty(str)) {
                super.setProperty(UTHitBuilder.FIELD_PAGE, str);
            }
            super.setProperty(UTHitBuilder.FIELD_EVENT_ID, "2001");
            super.setProperty(UTHitBuilder.FIELD_ARG3, "0");
        }

        public UTPageHitBuilder setReferPage(String str) {
            if (!StringUtils.isEmpty(str)) {
                super.setProperty(UTHitBuilder.FIELD_ARG1, str);
            }
            return this;
        }

        public UTPageHitBuilder setDurationOnPage(long j) {
            if (j < 0) {
                j = 0;
            }
            super.setProperty(UTHitBuilder.FIELD_ARG3, "" + j);
            return this;
        }
    }

    public static class UTControlHitBuilder extends UTHitBuilder {
        public UTControlHitBuilder(String str) {
            if (StringUtils.isEmpty(str)) {
                if (AnalyticsMgr.isDebug) {
                    throw new IllegalArgumentException("Control name can not be empty.");
                }
                Logger.m1868e("Control name can not be empty.", new Object[0]);
                return;
            }
            String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
            if (StringUtils.isEmpty(currentPageName)) {
                if (AnalyticsMgr.isDebug) {
                    throw new IllegalArgumentException("Please call in at PageAppear and PageDisAppear.");
                }
                Logger.m1868e("Please call in at PageAppear and PageDisAppear.", new Object[0]);
                return;
            }
            super.setProperty(UTHitBuilder.FIELD_PAGE, currentPageName);
            super.setProperty(UTHitBuilder.FIELD_EVENT_ID, "2101");
            super.setProperty(UTHitBuilder.FIELD_ARG1, currentPageName + "_" + str);
        }

        public UTControlHitBuilder(String str, String str2) {
            if (StringUtils.isEmpty(str2)) {
                if (AnalyticsMgr.isDebug) {
                    throw new IllegalArgumentException("Control name can not be empty.");
                }
                Logger.m1868e("Control name can not be empty.", new Object[0]);
            } else {
                if (StringUtils.isEmpty(str)) {
                    if (AnalyticsMgr.isDebug) {
                        throw new IllegalArgumentException("Page name can not be empty.");
                    }
                    Logger.m1868e("Page name can not be empty.", new Object[0]);
                    return;
                }
                super.setProperty(UTHitBuilder.FIELD_PAGE, str);
                super.setProperty(UTHitBuilder.FIELD_EVENT_ID, "2101");
                super.setProperty(UTHitBuilder.FIELD_ARG1, str + "_" + str2);
            }
        }
    }
}
