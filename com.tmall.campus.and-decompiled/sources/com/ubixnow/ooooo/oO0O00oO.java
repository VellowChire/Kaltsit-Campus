package com.ubixnow.ooooo;

import android.os.Process;
import android.text.TextUtils;
import com.ubix.ssp.BuildConfig;
import com.ubixnow.ooooo.o0OO000;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.lang.Thread;
import java.util.Iterator;
import org.android.agoo.common.AgooConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: UbixDataExceptionHandler.java */
/* JADX INFO: loaded from: classes8.dex */
public class oO0O00oO implements Thread.UncaughtExceptionHandler {
    private static final int OooO00o = 500;
    private static oO0O00oO OooO0O0 = null;
    private static boolean OooO0OO = false;
    private Thread.UncaughtExceptionHandler OooO0Oo;

    private oO0O00oO() {
        if (!(Thread.getDefaultUncaughtExceptionHandler() instanceof oO0O00oO)) {
            this.OooO0Oo = Thread.getDefaultUncaughtExceptionHandler();
        }
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static void OooO00o() {
        OooO0OO = true;
    }

    public static synchronized void OooO0O0() {
        if (OooO0O0 == null) {
            o0OO000.o000oOoO.OooOOO.add(BuildConfig.LIBRARY_PACKAGE_NAME);
            o0OO000.o000oOoO.OooOOO.add("com.ubixnow");
            o0OO000.o000oOoO.OooOOOO.put("com.bytedance", "17");
            o0OO000.o000oOoO.OooOOOO.put("com.ss", "17");
            o0OO000.o000oOoO.OooOOOO.put("com.bykv", "17");
            o0OO000.o000oOoO.OooOOOO.put("com.byted", "17");
            o0OO000.o000oOoO.OooOOOO.put("com.qq.e", "2");
            o0OO000.o000oOoO.OooOOOO.put("com.kwad", "3");
            o0OO000.o000oOoO.OooOOOO.put("com.kuaishou", "3");
            o0OO000.o000oOoO.OooOOOO.put("com.kwai", "3");
            o0OO000.o000oOoO.OooOOOO.put("com.yxcorp", "3");
            o0OO000.o000oOoO.OooOOOO.put("com.jd", "4");
            o0OO000.o000oOoO.OooOOOO.put(BuildConfig.LIBRARY_PACKAGE_NAME, "5");
            o0OO000.o000oOoO.OooOOOO.put("com.baidu.mobads", "6");
            o0OO000.o000oOoO.OooOOOO.put("qm.qm", AgooConstants.REPORT_DUPLICATE_FAIL);
            o0OO000.o000oOoO.OooOOOO.put("com.inno", AgooConstants.REPORT_DUPLICATE_FAIL);
            o0OO000.o000oOoO.OooOOOO.put("com.qumeng", AgooConstants.REPORT_DUPLICATE_FAIL);
            o0OO000.o000oOoO.OooOOOO.put("com.jifen", AgooConstants.REPORT_DUPLICATE_FAIL);
            o0OO000.o000oOoO.OooOOOO.put("com.ptg", AgooConstants.REPORT_NOT_ENCRYPT);
            o0OO000.o000oOoO.OooOOOO.put("com.fo.compat", AgooConstants.REPORT_NOT_ENCRYPT);
            o0OO000.o000oOoO.OooOOOO.put("com.oOoo", AgooConstants.REPORT_NOT_ENCRYPT);
            o0OO000.o000oOoO.OooOOOO.put("com.example.ptgapi", AgooConstants.REPORT_NOT_ENCRYPT);
            o0OO000.o000oOoO.OooOOOO.put("com.beizi", "10");
            o0OO000.o000oOoO.OooOOOO.put("com.octopus.ad", "25");
            o0OO000.o000oOoO.OooOOOO.put("com.my.adpoymer", "26");
            o0OO000.o000oOoO.OooOOOO.put("com.dydroid", "27");
            o0OO000.o000oOoO.OooOOOO.put("com.litesuits", "27");
            o0OO000.o000oOoO.OooOOOO.put("cn.haorui.sdk", "28");
            o0OO000.o000oOoO.OooOOOO.put("com.anythink", "29");
            o0OO000.o000oOoO.OooOOOO.put("doublejump.top", "30");
            o0OO000.o000oOoO.OooOOOO.put("com.easyjson", "30");
            o0OO000.o000oOoO.OooOOOO.put("com.xwdz", "30");
            OooO0O0 = new oO0O00oO();
        }
    }

    private void OooO0OO() {
        try {
            Process.killProcess(Process.myPid());
            System.exit(10);
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        String next;
        boolean z;
        try {
            if (OooO0OO && o0OO000.o000oOoO.OooO0o) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    String string = null;
                    try {
                        StringWriter stringWriter = new StringWriter();
                        PrintWriter printWriter = new PrintWriter(stringWriter);
                        th.printStackTrace(printWriter);
                        for (Throwable cause = th.getCause(); cause != null; cause = cause.getCause()) {
                            cause.printStackTrace(printWriter);
                        }
                        printWriter.close();
                        string = stringWriter.toString();
                        jSONObject.put("app_crashed_type", th.getClass().getSimpleName());
                        jSONObject.put("app_crashed_reason", string);
                        jSONObject.put("app_crashed_time", System.currentTimeMillis());
                    } catch (Exception e) {
                        oOo0000O.OooO00o(e);
                    }
                    Iterator<String> it = o0OO000.o000oOoO.OooOOO.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (string != null && string.contains(next)) {
                                z = true;
                                break;
                            }
                        } else {
                            next = "";
                            z = false;
                            break;
                        }
                    }
                    oO00o00O.OooO00o("-----", "isContainsKeyword ：" + z + " keyword:" + next);
                    if (string != null && z) {
                        try {
                            if (!TextUtils.isEmpty(next) && o0OO000.o000oOoO.OooOOOO.containsKey(next)) {
                                String strOooO0O0 = o0OO000o.OooO0O0(Integer.parseInt(o0OO000.o000oOoO.OooOOOO.get(next)));
                                jSONObject.put(o0O0o.o000o0o, strOooO0O0 != null ? strOooO0O0 : "");
                                jSONObject.put(o0O0o.o000Oo0O, o0OO000.o000oOoO.OooOOOO.get(next));
                            }
                        } catch (Exception unused) {
                        }
                        String str = o0OO000.o000oOoO.OooO0o0;
                        if (str != null) {
                            if (str.contains("none")) {
                                oO00o00O.OooO00o("-----", "崩溃埋点拦截：");
                            } else if (o0OO000.o000oOoO.OooO0o0.contains("all")) {
                                oO00o00O.OooO00o("-----", "崩溃埋点全部通过：");
                                oO0O00O.OooOoO().OooO00o(oO0OO00o.TRACK, "AppCrashed", jSONObject);
                            } else if (TextUtils.isEmpty("700000") || o0OO000.o000oOoO.OooO0o0.contains("700000")) {
                                oO00o00O.OooO00o("-----", "崩溃埋点通过");
                                oO0O00O.OooOoO().OooO00o(oO0OO00o.TRACK, "AppCrashed", jSONObject);
                            } else {
                                oO00o00O.OooO00o("-----", "崩溃埋点拦截：");
                            }
                        }
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO0OO, Boolean.TRUE);
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO0O0, o0OO000.o000000O.Oooo00O);
                        oO00OOOo.OooO00o(o0OO000.o000000O.OooO0OO, Boolean.FALSE);
                    }
                } catch (Exception e2) {
                    oOo0000O.OooO00o(e2);
                }
            }
            oO0O00O.OooOoO().flush();
            try {
                Thread.sleep(500L);
            } catch (InterruptedException e3) {
                oOo0000O.OooO00o(e3);
            }
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.OooO0Oo;
            if (uncaughtExceptionHandler == null || uncaughtExceptionHandler == this || (uncaughtExceptionHandler instanceof oO0O00oO)) {
                OooO0OO();
            } else {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } catch (Exception unused2) {
        }
    }
}
