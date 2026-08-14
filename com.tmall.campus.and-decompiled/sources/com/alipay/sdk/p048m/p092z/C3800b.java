package com.alipay.sdk.p048m.p092z;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.alipay.sdk.m.z.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C3800b {
    /* JADX WARN: Can't wrap try/catch for region: R(2:(3:33|7|(1:9)(0))|27) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m3155a(String str, String str2) throws Throwable {
        Throwable th;
        BufferedReader bufferedReader;
        File file;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader2 = null;
        try {
            file = new File(str, str2);
        } catch (IOException unused) {
        } catch (Throwable th2) {
            th = th2;
        }
        if (!file.exists()) {
            return null;
        }
        bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), "UTF-8"));
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                }
            } catch (IOException unused2) {
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                }
                return sb.toString();
            } catch (Throwable th3) {
                th = th3;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 == null) {
                    throw th;
                }
                try {
                    bufferedReader2.close();
                    throw th;
                } catch (Throwable unused3) {
                    throw th;
                }
            }
            break;
        }
        bufferedReader.close();
        return sb.toString();
        if (bufferedReader2 != null) {
            bufferedReader = bufferedReader2;
            break;
            bufferedReader.close();
        }
        return sb.toString();
    }
}
