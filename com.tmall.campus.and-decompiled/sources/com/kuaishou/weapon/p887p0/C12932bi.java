package com.kuaishou.weapon.p887p0;

import android.os.Build;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.kuaishou.weapon.p0.bi */
/* JADX INFO: loaded from: classes5.dex */
public class C12932bi {

    /* JADX INFO: renamed from: a */
    private static final String f54290a = "/proc/cpuinfo";

    /* JADX INFO: renamed from: a */
    public static String m58263a() {
        try {
            String str = Build.CPU_ABI;
            String str2 = Build.CPU_ABI2;
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            if (!TextUtils.isEmpty(str2)) {
                sb.append(";" + str2);
            }
            String strM58212a = C12929bf.m58212a("ro.product.cpu.abilist");
            if (!TextUtils.isEmpty(strM58212a)) {
                sb.append(";" + strM58212a);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static C12931bh m58264b() throws IOException {
        InputStreamReader inputStreamReader;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        String[] strArrSplit;
        try {
            fileInputStream = new FileInputStream(new File(f54290a));
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        C12931bh c12931bh = new C12931bh();
                        int i = 0;
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                if (!TextUtils.isEmpty(line)) {
                                    if (line.contains("Processor")) {
                                        String[] strArrSplit2 = line.split(SymbolExpUtil.SYMBOL_COLON);
                                        if (strArrSplit2 != null) {
                                            String strTrim = strArrSplit2[1].trim();
                                            if (!TextUtils.isEmpty(strTrim)) {
                                                c12931bh.m58261b(strTrim);
                                            }
                                        }
                                    }
                                    if (line.contains("processor")) {
                                        String[] strArrSplit3 = line.split(SymbolExpUtil.SYMBOL_COLON);
                                        if (strArrSplit3 != null) {
                                            String strTrim2 = strArrSplit3[1].trim();
                                            if (!TextUtils.isEmpty(strTrim2)) {
                                                i = Integer.parseInt(strTrim2) + 1;
                                            }
                                        }
                                    }
                                    if (line.contains("Hardware") && (strArrSplit = line.split(SymbolExpUtil.SYMBOL_COLON)) != null) {
                                        String str = strArrSplit[1];
                                        if (!TextUtils.isEmpty(str)) {
                                            c12931bh.m58259a(str);
                                        }
                                    }
                                }
                            } else {
                                c12931bh.m58258a(i);
                                bufferedReader.close();
                                inputStreamReader.close();
                                fileInputStream.close();
                                return c12931bh;
                            }
                        }
                    } catch (Throwable unused) {
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        if (inputStreamReader != null) {
                            inputStreamReader.close();
                        }
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return null;
                    }
                } catch (Throwable unused2) {
                    bufferedReader = null;
                }
            } catch (Throwable unused3) {
                inputStreamReader = null;
                bufferedReader = null;
            }
        } catch (Throwable unused4) {
            inputStreamReader = null;
            fileInputStream = null;
            bufferedReader = null;
        }
    }
}
