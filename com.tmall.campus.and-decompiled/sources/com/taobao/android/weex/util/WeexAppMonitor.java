package com.taobao.android.weex.util;

import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.android.weex.WeexValue;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.android.weex_framework.util.MUSLog;
import com.taobao.android.weex_framework.util.MUSThreadUtil;
import com.taobao.android.weex_framework.util.RunnableEx;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class WeexAppMonitor {
    public static final String MODULE_NAME = "WeexAppMonitor";
    private static boolean sRegistered = false;

    public static void registerMonitor() {
        if (sRegistered) {
            return;
        }
        sRegistered = true;
        Performance.Point.register();
    }

    public static class Performance {

        public enum Point {
            CREATE_INSTANCE("weexCreateInstancePerf", new String[]{"url", "instanceType"}, new String[0]),
            INIT_WITH("weexInitWithPerf", new String[]{"type", "url", "instanceType", "engineInfoTag"}, new String[0]),
            SPLASH_SNAPSHOT("weexSplashSnapshotPerf", new String[]{"url", "instanceType", "result", MUSAppMonitor.ERROR_MSG, "compat_error"}, new String[]{"storageTime", "decodeTime"}),
            ADD_TO_VIEW("weexAddToViewPerf", new String[]{"url", "instanceType", "engineInfoTag"}, new String[0]),
            USAGE("weexUsagePerf", new String[]{"url", "components", "methods"}, new String[0]),
            DESTROY("weexDestroyPerf", new String[]{"url", "viewAdded", "instanceType"}, new String[0]),
            SCRIPT_RESOURCE_DOWNLOAD("weexBridgeDownloadPerf", new String[]{"url", "cacheType", "zcacheInfo", "deviceLevel"}, new String[]{"zcacheCheckTime", "downloadTime", "resourceSize"}),
            HTTP_DOWNLOAD("weexHttpDownloadPerf", new String[]{"url", "cacheType", "code", "deviceLevel"}, new String[]{"zcacheCheckTime", "downloadTime", "resourceSize"});

            public final String[] dims;
            public final String point;
            public final String[] values;

            Point(String str, String[] strArr, String[] strArr2) {
                this.point = str;
                this.dims = strArr;
                this.values = strArr2;
            }

            @Nullable
            public static Point fromInt(int i) {
                Point[] pointArrValues = values();
                if (i < 0 || i >= pointArrValues.length) {
                    return null;
                }
                return pointArrValues[i];
            }

            public static void register() {
                for (Point point : values()) {
                    AppMonitor.register(WeexAppMonitor.MODULE_NAME, point.point, point.values, point.dims, false);
                }
            }

            public void commit(WeexValue weexValue, WeexValue weexValue2) {
                WeexAppMonitor.registerMonitor();
                if (this.dims.length != 0 && (!weexValue.isArray() || weexValue.getArray().size() != this.dims.length)) {
                    MUSLog.m78524e("dims not match");
                    return;
                }
                if (this.values.length != 0 && (!weexValue2.isArray() || weexValue2.getArray().size() != this.values.length)) {
                    MUSLog.m78524e("values not match");
                    return;
                }
                DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                int i = 0;
                for (int i2 = 0; i2 < this.dims.length; i2++) {
                    dimensionValueSetCreate.setValue(this.dims[i2], weexValue.getArray().getString(i2));
                }
                MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                while (true) {
                    String[] strArr = this.values;
                    if (i < strArr.length) {
                        measureValueSetCreate.setValue(strArr[i], weexValue2.getArray().getDoubleValue(i));
                        i++;
                    } else {
                        AppMonitor.Stat.commit(WeexAppMonitor.MODULE_NAME, this.point, dimensionValueSetCreate, measureValueSetCreate);
                        return;
                    }
                }
            }

            public void commitAsync(final JSONObject jSONObject, final Map<String, Double> map) {
                MUSThreadUtil.postAsyncThread(new RunnableEx() { // from class: com.taobao.android.weex.util.WeexAppMonitor.Performance.Point.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        WeexAppMonitor.registerMonitor();
                        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
                        for (String str : jSONObject.keySet()) {
                            dimensionValueSetCreate.setValue(str, jSONObject.getString(str));
                        }
                        MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
                        for (String str2 : map.keySet()) {
                            Double d = (Double) map.get(str2);
                            measureValueSetCreate.setValue(str2, d == null ? 0.0d : d.doubleValue());
                        }
                        AppMonitor.Stat.commit(WeexAppMonitor.MODULE_NAME, Point.this.point, dimensionValueSetCreate, measureValueSetCreate);
                    }
                });
            }
        }
    }

    public static class Avail {

        public enum Point {
            SCRIPT_RESOURCE_DOWNLOAD("weexBridgeDownloadAvail", new String[]{"url", "cacheType", "fullErrMsg", "deviceLevel"}),
            HTTP_DOWNLOAD("weexHttpDownloadAvail", new String[]{"url", "cacheType", "code", "deviceLevel"});

            public final String[] dims;
            public final String point;

            Point(String str, String[] strArr) {
                this.point = str;
                this.dims = strArr;
            }

            @Nullable
            public static Point fromInt(int i) {
                Point[] pointArrValues = values();
                if (i < 0 || i >= pointArrValues.length) {
                    return null;
                }
                return pointArrValues[i];
            }

            public void commitSuccess(WeexValue weexValue) {
                if (this.dims.length != 0 && (!weexValue.isArray() || weexValue.getArray().size() != this.dims.length)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                JSONArray array = weexValue.getArray();
                int i = 0;
                while (true) {
                    String[] strArr = this.dims;
                    if (i < strArr.length) {
                        jSONObject.put(strArr[i], array.get(i));
                        i++;
                    } else {
                        AppMonitor.Alarm.commitSuccess(WeexAppMonitor.MODULE_NAME, this.point, jSONObject.toJSONString());
                        return;
                    }
                }
            }

            public void commitFail(WeexValue weexValue, String str, String str2) {
                if (this.dims.length != 0 && (!weexValue.isArray() || weexValue.getArray().size() != this.dims.length)) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                JSONArray array = weexValue.getArray();
                int i = 0;
                while (true) {
                    String[] strArr = this.dims;
                    if (i < strArr.length) {
                        jSONObject.put(strArr[i], array.get(i));
                        i++;
                    } else {
                        AppMonitor.Alarm.commitFail(WeexAppMonitor.MODULE_NAME, this.point, jSONObject.toJSONString(), str, str2);
                        return;
                    }
                }
            }

            public void commitSuccessAsync(final JSONObject jSONObject) {
                MUSThreadUtil.postAsyncThread(new RunnableEx() { // from class: com.taobao.android.weex.util.WeexAppMonitor.Avail.Point.1
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        AppMonitor.Alarm.commitSuccess(WeexAppMonitor.MODULE_NAME, Point.this.point, jSONObject.toJSONString());
                    }
                });
            }

            public void commitFailAsync(final JSONObject jSONObject, final String str, final String str2) {
                MUSThreadUtil.postAsyncThread(new RunnableEx() { // from class: com.taobao.android.weex.util.WeexAppMonitor.Avail.Point.2
                    @Override // com.taobao.android.weex_framework.util.RunnableEx
                    public void safeRun() throws Exception {
                        AppMonitor.Alarm.commitFail(WeexAppMonitor.MODULE_NAME, Point.this.point, jSONObject.toJSONString(), str, str2);
                    }
                });
            }
        }
    }
}
