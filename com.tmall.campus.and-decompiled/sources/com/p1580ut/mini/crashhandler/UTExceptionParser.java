package com.p1580ut.mini.crashhandler;

import android.text.TextUtils;
import com.alibaba.analytics.utils.MD5Utils;
import java.io.PrintWriter;
import java.io.StringWriter;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class UTExceptionParser {
    /* JADX WARN: Removed duplicated region for block: B:21:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static UTExceptionItem parse(Throwable th) {
        String strReplaceAll;
        int iIndexOf;
        if (th == null) {
            return null;
        }
        UTExceptionItem uTExceptionItem = new UTExceptionItem();
        Throwable cause = th.getCause();
        if (cause == null) {
            cause = th;
        }
        StackTraceElement[] stackTrace = cause.getStackTrace();
        if (stackTrace.length > 0 && stackTrace[0] != null) {
            String string = cause.toString();
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            try {
                try {
                    th.printStackTrace(printWriter);
                    strReplaceAll = stringWriter.toString();
                    try {
                        printWriter.close();
                        stringWriter.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    strReplaceAll = "";
                    iIndexOf = string.indexOf("}:");
                    if (iIndexOf > 0) {
                    }
                    uTExceptionItem.setExpName(string);
                    if (!TextUtils.isEmpty(strReplaceAll)) {
                    }
                    uTExceptionItem.setCrashDetail(strReplaceAll);
                    uTExceptionItem.setMd5(MD5Utils.getMd5Hex(strReplaceAll.getBytes()));
                    if (strReplaceAll.contains("com.taobao.statistic")) {
                        uTExceptionItem.setmCrashedByUT(true);
                    }
                    return uTExceptionItem;
                }
            } catch (Exception unused3) {
                printWriter.close();
                stringWriter.close();
                strReplaceAll = "";
                iIndexOf = string.indexOf("}:");
                if (iIndexOf > 0) {
                }
                uTExceptionItem.setExpName(string);
                if (!TextUtils.isEmpty(strReplaceAll)) {
                }
                uTExceptionItem.setCrashDetail(strReplaceAll);
                uTExceptionItem.setMd5(MD5Utils.getMd5Hex(strReplaceAll.getBytes()));
                if (strReplaceAll.contains("com.taobao.statistic")) {
                }
                return uTExceptionItem;
            } catch (Throwable th2) {
                try {
                    printWriter.close();
                    stringWriter.close();
                } catch (Exception unused4) {
                }
                throw th2;
            }
            iIndexOf = string.indexOf("}:");
            if (iIndexOf > 0) {
                string = string.substring(iIndexOf + 2).trim();
            } else {
                int iIndexOf2 = string.indexOf(SymbolExpUtil.SYMBOL_COLON);
                if (iIndexOf2 > 0) {
                    string = string.substring(0, iIndexOf2);
                }
            }
            uTExceptionItem.setExpName(string);
            if (!TextUtils.isEmpty(strReplaceAll)) {
                strReplaceAll = strReplaceAll.replaceAll("\n", "++");
            }
            uTExceptionItem.setCrashDetail(strReplaceAll);
            uTExceptionItem.setMd5(MD5Utils.getMd5Hex(strReplaceAll.getBytes()));
            if (strReplaceAll.contains("com.taobao.statistic") || strReplaceAll.contains("com.ut") || strReplaceAll.contains("org.usertrack")) {
                uTExceptionItem.setmCrashedByUT(true);
            } else {
                uTExceptionItem.setmCrashedByUT(false);
            }
        }
        return uTExceptionItem;
    }

    public static class UTExceptionItem {
        String mExpName = null;
        String mMd5 = null;
        String mCrashDetail = null;
        boolean mCrashedByUT = false;

        public String getExpName() {
            return this.mExpName;
        }

        public void setExpName(String str) {
            this.mExpName = str;
        }

        public String getMd5() {
            return this.mMd5;
        }

        public void setMd5(String str) {
            this.mMd5 = str;
        }

        public String getCrashDetail() {
            return this.mCrashDetail;
        }

        public void setCrashDetail(String str) {
            this.mCrashDetail = str;
        }

        public boolean isCrashedByUT() {
            return this.mCrashedByUT;
        }

        public void setmCrashedByUT(boolean z) {
            this.mCrashedByUT = z;
        }
    }
}
