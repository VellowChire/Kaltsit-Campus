package com.kuaishou.weapon.p887p0;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.ad */
/* JADX INFO: loaded from: classes5.dex */
public class C12900ad {
    /* JADX INFO: renamed from: a */
    private String m58058a(String str) {
        int i;
        try {
            File file = new File(str);
            if (!file.exists() || !file.canRead()) {
                return null;
            }
            byte[] bArr = new byte[1024];
            FileInputStream fileInputStream = new FileInputStream(file);
            String str2 = null;
            do {
                i = fileInputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                str2 = new String(bArr, 0, i);
            } while (i <= 0);
            fileInputStream.close();
            return str2;
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m58060a() {
        try {
            String strM58058a = m58058a("/proc/tty/drivers");
            boolean z = !TextUtils.isEmpty(strM58058a) && strM58058a.contains("goldfish");
            if (!z) {
                String strM58058a2 = m58058a("/proc/cpuinfo");
                if (!TextUtils.isEmpty(strM58058a2)) {
                    if (strM58058a2.contains("goldfish")) {
                        return true;
                    }
                }
            }
            return z;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m58059b() {
        if ("nokia".equalsIgnoreCase(Build.MANUFACTURER) && ("Nokia_N1".equalsIgnoreCase(Build.DEVICE) || "N1".equalsIgnoreCase(Build.MODEL))) {
            return false;
        }
        try {
            Process processStart = new ProcessBuilder("/system/bin/cat", "/proc/cpuinfo").start();
            StringBuffer stringBuffer = new StringBuffer();
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(processStart.getInputStream(), SymbolExpUtil.CHARSET_UTF8));
            while (true) {
                String line = bufferedReader.readLine();
                if (TextUtils.isEmpty(line)) {
                    break;
                }
                stringBuffer.append(line);
            }
            bufferedReader.close();
            String lowerCase = stringBuffer.toString().toLowerCase();
            if (!lowerCase.contains("intel") && !lowerCase.contains("x86")) {
                if (!lowerCase.contains("amd")) {
                    return false;
                }
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }
}
