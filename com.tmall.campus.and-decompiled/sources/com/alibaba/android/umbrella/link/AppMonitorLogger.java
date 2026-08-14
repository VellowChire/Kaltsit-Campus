package com.alibaba.android.umbrella.link;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.umbrella.link.export.UMDimKey;
import com.alibaba.android.umbrella.link.util.UMLinkLogUtils;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.taobao.android.dinamicx.monitor.DXMonitorConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppMonitorLogger {
    public static final String[] sDimensionSet = {"umb1", "umb2", "umb3", "umb4", "umb5", "umb6", "umb7", "umb8", "umb9", "umb10", "umb11", "umb12", "umb13", "umb14", "umb15", "umb16", "umb17", "umb18", "umb19", "umb20"};
    public static boolean hasRegistered = false;
    public static final String[] DEFAULT_MEASURE_SET = {"value"};

    public static void logAppMonitor(LinkLogEntity linkLogEntity) {
        if (!hasRegistered) {
            hasRegistered = true;
            DimensionSet dimensionSetCreate = DimensionSet.create(sDimensionSet);
            for (UMDimKey uMDimKey : UMDimKey.values()) {
                dimensionSetCreate.addDimension(uMDimKey.getUmbName());
            }
            AppMonitor.register(DXMonitorConstant.DX_MONITOR_PAGE, "Monitor_Umbrella_Link", MeasureSet.create(DEFAULT_MEASURE_SET), dimensionSetCreate);
        }
        AppMonitor.Stat.commit(DXMonitorConstant.DX_MONITOR_PAGE, "Monitor_Umbrella_Link", DimensionValueSet.fromStringMap(toMap(linkLogEntity)), 0.0d);
    }

    public static Map<String, String> toMap(@NonNull LinkLogEntity linkLogEntity) {
        HashMap map = new HashMap();
        putNonNullValue(map, "umb1", linkLogEntity.getMainBizName());
        putNonNullValue(map, "umb2", linkLogEntity.getChildBizName());
        putNonNullValue(map, "umb3", linkLogEntity.getLaunchId());
        putNonNullValue(map, "umb4", linkLogEntity.getLinkId());
        putNonNullValue(map, "umb5", linkLogEntity.getPageName());
        putNonNullValue(map, "umb6", linkLogEntity.getThreadId());
        putNonNullValue(map, "umb7", linkLogEntity.getFeatureType());
        putNonNullValue(map, "umb8", linkLogEntity.getErrorCode());
        putNonNullValue(map, "umb9", linkLogEntity.getErrorMsg());
        putNonNullValue(map, "umb10", Integer.valueOf(linkLogEntity.getLogLevel()));
        putNonNullValue(map, "umb11", Integer.valueOf(linkLogEntity.getLogStage()));
        putNonNullValue(map, "umb12", linkLogEntity.getTimestamp());
        Map<UMDimKey, Object> dimMap = linkLogEntity.getDimMap();
        if (dimMap != null && !dimMap.isEmpty()) {
            for (Map.Entry<UMDimKey, Object> entry : dimMap.entrySet()) {
                putNonNullValue(map, entry.getKey().getUmbName(), entry.getValue());
            }
        }
        LinkLogExtData extData = linkLogEntity.getExtData();
        if (extData != null) {
            putNonNullValue(map, "umb20", extData.toClipExtMap());
        }
        return map;
    }

    public static void putNonNullValue(@NonNull Map<String, String> map, @Nullable String str, @Nullable Object obj) {
        if (UMStringUtils.isEmpty(str)) {
            return;
        }
        if (obj == null || "null".equals(obj)) {
            map.put(str, "");
        } else {
            map.put(str, UMLinkLogUtils.toUnifiedString(obj));
        }
    }
}
