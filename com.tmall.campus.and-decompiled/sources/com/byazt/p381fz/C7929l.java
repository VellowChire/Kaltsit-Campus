package com.byazt.p381fz;

import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ydj.C10890g;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.pangle.util.FieldUtils;
import java.io.FileDescriptor;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;

/* JADX INFO: renamed from: com.byazt.fz.l */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 735, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public class C7929l implements InterfaceC7938z {

    /* JADX INFO: renamed from: vf */
    public static final long f33995vf = Os.sysconf(OsConstants._SC_PAGESIZE);

    /* JADX INFO: renamed from: a */
    public final FileDescriptor f33996a;

    /* JADX INFO: renamed from: dt */
    public final long f33997dt;

    /* JADX INFO: renamed from: t */
    public final long f33998t;

    public C7929l(FileDescriptor fileDescriptor, long j, long j2) {
        this.f33996a = fileDescriptor;
        this.f33998t = j;
        this.f33997dt = j2;
    }

    @Override // com.byazt.p381fz.InterfaceC7938z
    /* JADX INFO: renamed from: vf */
    public long mo35134vf() {
        return this.f33997dt;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x012d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00d8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    @Override // com.byazt.p381fz.InterfaceC7938z
    /* JADX INFO: renamed from: vf */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo35135vf(InterfaceC7923fo interfaceC7923fo, long j, int i) throws Throwable {
        long j2;
        int iIntValue;
        long jMmap;
        ByteBuffer byteBuffer;
        long j3 = this.f33998t + j;
        long j4 = f33995vf;
        long j5 = (j3 / j4) * j4;
        int i2 = (int) (j3 - j5);
        long j6 = i + i2;
        try {
            try {
                try {
                    ByteBuffer byteBuffer2 = null;
                    if (C10890g.m53124fo()) {
                        try {
                            iIntValue = ((Integer) FieldUtils.readField(OsConstants.class.getField("MAP_POPULATE"), (Object) null)).intValue();
                        } catch (IllegalAccessException e) {
                            C7565w.m32366vf(e);
                            iIntValue = 0;
                        } catch (Exception e2) {
                            C7565w.m32366vf(e2);
                            iIntValue = 0;
                        }
                        jMmap = Os.mmap(0L, j6, OsConstants.PROT_READ, OsConstants.MAP_SHARED | iIntValue, this.f33996a, j5);
                        try {
                            if (!C10890g.m53130l()) {
                                try {
                                    Class<?> cls = Class.forName("java.nio.DirectByteBuffer");
                                    Class<?>[] clsArr = {Integer.TYPE, Long.TYPE, FileDescriptor.class, Runnable.class, Boolean.TYPE};
                                    Constructor<?> constructor = cls.getConstructor(clsArr);
                                    if (constructor == null) {
                                        constructor = cls.getDeclaredConstructor(clsArr);
                                    }
                                    if (constructor != null) {
                                        constructor.setAccessible(true);
                                        byteBuffer = (ByteBuffer) constructor.newInstance(Integer.valueOf(i), Long.valueOf(((long) i2) + jMmap), this.f33996a, null, Boolean.TRUE);
                                        byteBuffer2 = byteBuffer;
                                    }
                                } catch (ClassNotFoundException e3) {
                                    C7565w.m32366vf(e3);
                                } catch (IllegalAccessException e4) {
                                    C7565w.m32366vf(e4);
                                } catch (InstantiationException e5) {
                                    C7565w.m32366vf(e5);
                                } catch (InvocationTargetException e6) {
                                    C7565w.m32366vf(e6);
                                } catch (Exception e7) {
                                    C7565w.m32366vf(e7);
                                }
                            } else {
                                try {
                                    Constructor<?> declaredConstructor = Class.forName("java.nio.DirectByteBuffer").getDeclaredConstructor(Long.TYPE, Integer.TYPE);
                                    if (declaredConstructor != null) {
                                        declaredConstructor.setAccessible(true);
                                        byteBuffer = (ByteBuffer) declaredConstructor.newInstance(Long.valueOf(((long) i2) + jMmap), Integer.valueOf(i));
                                        byteBuffer2 = byteBuffer;
                                    }
                                } catch (ClassNotFoundException e8) {
                                    C7565w.m32366vf(e8);
                                } catch (IllegalAccessException e9) {
                                    C7565w.m32366vf(e9);
                                } catch (InstantiationException e10) {
                                    C7565w.m32366vf(e10);
                                } catch (InvocationTargetException e11) {
                                    C7565w.m32366vf(e11);
                                } catch (Exception e12) {
                                    C7565w.m32366vf(e12);
                                }
                            }
                            interfaceC7923fo.mo35131vf(byteBuffer2);
                            if (jMmap == 0) {
                                try {
                                    Os.munmap(jMmap, j6);
                                    return;
                                } catch (ErrnoException unused) {
                                    return;
                                }
                            }
                            return;
                        } catch (ErrnoException e13) {
                            e = e13;
                        }
                    } else {
                        iIntValue = 0;
                        jMmap = Os.mmap(0L, j6, OsConstants.PROT_READ, OsConstants.MAP_SHARED | iIntValue, this.f33996a, j5);
                        if (!C10890g.m53130l()) {
                        }
                        interfaceC7923fo.mo35131vf(byteBuffer2);
                        if (jMmap == 0) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    j2 = 0;
                    if (0 != j2) {
                        try {
                            Os.munmap(0L, j6);
                        } catch (ErrnoException unused2) {
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                j2 = 0;
                if (0 != j2) {
                }
                throw th;
            }
        } catch (ErrnoException e14) {
            e = e14;
        }
        throw new IOException("Failed to mmap " + j6 + " bytes", e);
    }
}
