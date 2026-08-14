package com.varbto.utils.performance;

import android.app.ActivityManager;
import android.content.Context;
import android.opengl.GLES20;
import android.os.Build;
import android.os.Looper;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.TextureView;
import android.view.WindowManager;
import com.anythink.core.common.p117d.C4569s;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.luck.picture.lib.config.FileSizeUnit;
import com.taobao.android.weex_framework.util.AtomString;
import com.varbto.internal.AbstractC23959c;
import com.varbto.internal.AbstractC23961e;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import kotlin.jvm.internal.LongCompanionObject;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes8.dex */
public class DevicePerformanceGrader {

    /* JADX INFO: renamed from: f */
    public static volatile C23968b f75585f;

    /* JADX INFO: renamed from: a */
    public final Context f75586a;

    /* JADX INFO: renamed from: c */
    public PerformanceData f75588c;

    /* JADX INFO: renamed from: d */
    public volatile HashMap f75589d;

    /* JADX INFO: renamed from: e */
    public final Object f75590e = new Object();

    /* JADX INFO: renamed from: b */
    public final C23970d f75587b = new C23970d(this);

    public static class AdvancedHardwareInfo {
        public int bigCoreCount;
        public float cpuTemperature = Float.NaN;
        public String eglVersion;
        public String glVersion;
        public boolean hasBigLittleArch;
        public boolean isGLES30Supported;
        public int littleCoreCount;
        public long storageSpeedMBps;
        public String supportedABIs;
        public float sustainedFps;
        public int thermalStatus;
    }

    public static class GradingResult {
        public PerformanceData data;
        public String report;
    }

    public static class PerformanceData {
        public AdvancedHardwareInfo advancedInfo;
        public int cpuCores;
        public float cpuMaxFreqMHz;
        public int cpuScore;
        public float cpuUsage;
        public String gpuModel;
        public int gpuScore;
        public int memoryScore;
        public long memoryUsage;
        public int resolutionScore;
        public long totalMemory;
        public int totalScore;
    }

    public interface PerformanceMonitorCallback {
        void onCpuUpdate(float f, float f2);

        void onGpuUpdate(float f);

        void onMemoryUpdate(float f);

        void onThermalUpdate(int i);
    }

    public DevicePerformanceGrader(Context context) {
        this.f75586a = context;
        if (AbstractC23961e.f75519a) {
            Log.d("DevicePerformanceGrader", "DevicePerformanceGrader initialized");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C23968b m83350a() {
        C23968b c23968b = new C23968b();
        try {
            EGL10 egl10 = (EGL10) EGLContext.getEGL();
            EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
            if (eGLDisplayEglGetDisplay == EGL10.EGL_NO_DISPLAY || !egl10.eglInitialize(eGLDisplayEglGetDisplay, new int[2])) {
                return c23968b;
            }
            EGLConfig[] eGLConfigArr = new EGLConfig[1];
            int[] iArr = new int[1];
            egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12339, 1, 12324, 8, 12323, 8, 12322, 8, 12321, 8, 12325, 0, 12326, 0, 12344}, eGLConfigArr, 1, iArr);
            if (iArr[0] == 0) {
                egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12339, 1, 12344}, eGLConfigArr, 1, iArr);
            }
            if (iArr[0] > 0) {
                EGLConfig eGLConfig = eGLConfigArr[0];
                EGLContext eGLContext = EGL10.EGL_NO_CONTEXT;
                EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, eGLContext, new int[]{12440, 2, 12344});
                EGLSurface eGLSurfaceEglCreatePbufferSurface = egl10.eglCreatePbufferSurface(eGLDisplayEglGetDisplay, eGLConfig, new int[]{12375, 1, 12374, 1, 12344});
                EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
                if (eGLSurfaceEglCreatePbufferSurface != eGLSurface && eGLContextEglCreateContext != eGLContext) {
                    if (egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface, eGLSurfaceEglCreatePbufferSurface, eGLContextEglCreateContext)) {
                        c23968b.f75592a = GLES20.glGetString(7937);
                        c23968b.f75593b = GLES20.glGetString(7938);
                        c23968b.f75594c = GLES20.glGetString(7939);
                        c23968b.f75595d = true;
                        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, eGLContext);
                    }
                    egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreatePbufferSurface);
                    egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
                }
            }
            egl10.eglTerminate(eGLDisplayEglGetDisplay);
        } catch (Throwable th) {
            Log.e("OpenGL", "Failed to fetch GL info safely", th);
        }
        return c23968b;
    }

    /* JADX INFO: renamed from: c */
    public static float m83354c() {
        InputStreamReader inputStreamReader;
        BufferedReader bufferedReader;
        Throwable th;
        FileInputStream fileInputStream;
        String line;
        File file = AbstractC23959c.f75517c;
        try {
            try {
                fileInputStream = new FileInputStream(AbstractC23959c.f75517c);
                try {
                    inputStreamReader = new InputStreamReader(fileInputStream);
                    try {
                        bufferedReader = new BufferedReader(inputStreamReader);
                    } catch (Throwable th2) {
                        bufferedReader = null;
                        th = th2;
                    }
                    try {
                        line = bufferedReader.readLine();
                    } catch (Throwable th3) {
                        th = th3;
                        try {
                            th.printStackTrace();
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                        } catch (Throwable th4) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable unused) {
                                    throw th4;
                                }
                            }
                            if (inputStreamReader != null) {
                                inputStreamReader.close();
                            }
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            throw th4;
                        }
                    }
                } catch (Throwable th5) {
                    bufferedReader = null;
                    th = th5;
                    inputStreamReader = null;
                }
            } catch (Throwable th6) {
                inputStreamReader = null;
                bufferedReader = null;
                th = th6;
                fileInputStream = null;
            }
        } catch (Throwable unused2) {
        }
        if (line == null) {
            bufferedReader.close();
            inputStreamReader.close();
        } else {
            String[] strArrSplit = line.split("\\s+");
            if (strArrSplit.length > 14) {
                try {
                    long j = Long.parseLong(strArrSplit[13]) + Long.parseLong(strArrSplit[14]);
                    long j2 = j - AbstractC23959c.f75515a;
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    float f = ((jUptimeMillis - AbstractC23959c.f75516b) / 1000.0f) * 100.0f;
                    if (f <= 0.0f) {
                        bufferedReader.close();
                        inputStreamReader.close();
                    } else {
                        AbstractC23959c.f75515a = j;
                        AbstractC23959c.f75516b = jUptimeMillis;
                        float f2 = (j2 / f) * 100.0f;
                        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
                        if (iAvailableProcessors <= 0) {
                            iAvailableProcessors = 1;
                        }
                        int i = (int) (f2 / iAvailableProcessors);
                        i = i >= 0 ? i : 0;
                        if (i > 100) {
                            i = 100;
                        }
                        bufferedReader.close();
                        inputStreamReader.close();
                        fileInputStream.close();
                    }
                } catch (Throwable unused3) {
                    bufferedReader.close();
                    inputStreamReader.close();
                }
                return i;
            }
            bufferedReader.close();
            inputStreamReader.close();
        }
        fileInputStream.close();
        return i;
    }

    /* JADX INFO: renamed from: d */
    public static C23968b m83355d() {
        if (f75585f == null) {
            synchronized (DevicePerformanceGrader.class) {
                try {
                    if (f75585f == null) {
                        f75585f = m83350a();
                    }
                } finally {
                }
            }
        }
        return f75585f;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da A[PHI: r16
  0x00da: PHI (r16v1 java.lang.String) = (r16v0 java.lang.String), (r16v0 java.lang.String), (r16v3 java.lang.String), (r16v0 java.lang.String) binds: [B:42:0x00bc, B:44:0x00c2, B:54:0x00e5, B:49:0x00d5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m83357b(PerformanceData performanceData) {
        String property;
        String str;
        CharSequence charSequence;
        String str2;
        int i;
        int i2;
        int i3;
        int i4;
        Display defaultDisplay;
        Display.HdrCapabilities hdrCapabilities;
        int[] supportedHdrTypes;
        String str3;
        int i5;
        long jNanoTime;
        String str4;
        String str5;
        boolean z;
        String str6;
        String str7;
        Display defaultDisplay2;
        String str8;
        performanceData.cpuCores = Runtime.getRuntime().availableProcessors();
        float f = 0.0f;
        for (int i6 = 0; i6 < Runtime.getRuntime().availableProcessors(); i6++) {
            try {
                File file = new File("/sys/devices/system/cpu/cpu" + i6 + "/cpufreq/cpuinfo_max_freq");
                if (file.exists()) {
                    BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            try {
                                float f2 = Float.parseFloat(line) / 1000.0f;
                                if (f2 > f) {
                                    f = f2;
                                }
                            } catch (Throwable unused) {
                            }
                        }
                        bufferedReader.close();
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
            } catch (Throwable th3) {
                if (AbstractC23961e.f75519a) {
                    Log.e("Performance", "Failed to get CPU frequency", th3);
                }
            }
        }
        performanceData.cpuMaxFreqMHz = f;
        C23968b c23968bM83355d = m83355d();
        String str9 = (c23968bM83355d == null || (str8 = c23968bM83355d.f75592a) == null || str8.isEmpty()) ? null : c23968bM83355d.f75592a;
        try {
            property = System.getProperty("ro.hardware.gpu");
        } catch (Throwable unused2) {
            property = null;
        }
        String str10 = Build.MODEL;
        Locale locale = Locale.US;
        String lowerCase = str10.toLowerCase(locale);
        String lowerCase2 = Build.MANUFACTURER.toLowerCase(locale);
        String str11 = "Adreno GPU";
        String str12 = "Unknown GPU";
        if (lowerCase2.contains("qualcomm") || lowerCase.contains("qcom")) {
            str = str11;
        } else if (lowerCase2.contains("samsung")) {
            if (lowerCase.contains("exynos")) {
                str = "Mali GPU";
            }
        } else if (lowerCase2.contains("mediatek")) {
            str11 = "PowerVR GPU";
            str = str11;
        } else if (!lowerCase2.contains(AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI) && !lowerCase2.contains("hi")) {
            str = "Unknown GPU";
        }
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            charSequence = AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI;
            try {
                Method method = cls.getMethod("get", String.class);
                String[] strArr = {"ro.hardware.gpu", "ro.chipname", "ro.board.platform"};
                int i7 = 0;
                for (int i8 = 3; i7 < i8; i8 = 3) {
                    String[] strArr2 = strArr;
                    str2 = (String) method.invoke(null, strArr[i7]);
                    if (str2 != null && !str2.isEmpty()) {
                        break;
                    }
                    i7++;
                    strArr = strArr2;
                }
            } catch (Throwable th4) {
                th = th4;
                if (AbstractC23961e.f75519a) {
                    Log.e("GPU", "Failed to get GPU info via reflection", th);
                }
            }
        } catch (Throwable th5) {
            th = th5;
            charSequence = AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI;
        }
        str2 = "Unknown GPU";
        String[] strArr3 = {str9, property, str, str2};
        int i9 = 0;
        while (true) {
            if (i9 >= 4) {
                break;
            }
            String str13 = strArr3[i9];
            if (str13 != null && !str13.equals("Unknown GPU")) {
                str12 = str13;
                break;
            }
            i9++;
        }
        performanceData.gpuModel = str12;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) this.f75586a.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        performanceData.totalMemory = memoryInfo.totalMem;
        DisplayMetrics displayMetrics = this.f75586a.getResources().getDisplayMetrics();
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        if (iMax >= 3000) {
            i2 = 20;
        } else {
            if (iMax >= 2000) {
                i3 = 16;
            } else if (iMax >= 1500) {
                i3 = 12;
            } else if (iMax >= 1000) {
                i3 = 8;
            } else {
                i2 = 4;
            }
            i2 = i3;
        }
        WindowManager windowManager = (WindowManager) this.f75586a.getSystemService(AtomString.ATOM_EXT_window);
        if (((windowManager == null || (defaultDisplay2 = windowManager.getDefaultDisplay()) == null) ? 60.0f : defaultDisplay2.getRefreshRate()) >= 120.0f) {
            if (AbstractC23961e.f75519a) {
                Log.i("Screen", "High refresh rate screen (120Hz+)");
            }
            i4 = 2;
        } else {
            i4 = 0;
        }
        try {
            Method method2 = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
            String[] strArr4 = {"ro.display.type", "ro.vendor.display.type", "ro.product.display", "persist.vendor.sys.isfold"};
            int i10 = 0;
            for (i = 4; i10 < i; i = 4) {
                String[] strArr5 = strArr4;
                String str14 = (String) method2.invoke(null, strArr4[i10]);
                if (str14 != null && str14.toLowerCase().contains("oled")) {
                    break;
                }
                i10++;
                strArr4 = strArr5;
            }
        } catch (Throwable th6) {
            if (AbstractC23961e.f75519a) {
                Log.w("Screen", "Failed to get screen type via reflection", th6);
            }
        }
        if (Build.VERSION.SDK_INT >= 29) {
            try {
                WindowManager windowManager2 = (WindowManager) this.f75586a.getSystemService(AtomString.ATOM_EXT_window);
                if (windowManager2 != null && (defaultDisplay = windowManager2.getDefaultDisplay()) != null && (hdrCapabilities = defaultDisplay.getHdrCapabilities()) != null && (supportedHdrTypes = hdrCapabilities.getSupportedHdrTypes()) != null) {
                    for (int i11 : supportedHdrTypes) {
                        if (i11 == 1) {
                            i4++;
                            if (AbstractC23961e.f75519a) {
                                Log.i("Screen", "OLED/AMOLED screen detected");
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
            }
        }
        performanceData.resolutionScore = Math.min(i2 + i4, 20);
        AdvancedHardwareInfo advancedHardwareInfo = performanceData.advancedInfo;
        advancedHardwareInfo.supportedABIs = Arrays.toString(Build.SUPPORTED_ABIS);
        C23968b c23968bM83355d2 = m83355d();
        if (c23968bM83355d2 != null && (z = c23968bM83355d2.f75595d)) {
            advancedHardwareInfo.glVersion = c23968bM83355d2.f75593b;
            advancedHardwareInfo.isGLES30Supported = z && (((str6 = c23968bM83355d2.f75594c) != null && str6.contains("GL_ES_VERSION_3_0")) || ((str7 = c23968bM83355d2.f75593b) != null && str7.contains("OpenGL ES 3")));
        }
        if (advancedHardwareInfo.glVersion == null) {
            try {
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    try {
                        String[] strArr6 = new String[1];
                        new TextureView(this.f75586a).setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC23967a(strArr6));
                        Thread.sleep(300L);
                        str3 = strArr6[0];
                    } catch (Throwable unused4) {
                        str3 = null;
                    }
                    advancedHardwareInfo.eglVersion = str3;
                }
            } catch (Throwable unused5) {
            }
        }
        if (advancedHardwareInfo.glVersion == null && advancedHardwareInfo.eglVersion == null) {
            try {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                Class<?>[] clsArr = new Class[1];
                i5 = 0;
                try {
                    clsArr[0] = String.class;
                    Method method3 = cls2.getMethod("get", clsArr);
                    String[] strArr7 = {"ro.opengles.version", "ro.hardware.egl", "ro.board.platform"};
                    for (int i12 = 0; i12 < 3; i12++) {
                        str4 = null;
                        try {
                            String str15 = (String) method3.invoke(null, strArr7[i12]);
                            if (str15 != null && !str15.isEmpty()) {
                                str5 = "OpenGL ES " + str15;
                                break;
                            }
                        } catch (Throwable th7) {
                            th = th7;
                            Log.w("OpenGL", "Reflection failed", th);
                            str5 = str4;
                        }
                    }
                    str4 = null;
                } catch (Throwable th8) {
                    th = th8;
                    str4 = null;
                }
            } catch (Throwable th9) {
                th = th9;
                str4 = null;
                i5 = 0;
            }
            str5 = str4;
            advancedHardwareInfo.glVersion = str5;
        } else {
            i5 = 0;
        }
        if (advancedHardwareInfo.glVersion == null) {
            String str16 = Build.MANUFACTURER;
            Locale locale2 = Locale.US;
            String lowerCase3 = str16.toLowerCase(locale2);
            String lowerCase4 = Build.MODEL.toLowerCase(locale2);
            String str17 = "OpenGL ES 3.2";
            if (lowerCase3.contains("qualcomm") || lowerCase4.contains("qcom")) {
                if (!lowerCase4.contains("8") && !lowerCase4.contains("9")) {
                    str17 = "OpenGL ES 3.0";
                }
            } else if (!lowerCase3.contains(charSequence) && !lowerCase3.contains("honor")) {
                str17 = "OpenGL ES 2.0";
            } else if (!lowerCase4.contains("kirin 9")) {
                str17 = "OpenGL ES 3.1";
            }
            advancedHardwareInfo.glVersion = str17;
            advancedHardwareInfo.isGLES30Supported = true;
        }
        m83351a(advancedHardwareInfo);
        long jNanoTime2 = System.nanoTime();
        for (int i13 = i5; i13 < 60; i13++) {
        }
        long jNanoTime3 = (System.nanoTime() - jNanoTime2) / C11367C.MICROS_PER_SECOND;
        advancedHardwareInfo.sustainedFps = jNanoTime3 <= 0 ? 60.0f : 60000.0f / jNanoTime3;
        File file2 = new File(this.f75586a.getCacheDir(), "iotest.bin");
        byte[] bArr = new byte[2097152];
        long jNanoTime4 = System.nanoTime();
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                fileOutputStream.write(bArr);
                fileOutputStream.close();
                jNanoTime = (long) ((((double) 2097152) / ((System.nanoTime() - jNanoTime4) / 1.0E9d)) / 1000000.0d);
                file2.delete();
            } finally {
            }
        } catch (Throwable unused6) {
            jNanoTime = -1;
        }
        advancedHardwareInfo.storageSpeedMBps = jNanoTime;
    }

    public int getDynamicScore() {
        return this.f75587b.m83361a();
    }

    public GradingResult getFullPerformanceReport() {
        if (AbstractC23961e.f75519a) {
            Log.d("DevicePerformanceGrader", "Getting full performance report");
        }
        if (this.f75588c == null) {
            PerformanceData performanceData = new PerformanceData();
            this.f75588c = performanceData;
            performanceData.advancedInfo = new AdvancedHardwareInfo();
            m83357b(this.f75588c);
        }
        PerformanceData performanceData2 = this.f75588c;
        performanceData2.cpuUsage = m83354c();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) this.f75586a.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        performanceData2.memoryUsage = memoryInfo.totalMem - memoryInfo.availMem;
        AdvancedHardwareInfo advancedHardwareInfo = performanceData2.advancedInfo;
        advancedHardwareInfo.cpuTemperature = m83353b();
        if (Build.VERSION.SDK_INT >= 29) {
            advancedHardwareInfo.thermalStatus = ((PowerManager) this.f75586a.getSystemService("power")).getCurrentThermalStatus();
        }
        m83356a(this.f75588c);
        GradingResult gradingResult = new GradingResult();
        PerformanceData performanceData3 = this.f75588c;
        gradingResult.data = performanceData3;
        AdvancedHardwareInfo advancedHardwareInfo2 = performanceData3.advancedInfo;
        StringBuilder sb = new StringBuilder("=== 设备性能评分报告 ===\n");
        sb.append(String.format(Locale.getDefault(), "CPU评分: %d/30 (核心数: %d, 最大频率: %.1fMHz, 使用率: %.1f%%)\n", Integer.valueOf(performanceData3.cpuScore), Integer.valueOf(performanceData3.cpuCores), Float.valueOf(performanceData3.cpuMaxFreqMHz), Float.valueOf(performanceData3.cpuUsage)));
        sb.append(String.format("GPU评分: %d/30 (型号: %s)\n", Integer.valueOf(performanceData3.gpuScore), performanceData3.gpuModel));
        sb.append(String.format("内存评分: %d/20 (使用量: %dMB/总内存: %dMB, 使用率: %.1f%%)\n", Integer.valueOf(performanceData3.memoryScore), Long.valueOf(performanceData3.memoryUsage / 1048576), Long.valueOf(performanceData3.totalMemory / 1048576), Float.valueOf((performanceData3.memoryUsage * 100.0f) / performanceData3.totalMemory)));
        sb.append(String.format("分辨率评分: %d/20\n", Integer.valueOf(performanceData3.resolutionScore)));
        sb.append("\n=== 高级硬件信息 ===\n");
        sb.append("ABI支持: " + advancedHardwareInfo2.supportedABIs + "\n");
        String str = advancedHardwareInfo2.glVersion;
        if (str == null) {
            str = "未知";
        }
        sb.append("OpenGL版本: " + str + "\n");
        String str2 = advancedHardwareInfo2.eglVersion;
        sb.append("EGL版本: " + (str2 != null ? str2 : "未知") + "\n");
        sb.append("支持GLES3.0+: " + advancedHardwareInfo2.isGLES30Supported + "\n");
        sb.append(String.format("存储速度: %d MB/s\n", Long.valueOf(advancedHardwareInfo2.storageSpeedMBps)));
        sb.append(String.format("可持续帧率: %.1f FPS\n", Float.valueOf(advancedHardwareInfo2.sustainedFps)));
        if (!Float.isNaN(advancedHardwareInfo2.cpuTemperature)) {
            sb.append(String.format("CPU温度: %.1f°C\n", Float.valueOf(advancedHardwareInfo2.cpuTemperature)));
        }
        sb.append("大小核架构: " + (advancedHardwareInfo2.hasBigLittleArch ? "是" : "否") + "\n");
        if (advancedHardwareInfo2.hasBigLittleArch) {
            sb.append(String.format("大核数量: %d (高性能核心)\n", Integer.valueOf(advancedHardwareInfo2.bigCoreCount)));
            sb.append(String.format("小核数量: %d (高能效核心)\n", Integer.valueOf(advancedHardwareInfo2.littleCoreCount)));
        }
        sb.append("\n----------------------\n");
        sb.append(String.format("总分: %d/100\n", Integer.valueOf(performanceData3.totalScore)));
        int i = performanceData3.totalScore;
        sb.append("设备等级: " + (i >= 80 ? "旗舰级" : i >= 60 ? "高端" : i >= 40 ? "中端" : "低端") + "\n");
        int i2 = performanceData3.totalScore;
        sb.append("优化建议: ".concat(i2 >= 80 ? "可以启用所有高级图形特效，包括高清纹理、复杂着色器、后处理效果等" : i2 >= 60 ? "建议启用部分特效，但降低抗锯齿等级或阴影质量" : i2 >= 40 ? "建议使用中等画质设置，禁用抗锯齿和部分后处理效果" : "建议使用最低画质设置，禁用所有非必要特效"));
        gradingResult.report = sb.toString();
        if (AbstractC23961e.f75519a) {
            Log.d("DevicePerformanceGrader", "Performance report generated, total score: " + gradingResult.data.totalScore);
        }
        return gradingResult;
    }

    public C23970d getMonitor() {
        return this.f75587b;
    }

    public Map<String, Object> getStaticPerformanceDataMap() {
        if (this.f75589d == null) {
            synchronized (this.f75590e) {
                try {
                    if (this.f75589d == null) {
                        if (this.f75588c == null) {
                            PerformanceData performanceData = new PerformanceData();
                            this.f75588c = performanceData;
                            performanceData.advancedInfo = new AdvancedHardwareInfo();
                            m83357b(this.f75588c);
                        }
                        m83356a(this.f75588c);
                        HashMap map = new HashMap();
                        map.put("cpu_cores", Integer.valueOf(this.f75588c.cpuCores));
                        map.put("cpu_max_freq_mhz", Float.valueOf(this.f75588c.cpuMaxFreqMHz));
                        map.put("cpu_score", Integer.valueOf(this.f75588c.cpuScore));
                        String str = this.f75588c.gpuModel;
                        if (str == null) {
                            str = "";
                        }
                        map.put("gpu_model", str);
                        map.put("gpu_score", Integer.valueOf(this.f75588c.gpuScore));
                        map.put("total_memory", Long.valueOf(this.f75588c.totalMemory));
                        map.put("memory_score", Integer.valueOf(this.f75588c.memoryScore));
                        map.put("resolution_score", Integer.valueOf(this.f75588c.resolutionScore));
                        map.put(C4569s.f11685k, Integer.valueOf(this.f75588c.totalScore));
                        AdvancedHardwareInfo advancedHardwareInfo = this.f75588c.advancedInfo;
                        String str2 = advancedHardwareInfo.supportedABIs;
                        if (str2 == null) {
                            str2 = "";
                        }
                        map.put("supported_abis", str2);
                        String str3 = advancedHardwareInfo.glVersion;
                        if (str3 == null) {
                            str3 = "";
                        }
                        map.put("gl_version", str3);
                        String str4 = advancedHardwareInfo.eglVersion;
                        if (str4 == null) {
                            str4 = "";
                        }
                        map.put("egl_version", str4);
                        map.put("is_gles30_supported", Boolean.valueOf(advancedHardwareInfo.isGLES30Supported));
                        map.put("sustained_fps", Float.valueOf(advancedHardwareInfo.sustainedFps));
                        map.put("storage_speed_mbps", Long.valueOf(advancedHardwareInfo.storageSpeedMBps));
                        map.put("has_big_little_arch", Boolean.valueOf(advancedHardwareInfo.hasBigLittleArch));
                        map.put("big_core_count", Integer.valueOf(advancedHardwareInfo.bigCoreCount));
                        map.put("little_core_count", Integer.valueOf(advancedHardwareInfo.littleCoreCount));
                        this.f75589d = map;
                        if (AbstractC23961e.f75519a) {
                            Log.d("DevicePerformanceGrader", "getStaticPerformanceDataMap: static map created, total=" + this.f75588c.totalScore);
                        }
                    }
                } finally {
                }
            }
        }
        C23970d c23970d = this.f75587b;
        float f = c23970d != null ? c23970d.f75603e : 0.0f;
        C23970d c23970d2 = this.f75587b;
        float f2 = c23970d2 != null ? c23970d2.f75604f : 0.0f;
        C23970d c23970d3 = this.f75587b;
        int i = c23970d3 != null ? c23970d3.f75605g : 0;
        PerformanceData performanceData2 = this.f75588c;
        long j = performanceData2 != null ? performanceData2.totalMemory : 0L;
        synchronized (this.f75590e) {
            this.f75589d.put("cpu_usage", Float.valueOf(f));
            this.f75589d.put("memory_usage", Long.valueOf((long) (j * f2)));
            this.f75589d.put("thermal_status", Integer.valueOf(i));
        }
        if (AbstractC23961e.f75519a) {
            Log.d("DevicePerformanceGrader", "getStaticPerformanceDataMap: cpu_usage=" + f + " mem_ratio=" + f2 + " thermal=" + i);
        }
        return this.f75589d;
    }

    public int getTotalScore() {
        if (this.f75588c == null) {
            PerformanceData performanceData = new PerformanceData();
            this.f75588c = performanceData;
            performanceData.advancedInfo = new AdvancedHardwareInfo();
            m83357b(this.f75588c);
        }
        PerformanceData performanceData2 = this.f75588c;
        performanceData2.cpuUsage = m83354c();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ActivityManager activityManager = (ActivityManager) this.f75586a.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(memoryInfo);
        }
        performanceData2.memoryUsage = memoryInfo.totalMem - memoryInfo.availMem;
        AdvancedHardwareInfo advancedHardwareInfo = performanceData2.advancedInfo;
        advancedHardwareInfo.cpuTemperature = m83353b();
        if (Build.VERSION.SDK_INT >= 29) {
            advancedHardwareInfo.thermalStatus = ((PowerManager) this.f75586a.getSystemService("power")).getCurrentThermalStatus();
        }
        m83356a(this.f75588c);
        if (AbstractC23961e.f75519a) {
            Log.d("DevicePerformanceGrader", "getTotalScore: " + this.f75588c.totalScore);
        }
        return this.f75588c.totalScore;
    }

    public boolean isHighConsumption() {
        int i;
        C23970d c23970d = this.f75587b;
        c23970d.getClass();
        if (System.currentTimeMillis() >= c23970d.f75601c && !c23970d.m83362b()) {
            if (!c23970d.f75600b && System.currentTimeMillis() - c23970d.f75602d > 1000) {
                c23970d.m83363c();
            }
            int iM83359a = C23970d.m83359a(c23970d.f75603e);
            int iM83360b = C23970d.m83360b(c23970d.f75604f);
            switch (c23970d.f75605g) {
                case 1:
                    i = 80;
                    break;
                case 2:
                    i = 50;
                    break;
                case 3:
                    i = 25;
                    break;
                case 4:
                    i = 10;
                    break;
                case 5:
                    i = 5;
                    break;
                case 6:
                    i = 0;
                    break;
                default:
                    i = 100;
                    break;
            }
            int i2 = c23970d.f75607i;
            if (iM83359a > i2 && iM83360b > i2 && i > i2) {
                return false;
            }
        }
        return true;
    }

    public void startMonitoring(PerformanceMonitorCallback performanceMonitorCallback, long j) {
        C23970d c23970d = this.f75587b;
        if (c23970d.f75600b) {
            if (AbstractC23961e.f75519a) {
                Log.d("PerformanceMonitor", "Already monitoring, skipping");
            }
        } else {
            if (AbstractC23961e.f75519a) {
                Log.d("PerformanceMonitor", "Starting performance monitoring");
            }
            c23970d.f75600b = true;
            new RunnableC23969c(c23970d, performanceMonitorCallback, j).run();
        }
    }

    public void stopMonitoring() {
        C23970d c23970d = this.f75587b;
        if (AbstractC23961e.f75519a) {
            c23970d.getClass();
            Log.d("PerformanceMonitor", "Stopping performance monitoring");
        }
        c23970d.f75600b = false;
        c23970d.f75599a.removeCallbacksAndMessages(null);
    }

    /* JADX INFO: renamed from: a */
    public static void m83351a(AdvancedHardwareInfo advancedHardwareInfo) {
        BufferedReader bufferedReader;
        try {
            File[] fileArrListFiles = new File("/sys/devices/system/cpu/").listFiles(new FileFilter() { // from class: com.varbto.utils.performance.DevicePerformanceGrader$$ExternalSyntheticLambda1
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    return file.getName().matches("cpu[0-9]+");
                }
            });
            if (fileArrListFiles != null && fileArrListFiles.length != 0) {
                HashSet<Long> hashSet = new HashSet();
                for (File file : fileArrListFiles) {
                    File file2 = new File(file, "cpufreq/cpuinfo_max_freq");
                    if (file2.exists()) {
                        bufferedReader = new BufferedReader(new FileReader(file2));
                        try {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                try {
                                    hashSet.add(Long.valueOf(Long.parseLong(line)));
                                } catch (Throwable unused) {
                                }
                            }
                            bufferedReader.close();
                        } finally {
                        }
                    }
                }
                boolean z = hashSet.size() > 1;
                advancedHardwareInfo.hasBigLittleArch = z;
                if (z) {
                    long jLongValue = Long.MIN_VALUE;
                    long jLongValue2 = LongCompanionObject.MAX_VALUE;
                    for (Long l : hashSet) {
                        if (l != null) {
                            if (l.longValue() > jLongValue) {
                                jLongValue = l.longValue();
                            }
                            if (l.longValue() < jLongValue2) {
                                jLongValue2 = l.longValue();
                            }
                        }
                    }
                    long j = (jLongValue + jLongValue2) / 2;
                    for (File file3 : fileArrListFiles) {
                        File file4 = new File(file3, "cpufreq/cpuinfo_max_freq");
                        if (file4.exists()) {
                            bufferedReader = new BufferedReader(new FileReader(file4));
                            try {
                                String line2 = bufferedReader.readLine();
                                if (line2 != null) {
                                    try {
                                        if (Long.parseLong(line2) >= j) {
                                            advancedHardwareInfo.bigCoreCount++;
                                        } else {
                                            advancedHardwareInfo.littleCoreCount++;
                                        }
                                    } catch (Throwable unused2) {
                                    }
                                }
                                bufferedReader.close();
                            } finally {
                            }
                        }
                    }
                    return;
                }
                return;
            }
            advancedHardwareInfo.hasBigLittleArch = false;
        } catch (Throwable th) {
            if (AbstractC23961e.f75519a) {
                Log.e("CPU", "Failed to detect big.LITTLE architecture", th);
            }
            advancedHardwareInfo.hasBigLittleArch = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0159  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m83356a(PerformanceData performanceData) {
        int i;
        int i2;
        String str;
        char c;
        int iMax;
        long j = performanceData.totalMemory / FileSizeUnit.f59738GB;
        float f = performanceData.cpuMaxFreqMHz / 1000.0f;
        AdvancedHardwareInfo advancedHardwareInfo = performanceData.advancedInfo;
        if (j >= 16) {
            performanceData.memoryScore = 20;
            i = 3;
        } else if (j >= 12) {
            performanceData.memoryScore = 17;
            i = 2;
        } else if (j >= 8) {
            performanceData.memoryScore = 14;
            i = 1;
        } else {
            if (j < 4) {
                performanceData.memoryScore = 6;
                i2 = 3;
            } else if (j < 6) {
                performanceData.memoryScore = 10;
                i2 = 1;
            } else {
                performanceData.memoryScore = 12;
                i = 0;
                i2 = 0;
                if (f >= 3.0f) {
                    i += 2;
                    performanceData.cpuScore = 30;
                } else if (f >= 2.6f) {
                    i++;
                    performanceData.cpuScore = 24;
                } else if (f < 1.8f) {
                    i2 += 2;
                    performanceData.cpuScore = 10;
                } else if (f < 2.0f) {
                    i2++;
                    performanceData.cpuScore = 15;
                } else {
                    performanceData.cpuScore = 20;
                }
                if (advancedHardwareInfo != null && advancedHardwareInfo.hasBigLittleArch && advancedHardwareInfo.bigCoreCount >= 4) {
                    i++;
                } else if (advancedHardwareInfo != null || !advancedHardwareInfo.hasBigLittleArch || advancedHardwareInfo.bigCoreCount <= 1) {
                    i2++;
                }
                str = performanceData.gpuModel;
                if (str == null || str.isEmpty() || str.equals("Unknown GPU")) {
                    c = 0;
                } else {
                    String lowerCase = str.toLowerCase(Locale.US);
                    if (lowerCase.matches(".*adreno.*[789]\\d{2}.*") || lowerCase.matches(".*mali.g[89]\\d{2}.*") || lowerCase.matches(".*mali.g7[1-9]\\d.*")) {
                        c = 3;
                    } else if (lowerCase.matches(".*adreno.*[345]\\d{2}.*") || lowerCase.matches(".*mali.g3[0-9].*") || lowerCase.matches(".*mali.t.*") || lowerCase.matches(".*mali.[0-9]{3}.*") || lowerCase.contains("powervr")) {
                        c = 1;
                    } else if (lowerCase.matches(".*adreno.*6\\d{2}.*") || lowerCase.matches(".*mali.g[567]\\d.*")) {
                        c = 2;
                    }
                }
                if (c == 3) {
                    i++;
                    performanceData.gpuScore = 30;
                } else if (c == 1) {
                    i2++;
                    performanceData.gpuScore = 10;
                } else if (c == 2) {
                    performanceData.gpuScore = 20;
                } else {
                    performanceData.gpuScore = 15;
                }
                DisplayMetrics displayMetrics = this.f75586a.getResources().getDisplayMetrics();
                iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
                if (iMax >= 2800) {
                    i++;
                } else if (iMax < 1280) {
                    i2++;
                }
                if (advancedHardwareInfo != null && advancedHardwareInfo.storageSpeedMBps >= 800) {
                    i++;
                } else if (advancedHardwareInfo != null) {
                    long j2 = advancedHardwareInfo.storageSpeedMBps;
                    if (j2 > 0 && j2 < 200) {
                        i2++;
                    }
                }
                int i3 = i - i2;
                int i4 = (i3 * 5) + 50;
                performanceData.totalScore = i4;
                performanceData.totalScore = Math.max(0, Math.min(100, i4));
                if (AbstractC23961e.f75519a) {
                    Log.d("DeviceScore", "highVotes=" + i + " lowVotes=" + i2 + " netVotes=" + i3 + " totalScore=" + performanceData.totalScore);
                    return;
                }
                return;
            }
            i = 0;
            if (f >= 3.0f) {
            }
            if (advancedHardwareInfo != null) {
                if (advancedHardwareInfo != null) {
                    i2++;
                }
            }
            str = performanceData.gpuModel;
            if (str == null) {
                c = 0;
            }
            if (c == 3) {
            }
            DisplayMetrics displayMetrics2 = this.f75586a.getResources().getDisplayMetrics();
            iMax = Math.max(displayMetrics2.widthPixels, displayMetrics2.heightPixels);
            if (iMax >= 2800) {
            }
            if (advancedHardwareInfo != null) {
                if (advancedHardwareInfo != null) {
                }
            }
            int i32 = i - i2;
            int i42 = (i32 * 5) + 50;
            performanceData.totalScore = i42;
            performanceData.totalScore = Math.max(0, Math.min(100, i42));
            if (AbstractC23961e.f75519a) {
            }
        }
        i2 = 0;
        if (f >= 3.0f) {
        }
        if (advancedHardwareInfo != null) {
        }
        str = performanceData.gpuModel;
        if (str == null) {
        }
        if (c == 3) {
        }
        DisplayMetrics displayMetrics22 = this.f75586a.getResources().getDisplayMetrics();
        iMax = Math.max(displayMetrics22.widthPixels, displayMetrics22.heightPixels);
        if (iMax >= 2800) {
        }
        if (advancedHardwareInfo != null) {
        }
        int i322 = i - i2;
        int i422 = (i322 * 5) + 50;
        performanceData.totalScore = i422;
        performanceData.totalScore = Math.max(0, Math.min(100, i422));
        if (AbstractC23961e.f75519a) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static float m83353b() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader("/sys/class/thermal/thermal_zone0/temp"));
            try {
                float f = Float.parseFloat(bufferedReader.readLine()) / 1000.0f;
                bufferedReader.close();
                return f;
            } finally {
            }
        } catch (Throwable unused) {
            return Float.NaN;
        }
    }
}
