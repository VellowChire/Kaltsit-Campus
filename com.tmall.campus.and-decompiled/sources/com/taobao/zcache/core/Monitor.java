package com.taobao.zcache.core;

import android.text.TextUtils;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes7.dex */
public class Monitor {
    public static final Set<String> registeredMonitors = Collections.newSetFromMap(new ConcurrentHashMap());
    public static boolean supportAppMonitor = false;

    static {
        try {
            supportAppMonitor = true;
        } catch (NoClassDefFoundError unused) {
        }
    }

    public static void commitMonitor(String str, Map<String, String> map, Map<String, Double> map2) {
        int iIndexOf;
        if (supportAppMonitor && !TextUtils.isEmpty(str) && (iIndexOf = str.indexOf(46)) >= 0) {
            String strSubstring = str.substring(0, iIndexOf);
            String strSubstring2 = str.substring(iIndexOf + 1);
            if (map == null) {
                map = new HashMap<>();
            }
            if (map2 == null) {
                map2 = new HashMap<>();
            }
            if (registeredMonitors.add(str)) {
                AppMonitor.register(strSubstring, strSubstring2, MeasureSet.create(map2.keySet()), DimensionSet.create(map.keySet()));
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                dimensionValueSetCreate.setValue(entry.getKey(), entry.getValue());
            }
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create(map2.size());
            for (Map.Entry<String, Double> entry2 : map2.entrySet()) {
                measureValueSetCreate.setValue(entry2.getKey(), entry2.getValue().doubleValue());
            }
            AppMonitor.Stat.commit(strSubstring, strSubstring2, dimensionValueSetCreate, measureValueSetCreate);
        }
    }
}
