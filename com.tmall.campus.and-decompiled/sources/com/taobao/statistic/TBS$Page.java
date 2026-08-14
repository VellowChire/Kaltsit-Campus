package com.taobao.statistic;

import com.alibaba.analytics.core.model.LogField;
import com.alibaba.analytics.utils.StringUtils;
import com.alipay.mobile.bqcscanservice.BQCCameraParam;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTConstants;
import com.p1580ut.mini.UTPageHitHelper;
import java.util.HashMap;
import java.util.Properties;

/* JADX INFO: loaded from: classes6.dex */
public class TBS$Page {
    @Deprecated
    public static void create(String str) {
    }

    @Deprecated
    public static void create(String str, String str2) {
    }

    @Deprecated
    public static void destroy(String str) {
    }

    @Deprecated
    public static void enter(String str) {
    }

    @Deprecated
    public static void enterWithPageName(String str, String str2) {
    }

    @Deprecated
    public static void goBack() {
    }

    @Deprecated
    public static void leave(String str) {
    }

    @Deprecated
    public static void updatePageName(String str, String str2) {
    }

    @Deprecated
    public static void updatePageProperties(String str, Properties properties) {
    }

    public static void ctrlClicked(EnumC20870CT enumC20870CT, String str) {
        _commitCtrlEvent(null, 2101, enumC20870CT, str, 0, new String[0]);
    }

    public static String _getCurPageName() {
        String currentPageName = UTPageHitHelper.getInstance().getCurrentPageName();
        if (currentPageName == null || currentPageName.startsWith("Page_")) {
            return currentPageName;
        }
        return "Page_" + currentPageName;
    }

    public static String _calPageName(String str) {
        if (str == null || str.startsWith("Page_")) {
            return str;
        }
        return "Page_" + str;
    }

    public static String _calControlName(String str, EnumC20870CT enumC20870CT, String str2) {
        if (str == null || str2 == null) {
            return null;
        }
        if (!str.startsWith("Page_")) {
            str = "Page_" + str;
        }
        return str + "_" + enumC20870CT.toString() + "-" + str2;
    }

    public static void _commitCtrlEvent(String str, int i, EnumC20870CT enumC20870CT, String str2, int i2, String... strArr) {
        String str_calPageName;
        if (str == null) {
            str_calPageName = _getCurPageName();
        } else {
            str_calPageName = _calPageName(str);
        }
        if (StringUtils.isEmpty(str_calPageName)) {
            return;
        }
        String str_calControlName = _calControlName(str_calPageName, enumC20870CT, str2);
        if (StringUtils.isEmpty(str_calControlName)) {
            return;
        }
        String str_convertStringAToKVSString = TBS$Ext._convertStringAToKVSString(strArr);
        HashMap map = new HashMap();
        map.put(LogField.PAGE.toString(), str_calPageName);
        map.put(LogField.EVENTID.toString(), "" + i);
        map.put(LogField.ARG1.toString(), str_calControlName);
        map.put(UTConstants.PrivateLogFields.FLAG_BUILD_MAP_BY_UT, BQCCameraParam.VALUE_YES);
        map.put("ut_tbs", "1");
        if (i == 2102) {
            map.put(LogField.ARG3.toString(), "" + i2);
        }
        if (str_convertStringAToKVSString != null) {
            map.put(LogField.ARGS.toString(), str_convertStringAToKVSString);
        }
        UTAnalytics.getInstance().getDefaultTracker().send(map);
    }

    public static void buttonClicked(String str) {
        ctrlClicked(EnumC20870CT.Button, str);
    }

    public static void ctrlLongClicked(EnumC20870CT enumC20870CT, String str) {
        _commitCtrlEvent(null, 2103, enumC20870CT, str, 0, new String[0]);
    }

    public static void itemSelected(EnumC20870CT enumC20870CT, String str, int i) {
        _commitCtrlEvent(null, 2102, enumC20870CT, str, i, new String[0]);
    }
}
