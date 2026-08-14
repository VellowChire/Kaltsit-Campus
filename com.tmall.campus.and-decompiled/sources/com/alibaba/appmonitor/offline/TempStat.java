package com.alibaba.appmonitor.offline;

import android.text.TextUtils;
import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.TableName;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes2.dex */
@TableName("stat_temp")
public class TempStat extends TempEvent {

    @Column("dimension_values")
    public String dimension_values;

    @Column("measure_values")
    public String measure_values;

    public TempStat() {
    }

    public TempStat(String str, String str2, DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet, String str3, String str4) {
        super(str, str2, str3, str4);
        this.dimension_values = JSON.toJSONString(dimensionValueSet);
        this.measure_values = JSON.toJSONString(measureValueSet);
    }

    public MeasureValueSet getMeasureVauleSet() {
        if (TextUtils.isEmpty(this.measure_values)) {
            return null;
        }
        return (MeasureValueSet) JSON.parseObject(this.measure_values, MeasureValueSet.class);
    }

    public DimensionValueSet getDimensionValue() {
        if (TextUtils.isEmpty(this.dimension_values)) {
            return null;
        }
        return (DimensionValueSet) JSON.parseObject(this.dimension_values, DimensionValueSet.class);
    }

    @Override // com.alibaba.appmonitor.offline.TempEvent
    public String toString() {
        return "TempStat{module='" + this.module + DinamicTokenizer.TokenSQ + "monitorPoint='" + this.monitorPoint + DinamicTokenizer.TokenSQ + "dimension_values='" + this.dimension_values + DinamicTokenizer.TokenSQ + ", measure_values='" + this.measure_values + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
