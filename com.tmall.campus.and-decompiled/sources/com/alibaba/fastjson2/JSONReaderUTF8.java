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
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import kotlin.text.Typography;

/* JADX INFO: loaded from: classes2.dex */
public class JSONReaderUTF8 extends JSONReader {
    public byte[] byteBuf;
    public final byte[] bytes;
    public final JSONFactory.CacheItem cacheItem;
    public char[] charBuf;
    public final int end;

    /* JADX INFO: renamed from: in */
    public final InputStream f4404in;
    public final int length;
    public boolean nameAscii;
    public int nameBegin;
    public int nameEnd;
    public int nameLength;
    public int referenceBegin;
    public final int start;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b A[LOOP:0: B:7:0x002d->B:23:0x005b, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0027 A[EDGE_INSN: B:24:0x0027->B:5:0x0027 BREAK  A[LOOP:0: B:7:0x002d->B:23:0x005b], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x0058 -> B:5:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONReaderUTF8(JSONReader.Context context, String str, byte[] bArr, int i, int i2) {
        int i3;
        byte b;
        super(context, false);
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        this.cacheItem = JSONFactory.CACHE_ITEMS[iIdentityHashCode & (r7.length - 1)];
        this.bytes = bArr;
        this.length = i2;
        this.f4404in = null;
        this.start = i;
        int i4 = i2 + i;
        this.end = i4;
        if (i >= i4) {
            i3 = i;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (i3 != this.end) {
                    break;
                }
                b = bArr[i3];
                i3++;
            }
            if (b >= 0) {
                next();
                return;
            }
            this.offset = i3;
            this.f4403ch = (char) b;
            if (b == 47) {
                skipComment();
                return;
            }
            return;
        }
        i3 = i + 1;
        b = bArr[i];
        while (true) {
            if (b == 0) {
            }
            if (i3 != this.end) {
            }
            b = bArr[i3];
            i3++;
        }
        if (b >= 0) {
        }
    }

    private void char_utf8(int i, int i2) {
        int i3;
        int iChar2_utf8;
        byte[] bArr = this.bytes;
        int i4 = i & 255;
        switch (i4 >> 4) {
            case 12:
            case 13:
                int i5 = i2 + 1;
                int iChar2_utf82 = char2_utf8(i4, bArr[i2], i5);
                i3 = i5;
                iChar2_utf8 = iChar2_utf82;
                break;
            case 14:
                iChar2_utf8 = char2_utf8(i4, bArr[i2], bArr[i2 + 1], i2);
                i3 = i2 + 2;
                break;
            default:
                if ((i >> 3) == -2) {
                    iChar2_utf8 = (((i << 18) ^ (bArr[i2] << 12)) ^ (bArr[i2 + 1] << 6)) ^ (bArr[i2 + 2] ^ 3678080);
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

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005e A[LOOP:1: B:19:0x0039->B:35:0x005e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0033 A[EDGE_INSN: B:43:0x0033->B:17:0x0033 BREAK  A[LOOP:1: B:19:0x0039->B:35:0x005e], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x005b -> B:17:0x0033). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean nextIfMatch(char c) {
        int i;
        byte b;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        byte b2 = this.f4403ch;
        while (b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
            if (i2 == this.end) {
                b2 = 26;
            } else {
                b2 = bArr[i2];
                i2++;
            }
        }
        if (b2 != c) {
            return false;
        }
        if (i2 == this.end) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                b = bArr[i];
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
        b = bArr[i2];
        while (true) {
            if (b == 0) {
            }
            if (i != this.end) {
            }
            b = bArr[i];
            i++;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0060 A[LOOP:1: B:20:0x003b->B:36:0x0060, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0035 A[EDGE_INSN: B:44:0x0035->B:18:0x0035 BREAK  A[LOOP:1: B:20:0x003b->B:36:0x0060], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x005d -> B:18:0x0035). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean nextIfComma() {
        int i;
        byte b;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        byte b2 = this.f4403ch;
        while (b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
            if (i2 == this.end) {
                b2 = 26;
            } else {
                b2 = bArr[i2];
                i2++;
            }
        }
        if (b2 != 44) {
            return false;
        }
        if (i2 == this.end) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i3 = i + 1;
                byte b3 = bArr[i];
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
        b = bArr[i2];
        while (true) {
            if (b == 0) {
            }
            if (i != this.end) {
            }
            int i32 = i + 1;
            byte b32 = bArr[i];
            i = i32;
            b = b32;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048 A[LOOP:0: B:11:0x0019->B:28:0x0048, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0013 A[EDGE_INSN: B:29:0x0013->B:9:0x0013 BREAK  A[LOOP:0: B:11:0x0019->B:28:0x0048], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0045 -> B:9:0x0013). Please report as a decompilation issue!!! */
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
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        if (i2 == this.end) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i3 = i + 1;
                byte b2 = bArr[i];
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
        b = bArr[i2];
        while (true) {
            if (b == 0) {
            }
            if (i != this.end) {
            }
            int i32 = i + 1;
            byte b22 = bArr[i];
            i = i32;
            b = b22;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077 A[LOOP:0: B:11:0x001b->B:42:0x0077, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0015 A[EDGE_INSN: B:43:0x0015->B:9:0x0015 BREAK  A[LOOP:0: B:11:0x001b->B:42:0x0077], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0074 -> B:9:0x0015). Please report as a decompilation issue!!! */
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
        byte[] bArr = this.bytes;
        int i3 = this.offset;
        if (c != ']') {
            return false;
        }
        if (i3 == this.end) {
            i = i3;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                b = bArr[i];
                i++;
            }
            if (b == 44) {
                this.comma = true;
                if (i == this.end) {
                    i2 = i;
                    b2 = 26;
                } else {
                    i2 = i + 1;
                    b2 = bArr[i];
                }
                loop1: while (true) {
                    int i4 = i2;
                    b = b2;
                    i = i4;
                    while (true) {
                        if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                            break loop1;
                        }
                        if (i == this.end) {
                            b = 26;
                        }
                    }
                    i2 = i + 1;
                    b2 = bArr[i];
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
        b = bArr[i3];
        while (true) {
            if (b == 0) {
            }
            if (i != this.end) {
            }
            b = bArr[i];
            i++;
        }
        if (b == 44) {
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x003e -> B:13:0x0023). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:16:0x002b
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
    public final boolean nextIfSet() {
        /*
            r10 = this;
            byte[] r0 = r10.bytes
            int r1 = r10.offset
            char r2 = r10.f4403ch
            r3 = 83
            if (r2 != r3) goto L50
            int r2 = r1 + 1
            int r3 = r10.end
            if (r2 >= r3) goto L50
            r4 = r0[r1]
            r5 = 101(0x65, float:1.42E-43)
            if (r4 != r5) goto L50
            r2 = r0[r2]
            r4 = 116(0x74, float:1.63E-43)
            if (r2 != r4) goto L50
            int r2 = r1 + 2
            r4 = 26
            if (r2 != r3) goto L25
            r1 = r2
        L23:
            r2 = r4
            goto L29
        L25:
            int r1 = r1 + 3
            r2 = r0[r2]
        L29:
            r3 = 32
            if (r2 > r3) goto L49
            r5 = 1
            long r5 = r5 << r2
            r7 = 4294981376(0x100003700, double:2.1220027474E-314)
            long r5 = r5 & r7
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 == 0) goto L49
            int r2 = r10.end
            if (r1 != r2) goto L41
            goto L23
        L41:
            int r2 = r1 + 1
            r1 = r0[r1]
            r9 = r2
            r2 = r1
            r1 = r9
            goto L29
        L49:
            r10.offset = r1
            char r0 = (char) r2
            r10.f4403ch = r0
            r0 = 1
            return r0
        L50:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.nextIfSet():boolean");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0062 -> B:23:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:26:0x004f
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
    public final boolean nextIfInfinity() {
        /*
            r10 = this;
            byte[] r0 = r10.bytes
            int r1 = r10.offset
            char r2 = r10.f4403ch
            r3 = 73
            if (r2 != r3) goto L74
            int r2 = r1 + 6
            int r3 = r10.end
            if (r2 >= r3) goto L74
            r4 = r0[r1]
            r5 = 110(0x6e, float:1.54E-43)
            if (r4 != r5) goto L74
            int r4 = r1 + 1
            r4 = r0[r4]
            r6 = 102(0x66, float:1.43E-43)
            if (r4 != r6) goto L74
            int r4 = r1 + 2
            r4 = r0[r4]
            r6 = 105(0x69, float:1.47E-43)
            if (r4 != r6) goto L74
            int r4 = r1 + 3
            r4 = r0[r4]
            if (r4 != r5) goto L74
            int r4 = r1 + 4
            r4 = r0[r4]
            if (r4 != r6) goto L74
            int r4 = r1 + 5
            r4 = r0[r4]
            r5 = 116(0x74, float:1.63E-43)
            if (r4 != r5) goto L74
            r2 = r0[r2]
            r4 = 121(0x79, float:1.7E-43)
            if (r2 != r4) goto L74
            int r2 = r1 + 7
            r4 = 26
            if (r2 != r3) goto L49
            r1 = r2
        L47:
            r2 = r4
            goto L4d
        L49:
            int r1 = r1 + 8
            r2 = r0[r2]
        L4d:
            r3 = 32
            if (r2 > r3) goto L6d
            r5 = 1
            long r5 = r5 << r2
            r7 = 4294981376(0x100003700, double:2.1220027474E-314)
            long r5 = r5 & r7
            r7 = 0
            int r3 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r3 == 0) goto L6d
            int r2 = r10.end
            if (r1 != r2) goto L65
            goto L47
        L65:
            int r2 = r1 + 1
            r1 = r0[r1]
            r9 = r2
            r2 = r1
            r1 = r9
            goto L4d
        L6d:
            r10.offset = r1
            char r0 = (char) r2
            r10.f4403ch = r0
            r0 = 1
            return r0
        L74:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.nextIfInfinity():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0048 A[LOOP:0: B:11:0x0019->B:28:0x0048, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0013 A[EDGE_INSN: B:29:0x0013->B:9:0x0013 BREAK  A[LOOP:0: B:11:0x0019->B:28:0x0048], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0045 -> B:9:0x0013). Please report as a decompilation issue!!! */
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
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        if (i2 == this.end) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i3 = i + 1;
                byte b2 = bArr[i];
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
        b = bArr[i2];
        while (true) {
            if (b == 0) {
            }
            if (i != this.end) {
            }
            int i32 = i + 1;
            byte b22 = bArr[i];
            i = i32;
            b = b22;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0077 A[LOOP:0: B:11:0x001b->B:42:0x0077, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0015 A[EDGE_INSN: B:43:0x0015->B:9:0x0015 BREAK  A[LOOP:0: B:11:0x001b->B:42:0x0077], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:40:0x0074 -> B:9:0x0015). Please report as a decompilation issue!!! */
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
        byte[] bArr = this.bytes;
        int i3 = this.offset;
        if (c != '}') {
            return false;
        }
        if (i3 == this.end) {
            i = i3;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                b = bArr[i];
                i++;
            }
            if (b == 44) {
                this.comma = true;
                if (i == this.end) {
                    i2 = i;
                    b2 = 26;
                } else {
                    i2 = i + 1;
                    b2 = bArr[i];
                }
                loop1: while (true) {
                    int i4 = i2;
                    b = b2;
                    i = i4;
                    while (true) {
                        if (b != 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                            break loop1;
                        }
                        if (i == this.end) {
                            b = 26;
                        }
                    }
                    i2 = i + 1;
                    b2 = bArr[i];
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
        b = bArr[i3];
        while (true) {
            if (b == 0) {
            }
            if (i != this.end) {
            }
            b = bArr[i];
            i++;
        }
        if (b == 44) {
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f A[LOOP:0: B:7:0x0011->B:23:0x003f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x000b A[EDGE_INSN: B:24:0x000b->B:5:0x000b BREAK  A[LOOP:0: B:7:0x0011->B:23:0x003f], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:21:0x003c -> B:5:0x000b). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void next() {
        int i;
        byte b;
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        if (i2 >= this.end) {
            i = i2;
            b = 26;
            while (true) {
                if (b == 0 && (b > 32 || ((1 << b) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i3 = i + 1;
                byte b2 = bArr[i];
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
        b = bArr[i2];
        while (true) {
            if (b == 0) {
            }
            if (i != this.end) {
            }
            int i32 = i + 1;
            byte b22 = bArr[i];
            i = i32;
            b = b22;
        }
        if (b >= 0) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0164, code lost:
    
        r26.nameLength = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0166, code lost:
    
        if (r8 != 26) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0168, code lost:
    
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x016a, code lost:
    
        r1 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x016c, code lost:
    
        r26.nameEnd = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0170, code lost:
    
        if (r8 > 32) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x017a, code lost:
    
        if (((1 << r8) & 4294981376L) == 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x017c, code lost:
    
        if (r2 != r3) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x017e, code lost:
    
        r5 = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0180, code lost:
    
        r5 = (char) r4[r2];
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0187, code lost:
    
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018a, code lost:
    
        r5 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:175:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a6 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0193  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readFieldNameHashCodeUnquote() {
        long j;
        int i;
        int i2;
        byte b;
        int i3;
        char c;
        long j2;
        long j3;
        this.nameEscape = false;
        int i4 = this.offset;
        int i5 = this.end;
        byte[] bArr = this.bytes;
        int iChar2_utf8 = this.f4403ch;
        this.nameBegin = i4 - 1;
        int i6 = 0;
        int iChar2_utf82 = iChar2_utf8;
        long j4 = 0;
        while (true) {
            byte b2 = 12;
            byte b3 = 58;
            boolean z = true;
            if (i4 <= i5) {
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
                                                char c2 = (char) bArr[i4];
                                                if (c2 == '\"' || c2 == ':' || c2 == '@' || c2 == '\\') {
                                                    i4 = i7;
                                                    iChar2_utf82 = c2;
                                                } else if (c2 == 'u') {
                                                    iChar2_utf82 = JSONReader.char4(bArr[i7], bArr[i4 + 2], bArr[i4 + 3], bArr[i4 + 4]);
                                                    i4 += 5;
                                                } else if (c2 == 'x') {
                                                    iChar2_utf82 = JSONReader.char2(bArr[i7], bArr[i4 + 2]);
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
                                                                    i4 = i7;
                                                                    iChar2_utf82 = char1(c2);
                                                                    break;
                                                            }
                                                        case '-':
                                                        case '.':
                                                        case '/':
                                                            break;
                                                    }
                                                }
                                                if (j4 == j) {
                                                    i = 58;
                                                } else {
                                                    j4 = -3750763034362895579L;
                                                    int i8 = 0;
                                                    while (true) {
                                                        if (iChar2_utf8 == 92) {
                                                            this.nameEscape = z;
                                                            int i9 = i4 + 1;
                                                            byte bChar4 = bArr[i4];
                                                            if (bChar4 != 34 && bChar4 != b3 && bChar4 != 64 && bChar4 != 92) {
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
                                                                        bChar4 = JSONReader.char2(bArr[i9], bArr[i4 + 2]);
                                                                        i9 = i4 + 3;
                                                                    }
                                                                } else {
                                                                    bChar4 = JSONReader.char4(bArr[i9], bArr[i4 + 2], bArr[i4 + 3], bArr[i4 + 4]);
                                                                    i9 = i4 + 5;
                                                                }
                                                            }
                                                            long j5 = (((long) bChar4) ^ j4) * 1099511628211L;
                                                            if (i9 == i5) {
                                                                i4 = i9;
                                                                iChar2_utf8 = 26;
                                                            } else {
                                                                i4 = i9 + 1;
                                                                iChar2_utf8 = bArr[i9];
                                                            }
                                                            j4 = j5;
                                                        } else if (iChar2_utf8 != b2 && iChar2_utf8 != 13 && iChar2_utf8 != 26 && iChar2_utf8 != b3 && iChar2_utf8 != 91 && iChar2_utf8 != 93 && iChar2_utf8 != 123 && iChar2_utf8 != 125 && iChar2_utf8 != 32 && iChar2_utf8 != 33) {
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
                                                                                                int iChar2_utf83 = char2_utf8(i10, bArr[i4], i11);
                                                                                                this.nameAscii = false;
                                                                                                iChar2_utf8 = iChar2_utf83;
                                                                                                i4 = i11;
                                                                                                break;
                                                                                            case 14:
                                                                                                iChar2_utf8 = char2_utf8(i10, bArr[i4], bArr[i4 + 1], i4);
                                                                                                i4 += 2;
                                                                                                this.nameAscii = false;
                                                                                                break;
                                                                                            default:
                                                                                                if ((iChar2_utf8 >> 3) == -2) {
                                                                                                    iChar2_utf8 = (((iChar2_utf8 << 18) ^ (bArr[i4] << b2)) ^ (bArr[i4 + 1] << 6)) ^ (bArr[i4 + 2] ^ 3678080);
                                                                                                    i4 += 3;
                                                                                                    this.nameAscii = false;
                                                                                                } else {
                                                                                                    throw new JSONException("malformed input around byte " + i4);
                                                                                                }
                                                                                                break;
                                                                                        }
                                                                                    }
                                                                                    if (iChar2_utf8 > 65535) {
                                                                                        j4 = (j4 ^ ((long) ((iChar2_utf8 >>> 10) + 55232))) * 1099511628211L;
                                                                                        iChar2_utf8 = (iChar2_utf8 & 1023) + 56320;
                                                                                    }
                                                                                    j4 = (j4 ^ ((long) iChar2_utf8)) * 1099511628211L;
                                                                                    if (i4 == i5) {
                                                                                        i2 = i4;
                                                                                        b = 26;
                                                                                    } else {
                                                                                        i2 = i4 + 1;
                                                                                        b = bArr[i4];
                                                                                    }
                                                                                    int i12 = i2;
                                                                                    iChar2_utf8 = b;
                                                                                    i4 = i12;
                                                                                    continue;
                                                                            }
                                                                            break;
                                                                    }
                                                                    break;
                                                            }
                                                        }
                                                        i8++;
                                                        b2 = 12;
                                                        b3 = 58;
                                                        z = true;
                                                    }
                                                    this.nameLength = i8;
                                                    this.nameEnd = iChar2_utf8 == 26 ? i4 : i4 - 1;
                                                    while (iChar2_utf8 <= 32 && ((1 << iChar2_utf8) & 4294981376L) != 0) {
                                                        if (i4 == i5) {
                                                            iChar2_utf8 = 26;
                                                        } else {
                                                            iChar2_utf8 = bArr[i4];
                                                            i4++;
                                                        }
                                                    }
                                                    i = 58;
                                                }
                                                if (iChar2_utf8 == i) {
                                                    if (i4 == i5) {
                                                        i3 = i4;
                                                        c = 26;
                                                    } else {
                                                        i3 = i4 + 1;
                                                        c = (char) bArr[i4];
                                                    }
                                                    iChar2_utf8 = c;
                                                    i4 = i3;
                                                    while (iChar2_utf8 <= 32 && ((1 << iChar2_utf8) & 4294981376L) != 0) {
                                                        if (i4 == i5) {
                                                            iChar2_utf8 = 26;
                                                        } else {
                                                            iChar2_utf8 = bArr[i4];
                                                            i4++;
                                                        }
                                                    }
                                                }
                                                this.offset = i4;
                                                this.f4403ch = (char) iChar2_utf8;
                                                return j4;
                                            }
                                            if (iChar2_utf82 < 0) {
                                                int i13 = iChar2_utf82 & 255;
                                                switch (i13 >> 4) {
                                                    case 12:
                                                    case 13:
                                                        int i14 = i4 + 1;
                                                        iChar2_utf82 = char2_utf8(i13, bArr[i4], i14);
                                                        i4 = i14;
                                                        break;
                                                    case 14:
                                                        iChar2_utf82 = char2_utf8(i13, bArr[i4], bArr[i4 + 1], i4);
                                                        i4 += 2;
                                                        break;
                                                    default:
                                                        if ((iChar2_utf82 >> 3) == -2) {
                                                            iChar2_utf82 = (((bArr[i4] << 12) ^ (iChar2_utf82 << 18)) ^ (bArr[i4 + 1] << 6)) ^ (3678080 ^ bArr[i4 + 2]);
                                                        } else {
                                                            throw new JSONException("malformed input around byte " + i4);
                                                        }
                                                        break;
                                                }
                                            }
                                            if (iChar2_utf82 <= 255 && i6 < 8 && (i6 != 0 || iChar2_utf82 != 0)) {
                                                byte b4 = (byte) iChar2_utf82;
                                                switch (i6) {
                                                    case 0:
                                                        j4 = b4;
                                                        break;
                                                    case 1:
                                                        j2 = b4 << 8;
                                                        j3 = 255;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 2:
                                                        j2 = b4 << 16;
                                                        j3 = 65535;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 3:
                                                        j2 = b4 << 24;
                                                        j3 = 16777215;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 4:
                                                        j2 = ((long) b4) << 32;
                                                        j3 = 4294967295L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 5:
                                                        j2 = ((long) b4) << 40;
                                                        j3 = 1099511627775L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 6:
                                                        j2 = ((long) b4) << 48;
                                                        j3 = 281474976710655L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 7:
                                                        j2 = ((long) b4) << 56;
                                                        j3 = 72057594037927935L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                }
                                                if (i4 == i5) {
                                                    iChar2_utf82 = 26;
                                                } else {
                                                    iChar2_utf82 = bArr[i4];
                                                    i4++;
                                                }
                                                i6++;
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
        j4 = 0;
        if (j4 == j) {
        }
        if (iChar2_utf8 == i) {
        }
        this.offset = i4;
        this.f4403ch = (char) iChar2_utf8;
        return j4;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:169:0x02af. Please report as an issue. */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:210:0x03bd -> B:203:0x03a3). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:207:0x03ac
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
    public long readFieldNameHashCode() {
        /*
            Method dump skipped, instruction units count: 1152
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readFieldNameHashCode():long");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x0173 -> B:71:0x015a). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:74:0x0167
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
    public long readValueHashCode() {
        /*
            Method dump skipped, instruction units count: 646
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readValueHashCode():long");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public long getNameHashCodeLCase() {
        char c;
        char c2;
        char c3;
        char c4;
        int i;
        int i2;
        char cChar1;
        int i3;
        char cChar4;
        int i4;
        int i5;
        long j;
        long j2;
        int i6 = this.nameBegin;
        byte[] bArr = this.bytes;
        int i7 = 0;
        long j3 = 0;
        while (true) {
            int i8 = this.end;
            c = 'A';
            c2 = '_';
            c3 = Typography.quote;
            c4 = ' ';
            if (i6 < i8) {
                int iChar4 = bArr[i6];
                if (iChar4 == 92) {
                    int i9 = i6 + 1;
                    int i10 = bArr[i9];
                    if (i10 == 117) {
                        int i11 = bArr[i6 + 2];
                        int i12 = bArr[i6 + 3];
                        int i13 = bArr[i6 + 4];
                        i6 += 5;
                        iChar4 = JSONReader.char4(i11, i12, i13, bArr[i6]);
                    } else if (i10 == 120) {
                        int i14 = bArr[i6 + 2];
                        i6 += 3;
                        iChar4 = JSONReader.char2(i14, bArr[i6]);
                    } else {
                        iChar4 = char1(i10);
                        i6 = i9;
                    }
                } else if (iChar4 == -61 || iChar4 == -62) {
                    i6++;
                    iChar4 = ((iChar4 & 31) << 6) | (bArr[i6] & '?');
                } else if (iChar4 == 34) {
                }
                if (i7 < 8 && iChar4 <= 255 && iChar4 >= 0 && (i7 != 0 || iChar4 != 0)) {
                    if ((iChar4 != 95 && iChar4 != 45 && iChar4 != 32) || (i5 = bArr[i6 + 1]) == 34 || i5 == 39 || i5 == iChar4) {
                        if (iChar4 >= 65 && iChar4 <= 90) {
                            iChar4 = (char) (iChar4 + 32);
                        }
                        switch (i7) {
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
                        i7++;
                    }
                    i6++;
                }
            }
        }
        i6 = this.nameBegin;
        j3 = 0;
        if (j3 != 0) {
            return j3;
        }
        long j4 = -3750763034362895579L;
        if (this.nameAscii && !this.nameEscape) {
            int i15 = this.nameBegin;
            while (i15 < this.nameEnd) {
                int i16 = bArr[i15];
                if (i16 >= c && i16 <= 90) {
                    i16 += 32;
                }
                if ((i16 != 95 && i16 != 45 && i16 != c4) || (i4 = bArr[i15 + 1]) == 34 || i4 == 39 || i4 == i16) {
                    j4 = (j4 ^ ((long) i16)) * 1099511628211L;
                }
                i15++;
                c4 = ' ';
                c = 'A';
            }
            return j4;
        }
        while (true) {
            int i17 = bArr[i6];
            if (i17 == 92) {
                int i18 = i6 + 1;
                int i19 = bArr[i18];
                if (i19 == 117) {
                    int i20 = bArr[i6 + 2];
                    int i21 = bArr[i6 + 3];
                    int i22 = bArr[i6 + 4];
                    i3 = i6 + 5;
                    cChar4 = JSONReader.char4(i20, i21, i22, bArr[i3]);
                } else if (i19 == 120) {
                    int i23 = bArr[i6 + 2];
                    i3 = i6 + 3;
                    cChar4 = JSONReader.char2(i23, bArr[i3]);
                } else {
                    cChar1 = char1(i19);
                    i2 = i18 + 1;
                }
                char c5 = cChar4;
                i18 = i3;
                cChar1 = c5;
                i2 = i18 + 1;
            } else {
                if (i17 == c3) {
                    return j4;
                }
                if (i17 >= 0) {
                    if (i17 >= 65 && i17 <= 90) {
                        i17 += 32;
                    }
                    i = i6 + 1;
                } else {
                    switch ((i17 & 255) >> 4) {
                        case 12:
                        case 13:
                            i17 = ((i17 & 31) << 6) | (bArr[i6 + 1] & '?');
                            i = i6 + 2;
                            break;
                        case 14:
                            i17 = ((i17 & 15) << 12) | ((bArr[i6 + 1] & '?') << 6) | (bArr[i6 + 2] & '?');
                            i = i6 + 3;
                            break;
                        default:
                            throw new JSONException("malformed input around byte " + i6);
                    }
                }
                int i24 = i17;
                i2 = i;
                cChar1 = i24 == true ? 1 : 0;
            }
            if (cChar1 != c2 && cChar1 != '-') {
                if (cChar1 != ' ') {
                    j4 = (((long) cChar1) ^ j4) * 1099511628211L;
                }
            }
            i6 = i2;
            c2 = '_';
            c3 = Typography.quote;
        }
    }

    public final String getLatin1String(int i, int i2) {
        if (JDKUtils.ANDROID_SDK_INT >= 34) {
            return new String(this.bytes, i, i2, StandardCharsets.ISO_8859_1);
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
            andSet[i3] = (char) (this.bytes[i + i3] & 255);
        }
        return new String(andSet, 0, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x011b A[FALL_THROUGH] */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getFieldName() {
        int i;
        byte[] bArr = this.bytes;
        int i2 = this.nameEnd;
        int i3 = this.nameBegin;
        int i4 = i2 - i3;
        if (!this.nameEscape) {
            return this.nameAscii ? getLatin1String(i3, i4) : new String(bArr, i3, i4, StandardCharsets.UTF_8);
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
            byte bChar4 = bArr[i5];
            if (bChar4 < 0) {
                switch ((bChar4 & 255) >> 4) {
                    case 12:
                    case 13:
                        byte b = bArr[i5 + 1];
                        if ((b & 192) != 128) {
                            throw new JSONException("malformed input around byte " + i5);
                        }
                        i = ((bChar4 & 31) << 6) | (b & InterfaceC5106c.f17082c);
                        i5 += 2;
                        break;
                        break;
                    case 14:
                        byte b2 = bArr[i5 + 1];
                        int i7 = i5 + 2;
                        byte b3 = bArr[i7];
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
                    byte b4 = (char) bArr[i8];
                    if (b4 == 34 || b4 == 58 || b4 == 64 || b4 == 92) {
                        i5 = i8;
                        bChar4 = b4;
                    } else if (b4 == 117) {
                        byte b5 = bArr[i5 + 2];
                        byte b6 = bArr[i5 + 3];
                        byte b7 = bArr[i5 + 4];
                        i5 += 5;
                        bChar4 = JSONReader.char4(b5, b6, b7, bArr[i5]);
                    } else if (b4 == 120) {
                        byte b8 = bArr[i5 + 2];
                        i5 += 3;
                        bChar4 = JSONReader.char2(b8, bArr[i5]);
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

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x009c -> B:38:0x0082). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:41:0x008d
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
            Method dump skipped, instruction units count: 1420
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readFieldName():java.lang.String");
    }

    /* JADX WARN: Path cross not found for [B:71:0x00b7, B:112:?], limit reached: 113 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063 A[LOOP:0: B:25:0x004c->B:35:0x0063, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x00d6 -> B:72:0x00b9). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:76:0x00cc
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
            Method dump skipped, instruction units count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readInt32Value():int");
    }

    /* JADX WARN: Path cross not found for [B:73:0x00b9, B:123:?], limit reached: 122 */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0061 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063 A[LOOP:0: B:25:0x004b->B:36:0x0063, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x00dc -> B:75:0x00bd). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:79:0x00d0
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
            Method dump skipped, instruction units count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readInt32():java.lang.Integer");
    }

    /* JADX WARN: Path cross not found for [B:73:0x00c3, B:119:?], limit reached: 120 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a A[LOOP:0: B:25:0x004a->B:36:0x006a, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x00e5 -> B:75:0x00c7). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:79:0x00d9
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
            Method dump skipped, instruction units count: 308
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readInt64Value():long");
    }

    /* JADX WARN: Path cross not found for [B:74:0x00c8, B:124:?], limit reached: 123 */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006b A[LOOP:0: B:25:0x004b->B:36:0x006b, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:84:0x00ea -> B:76:0x00cc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:80:0x00de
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
            Method dump skipped, instruction units count: 325
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readInt64():java.lang.Long");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0042 -> B:12:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x0037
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
            Method dump skipped, instruction units count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readDoubleValue():double");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0042 -> B:12:0x0030). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x0037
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
            Method dump skipped, instruction units count: 893
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readFloatValue():float");
    }

    public void readString0() {
        String str;
        int i;
        byte b = this.f4403ch;
        int i2 = this.offset;
        this.valueEscape = false;
        byte[] bArr = this.bytes;
        int i3 = i2;
        int i4 = 0;
        boolean z = true;
        while (true) {
            byte b2 = bArr[i3];
            char c = 'x';
            char c2 = 'u';
            if (b2 == 92) {
                this.valueEscape = true;
                byte b3 = bArr[i3 + 1];
                i3 += b3 != 117 ? b3 == 120 ? 4 : 2 : 6;
            } else if (b2 < 0) {
                switch ((b2 & 255) >> 4) {
                    case 12:
                    case 13:
                        i3 += 2;
                        break;
                    case 14:
                        i3 += 3;
                        break;
                    default:
                        if ((b2 >> 3) != -2) {
                            throw new JSONException("malformed input around byte " + i3);
                        }
                        i3 += 4;
                        i4++;
                        break;
                        break;
                }
                z = false;
            } else {
                if (b2 == b) {
                    if (this.valueEscape) {
                        char[] cArr = new char[i4];
                        int i5 = 0;
                        while (true) {
                            byte b4 = bArr[i2];
                            if (b4 == 92) {
                                int i6 = i2 + 1;
                                char cChar4 = bArr[i6];
                                if (cChar4 != '\"' && cChar4 != '\\') {
                                    if (cChar4 == c2) {
                                        byte b5 = bArr[i2 + 2];
                                        byte b6 = bArr[i2 + 3];
                                        byte b7 = bArr[i2 + 4];
                                        i = i2 + 5;
                                        cChar4 = JSONReader.char4(b5, b6, b7, bArr[i]);
                                    } else if (cChar4 == c) {
                                        byte b8 = bArr[i2 + 2];
                                        i = i2 + 3;
                                        cChar4 = JSONReader.char2(b8, bArr[i]);
                                    } else {
                                        cChar4 = char1(cChar4);
                                    }
                                    i6 = i;
                                }
                                cArr[i5] = cChar4;
                                i2 = i6 + 1;
                            } else if (b4 == 34) {
                                str = new String(cArr);
                                i3 = i2;
                            } else if (b4 >= 0) {
                                cArr[i5] = (char) b4;
                                i2++;
                            } else {
                                switch ((b4 & 255) >> 4) {
                                    case 12:
                                    case 13:
                                        int i7 = i2 + 1;
                                        i2 += 2;
                                        cArr[i5] = (char) (((b4 & 31) << 6) | (bArr[i7] & InterfaceC5106c.f17082c));
                                        break;
                                    case 14:
                                        int i8 = i2 + 2;
                                        byte b9 = bArr[i2 + 1];
                                        i2 += 3;
                                        cArr[i5] = (char) (((b4 & 15) << 12) | ((b9 & InterfaceC5106c.f17082c) << 6) | (bArr[i8] & InterfaceC5106c.f17082c));
                                        break;
                                    default:
                                        if ((b4 >> 3) != -2) {
                                            throw new JSONException("malformed input around byte " + i2);
                                        }
                                        byte b10 = bArr[i2 + 1];
                                        int i9 = i2 + 3;
                                        byte b11 = bArr[i2 + 2];
                                        i2 += 4;
                                        byte b12 = bArr[i9];
                                        int i10 = (((b4 << 18) ^ (b10 << 12)) ^ (b11 << 6)) ^ (b12 ^ 3678080);
                                        if ((b10 & 192) == 128 && (b11 & 192) == 128 && (b12 & 192) == 128 && i10 >= 65536 && i10 < 1114112) {
                                            int i11 = i5 + 1;
                                            cArr[i5] = (char) ((i10 >>> 10) + 55232);
                                            cArr[i11] = (char) ((i10 & 1023) + 56320);
                                            i5 = i11;
                                        }
                                        break;
                                        break;
                                }
                            }
                            i5++;
                            c = 'x';
                            c2 = 'u';
                        }
                        throw new JSONException("malformed input around byte " + i2);
                    }
                    if (z) {
                        int i12 = this.offset;
                        str = getLatin1String(i12, i3 - i12);
                    } else {
                        int i13 = this.offset;
                        str = new String(bArr, i13, i3 - i13, StandardCharsets.UTF_8);
                    }
                    int i14 = i3 + 1;
                    byte b13 = bArr[i14];
                    while (b13 <= 32 && ((1 << b13) & 4294981376L) != 0) {
                        i14++;
                        b13 = bArr[i14];
                    }
                    this.comma = b13 == 44;
                    this.offset = i14 + 1;
                    if (b13 == 44) {
                        next();
                    } else {
                        this.f4403ch = (char) b13;
                    }
                    this.stringValue = str;
                    return;
                }
                i3++;
            }
            i4++;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0063 -> B:26:0x0048). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x0087 -> B:41:0x0076). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:29:0x0058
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
            r15 = this;
            char r0 = r15.f4403ch
            r1 = 34
            r2 = 0
            r4 = 1
            if (r0 == r1) goto L23
            r1 = 39
            if (r0 == r1) goto L23
            com.alibaba.fastjson2.JSONReader$Context r0 = r15.context
            long r0 = r0.features
            com.alibaba.fastjson2.JSONReader$Feature r5 = com.alibaba.fastjson2.JSONReader.Feature.AllowUnQuotedFieldNames
            long r5 = r5.mask
            long r0 = r0 & r5
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto L1e
            r15.readFieldNameHashCodeUnquote()
            return r4
        L1e:
            com.alibaba.fastjson2.JSONException r0 = r15.notSupportName()
            throw r0
        L23:
            int r1 = r15.offset
            byte[] r5 = r15.bytes
        L27:
            int r6 = r1 + 1
            r7 = r5[r1]
            r8 = 92
            if (r7 != r8) goto L40
            r1 = r5[r6]
            r7 = 117(0x75, float:1.64E-43)
            if (r1 != r7) goto L37
            r1 = 5
            goto L3e
        L37:
            r7 = 120(0x78, float:1.68E-43)
            if (r1 != r7) goto L3d
            r1 = 3
            goto L3e
        L3d:
            r1 = r4
        L3e:
            int r1 = r1 + r6
            goto L27
        L40:
            if (r7 != r0) goto L9d
            int r0 = r15.end
            r7 = 26
            if (r6 != r0) goto L4a
        L48:
            r0 = r7
            goto L4f
        L4a:
            int r1 = r1 + 2
            r0 = r5[r6]
            r6 = r1
        L4f:
            r8 = 4294981376(0x100003700, double:2.1220027474E-314)
            r10 = 1
            r1 = 32
            if (r0 > r1) goto L6d
            long r12 = r10 << r0
            long r12 = r12 & r8
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L6d
            int r0 = r15.end
            if (r6 != r0) goto L66
            goto L48
        L66:
            int r0 = r6 + 1
            r1 = r5[r6]
            r6 = r0
            r0 = r1
            goto L4f
        L6d:
            r12 = 58
            if (r0 != r12) goto L98
            int r0 = r15.end
            if (r6 != r0) goto L78
            r0 = r6
        L76:
            r6 = r7
            goto L7c
        L78:
            int r0 = r6 + 1
            r6 = r5[r6]
        L7c:
            if (r6 > r1) goto L92
            long r12 = r10 << r6
            long r12 = r12 & r8
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 == 0) goto L92
            int r6 = r15.end
            if (r0 != r6) goto L8a
            goto L76
        L8a:
            int r6 = r0 + 1
            r0 = r5[r0]
            r14 = r6
            r6 = r0
            r0 = r14
            goto L7c
        L92:
            r15.offset = r0
            char r0 = (char) r6
            r15.f4403ch = r0
            return r4
        L98:
            com.alibaba.fastjson2.JSONException r0 = com.alibaba.fastjson2.JSONReader.syntaxError(r0)
            throw r0
        L9d:
            r1 = r6
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.skipName():boolean");
    }

    /* JADX WARN: Path cross not found for [B:178:0x0204, B:6:0x0017], limit reached: 243 */
    /* JADX WARN: Path cross not found for [B:97:0x0124, B:16:0x0035], limit reached: 243 */
    /* JADX WARN: Path cross not found for [B:97:0x0124, B:8:0x0023], limit reached: 243 */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0285  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:171:0x01ef -> B:195:0x0233). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:199:0x0246 -> B:25:0x004d). Please report as a decompilation issue!!! */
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
        byte[] bArr = this.bytes;
        byte b3 = this.f4403ch;
        int i5 = this.offset;
        int i6 = this.end;
        this.comma = false;
        if (b3 == 34 || b3 == 39) {
            i = i5 + 1;
            byte b4 = bArr[i5];
            while (true) {
                if (b4 == 92) {
                    int i7 = i + 1;
                    byte b5 = bArr[i];
                    if (b5 == 117) {
                        i7 = i + 5;
                    } else if (b5 == 120) {
                        i7 = i + 3;
                    } else if (b5 != 92 && b5 != 34) {
                        char1(b5);
                    }
                    i = i7 + 1;
                    b4 = bArr[i7];
                } else {
                    if (b4 == b3) {
                        break;
                    }
                    int i8 = i + 1;
                    byte b6 = bArr[i];
                    i = i8;
                    b4 = b6;
                }
            }
            if (i != i6) {
                i2 = i + 1;
                b = bArr[i];
                byte b7 = b;
                i5 = i2;
                b3 = b7;
                if (b3 <= 32 || ((1 << b3) & 4294981376L) == 0) {
                    if (b3 == 44) {
                        this.comma = true;
                        if (i5 == i6) {
                            i3 = i5;
                            b2 = 26;
                        } else {
                            i3 = i5 + 1;
                            b2 = bArr[i5];
                        }
                        while (true) {
                            byte b8 = b2;
                            i5 = i3;
                            b3 = b8;
                            while (b3 <= 32 && ((1 << b3) & 4294981376L) != 0) {
                                if (i5 == i6) {
                                    b3 = 26;
                                }
                            }
                            i3 = i5 + 1;
                            b2 = bArr[i5];
                        }
                    }
                    if (this.comma && b3 != 26 && b3 != 125 && b3 != 93 && b3 != 26) {
                        throw error(i5, b3);
                    }
                    this.f4403ch = (char) b3;
                    this.offset = i5;
                }
                if (i5 != i6) {
                    i2 = i5 + 1;
                    b = bArr[i5];
                    byte b72 = b;
                    i5 = i2;
                    b3 = b72;
                    if (b3 <= 32) {
                    }
                    if (b3 == 44) {
                    }
                    if (this.comma) {
                    }
                    this.f4403ch = (char) b3;
                    this.offset = i5;
                }
                b3 = 26;
                if (b3 <= 32) {
                }
                if (b3 == 44) {
                }
                if (this.comma) {
                }
                this.f4403ch = (char) b3;
                this.offset = i5;
            }
            i5 = i;
            b3 = 26;
            if (b3 <= 32) {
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
                                        int i9 = 0;
                                        while (this.f4403ch != ']') {
                                            if (i9 != 0 && !this.comma) {
                                                throw valueError();
                                            }
                                            this.comma = false;
                                            skipValue();
                                            i9++;
                                        }
                                        this.comma = false;
                                        i4 = this.offset;
                                        if (i4 != i6) {
                                            i5 = i4 + 1;
                                            b3 = bArr[i4];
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
                                        if (i4 != i6) {
                                            i5 = i4 + 1;
                                            b3 = bArr[i4];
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
                        if (i > i6) {
                            throw error(i5, b3);
                        }
                        if (bArr[i5] != 114 || bArr[i5 + 1] != 117 || bArr[i5 + 2] != 101) {
                            throw error(i5, b3);
                        }
                        if (i != i6) {
                            i5 += 4;
                            b3 = bArr[i];
                        }
                        i5 = i;
                        b3 = 26;
                    }
                } else {
                    i = i5 + 3;
                    if (i > i6) {
                        throw error(i5, b3);
                    }
                    if (bArr[i5] != 117 || bArr[i5 + 1] != 108 || bArr[i5 + 2] != 108) {
                        throw error(i5, b3);
                    }
                    if (i != i6) {
                        i5 += 4;
                        b3 = bArr[i];
                    }
                    i5 = i;
                    b3 = 26;
                }
            } else {
                i = i5 + 4;
                if (i > i6) {
                    throw error(i5, b3);
                }
                if (bArr[i5] != 97 || bArr[i5 + 1] != 108 || bArr[i5 + 2] != 115 || bArr[i5 + 3] != 101) {
                    throw error(i5, b3);
                }
                if (i != i6) {
                    i5 += 5;
                    b3 = bArr[i];
                }
                i5 = i;
                b3 = 26;
            }
            if (b3 <= 32) {
            }
            if (b3 == 44) {
            }
            if (this.comma) {
            }
            this.f4403ch = (char) b3;
            this.offset = i5;
        }
        if (b3 == 45 || b3 == 43) {
            if (i5 < i6) {
                int i10 = i5 + 1;
                byte b9 = bArr[i5];
                i5 = i10;
                b3 = b9;
            } else {
                throw JSONReader.numberError(i5, b3);
            }
        }
        if ((b3 == 46) || b3 < 48 || b3 > 57) {
            z = false;
        } else {
            do {
                if (i5 == i6) {
                    b3 = 26;
                } else {
                    int i11 = i5 + 1;
                    byte b10 = bArr[i5];
                    i5 = i11;
                    b3 = b10;
                }
                if (b3 >= 48) {
                }
                z = true;
            } while (b3 <= 57);
            z = true;
        }
        if (z && (b3 == 76 || b3 == 70 || b3 == 68 || b3 == 66 || b3 == 83)) {
            int i12 = i5 + 1;
            byte b11 = bArr[i5];
            i5 = i12;
            b3 = b11;
        }
        if (b3 == 46) {
            if (i5 == i6) {
                b3 = 26;
            } else {
                int i13 = i5 + 1;
                byte b12 = bArr[i5];
                i5 = i13;
                b3 = b12;
            }
            if (b3 >= 48 && b3 <= 57) {
                do {
                    if (i5 == i6) {
                        b3 = 26;
                    } else {
                        int i14 = i5 + 1;
                        byte b13 = bArr[i5];
                        i5 = i14;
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
            int i15 = i5 + 1;
            byte b14 = bArr[i5];
            if (b14 != 43 && b14 != 45) {
                z3 = false;
            } else if (i15 < i6) {
                b14 = bArr[i15];
                i15 = i5 + 2;
                z3 = true;
            } else {
                throw JSONReader.numberError(i15, b14);
            }
            if (b14 >= 48 && b14 <= 57) {
                while (true) {
                    if (i15 == i6) {
                        i5 = i15;
                        b3 = 26;
                    } else {
                        i5 = i15 + 1;
                        b3 = bArr[i15];
                    }
                    if (b3 >= 48 && b3 <= 57) {
                        i15 = i5;
                    }
                }
            } else {
                if (z3) {
                    throw JSONReader.numberError(i15, b14);
                }
                i5 = i15;
                b3 = b14;
            }
        }
        if (b3 == 76 || b3 == 70 || b3 == 68 || b3 == 66 || b3 == 83) {
            if (i5 != i6) {
                i2 = i5 + 1;
                b = bArr[i5];
                byte b722 = b;
                i5 = i2;
                b3 = b722;
            }
            b3 = 26;
        }
        if (b3 <= 32) {
        }
        if (b3 == 44) {
        }
        if (this.comma) {
        }
        this.f4403ch = (char) b3;
        this.offset = i5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0095, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r6);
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
        byte[] bArr = this.bytes;
        int i = this.nameBegin;
        int i2 = this.nameEnd - i;
        if (!this.nameEscape) {
            if (this.nameAscii) {
                return getLatin1String(i, i2);
            }
            return new String(bArr, i, i2, StandardCharsets.UTF_8);
        }
        char[] cArr = new char[this.nameLength];
        int i3 = 0;
        while (true) {
            byte bChar4 = bArr[i];
            if (bChar4 < 0) {
                int i4 = bChar4 & 255;
                switch (i4 >> 4) {
                    case 12:
                    case 13:
                        byte b = bArr[i + 1];
                        if ((b & 192) != 128) {
                            throw new JSONException("malformed input around byte " + i);
                        }
                        i4 = (b & InterfaceC5106c.f17082c) | ((bChar4 & 31) << 6);
                        i += 2;
                        cArr[i3] = (char) i4;
                        break;
                        break;
                    case 14:
                        byte b2 = bArr[i + 1];
                        int i5 = i + 2;
                        byte b3 = bArr[i5];
                        if ((b2 & 192) == 128 && (b3 & 192) == 128) {
                            i4 = (b3 & InterfaceC5106c.f17082c) | ((bChar4 & 15) << 12) | ((b2 & InterfaceC5106c.f17082c) << 6);
                            i += 3;
                            cArr[i3] = (char) i4;
                        }
                        break;
                    default:
                        if ((bChar4 >> 3) == -2) {
                            byte b4 = bArr[i + 1];
                            byte b5 = bArr[i + 2];
                            byte b6 = bArr[i + 3];
                            i += 4;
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
                    byte b7 = (char) bArr[i8];
                    if (b7 == 34 || b7 == 92) {
                        i = i8;
                        bChar4 = b7;
                    } else if (b7 == 117) {
                        byte b8 = bArr[i + 2];
                        byte b9 = bArr[i + 3];
                        byte b10 = bArr[i + 4];
                        i += 5;
                        bChar4 = JSONReader.char4(b8, b9, b10, bArr[i]);
                    } else if (b7 == 120) {
                        byte b11 = bArr[i + 2];
                        i += 3;
                        bChar4 = JSONReader.char2(b11, bArr[i]);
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
        if (i2 >= this.end) {
            throw new JSONException(info());
        }
        byte[] bArr = this.bytes;
        byte b2 = bArr[i];
        if (b2 == 42) {
            z = true;
        } else if (b2 != 47) {
            return;
        } else {
            z = false;
        }
        int i3 = i + 2;
        byte b3 = bArr[i2];
        while (true) {
            if (z) {
                if (b3 == 42 && i3 <= this.end && bArr[i3] == 47) {
                    i3++;
                }
            } else {
                z2 = b3 == 10;
            }
            b = 26;
            if (z2) {
                if (i3 < this.end) {
                    byte b4 = bArr[i3];
                    while (b4 <= 32 && ((1 << b4) & 4294981376L) != 0) {
                        i3++;
                        if (i3 >= this.end) {
                            break;
                        } else {
                            b4 = bArr[i3];
                        }
                    }
                    b = b4;
                    i3++;
                }
            } else {
                if (i3 >= this.end) {
                    break;
                }
                b3 = bArr[i3];
                i3++;
            }
        }
        this.f4403ch = (char) b;
        this.offset = i3;
        if (b == 47) {
            skipComment();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:100:0x0197 -> B:94:0x017d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:97:0x018d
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
            Method dump skipped, instruction units count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readString():java.lang.String");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0050 -> B:11:0x003f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x0046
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
            Method dump skipped, instruction units count: 841
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readNumber0():void");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final boolean readIfNull() {
        int i;
        byte b;
        byte[] bArr = this.bytes;
        char c = this.f4403ch;
        int i2 = this.offset;
        if (c != 'n' || bArr[i2] != 117 || bArr[i2 + 1] != 108 || bArr[i2 + 2] != 108) {
            return false;
        }
        int i3 = i2 + 3;
        byte b2 = i3 == this.end ? (byte) 26 : (char) bArr[i3];
        int i4 = i2 + 4;
        while (b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
            if (i4 == this.end) {
                b2 = 26;
            } else {
                int i5 = i4 + 1;
                byte b3 = bArr[i4];
                i4 = i5;
                b2 = b3;
            }
        }
        boolean z = b2 == 44;
        this.comma = z;
        if (z) {
            if (i4 == this.end) {
                i = i4;
                b = 26;
            } else {
                i = i4 + 1;
                b = (char) bArr[i4];
            }
            loop1: while (true) {
                byte b4 = b;
                i4 = i;
                b2 = b4;
                while (b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
                    if (i4 == this.end) {
                        b2 = 26;
                    }
                }
                i = i4 + 1;
                b = bArr[i4];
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
        int i;
        return this.f4403ch == 'n' && (i = this.offset) < this.end && this.bytes[i] == 117;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x005b -> B:23:0x004b). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x009c -> B:44:0x008c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:25:0x0050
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
            Method dump skipped, instruction units count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readNullOrNewDate():java.util.Date");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final boolean nextIfNull() {
        if (this.f4403ch != 'n') {
            return false;
        }
        int i = this.offset;
        if (i + 2 >= this.end || this.bytes[i] != 117) {
            return false;
        }
        readNull();
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x003d -> B:11:0x0021). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x0032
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
            r14 = this;
            byte[] r0 = r14.bytes
            int r1 = r14.offset
            r2 = r0[r1]
            r3 = 117(0x75, float:1.64E-43)
            if (r2 != r3) goto L7b
            int r2 = r1 + 1
            r2 = r0[r2]
            r3 = 108(0x6c, float:1.51E-43)
            if (r2 != r3) goto L7b
            int r2 = r1 + 2
            r2 = r0[r2]
            if (r2 != r3) goto L7b
            int r2 = r1 + 3
            int r3 = r14.end
            r4 = 26
            if (r2 != r3) goto L23
            r1 = r2
        L21:
            r2 = r4
            goto L27
        L23:
            int r1 = r1 + 4
            r2 = r0[r2]
        L27:
            r5 = 0
            r7 = 4294981376(0x100003700, double:2.1220027474E-314)
            r9 = 1
            r3 = 32
            if (r2 > r3) goto L48
            long r11 = r9 << r2
            long r11 = r11 & r7
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 == 0) goto L48
            int r2 = r14.end
            if (r1 < r2) goto L40
            goto L21
        L40:
            int r2 = r1 + 1
            r1 = r0[r1]
            r13 = r2
            r2 = r1
            r1 = r13
            goto L27
        L48:
            r11 = 44
            if (r2 != r11) goto L4e
            r11 = 1
            goto L4f
        L4e:
            r11 = 0
        L4f:
            r14.comma = r11
            if (r11 == 0) goto L75
            int r2 = r14.end
            if (r1 < r2) goto L5a
            r2 = r1
            r1 = r4
            goto L5e
        L5a:
            int r2 = r1 + 1
            r1 = r0[r1]
        L5e:
            r13 = r2
            r2 = r1
            r1 = r13
        L61:
            if (r2 > r3) goto L75
            long r11 = r9 << r2
            long r11 = r11 & r7
            int r11 = (r11 > r5 ? 1 : (r11 == r5 ? 0 : -1))
            if (r11 == 0) goto L75
            int r2 = r14.end
            if (r1 < r2) goto L70
            r2 = r4
            goto L61
        L70:
            int r2 = r1 + 1
            r1 = r0[r1]
            goto L5e
        L75:
            char r0 = (char) r2
            r14.f4403ch = r0
            r14.offset = r1
            return
        L7b:
            com.alibaba.fastjson2.JSONException r0 = new com.alibaba.fastjson2.JSONException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "json syntax error, not match null"
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readNull():void");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final int getStringLength() {
        int i;
        byte b = this.f4403ch;
        if (b != 34 && b != 39) {
            throw new JSONException("date only support string input");
        }
        int i2 = this.offset;
        byte[] bArr = this.bytes;
        int i3 = i2 + 8;
        if (i3 >= this.end || i3 >= bArr.length || bArr[i2] == b || bArr[i2 + 1] == b || bArr[i2 + 2] == b || bArr[i2 + 3] == b || bArr[i2 + 4] == b || bArr[i2 + 5] == b || bArr[i2 + 6] == b || bArr[i2 + 7] == b) {
            i = 0;
        } else {
            i = 8;
            i2 = i3;
        }
        while (i2 < this.end && bArr[i2] != b) {
            i2++;
            i++;
        }
        return i;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ZonedDateTime readZonedDateTimeX(int i) {
        ZonedDateTime zonedDateTime;
        if (!isString()) {
            throw new JSONException("date only support string input");
        }
        if (i < 19) {
            return null;
        }
        if (i == 30) {
            byte[] bArr = this.bytes;
            int i2 = this.offset;
            if (bArr[i2 + 29] == 90) {
                zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime29(bArr, i2), ZoneId.UTC);
            } else if (i == 29) {
                byte[] bArr2 = this.bytes;
                int i3 = this.offset;
                if (bArr2[i3 + 28] == 90) {
                    zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime28(bArr2, i3), ZoneId.UTC);
                } else if (i == 28) {
                    byte[] bArr3 = this.bytes;
                    int i4 = this.offset;
                    if (bArr3[i4 + 27] == 90) {
                        zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime27(bArr3, i4), ZoneId.UTC);
                    } else if (i == 27) {
                        byte[] bArr4 = this.bytes;
                        int i5 = this.offset;
                        if (bArr4[i5 + 26] == 90) {
                            zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime26(bArr4, i5), ZoneId.UTC);
                        } else {
                            zonedDateTime = DateUtils.parseZonedDateTime(this.bytes, this.offset, i, this.context.zoneId);
                        }
                    }
                }
            }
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
            LocalDate localDate8 = DateUtils.parseLocalDate8(this.bytes, this.offset);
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
            LocalDate localDate9 = DateUtils.parseLocalDate9(this.bytes, this.offset);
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
            LocalDate localDate10 = DateUtils.parseLocalDate10(this.bytes, this.offset);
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
        LocalDate localDate11 = DateUtils.parseLocalDate11(this.bytes, this.offset);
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
        LocalDateTime localDateTime17 = DateUtils.parseLocalDateTime17(this.bytes, this.offset);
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
        LocalDateTime localDateTime12 = DateUtils.parseLocalDateTime12(this.bytes, this.offset);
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
        LocalDateTime localDateTime14 = DateUtils.parseLocalDateTime14(this.bytes, this.offset);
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
        LocalDateTime localDateTime16 = DateUtils.parseLocalDateTime16(this.bytes, this.offset);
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
        LocalDateTime localDateTime18 = DateUtils.parseLocalDateTime18(this.bytes, this.offset);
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
        LocalDateTime localDateTime19 = DateUtils.parseLocalDateTime19(this.bytes, this.offset);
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
        LocalDateTime localDateTime20 = DateUtils.parseLocalDateTime20(this.bytes, this.offset);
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
        int i = this.offset;
        if (i + 18 >= this.end) {
            this.wasNull = true;
            return 0L;
        }
        long millis19 = DateUtils.parseMillis19(this.bytes, i, this.context.zoneId);
        byte[] bArr = this.bytes;
        int i2 = this.offset;
        if (bArr[i2 + 19] != b) {
            throw new JSONException(info("illegal date input"));
        }
        this.offset = i2 + 20;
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
        LocalDateTime localDateTimeX = DateUtils.parseLocalDateTimeX(this.bytes, this.offset, i);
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

    /* JADX WARN: Path cross not found for [B:195:0x029e, B:246:?], limit reached: 249 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x02c3 -> B:197:0x02a2). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:202:0x02b6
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
            Method dump skipped, instruction units count: 782
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readBigDecimal():java.math.BigDecimal");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:67:0x0114 -> B:61:0x00fc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:63:0x0102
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
            Method dump skipped, instruction units count: 329
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readUUID():java.util.UUID");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0059 -> B:24:0x003d). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:27:0x004e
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
    public boolean nextIfNullOrEmptyString() {
        /*
            r18 = this;
            r0 = r18
            char r1 = r0.f4403ch
            int r2 = r0.end
            int r3 = r0.offset
            byte[] r4 = r0.bytes
            r5 = 110(0x6e, float:1.54E-43)
            r6 = 0
            r7 = 1
            if (r1 != r5) goto L29
            int r5 = r3 + 2
            if (r5 >= r2) goto L29
            r8 = r4[r3]
            r9 = 117(0x75, float:1.64E-43)
            if (r8 != r9) goto L29
            int r8 = r3 + 1
            r8 = r4[r8]
            r9 = 108(0x6c, float:1.51E-43)
            if (r8 != r9) goto L29
            r5 = r4[r5]
            if (r5 != r9) goto L29
            int r3 = r3 + 3
            goto L38
        L29:
            r5 = 34
            if (r1 == r5) goto L31
            r5 = 39
            if (r1 != r5) goto L9b
        L31:
            if (r3 >= r2) goto L9b
            r5 = r4[r3]
            if (r5 != r1) goto L9b
            int r3 = r3 + r7
        L38:
            r1 = 26
            if (r3 != r2) goto L3f
            r5 = r3
        L3d:
            r3 = r1
            goto L43
        L3f:
            int r5 = r3 + 1
            r3 = r4[r3]
        L43:
            r8 = 0
            r10 = 4294981376(0x100003700, double:2.1220027474E-314)
            r12 = 1
            r14 = 32
            if (r3 < 0) goto L66
            if (r3 > r14) goto L66
            long r15 = r12 << r3
            long r15 = r15 & r10
            int r15 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            if (r15 == 0) goto L66
            if (r5 != r2) goto L5c
            goto L3d
        L5c:
            int r3 = r5 + 1
            r5 = r4[r5]
            r17 = r5
            r5 = r3
            r3 = r17
            goto L43
        L66:
            r15 = 44
            if (r3 != r15) goto L6b
            r6 = r7
        L6b:
            r0.comma = r6
            if (r6 == 0) goto L7c
            if (r5 != r2) goto L73
        L71:
            r3 = r1
            goto L7c
        L73:
            int r3 = r5 + 1
            r5 = r4[r5]
        L77:
            r17 = r5
            r5 = r3
            r3 = r17
        L7c:
            if (r3 < 0) goto L8f
            if (r3 > r14) goto L8f
            long r15 = r12 << r3
            long r15 = r15 & r10
            int r6 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            if (r6 == 0) goto L8f
            if (r5 != r2) goto L8a
            goto L71
        L8a:
            int r3 = r5 + 1
            r5 = r4[r5]
            goto L77
        L8f:
            if (r3 >= 0) goto L95
            r0.char_utf8(r3, r5)
            return r7
        L95:
            r0.offset = r5
            char r1 = (char) r3
            r0.f4403ch = r1
            return r7
        L9b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.nextIfNullOrEmptyString():boolean");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0047 -> B:18:0x002b). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:21:0x0034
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
    public final boolean nextIfMatchIdent(char r6, char r7, char r8, char r9, char r10) {
        /*
            r5 = this;
            char r0 = r5.f4403ch
            r1 = 0
            if (r0 == r6) goto L6
            return r1
        L6:
            byte[] r6 = r5.bytes
            int r0 = r5.offset
            int r2 = r0 + 4
            int r3 = r5.end
            if (r2 > r3) goto L79
            r4 = r6[r0]
            if (r4 != r7) goto L79
            int r7 = r0 + 1
            r7 = r6[r7]
            if (r7 != r8) goto L79
            int r7 = r0 + 2
            r7 = r6[r7]
            if (r7 != r9) goto L79
            int r7 = r0 + 3
            r7 = r6[r7]
            if (r7 == r10) goto L27
            goto L79
        L27:
            r7 = 26
            if (r2 != r3) goto L2d
        L2b:
            r8 = r7
            goto L32
        L2d:
            int r0 = r0 + 5
            r8 = r6[r2]
            r2 = r0
        L32:
            r9 = 32
            if (r8 > r9) goto L51
            r9 = 1
            long r9 = r9 << r8
            r3 = 4294981376(0x100003700, double:2.1220027474E-314)
            long r9 = r9 & r3
            r3 = 0
            int r9 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r9 == 0) goto L51
            int r8 = r5.end
            if (r2 != r8) goto L4a
            goto L2b
        L4a:
            int r8 = r2 + 1
            r9 = r6[r2]
            r2 = r8
            r8 = r9
            goto L32
        L51:
            int r6 = r5.offset
            int r6 = r6 + 5
            if (r2 != r6) goto L72
            if (r8 == r7) goto L72
            r6 = 40
            if (r8 == r6) goto L72
            r6 = 91
            if (r8 == r6) goto L72
            r6 = 93
            if (r8 == r6) goto L72
            r6 = 41
            if (r8 == r6) goto L72
            r6 = 58
            if (r8 == r6) goto L72
            r6 = 44
            if (r8 == r6) goto L72
            return r1
        L72:
            r5.offset = r2
            char r6 = (char) r8
            r5.f4403ch = r6
            r6 = 1
            return r6
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.nextIfMatchIdent(char, char, char, char, char):boolean");
    }

    /* JADX WARN: Path cross not found for [B:22:0x004e, B:23:0x0050], limit reached: 101 */
    /* JADX WARN: Path cross not found for [B:23:0x0050, B:22:0x004e], limit reached: 101 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004e A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x005a -> B:18:0x0042). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x00f5 -> B:67:0x00d4). Please report as a decompilation issue!!! */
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
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readHex():byte[]");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isReference() {
        int i;
        int i2;
        int i3;
        byte[] bArr = this.bytes;
        char c = this.f4403ch;
        int i4 = this.offset;
        if (c != '{' || i4 == this.end) {
            return false;
        }
        byte b = bArr[i4];
        while (b >= 0 && b <= 32 && ((1 << b) & 4294981376L) != 0) {
            i4++;
            if (i4 >= this.end) {
                return false;
            }
            b = bArr[i4];
        }
        if (b == 34 || b == 39) {
            int i5 = this.offset + 5;
            int i6 = this.end;
            if (i5 < i6 && bArr[i4 + 1] == 36 && bArr[i4 + 2] == 114 && bArr[i4 + 3] == 101 && bArr[i4 + 4] == 102 && bArr[i4 + 5] == b && (i = i4 + 6) < i6) {
                byte b2 = bArr[i];
                while (b2 >= 0 && b2 <= 32 && ((1 << b2) & 4294981376L) != 0) {
                    i++;
                    if (i >= this.end) {
                        return false;
                    }
                    b2 = bArr[i];
                }
                if (b2 == 58 && (i2 = i + 1) < this.end) {
                    byte b3 = bArr[i2];
                    while (b3 >= 0 && b3 <= 32 && ((1 << b3) & 4294981376L) != 0) {
                        i2++;
                        if (i2 >= this.end) {
                            return false;
                        }
                        b3 = bArr[i2];
                    }
                    if (b3 == b && ((i3 = i2 + 1) >= this.end || bArr[i3] != 35)) {
                        this.referenceBegin = i2;
                        return true;
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0059 -> B:20:0x0048). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:22:0x004e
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
            r15 = this;
            int r0 = r15.referenceBegin
            int r1 = r15.end
            if (r0 != r1) goto L8
            r0 = 0
            return r0
        L8:
            byte[] r1 = r15.bytes
            int r2 = r0 + 1
            r15.offset = r2
            r0 = r1[r0]
            char r0 = (char) r0
            r15.f4403ch = r0
            java.lang.String r0 = r15.readString()
            char r2 = r15.f4403ch
            int r3 = r15.offset
        L1b:
            r4 = 0
            r6 = 4294981376(0x100003700, double:2.1220027474E-314)
            r8 = 1
            r10 = 32
            r11 = 26
            if (r2 > r10) goto L3f
            long r12 = r8 << r2
            long r12 = r12 & r6
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L3f
            int r2 = r15.end
            if (r3 != r2) goto L37
            r2 = r11
            goto L1b
        L37:
            int r2 = r3 + 1
            r3 = r1[r3]
            r14 = r3
            r3 = r2
            r2 = r14
            goto L1b
        L3f:
            r12 = 125(0x7d, float:1.75E-43)
            if (r2 != r12) goto L97
            int r2 = r15.end
            if (r3 != r2) goto L4a
            r2 = r3
        L48:
            r3 = r11
            goto L4e
        L4a:
            int r2 = r3 + 1
            r3 = r1[r3]
        L4e:
            if (r3 > r10) goto L64
            long r12 = r8 << r3
            long r12 = r12 & r6
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L64
            int r3 = r15.end
            if (r2 != r3) goto L5c
            goto L48
        L5c:
            int r3 = r2 + 1
            r2 = r1[r2]
            r14 = r3
            r3 = r2
            r2 = r14
            goto L4e
        L64:
            r12 = 44
            if (r3 != r12) goto L6a
            r12 = 1
            goto L6b
        L6a:
            r12 = 0
        L6b:
            r15.comma = r12
            if (r12 == 0) goto L91
            int r3 = r15.end
            if (r2 != r3) goto L76
            r3 = r2
            r2 = r11
            goto L7a
        L76:
            int r3 = r2 + 1
            r2 = r1[r2]
        L7a:
            r14 = r3
            r3 = r2
            r2 = r14
        L7d:
            if (r3 > r10) goto L91
            long r12 = r8 << r3
            long r12 = r12 & r6
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L91
            int r3 = r15.end
            if (r2 != r3) goto L8c
            r3 = r11
            goto L7d
        L8c:
            int r3 = r2 + 1
            r2 = r1[r2]
            goto L7a
        L91:
            char r1 = (char) r3
            r15.f4403ch = r1
            r15.offset = r2
            return r0
        L97:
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
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readReference():java.lang.String");
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x00f6 -> B:71:0x00db). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0122 -> B:88:0x0110). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:74:0x00eb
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
    public final boolean readBoolValue() {
        /*
            Method dump skipped, instruction units count: 444
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF8.readBoolValue():boolean");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public final String info(String str) {
        int i = 0;
        int i2 = 1;
        int i3 = 0;
        while (true) {
            if (i >= this.offset || i >= this.end) {
                break;
            }
            if (this.bytes[i] == 10) {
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
        byte[] bArr = this.bytes;
        int i4 = this.start;
        int i5 = this.length;
        if (i5 >= 65535) {
            i5 = 65535;
        }
        sb.append(new String(bArr, i4, i5));
        return sb.toString();
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        JSONFactory.CacheItem cacheItem = this.cacheItem;
        byte[] bArr = this.byteBuf;
        if (bArr != null && bArr.length < 1048576) {
            JSONFactory.BYTES_UPDATER.lazySet(cacheItem, bArr);
        }
        char[] cArr = this.charBuf;
        if (cArr != null && cArr.length < 1048576) {
            JSONFactory.CHARS_UPDATER.lazySet(cacheItem, cArr);
        }
        InputStream inputStream = this.f4404in;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }
}
