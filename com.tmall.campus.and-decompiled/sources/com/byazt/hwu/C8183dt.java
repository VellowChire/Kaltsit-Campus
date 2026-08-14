package com.byazt.hwu;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.pangle.log.ZeusLogger;
import com.bytedance.pangle.util.MethodUtils;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.byazt.hwu.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1198, 71})
public class C8183dt {

    /* JADX INFO: renamed from: a */
    public static List<String> f35644a = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public static String f35645vf;

    /* JADX INFO: renamed from: vf */
    private static String m37066vf() {
        BufferedReader bufferedReader;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream("/proc/" + Process.myPid() + "/cmdline"), "iso-8859-1"));
        } catch (Throwable unused) {
            bufferedReader = null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            while (true) {
                int i = bufferedReader.read();
                if (i <= 0) {
                    break;
                }
                sb.append((char) i);
            }
            if (ZeusLogger.isDebug()) {
                ZeusLogger.m55328d("Process", "get processName = " + sb.toString());
            }
            String string = sb.toString();
            try {
                bufferedReader.close();
            } catch (Exception unused2) {
            }
            return string;
        } catch (Throwable unused3) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (Exception unused4) {
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m37067vf(Context context) {
        if (!TextUtils.isEmpty(f35645vf)) {
            return f35645vf;
        }
        try {
            if (Build.VERSION.SDK_INT >= 28) {
                String processName = Application.getProcessName();
                if (!TextUtils.isEmpty(processName)) {
                    f35645vf = processName;
                }
                return f35645vf;
            }
        } catch (Throwable unused) {
        }
        try {
            Object objInvokeStaticMethod = MethodUtils.invokeStaticMethod(Class.forName("android.app.ActivityThread"), "currentProcessName", new Object[0]);
            if (!TextUtils.isEmpty((String) objInvokeStaticMethod)) {
                f35645vf = (String) objInvokeStaticMethod;
            }
            return f35645vf;
        } catch (Exception e) {
            C7565w.m32366vf(e);
            String strM37066vf = m37066vf();
            f35645vf = strM37066vf;
            return strM37066vf;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m37065a(Context context) {
        String strM37067vf = m37067vf(context);
        return (strM37067vf == null || !strM37067vf.contains(SymbolExpUtil.SYMBOL_COLON)) && strM37067vf != null && strM37067vf.equals(context.getPackageName());
    }

    /* JADX INFO: renamed from: vf */
    public static String m37068vf(String str) {
        if (TextUtils.isEmpty(str) || !str.contains(SymbolExpUtil.SYMBOL_COLON)) {
            return "main";
        }
        return str.split(SymbolExpUtil.SYMBOL_COLON)[1];
    }
}
