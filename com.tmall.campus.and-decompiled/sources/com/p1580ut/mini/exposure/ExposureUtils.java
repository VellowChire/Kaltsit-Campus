package com.p1580ut.mini.exposure;

import android.text.TextUtils;
import android.view.View;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes8.dex */
public class ExposureUtils {
    static final String UT_EXPOSURE_SPM_A = "x-spm-a";
    static final String UT_EXPOSURE_SPM_B = "x-spm-b";
    static final String UT_EXPOSURE_SPM_C = "x-spm-c";
    static final String UT_EXPOSURE_SPM_D = "x-spm-d";
    protected static final String UT_EXPROSURE_ARGS = "UT_EXPROSURE_ARGS";
    protected static final String UT_EXPROSURE_BLOCK = "UT_EXPROSURE_BLOCK";
    protected static final String UT_EXPROSURE_VIEWID = "UT_EXPROSURE_VIEWID";
    public static final int ut_exposure_data_spm = -17006;
    public static final int ut_exposure_root_spm = -17005;
    public static final int ut_exprosure_common_info_tag = -17003;
    public static final int ut_exprosure_ignore_tag = -17004;
    public static final int ut_exprosure_tag = -17001;
    public static final int ut_exprosure_tag_for_weex = -17002;
    private static final int ut_exprosure_viewgroup_tag = -17007;

    public static void setExposure(View view, String str, String str2, Map<String, String> map) {
        if (view == null) {
            ExpLogger.m83312w(null, "error,view is null");
            return;
        }
        if (TextUtils.isEmpty(str)) {
            ExpLogger.m83312w(null, "error,block is empty");
            return;
        }
        if (TextUtils.isEmpty(str2)) {
            ExpLogger.m83312w(null, "error,viewId is empty");
            return;
        }
        HashMap map2 = new HashMap();
        map2.put(UT_EXPROSURE_BLOCK, str);
        map2.put(UT_EXPROSURE_VIEWID, str2);
        if (map != null) {
            map2.put(UT_EXPROSURE_ARGS, map);
        }
        view.setTag(ut_exprosure_tag, map2);
    }

    public static void setExposureSpmAB(View view, String str, String str2) {
        if (view == null) {
            ExpLogger.m83312w(null, "error,view is null");
            return;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            ExpLogger.m83312w(null, "spmA or spmB is empty");
            return;
        }
        HashMap map = new HashMap();
        map.put(UT_EXPOSURE_SPM_A, str);
        map.put(UT_EXPOSURE_SPM_B, str2);
        view.setTag(ut_exposure_root_spm, map);
    }

    public static void setExposureSpmCD(View view, String str, String str2) {
        if (view == null) {
            ExpLogger.m83312w(null, "error,view is null");
            return;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            ExpLogger.m83312w(null, "spmC or spmD is empty");
            return;
        }
        HashMap map = new HashMap();
        map.put(UT_EXPOSURE_SPM_C, str);
        map.put(UT_EXPOSURE_SPM_D, str2);
        view.setTag(ut_exposure_data_spm, map);
    }

    public static void clearExposureForWeex(View view) {
        if (view == null) {
            ExpLogger.m83312w(null, "error,view is null");
        } else {
            view.setTag(ut_exprosure_tag_for_weex, null);
        }
    }

    public static void setExposureForWeex(View view) {
        if (view == null) {
            ExpLogger.m83312w(null, "error,view is null");
        } else {
            view.setTag(ut_exprosure_tag_for_weex, "auto");
        }
    }

    public static boolean isExposureViewForWeex(View view) {
        return (view == null || view.getTag(ut_exprosure_tag_for_weex) == null) ? false : true;
    }

    public static boolean isExposureView(View view) {
        return (view == null || view.getTag(ut_exprosure_tag) == null) ? false : true;
    }

    public static boolean isIngoneExposureView(View view) {
        return (view == null || view.getTag(ut_exprosure_ignore_tag) == null) ? false : true;
    }

    public static void setIgnoreTagForExposureView(View view) {
        if (view != null) {
            view.setTag(ut_exprosure_ignore_tag, "user");
        }
    }

    public static void clearIgnoreTagForExposureView(View view) {
        if (view != null) {
            view.setTag(ut_exprosure_ignore_tag, null);
        }
    }

    public static boolean isViewGroupExposureView(View view) {
        return (view == null || view.getTag(ut_exprosure_viewgroup_tag) == null) ? false : true;
    }

    public static void setViewGroupTagForExposureView(View view) {
        if (view != null) {
            view.setTag(ut_exprosure_viewgroup_tag, "1");
        }
    }

    public static void clearViewGroupTagForExposureView(View view) {
        if (view != null) {
            view.setTag(ut_exprosure_viewgroup_tag, null);
        }
    }
}
