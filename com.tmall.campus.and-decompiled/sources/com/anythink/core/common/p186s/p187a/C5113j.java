package com.anythink.core.common.p186s.p187a;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.FileObserver;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.anythink.core.common.p186s.p187a.C5105b;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5102a;
import com.anythink.core.common.p186s.p187a.p188a.InterfaceC5103b;
import com.anythink.core.common.p202v.C5208v;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.taobao.android.dinamicx.template.utils.DXTemplateNamePathUtil;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: com.anythink.core.common.s.a.j */
/* JADX INFO: loaded from: classes2.dex */
public final class C5113j extends AbstractSharedPreferencesC5101a {

    /* JADX INFO: renamed from: S */
    private static final String f17127S = "j";

    /* JADX INFO: renamed from: T */
    private static final int f17128T = 1;

    /* JADX INFO: renamed from: U */
    private static final int f17129U = 2;

    /* JADX INFO: renamed from: V */
    private static final int f17130V = 3000;

    /* JADX INFO: renamed from: W */
    private static final Random f17131W = new Random();

    /* JADX INFO: renamed from: X */
    private final boolean f17132X;

    /* JADX INFO: renamed from: Y */
    private final File f17133Y;

    /* JADX INFO: renamed from: Z */
    private final File f17134Z;

    /* JADX INFO: renamed from: aa */
    private RandomAccessFile f17135aa;

    /* JADX INFO: renamed from: ab */
    private RandomAccessFile f17136ab;

    /* JADX INFO: renamed from: ac */
    private FileChannel f17137ac;

    /* JADX INFO: renamed from: ad */
    private FileChannel f17138ad;

    /* JADX INFO: renamed from: ae */
    private MappedByteBuffer f17139ae;

    /* JADX INFO: renamed from: af */
    private FileLock f17140af;

    /* JADX INFO: renamed from: ag */
    private int[] f17141ag;

    /* JADX INFO: renamed from: ah */
    private int f17142ah;

    /* JADX INFO: renamed from: ai */
    private long f17143ai;

    /* JADX INFO: renamed from: aj */
    private boolean f17144aj;

    /* JADX INFO: renamed from: ak */
    private final Executor f17145ak;

    /* JADX INFO: renamed from: al */
    private volatile b f17146al;

    /* JADX INFO: renamed from: am */
    private final Set<String> f17147am;

    /* JADX INFO: renamed from: an */
    private final Handler f17148an;

    public C5113j(String str, String str2, InterfaceC5103b[] interfaceC5103bArr, InterfaceC5102a interfaceC5102a, boolean z) {
        super(str, str2, interfaceC5103bArr, interfaceC5102a);
        this.f17141ag = new int[16];
        this.f17142ah = 0;
        this.f17144aj = false;
        this.f17145ak = new ExecutorC5112i();
        this.f17147am = new HashSet();
        this.f17148an = new Handler(Looper.getMainLooper()) { // from class: com.anythink.core.common.s.a.j.2
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i = message.what;
                if (i == 1) {
                    C5113j.this.f17145ak.execute(new Runnable() { // from class: com.anythink.core.common.s.a.j.2.1
                        @Override // java.lang.Runnable
                        public final void run() {
                            C5113j.this.m13772C();
                        }
                    });
                } else {
                    if (i != 2) {
                        return;
                    }
                    C5113j.this.apply();
                }
            }
        };
        this.f17133Y = new File(str, str2 + ".kva");
        this.f17134Z = new File(str, str2 + ".kvb");
        this.f17132X = z;
        SystemClock.currentThreadTimeMillis();
        m13783j();
    }

    /* JADX INFO: renamed from: j */
    private synchronized void m13783j() {
        try {
            long jNanoTime = System.nanoTime();
            if (!m13790q()) {
                m13785l();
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
                m13674c("loading finish, data len:" + this.f17033A + ", get keys:" + this.f17035C.size() + ", use time:" + ((System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND) + " ms");
            }
            m13784k();
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13661a(C5110g c5110g) {
        m13774a(c5110g.f17037E);
    }

    /* JADX INFO: renamed from: k */
    private void m13784k() {
        File file;
        if (this.f17132X && this.f17146al == null && (file = this.f17134Z) != null && file.exists()) {
            this.f17146al = new b(this.f17134Z.getPath());
            this.f17146al.startWatching();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8 A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:19:0x0067, B:23:0x0077, B:28:0x008c, B:61:0x0163, B:31:0x00a1, B:35:0x00ad, B:37:0x00ba, B:38:0x00c7, B:40:0x00cb, B:42:0x00d1, B:45:0x00d8, B:46:0x00e7, B:48:0x00f0, B:51:0x0108, B:53:0x0118, B:55:0x0120, B:57:0x0145, B:59:0x014b, B:60:0x015b, B:50:0x00fb, B:22:0x0073, B:65:0x016b), top: B:77:0x0067, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x015b A[Catch: all -> 0x009e, TryCatch #2 {all -> 0x009e, blocks: (B:19:0x0067, B:23:0x0077, B:28:0x008c, B:61:0x0163, B:31:0x00a1, B:35:0x00ad, B:37:0x00ba, B:38:0x00c7, B:40:0x00cb, B:42:0x00d1, B:45:0x00d8, B:46:0x00e7, B:48:0x00f0, B:51:0x0108, B:53:0x0118, B:55:0x0120, B:57:0x0145, B:59:0x014b, B:60:0x015b, B:50:0x00fb, B:22:0x0073, B:65:0x016b), top: B:77:0x0067, outer: #1 }] */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void m13785l() {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            try {
                if (!C5115l.m13811a(this.f17133Y) || !C5115l.m13811a(this.f17134Z)) {
                    if (i3 >= 3) {
                        break;
                    }
                    Thread.sleep(20L);
                    i3++;
                } else {
                    break;
                }
            } catch (Throwable th) {
                if (th instanceof Exception) {
                    m13663a(th);
                }
                m13672c();
                return;
            }
        }
        if (this.f17133Y.exists() && this.f17134Z.exists()) {
            this.f17135aa = new RandomAccessFile(this.f17133Y, "rw");
            this.f17136ab = new RandomAccessFile(this.f17134Z, "rw");
            long length = this.f17135aa.length();
            long length2 = this.f17136ab.length();
            this.f17137ac = this.f17135aa.getChannel();
            FileChannel channel = this.f17136ab.getChannel();
            this.f17138ad = channel;
            FileLock fileLockLock = channel.lock();
            try {
                try {
                    MappedByteBuffer map = this.f17137ac.map(FileChannel.MapMode.READ_WRITE, 0L, length > 0 ? length : AbstractSharedPreferencesC5101a.f17029r);
                    this.f17139ae = map;
                    map.order(ByteOrder.LITTLE_ENDIAN);
                    if (length == 0 && length2 == 0) {
                        this.f17033A = 12;
                        RandomAccessFile randomAccessFile = this.f17136ab;
                        int i4 = AbstractSharedPreferencesC5101a.f17029r;
                        randomAccessFile.setLength(i4);
                        this.f17138ad.truncate(i4);
                    } else if (m13666a(this.f17134Z)) {
                        if (length == length2 && this.f17037E.f17099a.length == this.f17139ae.capacity()) {
                            byte[] bArr = this.f17037E.f17099a;
                            int i5 = this.f17033A;
                            byte[] bArr2 = new byte[i5];
                            this.f17139ae.get(bArr2, 0, i5);
                            while (true) {
                                i = this.f17033A;
                                if (i2 >= i || bArr2[i2] != bArr[i2]) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                            if (i2 == i) {
                            }
                        } else {
                            m13670b(new Exception("A file error"));
                            m13788o();
                        }
                    } else {
                        this.f17142ah = 0;
                        mo13676d();
                        C5109f c5109f = this.f17037E;
                        if (c5109f == null || c5109f.f17099a.length != this.f17139ae.capacity()) {
                            this.f17037E = new C5109f(this.f17139ae.capacity());
                        }
                        int i6 = this.f17139ae.getInt();
                        int i7 = (-1073741825) & i6;
                        boolean zM13635b = AbstractSharedPreferencesC5101a.m13635b(i6);
                        if (i7 >= 0 && i7 <= length - 12) {
                            this.f17033A = i7 + 12;
                            long j = this.f17139ae.getLong(4);
                            this.f17139ae.rewind();
                            this.f17139ae.get(this.f17037E.f17099a, 0, this.f17033A);
                            if (j == this.f17037E.m13730b(12, i7) && m13667a(zM13635b)) {
                                this.f17034B = j;
                                m13670b(new Exception("B file error"));
                                m13787n();
                            }
                        } else {
                            m13671b("both files error");
                            m13770A();
                        }
                    }
                    m13786m();
                    fileLockLock.release();
                    return;
                } catch (IOException e) {
                    m13663a(e);
                    m13662a(this.f17133Y, this.f17134Z);
                    fileLockLock.release();
                    return;
                }
            } finally {
                fileLockLock.release();
            }
        }
        m13663a(new Exception("open file failed"));
    }

    /* JADX INFO: renamed from: m */
    private void m13786m() {
        MappedByteBuffer mappedByteBuffer = this.f17139ae;
        if (mappedByteBuffer == null || this.f17033A + 8 >= mappedByteBuffer.capacity()) {
            return;
        }
        this.f17143ai = this.f17139ae.getLong(this.f17033A);
    }

    /* JADX INFO: renamed from: n */
    private void m13787n() {
        try {
            if (C5115l.m13811a(this.f17134Z)) {
                m13782e(this.f17139ae.capacity());
                m13776b(0, this.f17033A);
            }
        } catch (Exception e) {
            m13663a(e);
        }
    }

    /* JADX INFO: renamed from: o */
    private void m13788o() {
        try {
            if (m13789p()) {
                this.f17139ae.position(0);
                this.f17139ae.put(this.f17037E.f17099a, 0, this.f17033A);
            }
        } catch (Exception e) {
            m13663a(e);
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m13789p() {
        int length = this.f17037E.f17099a.length;
        try {
            if (this.f17135aa == null) {
                if (!C5115l.m13811a(this.f17133Y)) {
                    return false;
                }
                this.f17135aa = new RandomAccessFile(this.f17133Y, "rw");
            }
            long j = length;
            if (this.f17135aa.length() != j) {
                this.f17135aa.setLength(j);
            }
            FileChannel fileChannel = this.f17137ac;
            if (fileChannel == null) {
                this.f17137ac = this.f17135aa.getChannel();
            } else if (fileChannel.size() != j) {
                this.f17137ac.truncate(j);
            }
            MappedByteBuffer mappedByteBuffer = this.f17139ae;
            if (mappedByteBuffer != null && mappedByteBuffer.capacity() == length) {
                return true;
            }
            MappedByteBuffer map = this.f17137ac.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            this.f17139ae = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            return true;
        } catch (Exception e) {
            m13663a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m13790q() {
        File file = new File(this.f17053v, this.f17054w + ".kvc");
        File file2 = new File(this.f17053v, this.f17054w + ".tmp");
        boolean z = false;
        try {
            if (!file.exists()) {
                file = file2.exists() ? file2 : null;
            }
            if (file != null) {
                if (m13666a(file)) {
                    if (m13774a(this.f17037E)) {
                        m13674c("recover from c file");
                        z = true;
                    }
                } else {
                    m13672c();
                }
                m13669b();
            }
        } catch (Exception e) {
            m13663a(e);
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    private boolean m13774a(C5109f c5109f) {
        int length = c5109f.f17099a.length;
        try {
            if (!C5115l.m13811a(this.f17133Y) || !C5115l.m13811a(this.f17134Z)) {
                throw new Exception("open file failed");
            }
            if (this.f17136ab == null) {
                this.f17136ab = new RandomAccessFile(this.f17134Z, "rw");
            }
            if (this.f17138ad == null) {
                this.f17138ad = this.f17136ab.getChannel();
            }
            FileLock fileLockLock = this.f17140af == null ? this.f17138ad.lock() : null;
            try {
                m13789p();
                this.f17139ae.put(c5109f.f17099a, 0, this.f17033A);
                m13786m();
                long j = length;
                if (this.f17136ab.length() != j) {
                    this.f17136ab.setLength(j);
                }
                this.f17138ad.truncate(j);
                m13776b(0, this.f17033A);
                this.f17138ad.force(false);
                if (fileLockLock != null) {
                    fileLockLock.release();
                }
                m13784k();
                return true;
            } catch (Throwable th) {
                if (fileLockLock != null) {
                    fileLockLock.release();
                }
                throw th;
            }
        } catch (Exception e) {
            m13663a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    private void m13776b(int i, int i2) throws IOException {
        MappedByteBuffer mappedByteBuffer = this.f17139ae;
        mappedByteBuffer.position(i);
        mappedByteBuffer.limit(i2 + i);
        if (this.f17138ad.size() != mappedByteBuffer.capacity()) {
            this.f17138ad.truncate(mappedByteBuffer.capacity());
        }
        this.f17138ad.position(i);
        while (mappedByteBuffer.hasRemaining()) {
            this.f17138ad.write(mappedByteBuffer);
        }
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    /* JADX INFO: renamed from: c */
    private void m13779c(int i, int i2) {
        byte[] bArr = this.f17037E.f17099a;
        this.f17139ae.position(i);
        this.f17139ae.put(bArr, i, i2);
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor remove(String str) {
        try {
            mo13682g();
            mo13681f(str);
            C5105b.b bVar = this.f17035C.get(str);
            if (bVar != null) {
                this.f17035C.remove(str);
                this.f17045M.m13823b(str);
                this.f17044L.m13823b(str);
                byte bMo13700a = bVar.mo13700a();
                String str2 = null;
                if (bMo13700a <= 5) {
                    int iM13707b = C5109f.m13707b(str);
                    int i = bVar.f17069a;
                    mo13656a(bMo13700a, i - (iM13707b + 2), i + AbstractSharedPreferencesC5101a.f17027o[bMo13700a]);
                } else {
                    C5105b.j jVar = (C5105b.j) bVar;
                    mo13656a(bMo13700a, jVar.f17077d, jVar.f17069a + jVar.f17078e);
                    if (jVar.f17079f) {
                        str2 = (String) jVar.f17076c;
                    }
                }
                if (str2 != null) {
                    this.f17040H.add(str2);
                }
                mo13684h();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: f */
    public final void mo13681f(String str) {
        if (this.f17050R.isEmpty()) {
            return;
        }
        this.f17147am.add(str);
    }

    /* JADX INFO: renamed from: r */
    private synchronized void m13791r() {
        try {
            if (!this.f17147am.isEmpty()) {
                Iterator<String> it = this.f17147am.iterator();
                while (it.hasNext()) {
                    m13679e(it.next());
                }
                this.f17147am.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: s */
    private synchronized void m13792s() {
        try {
            try {
                MappedByteBuffer mappedByteBuffer = this.f17139ae;
                if (mappedByteBuffer != null) {
                    mappedByteBuffer.force();
                }
                FileChannel fileChannel = this.f17138ad;
                if (fileChannel != null) {
                    fileChannel.force(true);
                }
            } catch (Exception e) {
                m13663a(e);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        return m13794u();
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        this.f17047O.execute(new Runnable() { // from class: com.anythink.core.common.s.a.j.1
            @Override // java.lang.Runnable
            public final void run() {
                C5113j.this.m13794u();
            }
        });
    }

    /* JADX INFO: renamed from: t */
    private boolean m13793t() {
        C5109f c5109f = this.f17037E;
        c5109f.f17100b = 0;
        int iM13734c = c5109f.m13734c() & (-1073741825);
        long jM13736d = this.f17037E.m13736d();
        this.f17034B = jM13736d;
        this.f17033A = iM13734c + 12;
        if (jM13736d == this.f17037E.m13730b(12, iM13734c)) {
            return m13774a(this.f17037E);
        }
        m13770A();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public synchronized boolean m13794u() {
        if (this.f17140af == null) {
            return false;
        }
        if (this.f17037E == null || (this.f17142ah == 0 && !this.f17144aj)) {
            m13796w();
            return false;
        }
        try {
            int iM13651a = m13651a(this.f17033A - 12);
            this.f17037E.m13724a(0, iM13651a);
            this.f17037E.m13725a(4, this.f17034B);
            if (this.f17144aj) {
                boolean zM13793t = m13793t();
                if (zM13793t) {
                    this.f17144aj = false;
                }
                this.f17142ah = 0;
                if (!this.f17040H.isEmpty()) {
                    this.f17040H.clear();
                }
                m13795v();
                m13796w();
                m13791r();
                return zM13793t;
            }
            if (!m13789p()) {
                MappedByteBuffer mappedByteBuffer = this.f17139ae;
                if (mappedByteBuffer == null) {
                    this.f17144aj = true;
                } else if (mappedByteBuffer != null) {
                    m13798y();
                    m13786m();
                    C5109f c5109f = this.f17037E;
                    c5109f.f17100b = 0;
                    int iM13734c = c5109f.m13734c();
                    int i = (-1073741825) & iM13734c;
                    boolean zM13635b = AbstractSharedPreferencesC5101a.m13635b(iM13734c);
                    long jM13736d = this.f17037E.m13736d();
                    this.f17034B = jM13736d;
                    this.f17033A = i + 12;
                    if (jM13736d != this.f17037E.m13730b(12, i) || !m13667a(zM13635b)) {
                        m13770A();
                    }
                }
                return false;
            }
            m13782e(this.f17139ae.capacity());
            this.f17139ae.putInt(0, iM13651a);
            this.f17139ae.putLong(4, this.f17034B);
            for (int i2 = 0; i2 < this.f17142ah; i2 += 2) {
                int[] iArr = this.f17141ag;
                int i3 = iArr[i2];
                int i4 = iArr[i2 + 1];
                byte[] bArr = this.f17037E.f17099a;
                this.f17139ae.position(i3);
                this.f17139ae.put(bArr, i3, i4);
            }
            if (this.f17033A + 8 < this.f17139ae.capacity()) {
                long jNextLong = f17131W.nextLong() ^ System.nanoTime();
                this.f17143ai = jNextLong;
                this.f17139ae.putLong(this.f17033A, jNextLong);
            }
            m13776b(0, 12);
            for (int i5 = 0; i5 < this.f17142ah; i5 += 2) {
                int[] iArr2 = this.f17141ag;
                m13776b(iArr2[i5], iArr2[i5 + 1]);
            }
            if (!this.f17040H.isEmpty()) {
                Iterator<String> it = this.f17040H.iterator();
                while (it.hasNext()) {
                    m13664a(it.next());
                }
            }
            int length = this.f17037E.f17099a.length;
            int i6 = this.f17033A;
            if (length - i6 > AbstractSharedPreferencesC5101a.f17030s) {
                int i7 = AbstractSharedPreferencesC5101a.f17029r;
                int iM13612a = AbstractSharedPreferencesC5101a.m13612a(i7, i6 + i7);
                byte[] bArr2 = this.f17037E.f17099a;
                if (iM13612a < bArr2.length) {
                    byte[] bArr3 = new byte[iM13612a];
                    System.arraycopy(bArr2, 0, bArr3, 0, this.f17033A);
                    this.f17037E.f17099a = bArr3;
                    try {
                        long j = iM13612a;
                        this.f17137ac.truncate(j);
                        MappedByteBuffer map = this.f17137ac.map(FileChannel.MapMode.READ_WRITE, 0L, j);
                        this.f17139ae = map;
                        map.order(ByteOrder.LITTLE_ENDIAN);
                        this.f17136ab.setLength(j);
                        this.f17138ad.truncate(j);
                    } catch (Exception e) {
                        m13663a(new Exception("map failed", e));
                        this.f17144aj = true;
                    }
                    m13674c("truncate finish");
                }
            }
            this.f17142ah = 0;
            if (!this.f17040H.isEmpty()) {
                this.f17040H.clear();
            }
            m13795v();
            m13796w();
            m13791r();
            return true;
        } catch (Throwable th) {
            try {
                if (th instanceof Exception) {
                    m13663a(th);
                }
                this.f17144aj = true;
                this.f17142ah = 0;
                if (!this.f17040H.isEmpty()) {
                    this.f17040H.clear();
                }
                m13795v();
                m13796w();
                m13791r();
                return false;
            } finally {
                this.f17142ah = 0;
                if (!this.f17040H.isEmpty()) {
                    this.f17040H.clear();
                }
                m13795v();
                m13796w();
                m13791r();
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private void m13795v() {
        while (this.f17046N.m13705a()) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: g */
    public final void mo13682g() {
        if (this.f17140af != null) {
            return;
        }
        if (this.f17138ad == null) {
            m13785l();
            m13784k();
        }
        FileChannel fileChannel = this.f17138ad;
        if (fileChannel != null) {
            try {
                this.f17140af = fileChannel.lock();
                try {
                    m13799z();
                } finally {
                    this.f17148an.sendEmptyMessageDelayed(2, C3774b.f5560a);
                }
            } catch (Exception e) {
                m13663a(e);
            }
        }
    }

    /* JADX INFO: renamed from: w */
    private synchronized void m13796w() {
        FileLock fileLock = this.f17140af;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Exception e) {
                m13663a(e);
            }
            this.f17140af = null;
            this.f17148an.removeMessages(2);
        }
    }

    /* JADX INFO: renamed from: x */
    private void m13797x() {
        if (this.f17139ae == null) {
            return;
        }
        m13798y();
        m13786m();
        C5109f c5109f = this.f17037E;
        c5109f.f17100b = 0;
        int iM13734c = c5109f.m13734c();
        int i = (-1073741825) & iM13734c;
        boolean zM13635b = AbstractSharedPreferencesC5101a.m13635b(iM13734c);
        long jM13736d = this.f17037E.m13736d();
        this.f17034B = jM13736d;
        this.f17033A = i + 12;
        if (jM13736d == this.f17037E.m13730b(12, i) && m13667a(zM13635b)) {
            return;
        }
        m13770A();
    }

    /* JADX INFO: renamed from: y */
    private void m13798y() {
        this.f17035C.clear();
        m13678e();
        int iCapacity = this.f17139ae.capacity();
        C5109f c5109f = this.f17037E;
        if (c5109f == null) {
            this.f17037E = new C5109f(iCapacity);
        } else if (c5109f.f17099a.length != iCapacity) {
            c5109f.f17099a = new byte[iCapacity];
        }
        this.f17139ae.rewind();
        this.f17139ae.get(this.f17037E.f17099a, 0, this.f17033A);
    }

    /* JADX INFO: renamed from: z */
    private void m13799z() throws IOException {
        File file;
        MappedByteBuffer map = this.f17139ae;
        if (map == null || (file = this.f17133Y) == null) {
            return;
        }
        int length = (int) file.length();
        if (length <= 0) {
            m13671b("invalid file length");
            return;
        }
        if (this.f17139ae.capacity() != length) {
            long j = length;
            this.f17137ac.truncate(j);
            map = this.f17137ac.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            if (map == null) {
                return;
            }
            this.f17139ae = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
        }
        long j2 = length;
        if (this.f17138ad.size() != j2) {
            this.f17138ad.truncate(j2);
        }
        int iCapacity = map.capacity();
        int i = map.getInt(0);
        int i2 = (-1073741825) & i;
        boolean zM13635b = AbstractSharedPreferencesC5101a.m13635b(i);
        if (i2 < 0 || i2 > iCapacity) {
            throw new IllegalStateException("Invalid file, dataSize:" + i2 + ", capacity:" + iCapacity);
        }
        long j3 = map.getLong(4);
        int i3 = i2 + 12;
        long j4 = this.f17143ai;
        if (i3 < map.capacity() - 8) {
            j4 = map.getLong(i3);
        }
        if (i3 == this.f17033A && j3 == this.f17034B && j4 == this.f17143ai) {
            return;
        }
        this.f17033A = i3;
        this.f17034B = j3;
        this.f17143ai = j4;
        HashMap<String, C5105b.b> map2 = this.f17050R.isEmpty() ? null : new HashMap<>(this.f17035C);
        m13798y();
        if (j3 != this.f17037E.m13730b(12, i2) || !m13667a(zM13635b)) {
            m13770A();
        } else if (map2 != null) {
            m13773a(map2);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m13773a(HashMap<String, C5105b.b> map) {
        HashSet hashSet = new HashSet(this.f17035C.keySet());
        HashSet hashSet2 = new HashSet(map.keySet());
        HashSet<String> hashSet3 = new HashSet(hashSet);
        hashSet3.retainAll(hashSet2);
        hashSet.removeAll(hashSet3);
        hashSet2.removeAll(hashSet3);
        this.f17147am.addAll(hashSet);
        this.f17147am.addAll(hashSet2);
        for (String str : hashSet3) {
            C5105b.b bVar = map.get(str);
            C5105b.b bVar2 = this.f17035C.get(str);
            if (bVar != null && !bVar.mo13701a(bVar2)) {
                this.f17147am.add(str);
            }
        }
        if (this.f17147am.isEmpty()) {
            return;
        }
        m13791r();
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor clear() {
        mo13682g();
        m13770A();
        m13796w();
        return this;
    }

    /* JADX INFO: renamed from: A */
    private void m13770A() {
        m13672c();
        try {
            m13789p();
            this.f17139ae.putInt(0, m13651a(0));
            this.f17139ae.putLong(4, 0L);
            m13786m();
            if (C5115l.m13811a(this.f17134Z)) {
                m13782e(AbstractSharedPreferencesC5101a.f17029r);
                m13776b(0, 12);
                m13784k();
            }
        } catch (Exception e) {
            m13663a(e);
            this.f17144aj = true;
        }
        C5115l.m13817c(new File(this.f17053v + this.f17054w));
        m13679e((String) null);
    }

    /* JADX INFO: renamed from: e */
    private void m13782e(int i) throws IOException {
        if (this.f17136ab == null) {
            this.f17136ab = new RandomAccessFile(this.f17134Z, "rw");
        }
        if (this.f17138ad == null) {
            this.f17138ad = this.f17136ab.getChannel();
        }
        long j = i;
        if (this.f17138ad.size() != j) {
            this.f17136ab.setLength(j);
            this.f17138ad.truncate(j);
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: d */
    public final void mo13676d() {
        super.mo13676d();
        this.f17143ai = 0L;
    }

    /* JADX INFO: renamed from: d */
    private void m13781d(int i, int i2) {
        int i3 = this.f17142ah;
        int[] iArr = this.f17141ag;
        int length = iArr.length;
        if ((i3 << 1) >= length) {
            int[] iArr2 = new int[length << 1];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            this.f17141ag = iArr2;
        }
        int[] iArr3 = this.f17141ag;
        iArr3[i3] = i;
        iArr3[i3 + 1] = i2;
        this.f17142ah = i3 + 2;
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: i */
    public final void mo13685i() {
        this.f17034B ^= this.f17037E.m13730b(this.f17038F, this.f17039G);
        int i = this.f17039G;
        if (i != 0) {
            m13781d(this.f17038F, i);
            this.f17039G = 0;
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: d */
    public final void mo13677d(int i) {
        int length = this.f17037E.f17099a.length;
        int i2 = this.f17033A + i + 8;
        if (i2 >= length) {
            byte[] bArr = new byte[AbstractSharedPreferencesC5101a.m13612a(length, i2)];
            System.arraycopy(this.f17037E.f17099a, 0, bArr, 0, this.f17033A);
            this.f17037E.f17099a = bArr;
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13655a(byte b2, int i) {
        this.f17034B ^= AbstractSharedPreferencesC5101a.m13615a(1L, i);
        this.f17037E.f17099a[i] = b2;
        m13781d(i, 1);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13658a(int i, long j, int i2) {
        this.f17034B = AbstractSharedPreferencesC5101a.m13615a(j, i2) ^ this.f17034B;
        this.f17037E.m13724a(i2, i);
        m13781d(i2, 4);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13660a(long j, long j2, int i) {
        this.f17034B = AbstractSharedPreferencesC5101a.m13615a(j2, i) ^ this.f17034B;
        this.f17037E.m13725a(i, j);
        m13781d(i, 8);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13659a(int i, byte[] bArr) {
        super.mo13659a(i, bArr);
        m13781d(i, bArr.length);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: g */
    public final void mo13683g(String str) {
        this.f17040H.add(str);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13656a(byte b2, int i, int i2) {
        super.mo13656a(b2, i, i2);
        m13781d(i, 1);
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: h */
    public final void mo13684h() {
        if (this.f17048P >= m13680f() || this.f17049Q.size() >= 80) {
            m13673c(0);
        }
    }

    @Override // com.anythink.core.common.p186s.p187a.AbstractSharedPreferencesC5101a
    /* JADX INFO: renamed from: a */
    public final void mo13657a(int i, int i2, int i3) {
        for (int i4 = 0; i4 < this.f17142ah; i4 += 2) {
            int i5 = this.f17141ag[i4];
            if (i5 < i) {
                i = i5;
            }
        }
        int[] iArr = this.f17141ag;
        iArr[0] = i;
        iArr[1] = this.f17033A - i;
        this.f17142ah = 2;
    }

    /* JADX INFO: renamed from: B */
    private void m13771B() {
        int i = AbstractSharedPreferencesC5101a.f17029r;
        int iM13612a = AbstractSharedPreferencesC5101a.m13612a(i, this.f17033A + i);
        byte[] bArr = this.f17037E.f17099a;
        if (iM13612a >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[iM13612a];
        System.arraycopy(bArr, 0, bArr2, 0, this.f17033A);
        this.f17037E.f17099a = bArr2;
        try {
            long j = iM13612a;
            this.f17137ac.truncate(j);
            MappedByteBuffer map = this.f17137ac.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            this.f17139ae = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            this.f17136ab.setLength(j);
            this.f17138ad.truncate(j);
        } catch (Exception e) {
            m13663a(new Exception("map failed", e));
            this.f17144aj = true;
        }
        m13674c("truncate finish");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public synchronized void m13772C() {
        mo13682g();
        m13796w();
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.j$b */
    public class b extends FileObserver {
        public b(String str) {
            super(str, 2);
        }

        @Override // android.os.FileObserver
        public final void onEvent(int i, String str) {
            if (C5113j.this.f17148an.hasMessages(1)) {
                return;
            }
            C5113j.this.f17148an.sendEmptyMessageDelayed(1, 30L);
        }
    }

    /* JADX INFO: renamed from: com.anythink.core.common.s.a.j$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        private static final Map<String, C5113j> f17152a = new ConcurrentHashMap();

        /* JADX INFO: renamed from: b */
        private String f17153b;

        /* JADX INFO: renamed from: c */
        private String f17154c;

        /* JADX INFO: renamed from: d */
        private InterfaceC5103b[] f17155d;

        /* JADX INFO: renamed from: e */
        private InterfaceC5102a f17156e;

        /* JADX INFO: renamed from: f */
        private boolean f17157f = false;

        public a(Context context, String str) {
            if (context == null || TextUtils.isEmpty(str)) {
                return;
            }
            this.f17153b = C5208v.m14744b(context);
            this.f17154c = str;
        }

        private a(String str, String str2) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                return;
            }
            if (!str.endsWith("/")) {
                str = str + DXTemplateNamePathUtil.DIR;
            }
            this.f17153b = str;
            this.f17154c = str2;
        }

        /* JADX INFO: renamed from: a */
        private a m13801a(InterfaceC5103b[] interfaceC5103bArr) {
            this.f17155d = interfaceC5103bArr;
            return this;
        }

        /* JADX INFO: renamed from: a */
        private a m13800a(InterfaceC5102a interfaceC5102a) {
            this.f17156e = interfaceC5102a;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final a m13802a() {
            this.f17157f = false;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final C5113j m13803b() {
            C5113j c5113j;
            String str = this.f17153b + this.f17154c;
            Map<String, C5113j> map = f17152a;
            C5113j c5113j2 = map.get(str);
            if (c5113j2 != null) {
                return c5113j2;
            }
            synchronized (a.class) {
                try {
                    c5113j = map.get(str);
                    if (c5113j == null) {
                        c5113j = new C5113j(this.f17153b, this.f17154c, this.f17155d, this.f17156e, this.f17157f);
                        map.put(str, c5113j);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c5113j;
        }
    }

    public final String toString() {
        return "MPFastKV: path:" + this.f17053v + " name:" + this.f17054w;
    }
}
