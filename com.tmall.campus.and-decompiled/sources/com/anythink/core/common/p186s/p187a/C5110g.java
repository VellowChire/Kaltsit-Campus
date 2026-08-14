package com.anythink.core.common.p186s.p187a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.anythink.core.common.p117d.C4569s;
import com.anythink.core.common.p186s.p187a.C5105b;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5102a;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b;
import com.anythink.core.common.p191u.C5160f;
import com.anythink.core.common.p202v.C5208v;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.g */
/* JADX INFO: loaded from: classes2.dex */
public final class C5110g extends AbstractSharedPreferencesC5101a {

    /* JADX INFO: renamed from: S */
    public static final int f17102S = 0;

    /* JADX INFO: renamed from: T */
    public static final int f17103T = 1;

    /* JADX INFO: renamed from: U */
    public static final int f17104U = 2;

    /* JADX INFO: renamed from: W */
    private static final String f17105W = "g";

    /* JADX INFO: renamed from: V */
    boolean f17106V;

    /* JADX INFO: renamed from: X */
    private FileChannel f17107X;

    /* JADX INFO: renamed from: Y */
    private FileChannel f17108Y;

    /* JADX INFO: renamed from: Z */
    private MappedByteBuffer f17109Z;

    /* JADX INFO: renamed from: aa */
    private MappedByteBuffer f17110aa;

    /* JADX INFO: renamed from: ab */
    private int f17111ab;

    /* JADX INFO: renamed from: ac */
    private int f17112ac;

    public C5110g(String str, String str2, InterfaceC5103b[] interfaceC5103bArr, InterfaceC5102a interfaceC5102a, int i) {
        super(str, str2, interfaceC5103bArr, interfaceC5102a);
        this.f17106V = true;
        this.f17112ac = i;
        m13744k();
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x01c4 A[Catch: all -> 0x00d0, Exception -> 0x0141, TryCatch #0 {all -> 0x00d0, blocks: (B:4:0x0003, B:6:0x000d, B:8:0x0011, B:9:0x0045, B:11:0x004b, B:14:0x0055, B:15:0x0077, B:19:0x0089, B:25:0x00ae, B:26:0x00b7, B:29:0x00c8, B:35:0x00d8, B:41:0x010e, B:43:0x012e, B:45:0x0134, B:47:0x013a, B:74:0x01f9, B:76:0x01fd, B:77:0x0206, B:79:0x020a, B:80:0x020e, B:82:0x0212, B:83:0x021a, B:85:0x021e, B:52:0x0144, B:55:0x015d, B:57:0x0164, B:59:0x017d, B:60:0x018a, B:62:0x01a6, B:64:0x01ae, B:65:0x01c4, B:73:0x01f0, B:70:0x01d6, B:22:0x00a2, B:18:0x0084, B:71:0x01e2), top: B:90:0x0003 }] */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void m13744k() {
        long j;
        File file;
        FileChannel.MapMode mapMode;
        ByteOrder byteOrder;
        FileChannel fileChannel;
        long j2;
        boolean z;
        try {
            long jNanoTime = System.nanoTime();
            if (m13747n() || this.f17112ac != 0) {
                j = jNanoTime;
            } else {
                File file2 = new File(this.f17053v, this.f17054w + ".kva");
                File file3 = new File(this.f17053v, this.f17054w + ".kvb");
                try {
                } catch (Exception e) {
                    e = e;
                    j = jNanoTime;
                }
                try {
                    if (!C5115l.m13811a(file2) || !C5115l.m13811a(file3)) {
                        j = jNanoTime;
                        m13663a(new Exception("open file failed"));
                        m13754u();
                    } else {
                        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
                        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file3, "rw");
                        long length = randomAccessFile.length();
                        long length2 = randomAccessFile2.length();
                        this.f17107X = randomAccessFile.getChannel();
                        this.f17108Y = randomAccessFile2.getChannel();
                        try {
                            FileChannel fileChannel2 = this.f17107X;
                            mapMode = FileChannel.MapMode.READ_WRITE;
                            MappedByteBuffer map = fileChannel2.map(mapMode, 0L, length > 0 ? length : AbstractSharedPreferencesC5101a.f17029r);
                            this.f17109Z = map;
                            byteOrder = ByteOrder.LITTLE_ENDIAN;
                            map.order(byteOrder);
                            fileChannel = this.f17108Y;
                            if (length2 > 0) {
                                file = file2;
                                j2 = length2;
                            } else {
                                file = file2;
                                j2 = AbstractSharedPreferencesC5101a.f17029r;
                            }
                        } catch (IOException e2) {
                            e = e2;
                            j = jNanoTime;
                            file = file2;
                        }
                        try {
                            MappedByteBuffer map2 = fileChannel.map(mapMode, 0L, j2);
                            this.f17110aa = map2;
                            map2.order(byteOrder);
                            this.f17037E = new C5109f(this.f17109Z.capacity());
                            if (length == 0 && length2 == 0) {
                                this.f17033A = 12;
                                j = jNanoTime;
                            } else {
                                int i = this.f17109Z.getInt();
                                int i2 = i & (-1073741825);
                                boolean zM13635b = AbstractSharedPreferencesC5101a.m13635b(i);
                                long j3 = this.f17109Z.getLong();
                                int i3 = this.f17110aa.getInt();
                                int i4 = (-1073741825) & i3;
                                boolean zM13635b2 = AbstractSharedPreferencesC5101a.m13635b(i3);
                                long j4 = this.f17110aa.getLong();
                                j = jNanoTime;
                                if (i2 < 0 || i2 > length - 12) {
                                    z = zM13635b2;
                                } else {
                                    this.f17033A = i2 + 12;
                                    this.f17109Z.rewind();
                                    z = zM13635b2;
                                    this.f17109Z.get(this.f17037E.f17099a, 0, this.f17033A);
                                    if (j3 == this.f17037E.m13730b(12, i2) && m13667a(zM13635b)) {
                                        this.f17034B = j3;
                                        if (length != length2 || !m13746m()) {
                                            m13670b(new Exception("B file error"));
                                            m13739a(this.f17109Z, this.f17110aa, this.f17033A);
                                        }
                                    }
                                }
                                if (i4 >= 0 && i4 <= length2 - 12) {
                                    this.f17035C.clear();
                                    m13678e();
                                    this.f17033A = i4 + 12;
                                    if (this.f17037E.f17099a.length != this.f17110aa.capacity()) {
                                        this.f17037E = new C5109f(this.f17110aa.capacity());
                                    }
                                    this.f17110aa.rewind();
                                    this.f17110aa.get(this.f17037E.f17099a, 0, this.f17033A);
                                    if (j4 == this.f17037E.m13730b(12, i4) && m13667a(z)) {
                                        m13670b(new Exception("A file error"));
                                        m13739a(this.f17110aa, this.f17109Z, this.f17033A);
                                        this.f17034B = j4;
                                    }
                                } else {
                                    m13671b("both files error");
                                    m13755v();
                                }
                            }
                        } catch (IOException e3) {
                            e = e3;
                            j = jNanoTime;
                            m13663a(e);
                            m13754u();
                            m13662a(file, file3);
                        }
                    }
                } catch (Exception e4) {
                    e = e4;
                    m13663a(e);
                    m13672c();
                    m13754u();
                }
            }
            if (this.f17037E == null) {
                this.f17037E = new C5109f(AbstractSharedPreferencesC5101a.f17029r);
            }
            if (this.f17033A == 0) {
                this.f17033A = 12;
            }
            if (this.f17041I) {
                m13654a();
                m13674c("rewrite data");
            }
            if (this.f17056y != null) {
                m13674c("loading finish, data len:" + this.f17033A + ", get keys:" + this.f17035C.size() + ", use time:" + ((System.nanoTime() - j) / C11367C.MICROS_PER_SECOND) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13661a(C5110g c5110g) {
        MappedByteBuffer mappedByteBuffer;
        C5109f c5109f = c5110g.f17037E;
        if (this.f17112ac == 0) {
            int length = c5109f.f17099a.length;
            MappedByteBuffer mappedByteBuffer2 = this.f17109Z;
            if (mappedByteBuffer2 != null && mappedByteBuffer2.capacity() == length && (mappedByteBuffer = this.f17110aa) != null && mappedByteBuffer.capacity() == length) {
                this.f17109Z.position(0);
                this.f17109Z.put(c5109f.f17099a, 0, this.f17033A);
                this.f17110aa.position(0);
                this.f17110aa.put(c5109f.f17099a, 0, this.f17033A);
            } else if (!m13740a(c5109f)) {
                this.f17112ac = 1;
            }
        }
        if (this.f17112ac != 0) {
            m13752s();
        }
    }

    /* JADX INFO: renamed from: l */
    private void m13745l() {
        boolean z;
        C5110g c5110g = this;
        File file = new File(c5110g.f17053v, c5110g.f17054w + ".kva");
        File file2 = new File(c5110g.f17053v, c5110g.f17054w + ".kvb");
        try {
            if (C5115l.m13811a(file) && C5115l.m13811a(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long length = randomAccessFile.length();
                long length2 = randomAccessFile2.length();
                c5110g.f17107X = randomAccessFile.getChannel();
                c5110g.f17108Y = randomAccessFile2.getChannel();
                try {
                    FileChannel fileChannel = c5110g.f17107X;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : AbstractSharedPreferencesC5101a.f17029r);
                    c5110g.f17109Z = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = c5110g.f17108Y.map(mapMode, 0L, length2 > 0 ? length2 : AbstractSharedPreferencesC5101a.f17029r);
                    c5110g.f17110aa = map2;
                    map2.order(byteOrder);
                    c5110g.f17037E = new C5109f(c5110g.f17109Z.capacity());
                    if (length == 0 && length2 == 0) {
                        c5110g.f17033A = 12;
                        return;
                    }
                    int i = c5110g.f17109Z.getInt();
                    int i2 = i & (-1073741825);
                    boolean zM13635b = AbstractSharedPreferencesC5101a.m13635b(i);
                    long j = c5110g.f17109Z.getLong();
                    int i3 = c5110g.f17110aa.getInt();
                    int i4 = (-1073741825) & i3;
                    boolean zM13635b2 = AbstractSharedPreferencesC5101a.m13635b(i3);
                    long j2 = c5110g.f17110aa.getLong();
                    if (i2 < 0) {
                        z = zM13635b2;
                    } else if (i2 <= length - 12) {
                        c5110g = this;
                        c5110g.f17033A = i2 + 12;
                        c5110g.f17109Z.rewind();
                        z = zM13635b2;
                        c5110g.f17109Z.get(c5110g.f17037E.f17099a, 0, c5110g.f17033A);
                        if (j == c5110g.f17037E.m13730b(12, i2) && c5110g.m13667a(zM13635b)) {
                            c5110g.f17034B = j;
                            if (length == length2 && m13746m()) {
                                return;
                            }
                            c5110g.m13670b(new Exception("B file error"));
                            c5110g.m13739a(c5110g.f17109Z, c5110g.f17110aa, c5110g.f17033A);
                            return;
                        }
                    } else {
                        c5110g = this;
                        z = zM13635b2;
                    }
                    if (i4 >= 0 && i4 <= length2 - 12) {
                        c5110g.f17035C.clear();
                        m13678e();
                        c5110g.f17033A = i4 + 12;
                        if (c5110g.f17037E.f17099a.length != c5110g.f17110aa.capacity()) {
                            c5110g.f17037E = new C5109f(c5110g.f17110aa.capacity());
                        }
                        c5110g.f17110aa.rewind();
                        c5110g.f17110aa.get(c5110g.f17037E.f17099a, 0, c5110g.f17033A);
                        if (j2 == c5110g.f17037E.m13730b(12, i4) && c5110g.m13667a(z)) {
                            c5110g.m13670b(new Exception("A file error"));
                            c5110g.m13739a(c5110g.f17110aa, c5110g.f17109Z, c5110g.f17033A);
                            c5110g.f17034B = j2;
                            return;
                        }
                    }
                    c5110g.m13671b("both files error");
                    m13755v();
                    return;
                } catch (IOException e) {
                    c5110g.m13663a(e);
                    m13754u();
                    c5110g.m13662a(file, file2);
                    return;
                }
            }
            c5110g.m13663a(new Exception("open file failed"));
            m13754u();
        } catch (Exception e2) {
            c5110g.m13663a(e2);
            m13672c();
            m13754u();
        }
    }

    /* JADX INFO: renamed from: m */
    private boolean m13746m() {
        C5109f c5109f = new C5109f(this.f17033A);
        this.f17110aa.rewind();
        this.f17110aa.get(c5109f.f17099a, 0, this.f17033A);
        byte[] bArr = this.f17037E.f17099a;
        byte[] bArr2 = c5109f.f17099a;
        for (int i = 0; i < this.f17033A; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    private boolean m13747n() {
        File file = new File(this.f17053v, this.f17054w + ".kvc");
        File file2 = new File(this.f17053v, this.f17054w + ".tmp");
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (m13666a(file)) {
                    if (this.f17112ac != 0) {
                        return false;
                    }
                    if (m13740a(this.f17037E)) {
                        m13674c("recover from c file");
                        try {
                            m13669b();
                            return true;
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            m13663a(e);
                            return z;
                        }
                    }
                    this.f17112ac = 1;
                    return false;
                }
                m13672c();
                m13669b();
                return false;
            }
            if (this.f17112ac == 0) {
                return false;
            }
            File file3 = new File(this.f17053v, this.f17054w + ".kva");
            File file4 = new File(this.f17053v, this.f17054w + ".kvb");
            if (!file3.exists() || !file4.exists()) {
                return false;
            }
            m13662a(file3, file4);
            return false;
        } catch (Exception e2) {
            e = e2;
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m13740a(C5109f c5109f) {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        FileChannel channel;
        try {
            int length = c5109f.f17099a.length;
            File file = new File(this.f17053v, this.f17054w + ".kva");
            File file2 = new File(this.f17053v, this.f17054w + ".kvb");
            if (!C5115l.m13811a(file) || !C5115l.m13811a(file2)) {
                throw new Exception("open file failed");
            }
            randomAccessFile = new RandomAccessFile(file, "rw");
            long j = length;
            try {
                randomAccessFile.setLength(j);
                FileChannel channel2 = randomAccessFile.getChannel();
                this.f17107X = channel2;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = channel2.map(mapMode, 0L, j);
                this.f17109Z = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.f17109Z.put(c5109f.f17099a, 0, this.f17033A);
                randomAccessFile2 = new RandomAccessFile(file2, "rw");
                try {
                    randomAccessFile2.setLength(j);
                    channel = randomAccessFile2.getChannel();
                    this.f17108Y = channel;
                } catch (Exception e) {
                    e = e;
                }
                try {
                    MappedByteBuffer map2 = channel.map(mapMode, 0L, j);
                    this.f17110aa = map2;
                    map2.order(byteOrder);
                    this.f17110aa.put(c5109f.f17099a, 0, this.f17033A);
                    return true;
                } catch (Exception e2) {
                    e = e2;
                    randomAccessFile2 = randomAccessFile2;
                    C5115l.m13807a(randomAccessFile);
                    C5115l.m13807a(randomAccessFile2);
                    this.f17107X = null;
                    this.f17108Y = null;
                    this.f17109Z = null;
                    this.f17110aa = null;
                    m13663a(e);
                    return false;
                }
            } catch (Exception e3) {
                e = e3;
                randomAccessFile2 = null;
            }
        } catch (Exception e4) {
            e = e4;
            randomAccessFile = null;
            randomAccessFile2 = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13739a(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.f17110aa ? this.f17108Y : this.f17107X).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.f17110aa) {
                    this.f17110aa = map;
                } else {
                    this.f17109Z = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e) {
                m13663a(e);
                m13754u();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x005a A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0011, B:11:0x0027, B:18:0x0052, B:20:0x005a, B:22:0x007e, B:24:0x0083, B:26:0x0087, B:27:0x008b, B:28:0x0090, B:21:0x0077, B:14:0x003c, B:16:0x004c), top: B:33:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0077 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0011, B:11:0x0027, B:18:0x0052, B:20:0x005a, B:22:0x007e, B:24:0x0083, B:26:0x0087, B:27:0x008b, B:28:0x0090, B:21:0x0077, B:14:0x003c, B:16:0x004c), top: B:33:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083 A[Catch: all -> 0x003a, TryCatch #0 {all -> 0x003a, blocks: (B:3:0x0001, B:7:0x0007, B:9:0x0011, B:11:0x0027, B:18:0x0052, B:20:0x005a, B:22:0x007e, B:24:0x0083, B:26:0x0087, B:27:0x008b, B:28:0x0090, B:21:0x0077, B:14:0x003c, B:16:0x004c), top: B:33:0x0001 }] */
    @Override // android.content.SharedPreferences.Editor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final synchronized SharedPreferences.Editor remove(String str) {
        String str2;
        try {
            if (this.f17042J) {
                return this;
            }
            C5105b.b bVar = this.f17035C.get(str);
            if (bVar != null) {
                this.f17035C.remove(str);
                this.f17045M.m13823b(str);
                this.f17044L.m13823b(str);
                byte bMo13700a = bVar.mo13700a();
                if (bMo13700a <= 5) {
                    int iM13707b = C5109f.m13707b(str);
                    int i = bVar.f17069a;
                    mo13656a(bMo13700a, i - (iM13707b + 2), i + AbstractSharedPreferencesC5101a.f17027o[bMo13700a]);
                } else {
                    C5105b.j jVar = (C5105b.j) bVar;
                    mo13656a(bMo13700a, jVar.f17077d, jVar.f17069a + jVar.f17078e);
                    str2 = jVar.f17079f ? (String) jVar.f17076c : null;
                    byte b = (byte) (bMo13700a | (-128));
                    if (this.f17112ac != 0) {
                        this.f17109Z.putLong(4, this.f17034B);
                        this.f17109Z.put(this.f17111ab, b);
                        this.f17110aa.putLong(4, this.f17034B);
                        this.f17110aa.put(this.f17111ab, b);
                    } else {
                        this.f17037E.m13725a(4, this.f17034B);
                    }
                    this.f17111ab = 0;
                    if (str2 != null) {
                        if (this.f17112ac == 0) {
                            m13664a(str2);
                        } else {
                            this.f17040H.add(str2);
                        }
                    }
                    mo13684h();
                    m13750q();
                }
                byte b2 = (byte) (bMo13700a | (-128));
                if (this.f17112ac != 0) {
                }
                this.f17111ab = 0;
                if (str2 != null) {
                }
                mo13684h();
                m13750q();
            }
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor clear() {
        try {
            if (this.f17042J) {
                return this;
            }
            m13755v();
            if (this.f17112ac != 0) {
                m13669b();
            }
            m13679e((String) null);
            return this;
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final synchronized void mo13665a(Map<String, Object> map, Map<Class, InterfaceC5103b> map2) {
        try {
            if (this.f17042J) {
                return;
            }
            if (this.f17112ac != 0) {
                this.f17106V = false;
            }
            super.mo13665a(map, map2);
            if (this.f17112ac != 0) {
                commit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: o */
    private synchronized void m13748o() {
        if (this.f17042J) {
            return;
        }
        if (this.f17112ac == 0) {
            this.f17109Z.force();
            this.f17110aa.force();
        }
    }

    /* JADX INFO: renamed from: p */
    private synchronized void m13749p() {
        this.f17106V = false;
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized boolean commit() {
        if (this.f17042J) {
            return false;
        }
        this.f17106V = true;
        return m13751r();
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized void apply() {
        if (this.f17042J) {
            return;
        }
        this.f17106V = true;
        m13751r();
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: f */
    public final void mo13681f(String str) {
        m13750q();
        m13679e(str);
    }

    /* JADX INFO: renamed from: q */
    private void m13750q() {
        if (this.f17112ac == 0 || !this.f17106V) {
            return;
        }
        m13751r();
    }

    /* JADX INFO: renamed from: r */
    private boolean m13751r() {
        int i = this.f17112ac;
        if (i == 1) {
            this.f17047O.execute(new Runnable() { // from class: com.anythink.core.common.s.a.g.1
                @Override // java.lang.Runnable
                public final void run() {
                    C5110g.this.m13752s();
                }
            });
        } else if (i == 2) {
            return m13752s();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public synchronized boolean m13752s() {
        try {
            File file = new File(this.f17053v, this.f17054w + ".tmp");
            if (C5115l.m13811a(file)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                try {
                    randomAccessFile.setLength(this.f17033A);
                    randomAccessFile.write(this.f17037E.f17099a, 0, this.f17033A);
                    randomAccessFile.getFD().sync();
                    randomAccessFile.close();
                    if (C5115l.m13812a(file, new File(this.f17053v, this.f17054w + ".kvc"))) {
                        m13753t();
                        return true;
                    }
                    m13670b(new Exception("rename failed"));
                } catch (Throwable th) {
                    try {
                        randomAccessFile.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
        } catch (Exception e) {
            m13663a(e);
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private void m13753t() {
        if (this.f17040H.isEmpty()) {
            return;
        }
        Iterator<String> it = this.f17040H.iterator();
        while (it.hasNext()) {
            m13664a(it.next());
        }
        this.f17040H.clear();
    }

    /* JADX INFO: renamed from: u */
    private void m13754u() {
        this.f17112ac = 1;
        C5115l.m13807a(this.f17107X);
        C5115l.m13807a(this.f17108Y);
        this.f17107X = null;
        this.f17108Y = null;
        this.f17109Z = null;
        this.f17110aa = null;
    }

    /* JADX INFO: renamed from: v */
    private void m13755v() {
        if (this.f17112ac == 0) {
            try {
                m13738a(this.f17109Z);
                m13738a(this.f17110aa);
            } catch (Exception unused) {
                m13754u();
            }
        }
        m13672c();
        C5115l.m13817c(new File(this.f17053v + this.f17054w));
    }

    /* JADX INFO: renamed from: a */
    private void m13738a(MappedByteBuffer mappedByteBuffer) throws IOException {
        int iCapacity = mappedByteBuffer.capacity();
        int i = AbstractSharedPreferencesC5101a.f17029r;
        if (iCapacity != i) {
            FileChannel fileChannel = mappedByteBuffer == this.f17109Z ? this.f17107X : this.f17108Y;
            fileChannel.truncate(i);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, i);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.f17109Z) {
                this.f17109Z = map;
            } else {
                this.f17110aa = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, m13651a(0));
        mappedByteBuffer.putLong(4, 0L);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: i */
    public final void mo13685i() {
        this.f17034B ^= this.f17037E.m13730b(this.f17038F, this.f17039G);
        int iM13651a = m13651a(this.f17033A - 12);
        if (this.f17112ac == 0) {
            this.f17109Z.putInt(0, -1);
            m13741b(this.f17109Z);
            this.f17109Z.putInt(0, iM13651a);
            this.f17110aa.putInt(0, iM13651a);
            m13741b(this.f17110aa);
        } else {
            this.f17037E.m13724a(0, iM13651a);
            this.f17037E.m13725a(4, this.f17034B);
        }
        this.f17111ab = 0;
        this.f17039G = 0;
    }

    /* JADX INFO: renamed from: b */
    private void m13741b(MappedByteBuffer mappedByteBuffer) {
        try {
            if (mappedByteBuffer.capacity() < 12) {
                throw new IllegalArgumentException("Buffer capacity too small for checksum");
            }
            mappedByteBuffer.putLong(4, this.f17034B);
            int i = this.f17111ab;
            if (i != 0) {
                if (i < 0 || i >= mappedByteBuffer.capacity()) {
                    throw new IllegalArgumentException("removeStart out of bounds: " + this.f17111ab);
                }
                int i2 = this.f17111ab;
                byte[] bArr = this.f17037E.f17099a;
                if (i2 >= bArr.length) {
                    throw new IllegalArgumentException("fastBuffer.hb index out of bounds: " + this.f17111ab);
                }
                mappedByteBuffer.put(i2, bArr[i2]);
            }
            int i3 = this.f17039G;
            if (i3 != 0) {
                int i4 = this.f17038F;
                if (i4 < 0 || i3 < 0 || i3 + i4 > this.f17037E.f17099a.length) {
                    throw new IllegalArgumentException("Invalid update range");
                }
                if (i4 <= mappedByteBuffer.capacity()) {
                    int iCapacity = mappedByteBuffer.capacity();
                    int i5 = this.f17038F;
                    if (iCapacity - i5 >= this.f17039G) {
                        mappedByteBuffer.position(i5);
                        mappedByteBuffer.put(this.f17037E.f17099a, this.f17038F, this.f17039G);
                        return;
                    }
                }
                throw new IllegalArgumentException("buffer capacity overflow");
            }
        } catch (Throwable th) {
            C5160f.m14180b("sp_mmap_error", "spName: " + this.f17054w + " errorMsg: " + th.getMessage(), C4569s.m8182b().m8338r());
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: d */
    public final void mo13677d(int i) {
        int length = this.f17037E.f17099a.length;
        int i2 = this.f17033A + i;
        if (i2 >= length) {
            int i3 = this.f17048P;
            if (i3 > i && i3 > m13680f()) {
                m13673c(i);
                return;
            }
            int iM13612a = AbstractSharedPreferencesC5101a.m13612a(length, i2);
            byte[] bArr = new byte[iM13612a];
            System.arraycopy(this.f17037E.f17099a, 0, bArr, 0, this.f17033A);
            this.f17037E.f17099a = bArr;
            if (this.f17112ac == 0) {
                try {
                    FileChannel fileChannel = this.f17107X;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j = iM13612a;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    this.f17109Z = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.f17108Y.map(mapMode, 0L, j);
                    this.f17110aa = map2;
                    map2.order(byteOrder);
                } catch (IOException e) {
                    m13663a(new Exception("map failed", e));
                    this.f17037E.m13724a(0, m13651a(this.f17033A - 12));
                    this.f17037E.m13725a(4, this.f17034B);
                    m13754u();
                }
            }
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13655a(byte b, int i) {
        long jM13615a = this.f17034B ^ AbstractSharedPreferencesC5101a.m13615a(1L, i);
        this.f17034B = jM13615a;
        if (this.f17112ac == 0) {
            this.f17109Z.putLong(4, jM13615a);
            this.f17109Z.put(i, b);
            this.f17110aa.putLong(4, this.f17034B);
            this.f17110aa.put(i, b);
        } else {
            this.f17037E.m13725a(4, jM13615a);
        }
        this.f17037E.f17099a[i] = b;
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13658a(int i, long j, int i2) {
        long jM13615a = AbstractSharedPreferencesC5101a.m13615a(j, i2) ^ this.f17034B;
        this.f17034B = jM13615a;
        if (this.f17112ac == 0) {
            this.f17109Z.putLong(4, jM13615a);
            this.f17109Z.putInt(i2, i);
            this.f17110aa.putLong(4, this.f17034B);
            this.f17110aa.putInt(i2, i);
        } else {
            this.f17037E.m13725a(4, jM13615a);
        }
        this.f17037E.m13724a(i2, i);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13660a(long j, long j2, int i) {
        long jM13615a = AbstractSharedPreferencesC5101a.m13615a(j2, i) ^ this.f17034B;
        this.f17034B = jM13615a;
        if (this.f17112ac == 0) {
            this.f17109Z.putLong(4, jM13615a);
            this.f17109Z.putLong(i, j);
            this.f17110aa.putLong(4, this.f17034B);
            this.f17110aa.putLong(i, j);
        } else {
            this.f17037E.m13725a(4, jM13615a);
        }
        this.f17037E.m13725a(i, j);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13659a(int i, byte[] bArr) {
        super.mo13659a(i, bArr);
        if (this.f17112ac == 0) {
            this.f17109Z.putInt(0, -1);
            this.f17109Z.putLong(4, this.f17034B);
            this.f17109Z.position(i);
            this.f17109Z.put(bArr);
            this.f17109Z.putInt(0, m13651a(this.f17033A - 12));
            this.f17110aa.putLong(4, this.f17034B);
            this.f17110aa.position(i);
            this.f17110aa.put(bArr);
            return;
        }
        this.f17037E.m13725a(4, this.f17034B);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: g */
    public final void mo13683g(String str) {
        if (this.f17112ac == 0) {
            m13664a(str);
        } else {
            this.f17040H.add(str);
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13656a(byte b, int i, int i2) {
        super.mo13656a(b, i, i2);
        this.f17111ab = i;
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: h */
    public final void mo13684h() {
        if (this.f17048P < (m13680f() << 1)) {
            if (this.f17049Q.size() < (this.f17033A < 16384 ? 80 : 160)) {
                return;
            }
        }
        m13673c(0);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13657a(int i, int i2, int i3) {
        int iM13651a = m13651a(this.f17033A - 12);
        if (this.f17112ac == 0) {
            this.f17109Z.putInt(0, -1);
            this.f17109Z.putLong(4, this.f17034B);
            this.f17109Z.position(i);
            this.f17109Z.put(this.f17037E.f17099a, i, i3);
            this.f17109Z.putInt(0, iM13651a);
            this.f17110aa.putInt(0, iM13651a);
            this.f17110aa.putLong(4, this.f17034B);
            this.f17110aa.position(i);
            this.f17110aa.put(this.f17037E.f17099a, i, i3);
        } else {
            this.f17037E.m13724a(0, iM13651a);
            this.f17037E.m13725a(4, this.f17034B);
        }
        int i4 = this.f17033A + i2;
        if (this.f17037E.f17099a.length - i4 > AbstractSharedPreferencesC5101a.f17030s) {
            int i5 = AbstractSharedPreferencesC5101a.f17029r;
            int iM13612a = AbstractSharedPreferencesC5101a.m13612a(i5, i4 + i5);
            byte[] bArr = this.f17037E.f17099a;
            if (iM13612a < bArr.length) {
                byte[] bArr2 = new byte[iM13612a];
                System.arraycopy(bArr, 0, bArr2, 0, this.f17033A);
                this.f17037E.f17099a = bArr2;
                if (this.f17112ac == 0) {
                    try {
                        long j = iM13612a;
                        this.f17107X.truncate(j);
                        FileChannel fileChannel = this.f17107X;
                        FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                        MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                        this.f17109Z = map;
                        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                        map.order(byteOrder);
                        this.f17108Y.truncate(j);
                        MappedByteBuffer map2 = this.f17108Y.map(mapMode, 0L, j);
                        this.f17110aa = map2;
                        map2.order(byteOrder);
                    } catch (Exception e) {
                        m13663a(new Exception("map failed", e));
                        m13754u();
                    }
                }
                m13674c("truncate finish");
            }
        }
    }

    /* JADX INFO: renamed from: e */
    private void m13743e(int i) {
        int i2 = AbstractSharedPreferencesC5101a.f17029r;
        int iM13612a = AbstractSharedPreferencesC5101a.m13612a(i2, i + i2);
        byte[] bArr = this.f17037E.f17099a;
        if (iM13612a >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[iM13612a];
        System.arraycopy(bArr, 0, bArr2, 0, this.f17033A);
        this.f17037E.f17099a = bArr2;
        if (this.f17112ac == 0) {
            try {
                long j = iM13612a;
                this.f17107X.truncate(j);
                FileChannel fileChannel = this.f17107X;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.f17109Z = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.f17108Y.truncate(j);
                MappedByteBuffer map2 = this.f17108Y.map(mapMode, 0L, j);
                this.f17110aa = map2;
                map2.order(byteOrder);
            } catch (Exception e) {
                m13663a(new Exception("map failed", e));
                m13754u();
            }
        }
        m13674c("truncate finish");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x002c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void m13756w() {
        if (this.f17042J) {
            return;
        }
        this.f17042J = true;
        if (this.f17112ac == 0) {
            try {
                this.f17107X.force(true);
                this.f17107X.close();
                this.f17108Y.force(true);
                this.f17108Y.close();
            } catch (Exception e) {
                m13663a(e);
            }
            synchronized (a.class) {
                a.f17114a.remove(this.f17053v + this.f17054w);
            }
            return;
        }
        synchronized (a.class) {
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.g$a */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final Map<String, C5110g> f17114a = new ConcurrentHashMap();

        /* JADX INFO: renamed from: b */
        private String f17115b;

        /* JADX INFO: renamed from: c */
        private String f17116c;

        /* JADX INFO: renamed from: d */
        private InterfaceC5103b[] f17117d;

        /* JADX INFO: renamed from: e */
        private InterfaceC5102a f17118e;

        /* JADX INFO: renamed from: f */
        private int f17119f = 0;

        private a(Context context, String str) {
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f17115b = C5208v.m14744b(context);
            this.f17116c = str;
        }

        private a(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            if (!str.endsWith("/")) {
                str = str + DXTemplateNamePathUtil.DIR;
            }
            this.f17115b = str;
            this.f17116c = str2;
        }

        /* JADX INFO: renamed from: a */
        private a m13760a(InterfaceC5103b[] interfaceC5103bArr) {
            this.f17117d = interfaceC5103bArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m13759a(InterfaceC5102a interfaceC5102a) {
            this.f17118e = interfaceC5102a;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m13758a() {
            this.f17119f = 2;
            return this;
        }

        /* JADX INFO: renamed from: b */
        private a m13761b() {
            this.f17119f = 1;
            return this;
        }

        /* JADX INFO: renamed from: c */
        private C5110g m13762c() {
            C5110g c5110g;
            String str = this.f17115b + this.f17116c;
            Map<String, C5110g> map = f17114a;
            C5110g c5110g2 = map.get(str);
            if (c5110g2 != null) {
                return c5110g2;
            }
            synchronized (a.class) {
                try {
                    c5110g = map.get(str);
                    if (c5110g == null) {
                        c5110g = new C5110g(this.f17115b, this.f17116c, this.f17117d, this.f17118e, this.f17119f);
                        map.put(str, c5110g);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c5110g;
        }
    }

    /* JADX INFO: renamed from: j */
    public final int m13757j() {
        return this.f17112ac;
    }

    public final String toString() {
        return "FastKV: path:" + this.f17053v + " name:" + this.f17054w;
    }
}
