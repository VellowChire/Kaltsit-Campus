package com.bykv.p828vk.component.ttvideo.utils;

import android.os.Build;
import com.byazt.p505ln.C8826qa;
import java.io.BufferedReader;
import java.io.FileReader;

/* JADX INFO: loaded from: classes4.dex */
public class VersionInfo {
    private static String[] mVersion;

    /* JADX WARN: Removed duplicated region for block: B:41:0x0068 A[Catch: all -> 0x0030, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0030, blocks: (B:9:0x002c, B:15:0x0039, B:41:0x0068, B:31:0x0056, B:26:0x004c, B:8:0x0029), top: B:48:0x000e, inners: #0, #4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String[] getVersion() {
        FileReader fileReader;
        if (mVersion == null) {
            String[] strArr = {"null", "null", "null", "null"};
            BufferedReader bufferedReader = null;
            try {
                try {
                    fileReader = new FileReader("/proc/version");
                    try {
                        BufferedReader bufferedReader2 = new BufferedReader(fileReader, 8192);
                        try {
                            strArr[0] = bufferedReader2.readLine().split("\\s+")[2];
                            try {
                                bufferedReader2.close();
                                fileReader.close();
                            } catch (Throwable th) {
                                try {
                                    C8826qa.m41139vf(th);
                                    fileReader.close();
                                } finally {
                                    try {
                                        fileReader.close();
                                    } catch (Throwable th2) {
                                        C8826qa.m41139vf(th2);
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                    if (fileReader != null) {
                                        fileReader.close();
                                    }
                                } catch (Throwable th3) {
                                    try {
                                        C8826qa.m41139vf(th3);
                                        if (fileReader != null) {
                                            fileReader.close();
                                        }
                                    } catch (Throwable th4) {
                                        if (fileReader != null) {
                                        }
                                        throw th4;
                                    }
                                }
                            } else if (fileReader != null) {
                            }
                            return mVersion;
                        }
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable th5) {
                    C8826qa.m41139vf(th5);
                }
            } catch (Throwable unused3) {
                fileReader = null;
            }
            strArr[1] = Build.VERSION.RELEASE;
            strArr[2] = Build.MODEL;
            strArr[3] = Build.DISPLAY;
            mVersion = strArr;
        }
        return mVersion;
    }
}
