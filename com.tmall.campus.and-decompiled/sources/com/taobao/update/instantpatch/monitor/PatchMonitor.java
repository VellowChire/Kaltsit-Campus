package com.taobao.update.instantpatch.monitor;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.tao.log.statistics.TLogEventConst;
import com.taobao.update.instantpatch.InstantPatchUpdater;

/* JADX INFO: loaded from: classes7.dex */
public class PatchMonitor {
    public static Context context;
    public static SharedPreferences preferences;

    static {
        AppMonitor.register("update_instantpatch", "instantpatch", MeasureSet.create(), DimensionSet.create().addDimension("toVersion").addDimension(TLogEventConst.PARAM_UPLOAD_STAGE).addDimension("cost").addDimension("success").addDimension("error_code").addDimension(MUSAppMonitor.ERROR_MSG));
        Context context2 = InstantPatchUpdater.instance().getContext();
        context = context2;
        preferences = context2.getSharedPreferences("instantpatch", 0);
    }

    public static void stat(boolean z, String str, long j, int i, String str2, long j2) {
        AppMonitor.Stat.commit("update_instantpatch", "instantpatch", DimensionValueSet.create().setValue("toVersion", String.valueOf(j2)).setValue(TLogEventConst.PARAM_UPLOAD_STAGE, str).setValue("cost", String.valueOf(j)).setValue("success", z ? "true" : "false").setValue("error_code", String.valueOf(i)).setValue(MUSAppMonitor.ERROR_MSG, str2), MeasureValueSet.create());
    }
}
