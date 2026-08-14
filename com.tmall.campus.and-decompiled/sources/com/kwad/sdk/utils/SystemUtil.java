package com.kwad.sdk.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.media.AudioManager;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kuaishou.weapon.p887p0.C13009t;
import com.kwad.sdk.crash.utils.C15320b;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes5.dex */
public final class SystemUtil {
    private static long bqH;
    private static long bqI;
    private static int bqJ;
    private static LEVEL bqK;

    /* JADX INFO: renamed from: com.kwad.sdk.utils.SystemUtil$a */
    public static class C15536a {
        public long bqL;
        public long bqM;
        public long bqN;
        public long bqO;
        public long bqP;
        public int mThreadsCount;
    }

    public static void checkUiThread() {
    }

    /* JADX INFO: renamed from: b */
    public static boolean m70673b(Context context, @NonNull String... strArr) {
        if (context == null) {
            return false;
        }
        for (int i = 0; i <= 0; i++) {
            try {
                if (context.checkPermission(strArr[0], Process.myPid(), Process.myUid()) == -1) {
                    return false;
                }
            } catch (Exception unused) {
                return true;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: eo */
    public static boolean m70674eo(Context context) {
        if (Build.VERSION.SDK_INT >= 29) {
            return false;
        }
        return m70673b(context, "android.permission.READ_PHONE_STATE");
    }

    @Nullable
    public static String getProcessName(Context context) {
        return C15575ba.getProcessName(context);
    }

    public static boolean isInMainProcess(Context context) {
        return C15575ba.isInMainProcess(context);
    }

    /* JADX INFO: renamed from: WE */
    public static long m70670WE() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        String line;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        C15320b.closeQuietly(bufferedReader);
                        return 0L;
                    }
                } catch (Exception unused) {
                    bufferedReader2 = bufferedReader;
                    C15320b.closeQuietly(bufferedReader2);
                    return 0L;
                } catch (Throwable th2) {
                    th = th2;
                    C15320b.closeQuietly(bufferedReader);
                    throw th;
                }
            } while (!line.contains("MemTotal"));
            long jLongValue = Long.valueOf(line.split("\\s+")[1]).longValue() << 10;
            C15320b.closeQuietly(bufferedReader);
            return jLongValue;
        } catch (Exception unused2) {
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    /* JADX INFO: renamed from: ep */
    public static long m70675ep(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    /* JADX INFO: renamed from: eq */
    public static float m70676eq(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        if (audioManager == null) {
            return 0.0f;
        }
        try {
            int streamVolume = audioManager.getStreamVolume(3);
            int streamMaxVolume = audioManager.getStreamMaxVolume(3);
            if (streamMaxVolume == 0) {
                return 0.0f;
            }
            return streamVolume / streamMaxVolume;
        } catch (Exception unused) {
            return 0.0f;
        }
    }

    /* JADX INFO: renamed from: er */
    public static int m70677er(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness");
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: ge */
    public static boolean m70678ge(int i) {
        return getApiLevel() >= i;
    }

    private static int getApiLevel() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: renamed from: WF */
    public static C15536a m70671WF() throws Throwable {
        String strM70672aD;
        C15536a c15536a = new C15536a();
        RandomAccessFile randomAccessFile = null;
        try {
            RandomAccessFile randomAccessFile2 = new RandomAccessFile("/proc/self/status", C13009t.f54750k);
            while (true) {
                try {
                    String line = randomAccessFile2.readLine();
                    if (line == null) {
                        break;
                    }
                    if (!TextUtils.isEmpty(line)) {
                        if (line.startsWith("VmSize") && line.contains("kB")) {
                            String strM70672aD2 = m70672aD(line, "VmSize");
                            if (strM70672aD2 != null) {
                                c15536a.bqM = Long.valueOf(strM70672aD2).longValue();
                            }
                        } else if (line.startsWith("VmRSS:") && line.contains("kB")) {
                            String strM70672aD3 = m70672aD(line, "VmRSS:");
                            if (strM70672aD3 != null) {
                                c15536a.bqN = Long.valueOf(strM70672aD3).longValue();
                            }
                        } else if (line.startsWith("Threads:") && (strM70672aD = m70672aD(line, "Threads:")) != null) {
                            c15536a.mThreadsCount = Integer.valueOf(strM70672aD).intValue();
                        }
                    }
                } catch (IOException unused) {
                    randomAccessFile = randomAccessFile2;
                    C15320b.closeQuietly(randomAccessFile);
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    C15320b.closeQuietly(randomAccessFile);
                    throw th;
                }
            }
            C15320b.closeQuietly(randomAccessFile2);
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return c15536a;
    }

    /* JADX INFO: renamed from: aD */
    private static String m70672aD(String str, String str2) {
        int length = str2.length();
        int i = -1;
        while (true) {
            if (length >= str.length()) {
                length = -1;
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt < '0' || cCharAt > '9') {
                if (i != -1) {
                    break;
                }
            } else if (i == -1) {
                i = length;
            }
            length++;
        }
        if (i == -1) {
            return null;
        }
        return length == -1 ? str.substring(i) : str.substring(i, length);
    }

    public enum LEVEL {
        BEST(5),
        HIGH(4),
        MIDDLE(3),
        LOW(2),
        BAD(1),
        UN_KNOW(-1);

        int value;

        LEVEL(int i) {
            this.value = i;
        }

        public final int getValue() {
            return this.value;
        }
    }
}
