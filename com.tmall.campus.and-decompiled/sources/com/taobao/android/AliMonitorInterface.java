package com.taobao.android;

/* JADX INFO: loaded from: classes6.dex */
public interface AliMonitorInterface {
    void alarm_commitFail(String module, String monitorPoint, String errorCode, String errorMsg);

    void alarm_commitFail(String module, String monitorPoint, String arg, String errorCode, String errorMsg);

    void alarm_commitSuccess(String module, String monitorPoint);

    void alarm_commitSuccess(String module, String monitorPoint, String arg);

    void counter_commit(String module, String monitorPoint, double value);

    void counter_commit(String module, String monitorPoint, String arg, double value);

    void register(String module, String monitorPoint, AliMonitorMeasureSet measures);

    void register(String module, String monitorPoint, AliMonitorMeasureSet measures, AliMonitorDimensionSet dimensions);

    void register(String module, String monitorPoint, AliMonitorMeasureSet measures, AliMonitorDimensionSet dimensions, boolean isCommitDetail);

    void register(String module, String monitorPoint, AliMonitorMeasureSet measures, boolean isCommitDetail);

    void stat_begin(String module, String monitorPoint, String measureName);

    void stat_commit(String module, String monitorPoint, double value);

    void stat_commit(String module, String monitorPoint, AliMonitorDimensionValueSet dimensionValues, double value);

    void stat_commit(String module, String monitorPoint, AliMonitorDimensionValueSet dimensionValues, AliMonitorMeasureValueSet measureValues);

    void stat_end(String module, String monitorPoint, String measureName);

    void transaction_begin(AliMonitorTransaction transaction, String measureName);

    void transaction_end(AliMonitorTransaction transaction, String measureName);

    void updateMeasure(String module, String monitorPoint, String name, double min, double max, double defaultValue);
}
