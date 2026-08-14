package com.anythink.core.common.p180o;

import android.os.Process;
import android.os.SystemClock;
import com.anythink.core.common.p202v.C5196j;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;

/* JADX INFO: renamed from: com.anythink.core.common.o.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C5061a {

    /* JADX INFO: renamed from: a */
    private static final int f16680a = 100;

    /* JADX INFO: renamed from: b */
    private static long f16681b;

    /* JADX INFO: renamed from: c */
    private static long f16682c = SystemClock.uptimeMillis();

    /* JADX INFO: renamed from: d */
    private static final File f16683d = new File(C5196j.m14472b("L3Byb2Mv") + Process.myPid() + C5196j.m14472b("L3N0YXQ="));

    /* JADX INFO: renamed from: a */
    public static int m13282a() {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(f16683d);
            try {
                inputStreamReader = new InputStreamReader(fileInputStream);
                try {
                    bufferedReader = new BufferedReader(inputStreamReader);
                    try {
                        String[] strArrSplit = bufferedReader.readLine().split(TextNode.PADDING_TEXT);
                        long j = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]);
                        long j2 = j - f16681b;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        float f = ((jUptimeMillis - f16682c) / 1000.0f) * 100.0f;
                        f16681b = j;
                        f16682c = jUptimeMillis;
                        int iAvailableProcessors = (int) (((j2 / f) * 100.0f) / Runtime.getRuntime().availableProcessors());
                        try {
                            bufferedReader.close();
                            inputStreamReader.close();
                            fileInputStream.close();
                        } catch (Throwable unused) {
                        }
                        return iAvailableProcessors;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            th.printStackTrace();
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused2) {
                                    return 0;
                                }
                            }
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused3) {
                                }
                            }
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                        }
                    }
                } catch (Throwable th3) {
                    bufferedReader = null;
                    th = th3;
                }
            } catch (Throwable th4) {
                bufferedReader = null;
                th = th4;
                inputStreamReader = null;
            }
        } catch (Throwable th5) {
            inputStreamReader = null;
            bufferedReader = null;
            th = th5;
            fileInputStream = null;
        }
    }
}
