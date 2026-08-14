package com.byazt.p520mg;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.byazt.p505ln.C8826qa;
import com.byazt.p634rp.InterfaceC9823s;
import com.byazt.p675tg.InterfaceC10114vf;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.byazt.mg.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1719, 16})
public class C8932vf implements InterfaceC9823s {
    @Override // com.byazt.p634rp.InterfaceC9823s
    public void set(String str, String str2) {
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public String get(String str) {
        return m41759vf(str);
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public int getInt(String str) {
        String strM41759vf = m41759vf(str);
        if (TextUtils.isEmpty(strM41759vf)) {
            return 0;
        }
        try {
            return Integer.parseInt(strM41759vf);
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public long getLong(String str) {
        String strM41759vf = m41759vf(str);
        if (TextUtils.isEmpty(strM41759vf)) {
            return 0L;
        }
        try {
            return Long.parseLong(strM41759vf);
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.byazt.p634rp.InterfaceC9823s
    public boolean getBoolean(String str) {
        String strM41759vf = m41759vf(str);
        if (TextUtils.isEmpty(strM41759vf)) {
            return false;
        }
        try {
            return Boolean.parseBoolean(strM41759vf);
        } catch (Exception unused) {
            return false;
        }
    }

    @SuppressLint({"[ByDesign12.1]UsingRuntimeExec"})
    /* JADX INFO: renamed from: vf */
    private String m41759vf(String str) {
        BufferedReader bufferedReader;
        Throwable th;
        Process processExec;
        try {
            processExec = Runtime.getRuntime().exec("getprop ".concat(String.valueOf(str)));
            try {
                bufferedReader = new BufferedReader(new InputStreamReader(processExec.getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    try {
                        bufferedReader.close();
                    } catch (IOException e) {
                        C8826qa.m41128t("SystemPropAdb", "Exception while closing InputStream", e);
                    }
                    try {
                        processExec.destroy();
                    } catch (Throwable unused) {
                    }
                    return line;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        C8826qa.m41128t("SystemPropAdb", "Unable to read sysprop ".concat(String.valueOf(str)), th);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e2) {
                                C8826qa.m41128t("SystemPropAdb", "Exception while closing InputStream", e2);
                            }
                        }
                        if (processExec == null) {
                            return "";
                        }
                        try {
                            processExec.destroy();
                            return "";
                        } catch (Throwable unused2) {
                            return "";
                        }
                    } finally {
                    }
                }
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        } catch (Throwable th4) {
            bufferedReader = null;
            th = th4;
            processExec = null;
        }
    }
}
