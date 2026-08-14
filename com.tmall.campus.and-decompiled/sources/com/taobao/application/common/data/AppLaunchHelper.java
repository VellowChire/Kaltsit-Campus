package com.taobao.application.common.data;

import android.content.SharedPreferences;
import com.taobao.monitor.impl.common.Global;

/* JADX INFO: loaded from: classes6.dex */
public class AppLaunchHelper extends AbstractHelper {
    public void setLastProcessTime(long j) {
        this.preferences.putLong("lastStartProcessTime", j);
    }

    public void setStartProcessSystemTime(long j) {
        this.preferences.putLong("startProcessSystemTime", j);
        setLastLaunchTime(j);
    }

    public void setStartProcessSystemClockTime(long j) {
        this.preferences.putLong("startProcessSystemClockTime", j);
    }

    public void setStartAppOnCreateSystemTime(long j) {
        this.preferences.putLong("startAppOnCreateSystemTime", j);
    }

    public void setStartAppOnCreateSystemClockTime(long j) {
        this.preferences.putLong("startAppOnCreateSystemClockTime", j);
    }

    public void setIsFullNewInstall(boolean z) {
        this.preferences.putBoolean("isFullNewInstall", z);
    }

    public void setIsFirstLaunch(boolean z) {
        this.preferences.putBoolean("isFirstLaunch", z);
    }

    public void setLaunchType(String str) {
        if ("WARM".equals(str)) {
            str = "HOT";
        }
        this.preferences.putString("launchType", str);
    }

    public static void setLastLaunchTime(long j) {
        SharedPreferences.Editor editorEdit = Global.instance().getSp().edit();
        editorEdit.putLong("lastStartProcessTime", j);
        editorEdit.apply();
    }
}
