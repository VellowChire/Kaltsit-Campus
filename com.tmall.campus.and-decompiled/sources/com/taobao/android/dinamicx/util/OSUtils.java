package com.taobao.android.dinamicx.util;

import android.os.Build;
import android.text.TextUtils;
import com.taobao.android.dinamicx.exception.DXExceptionUtil;
import com.taobao.android.dinamicx.log.DXLog;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes6.dex */
public class OSUtils {
    private static final String KEY_MIUI_VERSION_CODE = "ro.miui.ui.version.code";
    private static final String KEY_MIUI_VERSION_NAME = "ro.miui.ui.version.name";
    private static final String KEY_VERSION_CODE_TIME = "ro.miui.version.code_time";
    private static final String TAG = "OSUtils";

    private OSUtils() {
    }

    public static boolean isMiui() {
        return (TextUtils.isEmpty(getSystemProperty(KEY_MIUI_VERSION_NAME)) && getMiuiVersionCode() == -1) ? false : true;
    }

    public static boolean isXiaomi() {
        return "Xiaomi".equals(Build.MANUFACTURER);
    }

    public static String getRomVersionName() {
        if (isXiaomi()) {
            return getSystemProperty(KEY_MIUI_VERSION_NAME);
        }
        return "";
    }

    public static int getMiuiVersionCode() throws Throwable {
        String systemProperty = getSystemProperty(KEY_MIUI_VERSION_CODE);
        if (TextUtils.isEmpty(systemProperty)) {
            return -1;
        }
        try {
            return Integer.parseInt(systemProperty) + 2;
        } catch (Exception e) {
            DXLog.m78474e(TAG, String.format("get MIUI version code failed: %s", systemProperty), e);
            return -1;
        }
    }

    public static String getMiuiVersionIncremental() {
        return Build.VERSION.INCREMENTAL;
    }

    public static String getSystemModel() {
        return Build.MODEL;
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public static String getRomName() {
        if (isMiui()) {
            return "MIUI";
        }
        return "OTHER";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String getSystemProperty(String str) throws Throwable {
        BufferedReader bufferedReader;
        String line = null;
        line = null;
        line = null;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                try {
                    try {
                        line = bufferedReader.readLine();
                        bufferedReader.close();
                    } catch (Exception e) {
                        e = e;
                        DXExceptionUtil.printStack(e);
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return line;
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException e2) {
                            DXExceptionUtil.printStack(e2);
                        }
                    }
                    throw th;
                }
            } catch (IOException e3) {
                DXExceptionUtil.printStack(e3);
            }
        } catch (Exception e4) {
            e = e4;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedReader2 != null) {
            }
            throw th;
        }
        return line;
    }
}
