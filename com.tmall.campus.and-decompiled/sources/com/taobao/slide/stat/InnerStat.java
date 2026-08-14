package com.taobao.slide.stat;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes6.dex */
public class InnerStat {
    public static boolean hasRegistered = false;

    static {
        try {
            DimensionSet dimensionSetCreate = DimensionSet.create();
            dimensionSetCreate.addDimension("appSnapshotVersion");
            dimensionSetCreate.addDimension("bizId");
            dimensionSetCreate.addDimension("errorCode");
            AppMonitor.register("slide", "slide_update", (MeasureSet) null, dimensionSetCreate);
            DimensionSet dimensionSetCreate2 = DimensionSet.create();
            dimensionSetCreate2.addDimension("appSnapshotVersion");
            dimensionSetCreate2.addDimension("podVer");
            dimensionSetCreate2.addDimension("bizId");
            dimensionSetCreate2.addDimension(HttpHeaderConstant.ETAG);
            dimensionSetCreate2.addDimension("errorCode");
            AppMonitor.register("slide", "slide_match", (MeasureSet) null, dimensionSetCreate2);
            DimensionSet dimensionSetCreate3 = DimensionSet.create();
            dimensionSetCreate3.addDimension("appSnapshotVersion");
            dimensionSetCreate3.addDimension("podVer");
            dimensionSetCreate3.addDimension("bizId");
            dimensionSetCreate3.addDimension(HttpHeaderConstant.ETAG);
            dimensionSetCreate3.addDimension("errorCode");
            AppMonitor.register("slide", "slide_error", (MeasureSet) null, dimensionSetCreate3);
            hasRegistered = true;
        } catch (Throwable unused) {
        }
    }

    public static void commitUpdate(String str, int i) {
        if (hasRegistered) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("appSnapshotVersion", str);
            dimensionValueSetCreate.setValue("bizId", "slider");
            dimensionValueSetCreate.setValue("errorCode", String.valueOf(i));
            AppMonitor.Stat.commit("slide", "slide_update", dimensionValueSetCreate, MeasureValueSet.create());
        }
    }

    public static void commitMatch(String str, String str2, String str3, int i, String str4) {
        if (hasRegistered) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("appSnapshotVersion", str);
            dimensionValueSetCreate.setValue("podVer", str3);
            dimensionValueSetCreate.setValue("bizId", str2);
            dimensionValueSetCreate.setValue("errorCode", String.valueOf(i));
            dimensionValueSetCreate.setValue(HttpHeaderConstant.ETAG, str4);
            AppMonitor.Stat.commit("slide", "slide_match", dimensionValueSetCreate, MeasureValueSet.create());
        }
    }

    public static void commitError(String str, String str2, String str3, int i, String str4) {
        if (hasRegistered) {
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("appSnapshotVersion", str);
            dimensionValueSetCreate.setValue("podVer", str3);
            dimensionValueSetCreate.setValue("bizId", str2);
            dimensionValueSetCreate.setValue("errorCode", String.valueOf(i));
            dimensionValueSetCreate.setValue(HttpHeaderConstant.ETAG, str4);
            AppMonitor.Stat.commit("slide", "slide_error", dimensionValueSetCreate, MeasureValueSet.create());
        }
    }
}
