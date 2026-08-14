package com.ali.alihadeviceevaluator.cpu;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class AliHACPUInfo {
    public int mCPUCore;
    public float mCPUMinFreq;
    public float mCPUMaxFreq = 0.0f;
    public float mCPUAvgFreq = Float.MAX_VALUE;
    public int mCPUScore = -1;
    public float[] m8CoreFreqStage = {1.9f, 1.8f, 1.7f, 1.5f, 1.4f, 1.2f, 1.0f, 0.9f, 0.8f};
    public float[] mCoreFreqStage = {2.4f, 2.2f, 2.0f, 1.8f, 1.5f, 1.3f, 1.2f, 1.0f, 0.9f};

    public final void fetchCPUInfo() {
        FileReader fileReader;
        float[] fArr;
        float f;
        int i;
        BufferedReader bufferedReader;
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        this.mCPUCore = iAvailableProcessors;
        if (iAvailableProcessors <= 0) {
            return;
        }
        BufferedReader bufferedReader2 = null;
        try {
            fArr = new float[iAvailableProcessors];
            f = 0.0f;
            i = 0;
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
            fileReader = null;
        }
        while (true) {
            try {
                if (i >= this.mCPUCore) {
                    break;
                }
                File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
                if (file.exists()) {
                    fileReader = new FileReader(file);
                    try {
                        BufferedReader bufferedReader3 = new BufferedReader(fileReader);
                        try {
                            if (bufferedReader3.readLine() != null) {
                                float f2 = Long.parseLong(r4) / 1000000.0f;
                                fArr[i] = f2;
                                if (this.mCPUMaxFreq < f2) {
                                    this.mCPUMaxFreq = f2;
                                }
                                if (this.mCPUMinFreq > f2) {
                                    this.mCPUMinFreq = f2;
                                }
                                f += f2;
                            }
                            try {
                                fileReader.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            bufferedReader = bufferedReader3;
                        } catch (Throwable th2) {
                            th = th2;
                            bufferedReader2 = bufferedReader3;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        bufferedReader2 = bufferedReader;
                    }
                }
                i++;
            } catch (Throwable th4) {
                th = th4;
                fileReader = null;
            }
            bufferedReader2 = bufferedReader;
            try {
                th.printStackTrace();
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                }
                if (fileReader != null) {
                    try {
                        fileReader.close();
                        return;
                    } catch (IOException e3) {
                        e3.printStackTrace();
                        return;
                    }
                }
                return;
            } finally {
            }
        }
        this.mCPUAvgFreq = Math.round((f * 100.0f) / r5) / 100;
        if (bufferedReader != null) {
            try {
                bufferedReader.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002c A[PHI: r0
  0x002c: PHI (r0v10 int) = (r0v3 int), (r0v4 int) binds: [B:15:0x002a, B:23:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    @Deprecated
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void evaluateCPUScore() {
        float[] fArr;
        fetchCPUInfo();
        int i = 8;
        if (this.mCPUCore >= 8) {
            fArr = this.m8CoreFreqStage;
        } else {
            fArr = this.mCoreFreqStage;
        }
        int i2 = 0;
        while (true) {
            if (i2 >= fArr.length) {
                i2 = 9;
                break;
            } else if (this.mCPUMaxFreq >= fArr[i2]) {
                break;
            } else {
                i2++;
            }
        }
        int i3 = 10;
        int i4 = 10 - i2;
        int i5 = this.mCPUCore;
        if (i5 < 16) {
            if (i5 >= 8) {
                i = 9;
            } else {
                i3 = 6;
                if (i5 < 6) {
                    i = 4;
                    if (i5 >= 4) {
                        i = i3;
                    } else if (i5 < 2) {
                        i = 0;
                    }
                }
            }
        }
        this.mCPUScore = (int) ((i4 * 0.6f) + (i * 0.4f));
    }
}
