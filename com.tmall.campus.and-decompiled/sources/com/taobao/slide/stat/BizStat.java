package com.taobao.slide.stat;

import android.text.TextUtils;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.alipay.sdk.p048m.p090x.AbstractC3792c;
import com.taobao.slide.util.SLog;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.HttpHeaderConstant;

/* JADX INFO: loaded from: classes6.dex */
public class BizStat implements IBizStat {
    public static String[] defaultMeasureKeys = {AbstractC3792c.f5671c, AbstractC3792c.f5672d, "v3", "v4", "v5"};
    public static Map<String, String> customReg = new ConcurrentHashMap();
    public static boolean mAppMonitorValid = false;

    public BizStat() {
        try {
            mAppMonitorValid = true;
        } catch (Exception unused) {
            mAppMonitorValid = false;
        }
        if (mAppMonitorValid) {
            try {
                MeasureSet measureSetCreate = MeasureSet.create();
                for (String str : defaultMeasureKeys) {
                    measureSetCreate.addMeasure(str);
                }
                DimensionSet dimensionSetCreate = DimensionSet.create();
                dimensionSetCreate.addDimension("bizId");
                dimensionSetCreate.addDimension("digest");
                dimensionSetCreate.addDimension(HttpHeaderConstant.ETAG);
                dimensionSetCreate.addDimension("appSnapshotVersion");
                dimensionSetCreate.addDimension("podVer");
                dimensionSetCreate.addDimension("errorCode");
                dimensionSetCreate.addDimension(ErrorMessageInfo.KEY);
                AppMonitor.register("slide", "slide_use", measureSetCreate, dimensionSetCreate);
                DimensionSet dimensionSetCreate2 = DimensionSet.create();
                dimensionSetCreate2.addDimension("bizId");
                dimensionSetCreate2.addDimension("digest");
                dimensionSetCreate2.addDimension("errorCode");
                dimensionSetCreate2.addDimension(ErrorMessageInfo.KEY);
                dimensionSetCreate2.addDimension(HttpHeaderConstant.ETAG);
                dimensionSetCreate2.addDimension("appSnapshotVersion");
                dimensionSetCreate2.addDimension("podVer");
                AppMonitor.register("slide", "slide_download", measureSetCreate, dimensionSetCreate2);
                mAppMonitorValid = true;
            } catch (Throwable unused2) {
            }
        }
    }

    @Override // com.taobao.slide.stat.IBizStat
    public void commitUse(BizStatData bizStatData) {
        if (mAppMonitorValid) {
            int i = 0;
            if (bizStatData == null) {
                SLog.m78584e("BizStat", "commitUse statData null", new Object[0]);
                return;
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("bizId", bizStatData.bizId);
            dimensionValueSetCreate.setValue(HttpHeaderConstant.ETAG, bizStatData.etag);
            dimensionValueSetCreate.setValue("podVer", bizStatData.podver);
            dimensionValueSetCreate.setValue("appSnapshotVersion", bizStatData.appSnapshotVersion);
            dimensionValueSetCreate.setValue("digest", bizStatData.digest);
            dimensionValueSetCreate.setValue("errorCode", String.valueOf(bizStatData.code));
            dimensionValueSetCreate.setValue(ErrorMessageInfo.KEY, bizStatData.message);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            HashMap<String, Double> map = bizStatData.extMeasure;
            if (map != null && map.size() > 0) {
                Iterator<String> it = bizStatData.extMeasure.keySet().iterator();
                while (it.hasNext()) {
                    measureValueSetCreate.setValue(defaultMeasureKeys[i], bizStatData.extMeasure.get(it.next()).doubleValue());
                    i++;
                    if (i >= 5) {
                        break;
                    }
                }
            }
            AppMonitor.Stat.commit("slide", "slide_use", dimensionValueSetCreate, measureValueSetCreate);
            customMonitor(bizStatData);
        }
    }

    @Override // com.taobao.slide.stat.IBizStat
    public void commitDownload(BizStatData bizStatData) {
        if (mAppMonitorValid) {
            int i = 0;
            if (bizStatData == null) {
                SLog.m78584e("BizStat", "commitUse statData null", new Object[0]);
                return;
            }
            DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
            dimensionValueSetCreate.setValue("bizId", bizStatData.bizId);
            dimensionValueSetCreate.setValue(HttpHeaderConstant.ETAG, bizStatData.etag);
            dimensionValueSetCreate.setValue("podVer", bizStatData.podver);
            dimensionValueSetCreate.setValue("appSnapshotVersion", bizStatData.appSnapshotVersion);
            dimensionValueSetCreate.setValue("digest", bizStatData.digest);
            dimensionValueSetCreate.setValue("errorCode", String.valueOf(bizStatData.code));
            dimensionValueSetCreate.setValue(ErrorMessageInfo.KEY, bizStatData.message);
            MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
            HashMap<String, Double> map = bizStatData.extMeasure;
            if (map != null && map.size() > 0) {
                Iterator<String> it = bizStatData.extMeasure.keySet().iterator();
                while (it.hasNext()) {
                    measureValueSetCreate.setValue(defaultMeasureKeys[i], bizStatData.extMeasure.get(it.next()).doubleValue());
                    i++;
                    if (i >= 5) {
                        break;
                    }
                }
            }
            AppMonitor.Stat.commit("slide", "slide_download", dimensionValueSetCreate, measureValueSetCreate);
            customMonitor(bizStatData);
        }
    }

    public final void customMonitor(BizStatData bizStatData) {
        if (TextUtils.isEmpty(bizStatData.module) || TextUtils.isEmpty(bizStatData.monitorPoint)) {
            return;
        }
        if (TextUtils.isEmpty(bizStatData.module) || !bizStatData.monitorPoint.equals(customReg.get(bizStatData.module))) {
            DimensionSet dimensionSetCreate = DimensionSet.create();
            dimensionSetCreate.addDimension("bizId");
            dimensionSetCreate.addDimension("digest");
            dimensionSetCreate.addDimension(HttpHeaderConstant.ETAG);
            dimensionSetCreate.addDimension("appSnapshotVersion");
            dimensionSetCreate.addDimension("podVer");
            dimensionSetCreate.addDimension("errorCode");
            dimensionSetCreate.addDimension(ErrorMessageInfo.KEY);
            HashMap<String, String> map = bizStatData.extDimen;
            if (map != null) {
                Iterator<String> it = map.keySet().iterator();
                while (it.hasNext()) {
                    dimensionSetCreate.addDimension(it.next());
                }
            }
            MeasureSet measureSetCreate = MeasureSet.create();
            HashMap<String, Double> map2 = bizStatData.extMeasure;
            if (map2 != null) {
                Iterator<String> it2 = map2.keySet().iterator();
                while (it2.hasNext()) {
                    measureSetCreate.addMeasure(it2.next());
                }
            }
            AppMonitor.register(bizStatData.module, bizStatData.monitorPoint, measureSetCreate, dimensionSetCreate);
            customReg.put(bizStatData.module, bizStatData.monitorPoint);
        }
        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
        dimensionValueSetCreate.setValue("bizId", bizStatData.bizId);
        dimensionValueSetCreate.setValue(HttpHeaderConstant.ETAG, bizStatData.etag);
        dimensionValueSetCreate.setValue("podVer", bizStatData.podver);
        dimensionValueSetCreate.setValue("appSnapshotVersion", bizStatData.appSnapshotVersion);
        dimensionValueSetCreate.setValue("digest", bizStatData.digest);
        dimensionValueSetCreate.setValue("errorCode", String.valueOf(bizStatData.code));
        dimensionValueSetCreate.setValue(ErrorMessageInfo.KEY, bizStatData.message);
        HashMap<String, String> map3 = bizStatData.extDimen;
        if (map3 != null) {
            for (String str : map3.keySet()) {
                dimensionValueSetCreate.setValue(str, bizStatData.extDimen.get(str));
            }
        }
        MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
        HashMap<String, Double> map4 = bizStatData.extMeasure;
        if (map4 != null) {
            for (String str2 : map4.keySet()) {
                measureValueSetCreate.setValue(str2, bizStatData.extMeasure.get(str2).doubleValue());
            }
        }
        AppMonitor.Stat.commit(bizStatData.module, bizStatData.monitorPoint, dimensionValueSetCreate, measureValueSetCreate);
    }
}
