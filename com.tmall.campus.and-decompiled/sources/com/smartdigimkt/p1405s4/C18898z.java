package com.smartdigimkt.p1405s4;

import android.content.SharedPreferences;
import android.os.Looper;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.smartdigimkt.p1357l.AbstractC18152a;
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
import java.util.Random;

/* JADX INFO: renamed from: com.smartdigimkt.s4.z */
/* JADX INFO: loaded from: classes6.dex */
public final class C18898z extends AbstractSharedPreferencesC18870b {

    /* JADX INFO: renamed from: P */
    public static final Random f68955P = new Random();

    /* JADX INFO: renamed from: A */
    public final File f68956A;

    /* JADX INFO: renamed from: B */
    public RandomAccessFile f68957B;

    /* JADX INFO: renamed from: C */
    public RandomAccessFile f68958C;

    /* JADX INFO: renamed from: D */
    public FileChannel f68959D;

    /* JADX INFO: renamed from: E */
    public FileChannel f68960E;

    /* JADX INFO: renamed from: F */
    public MappedByteBuffer f68961F;

    /* JADX INFO: renamed from: G */
    public FileLock f68962G;

    /* JADX INFO: renamed from: H */
    public int[] f68963H;

    /* JADX INFO: renamed from: I */
    public int f68964I;

    /* JADX INFO: renamed from: J */
    public long f68965J;

    /* JADX INFO: renamed from: K */
    public boolean f68966K;

    /* JADX INFO: renamed from: L */
    public final ExecutorC18892t f68967L;

    /* JADX INFO: renamed from: M */
    public volatile FileObserverC18897y f68968M;

    /* JADX INFO: renamed from: N */
    public final HashSet f68969N;

    /* JADX INFO: renamed from: O */
    public final HandlerC18895w f68970O;

    /* JADX INFO: renamed from: y */
    public final boolean f68971y;

    /* JADX INFO: renamed from: z */
    public final File f68972z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Can't wrap try/catch for region: R(14:12|(13:14|(1:16)|47|23|(0)|30|(1:32)|33|(1:35)|36|(1:38)|39|40)(1:21)|22|47|23|(0)|30|(0)|33|(0)|36|(0)|39|40) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b2, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b3, code lost:
    
        r0 = r10;
        r10 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00b6, code lost:
    
        m77632a(r10);
        r10 = r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c3 A[Catch: all -> 0x00a4, TryCatch #0 {all -> 0x00a4, blocks: (B:4:0x0045, B:5:0x007d, B:12:0x008e, B:14:0x0094, B:16:0x009c, B:23:0x00ae, B:30:0x00bf, B:32:0x00c3, B:33:0x00ce, B:35:0x00d2, B:36:0x00d6, B:38:0x00da, B:39:0x0111, B:27:0x00b6, B:21:0x00aa, B:29:0x00bc, B:8:0x0085), top: B:44:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d2 A[Catch: all -> 0x00a4, TryCatch #0 {all -> 0x00a4, blocks: (B:4:0x0045, B:5:0x007d, B:12:0x008e, B:14:0x0094, B:16:0x009c, B:23:0x00ae, B:30:0x00bf, B:32:0x00c3, B:33:0x00ce, B:35:0x00d2, B:36:0x00d6, B:38:0x00da, B:39:0x0111, B:27:0x00b6, B:21:0x00aa, B:29:0x00bc, B:8:0x0085), top: B:44:0x0045 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00da A[Catch: all -> 0x00a4, TryCatch #0 {all -> 0x00a4, blocks: (B:4:0x0045, B:5:0x007d, B:12:0x008e, B:14:0x0094, B:16:0x009c, B:23:0x00ae, B:30:0x00bf, B:32:0x00c3, B:33:0x00ce, B:35:0x00d2, B:36:0x00d6, B:38:0x00da, B:39:0x0111, B:27:0x00b6, B:21:0x00aa, B:29:0x00bc, B:8:0x0085), top: B:44:0x0045 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C18898z(String str, String str2, boolean z) {
        boolean z2;
        super(str, str2, null);
        File file = null;
        this.f68963H = new int[16];
        this.f68964I = 0;
        this.f68966K = false;
        this.f68967L = new ExecutorC18892t();
        this.f68969N = new HashSet();
        this.f68970O = new HandlerC18895w(this, Looper.getMainLooper());
        this.f68972z = new File(str, AbstractC18152a.m77238a(str2, ".kva"));
        this.f68956A = new File(str, AbstractC18152a.m77238a(str2, ".kvb"));
        this.f68971y = z;
        synchronized (this) {
            try {
                long jNanoTime = System.nanoTime();
                File file2 = new File(this.f68900a, this.f68901b + ".kvc");
                File file3 = new File(this.f68900a, this.f68901b + ".tmp");
                try {
                    if (file2.exists()) {
                        file = file2;
                    } else if (file3.exists()) {
                        file = file3;
                    }
                } catch (Exception e) {
                    e = e;
                    boolean z3 = false;
                }
                if (file != null) {
                    if (m77640a(file)) {
                        if (m77691a(this.f68907h)) {
                            m77654f("recover from c file");
                            z2 = true;
                        }
                        m77643b();
                        if (!z2) {
                        }
                        if (this.f68907h == null) {
                            this.f68907h = new C18889q(0, new byte[AbstractSharedPreferencesC18870b.f68898w]);
                        }
                        if (this.f68904e == 0) {
                            this.f68904e = 12;
                        }
                        if (this.f68903d != null) {
                            m77654f("loading finish, data len:" + this.f68904e + ", get keys:" + this.f68906g.size() + ", use time:" + ((System.nanoTime() - jNanoTime) / C11367C.MICROS_PER_SECOND) + " ms");
                        }
                        m77705q();
                    } else {
                        m77651e();
                    }
                    z2 = false;
                    m77643b();
                    if (!z2) {
                    }
                    if (this.f68907h == null) {
                    }
                    if (this.f68904e == 0) {
                    }
                    if (this.f68903d != null) {
                    }
                    m77705q();
                }
                m77699k();
                if (this.f68907h == null) {
                }
                if (this.f68904e == 0) {
                }
                if (this.f68903d != null) {
                }
                m77705q();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m77691a(C18889q c18889q) {
        int length = c18889q.f68941b.length;
        try {
            if (!AbstractC18873c0.m77667d(this.f68972z) || !AbstractC18873c0.m77667d(this.f68956A)) {
                throw new Exception("open file failed");
            }
            if (this.f68958C == null) {
                this.f68958C = new RandomAccessFile(this.f68956A, "rw");
            }
            if (this.f68960E == null) {
                this.f68960E = this.f68958C.getChannel();
            }
            FileLock fileLockLock = this.f68962G == null ? this.f68960E.lock() : null;
            try {
                m77695g();
                this.f68961F.put(c18889q.f68941b, 0, this.f68904e);
                m77698j();
                long j = length;
                if (this.f68958C.length() != j) {
                    this.f68958C.setLength(j);
                }
                this.f68960E.truncate(j);
                m77693c(0, this.f68904e);
                this.f68960E.force(false);
                if (fileLockLock != null) {
                    fileLockLock.release();
                }
                m77705q();
                return true;
            } catch (Throwable th) {
                if (fileLockLock != null) {
                    fileLockLock.release();
                }
                throw th;
            }
        } catch (Exception e) {
            m77632a(e);
            return false;
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        this.f68915p.execute(new RunnableC18893u(this));
    }

    /* JADX INFO: renamed from: b */
    public final void m77692b(int i, int i2) {
        int i3 = this.f68964I;
        int[] iArr = this.f68963H;
        int length = iArr.length;
        if ((i3 << 1) >= length) {
            int[] iArr2 = new int[length << 1];
            System.arraycopy(iArr, 0, iArr2, 0, length);
            this.f68963H = iArr2;
        }
        int[] iArr3 = this.f68963H;
        iArr3[i3] = i;
        iArr3[i3 + 1] = i2;
        this.f68964I = i3 + 2;
    }

    /* JADX INFO: renamed from: c */
    public final void m77693c(int i, int i2) throws IOException {
        MappedByteBuffer mappedByteBuffer = this.f68961F;
        mappedByteBuffer.position(i);
        mappedByteBuffer.limit(i2 + i);
        if (this.f68960E.size() != mappedByteBuffer.capacity()) {
            this.f68960E.truncate(mappedByteBuffer.capacity());
        }
        this.f68960E.position(i);
        while (mappedByteBuffer.hasRemaining()) {
            this.f68960E.write(mappedByteBuffer);
        }
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor clear() {
        mo77647c();
        m77697i();
        m77701m();
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        return m77706r();
    }

    /* JADX INFO: renamed from: d */
    public final void m77694d(int i) throws IOException {
        if (this.f68958C == null) {
            this.f68958C = new RandomAccessFile(this.f68956A, "rw");
        }
        if (this.f68960E == null) {
            this.f68960E = this.f68958C.getChannel();
        }
        long j = i;
        if (this.f68960E.size() != j) {
            this.f68958C.setLength(j);
            this.f68960E.truncate(j);
        }
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: e */
    public final void mo77652e(String str) {
        if (this.f68918s.isEmpty()) {
            return;
        }
        this.f68969N.add(str);
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: f */
    public final void mo77653f() {
        this.f68905f ^= this.f68907h.m77679a(this.f68908i, this.f68909j);
        int i = this.f68909j;
        if (i != 0) {
            m77692b(this.f68908i, i);
            this.f68909j = 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m77695g() {
        int length = this.f68907h.f68941b.length;
        try {
            if (this.f68957B == null) {
                if (!AbstractC18873c0.m77667d(this.f68972z)) {
                    return false;
                }
                this.f68957B = new RandomAccessFile(this.f68972z, "rw");
            }
            long j = length;
            if (this.f68957B.length() != j) {
                this.f68957B.setLength(j);
            }
            FileChannel fileChannel = this.f68959D;
            if (fileChannel == null) {
                this.f68959D = this.f68957B.getChannel();
            } else if (fileChannel.size() != j) {
                this.f68959D.truncate(j);
            }
            MappedByteBuffer mappedByteBuffer = this.f68961F;
            if (mappedByteBuffer != null && mappedByteBuffer.capacity() == length) {
                return true;
            }
            MappedByteBuffer map = this.f68959D.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            this.f68961F = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            return true;
        } catch (Exception e) {
            m77632a(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m77696h() throws IOException {
        File file;
        MappedByteBuffer map = this.f68961F;
        if (map == null || (file = this.f68972z) == null) {
            return;
        }
        int length = (int) file.length();
        if (length <= 0) {
            m77648c("invalid file length");
            return;
        }
        if (this.f68961F.capacity() != length) {
            long j = length;
            this.f68959D.truncate(j);
            map = this.f68959D.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            if (map == null) {
                return;
            }
            this.f68961F = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
        }
        long j2 = length;
        if (this.f68960E.size() != j2) {
            this.f68960E.truncate(j2);
        }
        int iCapacity = map.capacity();
        int i = map.getInt(0);
        int i2 = (-1073741825) & i;
        boolean zM77617c = AbstractSharedPreferencesC18870b.m77617c(i);
        if (i2 < 0 || i2 > iCapacity) {
            throw new IllegalStateException("Invalid file, dataSize:" + i2 + ", capacity:" + iCapacity);
        }
        long j3 = map.getLong(4);
        int i3 = i2 + 12;
        long j4 = this.f68965J;
        if (i3 < map.capacity() - 8) {
            j4 = map.getLong(i3);
        }
        if (i3 == this.f68904e && j3 == this.f68905f && j4 == this.f68965J) {
            return;
        }
        this.f68904e = i3;
        this.f68905f = j3;
        this.f68965J = j4;
        HashMap map2 = this.f68918s.isEmpty() ? null : new HashMap(this.f68906g);
        m77702n();
        if (j3 != this.f68907h.m77679a(12, i2) || !m77641a(zM77617c)) {
            m77697i();
            return;
        }
        if (map2 != null) {
            HashSet hashSet = new HashSet(this.f68906g.keySet());
            HashSet hashSet2 = new HashSet(map2.keySet());
            HashSet<String> hashSet3 = new HashSet(hashSet);
            hashSet3.retainAll(hashSet2);
            hashSet.removeAll(hashSet3);
            hashSet2.removeAll(hashSet3);
            this.f68969N.addAll(hashSet);
            this.f68969N.addAll(hashSet2);
            for (String str : hashSet3) {
                AbstractC18874d abstractC18874d = (AbstractC18874d) map2.get(str);
                AbstractC18874d abstractC18874d2 = (AbstractC18874d) this.f68906g.get(str);
                if (abstractC18874d != null && !abstractC18874d.mo77660a(abstractC18874d2)) {
                    this.f68969N.add(str);
                }
            }
            if (this.f68969N.isEmpty()) {
                return;
            }
            m77700l();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m77697i() {
        m77651e();
        try {
            m77695g();
            this.f68961F.putInt(0, 0);
            this.f68961F.putLong(4, 0L);
            m77698j();
            if (AbstractC18873c0.m77667d(this.f68956A)) {
                m77694d(AbstractSharedPreferencesC18870b.f68898w);
                m77693c(0, 12);
                m77705q();
            }
        } catch (Exception e) {
            m77632a(e);
            this.f68966K = true;
        }
        AbstractC18873c0.m77663a(new File(this.f68900a + this.f68901b));
        m77656h(null);
    }

    /* JADX INFO: renamed from: j */
    public final void m77698j() {
        MappedByteBuffer mappedByteBuffer = this.f68961F;
        if (mappedByteBuffer == null || this.f68904e + 8 >= mappedByteBuffer.capacity()) {
            return;
        }
        this.f68965J = this.f68961F.getLong(this.f68904e);
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00da A[Catch: all -> 0x009e, TRY_LEAVE, TryCatch #4 {all -> 0x009e, blocks: (B:19:0x0068, B:23:0x0078, B:28:0x008d, B:75:0x019b, B:31:0x00a1, B:35:0x00ad, B:37:0x00ba, B:38:0x00c8, B:40:0x00cc, B:43:0x00d3, B:46:0x00da, B:47:0x00e4, B:49:0x00ea, B:52:0x00fd, B:53:0x0102, B:55:0x010d, B:58:0x0127, B:60:0x0137, B:62:0x013f, B:64:0x0164, B:66:0x016a, B:67:0x0176, B:70:0x017f, B:73:0x018f, B:74:0x0193, B:57:0x0118, B:22:0x0074, B:79:0x01a3), top: B:96:0x0068, outer: #2, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0193 A[Catch: all -> 0x009e, TryCatch #4 {all -> 0x009e, blocks: (B:19:0x0068, B:23:0x0078, B:28:0x008d, B:75:0x019b, B:31:0x00a1, B:35:0x00ad, B:37:0x00ba, B:38:0x00c8, B:40:0x00cc, B:43:0x00d3, B:46:0x00da, B:47:0x00e4, B:49:0x00ea, B:52:0x00fd, B:53:0x0102, B:55:0x010d, B:58:0x0127, B:60:0x0137, B:62:0x013f, B:64:0x0164, B:66:0x016a, B:67:0x0176, B:70:0x017f, B:73:0x018f, B:74:0x0193, B:57:0x0118, B:22:0x0074, B:79:0x01a3), top: B:96:0x0068, outer: #2, inners: #0, #1 }] */
    /* JADX INFO: renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77699k() {
        int i;
        int i2 = 0;
        while (true) {
            try {
                if (!AbstractC18873c0.m77667d(this.f68972z) || !AbstractC18873c0.m77667d(this.f68956A)) {
                    if (i2 >= 3) {
                        break;
                    }
                    Thread.sleep(20L);
                    i2++;
                } else {
                    break;
                }
            } catch (Throwable th) {
                if (th instanceof Exception) {
                    m77632a(th);
                }
                m77651e();
                return;
            }
        }
        if (this.f68972z.exists() && this.f68956A.exists()) {
            this.f68957B = new RandomAccessFile(this.f68972z, "rw");
            this.f68958C = new RandomAccessFile(this.f68956A, "rw");
            long length = this.f68957B.length();
            long length2 = this.f68958C.length();
            this.f68959D = this.f68957B.getChannel();
            FileChannel channel = this.f68958C.getChannel();
            this.f68960E = channel;
            FileLock fileLockLock = channel.lock();
            try {
                try {
                    MappedByteBuffer map = this.f68959D.map(FileChannel.MapMode.READ_WRITE, 0L, length > 0 ? length : AbstractSharedPreferencesC18870b.f68898w);
                    this.f68961F = map;
                    map.order(ByteOrder.LITTLE_ENDIAN);
                    if (length == 0 && length2 == 0) {
                        this.f68904e = 12;
                        RandomAccessFile randomAccessFile = this.f68958C;
                        long j = AbstractSharedPreferencesC18870b.f68898w;
                        randomAccessFile.setLength(j);
                        this.f68960E.truncate(j);
                    } else if (!m77640a(this.f68956A)) {
                        this.f68964I = 0;
                        super.mo77650d();
                        this.f68965J = 0L;
                        C18889q c18889q = this.f68907h;
                        if (c18889q == null || c18889q.f68941b.length != this.f68961F.capacity()) {
                            this.f68907h = new C18889q(0, new byte[this.f68961F.capacity()]);
                        }
                        int i3 = this.f68961F.getInt();
                        int i4 = (-1073741825) & i3;
                        boolean zM77617c = AbstractSharedPreferencesC18870b.m77617c(i3);
                        if (i4 < 0 || i4 > length - 12) {
                            m77648c("both files error");
                            m77697i();
                        } else {
                            this.f68904e = i4 + 12;
                            long j2 = this.f68961F.getLong(4);
                            this.f68961F.rewind();
                            this.f68961F.get(this.f68907h.f68941b, 0, this.f68904e);
                            if (j2 == this.f68907h.m77679a(12, i4) && m77641a(zM77617c)) {
                                this.f68905f = j2;
                                m77645b(new Exception("B file error"));
                                try {
                                    if (AbstractC18873c0.m77667d(this.f68956A)) {
                                        m77694d(this.f68961F.capacity());
                                        m77693c(0, this.f68904e);
                                    }
                                } catch (Exception e) {
                                    m77632a(e);
                                }
                            }
                        }
                    } else if (length == length2 && this.f68907h.f68941b.length == this.f68961F.capacity()) {
                        byte[] bArr = this.f68907h.f68941b;
                        int i5 = this.f68904e;
                        byte[] bArr2 = new byte[i5];
                        this.f68961F.get(bArr2, 0, i5);
                        int i6 = 0;
                        while (true) {
                            i = this.f68904e;
                            if (i6 >= i || bArr2[i6] != bArr[i6]) {
                                break;
                            } else {
                                i6++;
                            }
                        }
                        if (i6 == i) {
                        }
                    } else {
                        m77645b(new Exception("A file error"));
                        try {
                            if (m77695g()) {
                                this.f68961F.position(0);
                                this.f68961F.put(this.f68907h.f68941b, 0, this.f68904e);
                            }
                        } catch (Exception e2) {
                            m77632a(e2);
                        }
                    }
                    m77698j();
                    fileLockLock.release();
                    return;
                } catch (IOException e3) {
                    m77632a(e3);
                    m77631a(this.f68972z, this.f68956A);
                    fileLockLock.release();
                    return;
                }
            } finally {
                fileLockLock.release();
            }
        }
        m77632a(new Exception("open file failed"));
    }

    /* JADX INFO: renamed from: l */
    public final synchronized void m77700l() {
        try {
            if (!this.f68969N.isEmpty()) {
                Iterator it = this.f68969N.iterator();
                while (it.hasNext()) {
                    m77656h((String) it.next());
                }
                this.f68969N.clear();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    public final synchronized void m77701m() {
        FileLock fileLock = this.f68962G;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Exception e) {
                m77632a(e);
            }
            this.f68962G = null;
            this.f68970O.removeMessages(2);
        }
    }

    /* JADX INFO: renamed from: n */
    public final void m77702n() {
        this.f68906g.clear();
        this.f68916q = 0;
        this.f68917r.clear();
        int iCapacity = this.f68961F.capacity();
        C18889q c18889q = this.f68907h;
        if (c18889q == null) {
            this.f68907h = new C18889q(0, new byte[iCapacity]);
        } else if (c18889q.f68941b.length != iCapacity) {
            c18889q.f68941b = new byte[iCapacity];
        }
        this.f68961F.rewind();
        this.f68961F.get(this.f68907h.f68941b, 0, this.f68904e);
    }

    /* JADX INFO: renamed from: o */
    public final void m77703o() {
        if (this.f68961F == null) {
            return;
        }
        m77702n();
        m77698j();
        C18889q c18889q = this.f68907h;
        c18889q.f68942c = 0;
        int iM77677a = c18889q.m77677a();
        int i = (-1073741825) & iM77677a;
        boolean zM77617c = AbstractSharedPreferencesC18870b.m77617c(iM77677a);
        C18889q c18889q2 = this.f68907h;
        long jM77678a = c18889q2.m77678a(c18889q2.f68942c);
        c18889q2.f68942c += 8;
        this.f68905f = jM77678a;
        this.f68904e = i + 12;
        if (jM77678a == this.f68907h.m77679a(12, i) && m77641a(zM77617c)) {
            return;
        }
        m77697i();
    }

    /* JADX INFO: renamed from: p */
    public final void m77704p() {
        int i = AbstractSharedPreferencesC18870b.f68898w;
        int iM77614a = AbstractSharedPreferencesC18870b.m77614a(i, this.f68904e + i);
        byte[] bArr = this.f68907h.f68941b;
        if (iM77614a >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[iM77614a];
        System.arraycopy(bArr, 0, bArr2, 0, this.f68904e);
        this.f68907h.f68941b = bArr2;
        try {
            long j = iM77614a;
            this.f68959D.truncate(j);
            MappedByteBuffer map = this.f68959D.map(FileChannel.MapMode.READ_WRITE, 0L, j);
            this.f68961F = map;
            map.order(ByteOrder.LITTLE_ENDIAN);
            this.f68958C.setLength(j);
            this.f68960E.truncate(j);
        } catch (Exception e) {
            m77632a(new Exception("map failed", e));
            this.f68966K = true;
        }
        m77654f("truncate finish");
    }

    /* JADX INFO: renamed from: q */
    public final void m77705q() {
        File file;
        if (this.f68971y && this.f68968M == null && (file = this.f68956A) != null && file.exists()) {
            this.f68968M = new FileObserverC18897y(this, this.f68956A.getPath());
            this.f68968M.startWatching();
        }
    }

    /* JADX INFO: renamed from: r */
    public final synchronized boolean m77706r() {
        boolean zM77691a;
        if (this.f68962G == null) {
            return false;
        }
        C18889q c18889q = this.f68907h;
        if (c18889q == null || (this.f68964I == 0 && !this.f68966K)) {
            m77701m();
            return false;
        }
        try {
            int i = this.f68904e - 12;
            c18889q.m77684b(0, i);
            this.f68907h.m77682a(4, this.f68905f);
            if (this.f68966K) {
                C18889q c18889q2 = this.f68907h;
                c18889q2.f68942c = 0;
                int iM77677a = c18889q2.m77677a() & (-1073741825);
                C18889q c18889q3 = this.f68907h;
                long jM77678a = c18889q3.m77678a(c18889q3.f68942c);
                c18889q3.f68942c += 8;
                this.f68905f = jM77678a;
                this.f68904e = iM77677a + 12;
                if (jM77678a == this.f68907h.m77679a(12, iM77677a)) {
                    zM77691a = m77691a(this.f68907h);
                } else {
                    m77697i();
                    zM77691a = true;
                }
                if (zM77691a) {
                    this.f68966K = false;
                }
                this.f68964I = 0;
                if (!this.f68910k.isEmpty()) {
                    this.f68910k.clear();
                }
                m77707s();
                m77701m();
                m77700l();
                return zM77691a;
            }
            if (!m77695g()) {
                if (this.f68961F != null) {
                    m77703o();
                } else {
                    this.f68966K = true;
                }
                return false;
            }
            m77694d(this.f68961F.capacity());
            this.f68961F.putInt(0, i);
            this.f68961F.putLong(4, this.f68905f);
            for (int i2 = 0; i2 < this.f68964I; i2 += 2) {
                int[] iArr = this.f68963H;
                int i3 = iArr[i2];
                int i4 = iArr[i2 + 1];
                byte[] bArr = this.f68907h.f68941b;
                this.f68961F.position(i3);
                this.f68961F.put(bArr, i3, i4);
            }
            if (this.f68904e + 8 < this.f68961F.capacity()) {
                long jNextLong = f68955P.nextLong() ^ System.nanoTime();
                this.f68965J = jNextLong;
                this.f68961F.putLong(this.f68904e, jNextLong);
            }
            m77693c(0, 12);
            for (int i5 = 0; i5 < this.f68964I; i5 += 2) {
                int[] iArr2 = this.f68963H;
                m77693c(iArr2[i5], iArr2[i5 + 1]);
            }
            if (!this.f68910k.isEmpty()) {
                Iterator it = this.f68910k.iterator();
                while (it.hasNext()) {
                    m77646b((String) it.next());
                }
            }
            if (this.f68907h.f68941b.length - this.f68904e > AbstractSharedPreferencesC18870b.f68899x) {
                m77704p();
            }
            this.f68964I = 0;
            if (!this.f68910k.isEmpty()) {
                this.f68910k.clear();
            }
            m77707s();
            m77701m();
            m77700l();
            return true;
        } catch (Throwable th) {
            try {
                if (th instanceof Exception) {
                    m77632a(th);
                }
                this.f68966K = true;
                this.f68964I = 0;
                if (!this.f68910k.isEmpty()) {
                    this.f68910k.clear();
                }
                m77707s();
                m77701m();
                m77700l();
                return false;
            } finally {
                this.f68964I = 0;
                if (!this.f68910k.isEmpty()) {
                    this.f68910k.clear();
                }
                m77707s();
                m77701m();
                m77700l();
            }
        }
    }

    @Override // android.content.SharedPreferences.Editor
    public final synchronized SharedPreferences.Editor remove(String str) {
        try {
            mo77647c();
            mo77652e(str);
            AbstractC18874d abstractC18874d = (AbstractC18874d) this.f68906g.get(str);
            if (abstractC18874d != null) {
                this.f68906g.remove(str);
                this.f68913n.m77672b(str);
                this.f68912m.m77672b(str);
                byte bMo77659a = abstractC18874d.mo77659a();
                String str2 = null;
                if (bMo77659a <= 5) {
                    int iM77676a = C18889q.m77676a(str);
                    int i = abstractC18874d.f68922a;
                    int i2 = i - (iM77676a + 2);
                    super.mo77623a(bMo77659a, i2, i + AbstractSharedPreferencesC18870b.f68897v[bMo77659a]);
                    m77692b(i2, 1);
                } else {
                    AbstractC18884l abstractC18884l = (AbstractC18884l) abstractC18874d;
                    int i3 = abstractC18884l.f68932c;
                    super.mo77623a(bMo77659a, i3, abstractC18884l.f68922a + abstractC18884l.f68933d);
                    m77692b(i3, 1);
                    if (abstractC18884l.f68934e) {
                        str2 = (String) abstractC18884l.f68931b;
                    }
                }
                if (str2 != null) {
                    this.f68910k.add(str2);
                }
                mo77621a();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    /* JADX INFO: renamed from: s */
    public final void m77707s() {
        while (!this.f68914o.f68939a.isEmpty()) {
            try {
                Thread.sleep(10L);
            } catch (Exception unused) {
            }
        }
    }

    public final String toString() {
        return "MPFastKV: path:" + this.f68900a + " name:" + this.f68901b;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: d */
    public final void mo77650d() {
        super.mo77650d();
        this.f68965J = 0L;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: c */
    public final void mo77647c() {
        if (this.f68962G != null) {
            return;
        }
        if (this.f68960E == null) {
            m77699k();
            m77705q();
        }
        FileChannel fileChannel = this.f68960E;
        if (fileChannel != null) {
            try {
                this.f68962G = fileChannel.lock();
                try {
                    m77696h();
                    this.f68970O.sendEmptyMessageDelayed(2, C3774b.f5560a);
                } catch (Throwable th) {
                    this.f68970O.sendEmptyMessageDelayed(2, C3774b.f5560a);
                    throw th;
                }
            } catch (Exception e) {
                m77632a(e);
            }
        }
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: i */
    public final void mo77657i(String str) {
        this.f68910k.add(str);
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: a */
    public final void mo77624a(int i) {
        int length = this.f68907h.f68941b.length;
        int i2 = this.f68904e + i + 8;
        if (i2 >= length) {
            byte[] bArr = new byte[AbstractSharedPreferencesC18870b.m77614a(length, i2)];
            System.arraycopy(this.f68907h.f68941b, 0, bArr, 0, this.f68904e);
            this.f68907h.f68941b = bArr;
        }
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: a */
    public final void mo77622a(byte b, int i) {
        this.f68905f ^= AbstractSharedPreferencesC18870b.m77615a(i, 1L);
        this.f68907h.f68941b[i] = b;
        m77692b(i, 1);
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: a */
    public final void mo77626a(int i, int i2, long j) {
        this.f68905f = AbstractSharedPreferencesC18870b.m77615a(i2, j) ^ this.f68905f;
        this.f68907h.m77684b(i2, i);
        m77692b(i2, 4);
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: a */
    public final void mo77627a(int i, long j, long j2) {
        this.f68905f = AbstractSharedPreferencesC18870b.m77615a(i, j2) ^ this.f68905f;
        this.f68907h.m77682a(i, j);
        m77692b(i, 8);
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: a */
    public final void mo77623a(byte b, int i, int i2) {
        super.mo77623a(b, i, i2);
        m77692b(i, 1);
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: a */
    public final void mo77621a() {
        if (this.f68916q >= (this.f68904e <= 16384 ? 8192 : 16384) || this.f68917r.size() >= 80) {
            m77644b(0);
        }
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: a */
    public final void mo77625a(int i, int i2, int i3) {
        for (int i4 = 0; i4 < this.f68964I; i4 += 2) {
            int i5 = this.f68963H[i4];
            if (i5 < i) {
                i = i5;
            }
        }
        int[] iArr = this.f68963H;
        iArr[0] = i;
        iArr[1] = this.f68904e - i;
        this.f68964I = 2;
    }

    @Override // com.smartdigimkt.p1405s4.AbstractSharedPreferencesC18870b
    /* JADX INFO: renamed from: a */
    public final void mo77629a(int i, byte[] bArr) {
        int length = bArr.length;
        this.f68905f ^= this.f68907h.m77679a(i, length);
        C18889q c18889q = this.f68907h;
        c18889q.f68942c = i;
        int length2 = bArr.length;
        if (length2 > 0) {
            System.arraycopy(bArr, 0, c18889q.f68941b, i, length2);
            c18889q.f68942c += length2;
        }
        this.f68905f ^= this.f68907h.m77679a(i, length);
        m77692b(i, bArr.length);
    }
}
