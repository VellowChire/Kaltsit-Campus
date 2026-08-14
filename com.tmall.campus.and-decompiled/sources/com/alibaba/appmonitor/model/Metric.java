package com.alibaba.appmonitor.model;

import android.text.TextUtils;
import com.alibaba.analytics.core.p032db.Entity;
import com.alibaba.analytics.core.p032db.annotation.Column;
import com.alibaba.analytics.core.p032db.annotation.Ingore;
import com.alibaba.analytics.core.p032db.annotation.TableName;
import com.alibaba.appmonitor.pool.Reusable;
import com.alibaba.appmonitor.sample.AMSamplingMgr;
import com.alibaba.fastjson.JSON;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
@TableName("stat_register_temp")
public class Metric extends Entity implements Reusable {

    @Ingore
    public DimensionSet dimensionSet;

    @Column("dimensions")
    public String dimensions;

    @Ingore
    public String extraArg;

    @Column("is_commit_detail")
    public boolean isCommitDetail;

    @Ingore
    public MeasureSet measureSet;

    @Column("measures")
    public String measures;

    @Column("module")
    public String module;

    @Column("monitor_point")
    public String monitorPoint;

    @Ingore
    public String transactionId;

    @Deprecated
    public Metric() {
    }

    public Metric(String str, String str2, MeasureSet measureSet, DimensionSet dimensionSet, boolean z) {
        this.module = str;
        this.monitorPoint = str2;
        this.dimensionSet = dimensionSet;
        this.measureSet = measureSet;
        this.extraArg = null;
        this.isCommitDetail = z;
        if (dimensionSet != null) {
            this.dimensions = JSON.toJSONString(dimensionSet);
        }
        this.measures = JSON.toJSONString(measureSet);
    }

    public synchronized String getTransactionId() {
        try {
            if (this.transactionId == null) {
                this.transactionId = UUID.randomUUID().toString() + "$" + this.module + "$" + this.monitorPoint;
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.transactionId;
    }

    public void resetTransactionId() {
        this.transactionId = null;
    }

    public boolean valid(DimensionValueSet dimensionValueSet, MeasureValueSet measureValueSet) {
        DimensionSet dimensionSet = this.dimensionSet;
        boolean zValid = dimensionSet != null ? dimensionSet.valid(dimensionValueSet) : true;
        MeasureSet measureSet = this.measureSet;
        if (measureSet != null) {
            return zValid && measureSet.valid(measureValueSet);
        }
        return zValid;
    }

    public String getModule() {
        return this.module;
    }

    public String getMonitorPoint() {
        return this.monitorPoint;
    }

    public DimensionSet getDimensionSet() {
        if (this.dimensionSet == null && !TextUtils.isEmpty(this.dimensions)) {
            this.dimensionSet = (DimensionSet) JSON.parseObject(this.dimensions, DimensionSet.class);
        }
        return this.dimensionSet;
    }

    public MeasureSet getMeasureSet() {
        if (this.measureSet == null && !TextUtils.isEmpty(this.measures)) {
            this.measureSet = (MeasureSet) JSON.parseObject(this.measures, MeasureSet.class);
        }
        return this.measureSet;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isCommitDetail() {
        boolean z;
        if (!this.isCommitDetail) {
            z = AMSamplingMgr.getInstance().isDetail(this.module, this.monitorPoint);
        }
        return z;
    }

    public int hashCode() {
        String str = this.extraArg;
        int iHashCode = ((str == null ? 0 : str.hashCode()) + 31) * 31;
        String str2 = this.module;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.monitorPoint;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Metric metric = (Metric) obj;
        String str = this.extraArg;
        if (str == null) {
            if (metric.extraArg != null) {
                return false;
            }
        } else if (!str.equals(metric.extraArg)) {
            return false;
        }
        String str2 = this.module;
        if (str2 == null) {
            if (metric.module != null) {
                return false;
            }
        } else if (!str2.equals(metric.module)) {
            return false;
        }
        String str3 = this.monitorPoint;
        if (str3 == null) {
            if (metric.monitorPoint != null) {
                return false;
            }
        } else if (!str3.equals(metric.monitorPoint)) {
            return false;
        }
        return true;
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void clean() {
        this.module = null;
        this.monitorPoint = null;
        this.extraArg = null;
        this.isCommitDetail = false;
        this.dimensionSet = null;
        this.measureSet = null;
        this.transactionId = null;
    }

    @Override // com.alibaba.appmonitor.pool.Reusable
    public void fill(Object... objArr) {
        this.module = (String) objArr[0];
        this.monitorPoint = (String) objArr[1];
        if (objArr.length > 2) {
            this.extraArg = (String) objArr[2];
        }
    }
}
