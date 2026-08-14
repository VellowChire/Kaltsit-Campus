package com.alibaba.motu.crashreporter;

import android.content.Context;
import android.os.Build;
import com.alibaba.motu.crashreporter.Propertys;
import com.alibaba.motu.tbrest.SendService;
import com.alibaba.motu.tbrest.utils.AppUtils;
import com.alibaba.motu.tbrest.utils.StringUtils;
import com.p1574uc.crashsdk.export.LogType;
import com.taobao.wireless.security.sdk.securesignature.SecureSignatureDefine;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public final class CrashReport {
    public Context mContext;
    public boolean mCurrentTrigger;
    public Propertys mPropertys = new Propertys();
    public String mReportContent;
    public File mReportFile;
    public String mReportName;
    public String mReportPath;
    public String mReportType;
    public ReporterContext mReporterContext;

    public static String buildReportName(String str, String str2, String str3, long j, String str4, String str5) {
        return "CrashSDK_1.0.0.0__df_df_df_" + str2 + "_" + replaceUnderscore(str3) + "_" + String.valueOf(j) + "_" + AppUtils.getGMT8Time(j) + "_" + StringUtils.defaultString(replaceUnderscore(str4), "df") + "_" + str5 + ".log";
    }

    public static String replaceUnderscore(String str) {
        return str != null ? str.replace("_", "&#95;") : "";
    }

    public static String revertUnderscore(String str) {
        return str != null ? str.replace("&#95;", "_") : "";
    }

    public static String[] parseReportName(String str) {
        if (!StringUtils.isNotBlank(str) || !str.endsWith(".log")) {
            return null;
        }
        String[] strArrSplit = str.split("_");
        if (strArrSplit.length != 12) {
            return null;
        }
        String strReplace = strArrSplit[11].replace(".log", "");
        strArrSplit[11] = strReplace;
        if (LogType.JAVA_TYPE.equals(strReplace) || "native".equals(strArrSplit[11]) || LogType.ANR_TYPE.equals(strArrSplit[11])) {
            return strArrSplit;
        }
        return null;
    }

    public static CrashReport buildCrashReport(Context context, File file, ReporterContext reporterContext, boolean z) {
        String name = file.getName();
        String absolutePath = file.getAbsolutePath();
        String[] reportName = parseReportName(name);
        if (reportName == null) {
            return null;
        }
        CrashReport crashReport = new CrashReport();
        crashReport.mContext = context;
        crashReport.mReporterContext = reporterContext;
        crashReport.mReportFile = file;
        crashReport.mReportName = name;
        crashReport.mReportPath = absolutePath;
        crashReport.mPropertys.add(new Propertys.Property("CRASH_SDK_NAME", reportName[0]));
        crashReport.mPropertys.add(new Propertys.Property("CRASH_SDK_VERSION", reportName[1]));
        crashReport.mPropertys.add(new Propertys.Property("CRASH_SDK_BUILD", reportName[2]));
        crashReport.mPropertys.add(new Propertys.Property("BRAND", reportName[3]));
        crashReport.mPropertys.add(new Propertys.Property("DEVICE_MODEL", reportName[4]));
        crashReport.mPropertys.add(new Propertys.Property("UTDID", reportName[5]));
        crashReport.mPropertys.add(new Propertys.Property("APP_KEY", reportName[6]));
        String strRevertUnderscore = revertUnderscore(reportName[7]);
        try {
            String contextAppVersion = Utils.getContextAppVersion(context);
            if (strRevertUnderscore != null && contextAppVersion != null && contextAppVersion.length() > 0) {
                if (!strRevertUnderscore.equals(contextAppVersion)) {
                    try {
                        SendService.getInstance().updateAppVersion(contextAppVersion);
                        LogUtil.m1939d("crashreporter update appversion:" + contextAppVersion);
                    } catch (Exception unused) {
                    }
                    strRevertUnderscore = contextAppVersion;
                }
            }
        } catch (Exception unused2) {
        }
        crashReport.mPropertys.add(new Propertys.Property("APP_VERSION", strRevertUnderscore));
        crashReport.mPropertys.add(new Propertys.Property("REPORT_CREATE_TIMESTAMP", reportName[8]));
        crashReport.mPropertys.add(new Propertys.Property("REPORT_CREATE_TIME", reportName[9]));
        crashReport.mPropertys.add(new Propertys.Property("REPORT_TAG", revertUnderscore(reportName[10])));
        crashReport.mPropertys.add(new Propertys.Property("REPORT_TYPE", reportName[11]));
        crashReport.mReportType = reportName[11];
        crashReport.mCurrentTrigger = z;
        return crashReport;
    }

    public void extractPropertys() {
        extractPropertys(this.mReporterContext);
    }

    public void extractPropertys(ReporterContext reporterContext) {
        this.mPropertys.add(new Propertys.Property("USERNICK", reporterContext.getPropertyAndSet("USERNICK")));
        this.mPropertys.add(new Propertys.Property("BRAND", Build.BOARD));
        this.mPropertys.add(new Propertys.Property("DEVICE_MODEL", Build.MODEL));
        this.mPropertys.add(new Propertys.Property("UTDID", reporterContext.getPropertyAndSet("UTDID")));
        this.mPropertys.add(new Propertys.Property(SecureSignatureDefine.SG_KEY_SIGN_IMEI, reporterContext.getPropertyAndSet(SecureSignatureDefine.SG_KEY_SIGN_IMEI)));
        this.mPropertys.add(new Propertys.Property(SecureSignatureDefine.SG_KEY_SIGN_IMSI, reporterContext.getPropertyAndSet(SecureSignatureDefine.SG_KEY_SIGN_IMSI)));
        this.mPropertys.add(new Propertys.Property("DEVICE_ID", reporterContext.getPropertyAndSet("DEVICE_ID")));
        this.mPropertys.add(new Propertys.Property("CHANNEL", reporterContext.getProperty("CHANNEL")));
        this.mPropertys.add(new Propertys.Property("APP_ID", reporterContext.getProperty("APP_ID")));
    }

    public void deleteReportFile() {
        File file = this.mReportFile;
        if (file != null) {
            file.delete();
        }
    }

    public String getReportContent() {
        if (StringUtils.isBlank(this.mReportContent)) {
            this.mReportContent = AppUtils.readFully(this.mReportFile);
            try {
                TLogAdapter.log("CrashReport", this.mReportType, "crash happened last time");
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return this.mReportContent;
    }

    public boolean isComplete() {
        if (StringUtils.isBlank(this.mReportContent)) {
            this.mReportContent = getReportContent();
        }
        if (StringUtils.isNotBlank(this.mReportContent)) {
            return this.mReportContent.trim().contains("log end:");
        }
        return false;
    }
}
