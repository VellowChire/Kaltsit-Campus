package com.taobao.android.weex_framework;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.mtl.appmonitor.AppMonitor;
import com.taobao.android.riverlogger.inspector.Inspector;
import com.taobao.android.weex_framework.MUSInstanceConfig;
import com.taobao.android.weex_framework.monitor.MUSMonitor;
import com.taobao.android.weex_framework.util.MUSLog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSAppMonitor {
    public static final String ALIMUISE_SDK_VERSION = "alimuise_sdk_version";
    public static final String BUNDLE_URL = "bundle_url";
    public static final String BYTECODE = "bytecode";
    public static final String ERROR_MSG = "error_msg";
    public static final String LOG_TAG = "[Monitor]";
    public static final String MODULE = "MUSAppMonitor";
    public static final String MUISE_SDK_VERSION = "muise_sdk_version";
    public static final String PAGE_NAME = "page_name";
    private static final String POINT_AVAILABLE = "available";
    private static final String POINT_AVAILABLE_ERROR = "available_error";
    private static final String POINT_DOWNLOAD = "download";
    private static final String POINT_DOWNLOAD_ERROR = "download_error";
    public static final String SCRIPT_URL = "script_url";
    public static final String SVERSION = "sversion";
    public static final String T_ITEM_TYPE = "t_item_type";

    public static class AvailErrorCode {
        public static final String CUSTOM_ERROR = "1008";
        public static final String DOWNGRADE = "1004";
        public static final String FATAL_ERROR = "1006";
        public static final String JSLOG_ERROR = "1007";
        public static final String JS_ERROR = "1005";
        public static final String NATIVE_ERROR = "1010";
        public static final String PAGE_DOWNGRADE = "1009";
        public static final String PREPARE_ERROR = "1001";
        public static final String REFRESH_ERROR = "1003";
        public static final String RENDER_ERROR = "1002";
        public static final String TEMPLATE_ERROR = "1000";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface AvailErrorCodeType {
    }

    public static class AvailTemplateErrorMsg {
        public static final String NOT_DOWNLOAD = "not download";
        public static final String NO_TEMPLATE_FROM_SERVER = "no template from server";
        public static final String TEMPLATE_INVALID = "template invalid";
    }

    public static class DownloadErrorCode {
        public static final String CACHE_HIT = "2001";
        public static final String DOWNLOAD_ERROR = "2000";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface DownloadErrorCodeType {
    }

    public static void reportDownloadSuccess(@Nullable MUSMonitorInfo mUSMonitorInfo) {
        if (mUSMonitorInfo == null || !mUSMonitorInfo.isLocalReplace()) {
            String string = (mUSMonitorInfo == null ? new JSONObject() : mUSMonitorInfo.generateArgs()).toString();
            if (Inspector.connected()) {
                return;
            }
            try {
                AppMonitor.Alarm.commitSuccess("MUSAppMonitor", "download", string);
            } catch (Throwable unused) {
                MUSLog.m78525e(LOG_TAG, "AppMonitor not found");
            }
        }
    }

    public static void reportAvailableSuccess(@Nullable MUSMonitorInfo mUSMonitorInfo) {
        if (mUSMonitorInfo == null || !mUSMonitorInfo.isLocalReplace()) {
            String string = (mUSMonitorInfo == null ? new JSONObject() : mUSMonitorInfo.generateArgs()).toString();
            if (Inspector.connected()) {
                return;
            }
            try {
                AppMonitor.Alarm.commitSuccess("MUSAppMonitor", POINT_AVAILABLE, string);
            } catch (Throwable unused) {
                MUSLog.m78525e(LOG_TAG, "AppMonitor not found");
            }
        }
    }

    public static void reportAvailableTemplateError(@Nullable MUSMonitorInfo mUSMonitorInfo, String str) {
        reportAvailableFailed(mUSMonitorInfo, AvailErrorCode.TEMPLATE_ERROR, str);
    }

    public static void reportAvailableDowngradeToNative(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        reportAvailableFailed(mUSMonitorInfo, "1004", "downgrade to: " + str + ", reason: " + str2);
    }

    public static void reportAvailableDowngradeToH5(@Nullable MUSMonitorInfo mUSMonitorInfo) {
        reportAvailableFailed(mUSMonitorInfo, AvailErrorCode.PAGE_DOWNGRADE, "downgrade to h5");
    }

    public static void reportAvailableDowngradeUsePreBuild(@Nullable MUSMonitorInfo mUSMonitorInfo, String str) {
        if (mUSMonitorInfo == null || !mUSMonitorInfo.isLocalReplace()) {
            reportAvailableFailedInternal(mUSMonitorInfo == null ? new JSONObject() : mUSMonitorInfo.generateArgs(true), "1004", "downgrade to prebuild, reason: " + str, MUSInstanceConfig.MUSRenderType.MUSRenderTypeUnicorn == mUSMonitorInfo.getRenderType());
        }
    }

    public static void reportRenderError(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        reportAvailableFailed(mUSMonitorInfo, "1002", String.format("code: %s, error: %s", str, str2));
    }

    public static void reportRefreshError(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        reportAvailableFailed(mUSMonitorInfo, "1003", String.format("code: %s, error: %s", str, str2));
    }

    public static void reportJSError(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        reportAvailableFailed(mUSMonitorInfo, "1005", String.format("code: %s, error: %s", str, str2));
    }

    public static void reportFatalError(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        reportAvailableFailed(mUSMonitorInfo, "1006", String.format("code: %s, error: %s", str, str2));
    }

    public static void reportJSLogError(@Nullable MUSMonitorInfo mUSMonitorInfo, String str) {
        reportAvailableFailed(mUSMonitorInfo, AvailErrorCode.JSLOG_ERROR, str);
    }

    public static void reportCustomError(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        reportAvailableFailed(mUSMonitorInfo, AvailErrorCode.CUSTOM_ERROR, String.format("code: %s, error: %s", str, str2));
    }

    public static void reportAvailableFailed(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        if (mUSMonitorInfo == null || !mUSMonitorInfo.isLocalReplace()) {
            reportAvailableFailedInternal(mUSMonitorInfo == null ? new JSONObject() : mUSMonitorInfo.generateArgs(), str, str2, MUSInstanceConfig.MUSRenderType.MUSRenderTypeUnicorn == mUSMonitorInfo.getRenderType());
        }
    }

    private static void reportAvailableFailedInternal(JSONObject jSONObject, String str, String str2, boolean z) {
        if (str2.length() > 1024) {
            str2 = str2.substring(0, 1024);
        }
        jSONObject.put(ERROR_MSG, (Object) str2);
        if (Inspector.connected()) {
            return;
        }
        try {
            AppMonitor.Alarm.commitFail("MUSAppMonitor", POINT_AVAILABLE_ERROR, jSONObject.toString(), str, "");
        } catch (Throwable unused) {
            MUSLog.m78525e(LOG_TAG, "AppMonitor not found");
        }
    }

    public static void reportDownloadFailed(@Nullable MUSMonitorInfo mUSMonitorInfo, String str, String str2) {
        if (mUSMonitorInfo == null || !mUSMonitorInfo.isLocalReplace()) {
            JSONObject jSONObject = mUSMonitorInfo == null ? new JSONObject() : mUSMonitorInfo.generateArgs();
            if (str2.length() > 1024) {
                str2 = str2.substring(0, 1024);
            }
            jSONObject.put(ERROR_MSG, (Object) str2);
            if (Inspector.connected()) {
                return;
            }
            try {
                AppMonitor.Alarm.commitFail("MUSAppMonitor", POINT_DOWNLOAD_ERROR, jSONObject.toString(), str, "");
            } catch (Throwable unused) {
                MUSLog.m78525e(LOG_TAG, "AppMonitor not found");
            }
        }
    }

    public static void reportDownloadTime(@Nullable MUSMonitorInfo mUSMonitorInfo, long j) {
        if (mUSMonitorInfo == null) {
            return;
        }
        MUSMonitor.reportDownloadTime(mUSMonitorInfo, j);
    }

    public static void reportMonitorError(@Nullable MUSMonitorInfo mUSMonitorInfo) {
        if (mUSMonitorInfo == null || mUSMonitorInfo.isLocalReplace() || Inspector.connected()) {
            return;
        }
        JSONObject jSONObjectGenerateArgs = mUSMonitorInfo.generateArgs();
        String activityInfo = mUSMonitorInfo.getActivityInfo();
        if (TextUtils.isEmpty(activityInfo)) {
            activityInfo = "No activity info";
        }
        jSONObjectGenerateArgs.put(ERROR_MSG, (Object) activityInfo);
        try {
            AppMonitor.Alarm.commitFail("MUSAppMonitor", "monitor_error", jSONObjectGenerateArgs.toString(), activityInfo, "");
        } catch (Throwable unused) {
            MUSLog.m78525e(LOG_TAG, "AppMonitor not found");
        }
    }
}
