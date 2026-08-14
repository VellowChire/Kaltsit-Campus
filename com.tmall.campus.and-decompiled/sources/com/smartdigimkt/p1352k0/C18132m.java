package com.smartdigimkt.p1352k0;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.smartdigimkt.p1315e0.AbstractC17745b;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.C17781y;
import com.smartdigimkt.p1340i0.C18034c;
import com.smartdigimkt.p1340i0.C18035d;
import com.smartdigimkt.p1346j0.C18090a;
import com.smartdigimkt.p1346j0.C18091b;
import com.smartdigimkt.p1346j0.C18097h;
import com.smartdigimkt.p1346j0.C18099j;
import com.smartdigimkt.p1346j0.InterfaceC18093d;
import com.smartdigimkt.p1346j0.InterfaceC18094e;
import com.smartdigimkt.p1346j0.InterfaceC18100k;
import com.smartdigimkt.p1395r0.C18543e0;
import com.smartdigimkt.p1395r0.C18550i;
import com.smartdigimkt.p1420v0.AbstractC19090j;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19092l;
import java.io.EOFException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.k0.m */
/* JADX INFO: loaded from: classes6.dex */
public final class C18132m implements InterfaceC18093d {

    /* JADX INFO: renamed from: D */
    public static final int f67295D = AbstractC19100t.m78036a("seig");

    /* JADX INFO: renamed from: E */
    public static final byte[] f67296E = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};

    /* JADX INFO: renamed from: F */
    public static final C17775s f67297F = new C17775s(null, null, "application/x-emsg", null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, LongCompanionObject.MAX_VALUE, null, null, null);

    /* JADX INFO: renamed from: A */
    public C18543e0[] f67298A;

    /* JADX INFO: renamed from: B */
    public C18543e0[] f67299B;

    /* JADX INFO: renamed from: C */
    public boolean f67300C;

    /* JADX INFO: renamed from: a */
    public final int f67301a;

    /* JADX INFO: renamed from: b */
    public final List f67302b;

    /* JADX INFO: renamed from: c */
    public final SparseArray f67303c;

    /* JADX INFO: renamed from: d */
    public final C19092l f67304d;

    /* JADX INFO: renamed from: e */
    public final C19092l f67305e;

    /* JADX INFO: renamed from: f */
    public final C19092l f67306f;

    /* JADX INFO: renamed from: g */
    public final C19092l f67307g;

    /* JADX INFO: renamed from: h */
    public final byte[] f67308h;

    /* JADX INFO: renamed from: i */
    public final ArrayDeque f67309i;

    /* JADX INFO: renamed from: j */
    public final ArrayDeque f67310j;

    /* JADX INFO: renamed from: k */
    public int f67311k;

    /* JADX INFO: renamed from: l */
    public int f67312l;

    /* JADX INFO: renamed from: m */
    public long f67313m;

    /* JADX INFO: renamed from: n */
    public int f67314n;

    /* JADX INFO: renamed from: o */
    public C19092l f67315o;

    /* JADX INFO: renamed from: p */
    public long f67316p;

    /* JADX INFO: renamed from: q */
    public int f67317q;

    /* JADX INFO: renamed from: r */
    public long f67318r;

    /* JADX INFO: renamed from: s */
    public long f67319s;

    /* JADX INFO: renamed from: t */
    public long f67320t;

    /* JADX INFO: renamed from: u */
    public C18131l f67321u;

    /* JADX INFO: renamed from: v */
    public int f67322v;

    /* JADX INFO: renamed from: w */
    public int f67323w;

    /* JADX INFO: renamed from: x */
    public int f67324x;

    /* JADX INFO: renamed from: y */
    public boolean f67325y;

    /* JADX INFO: renamed from: z */
    public InterfaceC18094e f67326z;

    public C18132m() {
        List listEmptyList = Collections.emptyList();
        this.f67301a = 0;
        this.f67302b = Collections.unmodifiableList(listEmptyList);
        this.f67307g = new C19092l(16);
        this.f67304d = new C19092l(AbstractC19090j.f70340a);
        this.f67305e = new C19092l(5);
        this.f67306f = new C19092l();
        this.f67308h = new byte[16];
        this.f67309i = new ArrayDeque();
        this.f67310j = new ArrayDeque();
        this.f67303c = new SparseArray();
        this.f67319s = -9223372036854775807L;
        this.f67318r = -9223372036854775807L;
        this.f67320t = -9223372036854775807L;
        this.f67311k = 0;
        this.f67314n = 0;
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18093d
    /* JADX INFO: renamed from: a */
    public final boolean mo77191a(C18091b c18091b) {
        return AbstractC18137r.m77233a(c18091b, true);
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18093d
    /* JADX INFO: renamed from: a */
    public final void mo77190a(InterfaceC18094e interfaceC18094e) {
        this.f67326z = interfaceC18094e;
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18093d
    /* JADX INFO: renamed from: a */
    public final void mo77189a(long j, long j2) {
        int size = this.f67303c.size();
        for (int i = 0; i < size; i++) {
            ((C18131l) this.f67303c.valueAt(i)).m77220a();
        }
        this.f67310j.clear();
        this.f67317q = 0;
        this.f67318r = j2;
        this.f67309i.clear();
        this.f67311k = 0;
        this.f67314n = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x020c, code lost:
    
        if (r27.f67325y == false) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x020e, code lost:
    
        r27.f67306f.m78012b(r5);
        r1.m77185a(r27.f67306f.f70348a, 0, r27.f67324x, false);
        r8.m77525a(r27.f67324x, r27.f67306f);
        r5 = r27.f67324x;
        r7 = r27.f67306f;
        r7 = com.smartdigimkt.p1420v0.AbstractC19090j.m78005a(r7.f70350c, r7.f70348a);
        r27.f67306f.m78014c("video/hevc".equals(r4.f67387f.f65788f) ? 1 : 0);
        r6 = r27.f67306f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x023f, code lost:
    
        if (r7 < 0) goto L383;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0244, code lost:
    
        if (r7 > r6.f70348a.length) goto L384;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0246, code lost:
    
        r6.f70350c = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0249, code lost:
    
        r6.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0251, code lost:
    
        throw new java.lang.IllegalArgumentException();
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0252, code lost:
    
        r5 = r8.m77523a(r1, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0256, code lost:
    
        r27.f67323w += r5;
        r27.f67324x -= r5;
        r6 = 1;
        r7 = 0;
        r12 = 6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0266, code lost:
    
        r5 = r27.f67323w;
        r6 = r27.f67322v;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x026a, code lost:
    
        if (r5 >= r6) goto L393;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x026c, code lost:
    
        r27.f67323w += r8.m77523a(r1, r6 - r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0277, code lost:
    
        r1 = r3.f67407k[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x027d, code lost:
    
        if (r3.f67408l == false) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x027f, code lost:
    
        r1 = (r1 ? 1 : 0) | 1073741824;
        r2 = r3.f67410n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0284, code lost:
    
        if (r2 == null) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0287, code lost:
    
        r2 = r3.f67397a.f67279a;
        r3 = r4.f67392k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x028d, code lost:
    
        if (r3 != null) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x028f, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0291, code lost:
    
        r2 = r3[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0293, code lost:
    
        r22 = r1;
        r25 = r2.f67394b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x029a, code lost:
    
        r22 = r1 ? 1 : 0;
        r25 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x029e, code lost:
    
        r8.m77527a(r10, r22, r27.f67322v, 0, r25);
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x02b1, code lost:
    
        if (r27.f67310j.isEmpty() != false) goto L389;
     */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x02b3, code lost:
    
        r1 = (com.smartdigimkt.p1352k0.C18130k) r27.f67310j.removeFirst();
        r27.f67317q -= r1.f67284b;
        r2 = r1.f67283a + r10;
        r4 = r27.f67298A;
        r5 = r4.length;
        r6 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x02c9, code lost:
    
        if (r6 >= r5) goto L392;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x02cb, code lost:
    
        r4[r6].m77527a(r2, 1, r1.f67284b, r27.f67317q, null);
        r6 = r6 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02e1, code lost:
    
        r1 = r27.f67321u;
        r1.f67289e++;
        r2 = r1.f67290f + 1;
        r1.f67290f = r2;
        r4 = r1.f67286b.f67403g;
        r5 = r1.f67291g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x02f6, code lost:
    
        if (r2 != r4[r5]) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x02f8, code lost:
    
        r1.f67291g = r5 + 1;
        r2 = 0;
        r1.f67290f = 0;
        r27.f67321u = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0303, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0305, code lost:
    
        r27.f67311k = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0307, code lost:
    
        return r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007c, code lost:
    
        r2 = r27.f67321u;
        r3 = r2.f67286b.f67404h;
        r4 = r2.f67289e;
        r3 = r3[r4];
        r27.f67322v = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x008a, code lost:
    
        if (r4 >= r2.f67292h) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x008c, code lost:
    
        r1.m77186b(r3);
        r1 = r27.f67321u;
        r2 = r1.f67286b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0095, code lost:
    
        if (r2.f67408l != false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0098, code lost:
    
        r3 = r2.f67412p;
        r4 = r2.f67397a.f67279a;
        r2 = r2.f67410n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a0, code lost:
    
        if (r2 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:394:?, code lost:
    
        return 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a3, code lost:
    
        r2 = r1.f67287c.f67392k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a7, code lost:
    
        if (r2 != null) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ab, code lost:
    
        r2 = r2[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00ad, code lost:
    
        r2 = r2.f67395c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00af, code lost:
    
        if (r2 == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b1, code lost:
    
        r3.m78014c(r3.f70349b + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
    
        if (r1.f67286b.f67409m[r1.f67289e] == false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00c1, code lost:
    
        r3.m78014c(r3.f70349b + (r3.m78021j() * 6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cc, code lost:
    
        r1 = r27.f67321u;
        r1.f67289e++;
        r2 = r1.f67290f + 1;
        r1.f67290f = r2;
        r3 = r1.f67286b.f67403g;
        r4 = r1.f67291g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e0, code lost:
    
        if (r2 != r3[r4]) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e2, code lost:
    
        r1.f67291g = r4 + 1;
        r1.f67290f = 0;
        r27.f67321u = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00e9, code lost:
    
        r27.f67311k = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00f3, code lost:
    
        if (r2.f67287c.f67388g != 1) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00f5, code lost:
    
        r27.f67322v = r3 - 8;
        r1.m77186b(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00fd, code lost:
    
        r2 = r27.f67321u;
        r3 = r2.f67286b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0103, code lost:
    
        if (r3.f67408l != false) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0105, code lost:
    
        r4 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0107, code lost:
    
        r4 = r3.f67397a.f67279a;
        r8 = r3.f67410n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010d, code lost:
    
        if (r8 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0110, code lost:
    
        r8 = r2.f67287c.f67392k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0114, code lost:
    
        if (r8 != null) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0116, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0118, code lost:
    
        r8 = r8[r4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011a, code lost:
    
        r4 = r8.f67395c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x011c, code lost:
    
        if (r4 == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x011e, code lost:
    
        r8 = r3.f67412p;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0121, code lost:
    
        r4 = r8.f67396d;
        r8 = r2.f67294j;
        r9 = r4.length;
        r8.f70348a = r4;
        r8.f70350c = r9;
        r8.f70349b = 0;
        r4 = r4.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x012d, code lost:
    
        r3 = r3.f67409m[r2.f67289e];
        r9 = r2.f67293i;
        r10 = r9.f70348a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0137, code lost:
    
        if (r3 == false) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0139, code lost:
    
        r11 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x013c, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x013d, code lost:
    
        r10[0] = (byte) (r11 | r4);
        r9.m78014c(0);
        r2.f67285a.m77525a(1, r2.f67293i);
        r2.f67285a.m77525a(r4, r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0150, code lost:
    
        if (r3 != false) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0152, code lost:
    
        r4 = r4 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0154, code lost:
    
        r3 = r2.f67286b.f67412p;
        r8 = r3.m78021j();
        r3.m78014c(r3.f70349b - 2);
        r8 = (r8 * 6) + 2;
        r2.f67285a.m77525a(r8, r3);
        r4 = (r4 + 1) + r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x016d, code lost:
    
        r27.f67323w = r4;
        r27.f67322v += r4;
        r27.f67311k = 4;
        r27.f67324x = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0179, code lost:
    
        r2 = r27.f67321u;
        r3 = r2.f67286b;
        r4 = r2.f67287c;
        r8 = r2.f67285a;
        r2 = r2.f67289e;
        r10 = (r3.f67406j[r2] + ((long) r3.f67405i[r2])) * 1000;
        r9 = r4.f67391j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0192, code lost:
    
        if (r9 == 0) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0194, code lost:
    
        r13 = r27.f67305e.f70348a;
        r13[0] = 0;
        r13[1] = 0;
        r13[2] = 0;
        r14 = r9 + 1;
        r9 = 4 - r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01a8, code lost:
    
        if (r27.f67323w >= r27.f67322v) goto L381;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01aa, code lost:
    
        r5 = r27.f67324x;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x01af, code lost:
    
        if (r5 != 0) goto L382;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01b1, code lost:
    
        r1.m77185a(r13, r9, r14, r7);
        r27.f67305e.m78014c(r7);
        r27.f67324x = r27.f67305e.m78019h() - r6;
        r27.f67304d.m78014c(r7);
        r8.m77525a(4, r27.f67304d);
        r8.m77525a(r6, r27.f67305e);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01d5, code lost:
    
        if (r27.f67299B.length <= 0) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01d7, code lost:
    
        r5 = r4.f67387f.f65788f;
        r16 = r13[4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x01e4, code lost:
    
        if ("video/avc".equals(r5) == false) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x01e8, code lost:
    
        if ((r16 & 31) == r12) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01ee, code lost:
    
        if ("video/hevc".equals(r5) == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01f5, code lost:
    
        if (((r16 & 126) >> r6) != 39) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01f7, code lost:
    
        r5 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01f9, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01fa, code lost:
    
        r27.f67325y = r5;
        r27.f67323w += 5;
        r27.f67322v += r9;
        r7 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.smartdigimkt.j0.b] */
    /* JADX WARN: Type inference failed for: r1v24, types: [com.smartdigimkt.j0.b] */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v51 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r5v12, types: [com.smartdigimkt.v0.l] */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v29 */
    /* JADX WARN: Type inference failed for: r5v8, types: [com.smartdigimkt.v0.l] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.smartdigimkt.r0.e0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.smartdigimkt.p1346j0.InterfaceC18093d
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int mo77188a(C18091b c18091b, C18097h c18097h) throws InterruptedException, C17781y, EOFException {
        C18543e0[] c18543e0Arr;
        long jM78020i;
        long jM78020i2;
        ?? r1 = c18091b;
        while (true) {
            int i = this.f67311k;
            int i2 = 1;
            ?? r7 = 0;
            if (i == 0) {
                if (this.f67314n == 0) {
                    if (!r1.m77185a(this.f67307g.f70348a, 0, 8, true)) {
                        return -1;
                    }
                    this.f67314n = 8;
                    this.f67307g.m78014c(0);
                    this.f67313m = this.f67307g.m78017f();
                    this.f67312l = this.f67307g.m78008a();
                }
                long j = this.f67313m;
                if (j == 1) {
                    r1.m77185a(this.f67307g.f70348a, 8, 8, false);
                    this.f67314n += 8;
                    this.f67313m = this.f67307g.m78020i();
                } else if (j == 0) {
                    long j2 = r1.f67114c;
                    if (j2 == -1 && !this.f67309i.isEmpty()) {
                        j2 = ((C18120a) this.f67309i.peek()).f67158P0;
                    }
                    if (j2 != -1) {
                        this.f67313m = (j2 - r1.f67115d) + ((long) this.f67314n);
                    }
                }
                long j3 = this.f67313m;
                long j4 = this.f67314n;
                if (j3 >= j4) {
                    long j5 = r1.f67115d - j4;
                    if (this.f67312l == AbstractC18122c.f67184L) {
                        int size = this.f67303c.size();
                        for (int i3 = 0; i3 < size; i3++) {
                            C18140u c18140u = ((C18131l) this.f67303c.valueAt(i3)).f67286b;
                            c18140u.getClass();
                            c18140u.f67399c = j5;
                            c18140u.f67398b = j5;
                        }
                    }
                    int i4 = this.f67312l;
                    if (i4 == AbstractC18122c.f67218i) {
                        this.f67321u = null;
                        this.f67316p = this.f67313m + j5;
                        if (!this.f67300C) {
                            C18550i c18550i = (C18550i) this.f67326z;
                            c18550i.f68467p = new C18099j(this.f67319s, j5);
                            c18550i.f68465n.post(c18550i.f68463l);
                            this.f67300C = true;
                        }
                        this.f67311k = 2;
                    } else if (i4 != AbstractC18122c.f67166C && i4 != AbstractC18122c.f67170E && i4 != AbstractC18122c.f67172F && i4 != AbstractC18122c.f67174G && i4 != AbstractC18122c.f67176H && i4 != AbstractC18122c.f67184L && i4 != AbstractC18122c.f67186M && i4 != AbstractC18122c.f67188N && i4 != AbstractC18122c.f67193Q) {
                        if (i4 == AbstractC18122c.f67196T || i4 == AbstractC18122c.f67195S || i4 == AbstractC18122c.f67168D || i4 == AbstractC18122c.f67164B || i4 == AbstractC18122c.f67197U || i4 == AbstractC18122c.f67248x || i4 == AbstractC18122c.f67250y || i4 == AbstractC18122c.f67192P || i4 == AbstractC18122c.f67252z || i4 == AbstractC18122c.f67162A || i4 == AbstractC18122c.f67198V || i4 == AbstractC18122c.f67209d0 || i4 == AbstractC18122c.f67211e0 || i4 == AbstractC18122c.f67219i0 || i4 == AbstractC18122c.f67217h0 || i4 == AbstractC18122c.f67213f0 || i4 == AbstractC18122c.f67215g0 || i4 == AbstractC18122c.f67194R || i4 == AbstractC18122c.f67190O || i4 == AbstractC18122c.f67175G0) {
                            if (this.f67314n == 8) {
                                long j6 = this.f67313m;
                                if (j6 <= 2147483647L) {
                                    C19092l c19092l = new C19092l((int) j6);
                                    this.f67315o = c19092l;
                                    System.arraycopy(this.f67307g.f70348a, 0, c19092l.f70348a, 0, 8);
                                    this.f67311k = 1;
                                } else {
                                    throw new C17781y("Leaf atom with length > 2147483647 (unsupported).");
                                }
                            } else {
                                throw new C17781y("Leaf atom defines extended atom size (unsupported).");
                            }
                        } else if (this.f67313m <= 2147483647L) {
                            this.f67315o = null;
                            this.f67311k = 1;
                        } else {
                            throw new C17781y("Skipping atom with length > 2147483647 (unsupported).");
                        }
                    } else {
                        long j7 = (r1.f67115d + this.f67313m) - 8;
                        this.f67309i.push(new C18120a(this.f67312l, j7));
                        if (this.f67313m == this.f67314n) {
                            m77224a(j7);
                        } else {
                            this.f67311k = 0;
                            this.f67314n = 0;
                        }
                    }
                } else {
                    throw new C17781y("Atom size less than header length (unsupported).");
                }
            } else if (i != 1) {
                long j8 = LongCompanionObject.MAX_VALUE;
                if (i != 2) {
                    char c = 6;
                    if (i != 3) {
                        break;
                    }
                    if (this.f67321u != null) {
                        break;
                    }
                    SparseArray sparseArray = this.f67303c;
                    int size2 = sparseArray.size();
                    C18131l c18131l = null;
                    for (int i5 = 0; i5 < size2; i5++) {
                        C18131l c18131l2 = (C18131l) sparseArray.valueAt(i5);
                        int i6 = c18131l2.f67291g;
                        C18140u c18140u2 = c18131l2.f67286b;
                        if (i6 != c18140u2.f67400d) {
                            long j9 = c18140u2.f67402f[i6];
                            if (j9 < j8) {
                                j8 = j9;
                                c18131l = c18131l2;
                            }
                        }
                    }
                    if (c18131l == null) {
                        int i7 = (int) (this.f67316p - r1.f67115d);
                        if (i7 >= 0) {
                            r1.m77186b(i7);
                            this.f67311k = 0;
                            this.f67314n = 0;
                        } else {
                            throw new C17781y("Offset to end of mdat was negative.");
                        }
                    } else {
                        int i8 = (int) (c18131l.f67286b.f67402f[c18131l.f67291g] - r1.f67115d);
                        if (i8 < 0) {
                            Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                            i8 = 0;
                        }
                        r1.m77186b(i8);
                        this.f67321u = c18131l;
                    }
                } else {
                    int size3 = this.f67303c.size();
                    C18131l c18131l3 = null;
                    for (int i9 = 0; i9 < size3; i9++) {
                        C18140u c18140u3 = ((C18131l) this.f67303c.valueAt(i9)).f67286b;
                        if (c18140u3.f67413q) {
                            long j10 = c18140u3.f67399c;
                            if (j10 < j8) {
                                c18131l3 = (C18131l) this.f67303c.valueAt(i9);
                                j8 = j10;
                            }
                        }
                    }
                    if (c18131l3 == null) {
                        this.f67311k = 3;
                    } else {
                        int i10 = (int) (j8 - r1.f67115d);
                        if (i10 >= 0) {
                            r1.m77186b(i10);
                            C18140u c18140u4 = c18131l3.f67286b;
                            r1.m77185a(c18140u4.f67412p.f70348a, 0, c18140u4.f67411o, false);
                            c18140u4.f67412p.m78014c(0);
                            c18140u4.f67413q = false;
                        } else {
                            throw new C17781y("Offset to encryption data was negative.");
                        }
                    }
                }
            } else {
                int i11 = ((int) this.f67313m) - this.f67314n;
                C19092l c19092l2 = this.f67315o;
                if (c19092l2 != null) {
                    r1.m77185a(c19092l2.f70348a, 8, i11, false);
                    int i12 = this.f67312l;
                    C19092l c19092l3 = this.f67315o;
                    C18121b c18121b = new C18121b(i12, c19092l3);
                    long j11 = r1.f67115d;
                    if (!this.f67309i.isEmpty()) {
                        ((C18120a) this.f67309i.peek()).f67159Q0.add(c18121b);
                        r1 = r1;
                    } else {
                        if (i12 == AbstractC18122c.f67164B) {
                            c19092l3.m78014c(8);
                            int iM78008a = (c19092l3.m78008a() >> 24) & 255;
                            c19092l3.m78014c(c19092l3.f70349b + 4);
                            long jM78017f = c19092l3.m78017f();
                            if (iM78008a == 0) {
                                jM78020i = c19092l3.m78017f();
                                jM78020i2 = c19092l3.m78017f();
                            } else {
                                jM78020i = c19092l3.m78020i();
                                jM78020i2 = c19092l3.m78020i();
                            }
                            long j12 = jM78020i2 + j11;
                            long jM78038a = AbstractC19100t.m78038a(jM78020i, C11367C.MICROS_PER_SECOND, jM78017f);
                            c19092l3.m78014c(c19092l3.f70349b + 2);
                            int iM78021j = c19092l3.m78021j();
                            int[] iArr = new int[iM78021j];
                            long[] jArr = new long[iM78021j];
                            long[] jArr2 = new long[iM78021j];
                            long[] jArr3 = new long[iM78021j];
                            long jM78038a2 = jM78038a;
                            int i13 = 0;
                            while (i13 < iM78021j) {
                                int iM78008a2 = c19092l3.m78008a();
                                if ((iM78008a2 & Integer.MIN_VALUE) == 0) {
                                    long jM78017f2 = c19092l3.m78017f();
                                    iArr[i13] = iM78008a2 & Integer.MAX_VALUE;
                                    jArr[i13] = j12;
                                    jArr3[i13] = jM78038a2;
                                    long j13 = jM78020i + jM78017f2;
                                    int i14 = i13;
                                    long[] jArr4 = jArr2;
                                    long[] jArr5 = jArr3;
                                    int i15 = iM78021j;
                                    int[] iArr2 = iArr;
                                    jM78038a2 = AbstractC19100t.m78038a(j13, C11367C.MICROS_PER_SECOND, jM78017f);
                                    jArr4[i14] = jM78038a2 - jArr5[i14];
                                    c19092l3.m78014c(c19092l3.f70349b + 4);
                                    j12 += (long) iArr2[i14];
                                    i13 = i14 + 1;
                                    jArr = jArr;
                                    jArr2 = jArr4;
                                    jArr3 = jArr5;
                                    iArr = iArr2;
                                    iM78021j = i15;
                                    jM78020i = j13;
                                } else {
                                    throw new C17781y("Unhandled indirect reference");
                                }
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jM78038a), new C18090a(iArr, jArr, jArr2, jArr3));
                            this.f67320t = ((Long) pairCreate.first).longValue();
                            C18550i c18550i2 = (C18550i) this.f67326z;
                            c18550i2.f68467p = (InterfaceC18100k) pairCreate.second;
                            c18550i2.f68465n.post(c18550i2.f68463l);
                            this.f67300C = true;
                        } else if (i12 == AbstractC18122c.f67175G0 && (c18543e0Arr = this.f67298A) != null && c18543e0Arr.length != 0) {
                            c19092l3.m78014c(12);
                            int i16 = c19092l3.f70350c - c19092l3.f70349b;
                            c19092l3.m78013c();
                            c19092l3.m78013c();
                            long jM78038a3 = AbstractC19100t.m78038a(c19092l3.m78017f(), C11367C.MICROS_PER_SECOND, c19092l3.m78017f());
                            for (C18543e0 c18543e0 : this.f67298A) {
                                c19092l3.m78014c(12);
                                c18543e0.m77525a(i16, c19092l3);
                            }
                            long j14 = this.f67320t;
                            if (j14 != -9223372036854775807L) {
                                long j15 = j14 + jM78038a3;
                                for (C18543e0 c18543e02 : this.f67298A) {
                                    c18543e02.m77527a(j15, 1, i16, 0, null);
                                }
                            } else {
                                this.f67310j.addLast(new C18130k(i16, jM78038a3));
                                this.f67317q += i16;
                            }
                        }
                        r1 = c18091b;
                    }
                } else {
                    r1.m77186b(i11);
                    r1 = r1;
                }
                m77224a(r1.f67115d);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x03f1  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03f9  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x05db  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x068f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0256  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77224a(long j) throws C17781y {
        C18129j c18129j;
        C18129j c18129j2;
        SparseArray sparseArray;
        C18132m c18132m;
        C18120a c18120a;
        SparseArray sparseArray2;
        int i;
        byte[] bArr;
        int i2;
        int i3;
        int i4;
        C18131l c18131l;
        int size;
        int i5;
        byte[] bArr2;
        int i6;
        String str;
        boolean z;
        byte[] bArr3;
        int i7;
        C18120a c18120a2;
        int i8;
        int i9;
        byte[] bArr4;
        C18140u c18140u;
        ArrayList arrayList;
        int i10;
        int i11;
        C18120a c18120a3;
        C18131l c18131l2;
        int i12;
        C18131l c18131l3;
        boolean z2;
        long jM78038a;
        int i13;
        int[] iArr;
        long j2;
        int i14;
        boolean z3;
        int iM78019h;
        boolean z4;
        int iM78019h2;
        int iM78008a;
        boolean z5;
        int i15;
        C19092l c19092l;
        C18132m c18132m2 = this;
        while (!c18132m2.f67309i.isEmpty() && ((C18120a) c18132m2.f67309i.peek()).f67158P0 == j) {
            C18120a c18120a4 = (C18120a) c18132m2.f67309i.pop();
            int i16 = c18120a4.f67254a;
            int i17 = 12;
            int i18 = 8;
            int i19 = 1;
            if (i16 == AbstractC18122c.f67166C) {
                C18035d c18035dM77221a = m77221a(c18120a4.f67159Q0);
                C18120a c18120aM77209b = c18120a4.m77209b(AbstractC18122c.f67188N);
                SparseArray sparseArray3 = new SparseArray();
                int size2 = c18120aM77209b.f67159Q0.size();
                long jM78017f = -9223372036854775807L;
                int i20 = 0;
                while (i20 < size2) {
                    C18121b c18121b = (C18121b) c18120aM77209b.f67159Q0.get(i20);
                    int i21 = c18121b.f67254a;
                    if (i21 == AbstractC18122c.f67252z) {
                        C19092l c19092l2 = c18121b.f67161P0;
                        c19092l2.m78014c(i17);
                        Pair pairCreate = Pair.create(Integer.valueOf(c19092l2.m78008a()), new C18129j(c19092l2.m78019h() - i19, c19092l2.m78019h(), c19092l2.m78019h(), c19092l2.m78008a()));
                        sparseArray3.put(((Integer) pairCreate.first).intValue(), (C18129j) pairCreate.second);
                    } else if (i21 == AbstractC18122c.f67190O) {
                        C19092l c19092l3 = c18121b.f67161P0;
                        c19092l3.m78014c(8);
                        jM78017f = ((c19092l3.m78008a() >> 24) & 255) == 0 ? c19092l3.m78017f() : c19092l3.m78020i();
                    }
                    i20++;
                    i17 = 12;
                    i19 = 1;
                }
                SparseArray sparseArray4 = new SparseArray();
                int size3 = c18120a4.f67160R0.size();
                int i22 = 0;
                while (i22 < size3) {
                    C18120a c18120a5 = (C18120a) c18120a4.f67160R0.get(i22);
                    if (c18120a5.f67254a == AbstractC18122c.f67170E) {
                        sparseArray = sparseArray3;
                        C18138s c18138sM77219a = AbstractC18128i.m77219a(c18120a5, c18120a4.m77210c(AbstractC18122c.f67168D), jM78017f, c18035dM77221a, (c18132m2.f67301a & 16) != 0, false);
                        if (c18138sM77219a != null) {
                            sparseArray4.put(c18138sM77219a.f67382a, c18138sM77219a);
                        }
                    } else {
                        sparseArray = sparseArray3;
                    }
                    i22++;
                    sparseArray3 = sparseArray;
                }
                SparseArray sparseArray5 = sparseArray3;
                int size4 = sparseArray4.size();
                if (c18132m2.f67303c.size() == 0) {
                    for (int i23 = 0; i23 < size4; i23++) {
                        C18138s c18138s = (C18138s) sparseArray4.valueAt(i23);
                        InterfaceC18094e interfaceC18094e = c18132m2.f67326z;
                        int i24 = c18138s.f67383b;
                        C18543e0 c18543e0M77539c = ((C18550i) interfaceC18094e).m77539c(i23);
                        C18131l c18131l4 = new C18131l(c18543e0M77539c);
                        int i25 = c18138s.f67382a;
                        if (sparseArray5.size() == 1) {
                            c18129j = (C18129j) sparseArray5.valueAt(0);
                        } else {
                            c18129j = (C18129j) sparseArray5.get(i25);
                            c18129j.getClass();
                        }
                        c18131l4.f67287c = c18138s;
                        c18129j.getClass();
                        c18131l4.f67288d = c18129j;
                        c18543e0M77539c.m77529a(c18138s.f67387f);
                        c18131l4.m77220a();
                        c18132m2.f67303c.put(c18138s.f67382a, c18131l4);
                        c18132m2.f67319s = Math.max(c18132m2.f67319s, c18138s.f67386e);
                    }
                    m77223a();
                    C18550i c18550i = (C18550i) c18132m2.f67326z;
                    c18550i.f68470s = true;
                    c18550i.f68465n.post(c18550i.f68463l);
                } else {
                    if (c18132m2.f67303c.size() != size4) {
                        throw new IllegalStateException();
                    }
                    for (int i26 = 0; i26 < size4; i26++) {
                        C18138s c18138s2 = (C18138s) sparseArray4.valueAt(i26);
                        C18131l c18131l5 = (C18131l) c18132m2.f67303c.get(c18138s2.f67382a);
                        int i27 = c18138s2.f67382a;
                        if (sparseArray5.size() == 1) {
                            c18129j2 = (C18129j) sparseArray5.valueAt(0);
                        } else {
                            c18129j2 = (C18129j) sparseArray5.get(i27);
                            c18129j2.getClass();
                        }
                        c18131l5.getClass();
                        c18131l5.f67287c = c18138s2;
                        c18129j2.getClass();
                        c18131l5.f67288d = c18129j2;
                        c18131l5.f67285a.m77529a(c18138s2.f67387f);
                        c18131l5.m77220a();
                    }
                }
            } else {
                if (i16 == AbstractC18122c.f67184L) {
                    SparseArray sparseArray6 = c18132m2.f67303c;
                    int i28 = c18132m2.f67301a;
                    byte[] bArr5 = c18132m2.f67308h;
                    int size5 = c18120a4.f67160R0.size();
                    int i29 = 0;
                    while (i29 < size5) {
                        C18120a c18120a6 = (C18120a) c18120a4.f67160R0.get(i29);
                        if (c18120a6.f67254a == AbstractC18122c.f67186M) {
                            C19092l c19092l4 = c18120a6.m77210c(AbstractC18122c.f67250y).f67161P0;
                            c19092l4.m78014c(i18);
                            int iM78008a2 = c19092l4.m78008a();
                            int iM78008a3 = c19092l4.m78008a();
                            if (sparseArray6.size() == 1) {
                                c18131l = (C18131l) sparseArray6.valueAt(0);
                            } else {
                                c18131l = (C18131l) sparseArray6.get(iM78008a3);
                            }
                            if (c18131l == null) {
                                c18131l = null;
                            } else {
                                if ((iM78008a2 & 1) != 0) {
                                    long jM78020i = c19092l4.m78020i();
                                    C18140u c18140u2 = c18131l.f67286b;
                                    c18140u2.f67398b = jM78020i;
                                    c18140u2.f67399c = jM78020i;
                                }
                                C18129j c18129j3 = c18131l.f67288d;
                                c18131l.f67286b.f67397a = new C18129j((iM78008a2 & 2) != 0 ? c19092l4.m78019h() - 1 : c18129j3.f67279a, (iM78008a2 & 8) != 0 ? c19092l4.m78019h() : c18129j3.f67280b, (iM78008a2 & 16) != 0 ? c19092l4.m78019h() : c18129j3.f67281c, (iM78008a2 & 32) != 0 ? c19092l4.m78019h() : c18129j3.f67282d);
                            }
                            if (c18131l == null) {
                                c18120a = c18120a4;
                                sparseArray2 = sparseArray6;
                                i = i28;
                                bArr = bArr5;
                                i2 = size5;
                                i3 = i29;
                                i4 = i18;
                            } else {
                                C18140u c18140u3 = c18131l.f67286b;
                                long jM78020i2 = c18140u3.f67414r;
                                c18131l.m77220a();
                                int i30 = AbstractC18122c.f67248x;
                                if (c18120a6.m77210c(i30) != null && (i28 & 2) == 0) {
                                    C19092l c19092l5 = c18120a6.m77210c(i30).f67161P0;
                                    c19092l5.m78014c(i18);
                                    jM78020i2 = ((c19092l5.m78008a() >> 24) & 255) == 1 ? c19092l5.m78020i() : c19092l5.m78017f();
                                }
                                ArrayList arrayList2 = c18120a6.f67159Q0;
                                int size6 = arrayList2.size();
                                sparseArray2 = sparseArray6;
                                int i31 = 0;
                                int i32 = 0;
                                int i33 = 0;
                                while (i33 < size6) {
                                    int i34 = size5;
                                    C18121b c18121b2 = (C18121b) arrayList2.get(i33);
                                    long j3 = jM78020i2;
                                    if (c18121b2.f67254a == AbstractC18122c.f67162A) {
                                        C19092l c19092l6 = c18121b2.f67161P0;
                                        c19092l6.m78014c(12);
                                        int iM78019h3 = c19092l6.m78019h();
                                        if (iM78019h3 > 0) {
                                            i31 += iM78019h3;
                                            i32++;
                                        }
                                    }
                                    i33++;
                                    size5 = i34;
                                    jM78020i2 = j3;
                                }
                                i2 = size5;
                                long j4 = jM78020i2;
                                c18131l.f67291g = 0;
                                c18131l.f67290f = 0;
                                c18131l.f67289e = 0;
                                C18140u c18140u4 = c18131l.f67286b;
                                c18140u4.f67400d = i32;
                                c18140u4.f67401e = i31;
                                int[] iArr2 = c18140u4.f67403g;
                                if (iArr2 == null || iArr2.length < i32) {
                                    c18140u4.f67402f = new long[i32];
                                    c18140u4.f67403g = new int[i32];
                                }
                                int[] iArr3 = c18140u4.f67404h;
                                if (iArr3 == null || iArr3.length < i31) {
                                    int i35 = (i31 * 125) / 100;
                                    c18140u4.f67404h = new int[i35];
                                    c18140u4.f67405i = new int[i35];
                                    c18140u4.f67406j = new long[i35];
                                    c18140u4.f67407k = new boolean[i35];
                                    c18140u4.f67409m = new boolean[i35];
                                }
                                int i36 = 0;
                                int i37 = 0;
                                int i38 = 0;
                                while (i36 < size6) {
                                    C18121b c18121b3 = (C18121b) arrayList2.get(i36);
                                    if (c18121b3.f67254a == AbstractC18122c.f67162A) {
                                        int i39 = i37 + 1;
                                        C19092l c19092l7 = c18121b3.f67161P0;
                                        c19092l7.m78014c(8);
                                        int iM78008a4 = c19092l7.m78008a();
                                        arrayList = arrayList2;
                                        C18138s c18138s3 = c18131l.f67287c;
                                        i11 = size6;
                                        C18140u c18140u5 = c18131l.f67286b;
                                        C18129j c18129j4 = c18140u5.f67397a;
                                        c18140u5.f67403g[i37] = c19092l7.m78019h();
                                        long[] jArr = c18140u5.f67402f;
                                        c18120a2 = c18120a4;
                                        i8 = i36;
                                        long j5 = c18140u5.f67398b;
                                        jArr[i37] = j5;
                                        if ((iM78008a4 & 1) != 0) {
                                            i10 = i29;
                                            i12 = i38;
                                            jArr[i37] = j5 + ((long) c19092l7.m78008a());
                                        } else {
                                            i10 = i29;
                                            i12 = i38;
                                        }
                                        boolean z6 = (iM78008a4 & 4) != 0;
                                        int iM78019h4 = c18129j4.f67282d;
                                        if (z6) {
                                            iM78019h4 = c19092l7.m78019h();
                                        }
                                        boolean z7 = (iM78008a4 & 256) != 0;
                                        boolean z8 = (iM78008a4 & 512) != 0;
                                        boolean z9 = (iM78008a4 & 1024) != 0;
                                        int i40 = iM78019h4;
                                        boolean z10 = (iM78008a4 & 2048) != 0;
                                        long[] jArr2 = c18138s3.f67389h;
                                        bArr4 = bArr5;
                                        if (jArr2 != null) {
                                            c18120a3 = c18120a6;
                                            if (jArr2.length == 1 && jArr2[0] == 0) {
                                                c18131l3 = c18131l;
                                                z2 = z10;
                                                jM78038a = AbstractC19100t.m78038a(c18138s3.f67390i[0], 1000L, c18138s3.f67384c);
                                            }
                                            int[] iArr4 = c18140u5.f67404h;
                                            c18140u = c18140u3;
                                            int[] iArr5 = c18140u5.f67405i;
                                            c18131l2 = c18131l3;
                                            long[] jArr3 = c18140u5.f67406j;
                                            boolean[] zArr = c18140u5.f67407k;
                                            boolean z11 = (c18138s3.f67383b == 2 || (i28 & 1) == 0) ? false : true;
                                            i13 = i12 + c18140u5.f67403g[i37];
                                            long j6 = jM78038a;
                                            long j7 = c18138s3.f67384c;
                                            if (i37 <= 0) {
                                                iArr = iArr5;
                                                j2 = c18140u5.f67414r;
                                                i9 = i28;
                                            } else {
                                                iArr = iArr5;
                                                i9 = i28;
                                                j2 = j4;
                                            }
                                            i14 = i12;
                                            while (i14 < i13) {
                                                if (z7) {
                                                    z3 = z7;
                                                    iM78019h = c19092l7.m78019h();
                                                } else {
                                                    z3 = z7;
                                                    iM78019h = c18129j4.f67280b;
                                                }
                                                if (z8) {
                                                    iM78019h2 = c19092l7.m78019h();
                                                    z4 = z8;
                                                } else {
                                                    z4 = z8;
                                                    iM78019h2 = c18129j4.f67281c;
                                                }
                                                if (i14 == 0 && z6) {
                                                    iM78008a = i40;
                                                } else {
                                                    iM78008a = z9 ? c19092l7.m78008a() : c18129j4.f67282d;
                                                }
                                                if (z2) {
                                                    z5 = z6;
                                                    i15 = i13;
                                                    c19092l = c19092l7;
                                                    iArr[i14] = (int) ((((long) c19092l7.m78008a()) * 1000) / j7);
                                                } else {
                                                    z5 = z6;
                                                    i15 = i13;
                                                    c19092l = c19092l7;
                                                    iArr[i14] = 0;
                                                }
                                                jArr3[i14] = AbstractC19100t.m78038a(j2, 1000L, j7) - j6;
                                                iArr4[i14] = iM78019h2;
                                                zArr[i14] = ((iM78008a >> 16) & 1) == 0 && (!z11 || i14 == 0);
                                                j2 += (long) iM78019h;
                                                i14++;
                                                z7 = z3;
                                                z8 = z4;
                                                z6 = z5;
                                                c19092l7 = c19092l;
                                                i13 = i15;
                                            }
                                            c18140u5.f67414r = j2;
                                            i37 = i39;
                                            i38 = i13;
                                        } else {
                                            c18120a3 = c18120a6;
                                        }
                                        c18131l3 = c18131l;
                                        z2 = z10;
                                        jM78038a = 0;
                                        int[] iArr42 = c18140u5.f67404h;
                                        c18140u = c18140u3;
                                        int[] iArr52 = c18140u5.f67405i;
                                        c18131l2 = c18131l3;
                                        long[] jArr32 = c18140u5.f67406j;
                                        boolean[] zArr2 = c18140u5.f67407k;
                                        if (c18138s3.f67383b == 2) {
                                            i13 = i12 + c18140u5.f67403g[i37];
                                            long j62 = jM78038a;
                                            long j72 = c18138s3.f67384c;
                                            if (i37 <= 0) {
                                            }
                                            i14 = i12;
                                            while (i14 < i13) {
                                            }
                                            c18140u5.f67414r = j2;
                                            i37 = i39;
                                            i38 = i13;
                                        }
                                    } else {
                                        c18120a2 = c18120a4;
                                        i8 = i36;
                                        i9 = i28;
                                        bArr4 = bArr5;
                                        c18140u = c18140u3;
                                        arrayList = arrayList2;
                                        i10 = i29;
                                        i11 = size6;
                                        c18120a3 = c18120a6;
                                        c18131l2 = c18131l;
                                    }
                                    i36 = i8 + 1;
                                    arrayList2 = arrayList;
                                    size6 = i11;
                                    c18120a4 = c18120a2;
                                    i29 = i10;
                                    bArr5 = bArr4;
                                    c18120a6 = c18120a3;
                                    c18140u3 = c18140u;
                                    c18131l = c18131l2;
                                    i28 = i9;
                                }
                                c18120a = c18120a4;
                                i = i28;
                                byte[] bArr6 = bArr5;
                                C18140u c18140u6 = c18140u3;
                                i3 = i29;
                                C18120a c18120a7 = c18120a6;
                                C18138s c18138s4 = c18131l.f67287c;
                                int i41 = c18140u6.f67397a.f67279a;
                                C18139t[] c18139tArr = c18138s4.f67392k;
                                C18139t c18139t = c18139tArr == null ? null : c18139tArr[i41];
                                C18121b c18121bM77210c = c18120a7.m77210c(AbstractC18122c.f67209d0);
                                if (c18121bM77210c != null) {
                                    C19092l c19092l8 = c18121bM77210c.f67161P0;
                                    int i42 = c18139t.f67395c;
                                    c19092l8.m78014c(8);
                                    if ((c19092l8.m78008a() & 1) == 1) {
                                        c19092l8.m78014c(c19092l8.f70349b + 8);
                                    }
                                    int iM78016e = c19092l8.m78016e();
                                    int iM78019h5 = c19092l8.m78019h();
                                    if (iM78019h5 == c18140u6.f67401e) {
                                        if (iM78016e == 0) {
                                            boolean[] zArr3 = c18140u6.f67409m;
                                            i7 = 0;
                                            for (int i43 = 0; i43 < iM78019h5; i43++) {
                                                int iM78016e2 = c19092l8.m78016e();
                                                i7 += iM78016e2;
                                                zArr3[i43] = iM78016e2 > i42;
                                            }
                                        } else {
                                            i7 = iM78016e * iM78019h5;
                                            Arrays.fill(c18140u6.f67409m, 0, iM78019h5, iM78016e > i42);
                                        }
                                        C19092l c19092l9 = c18140u6.f67412p;
                                        if (c19092l9 == null || c19092l9.f70350c < i7) {
                                            c18140u6.f67412p = new C19092l(i7);
                                        }
                                        c18140u6.f67411o = i7;
                                        c18140u6.f67408l = true;
                                        c18140u6.f67413q = true;
                                    } else {
                                        throw new C17781y("Length mismatch: " + iM78019h5 + ", " + c18140u6.f67401e);
                                    }
                                }
                                C18121b c18121bM77210c2 = c18120a7.m77210c(AbstractC18122c.f67211e0);
                                if (c18121bM77210c2 != null) {
                                    C19092l c19092l10 = c18121bM77210c2.f67161P0;
                                    c19092l10.m78014c(8);
                                    int iM78008a5 = c19092l10.m78008a();
                                    if ((iM78008a5 & 1) == 1) {
                                        c19092l10.m78014c(c19092l10.f70349b + 8);
                                    }
                                    int iM78019h6 = c19092l10.m78019h();
                                    if (iM78019h6 != 1) {
                                        throw new C17781y("Unexpected saio entry count: " + iM78019h6);
                                    }
                                    c18140u6.f67399c += ((iM78008a5 >> 24) & 255) == 0 ? c19092l10.m78017f() : c19092l10.m78020i();
                                }
                                C18121b c18121bM77210c3 = c18120a7.m77210c(AbstractC18122c.f67219i0);
                                if (c18121bM77210c3 != null) {
                                    m77222a(c18121bM77210c3.f67161P0, 0, c18140u6);
                                }
                                C18121b c18121bM77210c4 = c18120a7.m77210c(AbstractC18122c.f67213f0);
                                C18121b c18121bM77210c5 = c18120a7.m77210c(AbstractC18122c.f67215g0);
                                if (c18121bM77210c4 != null && c18121bM77210c5 != null) {
                                    C19092l c19092l11 = c18121bM77210c4.f67161P0;
                                    C19092l c19092l12 = c18121bM77210c5.f67161P0;
                                    if (c18139t != null) {
                                        str = c18139t.f67393a;
                                        i6 = 8;
                                    } else {
                                        i6 = 8;
                                        str = null;
                                    }
                                    c19092l11.m78014c(i6);
                                    int iM78008a6 = c19092l11.m78008a();
                                    int iM78008a7 = c19092l11.m78008a();
                                    int i44 = f67295D;
                                    if (iM78008a7 == i44) {
                                        if (((iM78008a6 >> 24) & 255) == 1) {
                                            c19092l11.m78014c(c19092l11.f70349b + 4);
                                        }
                                        if (c19092l11.m78008a() == 1) {
                                            c19092l12.m78014c(8);
                                            int iM78008a8 = c19092l12.m78008a();
                                            if (c19092l12.m78008a() == i44) {
                                                int i45 = (iM78008a8 >> 24) & 255;
                                                if (i45 == 1) {
                                                    if (c19092l12.m78017f() == 0) {
                                                        throw new C17781y("Variable length description in sgpd found (unsupported)");
                                                    }
                                                } else if (i45 >= 2) {
                                                    c19092l12.m78014c(c19092l12.f70349b + 4);
                                                }
                                                if (c19092l12.m78017f() == 1) {
                                                    c19092l12.m78014c(c19092l12.f70349b + 1);
                                                    int iM78016e3 = c19092l12.m78016e();
                                                    int i46 = (iM78016e3 & 240) >> 4;
                                                    int i47 = iM78016e3 & 15;
                                                    boolean z12 = c19092l12.m78016e() == 1;
                                                    if (z12) {
                                                        int iM78016e4 = c19092l12.m78016e();
                                                        byte[] bArr7 = new byte[16];
                                                        c19092l12.m78010a(bArr7, 0, 16);
                                                        if (z12 && iM78016e4 == 0) {
                                                            int iM78016e5 = c19092l12.m78016e();
                                                            bArr3 = new byte[iM78016e5];
                                                            c19092l12.m78010a(bArr3, 0, iM78016e5);
                                                            z = true;
                                                        } else {
                                                            z = true;
                                                            bArr3 = null;
                                                        }
                                                        c18140u6.f67408l = z;
                                                        c18140u6.f67410n = new C18139t(str, iM78016e4, bArr7, i46, i47, bArr3);
                                                    }
                                                } else {
                                                    throw new C17781y("Entry count in sgpd != 1 (unsupported).");
                                                }
                                            }
                                            size = c18120a7.f67159Q0.size();
                                            i5 = 0;
                                            while (i5 < size) {
                                            }
                                            bArr = bArr6;
                                            i4 = 8;
                                        } else {
                                            throw new C17781y("Entry count in sbgp != 1 (unsupported).");
                                        }
                                    }
                                } else {
                                    size = c18120a7.f67159Q0.size();
                                    i5 = 0;
                                    while (i5 < size) {
                                        C18121b c18121b4 = (C18121b) c18120a7.f67159Q0.get(i5);
                                        if (c18121b4.f67254a == AbstractC18122c.f67217h0) {
                                            C19092l c19092l13 = c18121b4.f67161P0;
                                            c19092l13.m78014c(8);
                                            bArr2 = bArr6;
                                            c19092l13.m78010a(bArr2, 0, 16);
                                            if (Arrays.equals(bArr2, f67296E)) {
                                                m77222a(c19092l13, 16, c18140u6);
                                            }
                                        } else {
                                            bArr2 = bArr6;
                                        }
                                        i5++;
                                        bArr6 = bArr2;
                                    }
                                    bArr = bArr6;
                                    i4 = 8;
                                }
                            }
                        }
                        i29 = i3 + 1;
                        i18 = i4;
                        bArr5 = bArr;
                        sparseArray6 = sparseArray2;
                        size5 = i2;
                        c18120a4 = c18120a;
                        i28 = i;
                    }
                    C18035d c18035dM77221a2 = m77221a(c18120a4.f67159Q0);
                    c18132m = this;
                    if (c18035dM77221a2 != null) {
                        int size7 = c18132m.f67303c.size();
                        for (int i48 = 0; i48 < size7; i48++) {
                            C18131l c18131l6 = (C18131l) c18132m.f67303c.valueAt(i48);
                            C18138s c18138s5 = c18131l6.f67287c;
                            int i49 = c18131l6.f67286b.f67397a.f67279a;
                            C18139t[] c18139tArr2 = c18138s5.f67392k;
                            C18139t c18139t2 = c18139tArr2 == null ? null : c18139tArr2[i49];
                            String str2 = c18139t2 != null ? c18139t2.f67393a : null;
                            C18543e0 c18543e0 = c18131l6.f67285a;
                            C17775s c17775s = c18138s5.f67387f;
                            c18543e0.m77529a(new C17775s(c17775s.f65783a, c17775s.f65787e, c17775s.f65788f, c17775s.f65785c, c17775s.f65784b, c17775s.f65789g, c17775s.f65793k, c17775s.f65794l, c17775s.f65795m, c17775s.f65796n, c17775s.f65797o, c17775s.f65799q, c17775s.f65798p, c17775s.f65800r, c17775s.f65801s, c17775s.f65802t, c17775s.f65803u, c17775s.f65804v, c17775s.f65805w, c17775s.f65806x, c17775s.f65807y, c17775s.f65808z, c17775s.f65792j, c17775s.f65790h, AbstractC19100t.m78043a(c18035dM77221a2.f66661c, str2) ? c18035dM77221a2 : new C18035d(str2, c18035dM77221a2.f66659a), c17775s.f65786d));
                        }
                    }
                    if (c18132m.f67318r != -9223372036854775807L) {
                        int size8 = c18132m.f67303c.size();
                        for (int i50 = 0; i50 < size8; i50++) {
                            C18131l c18131l7 = (C18131l) c18132m.f67303c.valueAt(i50);
                            long j8 = c18132m.f67318r;
                            c18131l7.getClass();
                            long jM76647b = AbstractC17745b.m76647b(j8);
                            int i51 = c18131l7.f67289e;
                            while (true) {
                                C18140u c18140u7 = c18131l7.f67286b;
                                if (i51 >= c18140u7.f67401e || c18140u7.f67406j[i51] + ((long) c18140u7.f67405i[i51]) >= jM76647b) {
                                    break;
                                }
                                if (c18140u7.f67407k[i51]) {
                                    c18131l7.f67292h = i51;
                                }
                                i51++;
                            }
                        }
                        c18132m.f67318r = -9223372036854775807L;
                    }
                } else {
                    c18132m = c18132m2;
                    if (!c18132m.f67309i.isEmpty()) {
                        ((C18120a) c18132m.f67309i.peek()).f67160R0.add(c18120a4);
                    }
                }
                c18132m2 = c18132m;
            }
        }
        C18132m c18132m3 = c18132m2;
        c18132m3.f67311k = 0;
        c18132m3.f67314n = 0;
    }

    /* JADX INFO: renamed from: a */
    public final void m77223a() {
        int i;
        if (this.f67298A == null) {
            C18543e0[] c18543e0Arr = new C18543e0[2];
            this.f67298A = c18543e0Arr;
            if ((this.f67301a & 4) != 0) {
                c18543e0Arr[0] = ((C18550i) this.f67326z).m77539c(this.f67303c.size());
                i = 1;
            } else {
                i = 0;
            }
            C18543e0[] c18543e0Arr2 = (C18543e0[]) Arrays.copyOf(this.f67298A, i);
            this.f67298A = c18543e0Arr2;
            for (C18543e0 c18543e0 : c18543e0Arr2) {
                c18543e0.m77529a(f67297F);
            }
        }
        if (this.f67299B == null) {
            this.f67299B = new C18543e0[this.f67302b.size()];
            for (int i2 = 0; i2 < this.f67299B.length; i2++) {
                C18543e0 c18543e0M77539c = ((C18550i) this.f67326z).m77539c(this.f67303c.size() + 1 + i2);
                c18543e0M77539c.m77529a((C17775s) this.f67302b.get(i2));
                this.f67299B[i2] = c18543e0M77539c;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m77222a(C19092l c19092l, int i, C18140u c18140u) throws C17781y {
        c19092l.m78014c(i + 8);
        int iM78008a = c19092l.m78008a();
        int i2 = AbstractC18122c.f67204b;
        if ((iM78008a & 1) == 0) {
            boolean z = (iM78008a & 2) != 0;
            int iM78019h = c19092l.m78019h();
            if (iM78019h == c18140u.f67401e) {
                Arrays.fill(c18140u.f67409m, 0, iM78019h, z);
                int i3 = c19092l.f70350c - c19092l.f70349b;
                C19092l c19092l2 = c18140u.f67412p;
                if (c19092l2 == null || c19092l2.f70350c < i3) {
                    c18140u.f67412p = new C19092l(i3);
                }
                c18140u.f67411o = i3;
                c18140u.f67408l = true;
                c18140u.f67413q = true;
                c19092l.m78010a(c18140u.f67412p.f70348a, 0, i3);
                c18140u.f67412p.m78014c(0);
                c18140u.f67413q = false;
                return;
            }
            throw new C17781y("Length mismatch: " + iM78019h + ", " + c18140u.f67401e);
        }
        throw new C17781y("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a6  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static C18035d m77221a(ArrayList arrayList) {
        C18136q c18136q;
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            C18121b c18121b = (C18121b) arrayList.get(i);
            int i2 = c18121b.f67254a;
            int i3 = AbstractC18122c.f67198V;
            if (i2 == i3) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = c18121b.f67161P0.f70348a;
                C19092l c19092l = new C19092l(bArr);
                if (c19092l.f70350c >= 32) {
                    c19092l.m78014c(0);
                    if (c19092l.m78008a() == (c19092l.f70350c - c19092l.f70349b) + 4 && c19092l.m78008a() == i3) {
                        int iM78008a = (c19092l.m78008a() >> 24) & 255;
                        if (iM78008a > 1) {
                            Log.w("PsshAtomUtil", "Unsupported pssh version: " + iM78008a);
                        } else {
                            UUID uuid2 = new UUID(c19092l.m78011b(), c19092l.m78011b());
                            if (iM78008a == 1) {
                                c19092l.m78014c(c19092l.f70349b + (c19092l.m78019h() * 16));
                            }
                            int iM78019h = c19092l.m78019h();
                            if (iM78019h == c19092l.f70350c - c19092l.f70349b) {
                                c19092l.m78010a(new byte[iM78019h], 0, iM78019h);
                                c18136q = new C18136q(uuid2);
                            }
                            if (c18136q == null) {
                            }
                            if (uuid == null) {
                            }
                        }
                        c18136q = null;
                        if (c18136q == null) {
                        }
                        if (uuid == null) {
                        }
                    }
                } else {
                    c18136q = null;
                    uuid = c18136q == null ? null : c18136q.f67380a;
                    if (uuid == null) {
                        Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                    } else {
                        arrayList2.add(new C18034c(uuid, bArr));
                    }
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new C18035d(null, (C18034c[]) arrayList2.toArray(new C18034c[arrayList2.size()]));
    }
}
