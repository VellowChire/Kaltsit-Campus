package com.anythink.core.common.p180o;

import android.app.ActivityManager;
import android.content.Context;
import com.anythink.core.common.p202v.C5196j;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: renamed from: com.anythink.core.common.o.b */
/* JADX INFO: loaded from: classes2.dex */
public final class C5062b {
    /* JADX INFO: renamed from: a */
    public static int m13283a() {
        return m13284a(1);
    }

    /* JADX INFO: renamed from: b */
    public static int m13287b() {
        return m13284a(3);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0048 A[EXC_TOP_SPLITTER, PHI: r3
  0x0048: PHI (r3v3 java.io.FileReader) = (r3v2 java.io.FileReader), (r3v4 java.io.FileReader) binds: [B:18:0x0046, B:24:0x0052] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int m13284a(int i) {
        FileReader fileReader;
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader(C5196j.m14472b("L3Byb2MvbWVtaW5mbw=="));
            try {
                BufferedReader bufferedReader2 = new BufferedReader(fileReader, 8192);
                String line = "";
                for (int i2 = 0; i2 < i; i2++) {
                    try {
                        line = bufferedReader2.readLine();
                    } catch (IOException unused) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                        }
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (IOException unused3) {
                            }
                        }
                        return 0;
                    } catch (Throwable unused4) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused5) {
                            }
                        }
                        if (fileReader != null) {
                        }
                        return 0;
                    }
                }
                int iLongValue = (int) (Long.valueOf(line.split("\\s+")[1]).longValue() / 1024);
                try {
                    bufferedReader2.close();
                } catch (IOException unused6) {
                }
                try {
                    fileReader.close();
                } catch (IOException unused7) {
                }
                return iLongValue;
            } catch (IOException unused8) {
            } catch (Throwable unused9) {
            }
        } catch (IOException unused10) {
            fileReader = null;
        } catch (Throwable unused11) {
            fileReader = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m13285a(ActivityManager activityManager) {
        try {
            activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
            return (int) ((Runtime.getRuntime().totalMemory() / 1024) / 1024);
        } catch (Throwable unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m13286a(Context context, ActivityManager activityManager) {
        return (context.getApplicationContext().getApplicationInfo().flags & 1048576) == 1048576 ? activityManager.getLargeMemoryClass() : activityManager.getMemoryClass();
    }
}
