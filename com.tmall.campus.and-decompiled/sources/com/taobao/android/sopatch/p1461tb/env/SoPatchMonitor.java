package com.taobao.android.sopatch.p1461tb.env;

import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.taobao.accs.common.Constants;
import com.taobao.android.weex_framework.MUSAppMonitor;
import com.taobao.tao.log.statistics.TLogEventConst;

/* JADX INFO: loaded from: classes6.dex */
public class SoPatchMonitor {
    private static final String MODULE = "update_sopatch";
    private static final String MODULE_POINT = "sopatch";

    static {
        AppMonitor.register(MODULE, MODULE_POINT, MeasureSet.create(), DimensionSet.create().addDimension("toVersion").addDimension(Constants.KEY_MODE).addDimension(TLogEventConst.PARAM_UPLOAD_STAGE).addDimension("cost").addDimension("success").addDimension("error_code").addDimension(MUSAppMonitor.ERROR_MSG));
    }

    public static void commit(boolean z, String str, String str2, long j, int i, String str3, long j2) {
        AppMonitor.Stat.commit(MODULE, MODULE_POINT, DimensionValueSet.create().setValue("toVersion", String.valueOf(j2)).setValue(TLogEventConst.PARAM_UPLOAD_STAGE, str2).setValue(Constants.KEY_MODE, str).setValue("cost", String.valueOf(j)).setValue("success", z ? "true" : "false").setValue("error_code", String.valueOf(i)).setValue(MUSAppMonitor.ERROR_MSG, str3), MeasureValueSet.create());
    }
}
