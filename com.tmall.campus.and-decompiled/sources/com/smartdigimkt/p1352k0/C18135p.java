package com.smartdigimkt.p1352k0;

import android.util.Log;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.C17781y;
import com.smartdigimkt.p1346j0.C18091b;
import com.smartdigimkt.p1346j0.C18096g;
import com.smartdigimkt.p1346j0.C18097h;
import com.smartdigimkt.p1346j0.C18098i;
import com.smartdigimkt.p1346j0.C18101l;
import com.smartdigimkt.p1346j0.InterfaceC18093d;
import com.smartdigimkt.p1346j0.InterfaceC18094e;
import com.smartdigimkt.p1346j0.InterfaceC18100k;
import com.smartdigimkt.p1364m0.C18201c;
import com.smartdigimkt.p1364m0.InterfaceC18200b;
import com.smartdigimkt.p1376o0.C18378j;
import com.smartdigimkt.p1376o0.C18385q;
import com.smartdigimkt.p1395r0.C18543e0;
import com.smartdigimkt.p1395r0.C18550i;
import com.smartdigimkt.p1420v0.AbstractC19090j;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19092l;
import com.smartdigimkt.p1426w0.C19148b;
import java.io.EOFException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.k0.p */
/* JADX INFO: loaded from: classes6.dex */
public final class C18135p implements InterfaceC18093d, InterfaceC18100k {

    /* JADX INFO: renamed from: s */
    public static final int f67361s = AbstractC19100t.m78036a("qt  ");

    /* JADX INFO: renamed from: e */
    public int f67366e;

    /* JADX INFO: renamed from: f */
    public int f67367f;

    /* JADX INFO: renamed from: g */
    public long f67368g;

    /* JADX INFO: renamed from: h */
    public int f67369h;

    /* JADX INFO: renamed from: i */
    public C19092l f67370i;

    /* JADX INFO: renamed from: k */
    public int f67372k;

    /* JADX INFO: renamed from: l */
    public int f67373l;

    /* JADX INFO: renamed from: m */
    public InterfaceC18094e f67374m;

    /* JADX INFO: renamed from: n */
    public C18134o[] f67375n;

    /* JADX INFO: renamed from: o */
    public long[][] f67376o;

    /* JADX INFO: renamed from: p */
    public int f67377p;

    /* JADX INFO: renamed from: q */
    public long f67378q;

    /* JADX INFO: renamed from: r */
    public boolean f67379r;

    /* JADX INFO: renamed from: c */
    public final C19092l f67364c = new C19092l(16);

    /* JADX INFO: renamed from: d */
    public final ArrayDeque f67365d = new ArrayDeque();

    /* JADX INFO: renamed from: a */
    public final C19092l f67362a = new C19092l(AbstractC19090j.f70340a);

    /* JADX INFO: renamed from: b */
    public final C19092l f67363b = new C19092l(4);

    /* JADX INFO: renamed from: j */
    public int f67371j = -1;

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: a */
    public final boolean mo77181a() {
        return true;
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18093d
    /* JADX INFO: renamed from: a */
    public final boolean mo77191a(C18091b c18091b) {
        return AbstractC18137r.m77233a(c18091b, false);
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: b */
    public final long mo77182b() {
        return this.f67378q;
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18093d
    /* JADX INFO: renamed from: a */
    public final void mo77190a(InterfaceC18094e interfaceC18094e) {
        this.f67374m = interfaceC18094e;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01b5, code lost:
    
        if (r2 == com.smartdigimkt.p1352k0.AbstractC18133n.f67331a) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01b9, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67332b) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x01bf, code lost:
    
        if (r2 == com.smartdigimkt.p1352k0.AbstractC18133n.f67338h) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x01c3, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67339i) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01c8, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67334d) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01ca, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01d4, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67335e) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01d6, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x01e0, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67336f) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01e2, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01ec, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67337g) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x01ee, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x01f8, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67340j) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01fa, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0204, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67341k) goto L128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0206, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x020e, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67344n) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0210, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0218, code lost:
    
        android.util.Log.d("MetadataUtil", "Skipped unknown metadata entry: " + com.smartdigimkt.p1352k0.AbstractC18122c.m77211a(r13));
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x022b, code lost:
    
        r6.m78014c(r15);
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0230, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0238, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x0243, code lost:
    
        if (r8 == null) goto L244;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0245, code lost:
    
        r12.add(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x024a, code lost:
    
        r6.m78014c(r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x024d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0252, code lost:
    
        if (r12.isEmpty() == false) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0255, code lost:
    
        r7 = new com.smartdigimkt.p1364m0.C18201c(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x025b, code lost:
    
        r6.m78014c(r6.f70349b + (r13 - 8));
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005b, code lost:
    
        r6.m78014c(r12);
        r12 = r12 + r11;
        r6.m78014c(r6.f70349b + 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0066, code lost:
    
        r11 = r6.f70349b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0068, code lost:
    
        if (r11 >= r12) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x006a, code lost:
    
        r13 = r6.m78008a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        if (r6.m78008a() != com.smartdigimkt.p1352k0.AbstractC18122c.f67167C0) goto L145;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0076, code lost:
    
        r6.m78014c(r11);
        r11 = r11 + r13;
        r6.m78014c(r6.f70349b + 8);
        r12 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        r13 = r6.f70349b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0087, code lost:
    
        if (r13 >= r11) goto L241;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0089, code lost:
    
        r14 = com.smartdigimkt.p1352k0.AbstractC18133n.f67331a;
        r15 = r6.m78008a() + r13;
        r13 = r6.m78008a();
        r2 = (r13 >> 24) & 255;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a0, code lost:
    
        if (r2 == 169) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a5, code lost:
    
        if (r2 != 65533) goto L230;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00ab, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67343m) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ad, code lost:
    
        r6.m78014c(r6.f70349b + 4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00ba, code lost:
    
        if (r6.m78008a() != com.smartdigimkt.p1352k0.AbstractC18122c.f67173F0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00bc, code lost:
    
        r6.m78014c(r6.f70349b + 8);
        r2 = r6.m78016e();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c7, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ca, code lost:
    
        android.util.Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
        r2 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        if (r2 <= 0) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d2, code lost:
    
        r8 = com.smartdigimkt.p1352k0.AbstractC18133n.f67330D;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d5, code lost:
    
        if (r2 > r8.length) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00d7, code lost:
    
        r2 = r8[r2 - 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00dc, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00dd, code lost:
    
        if (r2 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00df, code lost:
    
        r8 = new com.smartdigimkt.p1376o0.C18389u("TCON", null, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00e6, code lost:
    
        android.util.Log.w("MetadataUtil", "Failed to parse standard genre code");
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f0, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67345o) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00f2, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77228a(r13, r6, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00fb, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67346p) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00fd, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77228a(r13, r6, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0106, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67347q) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0108, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77227a(r13, "TBPM", r6, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0110, code lost:
    
        r8 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0115, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67348r) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0117, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77227a(r13, "TCMP", r6, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0121, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67342l) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0123, code lost:
    
        r8 = com.smartdigimkt.p1352k0.AbstractC18133n.m77225a(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x012b, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67349s) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012d, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0136, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67350t) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0138, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0141, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67351u) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0143, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x014c, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67352v) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014e, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0157, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67353w) goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0159, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0162, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67354x) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0164, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x016d, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67355y) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x016f, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77227a(r13, "ITUNESADVISORY", r6, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0179, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67356z) goto L88;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x017b, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77227a(r13, "ITUNESGAPLESS", r6, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0186, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67327A) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0188, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0191, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67328B) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0193, code lost:
    
        r2 = com.smartdigimkt.p1352k0.AbstractC18133n.m77230b(r13, r6, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x019d, code lost:
    
        if (r13 != com.smartdigimkt.p1352k0.AbstractC18133n.f67329C) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x019f, code lost:
    
        r8 = com.smartdigimkt.p1352k0.AbstractC18133n.m77229b(r15, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a5, code lost:
    
        r2 = 16777215 & r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01ab, code lost:
    
        if (r2 != com.smartdigimkt.p1352k0.AbstractC18133n.f67333c) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ad, code lost:
    
        r8 = com.smartdigimkt.p1352k0.AbstractC18133n.m77226a(r13, r6);
     */
    /* JADX INFO: renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m77232b(long j) throws C17781y {
        C18135p c18135p;
        ArrayList arrayListM77231a;
        C18096g c18096g;
        int i;
        int i2;
        C18135p c18135p2 = this;
        while (!c18135p2.f67365d.isEmpty() && ((C18120a) c18135p2.f67365d.peek()).f67158P0 == j) {
            C18120a c18120a = (C18120a) c18135p2.f67365d.pop();
            if (c18120a.f67254a == AbstractC18122c.f67166C) {
                ArrayList arrayList = new ArrayList();
                C18096g c18096g2 = new C18096g();
                C18121b c18121bM77210c = c18120a.m77210c(AbstractC18122c.f67163A0);
                C18201c c18201c = null;
                if (c18121bM77210c != null) {
                    boolean z = c18135p2.f67379r;
                    int i3 = AbstractC18128i.f67272a;
                    if (!z) {
                        C19092l c19092l = c18121bM77210c.f67161P0;
                        c19092l.m78014c(8);
                        while (true) {
                            int i4 = c19092l.f70350c;
                            int i5 = c19092l.f70349b;
                            if (i4 - i5 < 8) {
                                break;
                            }
                            int iM78008a = c19092l.m78008a();
                            if (c19092l.m78008a() == AbstractC18122c.f67165B0) {
                                break;
                            } else {
                                c19092l.m78014c(c19092l.f70349b + (iM78008a - 8));
                            }
                        }
                    }
                    if (c18201c != null) {
                        int i6 = 0;
                        while (true) {
                            InterfaceC18200b[] interfaceC18200bArr = c18201c.f67620a;
                            if (i6 >= interfaceC18200bArr.length) {
                                break;
                            }
                            InterfaceC18200b interfaceC18200b = interfaceC18200bArr[i6];
                            if (interfaceC18200b instanceof C18378j) {
                                C18378j c18378j = (C18378j) interfaceC18200b;
                                if ("iTunSMPB".equals(c18378j.f68061c) && c18096g2.m77192a(c18378j.f68062d)) {
                                    break;
                                } else {
                                    i6++;
                                }
                            } else {
                                if (interfaceC18200b instanceof C18385q) {
                                    C18385q c18385q = (C18385q) interfaceC18200b;
                                    if ("com.apple.iTunes".equals(c18385q.f68072b) && "iTunSMPB".equals(c18385q.f68073c) && c18096g2.m77192a(c18385q.f68074d)) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                                i6++;
                            }
                        }
                    }
                }
                try {
                    arrayListM77231a = c18135p2.m77231a(c18120a, c18096g2, false);
                } catch (C18127h unused) {
                    c18096g2 = new C18096g();
                    arrayListM77231a = c18135p2.m77231a(c18120a, c18096g2, true);
                }
                int size = arrayListM77231a.size();
                int i7 = 0;
                int size2 = -1;
                long jMax = -9223372036854775807L;
                while (i7 < size) {
                    C18141v c18141v = (C18141v) arrayListM77231a.get(i7);
                    C18138s c18138s = c18141v.f67415a;
                    InterfaceC18094e interfaceC18094e = c18135p2.f67374m;
                    int i8 = c18138s.f67383b;
                    C18543e0 c18543e0M77539c = ((C18550i) interfaceC18094e).m77539c(i7);
                    C18134o c18134o = new C18134o(c18138s, c18141v, c18543e0M77539c);
                    int i9 = c18141v.f67419e + 30;
                    C17775s c17775s = c18138s.f67387f;
                    ArrayList arrayList2 = arrayListM77231a;
                    int i10 = size;
                    String str = c17775s.f65783a;
                    String str2 = c17775s.f65787e;
                    int i11 = i7;
                    String str3 = c17775s.f65788f;
                    String str4 = c17775s.f65785c;
                    ArrayList arrayList3 = arrayList;
                    int i12 = c17775s.f65784b;
                    int i13 = size2;
                    int i14 = c17775s.f65793k;
                    long j2 = jMax;
                    int i15 = c17775s.f65794l;
                    float f = c17775s.f65795m;
                    int i16 = c17775s.f65796n;
                    float f2 = c17775s.f65797o;
                    byte[] bArr = c17775s.f65799q;
                    int i17 = c17775s.f65798p;
                    C18201c c18201c2 = c18201c;
                    C19148b c19148b = c17775s.f65800r;
                    int i18 = c17775s.f65801s;
                    int i19 = c17775s.f65802t;
                    int i20 = c17775s.f65803u;
                    int i21 = c17775s.f65804v;
                    int i22 = c17775s.f65805w;
                    int i23 = c17775s.f65806x;
                    String str5 = c17775s.f65807y;
                    int i24 = c17775s.f65808z;
                    long j3 = c17775s.f65792j;
                    C17775s c17775s2 = new C17775s(str, str2, str3, str4, i12, i9, i14, i15, f, i16, f2, bArr, i17, c19148b, i18, i19, i20, i21, i22, i23, str5, i24, j3, c17775s.f65790h, c17775s.f65791i, c17775s.f65786d);
                    if (c18138s.f67383b == 1) {
                        int i25 = c18096g2.f67121a;
                        if (i25 == -1 || (i2 = c18096g2.f67122b) == -1) {
                            c18096g = c18096g2;
                        } else {
                            c18096g = c18096g2;
                            c17775s2 = new C17775s(str, str2, str3, str4, i12, i9, i14, i15, f, c17775s2.f65796n, c17775s2.f65797o, bArr, i17, c19148b, i18, i19, i20, i25, i2, i23, str5, i24, j3, c17775s2.f65790h, c17775s2.f65791i, c17775s2.f65786d);
                        }
                        if (c18201c2 != null) {
                            c17775s2 = new C17775s(c17775s2.f65783a, c17775s2.f65787e, c17775s2.f65788f, c17775s2.f65785c, c17775s2.f65784b, c17775s2.f65789g, c17775s2.f65793k, c17775s2.f65794l, c17775s2.f65795m, c17775s2.f65796n, c17775s2.f65797o, c17775s2.f65799q, c17775s2.f65798p, c17775s2.f65800r, c17775s2.f65801s, c17775s2.f65802t, c17775s2.f65803u, c17775s2.f65804v, c17775s2.f65805w, c17775s2.f65806x, c17775s2.f65807y, c17775s2.f65808z, c17775s2.f65792j, c17775s2.f65790h, c17775s2.f65791i, c18201c2);
                        }
                    } else {
                        c18096g = c18096g2;
                    }
                    c18543e0M77539c.m77529a(c17775s2);
                    long j4 = c18138s.f67386e;
                    if (j4 == -9223372036854775807L) {
                        j4 = c18141v.f67422h;
                    }
                    jMax = Math.max(j2, j4);
                    if (c18138s.f67383b == 2) {
                        i = i13;
                        if (i == -1) {
                            size2 = arrayList3.size();
                        }
                        arrayList = arrayList3;
                        arrayList.add(c18134o);
                        i7 = i11 + 1;
                        arrayListM77231a = arrayList2;
                        size = i10;
                        c18201c = c18201c2;
                        c18096g2 = c18096g;
                        c18135p2 = this;
                    } else {
                        i = i13;
                    }
                    size2 = i;
                    arrayList = arrayList3;
                    arrayList.add(c18134o);
                    i7 = i11 + 1;
                    arrayListM77231a = arrayList2;
                    size = i10;
                    c18201c = c18201c2;
                    c18096g2 = c18096g;
                    c18135p2 = this;
                }
                c18135p = c18135p2;
                c18135p.f67377p = size2;
                c18135p.f67378q = jMax;
                C18134o[] c18134oArr = (C18134o[]) arrayList.toArray(new C18134o[arrayList.size()]);
                c18135p.f67375n = c18134oArr;
                long[][] jArr = new long[c18134oArr.length][];
                int[] iArr = new int[c18134oArr.length];
                long[] jArr2 = new long[c18134oArr.length];
                boolean[] zArr = new boolean[c18134oArr.length];
                for (int i26 = 0; i26 < c18134oArr.length; i26++) {
                    jArr[i26] = new long[c18134oArr[i26].f67358b.f67416b];
                    jArr2[i26] = c18134oArr[i26].f67358b.f67420f[0];
                }
                long j5 = 0;
                int i27 = 0;
                while (i27 < c18134oArr.length) {
                    long j6 = Long.MAX_VALUE;
                    int i28 = -1;
                    for (int i29 = 0; i29 < c18134oArr.length; i29++) {
                        if (!zArr[i29]) {
                            long j7 = jArr2[i29];
                            if (j7 <= j6) {
                                i28 = i29;
                                j6 = j7;
                            }
                        }
                    }
                    int i30 = iArr[i28];
                    long[] jArr3 = jArr[i28];
                    jArr3[i30] = j5;
                    C18141v c18141v2 = c18134oArr[i28].f67358b;
                    j5 += (long) c18141v2.f67418d[i30];
                    int i31 = i30 + 1;
                    iArr[i28] = i31;
                    if (i31 < jArr3.length) {
                        jArr2[i28] = c18141v2.f67420f[i31];
                    } else {
                        zArr[i28] = true;
                        i27++;
                    }
                }
                c18135p.f67376o = jArr;
                C18550i c18550i = (C18550i) c18135p.f67374m;
                c18550i.f68470s = true;
                c18550i.f68465n.post(c18550i.f68463l);
                C18550i c18550i2 = (C18550i) c18135p.f67374m;
                c18550i2.f68467p = c18135p;
                c18550i2.f68465n.post(c18550i2.f68463l);
                c18135p.f67365d.clear();
                c18135p.f67366e = 2;
            } else {
                c18135p = c18135p2;
                if (!c18135p.f67365d.isEmpty()) {
                    ((C18120a) c18135p.f67365d.peek()).f67160R0.add(c18120a);
                }
            }
            c18135p2 = c18135p;
        }
        C18135p c18135p3 = c18135p2;
        if (c18135p3.f67366e != 2) {
            c18135p3.f67366e = 0;
            c18135p3.f67369h = 0;
        }
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18093d
    /* JADX INFO: renamed from: a */
    public final void mo77189a(long j, long j2) {
        int iM77234a;
        this.f67365d.clear();
        this.f67369h = 0;
        this.f67371j = -1;
        this.f67372k = 0;
        this.f67373l = 0;
        if (j == 0) {
            this.f67366e = 0;
            this.f67369h = 0;
            return;
        }
        C18134o[] c18134oArr = this.f67375n;
        if (c18134oArr != null) {
            for (C18134o c18134o : c18134oArr) {
                C18141v c18141v = c18134o.f67358b;
                long[] jArr = c18141v.f67420f;
                int i = AbstractC19100t.f70365a;
                int iBinarySearch = Arrays.binarySearch(jArr, j2);
                if (iBinarySearch < 0) {
                    iM77234a = -(iBinarySearch + 2);
                } else {
                    while (true) {
                        int i2 = iBinarySearch - 1;
                        if (i2 < 0 || jArr[i2] != j2) {
                            break;
                        } else {
                            iBinarySearch = i2;
                        }
                    }
                    iM77234a = iBinarySearch;
                }
                while (true) {
                    if (iM77234a < 0) {
                        iM77234a = -1;
                        break;
                    } else if ((c18141v.f67421g[iM77234a] & 1) != 0) {
                        break;
                    } else {
                        iM77234a--;
                    }
                }
                if (iM77234a == -1) {
                    iM77234a = c18141v.m77234a(j2);
                }
                c18134o.f67360d = iM77234a;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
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
    public final int mo77188a(C18091b c18091b, C18097h c18097h) throws InterruptedException, C17781y, EOFException {
        boolean z;
        boolean z2;
        while (true) {
            int i = this.f67366e;
            if (i == 0) {
                if (this.f67369h == 0) {
                    if (!c18091b.m77185a(this.f67364c.f70348a, 0, 8, true)) {
                        return -1;
                    }
                    this.f67369h = 8;
                    this.f67364c.m78014c(0);
                    this.f67368g = this.f67364c.m78017f();
                    this.f67367f = this.f67364c.m78008a();
                }
                long j = this.f67368g;
                if (j == 1) {
                    c18091b.m77185a(this.f67364c.f70348a, 8, 8, false);
                    this.f67369h += 8;
                    this.f67368g = this.f67364c.m78020i();
                } else if (j == 0) {
                    long j2 = c18091b.f67114c;
                    if (j2 == -1 && !this.f67365d.isEmpty()) {
                        j2 = ((C18120a) this.f67365d.peek()).f67158P0;
                    }
                    if (j2 != -1) {
                        this.f67368g = (j2 - c18091b.f67115d) + ((long) this.f67369h);
                    }
                }
                long j3 = this.f67368g;
                int i2 = this.f67369h;
                long j4 = i2;
                if (j3 >= j4) {
                    int i3 = this.f67367f;
                    if (i3 != AbstractC18122c.f67166C && i3 != AbstractC18122c.f67170E && i3 != AbstractC18122c.f67172F && i3 != AbstractC18122c.f67174G && i3 != AbstractC18122c.f67176H && i3 != AbstractC18122c.f67193Q) {
                        if (i3 != AbstractC18122c.f67195S && i3 != AbstractC18122c.f67168D && i3 != AbstractC18122c.f67196T && i3 != AbstractC18122c.f67197U && i3 != AbstractC18122c.f67227m0 && i3 != AbstractC18122c.f67229n0 && i3 != AbstractC18122c.f67231o0 && i3 != AbstractC18122c.f67194R && i3 != AbstractC18122c.f67233p0 && i3 != AbstractC18122c.f67235q0 && i3 != AbstractC18122c.f67237r0 && i3 != AbstractC18122c.f67239s0 && i3 != AbstractC18122c.f67241t0 && i3 != AbstractC18122c.f67192P && i3 != AbstractC18122c.f67204b && i3 != AbstractC18122c.f67163A0) {
                            this.f67370i = null;
                            this.f67366e = 1;
                        } else {
                            if (i2 != 8) {
                                throw new IllegalStateException();
                            }
                            if (j3 <= 2147483647L) {
                                C19092l c19092l = new C19092l((int) j3);
                                this.f67370i = c19092l;
                                System.arraycopy(this.f67364c.f70348a, 0, c19092l.f70348a, 0, 8);
                                this.f67366e = 1;
                            } else {
                                throw new IllegalStateException();
                            }
                        }
                    } else {
                        long j5 = (c18091b.f67115d + j3) - j4;
                        this.f67365d.push(new C18120a(this.f67367f, j5));
                        if (this.f67368g == this.f67369h) {
                            m77232b(j5);
                        } else {
                            this.f67366e = 0;
                            this.f67369h = 0;
                        }
                    }
                } else {
                    throw new C17781y("Atom size less than header length (unsupported).");
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        long j6 = c18091b.f67115d;
                        if (this.f67371j == -1) {
                            int i4 = -1;
                            int i5 = -1;
                            boolean z3 = true;
                            boolean z4 = true;
                            long j7 = Long.MAX_VALUE;
                            long j8 = Long.MAX_VALUE;
                            long j9 = Long.MAX_VALUE;
                            int i6 = 0;
                            while (true) {
                                C18134o[] c18134oArr = this.f67375n;
                                if (i6 >= c18134oArr.length) {
                                    break;
                                }
                                C18134o c18134o = c18134oArr[i6];
                                int i7 = c18134o.f67360d;
                                C18141v c18141v = c18134o.f67358b;
                                if (i7 != c18141v.f67416b) {
                                    long j10 = c18141v.f67417c[i7];
                                    long j11 = this.f67376o[i6][i7];
                                    long j12 = j10 - j6;
                                    boolean z5 = j12 < 0 || j12 >= 262144;
                                    if ((!z5 && z4) || (z5 == z4 && j12 < j9)) {
                                        i5 = i6;
                                        z4 = z5;
                                        j9 = j12;
                                        j8 = j11;
                                    }
                                    if (j11 < j7) {
                                        i4 = i6;
                                        z3 = z5;
                                        j7 = j11;
                                    }
                                }
                                i6++;
                            }
                            int i8 = (j7 == LongCompanionObject.MAX_VALUE || !z3 || j8 < j7 + 10485760) ? i5 : i4;
                            this.f67371j = i8;
                            if (i8 == -1) {
                                return -1;
                            }
                        }
                        C18134o c18134o2 = this.f67375n[this.f67371j];
                        C18543e0 c18543e0 = c18134o2.f67359c;
                        int i9 = c18134o2.f67360d;
                        C18141v c18141v2 = c18134o2.f67358b;
                        long j13 = c18141v2.f67417c[i9];
                        int i10 = c18141v2.f67418d[i9];
                        long j14 = (j13 - j6) + ((long) this.f67372k);
                        if (j14 >= 0 && j14 < 262144) {
                            if (c18134o2.f67357a.f67388g == 1) {
                                j14 += 8;
                                i10 -= 8;
                            }
                            c18091b.m77186b((int) j14);
                            int i11 = c18134o2.f67357a.f67391j;
                            if (i11 == 0) {
                                while (true) {
                                    int i12 = this.f67372k;
                                    if (i12 >= i10) {
                                        break;
                                    }
                                    int iM77523a = c18543e0.m77523a(c18091b, i10 - i12);
                                    this.f67372k += iM77523a;
                                    this.f67373l -= iM77523a;
                                }
                            } else {
                                byte[] bArr = this.f67363b.f70348a;
                                ?? r5 = 0;
                                bArr[0] = 0;
                                bArr[1] = 0;
                                bArr[2] = 0;
                                int i13 = 4 - i11;
                                while (this.f67372k < i10) {
                                    int i14 = this.f67373l;
                                    if (i14 == 0) {
                                        c18091b.m77185a(this.f67363b.f70348a, i13, i11, r5);
                                        this.f67363b.m78014c(r5);
                                        this.f67373l = this.f67363b.m78019h();
                                        this.f67362a.m78014c(r5);
                                        c18543e0.m77525a(4, this.f67362a);
                                        this.f67372k += 4;
                                        i10 += i13;
                                    } else {
                                        int iM77523a2 = c18543e0.m77523a(c18091b, i14);
                                        this.f67372k += iM77523a2;
                                        this.f67373l -= iM77523a2;
                                    }
                                    r5 = 0;
                                }
                            }
                            int i15 = i10;
                            C18141v c18141v3 = c18134o2.f67358b;
                            c18543e0.m77527a(c18141v3.f67420f[i9], c18141v3.f67421g[i9], i15, 0, null);
                            c18134o2.f67360d++;
                            this.f67371j = -1;
                            this.f67372k = 0;
                            this.f67373l = 0;
                            return 0;
                        }
                        c18097h.f67123a = j13;
                        return 1;
                    }
                    throw new IllegalStateException();
                }
                long j15 = this.f67368g;
                int i16 = this.f67369h;
                long j16 = j15 - ((long) i16);
                long j17 = c18091b.f67115d + j16;
                C19092l c19092l2 = this.f67370i;
                if (c19092l2 != null) {
                    c18091b.m77185a(c19092l2.f70348a, i16, (int) j16, false);
                    if (this.f67367f == AbstractC18122c.f67204b) {
                        C19092l c19092l3 = this.f67370i;
                        c19092l3.m78014c(8);
                        if (c19092l3.m78008a() != f67361s) {
                            c19092l3.m78014c(c19092l3.f70349b + 4);
                            while (c19092l3.f70350c - c19092l3.f70349b > 0) {
                                if (c19092l3.m78008a() == f67361s) {
                                    z2 = true;
                                    break;
                                }
                            }
                            z2 = false;
                            this.f67379r = z2;
                        } else {
                            z2 = true;
                            this.f67379r = z2;
                        }
                    } else if (!this.f67365d.isEmpty()) {
                        ((C18120a) this.f67365d.peek()).f67159Q0.add(new C18121b(this.f67367f, this.f67370i));
                    }
                } else if (j16 < 262144) {
                    c18091b.m77186b((int) j16);
                } else {
                    c18097h.f67123a = j17;
                    z = true;
                    m77232b(j17);
                    if (z && this.f67366e != 2) {
                        return 1;
                    }
                }
                z = false;
                m77232b(j17);
                if (z) {
                    continue;
                }
            }
        }
    }

    @Override // com.smartdigimkt.p1346j0.InterfaceC18100k
    /* JADX INFO: renamed from: a */
    public final C18098i mo77180a(long j) {
        long jMin;
        long jMin2;
        long j2;
        int iM77234a;
        int iM77234a2;
        int iM77234a3;
        long j3;
        int iM77234a4;
        long j4 = j;
        C18134o[] c18134oArr = this.f67375n;
        if (c18134oArr.length == 0) {
            C18101l c18101l = C18101l.f67128c;
            return new C18098i(c18101l, c18101l);
        }
        int i = this.f67377p;
        if (i != -1) {
            C18141v c18141v = c18134oArr[i].f67358b;
            long[] jArr = c18141v.f67420f;
            int i2 = AbstractC19100t.f70365a;
            int iBinarySearch = Arrays.binarySearch(jArr, j4);
            if (iBinarySearch < 0) {
                iM77234a3 = -(iBinarySearch + 2);
            } else {
                while (true) {
                    int i3 = iBinarySearch - 1;
                    if (i3 < 0 || jArr[i3] != j4) {
                        break;
                    }
                    iBinarySearch = i3;
                }
                iM77234a3 = iBinarySearch;
            }
            while (true) {
                if (iM77234a3 < 0) {
                    iM77234a3 = -1;
                    break;
                }
                if ((c18141v.f67421g[iM77234a3] & 1) != 0) {
                    break;
                }
                iM77234a3--;
            }
            if (iM77234a3 == -1) {
                iM77234a3 = c18141v.m77234a(j4);
            }
            if (iM77234a3 == -1) {
                C18101l c18101l2 = C18101l.f67128c;
                return new C18098i(c18101l2, c18101l2);
            }
            long j5 = c18141v.f67420f[iM77234a3];
            jMin = c18141v.f67417c[iM77234a3];
            if (j5 >= j4 || iM77234a3 >= c18141v.f67416b - 1 || (iM77234a4 = c18141v.m77234a(j4)) == -1 || iM77234a4 == iM77234a3) {
                j3 = -1;
                j2 = -9223372036854775807L;
            } else {
                j2 = c18141v.f67420f[iM77234a4];
                j3 = c18141v.f67417c[iM77234a4];
            }
            jMin2 = j3;
            j4 = j5;
        } else {
            jMin = LongCompanionObject.MAX_VALUE;
            jMin2 = -1;
            j2 = -9223372036854775807L;
        }
        int i4 = 0;
        while (true) {
            C18134o[] c18134oArr2 = this.f67375n;
            if (i4 >= c18134oArr2.length) {
                break;
            }
            if (i4 != this.f67377p) {
                C18141v c18141v2 = c18134oArr2[i4].f67358b;
                long[] jArr2 = c18141v2.f67420f;
                int i5 = AbstractC19100t.f70365a;
                int iBinarySearch2 = Arrays.binarySearch(jArr2, j4);
                if (iBinarySearch2 < 0) {
                    iM77234a = -(iBinarySearch2 + 2);
                } else {
                    while (true) {
                        int i6 = iBinarySearch2 - 1;
                        if (i6 < 0 || jArr2[i6] != j4) {
                            break;
                        }
                        iBinarySearch2 = i6;
                    }
                    iM77234a = iBinarySearch2;
                }
                while (true) {
                    if (iM77234a < 0) {
                        iM77234a = -1;
                        break;
                    }
                    if ((c18141v2.f67421g[iM77234a] & 1) != 0) {
                        break;
                    }
                    iM77234a--;
                }
                if (iM77234a == -1) {
                    iM77234a = c18141v2.m77234a(j4);
                }
                if (iM77234a != -1) {
                    jMin = Math.min(c18141v2.f67417c[iM77234a], jMin);
                }
                if (j2 != -9223372036854775807L) {
                    long[] jArr3 = c18141v2.f67420f;
                    int i7 = AbstractC19100t.f70365a;
                    int iBinarySearch3 = Arrays.binarySearch(jArr3, j2);
                    if (iBinarySearch3 < 0) {
                        iM77234a2 = -(iBinarySearch3 + 2);
                    } else {
                        while (true) {
                            int i8 = iBinarySearch3 - 1;
                            if (i8 < 0 || jArr3[i8] != j2) {
                                break;
                            }
                            iBinarySearch3 = i8;
                        }
                        iM77234a2 = iBinarySearch3;
                    }
                    while (true) {
                        if (iM77234a2 < 0) {
                            iM77234a2 = -1;
                            break;
                        }
                        if ((c18141v2.f67421g[iM77234a2] & 1) != 0) {
                            break;
                        }
                        iM77234a2--;
                    }
                    if (iM77234a2 == -1) {
                        iM77234a2 = c18141v2.m77234a(j2);
                    }
                    if (iM77234a2 != -1) {
                        jMin2 = Math.min(c18141v2.f67417c[iM77234a2], jMin2);
                    }
                }
            }
            i4++;
        }
        C18101l c18101l3 = new C18101l(j4, jMin);
        if (j2 == -9223372036854775807L) {
            return new C18098i(c18101l3, c18101l3);
        }
        return new C18098i(c18101l3, new C18101l(j2, jMin2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0335  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0140  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ArrayList m77231a(C18120a c18120a, C18096g c18096g, boolean z) throws C17781y {
        C18138s c18138sM77219a;
        InterfaceC18124e c18126g;
        boolean z2;
        int iM78019h;
        int i;
        int i2;
        int i3;
        boolean z3;
        ArrayList arrayList;
        int i4;
        int i5;
        String str;
        C18138s c18138s;
        long[] jArr;
        long j;
        long[] jArr2;
        int[] iArr;
        int[] iArr2;
        int i6;
        long jM78038a;
        long[] jArr3;
        C18141v c18141v;
        String str2;
        boolean z4;
        int i7;
        long j2;
        int[] iArr3;
        int[] iArr4;
        long[] jArr4;
        int[] iArr5;
        int[] iArr6;
        long[] jArr5;
        C18141v c18141v2;
        int i8;
        long[] jArr6;
        int i9;
        int i10;
        ArrayList arrayList2;
        C18120a c18120a2 = c18120a;
        ArrayList arrayList3 = new ArrayList();
        int i11 = 0;
        int i12 = 0;
        while (i12 < c18120a2.f67160R0.size()) {
            C18120a c18120a3 = (C18120a) c18120a2.f67160R0.get(i12);
            if (c18120a3.f67254a == AbstractC18122c.f67170E && (c18138sM77219a = AbstractC18128i.m77219a(c18120a3, c18120a2.m77210c(AbstractC18122c.f67168D), -9223372036854775807L, null, z, this.f67379r)) != null) {
                C18120a c18120aM77209b = c18120a3.m77209b(AbstractC18122c.f67172F).m77209b(AbstractC18122c.f67174G).m77209b(AbstractC18122c.f67176H);
                C18121b c18121bM77210c = c18120aM77209b.m77210c(AbstractC18122c.f67235q0);
                if (c18121bM77210c != null) {
                    c18126g = new C18125f(c18121bM77210c);
                } else {
                    C18121b c18121bM77210c2 = c18120aM77209b.m77210c(AbstractC18122c.f67237r0);
                    if (c18121bM77210c2 != null) {
                        c18126g = new C18126g(c18121bM77210c2);
                    } else {
                        throw new C17781y("Track has no sample table size information");
                    }
                }
                int iMo77214b = c18126g.mo77214b();
                if (iMo77214b == 0) {
                    c18141v = new C18141v(c18138sM77219a, new long[i11], new int[i11], 0, new long[i11], new int[i11], -9223372036854775807L);
                    arrayList = arrayList3;
                    i4 = i12;
                } else {
                    C18121b c18121bM77210c3 = c18120aM77209b.m77210c(AbstractC18122c.f67239s0);
                    if (c18121bM77210c3 == null) {
                        c18121bM77210c3 = c18120aM77209b.m77210c(AbstractC18122c.f67241t0);
                        z2 = 1;
                    } else {
                        z2 = i11;
                    }
                    C19092l c19092l = c18121bM77210c3.f67161P0;
                    C19092l c19092l2 = c18120aM77209b.m77210c(AbstractC18122c.f67233p0).f67161P0;
                    C19092l c19092l3 = c18120aM77209b.m77210c(AbstractC18122c.f67227m0).f67161P0;
                    C18121b c18121bM77210c4 = c18120aM77209b.m77210c(AbstractC18122c.f67229n0);
                    C19092l c19092l4 = null;
                    C19092l c19092l5 = c18121bM77210c4 != null ? c18121bM77210c4.f67161P0 : null;
                    C18121b c18121bM77210c5 = c18120aM77209b.m77210c(AbstractC18122c.f67231o0);
                    C19092l c19092l6 = c18121bM77210c5 != null ? c18121bM77210c5.f67161P0 : null;
                    C18123d c18123d = new C18123d(c19092l2, c19092l, z2);
                    c19092l3.m78014c(12);
                    int iM78019h2 = c19092l3.m78019h() - 1;
                    int iM78019h3 = c19092l3.m78019h();
                    int iM78019h4 = c19092l3.m78019h();
                    if (c19092l6 != null) {
                        c19092l6.m78014c(12);
                        iM78019h = c19092l6.m78019h();
                    } else {
                        iM78019h = 0;
                    }
                    if (c19092l5 != null) {
                        c19092l5.m78014c(12);
                        int iM78019h5 = c19092l5.m78019h();
                        if (iM78019h5 > 0) {
                            int iM78019h6 = c19092l5.m78019h() - 1;
                            C19092l c19092l7 = c19092l5;
                            i2 = iM78019h5;
                            i = iM78019h6;
                            c19092l4 = c19092l7;
                        } else {
                            i2 = iM78019h5;
                            i = -1;
                        }
                    } else {
                        c19092l4 = c19092l5;
                        i = -1;
                        i2 = 0;
                    }
                    if (c18126g.mo77213a()) {
                        i3 = i;
                        if ("audio/raw".equals(c18138sM77219a.f67387f.f65788f) && iM78019h2 == 0 && iM78019h == 0 && i2 == 0) {
                            z3 = true;
                        }
                        long j3 = 0;
                        if (z3) {
                            long[] jArr7 = new long[iMo77214b];
                            iArr2 = new int[iMo77214b];
                            long[] jArr8 = new long[iMo77214b];
                            iArr = new int[iMo77214b];
                            int i13 = i2;
                            long j4 = 0;
                            long j5 = 0;
                            int i14 = 0;
                            int iM78019h7 = 0;
                            int i15 = 0;
                            int iM78008a = 0;
                            int iM78008a2 = iM78019h4;
                            int iM78019h8 = i3;
                            int i16 = 0;
                            arrayList = arrayList3;
                            int i17 = iM78019h3;
                            i4 = i12;
                            int i18 = iM78019h2;
                            while (i16 < iMo77214b) {
                                while (i15 == 0) {
                                    if (c18123d.m77212a()) {
                                        j5 = c18123d.f67258d;
                                        i15 = c18123d.f67257c;
                                        i17 = i17;
                                        i13 = i13;
                                    } else {
                                        throw new IllegalStateException();
                                    }
                                }
                                int i19 = i13;
                                int i20 = i17;
                                if (c19092l6 != null) {
                                    while (iM78019h7 == 0 && iM78019h > 0) {
                                        iM78019h7 = c19092l6.m78019h();
                                        iM78008a = c19092l6.m78008a();
                                        iM78019h--;
                                    }
                                    iM78019h7--;
                                }
                                int i21 = iM78008a;
                                jArr7[i16] = j5;
                                int iMo77215c = c18126g.mo77215c();
                                iArr2[i16] = iMo77215c;
                                if (iMo77215c > i14) {
                                    i14 = iMo77215c;
                                }
                                int i22 = iMo77214b;
                                InterfaceC18124e interfaceC18124e = c18126g;
                                jArr8[i16] = j4 + ((long) i21);
                                iArr[i16] = c19092l4 == null ? 1 : 0;
                                if (i16 == iM78019h8) {
                                    iArr[i16] = 1;
                                    i10 = i19 - 1;
                                    if (i10 > 0) {
                                        iM78019h8 = c19092l4.m78019h() - 1;
                                    }
                                    jArr6 = jArr7;
                                    i9 = i21;
                                } else {
                                    jArr6 = jArr7;
                                    i9 = i21;
                                    i10 = i19;
                                }
                                j4 += (long) iM78008a2;
                                int iM78019h9 = i20 - 1;
                                if (iM78019h9 == 0 && i18 > 0) {
                                    iM78019h9 = c19092l3.m78019h();
                                    i18--;
                                    iM78008a2 = c19092l3.m78008a();
                                }
                                int i23 = iM78019h9;
                                j5 += (long) iArr2[i16];
                                i15--;
                                i16++;
                                jArr7 = jArr6;
                                i13 = i10;
                                iMo77214b = i22;
                                iM78008a = i9;
                                c18126g = interfaceC18124e;
                                i17 = i23;
                            }
                            int i24 = i13;
                            int i25 = i17;
                            int i26 = iMo77214b;
                            jArr2 = jArr7;
                            int i27 = iM78008a;
                            i5 = i26;
                            j = j4 + ((long) i27);
                            if (iM78019h7 == 0) {
                                while (iM78019h > 0) {
                                    if (c19092l6.m78019h() == 0) {
                                        c19092l6.m78008a();
                                        iM78019h--;
                                    } else {
                                        throw new IllegalArgumentException();
                                    }
                                }
                                if (i24 == 0 && i25 == 0) {
                                    i8 = i15;
                                    if (i8 == 0 && i18 == 0) {
                                        str = "AtomParsers";
                                        c18138s = c18138sM77219a;
                                    }
                                    jArr = jArr8;
                                    i6 = i14;
                                } else {
                                    i8 = i15;
                                }
                                StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                                c18138s = c18138sM77219a;
                                sb.append(c18138s.f67382a);
                                sb.append(": remainingSynchronizationSamples ");
                                sb.append(i24);
                                sb.append(", remainingSamplesAtTimestampDelta ");
                                sb.append(i25);
                                sb.append(", remainingSamplesInChunk ");
                                sb.append(i8);
                                sb.append(", remainingTimestampDeltaChanges ");
                                sb.append(i18);
                                String string = sb.toString();
                                str = "AtomParsers";
                                Log.w(str, string);
                                jArr = jArr8;
                                i6 = i14;
                            } else {
                                throw new IllegalArgumentException();
                            }
                        } else {
                            arrayList = arrayList3;
                            i4 = i12;
                            i5 = iMo77214b;
                            str = "AtomParsers";
                            c18138s = c18138sM77219a;
                            int i28 = c18123d.f67255a;
                            long[] jArr9 = new long[i28];
                            int[] iArr7 = new int[i28];
                            while (c18123d.m77212a()) {
                                int i29 = c18123d.f67256b;
                                jArr9[i29] = c18123d.f67258d;
                                iArr7[i29] = c18123d.f67257c;
                            }
                            C17775s c17775s = c18138s.f67387f;
                            int iM78035a = AbstractC19100t.m78035a(c17775s.f65803u, c17775s.f65801s);
                            long j6 = iM78019h4;
                            int i30 = 8192 / iM78035a;
                            int i31 = 0;
                            for (int i32 = 0; i32 < i28; i32++) {
                                int i33 = iArr7[i32];
                                int i34 = AbstractC19100t.f70365a;
                                i31 += ((i33 + i30) - 1) / i30;
                            }
                            long[] jArr10 = new long[i31];
                            int[] iArr8 = new int[i31];
                            jArr = new long[i31];
                            int[] iArr9 = new int[i31];
                            int i35 = 0;
                            int i36 = 0;
                            int i37 = 0;
                            int i38 = 0;
                            while (i35 < i28) {
                                int i39 = iArr7[i35];
                                long j7 = jArr9[i35];
                                long[] jArr11 = jArr9;
                                int i40 = i39;
                                int i41 = i28;
                                int iMax = i38;
                                while (i40 > 0) {
                                    int iMin = Math.min(i30, i40);
                                    jArr10[i37] = j7;
                                    int[] iArr10 = iArr7;
                                    int i42 = iM78035a * iMin;
                                    iArr8[i37] = i42;
                                    iMax = Math.max(iMax, i42);
                                    jArr[i37] = ((long) i36) * j6;
                                    iArr9[i37] = 1;
                                    j7 += (long) iArr8[i37];
                                    i36 += iMin;
                                    i40 -= iMin;
                                    i37++;
                                    iArr7 = iArr10;
                                    iM78035a = iM78035a;
                                }
                                i35++;
                                i38 = iMax;
                                i28 = i41;
                                jArr9 = jArr11;
                            }
                            j = j6 * ((long) i36);
                            jArr2 = jArr10;
                            iArr = iArr9;
                            iArr2 = iArr8;
                            i6 = i38;
                        }
                        long j8 = j;
                        jM78038a = AbstractC19100t.m78038a(j8, C11367C.MICROS_PER_SECOND, c18138s.f67384c);
                        jArr3 = c18138s.f67389h;
                        if (jArr3 == null && (c18096g.f67121a == -1 || c18096g.f67122b == -1)) {
                            if (jArr3.length == 1 && c18138s.f67383b == 1 && jArr.length >= 2) {
                                long j9 = c18138s.f67390i[0];
                                str2 = str;
                                long jM78038a2 = AbstractC19100t.m78038a(jArr3[0], c18138s.f67384c, c18138s.f67385d) + j9;
                                int length = jArr.length - 1;
                                int iMax2 = Math.max(0, Math.min(3, length));
                                int iMax3 = Math.max(0, Math.min(jArr.length - 3, length));
                                long j10 = jArr[0];
                                if (j10 <= j9 && j9 < jArr[iMax2] && jArr[iMax3] < jM78038a2 && jM78038a2 <= j8) {
                                    long j11 = j8 - jM78038a2;
                                    long jM78038a3 = AbstractC19100t.m78038a(j9 - j10, c18138s.f67387f.f65802t, c18138s.f67384c);
                                    long jM78038a4 = AbstractC19100t.m78038a(j11, c18138s.f67387f.f65802t, c18138s.f67384c);
                                    if ((jM78038a3 != 0 || jM78038a4 != 0) && jM78038a3 <= 2147483647L && jM78038a4 <= 2147483647L) {
                                        c18096g.f67121a = (int) jM78038a3;
                                        c18096g.f67122b = (int) jM78038a4;
                                        AbstractC19100t.m78041a(jArr, c18138s.f67384c);
                                        c18141v2 = new C18141v(c18138s, jArr2, iArr2, i6, jArr, iArr, jM78038a);
                                    }
                                    c18141v = c18141v2;
                                }
                            } else {
                                str2 = str;
                            }
                            long[] jArr12 = c18138s.f67389h;
                            if (jArr12.length == 1 && jArr12[0] == 0) {
                                long j12 = c18138s.f67390i[0];
                                for (int i43 = 0; i43 < jArr.length; i43++) {
                                    jArr[i43] = AbstractC19100t.m78038a(jArr[i43] - j12, C11367C.MICROS_PER_SECOND, c18138s.f67384c);
                                }
                                c18141v2 = new C18141v(c18138s, jArr2, iArr2, i6, jArr, iArr, AbstractC19100t.m78038a(j8 - j12, C11367C.MICROS_PER_SECOND, c18138s.f67384c));
                                c18141v = c18141v2;
                            } else {
                                boolean z5 = c18138s.f67383b == 1;
                                int i44 = 0;
                                int i45 = 0;
                                boolean z6 = false;
                                int i46 = 0;
                                while (true) {
                                    long[] jArr13 = c18138s.f67389h;
                                    if (i46 >= jArr13.length) {
                                        break;
                                    }
                                    int[] iArr11 = iArr2;
                                    long j13 = c18138s.f67390i[i46];
                                    if (j13 != -1) {
                                        long jM78038a5 = AbstractC19100t.m78038a(jArr13[i46], c18138s.f67384c, c18138s.f67385d);
                                        int iM78037a = AbstractC19100t.m78037a(jArr, j13, true, true);
                                        int iM78037a2 = AbstractC19100t.m78037a(jArr, j13 + jM78038a5, z5, false);
                                        int i47 = (iM78037a2 - iM78037a) + i44;
                                        z6 = (i45 != iM78037a) | z6;
                                        i44 = i47;
                                        i45 = iM78037a2;
                                    }
                                    i46++;
                                    iArr2 = iArr11;
                                }
                                int[] iArr12 = iArr2;
                                boolean z7 = (i44 != i5) | z6;
                                long[] jArr14 = z7 ? new long[i44] : jArr2;
                                int[] iArr13 = z7 ? new int[i44] : iArr12;
                                if (z7) {
                                    i6 = 0;
                                }
                                int[] iArr14 = z7 ? new int[i44] : iArr;
                                long[] jArr15 = new long[i44];
                                int i48 = 0;
                                int i49 = 0;
                                while (true) {
                                    long[] jArr16 = c18138s.f67389h;
                                    if (i49 < jArr16.length) {
                                        int[] iArr15 = iArr13;
                                        int[] iArr16 = iArr14;
                                        long j14 = c18138s.f67390i[i49];
                                        long j15 = jArr16[i49];
                                        if (j14 != -1) {
                                            i7 = i49;
                                            long[] jArr17 = jArr14;
                                            long jM78038a6 = AbstractC19100t.m78038a(j15, c18138s.f67384c, c18138s.f67385d) + j14;
                                            int iM78037a3 = AbstractC19100t.m78037a(jArr, j14, true, true);
                                            int iM78037a4 = AbstractC19100t.m78037a(jArr, jM78038a6, z5, false);
                                            if (z7) {
                                                int i50 = iM78037a4 - iM78037a3;
                                                System.arraycopy(jArr2, iM78037a3, jArr17, i48, i50);
                                                z4 = z5;
                                                iArr3 = iArr12;
                                                jArr4 = jArr2;
                                                iArr6 = iArr15;
                                                System.arraycopy(iArr3, iM78037a3, iArr6, i48, i50);
                                                jArr5 = jArr17;
                                                iArr4 = iArr16;
                                                System.arraycopy(iArr, iM78037a3, iArr4, i48, i50);
                                            } else {
                                                iArr4 = iArr16;
                                                z4 = z5;
                                                iArr3 = iArr12;
                                                jArr4 = jArr2;
                                                iArr6 = iArr15;
                                                jArr5 = jArr17;
                                            }
                                            if (iM78037a3 < iM78037a4 && (iArr4[i48] & 1) == 0) {
                                                Log.w(str2, "Ignoring edit list: edit does not start with a sync sample.");
                                                throw new C18127h();
                                            }
                                            String str3 = str2;
                                            str2 = str3;
                                            int i51 = i6;
                                            while (true) {
                                                iArr5 = iArr;
                                                j2 = j15;
                                                if (iM78037a3 >= iM78037a4) {
                                                    break;
                                                }
                                                long j16 = j14;
                                                jArr15[i48] = AbstractC19100t.m78038a(j3, C11367C.MICROS_PER_SECOND, c18138s.f67385d) + AbstractC19100t.m78038a(jArr[iM78037a3] - j14, C11367C.MICROS_PER_SECOND, c18138s.f67384c);
                                                if (z7 && iArr6[i48] > i51) {
                                                    i51 = iArr3[iM78037a3];
                                                }
                                                i48++;
                                                iM78037a3++;
                                                j14 = j16;
                                                iArr = iArr5;
                                                j15 = j2;
                                            }
                                            i6 = i51;
                                        } else {
                                            z4 = z5;
                                            i7 = i49;
                                            j2 = j15;
                                            iArr3 = iArr12;
                                            iArr4 = iArr16;
                                            jArr4 = jArr2;
                                            iArr5 = iArr;
                                            iArr6 = iArr15;
                                            jArr5 = jArr14;
                                        }
                                        j3 += j2;
                                        i49 = i7 + 1;
                                        iArr13 = iArr6;
                                        iArr14 = iArr4;
                                        jArr2 = jArr4;
                                        jArr14 = jArr5;
                                        iArr = iArr5;
                                        iArr12 = iArr3;
                                        z5 = z4;
                                    } else {
                                        c18141v = new C18141v(c18138s, jArr14, iArr13, i6, jArr15, iArr14, AbstractC19100t.m78038a(j3, C11367C.MICROS_PER_SECOND, c18138s.f67384c));
                                        break;
                                    }
                                }
                            }
                        } else {
                            long[] jArr18 = jArr2;
                            int[] iArr17 = iArr2;
                            int[] iArr18 = iArr;
                            AbstractC19100t.m78041a(jArr, c18138s.f67384c);
                            c18141v = new C18141v(c18138s, jArr18, iArr17, i6, jArr, iArr18, jM78038a);
                        }
                    } else {
                        i3 = i;
                    }
                    z3 = false;
                    long j32 = 0;
                    if (z3) {
                    }
                    long j82 = j;
                    jM78038a = AbstractC19100t.m78038a(j82, C11367C.MICROS_PER_SECOND, c18138s.f67384c);
                    jArr3 = c18138s.f67389h;
                    if (jArr3 == null) {
                        long[] jArr182 = jArr2;
                        int[] iArr172 = iArr2;
                        int[] iArr182 = iArr;
                        AbstractC19100t.m78041a(jArr, c18138s.f67384c);
                        c18141v = new C18141v(c18138s, jArr182, iArr172, i6, jArr, iArr182, jM78038a);
                    }
                }
                if (c18141v.f67416b == 0) {
                    arrayList2 = arrayList;
                } else {
                    arrayList2 = arrayList;
                    arrayList2.add(c18141v);
                }
            } else {
                arrayList2 = arrayList3;
                i4 = i12;
            }
            i12 = i4 + 1;
            arrayList3 = arrayList2;
            i11 = 0;
            c18120a2 = c18120a;
        }
        return arrayList3;
    }
}
