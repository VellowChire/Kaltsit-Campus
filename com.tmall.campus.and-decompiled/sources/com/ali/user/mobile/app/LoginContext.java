package com.ali.user.mobile.app;

import android.os.Build;
import android.text.TextUtils;
import com.ali.user.mobile.callback.DataCallback;
import com.ali.user.mobile.info.AppInfo;
import com.ali.user.mobile.model.LoginParam;
import com.ali.user.mobile.utils.FileUtil;

/* JADX INFO: loaded from: classes.dex */
public class LoginContext {
    public static boolean NEED_ACCS_LOGIN = false;
    public static boolean enableDebugTools = false;
    public static int launchTime = -1;
    public static String loginUIType;
    public static String mFrom;
    public static LoginParam sCurrentLoginParam;
    public static DataCallback sMtopContextCallback;
    public static String traceid;

    public static String getTraceId() {
        if (TextUtils.isEmpty(traceid)) {
            traceid = AppInfo.getInstance().getUtdid() + "_" + (System.currentTimeMillis() / 1000) + "_" + Build.BRAND;
        }
        return traceid;
    }

    public static int getLaunchTimes() {
        if (launchTime == -1) {
            launchTime = FileUtil.getLaunchTimes();
        }
        return launchTime;
    }
}
