package com.p1265qm.advlib.trdparty.identifier.utils.p1269p;

import android.text.TextUtils;
import com.p1265qm.advlib.trdparty.identifier.utils.p1270q.C17371a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.utils.p.a */
/* JADX INFO: loaded from: classes6.dex */
public class C17370a {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Process] */
    /* JADX INFO: renamed from: a */
    public static String m76047a(String str) throws Throwable {
        BufferedOutputStream bufferedOutputStream;
        BufferedInputStream bufferedInputStream;
        Process processExec = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!str.startsWith("ps -A | grep ") && !str.startsWith("ps | grep ") && !"cat /proc/self/cgroup".equals(str)) {
            return "";
        }
        BufferedInputStream bufferedInputStream2 = null;
        try {
            try {
                processExec = Runtime.getRuntime().exec("sh");
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
            processExec = 0;
        } catch (Throwable th2) {
            th = th2;
            processExec = 0;
        }
        try {
            bufferedOutputStream = new BufferedOutputStream(processExec.getOutputStream());
            try {
                bufferedInputStream = new BufferedInputStream(processExec.getInputStream());
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Exception e3) {
            e = e3;
            bufferedOutputStream = null;
            C17373a.m76069a((Throwable) e);
            C17371a.m76054a(bufferedOutputStream);
            C17371a.m76054a(bufferedInputStream2);
            C17371a.m76055a(processExec);
            return BiddingConst.ADN_ID.OTHER;
        } catch (Throwable th3) {
            th = th3;
            bufferedOutputStream = null;
            C17371a.m76054a(bufferedOutputStream);
            C17371a.m76054a(bufferedInputStream2);
            C17371a.m76055a(processExec);
            throw th;
        }
        try {
            bufferedOutputStream.write(str.getBytes());
            bufferedOutputStream.write(10);
            bufferedOutputStream.flush();
            bufferedOutputStream.close();
            int iWaitFor = processExec.waitFor();
            String strValueOf = iWaitFor != 0 ? String.valueOf(iWaitFor) : m76046a(bufferedInputStream);
            C17371a.m76054a(bufferedOutputStream);
            C17371a.m76054a(bufferedInputStream);
            C17371a.m76055a((Process) processExec);
            return strValueOf;
        } catch (Exception e4) {
            e = e4;
            bufferedInputStream2 = bufferedInputStream;
            C17373a.m76069a((Throwable) e);
            C17371a.m76054a(bufferedOutputStream);
            C17371a.m76054a(bufferedInputStream2);
            C17371a.m76055a(processExec);
            return BiddingConst.ADN_ID.OTHER;
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream2 = bufferedInputStream;
            C17371a.m76054a(bufferedOutputStream);
            C17371a.m76054a(bufferedInputStream2);
            C17371a.m76055a(processExec);
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m76048b(String str) {
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m76046a(BufferedInputStream bufferedInputStream) {
        int i;
        if (bufferedInputStream == null) {
            return "";
        }
        byte[] bArr = new byte[512];
        StringBuilder sb = new StringBuilder();
        do {
            try {
                i = bufferedInputStream.read(bArr);
                if (i > 0) {
                    sb.append(new String(bArr, 0, i));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        } while (i >= 512);
        return sb.toString();
    }
}
