package com.taobao.android.weex_ability.page;

import android.net.Uri;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.alibaba.mtl.appmonitor.model.DimensionSet;
import com.alibaba.mtl.appmonitor.model.DimensionValueSet;
import com.alibaba.mtl.appmonitor.model.MeasureSet;
import com.alibaba.mtl.appmonitor.model.MeasureValueSet;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.accs.utl.UTMini;
import java.net.URLEncoder;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class MuisePageLogUtil {
    private static final String DIMENSION_PATH = "path";
    private static final String MEASURE_DOWNLOAD = "download_wlm";
    private static final String MEASURE_FULL = "full_time";
    private static final String MODULE_NAME = "muise_asr_page";
    private static final String POINT_NAME = "page";
    private static boolean sInit = false;

    public static void report(long j, double d, String str) {
        register();
        AppMonitor.Stat.commit(MODULE_NAME, "page", getDimension(str), getMeasure(j, d));
    }

    private static MeasureValueSet getMeasure(long j, double d) {
        MeasureValueSet measureValueSetCreate = MeasureValueSet.create();
        measureValueSetCreate.setValue(MEASURE_DOWNLOAD, d);
        measureValueSetCreate.setValue(MEASURE_FULL, j);
        return measureValueSetCreate;
    }

    private static DimensionValueSet getDimension(String str) {
        DimensionValueSet dimensionValueSetCreate = DimensionValueSet.create();
        dimensionValueSetCreate.setValue("path", str);
        return dimensionValueSetCreate;
    }

    private static void register() {
        if (sInit) {
            return;
        }
        sInit = true;
        AppMonitor.register(MODULE_NAME, "page", getMeasureSet(), getDimensionSet(), true);
    }

    private static MeasureSet getMeasureSet() {
        MeasureSet measureSetCreate = MeasureSet.create();
        measureSetCreate.addMeasure(MEASURE_DOWNLOAD);
        measureSetCreate.addMeasure(MEASURE_FULL);
        return measureSetCreate;
    }

    private static DimensionSet getDimensionSet() {
        DimensionSet dimensionSetCreate = DimensionSet.create();
        dimensionSetCreate.addDimension("path");
        return dimensionSetCreate;
    }

    public static void reportError(String str, String str2) {
        HashMap map = new HashMap();
        map.put("name", "MusError");
        map.put("message", str2);
        map.put("type", "error");
        map.put("sampling", "1");
        map.put("native", "1");
        try {
            String string = Uri.parse(str).toString();
            int iIndexOf = string.indexOf(63);
            if (iIndexOf < 0) {
                iIndexOf = string.indexOf(35);
            }
            if (iIndexOf > 0) {
                string = string.substring(0, iIndexOf);
            }
            try {
                string = URLEncoder.encode(string, "UTF-8");
            } catch (Exception e) {
                e.printStackTrace();
            }
            map.put("url", string + "/muise_page_error");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(str, UTMini.EVENTID_AGOO, "/jstracker.3", "", "", map).build());
    }
}
