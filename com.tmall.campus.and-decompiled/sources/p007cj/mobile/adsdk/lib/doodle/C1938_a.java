package p007cj.mobile.adsdk.lib.doodle;

import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import p007cj.mobile._b0;
import p007cj.mobile._fq;
import p007cj.mobile._ov;

/* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._a */
/* JADX INFO: loaded from: classes.dex */
public final class C1938_a {

    /* JADX INFO: renamed from: _j */
    public static final byte[] f2495_j = {100, 105, 115, 107};

    /* JADX INFO: renamed from: _a */
    public final String f2496_a;

    /* JADX INFO: renamed from: _b */
    public final int f2497_b;

    /* JADX INFO: renamed from: _c */
    public final long f2498_c;

    /* JADX INFO: renamed from: _d */
    public long f2499_d = 0;

    /* JADX INFO: renamed from: _e */
    public int f2500_e = 1;

    /* JADX INFO: renamed from: _f */
    public FileChannel f2501_f;

    /* JADX INFO: renamed from: _g */
    public MappedByteBuffer f2502_g;

    /* JADX INFO: renamed from: _h */
    public HashMap f2503_h;

    /* JADX INFO: renamed from: _i */
    public int f2504_i;

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._a$_a */
    public static final class _a {

        /* JADX INFO: renamed from: _a */
        public final String f2505_a;

        /* JADX INFO: renamed from: _b */
        public final boolean f2506_b;

        public _a(String str, boolean z) {
            this.f2505_a = str;
            this.f2506_b = z;
        }
    }

    /* JADX INFO: renamed from: cj.mobile.adsdk.lib.doodle._a$_b */
    public static class _b implements Comparable<_b> {

        /* JADX INFO: renamed from: _a */
        public final _b0 f2507_a;

        /* JADX INFO: renamed from: _b */
        public int f2508_b;

        /* JADX INFO: renamed from: _c */
        public int f2509_c;

        /* JADX INFO: renamed from: _d */
        public int f2510_d;

        public _b(_b0 _b0Var, int i, int i2, int i3) {
            this.f2507_a = _b0Var;
            this.f2508_b = i;
            this.f2509_c = i2;
            this.f2510_d = i3;
        }

        @Override // java.lang.Comparable
        public final int compareTo(_b _bVar) {
            return Integer.compare(this.f2509_c, _bVar.f2509_c);
        }
    }

    public C1938_a(int i, long j, String str) {
        this.f2496_a = _ov.m1072_b() + str;
        this.f2497_b = i;
        this.f2498_c = j;
    }

    /* JADX INFO: renamed from: _a */
    public final void m1162_a(int i) {
        this.f2502_g.position(i);
        int iCapacity = this.f2502_g.capacity() - i;
        int i2 = iCapacity >>> 3;
        int i3 = iCapacity & 7;
        for (int i4 = 0; i4 < i2; i4++) {
            this.f2502_g.putLong(0L);
        }
        for (int i5 = 0; i5 < i3; i5++) {
            this.f2502_g.put((byte) 0);
        }
    }

    /* JADX INFO: renamed from: _a */
    public final synchronized void m1163_a(_b0 _b0Var) {
        if (m1167_a()) {
            _b _bVar = (_b) this.f2503_h.get(_b0Var);
            if (_bVar != null) {
                this.f2503_h.remove(_b0Var);
                try {
                    File file = new File(m1170_c(_b0Var));
                    if (!file.exists() || _ov.m1069_a(file)) {
                        this.f2502_g.putInt(_bVar.f2508_b, 0);
                    }
                } catch (Throwable th) {
                    _fq.m687_a("DiskCache", th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1164_a(_b0 _b0Var, int i, boolean z) {
        int i2 = z ? Integer.MIN_VALUE | i : i;
        int i3 = this.f2504_i;
        int iCapacity = this.f2502_g.capacity();
        int i4 = i3 + 24;
        if (i4 > iCapacity) {
            this.f2502_g = this.f2501_f.map(FileChannel.MapMode.READ_WRITE, 0L, (iCapacity < 16384 ? 4096 : 8192) + iCapacity);
            m1162_a(iCapacity);
        }
        this.f2502_g.position(i3);
        this.f2502_g.putLong(_b0Var.f329_a);
        this.f2502_g.putLong(_b0Var.f330_b);
        this.f2502_g.putInt(this.f2500_e);
        this.f2502_g.putInt(i2);
        this.f2504_i = i4;
        this.f2503_h.put(_b0Var, new _b(_b0Var, i3 + 16, this.f2500_e, i2));
        this.f2499_d += (long) i;
        this.f2500_e++;
    }

    /* JADX INFO: renamed from: _a */
    public final synchronized void m1165_a(_b0 _b0Var, File file, boolean z) {
        if (m1167_a()) {
            if (_b0Var.f329_a == 0 && _b0Var.f330_b == 0) {
                return;
            }
            try {
                _b _bVar = (_b) this.f2503_h.get(_b0Var);
                if (_bVar != null) {
                    int i = this.f2500_e;
                    _bVar.f2509_c = i;
                    this.f2502_g.putInt(_bVar.f2508_b, i);
                    this.f2500_e++;
                }
                if (_bVar == null && file.exists()) {
                    long length = file.length();
                    if (length > 0 && length < this.f2498_c && length <= 2147483647L) {
                        m1164_a(_b0Var, (int) length, z);
                        m1169_b();
                    }
                }
            } catch (Throwable th) {
                _fq.m687_a("DiskCache", th);
            }
        }
    }

    /* JADX INFO: renamed from: _a */
    public final void m1166_a(List<_b> list) {
        this.f2500_e = 1;
        this.f2502_g.position(8);
        for (_b _bVar : list) {
            this.f2502_g.putLong(_bVar.f2507_a.f329_a);
            this.f2502_g.putLong(_bVar.f2507_a.f330_b);
            _bVar.f2508_b = this.f2502_g.position();
            int i = this.f2500_e;
            this.f2500_e = i + 1;
            _bVar.f2509_c = i;
            this.f2502_g.putInt(i);
            this.f2502_g.putInt(_bVar.f2510_d);
        }
        int iPosition = this.f2502_g.position();
        this.f2504_i = iPosition;
        m1162_a(iPosition);
    }

    /* JADX INFO: renamed from: _a */
    public final boolean m1167_a() {
        if (this.f2498_c <= 0 || this.f2497_b <= 0) {
            return false;
        }
        if (this.f2503_h == null) {
            this.f2503_h = new HashMap();
            try {
                m1171_c();
            } catch (Throwable th) {
                _fq.m687_a("DiskCache", th);
            }
        }
        return this.f2502_g != null;
    }

    /* JADX INFO: renamed from: _b */
    public final void m1169_b() {
        if (this.f2499_d > this.f2498_c || this.f2503_h.size() > this.f2497_b) {
            ArrayList arrayList = new ArrayList(this.f2503_h.values());
            ArrayList arrayList2 = new ArrayList();
            Collections.sort(arrayList);
            long j = (this.f2498_c * 7) / 8;
            int i = (this.f2497_b * 7) / 8;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size && (this.f2499_d > j || this.f2503_h.size() > i)) {
                int i3 = i2 + 1;
                _b _bVar = (_b) arrayList.get(i2);
                if (_ov.m1069_a(new File(m1170_c(_bVar.f2507_a)))) {
                    this.f2503_h.remove(_bVar.f2507_a);
                    this.f2499_d -= (long) (_bVar.f2510_d & Integer.MAX_VALUE);
                } else {
                    arrayList2.add(_bVar);
                }
                i2 = i3;
            }
            boolean zIsEmpty = arrayList2.isEmpty();
            List<_b> listSubList = arrayList.subList(i2, size);
            if (zIsEmpty) {
                m1166_a(listSubList);
            } else {
                arrayList2.addAll(listSubList);
                m1166_a(arrayList2);
            }
        }
    }

    /* JADX INFO: renamed from: _c */
    public final String m1170_c(_b0 _b0Var) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2496_a);
        char[] cArr = new char[32];
        long j = _b0Var.f329_a;
        for (int i = 7; i >= 0; i--) {
            int i2 = i << 1;
            int i3 = (int) (255 & j);
            char[] cArr2 = _b0.f328_c;
            cArr[i2] = cArr2[(i3 >> 4) & 15];
            cArr[i2 + 1] = cArr2[i3 & 15];
            j >>>= 8;
        }
        long j2 = _b0Var.f330_b;
        for (int i4 = 7; i4 >= 0; i4--) {
            int i5 = i4 << 1;
            int i6 = (int) (j2 & 255);
            char[] cArr3 = _b0.f328_c;
            cArr[i5 + 16] = cArr3[(i6 >> 4) & 15];
            cArr[i5 + 17] = cArr3[i6 & 15];
            j2 >>>= 8;
        }
        sb.append(new String(cArr));
        return sb.toString();
    }

    /* JADX INFO: renamed from: _b */
    public final synchronized _a m1168_b(_b0 _b0Var) {
        try {
            _a _aVar = null;
            if (!m1167_a()) {
                return null;
            }
            _b _bVar = (_b) this.f2503_h.get(_b0Var);
            boolean z = true;
            if (_bVar != null) {
                int i = this.f2500_e;
                _bVar.f2509_c = i;
                this.f2502_g.putInt(_bVar.f2508_b, i);
                this.f2500_e++;
            }
            if (_bVar != null) {
                String strM1170_c = m1170_c(_b0Var);
                if ((_bVar.f2510_d & Integer.MIN_VALUE) == 0) {
                    z = false;
                }
                _aVar = new _a(strM1170_c, z);
            }
            return _aVar;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01fb, code lost:
    
        if (r12 > 57) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01fd, code lost:
    
        r12 = r12 - 48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0204, code lost:
    
        if (r12 < 97) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0208, code lost:
    
        if (r12 > 102) goto L157;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x020a, code lost:
    
        r12 = r12 - 87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x020c, code lost:
    
        r3 = (r3 << 8) | ((long) (r6 | r12));
        r11 = r11 + 1;
        r13 = r13;
        r6 = r23;
        r10 = 48;
        r12 = 8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0224, code lost:
    
        throw new java.lang.NumberFormatException("invalid hex number");
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x022a, code lost:
    
        throw new java.lang.NumberFormatException("invalid hex number");
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x022b, code lost:
    
        r23 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0231, code lost:
    
        r13 = new p007cj.mobile._b0(r1, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01c3, code lost:
    
        throw new java.lang.NumberFormatException("invalid hex number");
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01c9, code lost:
    
        throw new java.lang.NumberFormatException("invalid hex number");
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ca, code lost:
    
        r14 = r3;
        r21 = r4;
        r12 = r11;
        r3 = 0;
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01d1, code lost:
    
        if (r11 >= r12) goto L167;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01d3, code lost:
    
        r12 = r11 << 1;
        r23 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01d9, code lost:
    
        r6 = r9[r12 + 16];
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01db, code lost:
    
        if (r6 < r10) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01df, code lost:
    
        if (r6 > 57) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01e1, code lost:
    
        r6 = r6 - 48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e7, code lost:
    
        if (r6 < 97) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01eb, code lost:
    
        if (r6 > 102) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01ed, code lost:
    
        r6 = r6 - 87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f0, code lost:
    
        r6 = r6 << 4;
        r12 = r9[r12 + 17];
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01f7, code lost:
    
        if (r12 < 48) goto L102;
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x026f  */
    /* JADX INFO: renamed from: _c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m1171_c() throws IOException {
        _b _bVar;
        String str;
        String[] strArr;
        int i;
        _b0 _b0Var;
        int i2;
        int i3;
        long j;
        File file;
        StringBuilder sb = new StringBuilder();
        sb.append(this.f2496_a);
        String str2 = "journal";
        sb.append("journal");
        File file2 = new File(sb.toString());
        if (!file2.isFile()) {
            File parentFile = file2.getParentFile();
            if (parentFile == null) {
                return;
            }
            if ((!parentFile.isDirectory() && !parentFile.mkdirs()) || !file2.createNewFile()) {
                return;
            }
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
        this.f2501_f = randomAccessFile.getChannel();
        long length = randomAccessFile.length();
        long j2 = 0;
        int i4 = 8;
        int i5 = 0;
        if (length == 0 || (4095 & length) != 0) {
            MappedByteBuffer map = this.f2501_f.map(FileChannel.MapMode.READ_WRITE, 0L, 4096L);
            this.f2502_g = map;
            map.position(0);
            this.f2502_g.put(f2495_j);
            this.f2502_g.putInt(1);
            m1162_a(8);
        } else {
            MappedByteBuffer map2 = this.f2501_f.map(FileChannel.MapMode.READ_WRITE, 0L, length);
            this.f2502_g = map2;
            byte[] bArr = new byte[4];
            map2.get(bArr);
            byte[] bArr2 = f2495_j;
            if (!Arrays.equals(bArr, bArr2)) {
                this.f2502_g.position(0);
                this.f2502_g.put(bArr2);
                this.f2502_g.putInt(1);
                m1162_a(8);
            }
        }
        this.f2502_g.position(8);
        this.f2504_i = 8;
        int i6 = 0;
        int i7 = 0;
        while (this.f2504_i + 24 <= this.f2502_g.capacity()) {
            long j3 = this.f2502_g.getLong();
            long j4 = this.f2502_g.getLong();
            if (j3 == 0 && j4 == 0) {
                break;
            }
            _b0 _b0Var2 = new _b0(j3, j4);
            int iPosition = this.f2502_g.position();
            int i8 = this.f2502_g.getInt();
            if (i8 > 0) {
                if (i8 > i7) {
                    i7 = i8;
                }
                _b _bVar2 = new _b(_b0Var2, iPosition, i8, this.f2502_g.getInt());
                this.f2503_h.put(_b0Var2, _bVar2);
                this.f2499_d += (long) (_bVar2.f2510_d & Integer.MAX_VALUE);
            } else {
                MappedByteBuffer mappedByteBuffer = this.f2502_g;
                mappedByteBuffer.position(mappedByteBuffer.position() + 4);
                i6++;
            }
            this.f2504_i = this.f2502_g.position();
        }
        this.f2500_e = i7 + 1;
        if (i6 * 24 > 4096) {
            ArrayList arrayList = new ArrayList(this.f2503_h.values());
            Collections.sort(arrayList);
            m1166_a(arrayList);
        }
        String[] list = new File(this.f2496_a).list();
        if (list == null || list.length == 0) {
            return;
        }
        HashSet hashSet = new HashSet(((list.length * 4) / 3) + 1);
        int length2 = list.length;
        int i9 = 0;
        loop1: while (i9 < length2) {
            String str3 = list[i9];
            if (str2.equals(str3)) {
                j = j2;
                str = str2;
                strArr = list;
                i = length2;
            } else {
                byte[] bytes = str3.getBytes();
                if (bytes.length != 32) {
                    str = str2;
                    strArr = list;
                    i = length2;
                    _b0Var = null;
                    if (_b0Var == null) {
                        hashSet.add(_b0Var);
                        if (this.f2503_h.containsKey(_b0Var)) {
                            j = 0;
                        } else {
                            file = new File(this.f2496_a, str3);
                            long length3 = file.length();
                            j = 0;
                            if (length3 > 0) {
                                if (length3 < this.f2498_c && length3 < 2147483647L) {
                                    m1164_a(_b0Var, (int) length3, false);
                                    m1169_b();
                                }
                            }
                        }
                    } else {
                        j = 0;
                        file = new File(this.f2496_a, str3);
                    }
                    _ov.m1069_a(file);
                } else {
                    try {
                        int i10 = i5;
                        while (true) {
                            byte b = 48;
                            if (i10 >= i4) {
                                break;
                            }
                            int i11 = i10 << 1;
                            byte b2 = bytes[i11];
                            if (b2 >= 48 && b2 <= 57) {
                                i2 = b2 - 48;
                            } else if (b2 < 97 || b2 > 102) {
                                break loop1;
                            } else {
                                i2 = b2 - 87;
                            }
                            int i12 = i2 << 4;
                            byte b3 = bytes[i11 + 1];
                            if (b3 >= 48 && b3 <= 57) {
                                i3 = b3 - 48;
                            } else if (b3 < 97 || b3 > 102) {
                                break loop1;
                            } else {
                                i3 = b3 - 87;
                            }
                            j2 = (j2 << 8) | ((long) (i12 | i3));
                            i10++;
                            i4 = 8;
                        }
                    } catch (Exception unused) {
                        str = str2;
                        strArr = list;
                        i = length2;
                    }
                    if (_b0Var == null) {
                    }
                    _ov.m1069_a(file);
                }
            }
            i9++;
            j2 = j;
            str2 = str;
            list = strArr;
            length2 = i;
            i4 = 8;
            i5 = 0;
        }
        HashSet<_b0> hashSet2 = new HashSet(this.f2503_h.keySet());
        hashSet2.removeAll(hashSet);
        if (hashSet2.isEmpty()) {
            return;
        }
        for (_b0 _b0Var3 : hashSet2) {
            if (!new File(m1170_c(_b0Var3)).exists() && (_bVar = (_b) this.f2503_h.get(_b0Var3)) != null) {
                this.f2503_h.remove(_b0Var3);
                this.f2502_g.putInt(_bVar.f2508_b, 0);
            }
        }
    }
}
