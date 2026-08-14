package com.alibaba.fastjson2;

import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson2.JSONFactory;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.time.DateTimeException;
import com.alibaba.fastjson2.time.LocalDate;
import com.alibaba.fastjson2.time.LocalDateTime;
import com.alibaba.fastjson2.time.ZoneId;
import com.alibaba.fastjson2.time.ZonedDateTime;
import com.alibaba.fastjson2.util.DateUtils;
import com.alibaba.fastjson2.util.NameCacheEntry;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import java.io.Closeable;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes2.dex */
public final class JSONReaderUTF16 extends JSONReader {
    public int cacheIndex;
    public final char[] chars;
    public final int end;
    public Closeable input;
    public final int length;
    public int nameBegin;
    public int nameEnd;
    public int nameLength;
    public int referenceBegin;
    public final int start;
    public final String str;

    /* JADX WARN: Path cross not found for [B:22:0x003c, B:23:0x003e], limit reached: 101 */
    /* JADX WARN: Path cross not found for [B:23:0x003e, B:22:0x003c], limit reached: 101 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c A[ADDED_TO_REGION] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0048 -> B:18:0x0030). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:79:0x00e2 -> B:67:0x00c2). Please report as a decompilation issue!!! */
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
    public byte[] readHex() {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readHex():byte[]");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isReference() {
        int i;
        int i2;
        int i3;
        char[] cArr = this.chars;
        char c = this.f4403ch;
        int i4 = this.offset;
        if (c != '{' || i4 == this.end) {
            return false;
        }
        char c2 = cArr[i4];
        while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
            i4++;
            if (i4 >= this.end) {
                return false;
            }
            c2 = cArr[i4];
        }
        if (c2 == '\"' || c2 == '\'') {
            int i5 = this.offset + 5;
            int i6 = this.end;
            if (i5 < i6 && cArr[i4 + 1] == '$' && cArr[i4 + 2] == 'r' && cArr[i4 + 3] == 'e' && cArr[i4 + 4] == 'f' && cArr[i4 + 5] == c2 && (i = i4 + 6) < i6) {
                char c3 = cArr[i];
                while (c3 <= ' ' && ((1 << c3) & 4294981376L) != 0) {
                    i++;
                    if (i >= this.end) {
                        return false;
                    }
                    c3 = cArr[i];
                }
                if (c3 == ':' && (i2 = i + 1) < this.end) {
                    char c4 = cArr[i2];
                    while (c4 <= ' ' && ((1 << c4) & 4294981376L) != 0) {
                        i2++;
                        if (i2 >= this.end) {
                            return false;
                        }
                        c4 = cArr[i2];
                    }
                    if (c4 == c2 && ((i3 = i2 + 1) >= this.end || cArr[i3] != '#')) {
                        this.referenceBegin = i2;
                        return true;
                    }
                }
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0058 -> B:20:0x0047). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:22:0x004d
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
    public java.lang.String readReference() {
        /*
            r15 = this;
            int r0 = r15.referenceBegin
            int r1 = r15.end
            if (r0 != r1) goto L8
            r0 = 0
            return r0
        L8:
            char[] r1 = r15.chars
            int r2 = r0 + 1
            r15.offset = r2
            char r0 = r1[r0]
            r15.f4403ch = r0
            java.lang.String r0 = r15.readString()
            char r2 = r15.f4403ch
            int r3 = r15.offset
        L1a:
            r4 = 0
            r6 = 4294981376(0x100003700, double:2.1220027474E-314)
            r8 = 1
            r10 = 32
            r11 = 26
            if (r2 > r10) goto L3e
            long r12 = r8 << r2
            long r12 = r12 & r6
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L3e
            int r2 = r15.end
            if (r3 != r2) goto L36
            r2 = r11
            goto L1a
        L36:
            int r2 = r3 + 1
            char r3 = r1[r3]
            r14 = r3
            r3 = r2
            r2 = r14
            goto L1a
        L3e:
            r12 = 125(0x7d, float:1.75E-43)
            if (r2 != r12) goto L95
            int r2 = r15.end
            if (r3 != r2) goto L49
            r2 = r3
        L47:
            r3 = r11
            goto L4d
        L49:
            int r2 = r3 + 1
            char r3 = r1[r3]
        L4d:
            if (r3 > r10) goto L63
            long r12 = r8 << r3
            long r12 = r12 & r6
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L63
            int r3 = r15.end
            if (r2 != r3) goto L5b
            goto L47
        L5b:
            int r3 = r2 + 1
            char r2 = r1[r2]
            r14 = r3
            r3 = r2
            r2 = r14
            goto L4d
        L63:
            r12 = 44
            if (r3 != r12) goto L69
            r12 = 1
            goto L6a
        L69:
            r12 = 0
        L6a:
            r15.comma = r12
            if (r12 == 0) goto L90
            int r3 = r15.end
            if (r2 != r3) goto L75
            r3 = r2
            r2 = r11
            goto L79
        L75:
            int r3 = r2 + 1
            char r2 = r1[r2]
        L79:
            r14 = r3
            r3 = r2
            r2 = r14
        L7c:
            if (r3 > r10) goto L90
            long r12 = r8 << r3
            long r12 = r12 & r6
            int r12 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r12 == 0) goto L90
            int r3 = r15.end
            if (r2 != r3) goto L8b
            r3 = r11
            goto L7c
        L8b:
            int r3 = r2 + 1
            char r2 = r1[r2]
            goto L79
        L90:
            r15.f4403ch = r3
            r15.offset = r2
            return r0
        L95:
            com.alibaba.fastjson2.JSONException r1 = new com.alibaba.fastjson2.JSONException
            java.lang.String r2 = "illegal reference : "
            java.lang.String r0 = r2.concat(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readReference():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        r5.offset++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0084, code lost:
    
        if (r7 == 65534) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0089, code lost:
    
        if (r7 != 65279) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0092, code lost:
    
        if (r5.f4403ch != '/') goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0094, code lost:
    
        skipComment();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0097, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONReaderUTF16(JSONReader.Context context, String str, int i, int i2) {
        super(context, false);
        this.cacheIndex = -1;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread());
        JSONFactory.CacheItem[] cacheItemArr = JSONFactory.CACHE_ITEMS;
        int length = iIdentityHashCode & (cacheItemArr.length - 1);
        this.cacheIndex = length;
        JSONFactory.CacheItem cacheItem = cacheItemArr[length];
        AtomicReferenceFieldUpdater<JSONFactory.CacheItem, char[]> atomicReferenceFieldUpdater = JSONFactory.CHARS_UPDATER;
        char[] andSet = atomicReferenceFieldUpdater.getAndSet(cacheItem, null);
        if (andSet == null || andSet.length < i2) {
            if (andSet != null) {
                atomicReferenceFieldUpdater.lazySet(cacheItem, andSet);
            }
            andSet = new char[Math.max(i2, 8192)];
        }
        str.getChars(i, i + i2, andSet, 0);
        this.str = i != 0 ? null : str;
        this.chars = andSet;
        this.offset = 0;
        this.length = i2;
        this.start = 0;
        this.end = i2;
        if (i2 <= 0) {
            this.f4403ch = JSONLexer.EOI;
            return;
        }
        this.f4403ch = andSet[0];
        while (true) {
            char c = this.f4403ch;
            if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                break;
            }
            int i3 = this.offset + 1;
            this.offset = i3;
            if (i3 >= this.length) {
                this.f4403ch = JSONLexer.EOI;
                return;
            }
            this.f4403ch = andSet[i3];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0045, code lost:
    
        r4.offset++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004e, code lost:
    
        if (r5 == 65534) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        if (r5 != 65279) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0055, code lost:
    
        next();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        if (r4.f4403ch != '/') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        skipComment();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:?, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public JSONReaderUTF16(JSONReader.Context context, String str, char[] cArr, int i, int i2) {
        super(context, false);
        this.cacheIndex = -1;
        this.str = str;
        this.chars = cArr;
        this.offset = i;
        this.length = i2;
        this.start = i;
        int i3 = i + i2;
        this.end = i3;
        if (i >= i3) {
            this.f4403ch = JSONLexer.EOI;
            return;
        }
        this.f4403ch = cArr[i];
        while (true) {
            char c = this.f4403ch;
            if (c > ' ' || ((1 << c) & 4294981376L) == 0) {
                break;
            }
            int i4 = this.offset + 1;
            this.offset = i4;
            if (i4 >= i2) {
                this.f4403ch = JSONLexer.EOI;
                return;
            }
            this.f4403ch = cArr[i4];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0057 A[LOOP:1: B:19:0x0039->B:32:0x0057, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0033 A[EDGE_INSN: B:42:0x0033->B:17:0x0033 BREAK  A[LOOP:1: B:19:0x0039->B:32:0x0057], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0054 -> B:17:0x0033). Please report as a decompilation issue!!! */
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
    public boolean nextIfMatch(char r15) {
        /*
            r14 = this;
            char[] r0 = r14.chars
            int r1 = r14.offset
            char r2 = r14.f4403ch
        L6:
            r3 = 0
            r5 = 4294981376(0x100003700, double:2.1220027474E-314)
            r7 = 1
            r9 = 32
            r10 = 26
            if (r2 > r9) goto L2a
            long r11 = r7 << r2
            long r11 = r11 & r5
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 == 0) goto L2a
            int r2 = r14.end
            if (r1 != r2) goto L22
            r2 = r10
            goto L6
        L22:
            int r2 = r1 + 1
            char r1 = r0[r1]
            r13 = r2
            r2 = r1
            r1 = r13
            goto L6
        L2a:
            if (r2 == r15) goto L2e
            r15 = 0
            return r15
        L2e:
            int r15 = r14.end
            if (r1 != r15) goto L35
            r15 = r1
        L33:
            r1 = r10
            goto L39
        L35:
            int r15 = r1 + 1
            char r1 = r0[r1]
        L39:
            if (r1 == 0) goto L52
            if (r1 > r9) goto L45
            long r11 = r7 << r1
            long r11 = r11 & r5
            int r2 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r2 == 0) goto L45
            goto L52
        L45:
            r14.offset = r15
            r14.f4403ch = r1
            r15 = 47
            if (r1 != r15) goto L50
            r14.skipComment()
        L50:
            r15 = 1
            return r15
        L52:
            int r1 = r14.end
            if (r15 != r1) goto L57
            goto L33
        L57:
            int r1 = r15 + 1
            char r15 = r0[r15]
            r13 = r1
            r1 = r15
            r15 = r13
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.nextIfMatch(char):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059 A[LOOP:1: B:20:0x003b->B:33:0x0059, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0035 A[EDGE_INSN: B:43:0x0035->B:18:0x0035 BREAK  A[LOOP:1: B:20:0x003b->B:33:0x0059], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0056 -> B:18:0x0035). Please report as a decompilation issue!!! */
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
    public boolean nextIfComma() {
        /*
            r14 = this;
            char[] r0 = r14.chars
            int r1 = r14.offset
            char r2 = r14.f4403ch
        L6:
            r3 = 0
            r5 = 4294981376(0x100003700, double:2.1220027474E-314)
            r7 = 1
            r9 = 32
            r10 = 26
            if (r2 > r9) goto L2a
            long r11 = r7 << r2
            long r11 = r11 & r5
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 == 0) goto L2a
            int r2 = r14.end
            if (r1 != r2) goto L22
            r2 = r10
            goto L6
        L22:
            int r2 = r1 + 1
            char r1 = r0[r1]
            r13 = r2
            r2 = r1
            r1 = r13
            goto L6
        L2a:
            r11 = 44
            if (r2 == r11) goto L30
            r0 = 0
            return r0
        L30:
            int r2 = r14.end
            if (r1 != r2) goto L37
            r2 = r1
        L35:
            r1 = r10
            goto L3b
        L37:
            int r2 = r1 + 1
            char r1 = r0[r1]
        L3b:
            if (r1 == 0) goto L54
            if (r1 > r9) goto L47
            long r11 = r7 << r1
            long r11 = r11 & r5
            int r11 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r11 == 0) goto L47
            goto L54
        L47:
            r14.offset = r2
            r14.f4403ch = r1
            r0 = 47
            if (r1 != r0) goto L52
            r14.skipComment()
        L52:
            r0 = 1
            return r0
        L54:
            int r1 = r14.end
            if (r2 != r1) goto L59
            goto L35
        L59:
            int r1 = r2 + 1
            char r2 = r0[r2]
            r13 = r2
            r2 = r1
            r1 = r13
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.nextIfComma():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041 A[LOOP:0: B:11:0x0019->B:25:0x0041, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0013 A[EDGE_INSN: B:26:0x0013->B:9:0x0013 BREAK  A[LOOP:0: B:11:0x0019->B:25:0x0041], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x003e -> B:9:0x0013). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean nextIfArrayStart() {
        int i;
        char c;
        if (this.f4403ch != '[') {
            return false;
        }
        char[] cArr = this.chars;
        int i2 = this.offset;
        if (i2 == this.end) {
            i = i2;
            c = 26;
            while (true) {
                if (c == 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i3 = i + 1;
                char c2 = cArr[i];
                i = i3;
                c = c2;
            }
            this.f4403ch = c;
            this.offset = i;
            if (c == '/') {
                return true;
            }
            skipComment();
            return true;
        }
        i = i2 + 1;
        c = cArr[i2];
        while (true) {
            if (c == 0) {
            }
            if (i != this.end) {
            }
            int i32 = i + 1;
            char c22 = cArr[i];
            i = i32;
            c = c22;
        }
        this.f4403ch = c;
        this.offset = i;
        if (c == '/') {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070 A[LOOP:0: B:11:0x001b->B:39:0x0070, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0015 A[EDGE_INSN: B:40:0x0015->B:9:0x0015 BREAK  A[LOOP:0: B:11:0x001b->B:39:0x0070], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x006d -> B:9:0x0015). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean nextIfArrayEnd() {
        int i;
        char c;
        int i2;
        char c2;
        if (this.f4403ch != ']') {
            return false;
        }
        int i3 = this.offset;
        char[] cArr = this.chars;
        if (i3 == this.end) {
            i = i3;
            c = 26;
            while (true) {
                if (c == 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i4 = i + 1;
                char c3 = cArr[i];
                i = i4;
                c = c3;
            }
            if (c == ',') {
                this.comma = true;
                if (i == this.end) {
                    i2 = i;
                    c2 = 26;
                } else {
                    i2 = i + 1;
                    c2 = cArr[i];
                }
                loop1: while (true) {
                    char c4 = c2;
                    i = i2;
                    c = c4;
                    while (true) {
                        if (c != 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                            break loop1;
                        }
                        if (i == this.end) {
                            c = 26;
                        }
                    }
                    i2 = i + 1;
                    c2 = cArr[i];
                }
            }
            this.f4403ch = c;
            this.offset = i;
            if (c == '/') {
                skipComment();
            }
            return true;
        }
        i = i3 + 1;
        c = cArr[i3];
        while (true) {
            if (c == 0) {
            }
            if (i != this.end) {
            }
            int i42 = i + 1;
            char c32 = cArr[i];
            i = i42;
            c = c32;
        }
        if (c == ',') {
        }
        this.f4403ch = c;
        this.offset = i;
        if (c == '/') {
        }
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0057 -> B:24:0x003d). Please report as a decompilation issue!!! */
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
            char[] r4 = r0.chars
            r5 = 110(0x6e, float:1.54E-43)
            r6 = 0
            r7 = 1
            if (r1 != r5) goto L29
            int r5 = r3 + 2
            if (r5 >= r2) goto L29
            char r8 = r4[r3]
            r9 = 117(0x75, float:1.64E-43)
            if (r8 != r9) goto L29
            int r8 = r3 + 1
            char r8 = r4[r8]
            r9 = 108(0x6c, float:1.51E-43)
            if (r8 != r9) goto L29
            char r5 = r4[r5]
            if (r5 != r9) goto L29
            int r3 = r3 + 3
            goto L38
        L29:
            r5 = 34
            if (r1 == r5) goto L31
            r5 = 39
            if (r1 != r5) goto L90
        L31:
            if (r3 >= r2) goto L90
            char r5 = r4[r3]
            if (r5 != r1) goto L90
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
            char r3 = r4[r3]
        L43:
            r8 = 0
            r10 = 4294981376(0x100003700, double:2.1220027474E-314)
            r12 = 1
            r14 = 32
            if (r3 > r14) goto L64
            long r15 = r12 << r3
            long r15 = r15 & r10
            int r15 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            if (r15 == 0) goto L64
            if (r5 != r2) goto L5a
            goto L3d
        L5a:
            int r3 = r5 + 1
            char r5 = r4[r5]
            r17 = r5
            r5 = r3
            r3 = r17
            goto L43
        L64:
            r15 = 44
            if (r3 != r15) goto L69
            r6 = r7
        L69:
            r0.comma = r6
            if (r6 == 0) goto L7a
            if (r5 != r2) goto L71
        L6f:
            r3 = r1
            goto L7a
        L71:
            int r3 = r5 + 1
            char r5 = r4[r5]
        L75:
            r17 = r5
            r5 = r3
            r3 = r17
        L7a:
            if (r3 > r14) goto L8b
            long r15 = r12 << r3
            long r15 = r15 & r10
            int r6 = (r15 > r8 ? 1 : (r15 == r8 ? 0 : -1))
            if (r6 == 0) goto L8b
            if (r5 != r2) goto L86
            goto L6f
        L86:
            int r3 = r5 + 1
            char r5 = r4[r5]
            goto L75
        L8b:
            r0.offset = r5
            r0.f4403ch = r3
            return r7
        L90:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.nextIfNullOrEmptyString():boolean");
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
    public boolean nextIfMatchIdent(char r6, char r7, char r8, char r9, char r10) {
        /*
            r5 = this;
            char r0 = r5.f4403ch
            r1 = 0
            if (r0 == r6) goto L6
            return r1
        L6:
            char[] r6 = r5.chars
            int r0 = r5.offset
            int r2 = r0 + 4
            int r3 = r5.end
            if (r2 > r3) goto L78
            char r4 = r6[r0]
            if (r4 != r7) goto L78
            int r7 = r0 + 1
            char r7 = r6[r7]
            if (r7 != r8) goto L78
            int r7 = r0 + 2
            char r7 = r6[r7]
            if (r7 != r9) goto L78
            int r7 = r0 + 3
            char r7 = r6[r7]
            if (r7 == r10) goto L27
            goto L78
        L27:
            r7 = 26
            if (r2 != r3) goto L2d
        L2b:
            r8 = r7
            goto L32
        L2d:
            int r0 = r0 + 5
            char r8 = r6[r2]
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
            char r9 = r6[r2]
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
            r5.f4403ch = r8
            r6 = 1
            return r6
        L78:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.nextIfMatchIdent(char, char, char, char, char):boolean");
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
    public boolean nextIfSet() {
        /*
            r10 = this;
            char[] r0 = r10.chars
            int r1 = r10.offset
            char r2 = r10.f4403ch
            r3 = 83
            if (r2 != r3) goto L4f
            int r2 = r1 + 1
            int r3 = r10.end
            if (r2 >= r3) goto L4f
            char r4 = r0[r1]
            r5 = 101(0x65, float:1.42E-43)
            if (r4 != r5) goto L4f
            char r2 = r0[r2]
            r4 = 116(0x74, float:1.63E-43)
            if (r2 != r4) goto L4f
            int r2 = r1 + 2
            r4 = 26
            if (r2 != r3) goto L25
            r1 = r2
        L23:
            r2 = r4
            goto L29
        L25:
            int r1 = r1 + 3
            char r2 = r0[r2]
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
            char r1 = r0[r1]
            r9 = r2
            r2 = r1
            r1 = r9
            goto L29
        L49:
            r10.offset = r1
            r10.f4403ch = r2
            r0 = 1
            return r0
        L4f:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.nextIfSet():boolean");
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
    public boolean nextIfInfinity() {
        /*
            r10 = this;
            char[] r0 = r10.chars
            int r1 = r10.offset
            char r2 = r10.f4403ch
            r3 = 73
            if (r2 != r3) goto L73
            int r2 = r1 + 6
            int r3 = r10.end
            if (r2 >= r3) goto L73
            char r4 = r0[r1]
            r5 = 110(0x6e, float:1.54E-43)
            if (r4 != r5) goto L73
            int r4 = r1 + 1
            char r4 = r0[r4]
            r6 = 102(0x66, float:1.43E-43)
            if (r4 != r6) goto L73
            int r4 = r1 + 2
            char r4 = r0[r4]
            r6 = 105(0x69, float:1.47E-43)
            if (r4 != r6) goto L73
            int r4 = r1 + 3
            char r4 = r0[r4]
            if (r4 != r5) goto L73
            int r4 = r1 + 4
            char r4 = r0[r4]
            if (r4 != r6) goto L73
            int r4 = r1 + 5
            char r4 = r0[r4]
            r5 = 116(0x74, float:1.63E-43)
            if (r4 != r5) goto L73
            char r2 = r0[r2]
            r4 = 121(0x79, float:1.7E-43)
            if (r2 != r4) goto L73
            int r2 = r1 + 7
            r4 = 26
            if (r2 != r3) goto L49
            r1 = r2
        L47:
            r2 = r4
            goto L4d
        L49:
            int r1 = r1 + 8
            char r2 = r0[r2]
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
            char r1 = r0[r1]
            r9 = r2
            r2 = r1
            r1 = r9
            goto L4d
        L6d:
            r10.offset = r1
            r10.f4403ch = r2
            r0 = 1
            return r0
        L73:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.nextIfInfinity():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0041 A[LOOP:0: B:11:0x0019->B:25:0x0041, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0013 A[EDGE_INSN: B:26:0x0013->B:9:0x0013 BREAK  A[LOOP:0: B:11:0x0019->B:25:0x0041], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x003e -> B:9:0x0013). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean nextIfObjectStart() {
        int i;
        char c;
        if (this.f4403ch != '{') {
            return false;
        }
        char[] cArr = this.chars;
        int i2 = this.offset;
        if (i2 == this.end) {
            i = i2;
            c = 26;
            while (true) {
                if (c == 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i3 = i + 1;
                char c2 = cArr[i];
                i = i3;
                c = c2;
            }
            this.f4403ch = c;
            this.offset = i;
            if (c == '/') {
                return true;
            }
            skipComment();
            return true;
        }
        i = i2 + 1;
        c = cArr[i2];
        while (true) {
            if (c == 0) {
            }
            if (i != this.end) {
            }
            int i32 = i + 1;
            char c22 = cArr[i];
            i = i32;
            c = c22;
        }
        this.f4403ch = c;
        this.offset = i;
        if (c == '/') {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0070 A[LOOP:0: B:11:0x001b->B:39:0x0070, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0015 A[EDGE_INSN: B:40:0x0015->B:9:0x0015 BREAK  A[LOOP:0: B:11:0x001b->B:39:0x0070], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x006d -> B:9:0x0015). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean nextIfObjectEnd() {
        int i;
        char c;
        int i2;
        char c2;
        if (this.f4403ch != '}') {
            return false;
        }
        int i3 = this.offset;
        char[] cArr = this.chars;
        if (i3 == this.end) {
            i = i3;
            c = 26;
            while (true) {
                if (c == 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i4 = i + 1;
                char c3 = cArr[i];
                i = i4;
                c = c3;
            }
            if (c == ',') {
                this.comma = true;
                if (i == this.end) {
                    i2 = i;
                    c2 = 26;
                } else {
                    i2 = i + 1;
                    c2 = cArr[i];
                }
                loop1: while (true) {
                    char c4 = c2;
                    i = i2;
                    c = c4;
                    while (true) {
                        if (c != 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                            break loop1;
                        }
                        if (i == this.end) {
                            c = 26;
                        }
                    }
                    i2 = i + 1;
                    c2 = cArr[i];
                }
            }
            this.f4403ch = c;
            this.offset = i;
            if (c == '/') {
                skipComment();
            }
            return true;
        }
        i = i3 + 1;
        c = cArr[i3];
        while (true) {
            if (c == 0) {
            }
            if (i != this.end) {
            }
            int i42 = i + 1;
            char c32 = cArr[i];
            i = i42;
            c = c32;
        }
        if (c == ',') {
        }
        this.f4403ch = c;
        this.offset = i;
        if (c == '/') {
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038 A[LOOP:0: B:7:0x0011->B:20:0x0038, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x000b A[EDGE_INSN: B:21:0x000b->B:5:0x000b BREAK  A[LOOP:0: B:7:0x0011->B:20:0x0038], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0035 -> B:5:0x000b). Please report as a decompilation issue!!! */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void next() {
        int i;
        char c;
        int i2 = this.offset;
        char[] cArr = this.chars;
        if (i2 >= this.end) {
            i = i2;
            c = 26;
            while (true) {
                if (c == 0 && (c > ' ' || ((1 << c) & 4294981376L) == 0)) {
                    break;
                }
                if (i != this.end) {
                    break;
                }
                int i3 = i + 1;
                char c2 = cArr[i];
                i = i3;
                c = c2;
            }
            this.offset = i;
            this.f4403ch = c;
            if (c != '/') {
                skipComment();
                return;
            }
            return;
        }
        i = i2 + 1;
        c = cArr[i2];
        while (true) {
            if (c == 0) {
            }
            if (i != this.end) {
            }
            int i32 = i + 1;
            char c22 = cArr[i];
            i = i32;
            c = c22;
        }
        this.offset = i;
        this.f4403ch = c;
        if (c != '/') {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x0112, code lost:
    
        r25.nameLength = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0114, code lost:
    
        if (r8 != 26) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0116, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0118, code lost:
    
        r5 = r2 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x011a, code lost:
    
        r25.nameEnd = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x011e, code lost:
    
        if (r8 > ' ') goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0128, code lost:
    
        if (((1 << r8) & 4294981376L) == 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x012a, code lost:
    
        if (r2 != r3) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x012c, code lost:
    
        r5 = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x012e, code lost:
    
        r5 = r4[r2];
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0137, code lost:
    
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x013a, code lost:
    
        r5 = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0142  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readFieldNameHashCodeUnquote() {
        long j;
        int i;
        char c;
        int i2;
        char c2;
        long j2;
        long j3;
        this.nameEscape = false;
        int i3 = this.offset;
        int i4 = this.end;
        char[] cArr = this.chars;
        char c3 = this.f4403ch;
        this.nameBegin = i3 - 1;
        int i5 = 0;
        char cChar4 = c3;
        long j4 = 0;
        while (true) {
            boolean z = true;
            if (i3 <= i4) {
                if (cChar4 != '\f' && cChar4 != '\r' && cChar4 != 26 && cChar4 != ':' && cChar4 != '[' && cChar4 != ']' && cChar4 != '{' && cChar4 != '}' && cChar4 != ' ' && cChar4 != '!') {
                    switch (cChar4) {
                        case '\b':
                        case '\t':
                        case '\n':
                            break;
                        default:
                            switch (cChar4) {
                                case '(':
                                case ')':
                                case '*':
                                case '+':
                                case ',':
                                case '-':
                                case '.':
                                case '/':
                                    break;
                                default:
                                    switch (cChar4) {
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            if (cChar4 == '\\') {
                                                this.nameEscape = true;
                                                int i6 = i3 + 1;
                                                char c4 = cArr[i3];
                                                if (c4 == '\"' || c4 == ':' || c4 == '@' || c4 == '\\') {
                                                    i3 = i6;
                                                    cChar4 = c4;
                                                } else if (c4 == 'u') {
                                                    cChar4 = JSONReader.char4(cArr[i6], cArr[i3 + 2], cArr[i3 + 3], cArr[i3 + 4]);
                                                    i3 += 5;
                                                } else if (c4 == 'x') {
                                                    cChar4 = JSONReader.char2(cArr[i6], cArr[i3 + 2]);
                                                    i3 += 3;
                                                } else if (c4 != '*' && c4 != '+') {
                                                    switch (c4) {
                                                        default:
                                                            switch (c4) {
                                                                case '<':
                                                                case '=':
                                                                case '>':
                                                                    break;
                                                                default:
                                                                    cChar4 = char1(c4);
                                                                    i3 = i6;
                                                                    break;
                                                            }
                                                        case '-':
                                                        case '.':
                                                        case '/':
                                                            break;
                                                    }
                                                }
                                            }
                                            if (cChar4 <= 255 && i5 < 8 && (i5 != 0 || cChar4 != 0)) {
                                                byte b = (byte) cChar4;
                                                switch (i5) {
                                                    case 0:
                                                        j4 = b;
                                                        break;
                                                    case 1:
                                                        j2 = b << 8;
                                                        j3 = 255;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 2:
                                                        j2 = b << 16;
                                                        j3 = 65535;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 3:
                                                        j2 = b << 24;
                                                        j3 = 16777215;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 4:
                                                        j2 = ((long) b) << 32;
                                                        j3 = 4294967295L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 5:
                                                        j2 = ((long) b) << 40;
                                                        j3 = 1099511627775L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 6:
                                                        j2 = ((long) b) << 48;
                                                        j3 = 281474976710655L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                    case 7:
                                                        j2 = ((long) b) << 56;
                                                        j3 = 72057594037927935L;
                                                        j4 = (j4 & j3) + j2;
                                                        break;
                                                }
                                                if (i3 == i4) {
                                                    cChar4 = 26;
                                                } else {
                                                    cChar4 = cArr[i3];
                                                    i3++;
                                                }
                                                i5++;
                                            }
                                            break;
                                    }
                                    break;
                            }
                            break;
                    }
                    if (j4 == j) {
                        j4 = -3750763034362895579L;
                        char c5 = DinamicTokenizer.TokenESC;
                        char c6 = c3;
                        int i7 = i3;
                        int i8 = 0;
                        while (true) {
                            if (c6 == c5) {
                                this.nameEscape = z;
                                int i9 = i7 + 1;
                                char cChar42 = cArr[i7];
                                if (cChar42 != '\"' && cChar42 != ':') {
                                    if (cChar42 != '@' && cChar42 != c5) {
                                        if (cChar42 != 'u') {
                                            if (cChar42 != 'x') {
                                                if (cChar42 != '*' && cChar42 != '+') {
                                                    switch (cChar42) {
                                                        case '-':
                                                        case '.':
                                                        case '/':
                                                            break;
                                                        default:
                                                            switch (cChar42) {
                                                                case '<':
                                                                case '=':
                                                                case '>':
                                                                    break;
                                                                default:
                                                                    cChar42 = char1(cChar42);
                                                                    break;
                                                            }
                                                            break;
                                                    }
                                                }
                                            } else {
                                                cChar42 = JSONReader.char2(cArr[i9], cArr[i7 + 2]);
                                                i9 = i7 + 3;
                                            }
                                        } else {
                                            cChar42 = JSONReader.char4(cArr[i9], cArr[i7 + 2], cArr[i7 + 3], cArr[i7 + 4]);
                                            i9 = i7 + 5;
                                        }
                                    }
                                }
                                long j5 = (j4 ^ ((long) cChar42)) * 1099511628211L;
                                if (i9 == i4) {
                                    i7 = i9;
                                    c6 = 26;
                                } else {
                                    i7 = i9 + 1;
                                    c6 = cArr[i9];
                                }
                                j4 = j5;
                            } else if (c6 != '\f' && c6 != '\r' && c6 != 26 && c6 != ':' && c6 != '[' && c6 != ']' && c6 != '{' && c6 != '}' && c6 != ' ' && c6 != '!') {
                                switch (c6) {
                                    case '\b':
                                    case '\t':
                                    case '\n':
                                        break;
                                    default:
                                        switch (c6) {
                                            case '(':
                                            case ')':
                                            case '*':
                                            case '+':
                                            case ',':
                                            case '-':
                                            case '.':
                                            case '/':
                                                break;
                                            default:
                                                switch (c6) {
                                                    case '<':
                                                    case '=':
                                                    case '>':
                                                        break;
                                                    default:
                                                        long j6 = (((long) c6) ^ j4) * 1099511628211L;
                                                        if (i7 == i4) {
                                                            i2 = i7;
                                                            c2 = 26;
                                                        } else {
                                                            i2 = i7 + 1;
                                                            c2 = cArr[i7];
                                                        }
                                                        c6 = c2;
                                                        i7 = i2;
                                                        j4 = j6;
                                                        continue;
                                                }
                                                break;
                                        }
                                        break;
                                }
                            }
                            i8++;
                            z = true;
                            c5 = DinamicTokenizer.TokenESC;
                        }
                        this.nameLength = i8;
                        this.nameEnd = c6 == 26 ? i7 : i7 - 1;
                        i3 = i7;
                        c3 = c6;
                        while (c3 <= ' ' && ((1 << c3) & 4294981376L) != 0) {
                            if (i3 == i4) {
                                c3 = 26;
                            } else {
                                c3 = cArr[i3];
                                i3++;
                            }
                        }
                    }
                    if (c3 == ':') {
                        if (i3 == i4) {
                            i = i3;
                            c = 26;
                        } else {
                            i = i3 + 1;
                            c = cArr[i3];
                        }
                        c3 = c;
                        i3 = i;
                        while (c3 <= ' ' && ((1 << c3) & 4294981376L) != 0) {
                            if (i3 == i4) {
                                c3 = 26;
                            } else {
                                c3 = cArr[i3];
                                i3++;
                            }
                        }
                    }
                    this.offset = i3;
                    this.f4403ch = c3;
                    return j4;
                }
            }
        }
        i3 = this.nameBegin + 1;
        j = 0;
        j4 = 0;
        if (j4 == j) {
        }
        if (c3 == ':') {
        }
        this.offset = i3;
        this.f4403ch = c3;
        return j4;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:174:0x02f5. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0383 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:218:0x040f -> B:212:0x03f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:215:0x03fe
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
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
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
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long readFieldNameHashCode() {
        /*
            Method dump skipped, instruction units count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readFieldNameHashCode():long");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public long readValueHashCode() {
        long j;
        int i;
        char cChar4;
        char cChar1;
        long j2;
        long j3;
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            return -1L;
        }
        char[] cArr = this.chars;
        this.nameEscape = false;
        int i2 = this.offset;
        this.nameBegin = i2;
        int i3 = this.end;
        int i4 = 0;
        long j4 = 0;
        while (true) {
            if (i2 < i3) {
                char cChar42 = cArr[i2];
                if (cChar42 != c) {
                    if (cChar42 == '\\') {
                        this.nameEscape = true;
                        int i5 = i2 + 1;
                        char c2 = cArr[i5];
                        if (c2 == 'u') {
                            char c3 = cArr[i2 + 2];
                            char c4 = cArr[i2 + 3];
                            char c5 = cArr[i2 + 4];
                            i2 += 5;
                            cChar42 = JSONReader.char4(c3, c4, c5, cArr[i2]);
                        } else if (c2 == 'x') {
                            char c6 = cArr[i2 + 2];
                            i2 += 3;
                            cChar42 = JSONReader.char2(c6, cArr[i2]);
                        } else {
                            i2 = i5;
                            cChar42 = char1(c2);
                        }
                    }
                    if (cChar42 <= 255 && i4 < 8 && (i4 != 0 || cChar42 != 0)) {
                        switch (i4) {
                            case 0:
                                j4 = (byte) cChar42;
                                continue;
                                i2++;
                                i4++;
                                break;
                            case 1:
                                j2 = ((byte) cChar42) << 8;
                                j3 = 255;
                                break;
                            case 2:
                                j2 = ((byte) cChar42) << 16;
                                j3 = 65535;
                                break;
                            case 3:
                                j2 = ((byte) cChar42) << 24;
                                j3 = 16777215;
                                break;
                            case 4:
                                j2 = ((long) ((byte) cChar42)) << 32;
                                j3 = 4294967295L;
                                break;
                            case 5:
                                j2 = ((long) ((byte) cChar42)) << 40;
                                j3 = 1099511627775L;
                                break;
                            case 6:
                                j2 = ((long) ((byte) cChar42)) << 48;
                                j3 = 281474976710655L;
                                break;
                            case 7:
                                j2 = ((long) ((byte) cChar42)) << 56;
                                j3 = 72057594037927935L;
                                break;
                            default:
                                i2++;
                                i4++;
                                break;
                        }
                        j4 = (j4 & j3) + j2;
                        i2++;
                        i4++;
                    }
                } else if (i4 == 0) {
                    i2 = this.nameBegin;
                } else {
                    this.nameLength = i4;
                    this.nameEnd = i2;
                    i2++;
                }
            }
        }
        i2 = this.nameBegin;
        j4 = 0;
        if (j4 == 0) {
            j4 = -3750763034362895579L;
            int i6 = 0;
            while (true) {
                char c7 = cArr[i2];
                if (c7 == '\\') {
                    this.nameEscape = true;
                    int i7 = i2 + 1;
                    char c8 = cArr[i7];
                    if (c8 == 'u') {
                        char c9 = cArr[i2 + 2];
                        char c10 = cArr[i2 + 3];
                        char c11 = cArr[i2 + 4];
                        i = i2 + 5;
                        cChar4 = JSONReader.char4(c9, c10, c11, cArr[i]);
                    } else if (c8 == 'x') {
                        char c12 = cArr[i2 + 2];
                        i = i2 + 3;
                        cChar4 = JSONReader.char2(c12, cArr[i]);
                    } else {
                        cChar1 = char1(c8);
                        long j5 = (((long) cChar1) ^ j4) * 1099511628211L;
                        i2 = i7 + 1;
                        j4 = j5;
                        j = 0;
                    }
                    int i8 = i;
                    cChar1 = cChar4;
                    i7 = i8;
                    long j52 = (((long) cChar1) ^ j4) * 1099511628211L;
                    i2 = i7 + 1;
                    j4 = j52;
                    j = 0;
                } else if (c7 == '\"') {
                    this.nameLength = i6;
                    this.nameEnd = i2;
                    this.stringValue = null;
                    i2++;
                } else {
                    j = 0;
                    i2++;
                    j4 = (((long) c7) ^ j4) * 1099511628211L;
                }
                i6++;
            }
        }
        char c13 = JSONLexer.EOI;
        char c14 = i2 == i3 ? (char) 26 : cArr[i2];
        while (c14 <= ' ' && ((1 << c14) & 4294981376L) != 0) {
            i2++;
            c14 = cArr[i2];
        }
        boolean z = c14 == ',';
        this.comma = z;
        if (z) {
            i2++;
            if (i2 != i3) {
                c13 = cArr[i2];
            }
            while (c13 <= ' ' && ((1 << c13) & 4294981376L) != 0) {
                i2++;
                c13 = cArr[i2];
            }
            c14 = c13;
        }
        this.offset = i2 + 1;
        this.f4403ch = c14;
        return j4;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dd  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long getNameHashCodeLCase() {
        char c;
        char c2;
        long j;
        long j2;
        int i = this.nameBegin;
        char[] cArr = this.chars;
        int i2 = 0;
        long j3 = 0;
        while (i < this.end) {
            char cChar4 = cArr[i];
            if (cChar4 != '\\') {
                if (cChar4 == '\"') {
                }
                if (j3 != 0) {
                    return j3;
                }
                long j4 = -3750763034362895579L;
                while (i < this.end) {
                    char cChar42 = cArr[i];
                    if (cChar42 == '\\') {
                        int i3 = i + 1;
                        char c3 = cArr[i3];
                        if (c3 == 'u') {
                            char c4 = cArr[i + 2];
                            char c5 = cArr[i + 3];
                            char c6 = cArr[i + 4];
                            i += 5;
                            cChar42 = JSONReader.char4(c4, c5, c6, cArr[i]);
                        } else if (c3 == 'x') {
                            char c7 = cArr[i + 2];
                            i += 3;
                            cChar42 = JSONReader.char2(c7, cArr[i]);
                        } else {
                            cChar42 = char1(c3);
                            i = i3;
                        }
                    } else if (cChar42 == '\"') {
                        return j4;
                    }
                    i++;
                    if ((cChar42 != '_' && cChar42 != '-' && cChar42 != ' ') || (c = cArr[i]) == '\"' || c == '\'' || c == cChar42) {
                        if (cChar42 >= 'A' && cChar42 <= 'Z') {
                            cChar42 = (char) (cChar42 + ' ');
                        }
                        j4 = (j4 ^ ((long) cChar42)) * 1099511628211L;
                    }
                }
                return j4;
            }
            int i4 = i + 1;
            char c8 = cArr[i4];
            if (c8 == 'u') {
                char c9 = cArr[i + 2];
                char c10 = cArr[i + 3];
                char c11 = cArr[i + 4];
                i += 5;
                cChar4 = JSONReader.char4(c9, c10, c11, cArr[i]);
            } else if (c8 == 'x') {
                char c12 = cArr[i + 2];
                i += 3;
                cChar4 = JSONReader.char2(c12, cArr[i]);
            } else {
                cChar4 = char1(c8);
                i = i4;
            }
            if (cChar4 > 255 || i2 >= 8 || (i2 == 0 && cChar4 == 0)) {
                i = this.nameBegin;
                j3 = 0;
                if (j3 != 0) {
                }
            } else {
                if ((cChar4 != '_' && cChar4 != '-' && cChar4 != ' ') || (c2 = cArr[i + 1]) == '\"' || c2 == '\'' || c2 == cChar4) {
                    if (cChar4 >= 'A' && cChar4 <= 'Z') {
                        cChar4 = (char) (cChar4 + ' ');
                    }
                    switch (i2) {
                        case 0:
                            j3 = (byte) cChar4;
                            break;
                        case 1:
                            j = ((byte) cChar4) << 8;
                            j2 = 255;
                            j3 = (j3 & j2) + j;
                            break;
                        case 2:
                            j = ((byte) cChar4) << 16;
                            j2 = 65535;
                            j3 = (j3 & j2) + j;
                            break;
                        case 3:
                            j = ((byte) cChar4) << 24;
                            j2 = 16777215;
                            j3 = (j3 & j2) + j;
                            break;
                        case 4:
                            j = ((long) ((byte) cChar4)) << 32;
                            j2 = 4294967295L;
                            j3 = (j3 & j2) + j;
                            break;
                        case 5:
                            j = ((long) ((byte) cChar4)) << 40;
                            j2 = 1099511627775L;
                            j3 = (j3 & j2) + j;
                            break;
                        case 6:
                            j = ((long) ((byte) cChar4)) << 48;
                            j2 = 281474976710655L;
                            j3 = (j3 & j2) + j;
                            break;
                        case 7:
                            j = ((long) ((byte) cChar4)) << 56;
                            j2 = 72057594037927935L;
                            j3 = (j3 & j2) + j;
                            break;
                    }
                    i2++;
                }
                i++;
            }
        }
        if (j3 != 0) {
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:217)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:68)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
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
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:125)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public java.lang.String getFieldName() {
        /*
            r9 = this;
            boolean r0 = r9.nameEscape
            if (r0 != 0) goto L1e
            java.lang.String r0 = r9.str
            if (r0 == 0) goto L11
            int r1 = r9.nameBegin
            int r2 = r9.nameEnd
            java.lang.String r0 = r0.substring(r1, r2)
            return r0
        L11:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r9.chars
            int r2 = r9.nameBegin
            int r3 = r9.nameEnd
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L1e:
            int r0 = r9.nameLength
            char[] r0 = new char[r0]
            char[] r1 = r9.chars
            int r2 = r9.nameBegin
            r3 = 0
        L27:
            int r4 = r9.nameEnd
            if (r2 >= r4) goto L88
            char r4 = r1[r2]
            r5 = 34
            r6 = 92
            if (r4 != r6) goto L7e
            int r4 = r2 + 1
            char r7 = r1[r4]
            if (r7 == r5) goto L7b
            r5 = 58
            if (r7 == r5) goto L7b
            r5 = 64
            if (r7 == r5) goto L7b
            if (r7 == r6) goto L7b
            r5 = 117(0x75, float:1.64E-43)
            if (r7 == r5) goto L66
            r5 = 120(0x78, float:1.68E-43)
            if (r7 == r5) goto L59
            switch(r7) {
                case 42: goto L7b;
                case 43: goto L7b;
                case 44: goto L7b;
                case 45: goto L7b;
                case 46: goto L7b;
                case 47: goto L7b;
                default: goto L4e;
            }
        L4e:
            switch(r7) {
                case 60: goto L7b;
                case 61: goto L7b;
                case 62: goto L7b;
                default: goto L51;
            }
        L51:
            char r2 = r9.char1(r7)
            r8 = r4
            r4 = r2
            r2 = r8
            goto L81
        L59:
            int r4 = r2 + 2
            char r4 = r1[r4]
            int r2 = r2 + 3
            char r5 = r1[r2]
            char r4 = com.alibaba.fastjson2.JSONReader.char2(r4, r5)
            goto L81
        L66:
            int r4 = r2 + 2
            char r4 = r1[r4]
            int r5 = r2 + 3
            char r5 = r1[r5]
            int r6 = r2 + 4
            char r6 = r1[r6]
            int r2 = r2 + 5
            char r7 = r1[r2]
            char r4 = com.alibaba.fastjson2.JSONReader.char4(r4, r5, r6, r7)
            goto L81
        L7b:
            r2 = r4
            r4 = r7
            goto L81
        L7e:
            if (r4 != r5) goto L81
            goto L88
        L81:
            r0[r3] = r4
            int r2 = r2 + 1
            int r3 = r3 + 1
            goto L27
        L88:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.getFieldName():java.lang.String");
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:56:0x00c9. Please report as an issue. */
    @Override // com.alibaba.fastjson2.JSONReader
    public String readFieldName() {
        int i;
        char[] cArr;
        int i2;
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        char c;
        long j8;
        long j9;
        long j10;
        long j11;
        JSONReaderUTF16 jSONReaderUTF16;
        char[] cArr2;
        int i3;
        int i4;
        String str;
        String str2;
        char c2 = this.f4403ch;
        if (c2 != '\"' && c2 != '\'') {
            if ((this.context.features & JSONReader.Feature.AllowUnQuotedFieldNames.mask) == 0 || !JSONReader.isFirstIdentifier(c2)) {
                return null;
            }
            return readFieldNameUnquote();
        }
        char[] cArr3 = this.chars;
        this.nameEscape = false;
        int i5 = this.offset;
        this.nameBegin = i5;
        int i6 = this.end;
        int i7 = 0;
        int i8 = i5;
        while (true) {
            if (i8 >= i6) {
                break;
            }
            char c3 = cArr3[i8];
            if (c3 == '\\') {
                this.nameEscape = true;
                int i9 = i8 + 1;
                char c4 = cArr3[i9];
                if (c4 == 'u') {
                    i9 = i8 + 5;
                } else if (c4 == 'x') {
                    i9 = i8 + 3;
                }
                i8 = i9 + 1;
            } else if (c3 == c2) {
                this.nameLength = i7;
                this.nameEnd = i8;
                int i10 = i8 + 1;
                char c5 = i10 < i6 ? cArr3[i10] : JSONLexer.EOI;
                while (c5 <= ' ' && ((1 << c5) & 4294981376L) != 0) {
                    i10++;
                    c5 = cArr3[i10];
                }
                if (c5 != ':') {
                    throw new JSONException("syntax error : " + i10);
                }
                i8 = i10 + 1;
                char c6 = i8 == i6 ? JSONLexer.EOI : cArr3[i8];
                while (c6 <= ' ' && ((1 << c6) & 4294981376L) != 0) {
                    i8++;
                    c6 = cArr3[i8];
                }
                this.offset = i8 + 1;
                this.f4403ch = c6;
            } else {
                i8++;
            }
            i7++;
        }
        int i11 = this.nameEnd;
        if (i11 < i5) {
            throw new JSONException("syntax error : " + i8);
        }
        if (!this.nameEscape) {
            switch (this.nameLength) {
                case 1:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c7 = cArr[i2];
                    if ((c7 & 255) == c7) {
                        j = c7;
                        j2 = j;
                        j3 = -1;
                        j11 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 2:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c8 = cArr[i2];
                    char c9 = cArr[i2 + 1];
                    if ((c8 & 255) == c8 && (c9 & 255) == c9) {
                        j = (c9 << '\b') + c8;
                        j2 = j;
                        j3 = -1;
                        j11 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 3:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c10 = cArr[i2];
                    char c11 = cArr[i2 + 1];
                    char c12 = cArr[i2 + 2];
                    if ((c10 & 255) == c10 && (c11 & 255) == c11 && (c12 & 255) == c12) {
                        j = (c12 << 16) + (c11 << '\b') + c10;
                        j2 = j;
                        j3 = -1;
                        j11 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 4:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c13 = cArr[i2];
                    char c14 = cArr[i2 + 1];
                    char c15 = cArr[i2 + 2];
                    char c16 = cArr[i2 + 3];
                    if ((c13 & 255) == c13 && (c14 & 255) == c14 && (c15 & 255) == c15 && (c16 & 255) == c16) {
                        j = (c16 << 24) + (c15 << 16) + (c14 << '\b') + c13;
                        j2 = j;
                        j3 = -1;
                        j11 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 5:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c17 = cArr[i2];
                    char c18 = cArr[i2 + 1];
                    char c19 = cArr[i2 + 2];
                    char c20 = cArr[i2 + 3];
                    char c21 = cArr[i2 + 4];
                    if ((c17 & 255) == c17 && (c18 & 255) == c18 && (c19 & 255) == c19 && (c20 & 255) == c20 && (c21 & 255) == c21) {
                        j = (((long) c21) << 32) + (((long) c20) << 24) + (((long) c19) << 16) + (((long) c18) << 8) + ((long) c17);
                        j2 = j;
                        j3 = -1;
                        j11 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 6:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c22 = cArr[i2];
                    char c23 = cArr[i2 + 1];
                    char c24 = cArr[i2 + 2];
                    char c25 = cArr[i2 + 3];
                    char c26 = cArr[i2 + 4];
                    char c27 = cArr[i2 + 5];
                    if ((c22 & 255) == c22 && (c23 & 255) == c23 && (c24 & 255) == c24 && (c25 & 255) == c25 && (c26 & 255) == c26 && (c27 & 255) == c27) {
                        j = (((long) c27) << 40) + (((long) c26) << 32) + (((long) c25) << 24) + (((long) c24) << 16) + (((long) c23) << 8) + ((long) c22);
                        j2 = j;
                        j3 = -1;
                        j11 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 7:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c28 = cArr[i2];
                    char c29 = cArr[i2 + 1];
                    char c30 = cArr[i2 + 2];
                    char c31 = cArr[i2 + 3];
                    char c32 = cArr[i2 + 4];
                    char c33 = cArr[i2 + 5];
                    char c34 = cArr[i2 + 6];
                    if ((c28 & 255) == c28 && (c29 & 255) == c29 && (c30 & 255) == c30 && (c31 & 255) == c31 && (c32 & 255) == c32 && (c33 & 255) == c33 && (c34 & 255) == c34) {
                        j = (((long) c34) << 48) + (((long) c33) << 40) + (((long) c32) << 32) + (((long) c31) << 24) + (((long) c30) << 16) + (((long) c29) << 8) + ((long) c28);
                        j2 = j;
                        j3 = -1;
                        j11 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 8:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c35 = cArr[i2];
                    char c36 = cArr[i2 + 1];
                    char c37 = cArr[i2 + 2];
                    char c38 = cArr[i2 + 3];
                    char c39 = cArr[i2 + 4];
                    char c40 = cArr[i2 + 5];
                    char c41 = cArr[i2 + 6];
                    char c42 = cArr[i2 + 7];
                    if ((c35 & 255) == c35 && (c36 & 255) == c36 && (c37 & 255) == c37 && (c38 & 255) == c38 && (c39 & 255) == c39 && (c40 & 255) == c40 && (c41 & 255) == c41 && (c42 & 255) == c42) {
                        j = (((long) c42) << 56) + (((long) c41) << 48) + (((long) c40) << 40) + (((long) c39) << 32) + (((long) c38) << 24) + (((long) c37) << 16) + (((long) c36) << 8) + ((long) c35);
                        j2 = j;
                        j3 = -1;
                        j11 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 9:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c43 = cArr[i2];
                    char c44 = cArr[i2 + 1];
                    char c45 = cArr[i2 + 2];
                    char c46 = cArr[i2 + 3];
                    char c47 = cArr[i2 + 4];
                    char c48 = cArr[i2 + 5];
                    char c49 = cArr[i2 + 6];
                    char c50 = cArr[i2 + 7];
                    char c51 = cArr[i2 + 8];
                    if ((c43 & 255) == c43 && (c44 & 255) == c44 && (c45 & 255) == c45 && (c46 & 255) == c46 && (c47 & 255) == c47 && (c48 & 255) == c48 && (c49 & 255) == c49 && (c50 & 255) == c50 && (c51 & 255) == c51) {
                        j4 = c43;
                        j5 = (((long) c51) << 56) + (((long) c50) << 48) + (((long) c49) << 40) + (((long) c48) << 32) + (((long) c47) << 24) + (((long) c46) << 16) + (((long) c45) << 8) + ((long) c44);
                        j11 = j5;
                        j2 = j4;
                        j3 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 10:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c52 = cArr[i2];
                    char c53 = cArr[i2 + 1];
                    char c54 = cArr[i2 + 2];
                    char c55 = cArr[i2 + 3];
                    char c56 = cArr[i2 + 4];
                    char c57 = cArr[i2 + 5];
                    char c58 = cArr[i2 + 6];
                    char c59 = cArr[i2 + 7];
                    char c60 = cArr[i2 + 8];
                    char c61 = cArr[i2 + 9];
                    if ((c52 & 255) == c52 && (c53 & 255) == c53 && (c54 & 255) == c54 && (c55 & 255) == c55 && (c56 & 255) == c56 && (c57 & 255) == c57 && (c58 & 255) == c58 && (c59 & 255) == c59 && (c60 & 255) == c60 && (c61 & 255) == c61) {
                        j4 = (c53 << '\b') + c52;
                        j6 = (((long) c61) << 56) + (((long) c60) << 48) + (((long) c59) << 40) + (((long) c58) << 32) + (((long) c57) << 24) + (((long) c56) << 16) + (((long) c55) << 8);
                        j7 = c54;
                        j5 = j6 + j7;
                        j11 = j5;
                        j2 = j4;
                        j3 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 11:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c62 = cArr[i2];
                    char c63 = cArr[i2 + 1];
                    char c64 = cArr[i2 + 2];
                    char c65 = cArr[i2 + 3];
                    char c66 = cArr[i2 + 4];
                    char c67 = cArr[i2 + 5];
                    char c68 = cArr[i2 + 6];
                    char c69 = cArr[i2 + 7];
                    char c70 = cArr[i2 + 8];
                    char c71 = cArr[i2 + 9];
                    char c72 = cArr[i2 + 10];
                    if ((c62 & 255) == c62 && (c63 & 255) == c63 && (c64 & 255) == c64 && (c65 & 255) == c65 && (c66 & 255) == c66 && (c67 & 255) == c67 && (c68 & 255) == c68 && (c69 & 255) == c69 && (c70 & 255) == c70 && (c71 & 255) == c71 && (c72 & 255) == c72) {
                        j4 = (c64 << 16) + (c63 << '\b') + c62;
                        j6 = (((long) c72) << 56) + (((long) c71) << 48) + (((long) c70) << 40) + (((long) c69) << 32) + (((long) c68) << 24) + (((long) c67) << 16) + (((long) c66) << 8);
                        j7 = c65;
                        j5 = j6 + j7;
                        j11 = j5;
                        j2 = j4;
                        j3 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 12:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c73 = cArr[i2];
                    char c74 = cArr[i2 + 1];
                    char c75 = cArr[i2 + 2];
                    char c76 = cArr[i2 + 3];
                    c = cArr[i2 + 4];
                    char c77 = cArr[i2 + 5];
                    char c78 = cArr[i2 + 6];
                    char c79 = cArr[i2 + 7];
                    char c80 = cArr[i2 + 8];
                    char c81 = cArr[i2 + 9];
                    char c82 = cArr[i2 + 10];
                    char c83 = cArr[i2 + 11];
                    if ((c73 & 255) == c73 && (c74 & 255) == c74 && (c75 & 255) == c75 && (c76 & 255) == c76 && (c & 255) == c && (c77 & 255) == c77 && (c78 & 255) == c78 && (c79 & 255) == c79 && (c80 & 255) == c80 && (c81 & 255) == c81 && (c82 & 255) == c82 && (c83 & 255) == c83) {
                        j8 = (c76 << 24) + (c75 << 16) + (c74 << '\b') + c73;
                        j9 = (((long) c83) << 56) + (((long) c82) << 48) + (((long) c81) << 40) + (((long) c80) << 32) + (((long) c79) << 24) + (((long) c78) << 16) + (((long) c77) << 8);
                        j10 = c;
                        long j12 = j9 + j10;
                        j2 = j8;
                        j11 = j12;
                        j3 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 13:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c84 = cArr[i2];
                    char c85 = cArr[i2 + 1];
                    char c86 = cArr[i2 + 2];
                    char c87 = cArr[i2 + 3];
                    char c88 = cArr[i2 + 4];
                    char c89 = cArr[i2 + 5];
                    char c90 = cArr[i2 + 6];
                    char c91 = cArr[i2 + 7];
                    char c92 = cArr[i2 + 8];
                    char c93 = cArr[i2 + 9];
                    char c94 = cArr[i2 + 10];
                    char c95 = cArr[i2 + 11];
                    char c96 = cArr[i2 + 12];
                    if ((c84 & 255) == c84 && (c85 & 255) == c85 && (c86 & 255) == c86 && (c87 & 255) == c87 && (c88 & 255) == c88 && (c89 & 255) == c89 && (c90 & 255) == c90 && (c91 & 255) == c91 && (c92 & 255) == c92 && (c93 & 255) == c93 && (c94 & 255) == c94 && (c95 & 255) == c95 && (c96 & 255) == c96) {
                        j8 = ((long) c84) + (((long) c88) << 32) + (((long) c87) << 24) + (((long) c86) << 16) + (((long) c85) << 8);
                        j9 = (((long) c96) << 56) + (((long) c95) << 48) + (((long) c94) << 40) + (((long) c93) << 32) + (((long) c92) << 24) + (((long) c91) << 16) + (((long) c90) << 8);
                        j10 = c89;
                        long j122 = j9 + j10;
                        j2 = j8;
                        j11 = j122;
                        j3 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 14:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c97 = cArr[i2];
                    char c98 = cArr[i2 + 1];
                    char c99 = cArr[i2 + 2];
                    char c100 = cArr[i2 + 3];
                    char c101 = cArr[i2 + 4];
                    char c102 = cArr[i2 + 5];
                    char c103 = cArr[i2 + 6];
                    char c104 = cArr[i2 + 7];
                    char c105 = cArr[i2 + 8];
                    char c106 = cArr[i2 + 9];
                    char c107 = cArr[i2 + 10];
                    char c108 = cArr[i2 + 11];
                    char c109 = cArr[i2 + 12];
                    char c110 = cArr[i2 + 13];
                    if ((c97 & 255) == c97 && (c98 & 255) == c98 && (c99 & 255) == c99 && (c100 & 255) == c100 && (c101 & 255) == c101 && (c102 & 255) == c102 && (c103 & 255) == c103 && (c104 & 255) == c104 && (c105 & 255) == c105 && (c106 & 255) == c106 && (c107 & 255) == c107 && (c108 & 255) == c108 && (c109 & 255) == c109 && (c110 & 255) == c110) {
                        j8 = ((long) c97) + (((long) c102) << 40) + (((long) c101) << 32) + (((long) c100) << 24) + (((long) c99) << 16) + (((long) c98) << 8);
                        j9 = (((long) c110) << 56) + (((long) c109) << 48) + (((long) c108) << 40) + (((long) c107) << 32) + (((long) c106) << 24) + (((long) c105) << 16) + (((long) c104) << 8);
                        j10 = c103;
                        long j1222 = j9 + j10;
                        j2 = j8;
                        j11 = j1222;
                        j3 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 15:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    char c111 = cArr[i2];
                    char c112 = cArr[i2 + 1];
                    char c113 = cArr[i2 + 2];
                    char c114 = cArr[i2 + 3];
                    char c115 = cArr[i2 + 4];
                    char c116 = cArr[i2 + 5];
                    char c117 = cArr[i2 + 6];
                    char c118 = cArr[i2 + 7];
                    char c119 = cArr[i2 + 8];
                    char c120 = cArr[i2 + 9];
                    char c121 = cArr[i2 + 10];
                    char c122 = cArr[i2 + 11];
                    char c123 = cArr[i2 + 12];
                    char c124 = cArr[i2 + 13];
                    char c125 = cArr[i2 + 14];
                    if ((c111 & 255) == c111 && (c112 & 255) == c112 && (c113 & 255) == c113 && (c114 & 255) == c114 && (c115 & 255) == c115 && (c116 & 255) == c116 && (c117 & 255) == c117 && (c118 & 255) == c118 && (c119 & 255) == c119 && (c120 & 255) == c120 && (c121 & 255) == c121 && (c122 & 255) == c122 && (c123 & 255) == c123 && (c124 & 255) == c124 && (c125 & 255) == c125) {
                        j8 = ((long) c111) + (((long) c117) << 48) + (((long) c116) << 40) + (((long) c115) << 32) + (((long) c114) << 24) + (((long) c113) << 16) + (((long) c112) << 8);
                        j9 = (((long) c125) << 56) + (((long) c124) << 48) + (((long) c123) << 40) + (((long) c122) << 32) + (((long) c121) << 24) + (((long) c120) << 16) + (((long) c119) << 8);
                        c = c118;
                        j10 = c;
                        long j12222 = j9 + j10;
                        j2 = j8;
                        j11 = j12222;
                        j3 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                case 16:
                    char c126 = cArr3[i5];
                    char c127 = cArr3[i5 + 1];
                    char c128 = cArr3[i5 + 2];
                    char c129 = cArr3[i5 + 3];
                    char c130 = cArr3[i5 + 4];
                    char c131 = cArr3[i5 + 5];
                    char c132 = cArr3[i5 + 6];
                    char c133 = cArr3[i5 + 7];
                    char c134 = cArr3[i5 + 8];
                    char c135 = cArr3[i5 + 9];
                    char c136 = cArr3[i5 + 10];
                    char c137 = cArr3[i5 + 11];
                    i = i11;
                    char c138 = cArr3[i5 + 12];
                    char c139 = cArr3[i5 + 13];
                    char c140 = cArr3[i5 + 14];
                    i2 = i5;
                    char c141 = cArr3[i5 + 15];
                    cArr = cArr3;
                    if ((c126 & 255) == c126 && (c127 & 255) == c127 && (c128 & 255) == c128 && (c129 & 255) == c129 && (c130 & 255) == c130 && (c131 & 255) == c131 && (c132 & 255) == c132 && (c133 & 255) == c133 && (c134 & 255) == c134 && (c135 & 255) == c135 && (c136 & 255) == c136 && (c137 & 255) == c137 && (c138 & 255) == c138 && (c139 & 255) == c139 && (c140 & 255) == c140 && (c141 & 255) == c141) {
                        j4 = (((long) c133) << 56) + (((long) c132) << 48) + (((long) c131) << 40) + (((long) c130) << 32) + (((long) c129) << 24) + (((long) c128) << 16) + (((long) c127) << 8) + ((long) c126);
                        j5 = (((long) c141) << 56) + (((long) c140) << 48) + (((long) c139) << 40) + (((long) c138) << 32) + (((long) c137) << 24) + (((long) c136) << 16) + (((long) c135) << 8) + ((long) c134);
                        j11 = j5;
                        j2 = j4;
                        j3 = -1;
                    }
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
                default:
                    i = i11;
                    cArr = cArr3;
                    i2 = i5;
                    j3 = -1;
                    j2 = -1;
                    j11 = -1;
                    break;
            }
            if (j2 == j3) {
                jSONReaderUTF16 = this;
                cArr2 = cArr;
                i3 = i;
                i4 = i2;
            } else if (j11 != j3) {
                long j13 = j2 ^ j11;
                JSONFactory.NameCacheEntry2[] nameCacheEntry2Arr = JSONFactory.NAME_CACHE2;
                int length = ((int) (j13 ^ (j13 >>> 32))) & (nameCacheEntry2Arr.length - 1);
                JSONFactory.NameCacheEntry2 nameCacheEntry2 = nameCacheEntry2Arr[length];
                if (nameCacheEntry2 == null) {
                    String str3 = this.str;
                    if (str3 != null) {
                        str2 = str3.substring(i2, i);
                    } else {
                        int i12 = i2;
                        str2 = new String(cArr, i12, i - i12);
                    }
                    String str4 = str2;
                    nameCacheEntry2Arr[length] = new JSONFactory.NameCacheEntry2(str4, j2, j11);
                    return str4;
                }
                jSONReaderUTF16 = this;
                cArr2 = cArr;
                i3 = i;
                i4 = i2;
                if (nameCacheEntry2.value0 == j2 && nameCacheEntry2.value1 == j11) {
                    return nameCacheEntry2.name;
                }
            } else {
                jSONReaderUTF16 = this;
                cArr2 = cArr;
                i3 = i;
                i4 = i2;
                NameCacheEntry[] nameCacheEntryArr = JSONFactory.NAME_CACHE;
                int length2 = ((int) ((j2 >>> 32) ^ j2)) & (nameCacheEntryArr.length - 1);
                NameCacheEntry nameCacheEntry = nameCacheEntryArr[length2];
                if (nameCacheEntry == null) {
                    String str5 = jSONReaderUTF16.str;
                    if (str5 != null) {
                        str = str5.substring(i4, i3);
                    } else {
                        str = new String(cArr2, i4, i3 - i4);
                    }
                    nameCacheEntryArr[length2] = new NameCacheEntry(str, j2);
                    return str;
                }
                if (nameCacheEntry.value == j2) {
                    return nameCacheEntry.name;
                }
            }
            String str6 = jSONReaderUTF16.str;
            if (str6 != null) {
                return str6.substring(i4, i3);
            }
            return new String(cArr2, i4, i3 - i4);
        }
        return getFieldName();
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
    public boolean skipName() {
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
            char[] r5 = r15.chars
        L27:
            int r6 = r1 + 1
            char r7 = r5[r1]
            r8 = 92
            if (r7 != r8) goto L40
            char r1 = r5[r6]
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
            if (r7 != r0) goto L9c
            int r0 = r15.end
            r7 = 26
            if (r6 != r0) goto L4a
        L48:
            r0 = r7
            goto L4f
        L4a:
            int r1 = r1 + 2
            char r0 = r5[r6]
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
            char r1 = r5[r6]
            r6 = r0
            r0 = r1
            goto L4f
        L6d:
            r12 = 58
            if (r0 != r12) goto L97
            int r0 = r15.end
            if (r6 != r0) goto L78
            r0 = r6
        L76:
            r6 = r7
            goto L7c
        L78:
            int r0 = r6 + 1
            char r6 = r5[r6]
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
            char r0 = r5[r0]
            r14 = r6
            r6 = r0
            r0 = r14
            goto L7c
        L92:
            r15.offset = r0
            r15.f4403ch = r6
            return r4
        L97:
            com.alibaba.fastjson2.JSONException r0 = com.alibaba.fastjson2.JSONReader.syntaxError(r0)
            throw r0
        L9c:
            r1 = r6
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.skipName():boolean");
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
    public int readInt32Value() {
        /*
            Method dump skipped, instruction units count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readInt32Value():int");
    }

    /* JADX WARN: Path cross not found for [B:73:0x00b8, B:123:?], limit reached: 122 */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0060 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062 A[LOOP:0: B:25:0x004a->B:36:0x0062, LOOP_END] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:83:0x00db -> B:75:0x00bc). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:79:0x00cf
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
    public java.lang.Integer readInt32() {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readInt32():java.lang.Integer");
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
    public long readInt64Value() {
        /*
            Method dump skipped, instruction units count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readInt64Value():long");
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
    public java.lang.Long readInt64() {
        /*
            Method dump skipped, instruction units count: 323
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readInt64():java.lang.Long");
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
    public double readDoubleValue() {
        /*
            Method dump skipped, instruction units count: 944
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readDoubleValue():double");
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
    public float readFloatValue() {
        /*
            Method dump skipped, instruction units count: 888
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readFloatValue():float");
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0083  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0072 -> B:25:0x0051). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void skipString() {
        int i;
        char c;
        boolean z;
        int i2;
        char cChar1;
        char c2 = this.f4403ch;
        int i3 = this.offset;
        char[] cArr = this.chars;
        int i4 = i3 + 1;
        char c3 = cArr[i3];
        while (true) {
            if (c3 != '\\') {
                if (c3 == c2) {
                    if (i4 < this.end) {
                        i = i4 + 1;
                        c = cArr[i4];
                    }
                } else {
                    if (i4 >= this.end) {
                        break;
                    }
                    i2 = i4 + 1;
                    cChar1 = cArr[i4];
                }
            } else {
                if (i4 >= this.end) {
                    throw new JSONException(info("illegal string, end"));
                }
                i2 = i4 + 1;
                char c4 = cArr[i4];
                if (c4 == '\\' || c4 == '\"') {
                    i4 += 2;
                    c3 = cArr[i2];
                } else if (c4 == 'u') {
                    int i5 = i4 + 5;
                    i4 += 6;
                    c3 = cArr[i5];
                } else {
                    cChar1 = char1(c4);
                }
            }
            char c5 = cChar1;
            i4 = i2;
            c3 = c5;
        }
        c = 26;
        if (c > ' ' && ((1 << c) & 4294981376L) != 0) {
            i = i4 + 1;
            c = cArr[i4];
            i4 = i;
            if (c > ' ') {
            }
            if (c != ',') {
            }
            this.comma = z;
            if (z) {
            }
            this.f4403ch = c;
            this.offset = i4;
        }
        z = c != ',';
        this.comma = z;
        if (z) {
            if (i4 >= this.end) {
                this.f4403ch = JSONLexer.EOI;
                this.offset = i4;
                return;
            }
            c = cArr[i4];
            while (c <= ' ' && ((1 << c) & 4294981376L) != 0) {
                i4++;
                if (i4 >= this.end) {
                    this.f4403ch = JSONLexer.EOI;
                    this.offset = i4;
                    return;
                }
                c = cArr[i4];
            }
            i4++;
        }
        this.f4403ch = c;
        this.offset = i4;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public String getString() {
        String str = this.stringValue;
        if (str != null) {
            return str;
        }
        int i = this.nameEnd;
        int i2 = this.nameBegin;
        int i3 = i - i2;
        if (!this.nameEscape) {
            return new String(this.chars, i2, i3);
        }
        char[] cArr = new char[this.nameLength];
        int i4 = 0;
        while (true) {
            char[] cArr2 = this.chars;
            char cChar4 = cArr2[i2];
            if (cChar4 == '\\') {
                int i5 = i2 + 1;
                char c = cArr2[i5];
                if (c == '\"' || c == '\\') {
                    i2 = i5;
                    cChar4 = c;
                } else if (c == 'u') {
                    char c2 = cArr2[i2 + 2];
                    char c3 = cArr2[i2 + 3];
                    char c4 = cArr2[i2 + 4];
                    i2 += 5;
                    cChar4 = JSONReader.char4(c2, c3, c4, cArr2[i2]);
                } else if (c == 'x') {
                    char c5 = cArr2[i2 + 2];
                    i2 += 3;
                    cChar4 = JSONReader.char2(c5, cArr2[i2]);
                } else {
                    cChar4 = char1(c);
                    i2 = i5;
                }
            } else if (cChar4 == '\"') {
                String str2 = new String(cArr);
                this.stringValue = str2;
                return str2;
            }
            cArr[i4] = cChar4;
            i2++;
            i4++;
        }
    }

    public void readString0() {
        char[] cArr;
        String str;
        char c = this.f4403ch;
        int i = this.offset;
        this.valueEscape = false;
        int i2 = i;
        int i3 = 0;
        while (true) {
            cArr = this.chars;
            char c2 = cArr[i2];
            if (c2 == '\\') {
                this.valueEscape = true;
                int i4 = i2 + 1;
                char c3 = cArr[i4];
                if (c3 == 'u') {
                    i4 = i2 + 5;
                } else if (c3 == 'x') {
                    i4 = i2 + 3;
                }
                i2 = i4 + 1;
            } else if (c2 == c) {
                break;
            } else {
                i2++;
            }
            i3++;
        }
        if (this.valueEscape) {
            char[] cArr2 = new char[i3];
            int i5 = 0;
            while (true) {
                char[] cArr3 = this.chars;
                char cChar4 = cArr3[i];
                if (cChar4 == '\\') {
                    int i6 = i + 1;
                    char c4 = cArr3[i6];
                    if (c4 == '\"' || c4 == '\\') {
                        i = i6;
                        cChar4 = c4;
                    } else if (c4 == 'u') {
                        char c5 = cArr3[i + 2];
                        char c6 = cArr3[i + 3];
                        char c7 = cArr3[i + 4];
                        i += 5;
                        cChar4 = JSONReader.char4(c5, c6, c7, cArr3[i]);
                    } else if (c4 == 'x') {
                        char c8 = cArr3[i + 2];
                        i += 3;
                        cChar4 = JSONReader.char2(c8, cArr3[i]);
                    } else {
                        cChar4 = char1(c4);
                        i = i6;
                    }
                } else if (cChar4 == '\"') {
                    break;
                }
                cArr2[i5] = cChar4;
                i++;
                i5++;
            }
            str = new String(cArr2);
            i2 = i;
        } else {
            int i7 = this.offset;
            str = new String(cArr, i7, i2 - i7);
        }
        int i8 = i2 + 1;
        char c9 = i8 == this.end ? (char) 26 : this.chars[i8];
        while (c9 <= ' ' && ((1 << c9) & 4294981376L) != 0) {
            i8++;
            c9 = this.chars[i8];
        }
        boolean z = c9 == ',';
        this.comma = z;
        if (z) {
            char[] cArr4 = this.chars;
            this.offset = i8 + 2;
            this.f4403ch = cArr4[i8 + 1];
            while (true) {
                char c10 = this.f4403ch;
                if (c10 > ' ' || ((1 << c10) & 4294981376L) == 0) {
                    break;
                }
                int i9 = this.offset;
                if (i9 >= this.end) {
                    this.f4403ch = JSONLexer.EOI;
                } else {
                    char[] cArr5 = this.chars;
                    this.offset = i9 + 1;
                    this.f4403ch = cArr5[i9];
                }
            }
        } else {
            this.offset = i8 + 1;
            this.f4403ch = c9;
        }
        this.stringValue = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:89:0x012c, code lost:
    
        r9 = r5;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String readString() {
        String str;
        char cChar1;
        char[] cArr = this.chars;
        char c = this.f4403ch;
        if (c == '\"' || c == '\'') {
            int i = this.offset;
            int i2 = i;
            int i3 = 0;
            boolean z = false;
            while (i2 < this.end) {
                char c2 = cArr[i2];
                if (c2 == '\\') {
                    int i4 = i2 + 1;
                    char c3 = cArr[i4];
                    if (c3 == 'u') {
                        i4 = i2 + 5;
                    } else if (c3 == 'x') {
                        i4 = i2 + 3;
                    }
                    i2 = i4 + 1;
                    z = true;
                } else {
                    if (c2 == c) {
                        if (z) {
                            char[] cArr2 = new char[i3];
                            int i5 = 0;
                            while (true) {
                                char cChar2 = cArr[i];
                                if (cChar2 == '\\') {
                                    int i6 = i + 1;
                                    char c4 = cArr[i6];
                                    if (c4 == '\"' || c4 == '\\') {
                                        i = i6;
                                        cChar2 = c4;
                                    } else {
                                        if (c4 == 'b') {
                                            cChar1 = '\b';
                                        } else if (c4 == 'f') {
                                            cChar1 = '\f';
                                        } else if (c4 == 'n') {
                                            cChar1 = '\n';
                                        } else if (c4 == 'r') {
                                            cChar1 = '\r';
                                        } else if (c4 == 'x') {
                                            char c5 = cArr[i + 2];
                                            i += 3;
                                            cChar2 = JSONReader.char2(c5, cArr[i]);
                                        } else if (c4 == 't') {
                                            cChar1 = '\t';
                                        } else if (c4 == 'u') {
                                            char c6 = cArr[i + 2];
                                            char c7 = cArr[i + 3];
                                            char c8 = cArr[i + 4];
                                            i += 5;
                                            cChar2 = JSONReader.char4(c6, c7, c8, cArr[i]);
                                        } else {
                                            cChar1 = char1(c4);
                                        }
                                        cChar2 = cChar1;
                                        i = i6;
                                    }
                                } else if (cChar2 == c) {
                                    break;
                                }
                                cArr2[i5] = cChar2;
                                i++;
                                i5++;
                            }
                            str = new String(cArr2);
                            i2 = i;
                        } else {
                            String str2 = this.str;
                            if (str2 != null) {
                                str = str2.substring(this.offset, i2);
                            } else {
                                int i7 = this.offset;
                                str = new String(cArr, i7, i2 - i7);
                            }
                        }
                        if ((this.context.features & JSONReader.Feature.TrimString.mask) != 0) {
                            str = str.trim();
                        }
                        int i8 = i2 + 1;
                        int i9 = this.end;
                        char c9 = JSONLexer.EOI;
                        if (i8 != i9) {
                            int i10 = i2 + 2;
                            char c10 = cArr[i8];
                            while (c10 <= ' ' && ((1 << c10) & 4294981376L) != 0) {
                                if (i10 == this.end) {
                                    i8 = i10;
                                } else {
                                    char c11 = cArr[i10];
                                    i10++;
                                    c10 = c11;
                                }
                            }
                            boolean z2 = c10 == ',';
                            this.comma = z2;
                            if (!z2) {
                                c9 = c10;
                            } else if (i10 != this.end) {
                                int i11 = i10 + 1;
                                char c12 = cArr[i10];
                                while (true) {
                                    i10 = i11;
                                    if (c12 > ' ' || ((1 << c12) & 4294981376L) == 0) {
                                        break;
                                    }
                                    if (i10 == this.end) {
                                        break;
                                    }
                                    i11 = i10 + 1;
                                    c12 = cArr[i10];
                                }
                            }
                            this.f4403ch = c9;
                            this.offset = i10;
                            return str;
                        }
                        this.f4403ch = JSONLexer.EOI;
                        this.comma = false;
                        this.offset = i8;
                        return str;
                    }
                    i2++;
                }
                i3++;
            }
            throw new JSONException(info("invalid escape character EOI"));
        }
        return readStringNotMatch();
    }

    /* JADX WARN: Path cross not found for [B:94:0x011a, B:12:0x002d], limit reached: 229 */
    /* JADX WARN: Path cross not found for [B:94:0x011a, B:4:0x0019], limit reached: 229 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00aa -> B:175:0x01f6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:176:0x01f8
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.checkLoopExits(LoopRegionMaker.java:226)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.makeLoopRegion(LoopRegionMaker.java:196)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:63)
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
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:102)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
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
    public void skipValue() {
        /*
            Method dump skipped, instruction units count: 654
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.skipValue():void");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public void skipComment() {
        boolean z;
        boolean z2;
        char c;
        int i = this.offset;
        int i2 = i + 1;
        if (i2 >= this.end) {
            throw new JSONException(info());
        }
        char[] cArr = this.chars;
        char c2 = cArr[i];
        if (c2 == '*') {
            z = true;
        } else if (c2 != '/') {
            return;
        } else {
            z = false;
        }
        int i3 = i + 2;
        char c3 = cArr[i2];
        while (true) {
            if (z) {
                if (c3 == '*' && i3 <= this.end && cArr[i3] == '/') {
                    i3++;
                }
            } else {
                z2 = c3 == '\n';
            }
            c = JSONLexer.EOI;
            if (z2) {
                if (i3 < this.end) {
                    char c4 = cArr[i3];
                    while (c4 <= ' ' && ((1 << c4) & 4294981376L) != 0) {
                        i3++;
                        if (i3 >= this.end) {
                            break;
                        } else {
                            c4 = cArr[i3];
                        }
                    }
                    c = c4;
                    i3++;
                }
            } else {
                if (i3 >= this.end) {
                    break;
                }
                c3 = cArr[i3];
                i3++;
            }
        }
        this.f4403ch = c;
        this.offset = i3;
        if (c == '/') {
            skipComment();
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x004f -> B:11:0x003e). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:14:0x0045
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
    public void readNumber0() {
        /*
            Method dump skipped, instruction units count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readNumber0():void");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean readIfNull() {
        int i;
        char c;
        char[] cArr = this.chars;
        int i2 = this.offset;
        if (this.f4403ch != 'n' || cArr[i2] != 'u' || cArr[i2 + 1] != 'l' || cArr[i2 + 2] != 'l') {
            return false;
        }
        int i3 = i2 + 3;
        char c2 = i3 == this.end ? (char) 26 : cArr[i3];
        int i4 = i2 + 4;
        while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
            if (i4 == this.end) {
                c2 = 26;
            } else {
                c2 = cArr[i4];
                i4++;
            }
        }
        boolean z = c2 == ',';
        this.comma = z;
        if (z) {
            if (i4 == this.end) {
                i = i4;
                c = 26;
            } else {
                i = i4 + 1;
                c = cArr[i4];
            }
            loop1: while (true) {
                int i5 = i;
                c2 = c;
                i4 = i5;
                while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
                    if (i4 == this.end) {
                        c2 = 26;
                    }
                }
                i = i4 + 1;
                c = cArr[i4];
            }
        }
        this.f4403ch = c2;
        this.offset = i4;
        return true;
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:50:0x009c -> B:44:0x008c). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:46:0x0091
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
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:96)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    @Override // com.alibaba.fastjson2.JSONReader
    public java.util.Date readNullOrNewDate() {
        /*
            Method dump skipped, instruction units count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readNullOrNewDate():java.util.Date");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean isArray() {
        return this.f4403ch == '[';
    }

    public boolean isNull() {
        int i;
        return this.f4403ch == 'n' && (i = this.offset) < this.end && this.chars[i] == 'u';
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public boolean nextIfNull() {
        if (this.f4403ch != 'n') {
            return false;
        }
        int i = this.offset;
        if (i + 2 >= this.end || this.chars[i] != 'u') {
            return false;
        }
        readNull();
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public void readNull() {
        int i;
        char c;
        char[] cArr = this.chars;
        int i2 = this.offset;
        if (cArr[i2] == 'u' && cArr[i2 + 1] == 'l' && cArr[i2 + 2] == 'l') {
            int i3 = i2 + 3;
            char c2 = i3 == this.end ? (char) 26 : cArr[i3];
            int i4 = i2 + 4;
            while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
                if (i4 == this.end) {
                    c2 = 26;
                } else {
                    c2 = cArr[i4];
                    i4++;
                }
            }
            boolean z = c2 == ',';
            this.comma = z;
            if (z) {
                if (i4 == this.end) {
                    i = i4;
                    c = 26;
                } else {
                    i = i4 + 1;
                    c = cArr[i4];
                }
                loop1: while (true) {
                    int i5 = i;
                    c2 = c;
                    i4 = i5;
                    while (c2 <= ' ' && ((1 << c2) & 4294981376L) != 0) {
                        if (i4 == this.end) {
                            c2 = 26;
                        }
                    }
                    i = i4 + 1;
                    c = cArr[i4];
                }
            }
            this.f4403ch = c2;
            this.offset = i4;
            return;
        }
        throw new JSONException("json syntax error, not match null, offset " + i2);
    }

    /* JADX WARN: Path cross not found for [B:195:0x029d, B:246:?], limit reached: 249 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:206:0x02c2 -> B:197:0x02a1). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:202:0x02b5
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
    public java.math.BigDecimal readBigDecimal() {
        /*
            Method dump skipped, instruction units count: 780
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readBigDecimal():java.math.BigDecimal");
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
    public java.util.UUID readUUID() {
        /*
            Method dump skipped, instruction units count: 328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readUUID():java.util.UUID");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public int getStringLength() {
        int i;
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        int i2 = this.offset;
        char[] cArr = this.chars;
        int i3 = i2 + 8;
        if (i3 >= this.end || i3 >= cArr.length || cArr[i2] == c || cArr[i2 + 1] == c || cArr[i2 + 2] == c || cArr[i2 + 3] == c || cArr[i2 + 4] == c || cArr[i2 + 5] == c || cArr[i2 + 6] == c || cArr[i2 + 7] == c) {
            i = 0;
        } else {
            i = 8;
            i2 = i3;
        }
        while (i2 < this.end && cArr[i2] != c) {
            i2++;
            i++;
        }
        return i;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public LocalDateTime readLocalDateTime14() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime14 = DateUtils.parseLocalDateTime14(this.chars, this.offset);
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
    public LocalDateTime readLocalDateTime12() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime12 = DateUtils.parseLocalDateTime12(this.chars, this.offset);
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
    public LocalDateTime readLocalDateTime16() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime16 = DateUtils.parseLocalDateTime16(this.chars, this.offset);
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
    public LocalDateTime readLocalDateTime17() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime17 = DateUtils.parseLocalDateTime17(this.chars, this.offset);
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
    public LocalDateTime readLocalDateTime18() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime18 = DateUtils.parseLocalDateTime18(this.chars, this.offset);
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
    public LocalDate readLocalDate8() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("localDate only support string input");
        }
        try {
            LocalDate localDate8 = DateUtils.parseLocalDate8(this.chars, this.offset);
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
    public LocalDate readLocalDate9() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("localDate only support string input");
        }
        try {
            LocalDate localDate9 = DateUtils.parseLocalDate9(this.chars, this.offset);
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
    public LocalDate readLocalDate10() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("localDate only support string input");
        }
        try {
            LocalDate localDate10 = DateUtils.parseLocalDate10(this.chars, this.offset);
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
    public LocalDate readLocalDate11() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("localDate only support string input");
        }
        LocalDate localDate11 = DateUtils.parseLocalDate11(this.chars, this.offset);
        if (localDate11 == null) {
            return null;
        }
        this.offset += 12;
        next();
        boolean z = this.f4403ch == ',';
        this.comma = z;
        if (z) {
            next();
        }
        return localDate11;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007f  */
    @Override // com.alibaba.fastjson2.JSONReader
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ZonedDateTime readZonedDateTimeX(int i) {
        ZonedDateTime zonedDateTime;
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        if (i < 19) {
            return null;
        }
        if (i == 30) {
            char[] cArr = this.chars;
            int i2 = this.offset;
            if (cArr[i2 + 29] == 'Z') {
                zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime29(cArr, i2), ZoneId.UTC);
            } else if (i == 29) {
                char[] cArr2 = this.chars;
                int i3 = this.offset;
                if (cArr2[i3 + 28] == 'Z') {
                    zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime28(cArr2, i3), ZoneId.UTC);
                } else if (i == 28) {
                    char[] cArr3 = this.chars;
                    int i4 = this.offset;
                    if (cArr3[i4 + 27] == 'Z') {
                        zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime27(cArr3, i4), ZoneId.UTC);
                    } else if (i == 27) {
                        char[] cArr4 = this.chars;
                        int i5 = this.offset;
                        if (cArr4[i5 + 26] == 'Z') {
                            zonedDateTime = ZonedDateTime.m1934of(DateUtils.parseLocalDateTime26(cArr4, i5), ZoneId.UTC);
                        } else {
                            zonedDateTime = DateUtils.parseZonedDateTime(this.chars, this.offset, i, this.context.zoneId);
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
    public LocalDateTime readLocalDateTime19() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime19 = DateUtils.parseLocalDateTime19(this.chars, this.offset);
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
    public LocalDateTime readLocalDateTime20() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTime20 = DateUtils.parseLocalDateTime20(this.chars, this.offset);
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
    public long readMillis19() {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        int i = this.offset;
        if (i + 18 >= this.end) {
            this.wasNull = true;
            return 0L;
        }
        long millis19 = DateUtils.parseMillis19(this.chars, i, this.context.zoneId);
        char[] cArr = this.chars;
        int i2 = this.offset;
        if (cArr[i2 + 19] != c) {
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
    public LocalDateTime readLocalDateTimeX(int i) {
        char c = this.f4403ch;
        if (c != '\"' && c != '\'') {
            throw new JSONException("date only support string input");
        }
        LocalDateTime localDateTimeX = DateUtils.parseLocalDateTimeX(this.chars, this.offset, i);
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

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:78:0x00f5 -> B:71:0x00db). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:95:0x0121 -> B:88:0x010f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Not found exit edge by exit block: B:74:0x00ea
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
    public boolean readBoolValue() {
        /*
            Method dump skipped, instruction units count: 442
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.JSONReaderUTF16.readBoolValue():boolean");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    public String info(String str) {
        int i = 1;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (!(i2 < this.offset) || !(i2 < this.end)) {
                break;
            }
            if (this.chars[i2] == '\n') {
                i++;
                i3 = 1;
            }
            i2++;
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
        sb.append(i);
        sb.append(", column ");
        sb.append(i3);
        sb.append(", fastjson-version ");
        sb.append("2.0.47");
        sb.append(i <= 1 ? ' ' : '\n');
        char[] cArr = this.chars;
        int i4 = this.start;
        int i5 = this.length;
        if (i5 >= 65535) {
            i5 = 65535;
        }
        sb.append(cArr, i4, i5);
        return sb.toString();
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        int i = this.cacheIndex;
        if (i != -1) {
            char[] cArr = this.chars;
            if (cArr.length < 1048576) {
                JSONFactory.CHARS_UPDATER.lazySet(JSONFactory.CACHE_ITEMS[i], cArr);
            }
        }
        Closeable closeable = this.input;
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }
}
