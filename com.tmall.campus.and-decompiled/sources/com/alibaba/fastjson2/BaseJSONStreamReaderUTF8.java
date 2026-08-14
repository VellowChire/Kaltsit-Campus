package com.alibaba.fastjson2;

import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.time.DateTimeException;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.JDKUtils;
import com.anythink.core.common.p186s.p187a.InterfaceC5106c;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes2.dex */
public abstract class BaseJSONStreamReaderUTF8 extends JSONReader {
    public final JSONFactory.CacheItem cacheItem;
    public char[] charBuf;
    public int end;
    public int length;
    public boolean nameAscii;
    public int nameBegin;
    public int nameEnd;
    public int nameLength;
    public int presetSize;
    public boolean readDone;
    public int readOffset;
    public int referenceBegin;
    public byte[] streamBytes;

    public abstract void readStreamBytes();

    public BaseJSONStreamReaderUTF8(JSONReader.Context context, boolean z) {
        super(context, z);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        JSONFactory.CacheItem cacheItem = JSONFactory.CACHE_ITEMS[iIdentityHashCode & (r0.length - 1)];
        this.cacheItem = cacheItem;
        byte[] andSet = JSONFactory.BYTES_UPDATER.getAndSet(cacheItem, null);
        this.streamBytes = andSet;
        if (andSet == null) {
            this.streamBytes = new byte[context.bufferSize];
        }
    }

    public void initStatus() {
        next();
        if (this.f4403ch == '/') {
            skipComment();
        }
    }

    public final byte getByte(int i) {
        int i2;
        if (!this.readDone && ((i2 = this.readOffset) == 0 || i >= i2 - 1)) {
            readStreamBytes();
        }
        return this.streamBytes[i];
    }

    public final byte[] getBytes(int i, int i2) {
        int i3;
        if (!this.readDone && ((i3 = this.readOffset) == 0 || i + i2 >= i3 - 1)) {
            readStreamBytes();
        }
        return this.streamBytes;
    }

    public final boolean hasMore(int i) {
        return !this.readDone || i < this.length;
    }

    public final boolean end(int i) {
        return this.readDone && i >= this.end;
    }

    public final boolean isEnd(int i) {
        return this.readDone && i == this.end;
    }

    public final boolean moreEnd(int i) {
        return this.readDone && i > this.end;
    }

    public final void char_utf8(int i, int i2) {
        int i3;
        int iChar2_utf8;
        int i4 = i & 255;
        switch (i4 >> 4) {
            case 12:
            case 13:
                int i5 = i2 + 1;
                int iChar2_utf82 = char2_utf8(i4, getByte(i2), i5);
                i3 = i5;
                iChar2_utf8 = iChar2_utf82;
                break;
            case 14:
                iChar2_utf8 = char2_utf8(i4, getByte(i2), getByte(i2 + 1), i2);
                i3 = i2 + 2;
                break;
            default:
                if ((i >> 3) == -2) {
                    iChar2_utf8 = (((i << 18) ^ (getByte(i2) << 12)) ^ (getByte(i2 + 1) << 6)) ^ (3678080 ^ getByte(i2 + 2));
                    i3 = i2 + 3;
                } else {
                    throw new JSONException("malformed input around byte " + i2);
                }
                break;
        }
        this.f4403ch = (char) iChar2_utf8;
        this.offset = i3;
    }

    public static int char2_utf8(int i, int i2, int i3) {
        if ((i2 & 192) == 128) {
            return ((i & 31) << 6) | (i2 & 63);
        }
        throw new JSONException("malformed input around byte " + i3);
    }

    public static int char2_utf8(int i, int i2, int i3, int i4) {
        if ((i2 & 192) == 128 && (i3 & 192) == 128) {
            return ((i & 15) << 12) | ((i2 & 63) << 6) | (i3 & 63);
        }
        throw new JSONException("malformed input around byte " + i4);
    }

    public static void char2_utf8(byte[] bArr, int i, int i2, char[] cArr, int i3) {
        if ((i2 >> 3) != -2) {
            throw new JSONException("malformed input around byte " + i);
        }
        int i4 = bArr[i + 1];
        int i5 = bArr[i + 2];
        int i6 = bArr[i + 3];
        int i7 = (((i2 << 18) ^ (i4 << 12)) ^ (i5 << 6)) ^ (3678080 ^ i6);
        if ((i4 & 192) != 128 || (i5 & 192) != 128 || (i6 & 192) != 128 || i7 < 65536 || i7 >= 1114112) {
            throw new JSONException("malformed input around byte " + i);
        }
        cArr[i3] = (char) ((i7 >>> 10) + 55232);
        cArr[i3 + 1] = (char) ((i7 & 1023) + 56320);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0066 A[LOOP:1: B:19:0x003f->B:35:0x0066, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0037 A[EDGE_INSN: B:43:0x0037->B:17:0x0037 BREAK  A[LOOP:1: B:19:0x003f->B:35:0x0066], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0063 -> B:17:0x0037). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean nextIfMatch(char c) {
        int i;
        byte b;
        int i2 = this.offset;
        char c2 = this.f4403ch;
        while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
            if (isEnd(i2)) {
                c2 = 26;
            } else {
                c2 = getByte(i2);
                i2++;
            }
        }
        if (c2 != c) {
            return false;
        }
        if (isEnd(i2)) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (!isEnd(i)) {
                    break;
                }
                b = getByte(i);
                i++;
            }
            if (b >= 0) {
                char_utf8(b, i);
                return true;
            }
            this.offset = i;
            this.f4403ch = (char) b;
            if (b == 47) {
                skipComment();
            }
            return true;
        }
        i = i2 + 1;
        b = getByte(i2);
        while (true) {
            if (b == 0) {
            }
            if (!isEnd(i)) {
            }
            b = getByte(i);
            i++;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068 A[LOOP:1: B:20:0x0041->B:36:0x0068, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0039 A[EDGE_INSN: B:44:0x0039->B:18:0x0039 BREAK  A[LOOP:1: B:20:0x0041->B:36:0x0068], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0065 -> B:18:0x0039). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean nextIfComma() {
        int i;
        byte b;
        int i2 = this.offset;
        byte b2 = this.f4403ch;
        while (b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
            if (isEnd(i2)) {
                b2 = 26;
            } else {
                b2 = getByte(i2);
                i2++;
            }
        }
        if (b2 != 44) {
            return false;
        }
        if (isEnd(i2)) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (!isEnd(i)) {
                    break;
                }
                int i3 = i + 1;
                byte b3 = getByte(i);
                i = i3;
                b = b3;
            }
            if (b >= 0) {
                char_utf8(b, i);
                return true;
            }
            this.offset = i;
            this.f4403ch = (char) b;
            if (b == 47) {
                skipComment();
            }
            return true;
        }
        i = i2 + 1;
        b = getByte(i2);
        while (true) {
            if (b == 0) {
            }
            if (!isEnd(i)) {
            }
            int i32 = i + 1;
            byte b32 = getByte(i);
            i = i32;
            b = b32;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c A[LOOP:0: B:11:0x001b->B:28:0x004c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0013 A[EDGE_INSN: B:29:0x0013->B:9:0x0013 BREAK  A[LOOP:0: B:11:0x001b->B:28:0x004c], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0049 -> B:9:0x0013). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean nextIfArrayStart() {
        int i;
        byte b;
        if (this.f4403ch != '[') {
            return false;
        }
        int i2 = this.offset;
        if (isEnd(i2)) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (!isEnd(i)) {
                    break;
                }
                int i3 = i + 1;
                byte b2 = getByte(i);
                i = i3;
                b = b2;
            }
            if (b >= 0) {
                char_utf8(b, i);
                return true;
            }
            this.f4403ch = (char) b;
            this.offset = i;
            if (b == 47) {
                skipComment();
            }
            return true;
        }
        i = i2 + 1;
        b = getByte(i2);
        while (true) {
            if (b == 0) {
            }
            if (!isEnd(i)) {
            }
            int i32 = i + 1;
            byte b22 = getByte(i);
            i = i32;
            b = b22;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f A[LOOP:0: B:11:0x001b->B:42:0x007f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0013 A[EDGE_INSN: B:43:0x0013->B:9:0x0013 BREAK  A[LOOP:0: B:11:0x001b->B:42:0x007f], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x007c -> B:9:0x0013). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean nextIfArrayEnd() {
        int i;
        byte b;
        int i2;
        byte b2;
        char c = this.f4403ch;
        int i3 = this.offset;
        if (c != ']') {
            return false;
        }
        if (isEnd(i3)) {
            i = i3;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (!isEnd(i)) {
                    break;
                }
                b = getByte(i);
                i++;
            }
            if (b == 44) {
                this.comma = true;
                if (isEnd(i)) {
                    i2 = i;
                    b2 = 26;
                } else {
                    i2 = i + 1;
                    b2 = getByte(i);
                }
                loop1: while (true) {
                    int i4 = i2;
                    b = b2;
                    i = i4;
                    while (true) {
                        if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                            break loop1;
                        }
                        if (isEnd(i)) {
                            b = 26;
                        }
                    }
                    i2 = i + 1;
                    b2 = getByte(i);
                }
            }
            if (b >= 0) {
                char_utf8(b, i);
                return true;
            }
            this.f4403ch = (char) b;
            this.offset = i;
            if (b == 47) {
                skipComment();
            }
            return true;
        }
        i = i3 + 1;
        b = getByte(i3);
        while (true) {
            if (b == 0) {
            }
            if (!isEnd(i)) {
            }
            b = getByte(i);
            i++;
        }
        if (b == 44) {
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x004a -> B:13:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:16:0x0035
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final boolean nextIfSet() {
        /*
            r9 = this;
            int r0 = r9.offset
            char r1 = r9.f4403ch
            r2 = 83
            if (r1 != r2) goto L5e
            int r1 = r0 + 1
            boolean r2 = r9.end(r1)
            if (r2 != 0) goto L5e
            byte r2 = r9.getByte(r0)
            r3 = 101(0x65, float:1.42E-43)
            if (r2 != r3) goto L5e
            byte r1 = r9.getByte(r1)
            r2 = 116(0x74, float:1.63E-43)
            if (r1 != r2) goto L5e
            int r1 = r0 + 2
            boolean r2 = r9.isEnd(r1)
            r3 = 26
            if (r2 == 0) goto L2d
            r0 = r1
        L2b:
            r1 = r3
            goto L33
        L2d:
            int r0 = r0 + 3
            byte r1 = r9.getByte(r1)
        L33:
            r2 = 32
            if (r1 > r2) goto L57
            r4 = 1
            long r4 = r4 << r1
            r6 = 4294981376(0x100003700, double:2.1220027474E-314)
            long r4 = r4 & r6
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L57
            boolean r1 = r9.isEnd(r0)
            if (r1 == 0) goto L4d
            goto L2b
        L4d:
            int r1 = r0 + 1
            byte r0 = r9.getByte(r0)
            r8 = r1
            r1 = r0
            r0 = r8
            goto L33
        L57:
            r9.offset = r0
            char r0 = (char) r1
            r9.f4403ch = r0
            r0 = 1
            return r0
        L5e:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.nextIfSet():boolean");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0078 -> B:23:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:26:0x0063
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final boolean nextIfInfinity() {
        /*
            r9 = this;
            int r0 = r9.offset
            char r1 = r9.f4403ch
            r2 = 73
            if (r1 != r2) goto L8c
            int r1 = r0 + 6
            boolean r2 = r9.end(r1)
            if (r2 != 0) goto L8c
            byte r2 = r9.getByte(r0)
            r3 = 110(0x6e, float:1.54E-43)
            if (r2 != r3) goto L8c
            int r2 = r0 + 1
            byte r2 = r9.getByte(r2)
            r4 = 102(0x66, float:1.43E-43)
            if (r2 != r4) goto L8c
            int r2 = r0 + 2
            byte r2 = r9.getByte(r2)
            r4 = 105(0x69, float:1.47E-43)
            if (r2 != r4) goto L8c
            int r2 = r0 + 3
            byte r2 = r9.getByte(r2)
            if (r2 != r3) goto L8c
            int r2 = r0 + 4
            byte r2 = r9.getByte(r2)
            if (r2 != r4) goto L8c
            int r2 = r0 + 5
            byte r2 = r9.getByte(r2)
            r3 = 116(0x74, float:1.63E-43)
            if (r2 != r3) goto L8c
            byte r1 = r9.getByte(r1)
            r2 = 121(0x79, float:1.7E-43)
            if (r1 != r2) goto L8c
            int r1 = r0 + 7
            boolean r2 = r9.isEnd(r1)
            r3 = 26
            if (r2 == 0) goto L5b
            r0 = r1
        L59:
            r1 = r3
            goto L61
        L5b:
            int r0 = r0 + 8
            byte r1 = r9.getByte(r1)
        L61:
            r2 = 32
            if (r1 > r2) goto L85
            r4 = 1
            long r4 = r4 << r1
            r6 = 4294981376(0x100003700, double:2.1220027474E-314)
            long r4 = r4 & r6
            r6 = 0
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 == 0) goto L85
            boolean r1 = r9.isEnd(r0)
            if (r1 == 0) goto L7b
            goto L59
        L7b:
            int r1 = r0 + 1
            byte r0 = r9.getByte(r0)
            r8 = r1
            r1 = r0
            r0 = r8
            goto L61
        L85:
            r9.offset = r0
            char r0 = (char) r1
            r9.f4403ch = r0
            r0 = 1
            return r0
        L8c:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.nextIfInfinity():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c A[LOOP:0: B:11:0x001b->B:28:0x004c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0013 A[EDGE_INSN: B:29:0x0013->B:9:0x0013 BREAK  A[LOOP:0: B:11:0x001b->B:28:0x004c], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0049 -> B:9:0x0013). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean nextIfObjectStart() {
        int i;
        byte b;
        if (this.f4403ch != '{') {
            return false;
        }
        int i2 = this.offset;
        if (isEnd(i2)) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (!isEnd(i)) {
                    break;
                }
                int i3 = i + 1;
                byte b2 = getByte(i);
                i = i3;
                b = b2;
            }
            if (b >= 0) {
                char_utf8(b, i);
                return true;
            }
            this.f4403ch = (char) b;
            this.offset = i;
            if (b == 47) {
                skipComment();
            }
            return true;
        }
        i = i2 + 1;
        b = getByte(i2);
        while (true) {
            if (b == 0) {
            }
            if (!isEnd(i)) {
            }
            int i32 = i + 1;
            byte b22 = getByte(i);
            i = i32;
            b = b22;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007f A[LOOP:0: B:11:0x001b->B:42:0x007f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0013 A[EDGE_INSN: B:43:0x0013->B:9:0x0013 BREAK  A[LOOP:0: B:11:0x001b->B:42:0x007f], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x007c -> B:9:0x0013). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean nextIfObjectEnd() {
        int i;
        byte b;
        int i2;
        byte b2;
        char c = this.f4403ch;
        int i3 = this.offset;
        if (c != '}') {
            return false;
        }
        if (isEnd(i3)) {
            i = i3;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (!isEnd(i)) {
                    break;
                }
                b = getByte(i);
                i++;
            }
            if (b == 44) {
                this.comma = true;
                if (isEnd(i)) {
                    i2 = i;
                    b2 = 26;
                } else {
                    i2 = i + 1;
                    b2 = getByte(i);
                }
                loop1: while (true) {
                    int i4 = i2;
                    b = b2;
                    i = i4;
                    while (true) {
                        if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                            break loop1;
                        }
                        if (isEnd(i)) {
                            b = 26;
                        }
                    }
                    i2 = i + 1;
                    b2 = getByte(i);
                }
            }
            if (b >= 0) {
                char_utf8(b, i);
                return true;
            }
            this.f4403ch = (char) b;
            this.offset = i;
            if (b == 47) {
                skipComment();
            }
            return true;
        }
        i = i3 + 1;
        b = getByte(i3);
        while (true) {
            if (b == 0) {
            }
            if (!isEnd(i)) {
            }
            b = getByte(i);
            i++;
        }
        if (b == 44) {
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043 A[LOOP:0: B:7:0x0013->B:23:0x0043, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x000b A[EDGE_INSN: B:24:0x000b->B:5:0x000b BREAK  A[LOOP:0: B:7:0x0013->B:23:0x0043], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0040 -> B:5:0x000b). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void next() {
        int i;
        byte b;
        int i2 = this.offset;
        if (end(i2)) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (!isEnd(i)) {
                    break;
                }
                int i3 = i + 1;
                byte b2 = getByte(i);
                i = i3;
                b = b2;
            }
            if (b >= 0) {
                char_utf8(b, i);
                return;
            }
            this.offset = i;
            this.f4403ch = (char) b;
            if (b == 47) {
                skipComment();
                return;
            }
            return;
        }
        i = i2 + 1;
        b = getByte(i2);
        while (true) {
            if (b == 0) {
            }
            if (!isEnd(i)) {
            }
            int i32 = i + 1;
            byte b22 = getByte(i);
            i = i32;
            b = b22;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0189, code lost:
    
        r25.nameLength = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x018b, code lost:
    
        if (r6 != 26) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x018d, code lost:
    
        r3 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x018f, code lost:
    
        r3 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0191, code lost:
    
        r25.nameEnd = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0195, code lost:
    
        if (r6 > 32) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x019f, code lost:
    
        if (((1 << r6) & 4294981376L) == 0) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01a5, code lost:
    
        if (isEnd(r2) == false) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a7, code lost:
    
        r3 = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01a9, code lost:
    
        r3 = (char) getByte(r2);
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01b5, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01b8, code lost:
    
        r3 = r6;
     */
    /* JADX WARN: Removed duplicated region for block: B:177:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b7 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c0  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readFieldNameHashCodeUnquote() {
        long j;
        int i;
        char c;
        long j2;
        int i2;
        byte b;
        int i3;
        long j3;
        long j4;
        this.nameEscape = false;
        int i4 = this.offset;
        int iChar2_utf8 = this.f4403ch;
        this.nameBegin = i4 - 1;
        int i5 = 0;
        int iChar2_utf82 = iChar2_utf8;
        long j5 = 0;
        while (true) {
            int i6 = 13;
            byte b2 = 12;
            boolean z = true;
            if (!moreEnd(i4)) {
                if (iChar2_utf82 != 12 && iChar2_utf82 != 13 && iChar2_utf82 != 26 && iChar2_utf82 != 58 && iChar2_utf82 != 91 && iChar2_utf82 != 93 && iChar2_utf82 != 123 && iChar2_utf82 != 125 && iChar2_utf82 != 32 && iChar2_utf82 != 33) {
                    switch (iChar2_utf82) {
                        case 8:
                        case 9:
                        case 10:
                            break;
                        default:
                            switch (iChar2_utf82) {
                                case 40:
                                case 41:
                                case 42:
                                case 43:
                                case 44:
                                case 45:
                                case 46:
                                case 47:
                                    break;
                                default:
                                    switch (iChar2_utf82) {
                                        case 60:
                                        case 61:
                                        case 62:
                                            break;
                                        default:
                                            if (iChar2_utf82 == 92) {
                                                this.nameEscape = true;
                                                int i7 = i4 + 1;
                                                char c2 = (char) getByte(i4);
                                                if (c2 == '\"' || c2 == ':' || c2 == '@' || c2 == '\\') {
                                                    i4 = i7;
                                                    iChar2_utf82 = c2;
                                                } else if (c2 == 'u') {
                                                    iChar2_utf82 = JSONReader.char4(getByte(i7), getByte(i4 + 2), getByte(i4 + 3), getByte(i4 + 4));
                                                    i4 += 5;
                                                } else if (c2 == 'x') {
                                                    iChar2_utf82 = JSONReader.char2(getByte(i7), getByte(i4 + 2));
                                                    i4 += 3;
                                                } else if (c2 != '*' && c2 != '+') {
                                                    switch (c2) {
                                                        default:
                                                            switch (c2) {
                                                                case '<':
                                                                case '=':
                                                                case '>':
                                                                    break;
                                                                default:
                                                                    iChar2_utf82 = char1(c2);
                                                                    i4 = i7;
                                                                    break;
                                                            }
                                                        case '-':
                                                        case '.':
                                                        case '/':
                                                            break;
                                                    }
                                                }
                                                if (j5 == j) {
                                                    j5 = -3750763034362895579L;
                                                    int i8 = 0;
                                                    while (true) {
                                                        if (iChar2_utf8 == 92) {
                                                            this.nameEscape = z;
                                                            int i9 = i4 + 1;
                                                            byte bChar4 = getByte(i4);
                                                            if (bChar4 != 34 && bChar4 != 58 && bChar4 != 64 && bChar4 != 92) {
                                                                if (bChar4 != 117) {
                                                                    if (bChar4 != 120) {
                                                                        if (bChar4 != 42 && bChar4 != 43) {
                                                                            switch (bChar4) {
                                                                                case 45:
                                                                                case 46:
                                                                                case 47:
                                                                                    break;
                                                                                default:
                                                                                    switch (bChar4) {
                                                                                        case 60:
                                                                                        case 61:
                                                                                        case 62:
                                                                                            break;
                                                                                        default:
                                                                                            bChar4 = char1(bChar4);
                                                                                            break;
                                                                                    }
                                                                                    break;
                                                                            }
                                                                        }
                                                                    } else {
                                                                        bChar4 = JSONReader.char2(getByte(i9), getByte(i4 + 2));
                                                                        i9 = i4 + 3;
                                                                    }
                                                                } else {
                                                                    bChar4 = JSONReader.char4(getByte(i9), getByte(i4 + 2), getByte(i4 + 3), getByte(i4 + 4));
                                                                    i9 = i4 + 5;
                                                                }
                                                            }
                                                            long j6 = (((long) bChar4) ^ j5) * 1099511628211L;
                                                            if (isEnd(i9)) {
                                                                i3 = i9;
                                                                iChar2_utf8 = 26;
                                                            } else {
                                                                i3 = i9 + 1;
                                                                iChar2_utf8 = getByte(i9);
                                                            }
                                                            i4 = i3;
                                                            j5 = j6;
                                                        } else if (iChar2_utf8 != b2 && iChar2_utf8 != i6 && iChar2_utf8 != 26 && iChar2_utf8 != 58 && iChar2_utf8 != 91 && iChar2_utf8 != 93 && iChar2_utf8 != 123 && iChar2_utf8 != 125 && iChar2_utf8 != 32 && iChar2_utf8 != 33) {
                                                            switch (iChar2_utf8) {
                                                                case 8:
                                                                case 9:
                                                                case 10:
                                                                    break;
                                                                default:
                                                                    switch (iChar2_utf8) {
                                                                        case 40:
                                                                        case 41:
                                                                        case 42:
                                                                        case 43:
                                                                        case 44:
                                                                        case 45:
                                                                        case 46:
                                                                        case 47:
                                                                            break;
                                                                        default:
                                                                            switch (iChar2_utf8) {
                                                                                case 60:
                                                                                case 61:
                                                                                case 62:
                                                                                    break;
                                                                                default:
                                                                                    if (iChar2_utf8 < 0) {
                                                                                        int i10 = iChar2_utf8 & 255;
                                                                                        switch (i10 >> 4) {
                                                                                            case 12:
                                                                                            case 13:
                                                                                                int i11 = i4 + 1;
                                                                                                int iChar2_utf83 = char2_utf8(i10, getByte(i4), i11);
                                                                                                this.nameAscii = false;
                                                                                                i4 = i11;
                                                                                                iChar2_utf8 = iChar2_utf83;
                                                                                                break;
                                                                                            case 14:
                                                                                                iChar2_utf8 = char2_utf8(i10, getByte(i4), getByte(i4 + 1), i4);
                                                                                                i4 += 2;
                                                                                                this.nameAscii = false;
                                                                                                break;
                                                                                            default:
                                                                                                if ((iChar2_utf8 >> 3) == -2) {
                                                                                                    iChar2_utf8 = (3678080 ^ getByte(i4 + 2)) ^ (((getByte(i4) << b2) ^ (iChar2_utf8 << 18)) ^ (getByte(i4 + 1) << 6));
                                                                                                    i4 += 3;
                                                                                                    this.nameAscii = false;
                                                                                                } else {
                                                                                                    throw new JSONException("malformed input around byte " + i4);
                                                                                                }
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                    if (iChar2_utf8 > 65535) {
                                                                                        j5 = (j5 ^ ((long) ((iChar2_utf8 >>> 10) + 55232))) * 1099511628211L;
                                                                                        j2 = (iChar2_utf8 & 1023) + 56320;
                                                                                    } else {
                                                                                        j2 = iChar2_utf8;
                                                                                    }
                                                                                    j5 = (j5 ^ j2) * 1099511628211L;
                                                                                    if (isEnd(i4)) {
                                                                                        i2 = i4;
                                                                                        b = 26;
                                                                                    } else {
                                                                                        i2 = i4 + 1;
                                                                                        b = getByte(i4);
                                                                                    }
                                                                                    iChar2_utf8 = b;
                                                                                    i4 = i2;
                                                                                    continue;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                        i8++;
                                                        i6 = 13;
                                                        b2 = 12;
                                                        z = true;
                                                    }
                                                    this.nameLength = i8;
                                                    this.nameEnd = iChar2_utf8 == 26 ? i4 : i4 - 1;
                                                    while (iChar2_utf8 <= 32 && ((1 << iChar2_utf8) & 4294981376L) != 0) {
                                                        if (isEnd(i4)) {
                                                            iChar2_utf8 = 26;
                                                        } else {
                                                            iChar2_utf8 = getByte(i4);
                                                            i4++;
                                                        }
                                                    }
                                                }
                                                if (iChar2_utf8 == 58) {
                                                    if (isEnd(i4)) {
                                                        i = i4;
                                                        c = 26;
                                                    } else {
                                                        i = i4 + 1;
                                                        c = (char) getByte(i4);
                                                    }
                                                    iChar2_utf8 = c;
                                                    i4 = i;
                                                    while (iChar2_utf8 <= 32 && ((1 << iChar2_utf8) & 4294981376L) != 0) {
                                                        if (isEnd(i4)) {
                                                            iChar2_utf8 = 26;
                                                        } else {
                                                            iChar2_utf8 = getByte(i4);
                                                            i4++;
                                                        }
                                                    }
                                                }
                                                this.offset = i4;
                                                this.f4403ch = (char) iChar2_utf8;
                                                return j5;
                                            }
                                            if (iChar2_utf82 < 0) {
                                                int i12 = iChar2_utf82 & 255;
                                                switch (i12 >> 4) {
                                                    case 12:
                                                    case 13:
                                                        int i13 = i4 + 1;
                                                        iChar2_utf82 = char2_utf8(i12, getByte(i4), i13);
                                                        i4 = i13;
                                                        break;
                                                    case 14:
                                                        iChar2_utf82 = char2_utf8(i12, getByte(i4), getByte(i4 + 1), i4);
                                                        i4 += 2;
                                                        break;
                                                    default:
                                                        if ((iChar2_utf82 >> 3) == -2) {
                                                            iChar2_utf82 = (((iChar2_utf82 << 18) ^ (getByte(i4) << 12)) ^ (getByte(i4 + 1) << 6)) ^ (3678080 ^ getByte(i4 + 2));
                                                        } else {
                                                            throw new JSONException("malformed input around byte " + i4);
                                                        }
                                                        break;
                                                }
                                            }
                                            if (iChar2_utf82 <= 255 && i5 < 8 && (i5 != 0 || iChar2_utf82 != 0)) {
                                                byte b3 = (byte) iChar2_utf82;
                                                switch (i5) {
                                                    case 0:
                                                        j5 = b3;
                                                        break;
                                                    case 1:
                                                        j3 = b3 << 8;
                                                        j4 = 255;
                                                        j5 = (j5 & j4) + j3;
                                                        break;
                                                    case 2:
                                                        j3 = b3 << 16;
                                                        j4 = 65535;
                                                        j5 = (j5 & j4) + j3;
                                                        break;
                                                    case 3:
                                                        j3 = b3 << 24;
                                                        j4 = 16777215;
                                                        j5 = (j5 & j4) + j3;
                                                        break;
                                                    case 4:
                                                        j3 = ((long) b3) << 32;
                                                        j4 = 4294967295L;
                                                        j5 = (j5 & j4) + j3;
                                                        break;
                                                    case 5:
                                                        j3 = ((long) b3) << 40;
                                                        j4 = 1099511627775L;
                                                        j5 = (j5 & j4) + j3;
                                                        break;
                                                    case 6:
                                                        j3 = ((long) b3) << 48;
                                                        j4 = 281474976710655L;
                                                        j5 = (j5 & j4) + j3;
                                                        break;
                                                    case 7:
                                                        j3 = ((long) b3) << 56;
                                                        j4 = 72057594037927935L;
                                                        j5 = (j5 & j4) + j3;
                                                        break;
                                                }
                                                if (isEnd(i4)) {
                                                    iChar2_utf82 = 26;
                                                } else {
                                                    iChar2_utf82 = getByte(i4);
                                                    i4++;
                                                }
                                                i5++;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                }
            }
        }
        i4 = this.nameBegin + 1;
        j = 0;
        j5 = 0;
        if (j5 == j) {
        }
        if (iChar2_utf8 == 58) {
        }
        this.offset = i4;
        this.f4403ch = (char) iChar2_utf8;
        return j5;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:167:0x02cc. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:132:0x022c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:210:0x0400 -> B:202:0x03e0). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:206:0x03eb
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readFieldNameHashCode() {
        /*
            Method dump skipped, instruction units count: 1238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readFieldNameHashCode():long");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0195 -> B:69:0x0177). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:73:0x0187
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public long readValueHashCode() {
        /*
            Method dump skipped, instruction units count: 694
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readValueHashCode():long");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public long getNameHashCodeLCase() {
        int i;
        int i2;
        int i3;
        int iChar1;
        int i4;
        char cChar4;
        byte b;
        byte b2;
        long j;
        long j2;
        int i5 = this.nameBegin;
        int i6 = 0;
        long j3 = 0;
        while (true) {
            i = 32;
            if (!end(i5)) {
                int iChar4 = getByte(i5);
                if (iChar4 == 92) {
                    int i7 = i5 + 1;
                    byte b3 = getByte(i7);
                    if (b3 == 117) {
                        byte b4 = getByte(i5 + 2);
                        byte b5 = getByte(i5 + 3);
                        byte b6 = getByte(i5 + 4);
                        i5 += 5;
                        iChar4 = JSONReader.char4(b4, b5, b6, getByte(i5));
                    } else if (b3 == 120) {
                        byte b7 = getByte(i5 + 2);
                        i5 += 3;
                        iChar4 = JSONReader.char2(b7, getByte(i5));
                    } else {
                        iChar4 = char1(b3);
                        i5 = i7;
                    }
                } else if (iChar4 == -61 || iChar4 == -62) {
                    i5++;
                    iChar4 = ((iChar4 & 31) << 6) | (getByte(i5) & InterfaceC5106c.f17082c);
                } else if (iChar4 == 34) {
                }
                if (i6 < 8 && iChar4 <= 255 && iChar4 >= 0 && (i6 != 0 || iChar4 != 0)) {
                    if ((iChar4 != 95 && iChar4 != 45 && iChar4 != 32) || (b2 = getByte(i5 + 1)) == 34 || b2 == 39 || b2 == iChar4) {
                        if (iChar4 >= 65 && iChar4 <= 90) {
                            iChar4 = (char) (iChar4 + 32);
                        }
                        switch (i6) {
                            case 0:
                                j3 = (byte) iChar4;
                                break;
                            case 1:
                                j = ((byte) iChar4) << 8;
                                j2 = 255;
                                j3 = (j3 & j2) + j;
                                break;
                            case 2:
                                j = ((byte) iChar4) << 16;
                                j2 = 65535;
                                j3 = (j3 & j2) + j;
                                break;
                            case 3:
                                j = ((byte) iChar4) << 24;
                                j2 = 16777215;
                                j3 = (j3 & j2) + j;
                                break;
                            case 4:
                                j = ((long) ((byte) iChar4)) << 32;
                                j2 = 4294967295L;
                                j3 = (j3 & j2) + j;
                                break;
                            case 5:
                                j = ((long) ((byte) iChar4)) << 40;
                                j2 = 1099511627775L;
                                j3 = (j3 & j2) + j;
                                break;
                            case 6:
                                j = ((long) ((byte) iChar4)) << 48;
                                j2 = 281474976710655L;
                                j3 = (j3 & j2) + j;
                                break;
                            case 7:
                                j = ((long) ((byte) iChar4)) << 56;
                                j2 = 72057594037927935L;
                                j3 = (j3 & j2) + j;
                                break;
                        }
                        i6++;
                    }
                    i5++;
                }
            }
        }
        i5 = this.nameBegin;
        j3 = 0;
        if (j3 != 0) {
            return j3;
        }
        long j4 = -3750763034362895579L;
        if (this.nameAscii && !this.nameEscape) {
            int i8 = this.nameBegin;
            while (i8 < this.nameEnd) {
                int i9 = getByte(i8);
                if (i9 >= 65 && i9 <= 90) {
                    i9 += 32;
                }
                if ((i9 != 95 && i9 != 45 && i9 != i) || (b = getByte(i8 + 1)) == 34 || b == 39 || b == i9) {
                    j4 = (((long) i9) ^ j4) * 1099511628211L;
                }
                i8++;
                i = 32;
            }
            return j4;
        }
        while (true) {
            int i10 = getByte(i5);
            if (i10 == 92) {
                int i11 = i5 + 1;
                byte b8 = getByte(i11);
                if (b8 == 117) {
                    byte b9 = getByte(i5 + 2);
                    byte b10 = getByte(i5 + 3);
                    byte b11 = getByte(i5 + 4);
                    i4 = i5 + 5;
                    cChar4 = JSONReader.char4(b9, b10, b11, getByte(i4));
                } else if (b8 == 120) {
                    byte b12 = getByte(i5 + 2);
                    i4 = i5 + 3;
                    cChar4 = JSONReader.char2(b12, getByte(i4));
                } else {
                    iChar1 = char1(b8);
                    i3 = i11 + 1;
                }
                char c = cChar4;
                i11 = i4;
                iChar1 = c;
                i3 = i11 + 1;
            } else {
                if (i10 == 34) {
                    return j4;
                }
                if (i10 >= 0) {
                    if (i10 >= 65 && i10 <= 90) {
                        i10 += 32;
                    }
                    i2 = i5 + 1;
                } else {
                    switch ((i10 & 255) >> 4) {
                        case 12:
                        case 13:
                            i10 = ((i10 & 31) << 6) | (getByte(i5 + 1) & InterfaceC5106c.f17082c);
                            i2 = i5 + 2;
                            break;
                        case 14:
                            i10 = ((i10 & 15) << 12) | ((getByte(i5 + 1) & InterfaceC5106c.f17082c) << 6) | (getByte(i5 + 2) & InterfaceC5106c.f17082c);
                            i2 = i5 + 3;
                            break;
                        default:
                            throw new JSONException("malformed input around byte " + i5);
                    }
                }
                int i12 = i10;
                i3 = i2;
                iChar1 = i12;
            }
            if (iChar1 != 95 && iChar1 != 45) {
                if (iChar1 != 32) {
                    j4 = (((long) iChar1) ^ j4) * 1099511628211L;
                }
            }
            i5 = i3;
        }
    }

    public final String getLatin1String(int i, int i2) {
        if (JDKUtils.ANDROID_SDK_INT >= 34) {
            return new String(getBytes(i, i2), i, i2, StandardCharsets.ISO_8859_1);
        }
        char[] andSet = this.charBuf;
        if (andSet == null) {
            andSet = JSONFactory.CHARS_UPDATER.getAndSet(this.cacheItem, null);
            this.charBuf = andSet;
        }
        if (andSet == null || andSet.length < i2) {
            andSet = new char[i2];
            this.charBuf = andSet;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            andSet[i3] = (char) (getByte(i + i3) & 255);
        }
        return new String(andSet, 0, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0135 A[FALL_THROUGH] */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getFieldName() {
        int i;
        int i2 = this.nameEnd;
        int i3 = this.nameBegin;
        int i4 = i2 - i3;
        if (!this.nameEscape) {
            return this.nameAscii ? getLatin1String(i3, i4) : new String(getBytes(i3, i4), this.nameBegin, i4, StandardCharsets.UTF_8);
        }
        char[] andSet = this.charBuf;
        if (andSet == null) {
            andSet = JSONFactory.CHARS_UPDATER.getAndSet(this.cacheItem, null);
            this.charBuf = andSet;
        }
        if (andSet == null || andSet.length < i4) {
            andSet = new char[this.nameLength];
            this.charBuf = andSet;
        }
        int i5 = this.nameBegin;
        int i6 = 0;
        while (i5 < this.nameEnd) {
            byte bChar4 = getByte(i5);
            if (bChar4 < 0) {
                switch ((bChar4 & 255) >> 4) {
                    case 12:
                    case 13:
                        byte b = getByte(i5 + 1);
                        if ((b & 192) != 128) {
                            throw new JSONException("malformed input around byte " + i5);
                        }
                        i = ((bChar4 & 31) << 6) | (b & InterfaceC5106c.f17082c);
                        i5 += 2;
                        break;
                        break;
                    case 14:
                        byte b2 = getByte(i5 + 1);
                        int i7 = i5 + 2;
                        byte b3 = getByte(i7);
                        if ((b2 & 192) != 128 || (b3 & 192) != 128) {
                            throw new JSONException("malformed input around byte " + i7);
                        }
                        i = ((bChar4 & 15) << 12) | ((b2 & InterfaceC5106c.f17082c) << 6) | (b3 & InterfaceC5106c.f17082c);
                        i5 += 3;
                        break;
                        break;
                    default:
                        throw new JSONException("malformed input around byte " + i5);
                }
                andSet[i6] = (char) i;
            } else {
                if (bChar4 == 92) {
                    int i8 = i5 + 1;
                    byte b4 = (char) getByte(i8);
                    if (b4 == 34 || b4 == 58 || b4 == 64 || b4 == 92) {
                        i5 = i8;
                        bChar4 = b4;
                    } else if (b4 == 117) {
                        byte b5 = getByte(i5 + 2);
                        byte b6 = getByte(i5 + 3);
                        byte b7 = getByte(i5 + 4);
                        i5 += 5;
                        bChar4 = JSONReader.char4(b5, b6, b7, getByte(i5));
                    } else if (b4 == 120) {
                        byte b8 = getByte(i5 + 2);
                        i5 += 3;
                        bChar4 = JSONReader.char2(b8, getByte(i5));
                    } else if (b4 != 42 && b4 != 43) {
                        switch (b4) {
                            default:
                                switch (b4) {
                                    case 60:
                                    case 61:
                                    case 62:
                                        break;
                                    default:
                                        bChar4 = char1(b4);
                                        i5 = i8;
                                        break;
                                }
                            case 45:
                            case 46:
                            case 47:
                                break;
                        }
                    }
                } else if (bChar4 == 34) {
                    return new String(andSet, 0, this.nameLength);
                }
                andSet[i6] = (char) bChar4;
                i5++;
            }
            i6++;
        }
        return new String(andSet, 0, this.nameLength);
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00ad -> B:38:0x008d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:41:0x009a
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeEndlessLoop(LoopRegionMaker.java:282)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:65)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public java.lang.String readFieldName() {
        /*
            Method dump skipped, instruction units count: 1644
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readFieldName():java.lang.String");
    }

    /* JADX WARN: Path cross not found for [B:73:0x00c4, B:118:?], limit reached: 119 */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068 A[LOOP:0: B:25:0x004e->B:36:0x0068, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x00ed -> B:75:0x00ca). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:79:0x00df
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int readInt32Value() {
        /*
            Method dump skipped, instruction units count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readInt32Value():int");
    }

    /* JADX WARN: Path cross not found for [B:73:0x00c5, B:123:?], limit reached: 122 */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069 A[LOOP:0: B:25:0x004f->B:36:0x0069, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x00ee -> B:75:0x00cb). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:79:0x00e0
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Integer readInt32() {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readInt32():java.lang.Integer");
    }

    /* JADX WARN: Path cross not found for [B:73:0x00cd, B:119:?], limit reached: 120 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x006d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f A[LOOP:0: B:25:0x004e->B:36:0x006f, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x00f4 -> B:75:0x00d3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:79:0x00e6
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long readInt64Value() {
        /*
            Method dump skipped, instruction units count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readInt64Value():long");
    }

    /* JADX WARN: Path cross not found for [B:74:0x00d2, B:124:?], limit reached: 123 */
    /* JADX WARN: Removed duplicated region for block: B:117:0x006e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0070 A[LOOP:0: B:25:0x004f->B:36:0x0070, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x00f9 -> B:76:0x00d8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:80:0x00eb
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final java.lang.Long readInt64() {
        /*
            Method dump skipped, instruction units count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readInt64():java.lang.Long");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0048 -> B:12:0x0032). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x003b
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final double readDoubleValue() {
        /*
            Method dump skipped, instruction units count: 1011
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readDoubleValue():double");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0047 -> B:12:0x0031). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x003a
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final float readFloatValue() {
        /*
            Method dump skipped, instruction units count: 981
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readFloatValue():float");
    }

    public void readString0() {
        String str;
        int i;
        byte b = this.f4403ch;
        int i2 = this.offset;
        int i3 = 0;
        this.valueEscape = false;
        int i4 = i2;
        int i5 = 0;
        boolean z = true;
        while (true) {
            byte b2 = getByte(i4);
            byte b3 = 120;
            if (b2 == 92) {
                this.valueEscape = true;
                byte b4 = getByte(i4 + 1);
                i4 += b4 != 117 ? b4 == 120 ? 4 : 2 : 6;
            } else if (b2 < 0) {
                switch ((b2 & 255) >> 4) {
                    case 12:
                    case 13:
                        i4 += 2;
                        break;
                    case 14:
                        i4 += 3;
                        break;
                    default:
                        if ((b2 >> 3) != -2) {
                            throw new JSONException("malformed input around byte " + i4);
                        }
                        i4 += 4;
                        i5++;
                        break;
                        break;
                }
                z = false;
            } else {
                if (b2 == b) {
                    if (this.valueEscape) {
                        char[] cArr = new char[i5];
                        int i6 = i3;
                        while (true) {
                            byte b5 = getByte(i2);
                            if (b5 == 92) {
                                int i7 = i2 + 1;
                                byte bChar4 = getByte(i7);
                                if (bChar4 != 34 && bChar4 != 92) {
                                    if (bChar4 == 117) {
                                        byte b6 = getByte(i2 + 2);
                                        byte b7 = getByte(i2 + 3);
                                        byte b8 = getByte(i2 + 4);
                                        i = i2 + 5;
                                        bChar4 = JSONReader.char4(b6, b7, b8, getByte(i));
                                    } else if (bChar4 == b3) {
                                        byte b9 = getByte(i2 + 2);
                                        i = i2 + 3;
                                        bChar4 = JSONReader.char2(b9, getByte(i));
                                    } else {
                                        bChar4 = char1(bChar4);
                                    }
                                    i7 = i;
                                }
                                cArr[i6] = (char) bChar4;
                                i2 = i7 + 1;
                            } else if (b5 == 34) {
                                str = new String(cArr);
                                i4 = i2;
                            } else if (b5 >= 0) {
                                cArr[i6] = (char) b5;
                                i2++;
                            } else {
                                switch ((b5 & 255) >> 4) {
                                    case 12:
                                    case 13:
                                        int i8 = i2 + 1;
                                        i2 += 2;
                                        cArr[i6] = (char) ((getByte(i8) & InterfaceC5106c.f17082c) | ((b5 & 31) << 6));
                                        break;
                                    case 14:
                                        int i9 = i2 + 2;
                                        byte b10 = getByte(i2 + 1);
                                        i2 += 3;
                                        cArr[i6] = (char) (((b10 & InterfaceC5106c.f17082c) << 6) | ((b5 & 15) << 12) | (getByte(i9) & InterfaceC5106c.f17082c));
                                        break;
                                    default:
                                        if ((b5 >> 3) != -2) {
                                            throw new JSONException("malformed input around byte " + i2);
                                        }
                                        byte b11 = getByte(i2 + 1);
                                        int i10 = i2 + 3;
                                        byte b12 = getByte(i2 + 2);
                                        i2 += 4;
                                        byte b13 = getByte(i10);
                                        int i11 = (((b5 << 18) ^ (b11 << 12)) ^ (b12 << 6)) ^ (b13 ^ 3678080);
                                        if ((b11 & 192) == 128 && (b12 & 192) == 128 && (b13 & 192) == 128 && i11 >= 65536 && i11 < 1114112) {
                                            int i12 = i6 + 1;
                                            cArr[i6] = (char) ((i11 >>> 10) + 55232);
                                            cArr[i12] = (char) ((i11 & 1023) + 56320);
                                            i6 = i12;
                                        }
                                        break;
                                        break;
                                }
                            }
                            i6++;
                            b3 = 120;
                        }
                        throw new JSONException("malformed input around byte " + i2);
                    }
                    if (z) {
                        int i13 = this.offset;
                        str = getLatin1String(i13, i4 - i13);
                    } else {
                        int i14 = this.offset;
                        byte[] bytes = getBytes(i14, i4 - i14);
                        int i15 = this.offset;
                        str = new String(bytes, i15, i4 - i15, StandardCharsets.UTF_8);
                    }
                    int i16 = i4 + 1;
                    byte b14 = getByte(i16);
                    while (b14 <= 32 && ((1 << b14) & 4294981376L) != 0) {
                        i16++;
                        b14 = getByte(i16);
                    }
                    this.comma = b14 == 44;
                    this.offset = i16 + 1;
                    if (b14 == 44) {
                        next();
                    } else {
                        this.f4403ch = (char) b14;
                    }
                    this.stringValue = str;
                    return;
                }
                i4++;
            }
            i5++;
            i3 = 0;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006b -> B:26:0x004c). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0097 -> B:41:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:29:0x005e
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    public final boolean skipName() {
        /*
            r14 = this;
            char r0 = r14.f4403ch
            r1 = 34
            r2 = 0
            r4 = 1
            if (r0 == r1) goto L23
            r1 = 39
            if (r0 == r1) goto L23
            com.alibaba.fastjson2.JSONReader$Context r0 = r14.context
            long r0 = r0.features
            com.alibaba.fastjson2.JSONReader$Feature r5 = com.alibaba.fastjson2.JSONReader.Feature.AllowUnQuotedFieldNames
            long r5 = r5.mask
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1e
            r14.readFieldNameHashCodeUnquote()
            return r4
        L1e:
            com.alibaba.fastjson2.JSONException r0 = r14.notSupportName()
            throw r0
        L23:
            int r1 = r14.offset
        L25:
            int r5 = r1 + 1
            byte r6 = r14.getByte(r1)
            r7 = 92
            if (r6 != r7) goto L42
            byte r1 = r14.getByte(r5)
            r6 = 117(0x75, float:1.64E-43)
            if (r1 != r6) goto L39
            r1 = 5
            goto L40
        L39:
            r6 = 120(0x78, float:1.68E-43)
            if (r1 != r6) goto L3f
            r1 = 3
            goto L40
        L3f:
            r1 = r4
        L40:
            int r1 = r1 + r5
            goto L25
        L42:
            if (r6 != r0) goto Laf
            boolean r0 = r14.isEnd(r5)
            r6 = 26
            if (r0 == 0) goto L4e
        L4c:
            r0 = r6
            goto L55
        L4e:
            int r1 = r1 + 2
            byte r0 = r14.getByte(r5)
            r5 = r1
        L55:
            r7 = 4294981376(0x100003700, double:2.1220027474E-314)
            r9 = 1
            r1 = 32
            if (r0 > r1) goto L77
            long r11 = r9 << r0
            long r11 = r11 & r7
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto L77
            boolean r0 = r14.isEnd(r5)
            if (r0 == 0) goto L6e
            goto L4c
        L6e:
            int r0 = r5 + 1
            byte r1 = r14.getByte(r5)
            r5 = r0
            r0 = r1
            goto L55
        L77:
            r11 = 58
            if (r0 != r11) goto Laa
            boolean r0 = r14.isEnd(r5)
            if (r0 == 0) goto L84
            r0 = r5
        L82:
            r5 = r6
            goto L8a
        L84:
            int r0 = r5 + 1
            byte r5 = r14.getByte(r5)
        L8a:
            if (r5 > r1) goto La4
            long r11 = r9 << r5
            long r11 = r11 & r7
            int r11 = (r11 > r2 ? 1 : (r11 == r2 ? 0 : -1))
            if (r11 == 0) goto La4
            boolean r5 = r14.isEnd(r0)
            if (r5 == 0) goto L9a
            goto L82
        L9a:
            int r5 = r0 + 1
            byte r0 = r14.getByte(r0)
            r13 = r5
            r5 = r0
            r0 = r13
            goto L8a
        La4:
            r14.offset = r0
            char r0 = (char) r5
            r14.f4403ch = r0
            return r4
        Laa:
            com.alibaba.fastjson2.JSONException r0 = com.alibaba.fastjson2.JSONReader.syntaxError(r0)
            throw r0
        Laf:
            r1 = r5
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.skipName():boolean");
    }

    /* JADX WARN: Path cross not found for [B:100:0x0160, B:16:0x0032], limit reached: 255 */
    /* JADX WARN: Path cross not found for [B:100:0x0160, B:8:0x0020], limit reached: 255 */
    /* JADX WARN: Path cross not found for [B:187:0x026c, B:6:0x0014], limit reached: 255 */
    /* JADX WARN: Removed duplicated region for block: B:207:0x02ab  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x030a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:180:0x0257 -> B:205:0x02a7). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:210:0x02be -> B:25:0x004e). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void skipValue() {
        int i;
        int i2;
        byte b;
        int i3;
        byte b2;
        boolean z;
        boolean z2;
        boolean z3;
        int i4;
        byte b3 = this.f4403ch;
        int i5 = this.offset;
        this.comma = false;
        if (b3 == 34 || b3 == 39) {
            i = i5 + 1;
            byte b4 = getByte(i5);
            while (true) {
                if (b4 == 92) {
                    int i6 = i + 1;
                    byte b5 = getByte(i);
                    if (b5 == 117) {
                        i6 = i + 5;
                    } else if (b5 == 120) {
                        i6 = i + 3;
                    } else if (b5 != 92 && b5 != 34) {
                        char1(b5);
                    }
                    i = i6 + 1;
                    b4 = getByte(i6);
                } else {
                    if (b4 == b3) {
                        break;
                    }
                    int i7 = i + 1;
                    byte b6 = getByte(i);
                    i = i7;
                    b4 = b6;
                }
            }
            if (!isEnd(i)) {
                i2 = i + 1;
                b = getByte(i);
                byte b7 = b;
                i5 = i2;
                b3 = b7;
                if (b3 > 32 && ((1 << b3) & 4294981376L) != 0) {
                    if (!isEnd(i5)) {
                        i2 = i5 + 1;
                        b = getByte(i5);
                        byte b72 = b;
                        i5 = i2;
                        b3 = b72;
                        if (b3 > 32) {
                        }
                        if (b3 == 44) {
                        }
                        if (this.comma) {
                        }
                        this.f4403ch = (char) b3;
                        this.offset = i5;
                    }
                    b3 = 26;
                    if (b3 > 32) {
                    }
                    if (b3 == 44) {
                    }
                    if (this.comma) {
                    }
                    this.f4403ch = (char) b3;
                    this.offset = i5;
                }
                if (b3 == 44) {
                    this.comma = true;
                    if (isEnd(i5)) {
                        i3 = i5;
                        b2 = 26;
                    } else {
                        i3 = i5 + 1;
                        b2 = getByte(i5);
                    }
                    while (true) {
                        byte b8 = b2;
                        i5 = i3;
                        b3 = b8;
                        while (b3 <= 32 && ((1 << b3) & 4294981376L) != 0) {
                            if (isEnd(i5)) {
                                b3 = 26;
                            }
                        }
                        i3 = i5 + 1;
                        b2 = getByte(i5);
                    }
                }
                if (this.comma && b3 != 26 && b3 != 125 && b3 != 93 && b3 != 26) {
                    throw error(i5, b3);
                }
                this.f4403ch = (char) b3;
                this.offset = i5;
            }
            i5 = i;
            b3 = 26;
            if (b3 > 32) {
            }
            if (b3 == 44) {
            }
            if (this.comma) {
            }
            this.f4403ch = (char) b3;
            this.offset = i5;
        }
        if (b3 != 43) {
            if (b3 != 102) {
                if (b3 != 110) {
                    if (b3 != 116) {
                        if (b3 != 45 && b3 != 46) {
                            switch (b3) {
                                case 48:
                                case 49:
                                case 50:
                                case 51:
                                case 52:
                                case 53:
                                case 54:
                                case 55:
                                case 56:
                                case 57:
                                    break;
                                default:
                                    if (b3 == 91) {
                                        next();
                                        int i8 = 0;
                                        while (this.f4403ch != ']') {
                                            if (i8 != 0 && !this.comma) {
                                                throw valueError();
                                            }
                                            this.comma = false;
                                            skipValue();
                                            i8++;
                                        }
                                        this.comma = false;
                                        i4 = this.offset;
                                        if (!isEnd(i4)) {
                                            i5 = i4 + 1;
                                            b3 = getByte(i4);
                                        }
                                        i5 = i4;
                                        b3 = 26;
                                    } else if (b3 == 123) {
                                        next();
                                        while (this.f4403ch != '}') {
                                            skipName();
                                            skipValue();
                                        }
                                        this.comma = false;
                                        i4 = this.offset;
                                        if (!isEnd(i4)) {
                                            i5 = i4 + 1;
                                            b3 = getByte(i4);
                                        }
                                        i5 = i4;
                                        b3 = 26;
                                    } else if (b3 == 83 && nextIfSet()) {
                                        skipValue();
                                        b3 = this.f4403ch;
                                        i5 = this.offset;
                                    } else {
                                        throw error(i5, b3);
                                    }
                                    break;
                            }
                        }
                    } else {
                        i = i5 + 3;
                        if (moreEnd(i)) {
                            throw error(i5, b3);
                        }
                        if (getByte(i5) != 114 || getByte(i5 + 1) != 117 || getByte(i5 + 2) != 101) {
                            throw error(i5, b3);
                        }
                        if (!isEnd(i)) {
                            i5 += 4;
                            b3 = getByte(i);
                        }
                        i5 = i;
                        b3 = 26;
                    }
                } else {
                    i = i5 + 3;
                    if (moreEnd(i)) {
                        throw error(i5, b3);
                    }
                    if (getByte(i5) != 117 || getByte(i5 + 1) != 108 || getByte(i5 + 2) != 108) {
                        throw error(i5, b3);
                    }
                    if (!isEnd(i)) {
                        i5 += 4;
                        b3 = getByte(i);
                    }
                    i5 = i;
                    b3 = 26;
                }
            } else {
                i = i5 + 4;
                if (moreEnd(i)) {
                    throw error(i5, b3);
                }
                if (getByte(i5) != 97 || getByte(i5 + 1) != 108 || getByte(i5 + 2) != 115 || getByte(i5 + 3) != 101) {
                    throw error(i5, b3);
                }
                if (!isEnd(i)) {
                    i5 += 5;
                    b3 = getByte(i);
                }
                i5 = i;
                b3 = 26;
            }
            if (b3 > 32) {
            }
            if (b3 == 44) {
            }
            if (this.comma) {
            }
            this.f4403ch = (char) b3;
            this.offset = i5;
        }
        if (b3 == 45 || b3 == 43) {
            if (!end(i5)) {
                int i9 = i5 + 1;
                byte b9 = getByte(i5);
                i5 = i9;
                b3 = b9;
            } else {
                throw JSONReader.numberError(i5, b3);
            }
        }
        if ((b3 == 46) || b3 < 48 || b3 > 57) {
            z = false;
        } else {
            do {
                if (isEnd(i5)) {
                    b3 = 26;
                } else {
                    int i10 = i5 + 1;
                    byte b10 = getByte(i5);
                    i5 = i10;
                    b3 = b10;
                }
                if (b3 >= 48) {
                }
                z = true;
            } while (b3 <= 57);
            z = true;
        }
        if (z && (b3 == 76 || b3 == 70 || b3 == 68 || b3 == 66 || b3 == 83)) {
            int i11 = i5 + 1;
            byte b11 = getByte(i5);
            i5 = i11;
            b3 = b11;
        }
        if (b3 == 46) {
            if (isEnd(i5)) {
                b3 = 26;
            } else {
                int i12 = i5 + 1;
                byte b12 = getByte(i5);
                i5 = i12;
                b3 = b12;
            }
            if (b3 >= 48 && b3 <= 57) {
                do {
                    if (isEnd(i5)) {
                        b3 = 26;
                    } else {
                        int i13 = i5 + 1;
                        byte b13 = getByte(i5);
                        i5 = i13;
                        b3 = b13;
                    }
                    if (b3 >= 48) {
                    }
                } while (b3 <= 57);
            }
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            throw JSONReader.numberError(i5, b3);
        }
        if (b3 == 101 || b3 == 69) {
            int i14 = i5 + 1;
            byte b14 = getByte(i5);
            if (b14 != 43 && b14 != 45) {
                z3 = false;
            } else if (!end(i14)) {
                b14 = getByte(i14);
                i14 = i5 + 2;
                z3 = true;
            } else {
                throw JSONReader.numberError(i14, b14);
            }
            if (b14 >= 48 && b14 <= 57) {
                while (true) {
                    if (isEnd(i14)) {
                        i5 = i14;
                        b3 = 26;
                    } else {
                        i5 = i14 + 1;
                        b3 = getByte(i14);
                    }
                    if (b3 >= 48 && b3 <= 57) {
                        i14 = i5;
                    }
                }
            } else {
                if (z3) {
                    throw JSONReader.numberError(i14, b14);
                }
                i5 = i14;
                b3 = b14;
            }
        }
        if (b3 == 76 || b3 == 70 || b3 == 68 || b3 == 66 || b3 == 83) {
            if (!isEnd(i5)) {
                i2 = i5 + 1;
                b = getByte(i5);
                byte b722 = b;
                i5 = i2;
                b3 = b722;
            }
            b3 = 26;
        }
        if (b3 > 32) {
        }
        if (b3 == 44) {
        }
        if (this.comma) {
        }
        this.f4403ch = (char) b3;
        this.offset = i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a1, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00dc, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r5);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String getString() {
        String str = this.stringValue;
        if (str != null) {
            return str;
        }
        int i = this.nameBegin;
        int i2 = this.nameEnd - i;
        if (!this.nameEscape) {
            if (this.nameAscii) {
                return getLatin1String(i, i2);
            }
            return new String(getBytes(i, i2), this.nameBegin, i2, StandardCharsets.UTF_8);
        }
        char[] cArr = new char[this.nameLength];
        int i3 = 0;
        while (true) {
            byte bChar4 = getByte(i);
            if (bChar4 < 0) {
                int i4 = bChar4 & 255;
                switch (i4 >> 4) {
                    case 12:
                    case 13:
                        byte b = getByte(i + 1);
                        if ((b & 192) != 128) {
                            throw new JSONException("malformed input around byte " + i);
                        }
                        i4 = (b & InterfaceC5106c.f17082c) | ((bChar4 & 31) << 6);
                        i += 2;
                        cArr[i3] = (char) i4;
                        break;
                        break;
                    case 14:
                        byte b2 = getByte(i + 1);
                        int i5 = i + 2;
                        byte b3 = getByte(i5);
                        if ((b2 & 192) == 128 && (b3 & 192) == 128) {
                            i4 = (b3 & InterfaceC5106c.f17082c) | ((bChar4 & 15) << 12) | ((b2 & InterfaceC5106c.f17082c) << 6);
                            i += 3;
                            cArr[i3] = (char) i4;
                        }
                        break;
                    default:
                        if ((bChar4 >> 3) == -2) {
                            byte b4 = getByte(i + 2);
                            byte b5 = getByte(i + 3);
                            byte b6 = getByte(i + 4);
                            i += 5;
                            int i6 = (((bChar4 << 18) ^ (b4 << 12)) ^ (b5 << 6)) ^ (3678080 ^ b6);
                            if ((b4 & 192) == 128 && (b5 & 192) == 128 && (b6 & 192) == 128 && i6 >= 65536 && i6 < 1114112) {
                                int i7 = i3 + 1;
                                cArr[i3] = (char) ((i6 >>> 10) + 55232);
                                cArr[i7] = (char) ((i6 & 1023) + 56320);
                                i3 = i7;
                            }
                        } else {
                            i++;
                            cArr[i3] = (char) i4;
                        }
                        break;
                }
            } else {
                if (bChar4 == 92) {
                    int i8 = i + 1;
                    byte b7 = (char) getByte(i8);
                    if (b7 == 34 || b7 == 92) {
                        i = i8;
                        bChar4 = b7;
                    } else if (b7 == 117) {
                        byte b8 = getByte(i + 2);
                        byte b9 = getByte(i + 3);
                        byte b10 = getByte(i + 4);
                        i += 5;
                        bChar4 = JSONReader.char4(b8, b9, b10, getByte(i));
                    } else if (b7 == 120) {
                        byte b11 = getByte(i + 2);
                        i += 3;
                        bChar4 = JSONReader.char2(b11, getByte(i));
                    } else {
                        bChar4 = char1(b7);
                        i = i8;
                    }
                } else if (bChar4 == 34) {
                    String str2 = new String(cArr);
                    this.stringValue = str2;
                    return str2;
                }
                cArr[i3] = (char) bChar4;
                i++;
            }
            i3++;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final void skipComment() {
        boolean z;
        boolean z2;
        byte b;
        int i = this.offset;
        int i2 = i + 1;
        if (end(i2)) {
            throw new JSONException(info());
        }
        byte b2 = getByte(i);
        if (b2 == 42) {
            z = true;
        } else if (b2 != 47) {
            return;
        } else {
            z = false;
        }
        int i3 = i + 2;
        byte b3 = getByte(i2);
        while (true) {
            if (z) {
                if (b3 == 42 && !moreEnd(i3) && getByte(i3) == 47) {
                    i3++;
                }
            } else {
                z2 = b3 == 10;
            }
            b = 26;
            if (z2) {
                if (!end(i3)) {
                    byte b4 = getByte(i3);
                    while (b4 <= 32 && ((1 << b4) & 4294981376L) != 0) {
                        i3++;
                        if (end(i3)) {
                            break;
                        } else {
                            b4 = getByte(i3);
                        }
                    }
                    b = b4;
                    i3++;
                }
            } else {
                if (end(i3)) {
                    break;
                }
                b3 = getByte(i3);
                i3++;
            }
        }
        this.f4403ch = (char) b;
        this.offset = i3;
        if (b == 47) {
            skipComment();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:104:0x01c5 -> B:97:0x01a7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:100:0x01b8
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public java.lang.String readString() {
        /*
            Method dump skipped, instruction units count: 574
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readString():java.lang.String");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0056 -> B:12:0x0040). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x0049
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final void readNumber0() {
        /*
            Method dump skipped, instruction units count: 959
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readNumber0():void");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final boolean readIfNull() {
        int i;
        byte b;
        char c = this.f4403ch;
        int i2 = this.offset;
        if (c != 'n' || getByte(i2) != 117 || getByte(i2 + 1) != 108 || getByte(i2 + 2) != 108) {
            return false;
        }
        int i3 = i2 + 3;
        byte b2 = isEnd(i3) ? (byte) 26 : (char) getByte(i3);
        int i4 = i2 + 4;
        while (b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
            if (isEnd(i4)) {
                b2 = 26;
            } else {
                int i5 = i4 + 1;
                byte b3 = getByte(i4);
                i4 = i5;
                b2 = b3;
            }
        }
        boolean z = b2 == 44;
        this.comma = z;
        if (z) {
            if (isEnd(i4)) {
                i = i4;
                b = 26;
            } else {
                i = i4 + 1;
                b = (char) getByte(i4);
            }
            loop1: while (true) {
                byte b4 = b;
                i4 = i;
                b2 = b4;
                while (b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
                    if (isEnd(i4)) {
                        b2 = 26;
                    }
                }
                i = i4 + 1;
                b = getByte(i4);
            }
        }
        this.offset = i4;
        this.f4403ch = (char) b2;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final boolean isArray() {
        return this.f4403ch == '[';
    }

    public final boolean isNull() {
        return this.f4403ch == 'n' && !end(this.offset) && getByte(this.offset) == 117;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0077 -> B:23:0x0064). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x00c9 -> B:44:0x00b6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:25:0x006a
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final java.util.Date readNullOrNewDate() {
        /*
            Method dump skipped, instruction units count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readNullOrNewDate():java.util.Date");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final boolean nextIfNull() {
        if (this.f4403ch != 'n' || end(this.offset + 2) || getByte(this.offset) != 117) {
            return false;
        }
        readNull();
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0047 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x003a
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final void readNull() {
        /*
            r13 = this;
            int r0 = r13.offset
            byte r1 = r13.getByte(r0)
            r2 = 117(0x75, float:1.64E-43)
            if (r1 != r2) goto L8f
            int r1 = r0 + 1
            byte r1 = r13.getByte(r1)
            r2 = 108(0x6c, float:1.51E-43)
            if (r1 != r2) goto L8f
            int r1 = r0 + 2
            byte r1 = r13.getByte(r1)
            if (r1 != r2) goto L8f
            int r1 = r0 + 3
            boolean r2 = r13.isEnd(r1)
            r3 = 26
            if (r2 == 0) goto L29
            r0 = r1
        L27:
            r1 = r3
            goto L2f
        L29:
            int r0 = r0 + 4
            byte r1 = r13.getByte(r1)
        L2f:
            r4 = 0
            r6 = 4294981376(0x100003700, double:2.1220027474E-314)
            r8 = 1
            r2 = 32
            if (r1 > r2) goto L54
            long r10 = r8 << r1
            long r10 = r10 & r6
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L54
            boolean r1 = r13.end(r0)
            if (r1 == 0) goto L4a
            goto L27
        L4a:
            int r1 = r0 + 1
            byte r0 = r13.getByte(r0)
            r12 = r1
            r1 = r0
            r0 = r12
            goto L2f
        L54:
            r10 = 44
            if (r1 != r10) goto L5a
            r10 = 1
            goto L5b
        L5a:
            r10 = 0
        L5b:
            r13.comma = r10
            if (r10 == 0) goto L89
            boolean r1 = r13.end(r0)
            if (r1 == 0) goto L68
            r1 = r0
            r0 = r3
            goto L6e
        L68:
            int r1 = r0 + 1
            byte r0 = r13.getByte(r0)
        L6e:
            r12 = r1
            r1 = r0
            r0 = r12
        L71:
            if (r1 > r2) goto L89
            long r10 = r8 << r1
            long r10 = r10 & r6
            int r10 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r10 == 0) goto L89
            boolean r1 = r13.end(r0)
            if (r1 == 0) goto L82
            r1 = r3
            goto L71
        L82:
            int r1 = r0 + 1
            byte r0 = r13.getByte(r0)
            goto L6e
        L89:
            char r1 = (char) r1
            r13.f4403ch = r1
            r13.offset = r0
            return
        L8f:
            com.alibaba.fastjson2.JSONException r1 = new com.alibaba.fastjson2.JSONException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "json syntax error, not match null"
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readNull():void");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final int getStringLength() {
        int i;
        byte b = this.f4403ch;
        if (b != 34 && b != 39) {
            throw new JSONException("date only support string input");
        }
        int i2 = this.offset;
        int i3 = i2 + 8;
        if (end(i3) || !hasMore(i3) || getByte(i2) == b || getByte(i2 + 1) == b || getByte(i2 + 2) == b || getByte(i2 + 3) == b || getByte(i2 + 4) == b || getByte(i2 + 5) == b || getByte(i2 + 6) == b || getByte(i2 + 7) == b) {
            i = 0;
        } else {
            i = 8;
            i2 = i3;
        }
        while (!end(i2) && getByte(i2) != b) {
            i2++;
            i++;
        }
        return i;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final ZonedDateTime readZonedDateTimeX(int i) {
        ZonedDateTime zonedDateTime;
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        if (i < 19) {
            return null;
        }
        if (i == 30 && getByte(this.offset + 29) == 90) {
            zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime29(getBytes(this.offset, 29), this.offset), ZoneId.UTC);
        } else if (i == 29 && getByte(this.offset + 28) == 90) {
            zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime28(getBytes(this.offset, 28), this.offset), ZoneId.UTC);
        } else if (i == 28 && getByte(this.offset + 27) == 90) {
            zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime27(getBytes(this.offset, 27), this.offset), ZoneId.UTC);
        } else if (i == 27 && getByte(this.offset + 26) == 90) {
            zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime26(getBytes(this.offset, 26), this.offset), ZoneId.UTC);
        } else {
            zonedDateTime = DateUtils.parseZonedDateTime(getBytes(this.offset, i), this.offset, i, this.context.zoneId);
        }
        if (zonedDateTime == null) {
            return null;
        }
        this.offset += i + 1;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return zonedDateTime;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDate readLocalDate8() {
        if (!isString()) {
            throw new JSONException("localDate only support string input");
        }
        try {
            LocalDate localDate8 = DateUtils.parseLocalDate8(getBytes(this.offset, 8), this.offset);
            this.offset += 9;
            next();
            boolean z = this.f4403ch == ',';
            this.comma = z;
            if (z) {
                next();
            }
            return localDate8;
        } catch (DateTimeException e) {
            throw new JSONException(info("read date error"), e);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDate readLocalDate9() {
        if (!isString()) {
            throw new JSONException("localDate only support string input");
        }
        try {
            LocalDate localDate9 = DateUtils.parseLocalDate9(getBytes(this.offset, 9), this.offset);
            this.offset += 10;
            next();
            boolean z = this.f4403ch == ',';
            this.comma = z;
            if (z) {
                next();
            }
            return localDate9;
        } catch (DateTimeException e) {
            throw new JSONException(info("read date error"), e);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDate readLocalDate10() {
        if (!isString()) {
            throw new JSONException("localDate only support string input");
        }
        try {
            LocalDate localDate10 = DateUtils.parseLocalDate10(getBytes(this.offset, 10), this.offset);
            if (localDate10 == null) {
                return null;
            }
            this.offset += 11;
            next();
            boolean z = this.f4403ch == ',';
            this.comma = z;
            if (z) {
                next();
            }
            return localDate10;
        } catch (DateTimeException e) {
            throw new JSONException(info("read date error"), e);
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDate readLocalDate11() {
        if (!isString()) {
            throw new JSONException("localDate only support string input");
        }
        LocalDate localDate11 = DateUtils.parseLocalDate11(getBytes(this.offset, 11), this.offset);
        if (localDate11 == null) {
            return null;
        }
        this.offset += 11;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDate11;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime17() {
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime17 = DateUtils.parseLocalDateTime17(getBytes(this.offset, 17), this.offset);
        if (localDateTime17 == null) {
            return null;
        }
        this.offset += 18;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDateTime17;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime12() {
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime12 = DateUtils.parseLocalDateTime12(getBytes(this.offset, 12), this.offset);
        if (localDateTime12 == null) {
            return null;
        }
        this.offset += 13;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDateTime12;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime14() {
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime14 = DateUtils.parseLocalDateTime14(getBytes(this.offset, 14), this.offset);
        if (localDateTime14 == null) {
            return null;
        }
        this.offset += 15;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDateTime14;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime16() {
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime16 = DateUtils.parseLocalDateTime16(getBytes(this.offset, 16), this.offset);
        if (localDateTime16 == null) {
            return null;
        }
        this.offset += 17;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDateTime16;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime18() {
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime18 = DateUtils.parseLocalDateTime18(getBytes(this.offset, 18), this.offset);
        this.offset += 19;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDateTime18;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime19() {
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime19 = DateUtils.parseLocalDateTime19(getBytes(this.offset, 19), this.offset);
        if (localDateTime19 == null) {
            return null;
        }
        this.offset += 20;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDateTime19;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTime20() {
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime20 = DateUtils.parseLocalDateTime20(getBytes(this.offset, 20), this.offset);
        if (localDateTime20 == null) {
            return null;
        }
        this.offset += 21;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDateTime20;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final long readMillis19() {
        byte b = this.f4403ch;
        if (b != 34 && b != 39) {
            throw new JSONException("date only support string input");
        }
        if (end(this.offset + 18)) {
            this.wasNull = true;
            return 0L;
        }
        long millis19 = DateUtils.parseMillis19(getBytes(this.offset, 19), this.offset, this.context.zoneId);
        if (getByte(this.offset + 19) != b) {
            throw new JSONException(info("illegal date input"));
        }
        this.offset += 20;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return millis19;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final LocalDateTime readLocalDateTimeX(int i) {
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTimeX = DateUtils.parseLocalDateTimeX(getBytes(this.offset, i), this.offset, i);
        if (localDateTimeX == null) {
            return null;
        }
        this.offset += i + 1;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDateTimeX;
    }

    /* JADX WARN: Path cross not found for [B:195:0x02e2, B:246:?], limit reached: 249 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x030d -> B:197:0x02e8). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:202:0x02fe
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final java.math.BigDecimal readBigDecimal() {
        /*
            Method dump skipped, instruction units count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readBigDecimal():java.math.BigDecimal");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0137 -> B:61:0x011c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:63:0x0124
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final java.util.UUID readUUID() {
        /*
            Method dump skipped, instruction units count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readUUID():java.util.UUID");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x006e -> B:25:0x004b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:28:0x005f
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean nextIfNullOrEmptyString() {
        /*
            r15 = this;
            char r0 = r15.f4403ch
            int r1 = r15.offset
            r2 = 110(0x6e, float:1.54E-43)
            r3 = 0
            r4 = 1
            if (r0 != r2) goto L2d
            int r2 = r1 + 2
            boolean r5 = r15.end(r2)
            if (r5 != 0) goto L2d
            byte r5 = r15.getByte(r1)
            r6 = 117(0x75, float:1.64E-43)
            if (r5 != r6) goto L2d
            int r5 = r1 + 1
            byte r5 = r15.getByte(r5)
            r6 = 108(0x6c, float:1.51E-43)
            if (r5 != r6) goto L2d
            byte r2 = r15.getByte(r2)
            if (r2 != r6) goto L2d
            int r1 = r1 + 3
            goto L42
        L2d:
            r2 = 34
            if (r0 == r2) goto L35
            r2 = 39
            if (r0 != r2) goto Lba
        L35:
            boolean r2 = r15.end(r1)
            if (r2 != 0) goto Lba
            byte r2 = r15.getByte(r1)
            if (r2 != r0) goto Lba
            int r1 = r1 + r4
        L42:
            boolean r0 = r15.isEnd(r1)
            r2 = 26
            if (r0 == 0) goto L4d
            r0 = r1
        L4b:
            r1 = r2
            goto L54
        L4d:
            int r0 = r1 + 1
            byte r1 = r15.getByte(r1)
            char r1 = (char) r1
        L54:
            r5 = 0
            r7 = 4294981376(0x100003700, double:2.1220027474E-314)
            r9 = 1
            r11 = 32
            if (r1 < 0) goto L7b
            if (r1 > r11) goto L7b
            long r12 = r9 << r1
            long r12 = r12 & r7
            int r12 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r12 == 0) goto L7b
            boolean r1 = r15.isEnd(r0)
            if (r1 == 0) goto L71
            goto L4b
        L71:
            int r1 = r0 + 1
            byte r0 = r15.getByte(r0)
            r14 = r1
            r1 = r0
            r0 = r14
            goto L54
        L7b:
            r12 = 44
            if (r1 != r12) goto L80
            r3 = r4
        L80:
            r15.comma = r3
            if (r3 == 0) goto L95
            boolean r1 = r15.isEnd(r0)
            if (r1 == 0) goto L8c
        L8a:
            r1 = r2
            goto L95
        L8c:
            int r1 = r0 + 1
            byte r0 = r15.getByte(r0)
        L92:
            r14 = r1
            r1 = r0
            r0 = r14
        L95:
            if (r1 < 0) goto Lae
            if (r1 > r11) goto Lae
            long r12 = r9 << r1
            long r12 = r12 & r7
            int r3 = (r12 > r5 ? 1 : (r12 == r5 ? 0 : -1))
            if (r3 == 0) goto Lae
            boolean r1 = r15.isEnd(r0)
            if (r1 == 0) goto La7
            goto L8a
        La7:
            int r1 = r0 + 1
            byte r0 = r15.getByte(r0)
            goto L92
        Lae:
            if (r1 >= 0) goto Lb4
            r15.char_utf8(r1, r0)
            return r4
        Lb4:
            r15.offset = r0
            char r0 = (char) r1
            r15.f4403ch = r0
            return r4
        Lba:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.nextIfNullOrEmptyString():boolean");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0057 -> B:18:0x0037). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:22:0x0042
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final boolean nextIfMatchIdent(char r5, char r6, char r7, char r8, char r9) {
        /*
            r4 = this;
            char r0 = r4.f4403ch
            r1 = 0
            if (r0 == r5) goto L6
            return r1
        L6:
            int r5 = r4.offset
            int r0 = r5 + 4
            boolean r2 = r4.moreEnd(r0)
            if (r2 != 0) goto L89
            byte r2 = r4.getByte(r5)
            if (r2 != r6) goto L89
            int r6 = r5 + 1
            byte r6 = r4.getByte(r6)
            if (r6 != r7) goto L89
            int r6 = r5 + 2
            byte r6 = r4.getByte(r6)
            if (r6 != r8) goto L89
            int r6 = r5 + 3
            byte r6 = r4.getByte(r6)
            if (r6 == r9) goto L2f
            goto L89
        L2f:
            boolean r6 = r4.isEnd(r0)
            r7 = 26
            if (r6 == 0) goto L39
        L37:
            r6 = r7
            goto L40
        L39:
            int r5 = r5 + 5
            byte r6 = r4.getByte(r0)
        L3f:
            r0 = r5
        L40:
            r5 = 32
            if (r6 > r5) goto L61
            r8 = 1
            long r8 = r8 << r6
            r2 = 4294981376(0x100003700, double:2.1220027474E-314)
            long r8 = r8 & r2
            r2 = 0
            int r5 = (r8 > r2 ? 1 : (r8 == r2 ? 0 : -1))
            if (r5 == 0) goto L61
            boolean r5 = r4.isEnd(r0)
            if (r5 == 0) goto L5a
            goto L37
        L5a:
            int r5 = r0 + 1
            byte r6 = r4.getByte(r0)
            goto L3f
        L61:
            int r5 = r4.offset
            int r5 = r5 + 5
            if (r0 != r5) goto L82
            if (r6 == r7) goto L82
            r5 = 40
            if (r6 == r5) goto L82
            r5 = 91
            if (r6 == r5) goto L82
            r5 = 93
            if (r6 == r5) goto L82
            r5 = 41
            if (r6 == r5) goto L82
            r5 = 58
            if (r6 == r5) goto L82
            r5 = 44
            if (r6 == r5) goto L82
            return r1
        L82:
            r4.offset = r0
            char r5 = (char) r6
            r4.f4403ch = r5
            r5 = 1
            return r5
        L89:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.nextIfMatchIdent(char, char, char, char, char):boolean");
    }

    /* JADX WARN: Path cross not found for [B:22:0x0050, B:23:0x0052], limit reached: 101 */
    /* JADX WARN: Path cross not found for [B:23:0x0052, B:22:0x0050], limit reached: 101 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050 A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x005e -> B:18:0x0042). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x010f -> B:67:0x00ea). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] readHex() {
        /*
            Method dump skipped, instruction units count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readHex():byte[]");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isReference() {
        char c = this.f4403ch;
        int i = this.offset;
        if (c != '{' || isEnd(i)) {
            return false;
        }
        byte b = getByte(i);
        while (b >= 0 && b <= 32 && ((1 << b) & 4294981376L) != 0) {
            i++;
            if (end(i)) {
                return false;
            }
            b = getByte(i);
        }
        if ((b == 34 || b == 39) && !end(this.offset + 5) && getByte(i + 1) == 36 && getByte(i + 2) == 114 && getByte(i + 3) == 101 && getByte(i + 4) == 102 && getByte(i + 5) == b) {
            int i2 = i + 6;
            if (!end(i2)) {
                byte b2 = getByte(i2);
                while (b2 >= 0 && b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
                    i2++;
                    if (end(i2)) {
                        return false;
                    }
                    b2 = getByte(i2);
                }
                if (b2 == 58) {
                    int i3 = i2 + 1;
                    if (!end(i3)) {
                        byte b3 = getByte(i3);
                        while (b3 >= 0 && b3 <= 32 && ((1 << b3) & 4294981376L) != 0) {
                            i3++;
                            if (end(i3)) {
                                return false;
                            }
                            b3 = getByte(i3);
                        }
                        if (b3 == b) {
                            int i4 = i3 + 1;
                            if (end(i4) || getByte(i4) != 35) {
                                this.referenceBegin = i3;
                                return true;
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0067 -> B:20:0x0052). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:22:0x005a
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public final java.lang.String readReference() {
        /*
            r14 = this;
            int r0 = r14.referenceBegin
            boolean r0 = r14.isEnd(r0)
            if (r0 == 0) goto La
            r0 = 0
            return r0
        La:
            int r0 = r14.referenceBegin
            int r1 = r0 + 1
            r14.offset = r1
            byte r0 = r14.getByte(r0)
            char r0 = (char) r0
            r14.f4403ch = r0
            java.lang.String r0 = r14.readString()
            char r1 = r14.f4403ch
            int r2 = r14.offset
        L1f:
            r3 = 0
            r5 = 4294981376(0x100003700, double:2.1220027474E-314)
            r7 = 1
            r9 = 32
            r10 = 26
            if (r1 > r9) goto L47
            long r11 = r7 << r1
            long r11 = r11 & r5
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 == 0) goto L47
            boolean r1 = r14.isEnd(r2)
            if (r1 == 0) goto L3d
            r1 = r10
            goto L1f
        L3d:
            int r1 = r2 + 1
            byte r2 = r14.getByte(r2)
            r13 = r2
            r2 = r1
            r1 = r13
            goto L1f
        L47:
            r11 = 125(0x7d, float:1.75E-43)
            if (r1 != r11) goto Laf
            boolean r1 = r14.isEnd(r2)
            if (r1 == 0) goto L54
            r1 = r2
        L52:
            r2 = r10
            goto L5a
        L54:
            int r1 = r2 + 1
            byte r2 = r14.getByte(r2)
        L5a:
            if (r2 > r9) goto L74
            long r11 = r7 << r2
            long r11 = r11 & r5
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 == 0) goto L74
            boolean r2 = r14.isEnd(r1)
            if (r2 == 0) goto L6a
            goto L52
        L6a:
            int r2 = r1 + 1
            byte r1 = r14.getByte(r1)
            r13 = r2
            r2 = r1
            r1 = r13
            goto L5a
        L74:
            r11 = 44
            if (r2 != r11) goto L7a
            r11 = 1
            goto L7b
        L7a:
            r11 = 0
        L7b:
            r14.comma = r11
            if (r11 == 0) goto La9
            boolean r2 = r14.isEnd(r1)
            if (r2 == 0) goto L88
            r2 = r1
            r1 = r10
            goto L8e
        L88:
            int r2 = r1 + 1
            byte r1 = r14.getByte(r1)
        L8e:
            r13 = r2
            r2 = r1
            r1 = r13
        L91:
            if (r2 > r9) goto La9
            long r11 = r7 << r2
            long r11 = r11 & r5
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 == 0) goto La9
            boolean r2 = r14.isEnd(r1)
            if (r2 == 0) goto La2
            r2 = r10
            goto L91
        La2:
            int r2 = r1 + 1
            byte r1 = r14.getByte(r1)
            goto L8e
        La9:
            char r2 = (char) r2
            r14.f4403ch = r2
            r14.offset = r1
            return r0
        Laf:
            com.alibaba.fastjson2.JSONException r1 = new com.alibaba.fastjson2.JSONException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "illegal reference : "
            r2.append(r3)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readReference():java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00b6  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x011e -> B:71:0x00ff). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0152 -> B:88:0x013c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:74:0x0111
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean readBoolValue() {
        /*
            Method dump skipped, instruction units count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.BaseJSONStreamReaderUTF8.readBoolValue():boolean");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final String info(String str) {
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (true) {
            if (i >= this.offset || end(i)) {
                break;
            }
            if (getByte(i) == 10) {
                i2++;
                i3 = 1;
            }
            i++;
            i3++;
        }
        StringBuilder sb = new StringBuilder();
        if (str != null && !str.isEmpty()) {
            sb.append(str);
            sb.append(", ");
        }
        sb.append("offset ");
        sb.append(this.offset);
        sb.append(", character ");
        sb.append(this.f4403ch);
        sb.append(", line ");
        sb.append(i2);
        sb.append(", column ");
        sb.append(i3);
        sb.append(", fastjson-version ");
        sb.append("2.0.47");
        sb.append(i2 <= 1 ? ' ' : '\n');
        return sb.toString();
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        JSONFactory.CacheItem cacheItem = this.cacheItem;
        byte[] bArr = this.streamBytes;
        if (bArr != null && bArr.length < 1048576) {
            JSONFactory.BYTES_UPDATER.lazySet(cacheItem, bArr);
        }
        char[] cArr = this.charBuf;
        if (cArr == null || cArr.length >= 1048576) {
            return;
        }
        JSONFactory.CHARS_UPDATER.lazySet(cacheItem, cArr);
    }
}
