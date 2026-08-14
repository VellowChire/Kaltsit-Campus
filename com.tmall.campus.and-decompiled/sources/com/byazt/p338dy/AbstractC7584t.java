package com.byazt.p338dy;

import com.byazt.p675tg.InterfaceC10114vf;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;

/* JADX INFO: renamed from: com.byazt.dy.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1560, 15})
public abstract class AbstractC7584t {
    /* JADX INFO: renamed from: vf */
    public static InterfaceC7581a m32439vf(RandomAccessFile randomAccessFile, long j, long j2) {
        return m32440vf(randomAccessFile.getChannel(), j, j2);
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC7581a m32440vf(FileChannel fileChannel, long j, long j2) {
        fileChannel.getClass();
        return new C7582dt(fileChannel, j, j2);
    }
}
