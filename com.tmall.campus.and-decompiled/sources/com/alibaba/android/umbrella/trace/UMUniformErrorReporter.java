package com.alibaba.android.umbrella.trace;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ali.user.open.core.util.ParamsConstants;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.bykv.p828vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UMUniformErrorReporter {
    public static final String[] DEFAULT_DIMENSION_SET = {"pageName", "pageURL", "title", MediaFormat.KEY_SUBTITLE, "code", "mappingCode", "responseCode", "apiName", "errorType", MediationConstant.KEY_ERROR_MSG, ParamsConstants.Key.PARAM_TRACE_ID, "bizInfo"};
    public static final String[] DEFAULT_MEASURE_SET = {"value"};
    public static boolean isMonitorRegistered = false;

    public void commit(@NonNull UmbrellaInfo umbrellaInfo, @NonNull String str, @NonNull String str2) {
        List<String> value = UmbrellaSimple.sUMUniformErrorReport.getValue();
        if (value == null || value.isEmpty() || !value.contains(umbrellaInfo.mainBizName)) {
            Log.w("UMUniformError", "sUMUniformErrorReport == false, do not report uniform error");
            return;
        }
        if (!isMonitorRegistered) {
            isMonitorRegistered = true;
            DimensionSet dimensionSetCreate = DimensionSet.create();
            for (String str3 : DEFAULT_DIMENSION_SET) {
                dimensionSetCreate.addDimension(str3);
            }
            MeasureSet measureSetCreate = MeasureSet.create();
            for (String str4 : DEFAULT_MEASURE_SET) {
                measureSetCreate.addMeasure(str4);
            }
            AppMonitor.register("TBErrorView", "show_error", measureSetCreate, dimensionSetCreate);
        }
        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
        setDVSValue(dimensionValueSetCreate, "pageName", umbrellaInfo.args, umbrellaInfo.invokePage);
        setDVSValue(dimensionValueSetCreate, "pageURL", umbrellaInfo.args, umbrellaInfo.invokePageUrl);
        setDVSValue(dimensionValueSetCreate, "title", umbrellaInfo.args, new String[0]);
        setDVSValue(dimensionValueSetCreate, MediaFormat.KEY_SUBTITLE, umbrellaInfo.args, new String[0]);
        setDVSValue(dimensionValueSetCreate, "code", umbrellaInfo.args, str);
        setDVSValue(dimensionValueSetCreate, "mappingCode", umbrellaInfo.args, new String[0]);
        setDVSValue(dimensionValueSetCreate, "responseCode", umbrellaInfo.args, new String[0]);
        setDVSValue(dimensionValueSetCreate, "apiName", umbrellaInfo.args, new String[0]);
        setDVSValue(dimensionValueSetCreate, "errorType", umbrellaInfo.args, new String[0]);
        setDVSValue(dimensionValueSetCreate, MediationConstant.KEY_ERROR_MSG, umbrellaInfo.args, str2);
        setDVSValue(dimensionValueSetCreate, ParamsConstants.Key.PARAM_TRACE_ID, umbrellaInfo.args, new String[0]);
        setDVSValue(dimensionValueSetCreate, "bizInfo", umbrellaInfo.args, umbrellaInfo.mainBizName);
        MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
        measureValueSetCreate.setValue("value", 0.0d);
        AppMonitor.Stat.commit("TBErrorView", "show_error", dimensionValueSetCreate, measureValueSetCreate);
    }

    public static void setDVSValue(@NonNull DimensionValueSet dimensionValueSet, @NonNull String str, @Nullable Map<String, String> map, @Nullable String... strArr) {
        String str2 = "Unknown" + str;
        if (strArr != null && strArr.length > 0) {
            int length = strArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                String str3 = strArr[i];
                if (!TextUtils.isEmpty(str3)) {
                    str2 = str3;
                    break;
                }
                i++;
            }
        }
        String fromNullableMap = getFromNullableMap(map, str);
        if (!TextUtils.isEmpty(fromNullableMap)) {
            str2 = fromNullableMap;
        }
        dimensionValueSet.setValue(str, str2);
    }

    @Nullable
    public static String getFromNullableMap(@Nullable Map<String, String> map, @NonNull String str) {
        if (map == null) {
            return null;
        }
        String str2 = map.get(str);
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2;
    }
}
