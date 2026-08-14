package com.ali.alihadeviceevaluator.cpu;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.util.Log;
import com.ali.alihadeviceevaluator.util.BigNumUtils;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.kuaishou.weapon.p887p0.C13009t;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class AliHACPUTracker implements Runnable {
    public static final int[] PROCESS_STATS_FORMAT = {32, MediaPlayer.MEDIA_PLAYER_OPTION_SET_LIVE_ABR_BITRATE_4UP_CEILING, 32, 32, 32, 32, 32, 32, 32, 8224, 32, 8224, 32, 8224, 8224};
    public static final int[] SYSTEM_CPU_FORMAT = {MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 8224, 8224, 8224, 8224, 8224, 8224, 8224};
    public int lastRelIdleTime;
    public long mBaseIdleTime;
    public long mBaseIoWaitTime;
    public long mBaseIrqTime;
    public long mBaseSoftIrqTime;
    public long mBaseSystemTime;
    public long mBaseUserTime;
    public Handler mCPUHandler;
    public long mProcessBaseSystemTime;
    public long mProcessBaseUserTime;
    public Method readProcFile;
    public String statFile;
    public final long[] statsData = new long[4];
    public long[] sysCpu = new long[7];
    public float mCpuPercent = -1.0f;
    public float mCurProcessCpuPercent = -1.0f;
    public ReadWriteLock peakCpuLock = new ReentrantReadWriteLock();
    public ReadWriteLock peakCurProCpuLock = new ReentrantReadWriteLock();
    public long mDeltaDuration = 7000;
    public long mFirstDeltaDuration = 2000;
    public volatile boolean open = true;
    public volatile boolean initCpu = true;
    public volatile double o_cpu = 0.0d;
    public volatile double o_idle = 0.0d;

    public AliHACPUTracker(int i, Handler handler) {
        if (handler != null) {
            this.mCPUHandler = handler;
        } else {
            HandlerThread handlerThread = new HandlerThread("CpuTracker");
            handlerThread.start();
            this.mCPUHandler = new Handler(handlerThread.getLooper());
        }
        init(i);
    }

    public final void init(int i) {
        try {
            this.statFile = "/proc/" + i + "/stat";
            Method method = Process.class.getMethod("readProcFile", String.class, int[].class, String[].class, long[].class, float[].class);
            this.readProcFile = method;
            method.setAccessible(true);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.initCpu) {
                this.mCPUHandler.postDelayed(this, this.mFirstDeltaDuration);
            } else if (this.open) {
                this.mCPUHandler.postDelayed(this, this.mDeltaDuration);
            }
            updateCpuPercent();
            updateCurProcessCpuPercent();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public float peakCpuPercent() {
        this.peakCpuLock.readLock().lock();
        float f = this.mCpuPercent;
        this.peakCpuLock.readLock().unlock();
        return f;
    }

    public float peakCurProcessCpuPercent() {
        this.peakCurProCpuLock.readLock().lock();
        float f = this.mCurProcessCpuPercent;
        this.peakCurProCpuLock.readLock().unlock();
        return f;
    }

    public float updateCpuPercent() {
        float f;
        RandomAccessFile randomAccessFile;
        double d;
        double d2;
        this.peakCpuLock.writeLock().lock();
        RandomAccessFile randomAccessFile2 = null;
        if (this.initCpu) {
            this.initCpu = false;
            try {
                RandomAccessFile randomAccessFile3 = new RandomAccessFile("/proc/stat", C13009t.f54750k);
                try {
                    String[] strArrSplit = randomAccessFile3.readLine().split(TextNode.PADDING_TEXT);
                    this.o_idle = Double.parseDouble(strArrSplit[5]);
                    this.o_cpu = Double.parseDouble(strArrSplit[2]) + Double.parseDouble(strArrSplit[3]) + Double.parseDouble(strArrSplit[4]) + Double.parseDouble(strArrSplit[6]) + Double.parseDouble(strArrSplit[8]) + Double.parseDouble(strArrSplit[7]);
                    closeRandomAccessFile(randomAccessFile3);
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile2 = randomAccessFile3;
                    try {
                        th.printStackTrace();
                        closeRandomAccessFile(randomAccessFile2);
                    } finally {
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
            f = 0.0f;
        } else {
            try {
                RandomAccessFile randomAccessFile4 = new RandomAccessFile("/proc/stat", C13009t.f54750k);
                try {
                    String[] strArrSplit2 = randomAccessFile4.readLine().split(TextNode.PADDING_TEXT);
                    double d3 = Double.parseDouble(strArrSplit2[5]);
                    double d4 = Double.parseDouble(strArrSplit2[2]) + Double.parseDouble(strArrSplit2[3]) + Double.parseDouble(strArrSplit2[4]) + Double.parseDouble(strArrSplit2[6]) + Double.parseDouble(strArrSplit2[8]) + Double.parseDouble(strArrSplit2[7]);
                    double d5 = d4 + d3;
                    try {
                        double d6 = 0.0d;
                        if (0.0d != d5 - (this.o_cpu + this.o_idle)) {
                            try {
                                d = d3;
                                d2 = d4;
                                double dDiv = BigNumUtils.div((d4 - this.o_cpu) * 100.0d, d5 - (this.o_cpu + this.o_idle), 2);
                                if (dDiv >= 0.0d) {
                                    d6 = dDiv > 100.0d ? 100.0d : dDiv;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                randomAccessFile2 = randomAccessFile4;
                                f = 0.0f;
                                try {
                                    th.printStackTrace();
                                    this.peakCpuLock.writeLock().unlock();
                                    return f;
                                } finally {
                                }
                            }
                        } else {
                            d = d3;
                            d2 = d4;
                        }
                        this.o_cpu = d2;
                        this.o_idle = d;
                        f = (float) d6;
                        try {
                            this.mCpuPercent = f;
                            closeRandomAccessFile(randomAccessFile4);
                        } catch (Throwable th4) {
                            th = th4;
                            randomAccessFile2 = randomAccessFile4;
                            th.printStackTrace();
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        randomAccessFile = randomAccessFile4;
                        randomAccessFile2 = randomAccessFile;
                        f = 0.0f;
                        th.printStackTrace();
                        this.peakCpuLock.writeLock().unlock();
                        return f;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    randomAccessFile = randomAccessFile4;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
        this.peakCpuLock.writeLock().unlock();
        return f;
    }

    public float updateCurProcessCpuPercent() {
        float f;
        float fDiv;
        if (this.readProcFile == null || this.statFile == null) {
            Log.e("CpuTracker", "readProcFile : " + this.readProcFile + ", statFile : " + this.statFile);
            return 0.0f;
        }
        this.peakCurProCpuLock.writeLock().lock();
        try {
            try {
                if (!((Boolean) this.readProcFile.invoke(null, this.statFile, PROCESS_STATS_FORMAT, null, this.statsData, null)).booleanValue() || !((Boolean) this.readProcFile.invoke(null, "/proc/stat", SYSTEM_CPU_FORMAT, null, this.sysCpu, null)).booleanValue()) {
                    this.peakCurProCpuLock.writeLock().unlock();
                    return 0.0f;
                }
                long[] jArr = this.statsData;
                int i = (int) (jArr[2] - this.mProcessBaseUserTime);
                int i2 = (int) (jArr[3] - this.mProcessBaseSystemTime);
                long[] jArr2 = this.sysCpu;
                long j = jArr2[0] + jArr2[1];
                long j2 = jArr2[2];
                long j3 = jArr2[3];
                long j4 = jArr2[4];
                long j5 = jArr2[5];
                long j6 = jArr2[6];
                int i3 = (int) (j - this.mBaseUserTime);
                int i4 = (int) (j2 - this.mBaseSystemTime);
                int i5 = (int) (j4 - this.mBaseIoWaitTime);
                int i6 = (int) (j5 - this.mBaseIrqTime);
                int i7 = (int) (j6 - this.mBaseSoftIrqTime);
                int i8 = (int) (j3 - this.mBaseIdleTime);
                if (i8 <= 1) {
                    i8 = this.lastRelIdleTime;
                }
                int i9 = i3 + i4 + i5 + i6 + i7 + i8;
                if (i9 > 1) {
                    fDiv = BigNumUtils.div((i + i2) * 100, i9, 2);
                    try {
                        this.mCurProcessCpuPercent = fDiv;
                    } catch (Exception e) {
                        e = e;
                        f = fDiv;
                    }
                } else {
                    fDiv = 0.0f;
                }
                long[] jArr3 = this.statsData;
                this.mProcessBaseUserTime = jArr3[2];
                this.mProcessBaseSystemTime = jArr3[3];
                this.mBaseUserTime = j;
                this.mBaseSystemTime = j2;
                this.mBaseIdleTime = j3;
                this.mBaseIoWaitTime = j4;
                this.mBaseIrqTime = j5;
                this.mBaseSoftIrqTime = j6;
                this.lastRelIdleTime = i8;
                this.peakCurProCpuLock.writeLock().unlock();
                return fDiv;
            } catch (Exception e2) {
                e = e2;
                f = 0.0f;
            }
            e.printStackTrace();
            this.peakCurProCpuLock.writeLock().unlock();
            return f;
        } catch (Throwable th) {
            this.peakCurProCpuLock.writeLock().unlock();
            throw th;
        }
    }

    public final void closeRandomAccessFile(RandomAccessFile randomAccessFile) {
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
