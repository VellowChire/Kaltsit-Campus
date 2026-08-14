package com.kwad.sdk.utils.p1170a;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.kwad.library.p1069a.C14335a;
import com.kwad.sdk.utils.p1170a.C15538a;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import p007cj.mobile.utils.videocache.HttpProxyCacheServer;

/* JADX INFO: renamed from: com.kwad.sdk.utils.a.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15540c {
    private static final int PAGE_SIZE;
    private static final int[] brN = {0, 1, 4, 4, 8, 8};
    private static final byte[] brO = new byte[0];
    private static final int brP;
    private static final int brQ;
    private static final int brR;
    private final String apn;
    private final Map<String, b> brS;
    private FileChannel brU;
    private FileChannel brV;
    private RandomAccessFile brW;
    private RandomAccessFile brX;
    private MappedByteBuffer brY;
    private MappedByteBuffer brZ;
    private C15539b bsa;
    private int bsb;
    private long bsc;
    private int bsf;
    private int bsg;
    private int bsh;
    private boolean bsi;
    private String bsj;
    private int bsk;
    private int bsm;
    private final String name;
    private final d brT = C15541d.bsx;
    private final Map<String, C15538a.b> bsd = new HashMap();
    private boolean bse = false;
    private final ArrayList<e> bsl = new ArrayList<>();
    private boolean bsn = true;
    private final Executor bso = new ExecutorC15543f();

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.c$b */
    public interface b<T> {
        /* JADX INFO: renamed from: XD */
        String mo70763XD();

        /* JADX INFO: renamed from: f */
        T mo70764f(byte[] bArr, int i, int i2);

        /* JADX INFO: renamed from: u */
        byte[] mo70765u(T t);
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.c$d */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo70769a(String str, Exception exc);

        /* JADX INFO: renamed from: e */
        void mo70770e(String str, Throwable th);

        /* JADX INFO: renamed from: i */
        void mo70771i(String str, String str2);
    }

    /* JADX INFO: renamed from: g */
    private static long m70750g(long j, int i) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    static {
        int iM70780XF = C15545h.m70780XF();
        PAGE_SIZE = iM70780XF;
        brP = iM70780XF - 192;
        int iMax = Math.max(iM70780XF << 1, 16384);
        brQ = iMax;
        brR = iMax << 1;
    }

    public C15540c(String str, String str2, b[] bVarArr, int i) {
        this.apn = str;
        this.name = str2;
        this.bsm = i;
        HashMap map = new HashMap();
        C15544g c15544g = C15544g.bsE;
        map.put(c15544g.mo70763XD(), c15544g);
        if (bVarArr != null && bVarArr.length > 0) {
            for (b bVar : bVarArr) {
                String strMo70763XD = bVar.mo70763XD();
                if (map.containsKey(strMo70763XD)) {
                    m70757iy("duplicate encoder tag:" + strMo70763XD);
                } else {
                    map.put(strMo70763XD, bVar);
                }
            }
        }
        this.brS = map;
        synchronized (this.bsd) {
            C15541d.getExecutor().execute(new Runnable() { // from class: com.kwad.sdk.utils.a.c.1
                @Override // java.lang.Runnable
                public final void run() {
                    C15540c.this.m70706Xk();
                }
            });
            while (!this.bse) {
                try {
                    this.bsd.wait();
                } catch (InterruptedException unused) {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Xk */
    public synchronized void m70706Xk() {
        try {
            synchronized (this.bsd) {
                this.bse = true;
                this.bsd.notify();
            }
            long jNanoTime = System.nanoTime();
            if (!m70709Xn() && this.bsm == 0) {
                m70707Xl();
            }
            if (this.bsa == null) {
                this.bsa = new C15539b(PAGE_SIZE);
            }
            if (this.brT != null) {
                info("loading finish, data len:" + this.bsb + ", get keys:" + this.bsd.size() + ", use time:" + ((System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Xl */
    private void m70707Xl() {
        C15540c c15540c = this;
        File file = new File(c15540c.apn, c15540c.name + ".kva");
        File file2 = new File(c15540c.apn, c15540c.name + ".kvb");
        try {
            if (C15545h.m70783ag(file) && C15545h.m70783ag(file2)) {
                c15540c.brW = new RandomAccessFile(file, "rw");
                c15540c.brX = new RandomAccessFile(file2, "rw");
                long length = c15540c.brW.length();
                long length2 = c15540c.brX.length();
                c15540c.brU = c15540c.brW.getChannel();
                c15540c.brV = c15540c.brX.getChannel();
                try {
                    FileChannel fileChannel = c15540c.brU;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, length > 0 ? length : PAGE_SIZE);
                    c15540c.brY = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = c15540c.brV.map(mapMode, 0L, length2 > 0 ? length2 : PAGE_SIZE);
                    c15540c.brZ = map2;
                    map2.order(byteOrder);
                    c15540c.bsa = new C15539b(c15540c.brY.capacity());
                    if (length == 0 && length2 == 0) {
                        c15540c.bsb = 12;
                        return;
                    }
                    int i = c15540c.brY.getInt();
                    long j = c15540c.brY.getLong();
                    int i2 = c15540c.brZ.getInt();
                    long j2 = c15540c.brZ.getLong();
                    if (i >= 0) {
                        if (i <= length - 12) {
                            c15540c = this;
                            c15540c.bsb = i + 12;
                            c15540c.brY.rewind();
                            c15540c.brY.get(c15540c.bsa.brM, 0, c15540c.bsb);
                            if (j == c15540c.bsa.m70691L(12, i) && m70710Xo() == 0) {
                                c15540c.bsc = j;
                                if (length == length2 && m70708Xm()) {
                                    return;
                                }
                                c15540c.m70751g(new Exception("B file error"));
                                c15540c.m70738a(c15540c.brY, c15540c.brZ, c15540c.bsb);
                                return;
                            }
                        } else {
                            c15540c = this;
                        }
                    }
                    if (i2 >= 0 && i2 <= length2 - 12) {
                        c15540c.bsd.clear();
                        m70705XB();
                        c15540c.bsb = i2 + 12;
                        if (c15540c.bsa.brM.length != c15540c.brZ.capacity()) {
                            c15540c.bsa = new C15539b(c15540c.brZ.capacity());
                        }
                        c15540c.brZ.rewind();
                        c15540c.brZ.get(c15540c.bsa.brM, 0, c15540c.bsb);
                        if (j2 == c15540c.bsa.m70691L(12, i2) && m70710Xo() == 0) {
                            c15540c.m70751g(new Exception("A file error"));
                            c15540c.m70738a(c15540c.brZ, c15540c.brY, c15540c.bsb);
                            c15540c.bsc = j2;
                            return;
                        }
                    }
                    c15540c.m70757iy("both files error");
                    m70716Xu();
                    return;
                } catch (IOException e2) {
                    c15540c.m70761z(e2);
                    m70715Xt();
                    c15540c.m70758j(file, file2);
                    return;
                }
            }
            c15540c.m70761z(new Exception("open file failed"));
            m70715Xt();
        } catch (Throwable th) {
            c15540c.m70761z(th);
            m70717Xv();
            m70715Xt();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m70758j(File file, File file2) {
        try {
            if (m70742af(file)) {
                return;
            }
        } catch (IOException e2) {
            m70751g(e2);
        }
        m70717Xv();
        try {
            if (m70742af(file2)) {
                return;
            }
        } catch (Exception e3) {
            m70751g(e3);
        }
        m70717Xv();
    }

    /* JADX INFO: renamed from: Xm */
    private boolean m70708Xm() {
        C15539b c15539b = new C15539b(this.bsb);
        MappedByteBuffer mappedByteBuffer = this.brZ;
        if (mappedByteBuffer != null) {
            mappedByteBuffer.rewind();
            this.brZ.get(c15539b.brM, 0, this.bsb);
        }
        C15539b c15539b2 = this.bsa;
        if (c15539b2 == null) {
            return true;
        }
        byte[] bArr = c15539b2.brM;
        byte[] bArr2 = c15539b.brM;
        for (int i = 0; i < this.bsb; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: Xn */
    private boolean m70709Xn() {
        File file = new File(this.apn, this.name + ".kvc");
        File file2 = new File(this.apn, this.name + ".tmp");
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (m70742af(file)) {
                    if (this.bsm != 0) {
                        return false;
                    }
                    if (m70740a(this.bsa)) {
                        info("recover from c file");
                        try {
                            m70714Xs();
                            return true;
                        } catch (Exception e2) {
                            e = e2;
                            z = true;
                            m70761z(e);
                            return z;
                        }
                    }
                    this.bsm = 1;
                    return false;
                }
                m70717Xv();
                m70714Xs();
                return false;
            }
            if (this.bsm == 0) {
                return false;
            }
            File file3 = new File(this.apn, this.name + ".kva");
            File file4 = new File(this.apn, this.name + ".kvb");
            if (!file3.exists() || !file4.exists()) {
                return false;
            }
            m70758j(file3, file4);
            return false;
        } catch (Exception e3) {
            e = e3;
        }
    }

    /* JADX INFO: renamed from: af */
    private boolean m70742af(File file) {
        long length = file.length();
        if (length != 0 && length <= HttpProxyCacheServer.Builder.DEFAULT_MAX_SIZE) {
            int i = (int) length;
            int iM70702M = m70702M(PAGE_SIZE, i);
            C15539b c15539b = this.bsa;
            if (c15539b != null && c15539b.brM.length == iM70702M) {
                c15539b.position = 0;
            } else {
                c15539b = new C15539b(new byte[iM70702M]);
                this.bsa = c15539b;
            }
            C15545h.m70781a(file, c15539b.brM, i);
            int i2 = c15539b.getInt();
            long j = c15539b.getLong();
            this.bsb = i2 + 12;
            if (i2 >= 0 && i2 <= i - 12 && j == c15539b.m70691L(12, i2) && m70710Xo() == 0) {
                this.bsc = j;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    private boolean m70740a(C15539b c15539b) {
        int length = c15539b.brM.length;
        File file = new File(this.apn, this.name + ".kva");
        File file2 = new File(this.apn, this.name + ".kvb");
        try {
            if (!C15545h.m70783ag(file) || !C15545h.m70783ag(file2)) {
                throw new Exception("open file failed");
            }
            RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
            long j = length;
            randomAccessFile.setLength(j);
            randomAccessFile2.setLength(j);
            this.brU = randomAccessFile.getChannel();
            this.brV = randomAccessFile2.getChannel();
            FileChannel fileChannel = this.brU;
            FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
            MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
            this.brY = map;
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            map.order(byteOrder);
            MappedByteBuffer map2 = this.brV.map(mapMode, 0L, j);
            this.brZ = map2;
            map2.order(byteOrder);
            this.brY.put(c15539b.brM, 0, this.bsb);
            this.brZ.put(c15539b.brM, 0, this.bsb);
            return true;
        } catch (Exception e2) {
            m70761z(e2);
            return false;
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m70749f(int i, boolean z) {
        if (z) {
            if (i != 32) {
                throw new IllegalStateException("name size not match");
            }
        } else if (i < 0 || i >= 2048) {
            throw new IllegalStateException("value size out of bound");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m70738a(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i) {
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                MappedByteBuffer map = (mappedByteBuffer2 == this.brZ ? this.brV : this.brU).map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.brZ) {
                    this.brZ = map;
                } else {
                    this.brY = map;
                }
                mappedByteBuffer2 = map;
            } catch (Exception e2) {
                m70761z(e2);
                m70715Xt();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x0175, code lost:
    
        throw new java.lang.Exception("parse dara failed");
     */
    /* JADX INFO: renamed from: Xo */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private int m70710Xo() {
        String string;
        C15539b c15539b = this.bsa;
        c15539b.position = 12;
        while (true) {
            try {
                int i = c15539b.position;
                int i2 = this.bsb;
                if (i >= i2) {
                    if (i == i2) {
                        return 0;
                    }
                    m70751g(new Exception("parse dara failed"));
                    return -1;
                }
                byte b2 = c15539b.get();
                byte b3 = (byte) (b2 & InterfaceC5106c.f17082c);
                if (b3 <= 0 || b3 > 8) {
                    break;
                }
                int i3 = c15539b.get() & 255;
                if (b2 < 0) {
                    c15539b.position += i3;
                    int i4 = b3 <= 5 ? brN[b3] : c15539b.getShort() & 65535;
                    C15539b c15539b2 = this.bsa;
                    int i5 = c15539b2.position + i4;
                    c15539b2.position = i5;
                    m70703N(i, i5);
                } else {
                    String string2 = c15539b.getString(i3);
                    int i6 = c15539b.position;
                    boolean z = true;
                    if (b3 > 5) {
                        int i7 = 65535 & c15539b.getShort();
                        if ((b2 & InterfaceC5106c.f17081b) == 0) {
                            z = false;
                        }
                        m70749f(i7, z);
                        if (b3 == 6) {
                            if (z) {
                                string = c15539b.m70698gi(i7);
                            } else {
                                string = c15539b.getString(i7);
                            }
                            this.bsd.put(string2, new C15538a.i(i, i6 + 2, string, i7, z));
                        } else if (b3 == 7) {
                            this.bsd.put(string2, new C15538a.a(i, i6 + 2, z ? c15539b.getString(i7) : c15539b.getBytes(i7), i7, z));
                        } else if (z) {
                            this.bsd.put(string2, new C15538a.h(i, i6 + 2, c15539b.getString(i7), i7, true));
                        } else {
                            int i8 = c15539b.get() & 255;
                            String string3 = c15539b.getString(i8);
                            b bVar = this.brS.get(string3);
                            int i9 = i7 - (i8 + 1);
                            if (i9 < 0) {
                                throw new Exception("parse dara failed");
                            }
                            if (bVar != null) {
                                try {
                                    Object objMo70764f = bVar.mo70764f(c15539b.brM, c15539b.position, i9);
                                    if (objMo70764f != null) {
                                        this.bsd.put(string2, new C15538a.h(i, i6 + 2, objMo70764f, i7, false));
                                    }
                                } catch (Exception e2) {
                                    m70761z(e2);
                                }
                            } else {
                                m70757iy("object with tag: " + string3 + " without encoder");
                            }
                            c15539b.position += i9;
                        }
                    } else if (b3 == 1) {
                        this.bsd.put(string2, new C15538a.c(i6, c15539b.get() == 1));
                    } else if (b3 == 2) {
                        this.bsd.put(string2, new C15538a.f(i6, c15539b.getInt()));
                    } else if (b3 == 3) {
                        this.bsd.put(string2, new C15538a.e(i6, c15539b.getFloat()));
                    } else if (b3 == 4) {
                        this.bsd.put(string2, new C15538a.g(i6, c15539b.getLong()));
                    } else {
                        this.bsd.put(string2, new C15538a.d(i6, c15539b.getDouble()));
                    }
                }
            } catch (Exception e3) {
                m70751g(e3);
                return -1;
            }
        }
    }

    public final synchronized boolean contains(String str) {
        return this.bsd.containsKey(str);
    }

    public final synchronized boolean getBoolean(String str, boolean z) {
        C15538a.c cVar = (C15538a.c) this.bsd.get(str);
        if (cVar == null) {
            return z;
        }
        return cVar.value;
    }

    public final synchronized int getInt(String str, int i) {
        C15538a.f fVar = (C15538a.f) this.bsd.get(str);
        if (fVar == null) {
            return i;
        }
        return fVar.value;
    }

    public final synchronized long getLong(String str, long j) {
        C15538a.g gVar = (C15538a.g) this.bsd.get(str);
        if (gVar == null) {
            return j;
        }
        return gVar.value;
    }

    public final synchronized String getString(String str, String str2) {
        C15538a.i iVar = (C15538a.i) this.bsd.get(str);
        if (iVar == null) {
            return str2;
        }
        if (iVar.brK) {
            return m70724a(iVar);
        }
        return (String) iVar.value;
    }

    /* JADX INFO: renamed from: a */
    private String m70724a(C15538a.i iVar) {
        byte[] bytes;
        try {
            byte[] bArrM70784ah = C15545h.m70784ah(new File(this.apn + this.name, (String) iVar.value));
            String str = new String(bArrM70784ah);
            return (bArrM70784ah == null || TextUtils.isEmpty(str) || (bytes = C15539b.m70689j(bArrM70784ah, C15539b.m70686iu(str)).getBytes()) == null || bytes.length == 0) ? "" : new String(bytes, C15539b.UTF_8);
        } catch (Exception e2) {
            m70761z(e2);
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    private byte[] m70741a(C15538a.a aVar) {
        try {
            byte[] bArrM70784ah = C15545h.m70784ah(new File(this.apn + this.name, (String) aVar.value));
            return bArrM70784ah != null ? bArrM70784ah : brO;
        } catch (Exception e2) {
            m70761z(e2);
            return brO;
        }
    }

    /* JADX INFO: renamed from: a */
    private Object m70723a(C15538a.h hVar) {
        try {
            byte[] bArrM70784ah = C15545h.m70784ah(new File(this.apn + this.name, (String) hVar.value));
            if (bArrM70784ah != null) {
                int i = bArrM70784ah[0] & 255;
                String str = new String(bArrM70784ah, 1, i, C15539b.UTF_8);
                b bVar = this.brS.get(str);
                if (bVar != null) {
                    int i2 = i + 1;
                    return bVar.mo70764f(bArrM70784ah, i2, bArrM70784ah.length - i2);
                }
                m70751g(new Exception("No encoder for tag:" + str));
                return null;
            }
            m70751g(new Exception("Read object data failed"));
            return null;
        } catch (Exception e2) {
            m70761z(e2);
            return null;
        }
    }

    public final synchronized void putBoolean(String str, boolean z) {
        try {
            m70756ix(str);
            C15538a.c cVar = (C15538a.c) this.bsd.get(str);
            if (cVar == null) {
                m70729a(str, (byte) 1);
                C15539b c15539b = this.bsa;
                if (c15539b != null) {
                    int i = c15539b.position;
                    c15539b.m70695e(z ? (byte) 1 : (byte) 0);
                    m70718Xw();
                    Map<String, C15538a.b> map = this.bsd;
                    if (map != null) {
                        map.put(str, new C15538a.c(i, z));
                    }
                }
                m70711Xp();
                return;
            }
            if (cVar.value != z) {
                cVar.value = z;
                m70725a(z ? (byte) 1 : (byte) 0, cVar.offset);
                m70711Xp();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void putInt(String str, int i) {
        try {
            m70756ix(str);
            C15538a.f fVar = (C15538a.f) this.bsd.get(str);
            if (fVar == null) {
                m70729a(str, (byte) 2);
                C15539b c15539b = this.bsa;
                if (c15539b != null) {
                    int i2 = c15539b.position;
                    c15539b.m70696gf(i);
                    m70718Xw();
                    Map<String, C15538a.b> map = this.bsd;
                    if (map != null) {
                        map.put(str, new C15538a.f(i2, i));
                    }
                }
                m70711Xp();
                return;
            }
            int i3 = fVar.value;
            if (i3 != i) {
                fVar.value = i;
                m70744b(i, ((long) (i3 ^ i)) & 4294967295L, fVar.offset);
                m70711Xp();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void putFloat(String str, float f) {
        try {
            m70756ix(str);
            C15538a.e eVar = (C15538a.e) this.bsd.get(str);
            if (eVar != null) {
                if (eVar.value != f) {
                    int iFloatToRawIntBits = Float.floatToRawIntBits(f);
                    long jFloatToRawIntBits = ((long) (Float.floatToRawIntBits(eVar.value) ^ iFloatToRawIntBits)) & 4294967295L;
                    eVar.value = f;
                    m70744b(iFloatToRawIntBits, jFloatToRawIntBits, eVar.offset);
                    m70711Xp();
                }
                return;
            }
            m70729a(str, (byte) 3);
            C15539b c15539b = this.bsa;
            if (c15539b != null) {
                int i = c15539b.position;
                c15539b.m70696gf(Float.floatToRawIntBits(f));
                m70718Xw();
                Map<String, C15538a.b> map = this.bsd;
                if (map != null) {
                    map.put(str, new C15538a.e(i, f));
                }
            }
            m70711Xp();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void putLong(String str, long j) {
        try {
            m70756ix(str);
            C15538a.g gVar = (C15538a.g) this.bsd.get(str);
            if (gVar == null) {
                m70729a(str, (byte) 4);
                C15539b c15539b = this.bsa;
                if (c15539b != null) {
                    int i = c15539b.position;
                    c15539b.m70694bg(j);
                    m70718Xw();
                    Map<String, C15538a.b> map = this.bsd;
                    if (map != null) {
                        map.put(str, new C15538a.g(i, j));
                    }
                }
                m70711Xp();
                return;
            }
            long j2 = gVar.value;
            if (j2 != j) {
                gVar.value = j;
                m70745b(j, j ^ j2, gVar.offset);
                m70711Xp();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private synchronized void putDouble(String str, double d2) {
        try {
            m70756ix(str);
            C15538a.d dVar = (C15538a.d) this.bsd.get(str);
            if (dVar != null) {
                if (dVar.value != d2) {
                    long jDoubleToRawLongBits = Double.doubleToRawLongBits(d2);
                    long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(dVar.value) ^ jDoubleToRawLongBits;
                    dVar.value = d2;
                    m70745b(jDoubleToRawLongBits, jDoubleToRawLongBits2, dVar.offset);
                    m70711Xp();
                }
                return;
            }
            m70729a(str, (byte) 5);
            C15539b c15539b = this.bsa;
            if (c15539b != null) {
                int i = c15539b.position;
                c15539b.m70694bg(Double.doubleToRawLongBits(d2));
                m70718Xw();
                Map<String, C15538a.b> map = this.bsd;
                if (map != null) {
                    map.put(str, new C15538a.d(i, d2));
                }
            }
            m70711Xp();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void putString(String str, String str2) {
        byte[] bArrM70688iw;
        byte[] bArr;
        byte[] bArr2;
        m70756ix(str);
        if (str2 == null) {
            remove(str);
            return;
        }
        C15538a.i iVar = (C15538a.i) this.bsd.get(str);
        if (str2.length() * 3 < 2048) {
            m70736a(str, str2, iVar);
            return;
        }
        if (str2.isEmpty()) {
            bArrM70688iw = brO;
        } else {
            if (iVar == null && str2.length() < 2048) {
                int iM70686iu = C15539b.m70686iu(str2);
                bArr = new byte[iM70686iu];
                if (iM70686iu == str2.length()) {
                    m70731a(str2, 0, iM70686iu, bArr, 0);
                    bArr2 = bArr;
                } else {
                    bArrM70688iw = C15539b.m70688iw(str2);
                }
            } else if (iVar != null && !iVar.brK) {
                int iM70686iu2 = C15539b.m70686iu(str2);
                bArr = new byte[iM70686iu2];
                if (iM70686iu2 == str2.length()) {
                    m70731a(str2, 0, iM70686iu2, bArr, 0);
                    bArr2 = bArr;
                } else {
                    bArrM70688iw = C15539b.m70688iw(str2);
                }
            } else {
                bArrM70688iw = C15539b.m70688iw(str2);
            }
            m70735a(str, str2, bArr2, iVar, (byte) 6);
        }
        bArr2 = bArrM70688iw;
        m70735a(str, str2, bArr2, iVar, (byte) 6);
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m70746b(String str, byte[] bArr) {
        m70756ix(str);
        if (bArr == null) {
            remove(str);
        } else {
            m70735a(str, bArr, bArr, (C15538a.a) this.bsd.get(str), (byte) 7);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized <T> void m70732a(String str, T t, b<T> bVar) {
        byte[] bArrMo70765u;
        m70756ix(str);
        if (bVar == null) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Encoder is null");
            if (C14335a.f59554pe.booleanValue()) {
                throw illegalArgumentException;
            }
            m70761z(illegalArgumentException);
            return;
        }
        String strMo70763XD = bVar.mo70763XD();
        if (!strMo70763XD.isEmpty() && strMo70763XD.length() <= 50) {
            if (!this.brS.containsKey(strMo70763XD)) {
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Encoder hasn't been registered");
                if (C14335a.f59554pe.booleanValue()) {
                    throw illegalArgumentException2;
                }
                m70761z(illegalArgumentException2);
                return;
            }
            if (t == null) {
                remove(str);
                return;
            }
            try {
                bArrMo70765u = bVar.mo70765u(t);
            } catch (Exception e2) {
                m70761z(e2);
                bArrMo70765u = null;
            }
            if (bArrMo70765u == null) {
                remove(str);
                return;
            }
            int iM70686iu = C15539b.m70686iu(strMo70763XD);
            C15539b c15539b = new C15539b(iM70686iu + 1 + bArrMo70765u.length);
            c15539b.m70695e((byte) iM70686iu);
            c15539b.m70700it(strMo70763XD);
            c15539b.m70701p(bArrMo70765u);
            m70735a(str, t, c15539b.brM, (C15538a.h) this.bsd.get(str), (byte) 8);
            return;
        }
        IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("Invalid encoder tag:" + strMo70763XD);
        if (C14335a.f59554pe.booleanValue()) {
            throw illegalArgumentException3;
        }
        m70761z(illegalArgumentException3);
    }

    private synchronized void putStringSet(String str, Set<String> set) {
        if (set == null) {
            remove(str);
        } else {
            m70732a(str, set, C15544g.bsE);
        }
    }

    public final synchronized void remove(String str) {
        try {
            C15538a.b bVar = this.bsd.get(str);
            if (bVar != null) {
                this.bsd.remove(str);
                byte bMo70680Xi = bVar.mo70680Xi();
                String str2 = null;
                if (bMo70680Xi <= 5) {
                    int iM70686iu = C15539b.m70686iu(str);
                    int i = bVar.offset;
                    m70726a(bMo70680Xi, i - (iM70686iu + 2), i + brN[bMo70680Xi]);
                } else {
                    C15538a.j jVar = (C15538a.j) bVar;
                    m70726a(bMo70680Xi, jVar.start, jVar.offset + jVar.brJ);
                    if (jVar.brK) {
                        str2 = (String) jVar.value;
                    }
                }
                byte b2 = (byte) (bMo70680Xi | (-128));
                if (this.bsm == 0) {
                    MappedByteBuffer mappedByteBuffer = this.brY;
                    if (mappedByteBuffer != null) {
                        mappedByteBuffer.putLong(4, this.bsc);
                        this.brY.put(this.bsh, b2);
                    }
                    MappedByteBuffer mappedByteBuffer2 = this.brZ;
                    if (mappedByteBuffer2 != null) {
                        mappedByteBuffer2.putLong(4, this.bsc);
                        this.brZ.put(this.bsh, b2);
                    }
                } else {
                    C15539b c15539b = this.bsa;
                    if (c15539b != null) {
                        c15539b.m70699h(4, this.bsc);
                    }
                }
                this.bsh = 0;
                if (str2 != null) {
                    C15545h.m70786h(new File(this.apn + this.name, str2));
                }
                m70721Xz();
                m70711Xp();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized Map<String, Object> getAll() {
        Object objValueOf;
        int size = this.bsd.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap map = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, C15538a.b> entry : this.bsd.entrySet()) {
            String key = entry.getKey();
            C15538a.b value = entry.getValue();
            switch (value.mo70680Xi()) {
                case 1:
                    objValueOf = Boolean.valueOf(((C15538a.c) value).value);
                    break;
                case 2:
                    objValueOf = Integer.valueOf(((C15538a.f) value).value);
                    break;
                case 3:
                    objValueOf = Float.valueOf(((C15538a.e) value).value);
                    break;
                case 4:
                    objValueOf = Long.valueOf(((C15538a.g) value).value);
                    break;
                case 5:
                    objValueOf = Double.valueOf(((C15538a.d) value).value);
                    break;
                case 6:
                    C15538a.i iVar = (C15538a.i) value;
                    objValueOf = iVar.brK ? m70724a(iVar) : iVar.value;
                    break;
                case 7:
                    C15538a.a aVar = (C15538a.a) value;
                    objValueOf = aVar.brK ? m70741a(aVar) : aVar.value;
                    break;
                case 8:
                    C15538a.h hVar = (C15538a.h) value;
                    objValueOf = hVar.brK ? m70723a(hVar) : ((C15538a.h) value).value;
                    break;
                default:
                    objValueOf = null;
                    break;
            }
            map.put(key, objValueOf);
        }
        return map;
    }

    public final void putAll(Map<String, Object> map) {
        m70739a(map, (Map<Class, b>) null);
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m70739a(Map<String, Object> map, Map<Class, b> map2) {
        if (map == null) {
            return;
        }
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        putDouble(key, ((Double) value).doubleValue());
                    } else if (value instanceof Set) {
                        Set set = (Set) value;
                        if (!set.isEmpty() && (set.iterator().next() instanceof String)) {
                            putStringSet(key, (Set) value);
                        }
                    } else if (value instanceof byte[]) {
                        m70746b(key, (byte[]) value);
                    } else {
                        m70751g(new Exception("missing encoders"));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Xp */
    private void m70711Xp() {
        if (this.bsm == 0 || !this.bsn) {
            return;
        }
        m70712Xq();
    }

    /* JADX INFO: renamed from: Xq */
    private boolean m70712Xq() {
        int i = this.bsm;
        if (i == 1) {
            Executor executor = this.bso;
            if (executor != null) {
                executor.execute(new Runnable() { // from class: com.kwad.sdk.utils.a.c.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        C15540c.this.m70713Xr();
                    }
                });
            }
        } else if (i == 2) {
            return m70713Xr();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Xr */
    public synchronized boolean m70713Xr() {
        try {
            try {
                File file = new File(this.apn, this.name + ".tmp");
                if (C15545h.m70783ag(file)) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.setLength(this.bsb);
                    randomAccessFile.write(this.bsa.brM, 0, this.bsb);
                    randomAccessFile.close();
                    File file2 = new File(this.apn, this.name + ".kvc");
                    if (!file2.exists() || file2.delete()) {
                        if (file.renameTo(file2)) {
                            return true;
                        }
                        m70751g(new Exception("rename failed"));
                    }
                }
            } catch (Exception e2) {
                m70761z(e2);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: Xs */
    private void m70714Xs() {
        try {
            C15545h.m70786h(new File(this.apn, this.name + ".kvc"));
            C15545h.m70786h(new File(this.apn, this.name + ".tmp"));
        } catch (Exception e2) {
            m70761z(e2);
        }
    }

    /* JADX INFO: renamed from: Xt */
    private void m70715Xt() {
        this.bsm = 1;
        C15545h.closeQuietly(this.brU);
        C15545h.closeQuietly(this.brV);
        this.brU = null;
        this.brV = null;
        this.brY = null;
        this.brZ = null;
    }

    /* JADX INFO: renamed from: Xu */
    private void m70716Xu() {
        if (this.bsm == 0) {
            try {
                m70737a(this.brY);
                m70737a(this.brZ);
            } catch (Throwable unused) {
                m70715Xt();
            }
        }
        m70717Xv();
        C15545h.m70786h(new File(this.apn + this.name));
    }

    public final void release() {
        C15545h.closeQuietly(this.brW);
        C15545h.closeQuietly(this.brX);
        C15545h.closeQuietly(this.brU);
        C15545h.closeQuietly(this.brV);
        this.brU = null;
        this.brV = null;
        this.brY = null;
        this.brZ = null;
        String str = this.apn + this.name;
        int i = a.bsq;
        c.remove(str);
    }

    /* JADX INFO: renamed from: a */
    private void m70737a(MappedByteBuffer mappedByteBuffer) throws IOException {
        if (mappedByteBuffer == null) {
            return;
        }
        int iCapacity = mappedByteBuffer.capacity();
        int i = PAGE_SIZE;
        if (iCapacity != i) {
            FileChannel fileChannel = mappedByteBuffer == this.brY ? this.brU : this.brV;
            if (fileChannel == null) {
                return;
            }
            fileChannel.truncate(i);
            MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, i);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.brY) {
                this.brY = map;
            } else {
                this.brZ = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, 0);
        mappedByteBuffer.putLong(4, 0L);
    }

    /* JADX INFO: renamed from: Xv */
    private void m70717Xv() {
        this.bsb = 12;
        this.bsc = 0L;
        m70705XB();
        this.bsd.clear();
        C15539b c15539b = this.bsa;
        if (c15539b == null || c15539b.brM.length != PAGE_SIZE) {
            this.bsa = new C15539b(PAGE_SIZE);
        } else {
            c15539b.m70690J(0, 0);
            this.bsa.m70699h(4, 0L);
        }
    }

    /* JADX INFO: renamed from: ix */
    private static void m70756ix(String str) {
        if (str == null || str.isEmpty()) {
            throw new IllegalArgumentException("key is empty");
        }
    }

    /* JADX INFO: renamed from: gm */
    private static void m70752gm(int i) {
        if (i > 255) {
            throw new IllegalArgumentException("key's length must less than 256");
        }
    }

    /* JADX INFO: renamed from: a */
    private void m70729a(String str, byte b2) {
        m70730a(str, b2, brN[b2]);
    }

    /* JADX INFO: renamed from: a */
    private void m70730a(String str, byte b2, int i) {
        int iM70686iu = C15539b.m70686iu(str);
        m70752gm(iM70686iu);
        this.bsg = iM70686iu + 2 + i;
        m70720Xy();
        C15539b c15539b = this.bsa;
        if (c15539b != null) {
            c15539b.m70695e(b2);
        }
        m70759u(str, iM70686iu);
    }

    /* JADX INFO: renamed from: Xw */
    private void m70718Xw() {
        C15539b c15539b;
        C15539b c15539b2 = this.bsa;
        if (c15539b2 != null) {
            this.bsc ^= c15539b2.m70691L(this.bsf, this.bsg);
        }
        if (this.bsm == 0) {
            MappedByteBuffer mappedByteBuffer = this.brY;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putInt(0, -1);
                m70747b(this.brY);
                this.brY.putInt(0, this.bsb - 12);
            }
            MappedByteBuffer mappedByteBuffer2 = this.brZ;
            if (mappedByteBuffer2 != null) {
                m70747b(mappedByteBuffer2);
            }
        } else {
            if (this.bsi && (c15539b = this.bsa) != null) {
                c15539b.m70690J(0, this.bsb - 12);
            }
            C15539b c15539b3 = this.bsa;
            if (c15539b3 != null) {
                c15539b3.m70699h(4, this.bsc);
            }
        }
        this.bsi = false;
        this.bsh = 0;
        this.bsg = 0;
    }

    /* JADX INFO: renamed from: b */
    private void m70747b(MappedByteBuffer mappedByteBuffer) {
        if (mappedByteBuffer == null) {
            return;
        }
        if (this.bsi && mappedByteBuffer != this.brY) {
            mappedByteBuffer.putInt(0, this.bsb - 12);
        }
        mappedByteBuffer.putLong(4, this.bsc);
        int i = this.bsh;
        if (i != 0) {
            mappedByteBuffer.put(i, this.bsa.brM[i]);
        }
        if (this.bsg != 0) {
            mappedByteBuffer.position(this.bsf);
            mappedByteBuffer.put(this.bsa.brM, this.bsf, this.bsg);
        }
    }

    /* JADX INFO: renamed from: Xx */
    private int m70719Xx() {
        int i = this.bsb;
        if (i <= 16384) {
            return 4096;
        }
        return i <= 65536 ? 8192 : 16384;
    }

    /* JADX INFO: renamed from: gn */
    private void m70753gn(int i) {
        if (this.bsa == null) {
            this.bsa = new C15539b(PAGE_SIZE);
        }
        int length = this.bsa.brM.length;
        int i2 = this.bsb + i;
        if (i2 >= length) {
            int i3 = this.bsk;
            if (i3 > i && i3 > m70719Xx()) {
                m70754go(i);
                return;
            }
            int iM70702M = m70702M(length, i2);
            byte[] bArr = new byte[iM70702M];
            System.arraycopy(this.bsa.brM, 0, bArr, 0, this.bsb);
            this.bsa.brM = bArr;
            if (this.bsm == 0) {
                try {
                    FileChannel fileChannel = this.brU;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j = iM70702M;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    this.brY = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.brV.map(mapMode, 0L, j);
                    this.brZ = map2;
                    map2.order(byteOrder);
                } catch (Throwable th) {
                    m70761z(new Exception("map failed", th));
                    this.bsa.m70690J(0, this.bsb - 12);
                    this.bsa.m70699h(4, this.bsc);
                    m70715Xt();
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m70725a(byte b2, int i) {
        long jM70750g = this.bsc ^ m70750g(1L, i);
        this.bsc = jM70750g;
        if (this.bsm == 0) {
            MappedByteBuffer mappedByteBuffer = this.brY;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putLong(4, jM70750g);
                this.brY.put(i, b2);
            }
            MappedByteBuffer mappedByteBuffer2 = this.brZ;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putLong(4, this.bsc);
                this.brZ.put(i, b2);
            }
        } else {
            C15539b c15539b = this.bsa;
            if (c15539b != null) {
                c15539b.m70699h(4, jM70750g);
            }
        }
        C15539b c15539b2 = this.bsa;
        if (c15539b2 != null) {
            c15539b2.brM[i] = b2;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m70744b(int i, long j, int i2) {
        long jM70750g = m70750g(j, i2) ^ this.bsc;
        this.bsc = jM70750g;
        if (this.bsm == 0) {
            MappedByteBuffer mappedByteBuffer = this.brY;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putLong(4, jM70750g);
                this.brY.putInt(i2, i);
            }
            MappedByteBuffer mappedByteBuffer2 = this.brZ;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putLong(4, this.bsc);
                this.brZ.putInt(i2, i);
            }
        } else {
            C15539b c15539b = this.bsa;
            if (c15539b != null) {
                c15539b.m70699h(4, jM70750g);
            }
        }
        C15539b c15539b2 = this.bsa;
        if (c15539b2 != null) {
            c15539b2.m70690J(i2, i);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m70745b(long j, long j2, int i) {
        long jM70750g = m70750g(j2, i) ^ this.bsc;
        this.bsc = jM70750g;
        if (this.bsm == 0) {
            MappedByteBuffer mappedByteBuffer = this.brY;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putLong(4, jM70750g);
                this.brY.putLong(i, j);
            }
            MappedByteBuffer mappedByteBuffer2 = this.brZ;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putLong(4, this.bsc);
                this.brZ.putLong(i, j);
            }
        } else {
            C15539b c15539b = this.bsa;
            if (c15539b != null) {
                c15539b.m70699h(4, jM70750g);
            }
        }
        C15539b c15539b2 = this.bsa;
        if (c15539b2 != null) {
            c15539b2.m70699h(i, j);
        }
    }

    private void updateBytes(int i, byte[] bArr) {
        int length = bArr.length;
        C15539b c15539b = this.bsa;
        if (c15539b != null) {
            this.bsc ^= c15539b.m70691L(i, length);
            C15539b c15539b2 = this.bsa;
            c15539b2.position = i;
            c15539b2.m70701p(bArr);
            this.bsc ^= this.bsa.m70691L(i, length);
        }
        if (this.bsm == 0) {
            MappedByteBuffer mappedByteBuffer = this.brY;
            if (mappedByteBuffer != null) {
                mappedByteBuffer.putInt(0, -1);
                this.brY.putLong(4, this.bsc);
                this.brY.position(i);
                this.brY.put(bArr);
                this.brY.putInt(0, this.bsb - 12);
            }
            MappedByteBuffer mappedByteBuffer2 = this.brZ;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putLong(4, this.bsc);
                this.brZ.position(i);
                this.brZ.put(bArr);
                return;
            }
            return;
        }
        C15539b c15539b3 = this.bsa;
        if (c15539b3 != null) {
            c15539b3.m70699h(4, this.bsc);
        }
    }

    /* JADX INFO: renamed from: Xy */
    private void m70720Xy() {
        m70753gn(this.bsg);
        int i = this.bsb;
        this.bsf = i;
        this.bsb = this.bsg + i;
        C15539b c15539b = this.bsa;
        if (c15539b != null) {
            c15539b.position = i;
        }
        this.bsi = true;
    }

    /* JADX INFO: renamed from: u */
    private void m70759u(String str, int i) {
        C15539b c15539b = this.bsa;
        if (c15539b == null) {
            return;
        }
        c15539b.m70695e((byte) i);
        if (i == str.length()) {
            C15539b c15539b2 = this.bsa;
            m70731a(str, 0, i, c15539b2.brM, c15539b2.position);
            this.bsa.position += i;
            return;
        }
        this.bsa.m70700it(str);
    }

    /* JADX INFO: renamed from: a */
    private static void m70731a(String str, int i, int i2, byte[] bArr, int i3) {
        int i4;
        if (i2 <= str.length() && i2 >= 0) {
            int i5 = 0;
            while (i5 < i2) {
                int i6 = i5 + 1;
                char cCharAt = str.charAt(i5);
                if (cCharAt < 128) {
                    i4 = i3 + 1;
                    bArr[i3] = (byte) (((byte) cCharAt) ^ 1);
                } else {
                    i4 = i3 + 1;
                    bArr[i3] = (byte) cCharAt;
                }
                i5 = i6;
                i3 = i4;
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private void m70760v(String str, int i) {
        C15539b c15539b = this.bsa;
        if (c15539b == null) {
            return;
        }
        c15539b.m70693a((short) i);
        if (i == str.length()) {
            C15539b c15539b2 = this.bsa;
            m70731a(str, 0, i, c15539b2.brM, c15539b2.position);
        } else {
            this.bsa.m70700it(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m70736a(String str, String str2, C15538a.i iVar) {
        int iM70686iu = C15539b.m70686iu(str2);
        if (iVar == null) {
            int iM70686iu2 = C15539b.m70686iu(str);
            m70752gm(iM70686iu2);
            int i = iM70686iu2 + 4;
            this.bsg = i + iM70686iu;
            m70720Xy();
            C15539b c15539b = this.bsa;
            if (c15539b != null) {
                c15539b.m70695e((byte) 6);
            }
            m70759u(str, iM70686iu2);
            m70760v(str2, iM70686iu);
            Map<String, C15538a.b> map = this.bsd;
            int i2 = this.bsf;
            map.put(str, new C15538a.i(i2, i2 + i, str2, iM70686iu, false));
            m70718Xw();
        } else {
            int i3 = iVar.offset;
            int i4 = i3 - iVar.start;
            int i5 = iVar.brJ;
            boolean z = false;
            if (i5 == iM70686iu) {
                this.bsc ^= this.bsa.m70691L(i3, i5);
                if (iM70686iu == str2.length()) {
                    m70731a(str2, 0, iM70686iu, this.bsa.brM, iVar.offset);
                } else {
                    C15539b c15539b2 = this.bsa;
                    if (c15539b2 != null) {
                        c15539b2.position = iVar.offset;
                        c15539b2.m70700it(str2);
                    }
                }
                this.bsf = iVar.offset;
                this.bsg = iM70686iu;
            } else {
                this.bsg = i4 + iM70686iu;
                m70720Xy();
                C15539b c15539b3 = this.bsa;
                if (c15539b3 != null) {
                    c15539b3.m70695e((byte) 6);
                }
                int i6 = i4 - 3;
                C15539b c15539b4 = this.bsa;
                if (c15539b4 != null) {
                    byte[] bArr = c15539b4.brM;
                    System.arraycopy(bArr, iVar.start + 1, bArr, c15539b4.position, i6);
                }
                C15539b c15539b5 = this.bsa;
                if (c15539b5 != null) {
                    c15539b5.position += i6;
                }
                m70760v(str2, iM70686iu);
                m70726a((byte) 6, iVar.start, iVar.offset + iVar.brJ);
                str = iVar.brK ? (String) iVar.value : null;
                iVar.brK = false;
                int i7 = this.bsf;
                iVar.start = i7;
                iVar.offset = i7 + i4;
                iVar.brJ = iM70686iu;
                z = true;
            }
            iVar.value = str2;
            m70718Xw();
            if (z) {
                m70721Xz();
            }
            if (str != null) {
                C15545h.m70786h(new File(this.apn + this.name, str));
            }
        }
        m70711Xp();
    }

    /* JADX INFO: renamed from: a */
    private void m70735a(String str, Object obj, byte[] bArr, C15538a.j jVar, byte b2) {
        if (jVar == null) {
            m70733a(str, obj, bArr, b2);
        } else if (jVar.brK || jVar.brJ != bArr.length) {
            m70734a(str, obj, bArr, jVar);
        } else {
            updateBytes(jVar.offset, bArr);
            jVar.value = obj;
        }
        m70711Xp();
    }

    /* JADX INFO: renamed from: a */
    private void m70733a(String str, Object obj, byte[] bArr, byte b2) {
        Object obj2;
        int length;
        C15538a.b hVar;
        int iM70722a = m70722a(str, bArr, b2);
        if (iM70722a != 0) {
            String str2 = this.bsj;
            boolean z = str2 != null;
            if (z) {
                this.bsj = null;
                length = 32;
                obj2 = str2;
            } else {
                obj2 = obj;
                length = bArr.length;
            }
            if (b2 == 6) {
                hVar = new C15538a.i(this.bsf, iM70722a, (String) obj2, length, z);
            } else if (b2 == 7) {
                hVar = new C15538a.a(this.bsf, iM70722a, obj2, length, z);
            } else {
                hVar = new C15538a.h(this.bsf, iM70722a, obj2, length, z);
            }
            this.bsd.put(str, hVar);
            m70718Xw();
        }
    }

    /* JADX INFO: renamed from: a */
    private void m70734a(String str, Object obj, byte[] bArr, @NonNull C15538a.j jVar) {
        int iM70722a = m70722a(str, bArr, jVar.mo70680Xi());
        if (iM70722a != 0) {
            String str2 = jVar.brK ? (String) jVar.value : null;
            m70726a(jVar.mo70680Xi(), jVar.start, jVar.offset + jVar.brJ);
            String str3 = this.bsj;
            boolean z = str3 != null;
            jVar.start = this.bsf;
            jVar.offset = iM70722a;
            jVar.brK = z;
            if (z) {
                jVar.value = str3;
                jVar.brJ = 32;
                this.bsj = null;
            } else {
                jVar.value = obj;
                jVar.brJ = bArr.length;
            }
            m70718Xw();
            m70721Xz();
            if (str2 != null) {
                C15545h.m70786h(new File(this.apn + this.name, str2));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private int m70722a(String str, byte[] bArr, byte b2) {
        this.bsj = null;
        if (bArr.length < 2048) {
            return m70743b(str, bArr, b2);
        }
        info("large value, key: " + str + ", size: " + bArr.length);
        String strM70779XE = C15545h.m70779XE();
        if (C15545h.m70782a(new File(this.apn + this.name, strM70779XE), bArr)) {
            this.bsj = strM70779XE;
            byte[] bArr2 = new byte[32];
            strM70779XE.getBytes(0, 32, bArr2, 0);
            return m70743b(str, bArr2, (byte) (b2 | InterfaceC5106c.f17081b));
        }
        m70757iy("save large value failed");
        return 0;
    }

    /* JADX INFO: renamed from: b */
    private int m70743b(String str, byte[] bArr, byte b2) {
        m70730a(str, b2, bArr.length + 2);
        C15539b c15539b = this.bsa;
        if (c15539b == null) {
            return 0;
        }
        c15539b.m70693a((short) bArr.length);
        C15539b c15539b2 = this.bsa;
        int i = c15539b2.position;
        c15539b2.m70701p(bArr);
        return i;
    }

    /* JADX INFO: renamed from: a */
    private void m70726a(byte b2, int i, int i2) {
        byte[] bArr;
        m70703N(i, i2);
        byte b3 = (byte) (b2 | (-128));
        C15539b c15539b = this.bsa;
        if (c15539b != null && (bArr = c15539b.brM) != null) {
            this.bsc = ((((long) (bArr[i] ^ b3)) & 255) << ((i & 7) << 3)) ^ this.bsc;
            bArr[i] = b3;
        }
        this.bsh = i;
    }

    /* JADX INFO: renamed from: Xz */
    private void m70721Xz() {
        if (this.bsk < (m70719Xx() << 1)) {
            if (this.bsl.size() < (this.bsb < 16384 ? 80 : 160)) {
                return;
            }
        }
        m70754go(0);
    }

    /* JADX INFO: renamed from: XA */
    private void m70704XA() {
        ArrayList<e> arrayList = this.bsl;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size() - 1;
        e eVar = this.bsl.get(size);
        while (size > 0) {
            int i = size - 1;
            e eVar2 = this.bsl.get(i);
            if (eVar.start == eVar2.end) {
                eVar2.end = eVar.end;
                this.bsl.remove(size);
            }
            eVar = eVar2;
            size = i;
        }
    }

    /* JADX INFO: renamed from: go */
    private void m70754go(int i) {
        int i2;
        ArrayList<e> arrayList = this.bsl;
        if (arrayList == null || this.bsa == null) {
            return;
        }
        Collections.sort(arrayList);
        m70704XA();
        e eVar = this.bsl.get(0);
        int i3 = eVar.start;
        int i4 = this.bsb;
        int i5 = i4 - this.bsk;
        int i6 = i5 - 12;
        int i7 = i5 - i3;
        int i8 = i4 - i3;
        boolean z = i6 < i8 + i7;
        if (!z) {
            this.bsc ^= this.bsa.m70691L(i3, i8);
        }
        int size = this.bsl.size();
        int i9 = size - 1;
        int i10 = this.bsb - this.bsl.get(i9).end;
        int[] iArr = new int[(i10 > 0 ? size : i9) << 1];
        int i11 = eVar.start;
        int i12 = eVar.end;
        for (int i13 = 1; i13 < size; i13++) {
            e eVar2 = this.bsl.get(i13);
            int i14 = eVar2.start - i12;
            byte[] bArr = this.bsa.brM;
            System.arraycopy(bArr, i12, bArr, i11, i14);
            int i15 = (i13 - 1) << 1;
            iArr[i15] = i12;
            iArr[i15 + 1] = i12 - i11;
            i11 += i14;
            i12 = eVar2.end;
        }
        if (i10 > 0) {
            byte[] bArr2 = this.bsa.brM;
            System.arraycopy(bArr2, i12, bArr2, i11, i10);
            int i16 = i9 << 1;
            iArr[i16] = i12;
            iArr[i16 + 1] = i12 - i11;
        }
        m70705XB();
        if (z) {
            this.bsc = this.bsa.m70691L(12, i6);
        } else {
            this.bsc ^= this.bsa.m70691L(i3, i7);
        }
        this.bsb = i5;
        if (this.bsm == 0) {
            MappedByteBuffer mappedByteBuffer = this.brY;
            if (mappedByteBuffer != null) {
                i2 = 0;
                mappedByteBuffer.putInt(0, -1);
                this.brY.putLong(4, this.bsc);
                this.brY.position(i3);
                this.brY.put(this.bsa.brM, i3, i7);
                this.brY.putInt(0, i6);
            } else {
                i2 = 0;
            }
            MappedByteBuffer mappedByteBuffer2 = this.brZ;
            if (mappedByteBuffer2 != null) {
                mappedByteBuffer2.putInt(i2, i6);
                this.brZ.putLong(4, this.bsc);
                this.brZ.position(i3);
                this.brZ.put(this.bsa.brM, i3, i7);
            }
        } else {
            this.bsa.m70690J(0, i6);
            this.bsa.m70699h(4, this.bsc);
        }
        m70727a(i3, iArr);
        int i17 = i5 + i;
        if (this.bsa.brM.length - i17 > brR) {
            m70755gp(i17);
        }
        info("gc finish");
    }

    /* JADX INFO: renamed from: a */
    private void m70727a(int i, int[] iArr) {
        Map<String, C15538a.b> map = this.bsd;
        if (map == null) {
            return;
        }
        for (C15538a.b bVar : map.values()) {
            int i2 = bVar.offset;
            if (i2 > i) {
                int i3 = iArr[(C15545h.binarySearch(iArr, i2) << 1) + 1];
                bVar.offset -= i3;
                if (bVar.mo70680Xi() >= 6) {
                    ((C15538a.j) bVar).start -= i3;
                }
            }
        }
    }

    /* JADX INFO: renamed from: gp */
    private void m70755gp(int i) {
        int i2 = PAGE_SIZE;
        int iM70702M = m70702M(i2, i + i2);
        C15539b c15539b = this.bsa;
        if (c15539b != null) {
            byte[] bArr = c15539b.brM;
            if (iM70702M >= bArr.length) {
                return;
            }
            byte[] bArr2 = new byte[iM70702M];
            System.arraycopy(bArr, 0, bArr2, 0, this.bsb);
            this.bsa.brM = bArr2;
        }
        if (this.bsm == 0) {
            try {
                long j = iM70702M;
                this.brU.truncate(j);
                FileChannel fileChannel = this.brU;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.brY = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.brV.truncate(j);
                MappedByteBuffer map2 = this.brV.map(mapMode, 0L, j);
                this.brZ = map2;
                map2.order(byteOrder);
            } catch (Throwable th) {
                m70761z(new Exception("map failed", th));
                m70715Xt();
            }
        }
        info("truncate finish");
    }

    /* JADX INFO: renamed from: M */
    private int m70702M(int i, int i2) {
        if (i2 > 536870912) {
            IllegalStateException illegalStateException = new IllegalStateException("data size out of limit");
            if (C14335a.f59554pe.booleanValue()) {
                throw illegalStateException;
            }
            m70761z(illegalStateException);
        }
        int i3 = PAGE_SIZE;
        if (i2 <= i3) {
            return i3;
        }
        while (i < i2) {
            int i4 = brQ;
            i = i <= i4 ? i << 1 : i + i4;
        }
        return i;
    }

    /* JADX INFO: renamed from: N */
    private void m70703N(int i, int i2) {
        this.bsk += i2 - i;
        ArrayList<e> arrayList = this.bsl;
        if (arrayList != null) {
            arrayList.add(new e(i, i2));
        }
    }

    /* JADX INFO: renamed from: XB */
    private void m70705XB() {
        this.bsk = 0;
        ArrayList<e> arrayList = this.bsl;
        if (arrayList != null) {
            arrayList.clear();
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.c$e */
    public static class e implements Comparable<e> {
        int end;
        int start;

        public e(int i, int i2) {
            this.start = i;
            this.end = i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(e eVar) {
            return this.start - eVar.start;
        }
    }

    /* JADX INFO: renamed from: iy */
    private void m70757iy(String str) {
        d dVar = this.brT;
        if (dVar != null) {
            dVar.mo70770e(this.name, new Exception(str));
        }
    }

    /* JADX INFO: renamed from: z */
    private void m70761z(Throwable th) {
        d dVar = this.brT;
        if (dVar != null) {
            dVar.mo70770e(this.name, th);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m70751g(Exception exc) {
        d dVar = this.brT;
        if (dVar != null) {
            dVar.mo70769a(this.name, exc);
        }
    }

    private void info(String str) {
        d dVar = this.brT;
        if (dVar != null) {
            dVar.mo70771i(this.name, str);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.c$c */
    public static class c {
        private static Map<String, C15540c> bst;
        private static List<String> bsu;
        private static int bsv;
        public static Map<String, Integer> bsw;

        private static int getSize(int i) {
            return (int) ((i / 0.75f) + 1.0f);
        }

        public c(int i) {
            int size = getSize(i);
            bst = new ConcurrentHashMap(size);
            bsw = new HashMap(size);
            bsu = new CopyOnWriteArrayList();
            bsv = i;
        }

        /* JADX INFO: renamed from: gq */
        private static void m70767gq(int i) {
            C15541d.bsx.mo70771i("Ks_UnionKv", "reSize:" + i);
            bsv = i;
        }

        /* JADX INFO: renamed from: iz */
        public static C15540c m70768iz(String str) {
            if (bst == null) {
                bst = new ConcurrentHashMap(getSize(bsv));
            }
            if (bsu == null) {
                bsu = new CopyOnWriteArrayList();
            }
            C15540c c15540c = bst.get(str);
            if (c15540c == null) {
                return null;
            }
            bsu.remove(str);
            bsu.add(str);
            return c15540c;
        }

        /* JADX INFO: renamed from: b */
        public static void m70766b(String str, C15540c c15540c) {
            if (bst == null) {
                bst = new ConcurrentHashMap(getSize(bsv));
            }
            if (bsu == null) {
                bsu = new CopyOnWriteArrayList();
            }
            if (bst.containsKey(str)) {
                bsu.remove(str);
                bsu.add(str);
            } else {
                bsu.add(str);
            }
            bst.put(str, c15540c);
            if (bst.size() > bsv) {
                Integer num = bsw.get(bsu.get(0));
                if (num != null && num.intValue() != 2) {
                    m70767gq(bsv + 1);
                    return;
                }
                C15540c c15540c2 = bst.get(bsu.get(0));
                if (c15540c2 != null) {
                    c15540c2.release();
                }
                bst.remove(bsu.get(0));
                bsu.remove(0);
            }
        }

        public static void remove(String str) {
            List<String> list = bsu;
            if (list != null) {
                list.remove(str);
            }
            Map<String, C15540c> map = bst;
            if (map != null) {
                map.remove(str);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.a.c$a */
    public static class a {
        static int bsq = 11;
        static final c bsr = new c(11);
        private final String apn;
        private int bsm = 0;
        private b[] bss;
        private final String name;

        public a(String str, String str2) {
            if (str == null || str.isEmpty()) {
                throw new IllegalArgumentException("path is empty");
            }
            if (str2 == null || str2.isEmpty()) {
                throw new IllegalArgumentException("name is empty");
            }
            if (!str.endsWith("/")) {
                str = str + DXTemplateNamePathUtil.DIR;
            }
            this.apn = str;
            this.name = str2;
        }

        /* JADX INFO: renamed from: XC */
        public final C15540c m70762XC() {
            String str = this.apn + this.name;
            C15540c c15540cM70768iz = c.m70768iz(str);
            if (c15540cM70768iz == null) {
                synchronized (a.class) {
                    try {
                        c15540cM70768iz = c.m70768iz(str);
                        if (c15540cM70768iz == null) {
                            c15540cM70768iz = new C15540c(this.apn, this.name, this.bss, this.bsm);
                            c.m70766b(str, c15540cM70768iz);
                        }
                    } finally {
                    }
                }
            }
            Integer num = c.bsw.get(str);
            if (num != null) {
                c.bsw.put(str, Integer.valueOf(num.intValue() + 1));
            } else {
                c.bsw.put(str, 1);
            }
            return c15540cM70768iz;
        }
    }

    public final synchronized String toString() {
        return "FastKV: path:" + this.apn + " name:" + this.name;
    }
}
