package com.alibaba.appmonitor.model;

import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.ParseUtils;
import com.alibaba.appmonitor.pool.BalancedPool;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class UTDimensionValueSet extends DimensionValueSet {
    public Integer getEventId() {
        int integer;
        String str;
        Map<String, String> map = this.map;
        if (map == null || (str = map.get(LogField.EVENTID.toString())) == null) {
            integer = 0;
        } else {
            try {
                integer = ParseUtils.parseInteger(str);
            } catch (NumberFormatException unused) {
                integer = 0;
            }
        }
        return Integer.valueOf(integer);
    }

    public static UTDimensionValueSet create(Map<String, String> map) {
        return (UTDimensionValueSet) BalancedPool.getInstance().poll(UTDimensionValueSet.class, map);
    }

    @Override // com.alibaba.mtl.appmonitor.model.DimensionValueSet, com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        super.clean();
    }

    @Override // com.alibaba.mtl.appmonitor.model.DimensionValueSet, com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        super.fill(objArr);
    }
}
