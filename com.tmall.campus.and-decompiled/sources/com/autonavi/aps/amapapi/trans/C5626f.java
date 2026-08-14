package com.autonavi.aps.amapapi.trans;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.fragment.app.FragmentTransaction;
import com.alipay.sdk.p048m.p087u.C3775c;
import com.amap.api.col.p0933l.C3945fg;
import com.amap.api.col.p0933l.C3948fj;
import com.amap.api.col.p0933l.C4089kp;
import com.autonavi.aps.amapapi.restruct.C5611d;
import com.autonavi.aps.amapapi.restruct.C5612e;
import com.autonavi.aps.amapapi.restruct.C5613f;
import com.autonavi.aps.amapapi.restruct.C5614g;
import com.autonavi.aps.amapapi.restruct.C5616i;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.zip.CRC32;
import kotlin.jvm.internal.LongCompanionObject;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.trans.f */
/* JADX INFO: compiled from: Req.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"NewApi"})
public final class C5626f {

    /* JADX INFO: renamed from: I */
    protected static String f20769I;

    /* JADX INFO: renamed from: K */
    protected static String f20770K;

    /* JADX INFO: renamed from: a */
    public String f20789a = "1";

    /* JADX INFO: renamed from: b */
    protected short f20790b = 0;

    /* JADX INFO: renamed from: c */
    protected String f20791c = null;

    /* JADX INFO: renamed from: d */
    protected String f20792d = null;

    /* JADX INFO: renamed from: e */
    protected String f20793e = null;

    /* JADX INFO: renamed from: f */
    protected String f20794f = null;

    /* JADX INFO: renamed from: g */
    protected String f20795g = null;

    /* JADX INFO: renamed from: h */
    public String f20796h = null;

    /* JADX INFO: renamed from: i */
    public String f20797i = null;

    /* JADX INFO: renamed from: j */
    protected String f20798j = null;

    /* JADX INFO: renamed from: k */
    protected String f20799k = null;

    /* JADX INFO: renamed from: l */
    protected String f20800l = null;

    /* JADX INFO: renamed from: m */
    protected String f20801m = null;

    /* JADX INFO: renamed from: n */
    protected String f20802n = null;

    /* JADX INFO: renamed from: o */
    protected String f20803o = null;

    /* JADX INFO: renamed from: p */
    protected String f20804p = null;

    /* JADX INFO: renamed from: q */
    protected String f20805q = null;

    /* JADX INFO: renamed from: r */
    protected String f20806r = null;

    /* JADX INFO: renamed from: s */
    protected String f20807s = null;

    /* JADX INFO: renamed from: t */
    protected String f20808t = null;

    /* JADX INFO: renamed from: u */
    protected String f20809u = null;

    /* JADX INFO: renamed from: v */
    protected String f20810v = null;

    /* JADX INFO: renamed from: w */
    protected String f20811w = null;

    /* JADX INFO: renamed from: x */
    protected String f20812x = null;

    /* JADX INFO: renamed from: y */
    protected String f20813y = null;

    /* JADX INFO: renamed from: z */
    protected int f20814z = 0;

    /* JADX INFO: renamed from: A */
    protected ArrayList<C5611d> f20771A = new ArrayList<>();

    /* JADX INFO: renamed from: B */
    protected ArrayList<C5611d> f20772B = new ArrayList<>();

    /* JADX INFO: renamed from: C */
    protected String f20773C = null;

    /* JADX INFO: renamed from: D */
    protected String f20774D = null;

    /* JADX INFO: renamed from: E */
    protected ArrayList<C4089kp> f20775E = new ArrayList<>();

    /* JADX INFO: renamed from: F */
    protected String f20776F = null;

    /* JADX INFO: renamed from: G */
    protected String f20777G = null;

    /* JADX INFO: renamed from: H */
    protected byte[] f20778H = null;

    /* JADX INFO: renamed from: Q */
    private byte[] f20785Q = null;

    /* JADX INFO: renamed from: R */
    private int f20786R = 0;

    /* JADX INFO: renamed from: J */
    protected String f20779J = null;

    /* JADX INFO: renamed from: L */
    protected String f20780L = null;

    /* JADX INFO: renamed from: M */
    protected String f20781M = null;

    /* JADX INFO: renamed from: N */
    protected String f20782N = null;

    /* JADX INFO: renamed from: O */
    protected int f20783O = 0;

    /* JADX INFO: renamed from: S */
    private List<C5613f> f20787S = null;

    /* JADX INFO: renamed from: T */
    private List<C5611d> f20788T = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: P */
    final int f20784P = 3;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0355 A[PHI: r0
  0x0355: PHI (r0v46 int) = (r0v45 int), (r0v45 int), (r0v156 int) binds: [B:131:0x0338, B:133:0x033f, B:378:0x0355] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0464  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x04e0  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0525  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x05e1  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x05f6  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05fd  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06aa  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x06ad A[Catch: all -> 0x06c2, TryCatch #3 {all -> 0x06c2, blocks: (B:269:0x069f, B:273:0x06ad, B:274:0x06b3), top: B:385:0x069f }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x06b3 A[Catch: all -> 0x06c2, TRY_LEAVE, TryCatch #3 {all -> 0x06c2, blocks: (B:269:0x069f, B:273:0x06ad, B:274:0x06b3), top: B:385:0x069f }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06d5 A[Catch: all -> 0x06e1, TRY_LEAVE, TryCatch #2 {all -> 0x06e1, blocks: (B:279:0x06cd, B:281:0x06d5), top: B:383:0x06cd }] */
    /* JADX WARN: Removed duplicated region for block: B:297:0x070e  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0711  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x071f  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0737  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x082e  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0842  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x08e1  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x06e9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0258  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v31 */
    /* JADX WARN: Type inference failed for: r5v32 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final byte[] m17603a() {
        int length;
        int i;
        int length2;
        int length3;
        int length4;
        int i2;
        long jM17762b;
        int i3;
        long jM17762b2;
        String str;
        int i4;
        byte b;
        String str2;
        int length5;
        int length6;
        int iMin;
        byte[] bArr;
        int length7;
        int i5;
        int length8;
        int i6;
        int length9;
        int i7;
        byte[] bArrM17756a;
        int i8;
        int length10;
        int length11;
        byte[] bArr2;
        boolean zIsEmpty;
        byte[] bytes;
        char c;
        int i9;
        int length12;
        int length13;
        int i10;
        int i11;
        int length14;
        int length15;
        int i12 = 3;
        ?? r5 = 1;
        int i13 = 1;
        String str3 = "Req";
        m17601b();
        int i14 = 2;
        byte[] bArr3 = new byte[2];
        byte[] bArr4 = new byte[4];
        byte[] bArr5 = this.f20778H;
        int length16 = bArr5 != null ? bArr5.length + FragmentTransaction.TRANSIT_FRAGMENT_OPEN : 4096;
        byte[] bArr6 = this.f20785Q;
        if (bArr6 == null || length16 > this.f20786R) {
            bArr6 = new byte[length16];
            this.f20785Q = bArr6;
            this.f20786R = length16;
        }
        bArr6[0] = C5635i.m17784g(this.f20789a);
        byte[] bArr7 = null;
        byte[] bArrM17756a2 = C5635i.m17756a(this.f20790b, (byte[]) null);
        System.arraycopy(bArrM17756a2, 0, bArr6, 1, bArrM17756a2.length);
        int iM17597a = m17597a(this.f20805q, bArr6, m17597a(this.f20804p, bArr6, m17597a(this.f20796h, bArr6, m17597a(this.f20809u, bArr6, m17597a(this.f20795g, bArr6, m17597a(this.f20794f, bArr6, m17597a(this.f20793e, bArr6, m17597a(this.f20803o, bArr6, m17597a(this.f20792d, bArr6, m17597a(this.f20791c, bArr6, bArrM17756a2.length + 1))))))))));
        try {
        } catch (Throwable th) {
            C5628b.m17647a(th, "Req", "buildV4Dot219");
            bArr6[iM17597a] = 0;
        }
        if (TextUtils.isEmpty(this.f20808t)) {
            bArr6[iM17597a] = 0;
            length = iM17597a + 1;
            int iM17597a2 = m17597a(this.f20812x, bArr6, m17597a(f20770K, bArr6, m17597a(f20769I, bArr6, m17597a(this.f20811w, bArr6, m17597a(this.f20810v, bArr6, length)))));
            bArr6[iM17597a2] = Byte.parseByte(this.f20813y);
            bArr6[iM17597a2 + 1] = Byte.parseByte(this.f20798j);
            int i15 = this.f20814z;
            i = i15 & 3;
            bArr6[iM17597a2 + 2] = (byte) i15;
            length2 = iM17597a2 + 3;
            if (i != 1 || i == 2) {
                byte[] bArrM17756a3 = C5635i.m17756a(this.f20771A.size() <= 0 ? this.f20771A.get(0).f20618a : 0, (byte[]) null);
                System.arraycopy(bArrM17756a3, 0, bArr6, length2, bArrM17756a3.length);
                int length17 = length2 + bArrM17756a3.length;
                if (i != 1) {
                    byte[] bArrM17756a4 = C5635i.m17756a(this.f20771A.size() > 0 ? this.f20771A.get(0).f20619b : 0, (byte[]) null);
                    System.arraycopy(bArrM17756a4, 0, bArr6, length17, bArrM17756a4.length);
                    int length18 = length17 + bArrM17756a4.length;
                    byte[] bArrM17756a5 = C5635i.m17756a(this.f20771A.size() > 0 ? this.f20771A.get(0).f20620c : 0, (byte[]) null);
                    System.arraycopy(bArrM17756a5, 0, bArr6, length18, bArrM17756a5.length);
                    length3 = length18 + bArrM17756a5.length;
                    byte[] bArrM17768b = C5635i.m17768b(this.f20771A.size() > 0 ? this.f20771A.get(0).f20621d : 0, (byte[]) null);
                    System.arraycopy(bArrM17768b, 0, bArr6, length3, bArrM17768b.length);
                    length4 = bArrM17768b.length;
                } else {
                    if (i == 2) {
                        byte[] bArrM17756a6 = C5635i.m17756a(this.f20771A.size() > 0 ? this.f20771A.get(0).f20625h : 0, (byte[]) null);
                        System.arraycopy(bArrM17756a6, 0, bArr6, length17, bArrM17756a6.length);
                        int length19 = length17 + bArrM17756a6.length;
                        byte[] bArrM17756a7 = C5635i.m17756a(this.f20771A.size() > 0 ? this.f20771A.get(0).f20626i : 0, (byte[]) null);
                        System.arraycopy(bArrM17756a7, 0, bArr6, length19, bArrM17756a7.length);
                        int length20 = length19 + bArrM17756a7.length;
                        byte[] bArrM17756a8 = C5635i.m17756a(this.f20771A.size() > 0 ? this.f20771A.get(0).f20627j : 0, (byte[]) null);
                        System.arraycopy(bArrM17756a8, 0, bArr6, length20, bArrM17756a8.length);
                        int length21 = length20 + bArrM17756a8.length;
                        byte[] bArrM17768b2 = C5635i.m17768b(this.f20771A.size() > 0 ? this.f20771A.get(0).f20624g : 0, (byte[]) null);
                        System.arraycopy(bArrM17768b2, 0, bArr6, length21, bArrM17768b2.length);
                        length3 = length21 + bArrM17768b2.length;
                        byte[] bArrM17768b3 = C5635i.m17768b(this.f20771A.size() > 0 ? this.f20771A.get(0).f20623f : 0, (byte[]) null);
                        System.arraycopy(bArrM17768b3, 0, bArr6, length3, bArrM17768b3.length);
                        length4 = bArrM17768b3.length;
                    }
                    i2 = this.f20771A.size() > 0 ? this.f20771A.get(0).f20628k : 0;
                    if (i2 > 127 || i2 < -128) {
                        i2 = 0;
                    }
                    bArr6[length17] = (byte) i2;
                    int i16 = length17 + 1;
                    jM17762b = this.f20771A.size() <= 0 ? (C5635i.m17762b() - this.f20771A.get(0).f20637t) / 1000 : 0L;
                    if (jM17762b > 65535) {
                        jM17762b = 65535;
                    }
                    byte[] bArrM17756a9 = C5635i.m17756a((int) (jM17762b >= 0 ? 0L : jM17762b), bArr3);
                    System.arraycopy(bArrM17756a9, 0, bArr6, i16, bArrM17756a9.length);
                    int i17 = length17 + 3;
                    if (i != 1) {
                        if (this.f20771A.size() == 0) {
                            bArr6[i17] = 0;
                            length2 = length17 + 4;
                        } else {
                            int size = this.f20771A.size();
                            bArr6[i17] = (byte) size;
                            length2 = length17 + 4;
                            int i18 = 0;
                            while (i18 < size) {
                                byte[] bArrM17756a10 = C5635i.m17756a(this.f20771A.size() > 0 ? this.f20771A.get(i18).f20620c : 0, bArr7);
                                System.arraycopy(bArrM17756a10, 0, bArr6, length2, bArrM17756a10.length);
                                int length22 = length2 + bArrM17756a10.length;
                                byte[] bArrM17768b4 = C5635i.m17768b(this.f20771A.size() > 0 ? this.f20771A.get(i18).f20621d : 0, bArr7);
                                System.arraycopy(bArrM17768b4, 0, bArr6, length22, bArrM17768b4.length);
                                int length23 = length22 + bArrM17768b4.length;
                                int i19 = this.f20771A.size() > 0 ? this.f20771A.get(i18).f20628k : 0;
                                if (i19 > 127 || i19 < -128) {
                                    i19 = 0;
                                }
                                bArr6[length23] = (byte) i19;
                                length2 = length23 + 1;
                                if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.2d) {
                                    if (this.f20771A.size() > 0) {
                                        i3 = size;
                                        jM17762b2 = (C5635i.m17762b() - this.f20771A.get(0).f20637t) / 1000;
                                    } else {
                                        i3 = size;
                                        jM17762b2 = 0;
                                    }
                                    if (jM17762b2 > 65535) {
                                        jM17762b2 = 65535;
                                    }
                                    byte[] bArrM17756a11 = C5635i.m17756a((int) (jM17762b2 < 0 ? 0L : jM17762b2), bArr3);
                                    System.arraycopy(bArrM17756a11, 0, bArr6, length2, bArrM17756a11.length);
                                    length2 += bArrM17756a11.length;
                                } else {
                                    i3 = size;
                                }
                                i18++;
                                size = i3;
                                bArr7 = null;
                            }
                        }
                    } else if (i == 2) {
                        bArr6[i17] = 0;
                        length2 = length17 + 4;
                    } else {
                        length2 = i17;
                    }
                }
                length17 = length3 + length4;
                if (this.f20771A.size() > 0) {
                }
                if (i2 > 127) {
                    i2 = 0;
                    bArr6[length17] = (byte) i2;
                    int i162 = length17 + 1;
                    if (this.f20771A.size() <= 0) {
                    }
                    if (jM17762b > 65535) {
                    }
                    byte[] bArrM17756a92 = C5635i.m17756a((int) (jM17762b >= 0 ? 0L : jM17762b), bArr3);
                    System.arraycopy(bArrM17756a92, 0, bArr6, i162, bArrM17756a92.length);
                    int i172 = length17 + 3;
                    if (i != 1) {
                    }
                }
            }
            str = this.f20773C;
            if (str == null && (this.f20814z & 8) == 8) {
                try {
                    byte[] bytes2 = str.getBytes("GBK");
                    int iMin2 = Math.min(bytes2.length, 60);
                    bArr6[length2] = (byte) iMin2;
                    length2++;
                    System.arraycopy(bytes2, 0, bArr6, length2, iMin2);
                    i4 = length2 + iMin2;
                } catch (Exception unused) {
                    bArr6[length2] = 0;
                    i4 = length2 + 1;
                }
            } else {
                bArr6[length2] = 0;
                i4 = length2 + 1;
            }
            ArrayList<C5611d> arrayList = this.f20772B;
            int size2 = arrayList.size();
            if ((this.f20814z & 4) == 4 || size2 <= 0) {
                b = 1;
                str2 = "Req";
                bArr6[i4] = 0;
                length5 = i4 + 1;
            } else {
                arrayList.get(0);
                bArr6[i4] = (byte) size2;
                length5 = i4 + 1;
                int i20 = 0;
                while (i20 < size2) {
                    C5611d c5611d = arrayList.get(i20);
                    int i21 = c5611d.f20629l;
                    if (i21 == i13 || i21 == i12 || i21 == 4) {
                        byte b2 = (byte) i21;
                        if (c5611d.f20631n) {
                            b2 = (byte) (b2 | 8);
                        }
                        bArr6[length5] = b2;
                        int i22 = length5 + (i13 == true ? 1 : 0);
                        byte[] bArrM17756a12 = C5635i.m17756a(c5611d.f20618a, bArr3);
                        System.arraycopy(bArrM17756a12, 0, bArr6, i22, bArrM17756a12.length);
                        int length24 = i22 + bArrM17756a12.length;
                        byte[] bArrM17756a13 = C5635i.m17756a(c5611d.f20619b, bArr3);
                        System.arraycopy(bArrM17756a13, 0, bArr6, length24, bArrM17756a13.length);
                        int length25 = length24 + bArrM17756a13.length;
                        byte[] bArrM17756a14 = C5635i.m17756a(c5611d.f20620c, bArr3);
                        System.arraycopy(bArrM17756a14, 0, bArr6, length25, bArrM17756a14.length);
                        length12 = length25 + bArrM17756a14.length;
                        byte[] bArrM17768b5 = C5635i.m17768b(c5611d.f20621d, bArr4);
                        System.arraycopy(bArrM17768b5, 0, bArr6, length12, bArrM17768b5.length);
                        length13 = bArrM17768b5.length;
                    } else if (i21 == i14) {
                        byte b3 = (byte) i21;
                        if (c5611d.f20631n) {
                            b3 = (byte) (b3 | 8);
                        }
                        bArr6[length5] = b3;
                        int i23 = length5 + (i13 == true ? 1 : 0);
                        byte[] bArrM17756a15 = C5635i.m17756a(c5611d.f20618a, bArr3);
                        System.arraycopy(bArrM17756a15, 0, bArr6, i23, bArrM17756a15.length);
                        int length26 = i23 + bArrM17756a15.length;
                        byte[] bArrM17756a16 = C5635i.m17756a(c5611d.f20625h, bArr3);
                        System.arraycopy(bArrM17756a16, 0, bArr6, length26, bArrM17756a16.length);
                        int length27 = length26 + bArrM17756a16.length;
                        byte[] bArrM17756a17 = C5635i.m17756a(c5611d.f20626i, bArr3);
                        System.arraycopy(bArrM17756a17, 0, bArr6, length27, bArrM17756a17.length);
                        int length28 = length27 + bArrM17756a17.length;
                        byte[] bArrM17756a18 = C5635i.m17756a(c5611d.f20627j, bArr3);
                        System.arraycopy(bArrM17756a18, 0, bArr6, length28, bArrM17756a18.length);
                        int length29 = length28 + bArrM17756a18.length;
                        byte[] bArrM17768b6 = C5635i.m17768b(c5611d.f20624g, bArr4);
                        System.arraycopy(bArrM17768b6, 0, bArr6, length29, bArrM17768b6.length);
                        length12 = length29 + bArrM17768b6.length;
                        byte[] bArrM17768b7 = C5635i.m17768b(c5611d.f20623f, bArr4);
                        System.arraycopy(bArrM17768b7, 0, bArr6, length12, bArrM17768b7.length);
                        length13 = bArrM17768b7.length;
                    } else {
                        if (i21 == 5) {
                            byte b4 = (byte) i21;
                            if (c5611d.f20631n) {
                                b4 = (byte) (b4 | 8);
                            }
                            bArr6[length5] = b4;
                            int i24 = length5 + (i13 == true ? 1 : 0);
                            byte[] bArrM17756a19 = C5635i.m17756a(c5611d.f20618a, bArr3);
                            System.arraycopy(bArrM17756a19, 0, bArr6, i24, bArrM17756a19.length);
                            int length30 = i24 + bArrM17756a19.length;
                            byte[] bArrM17756a20 = C5635i.m17756a(c5611d.f20619b, bArr3);
                            System.arraycopy(bArrM17756a20, 0, bArr6, length30, bArrM17756a20.length);
                            int length31 = length30 + bArrM17756a20.length;
                            byte[] bArrM17756a21 = C5635i.m17756a(c5611d.f20620c, bArr3);
                            System.arraycopy(bArrM17756a21, 0, bArr6, length31, bArrM17756a21.length);
                            int length32 = length31 + bArrM17756a21.length;
                            System.arraycopy(C5635i.m17757a(c5611d.f20622e), 0, bArr6, length32, 8);
                            length5 = length32 + 8;
                        }
                        i10 = c5611d.f20628k;
                        if (i10 <= 127 || i10 < -128) {
                            i10 = 99;
                        }
                        bArr6[length5] = (byte) i10;
                        int i25 = length5 + (i13 == true ? 1 : 0);
                        String str4 = str3;
                        byte[] bArrM17756a22 = C5635i.m17756a((short) ((C5635i.m17762b() - c5611d.f20637t) / 1000), bArr3);
                        System.arraycopy(bArrM17756a22, 0, bArr6, i25, bArrM17756a22.length);
                        length5 = i25 + bArrM17756a22.length;
                        i11 = c5611d.f20629l;
                        if (i11 != 3 || i11 == 4 || i11 == 5) {
                            if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.0d) {
                                int i26 = c5611d.f20632o;
                                if (i26 > 32767) {
                                    i26 = 32767;
                                }
                                byte[] bArrM17756a23 = C5635i.m17756a(i26 >= 0 ? i26 : 32767, bArr3);
                                System.arraycopy(bArrM17756a23, 0, bArr6, length5, bArrM17756a23.length);
                                length5 += bArrM17756a23.length;
                                if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.3d) {
                                    byte[] bArrM17768b8 = C5635i.m17768b(c5611d.f20633p, bArr4);
                                    System.arraycopy(bArrM17768b8, 0, bArr6, length5, bArrM17768b8.length);
                                    length14 = length5 + bArrM17768b8.length;
                                    byte[] bArrM17768b9 = C5635i.m17768b(c5611d.f20634q, bArr4);
                                    System.arraycopy(bArrM17768b9, 0, bArr6, length14, bArrM17768b9.length);
                                    length15 = bArrM17768b9.length;
                                    length5 = length14 + length15;
                                }
                            }
                        } else if (i11 == 1 && Double.valueOf(C5628b.f20856a).doubleValue() >= 5.3d) {
                            int i27 = c5611d.f20632o;
                            if (i27 > 32767) {
                                i27 = 32767;
                            }
                            byte[] bArrM17756a24 = C5635i.m17756a(i27 >= 0 ? i27 : 32767, bArr3);
                            System.arraycopy(bArrM17756a24, 0, bArr6, length5, bArrM17756a24.length);
                            int length33 = length5 + bArrM17756a24.length;
                            byte[] bArrM17768b10 = C5635i.m17768b(c5611d.f20633p, bArr4);
                            System.arraycopy(bArrM17768b10, 0, bArr6, length33, bArrM17768b10.length);
                            length14 = length33 + bArrM17768b10.length;
                            byte[] bArrM17768b11 = C5635i.m17768b(c5611d.f20634q, bArr4);
                            System.arraycopy(bArrM17768b11, 0, bArr6, length14, bArrM17768b11.length);
                            length15 = bArrM17768b11.length;
                            length5 = length14 + length15;
                        }
                        i20++;
                        i13 = 1;
                        str3 = str4;
                        i12 = 3;
                        i14 = 2;
                    }
                    length5 = length12 + length13;
                    i10 = c5611d.f20628k;
                    if (i10 <= 127) {
                        i10 = 99;
                    }
                    bArr6[length5] = (byte) i10;
                    int i252 = length5 + (i13 == true ? 1 : 0);
                    String str42 = str3;
                    byte[] bArrM17756a222 = C5635i.m17756a((short) ((C5635i.m17762b() - c5611d.f20637t) / 1000), bArr3);
                    System.arraycopy(bArrM17756a222, 0, bArr6, i252, bArrM17756a222.length);
                    length5 = i252 + bArrM17756a222.length;
                    i11 = c5611d.f20629l;
                    if (i11 != 3) {
                        if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.0d) {
                        }
                    }
                    i20++;
                    i13 = 1;
                    str3 = str42;
                    i12 = 3;
                    i14 = 2;
                }
                b = i13 == true ? 1 : 0;
                str2 = str3;
                r5 = i13;
            }
            if (!TextUtils.isEmpty(this.f20774D) || this.f20774D.length() == 0) {
                bArr6[length5] = 0;
                length6 = length5 + 1;
            } else {
                bArr6[length5] = b;
                length6 = length5 + 1;
                try {
                    String[] strArrSplit = this.f20774D.split(SymbolExpUtil.SYMBOL_COMMA);
                    byte[] bArrM17600a = m17600a(strArrSplit[0]);
                    System.arraycopy(bArrM17600a, 0, bArr6, length6, bArrM17600a.length);
                    length6 += bArrM17600a.length;
                    try {
                        try {
                            byte[] bytes3 = strArrSplit[2].getBytes("GBK");
                            int length34 = bytes3.length;
                            if (length34 > 127) {
                                length34 = ScanResult.TX_POWER_NOT_PRESENT;
                            }
                            bArr6[length6] = (byte) length34;
                            r5 = 1;
                            length6++;
                            System.arraycopy(bytes3, 0, bArr6, length6, length34);
                            i9 = length6 + length34;
                            r5 = str2;
                            c = 1;
                        } catch (Throwable th2) {
                            String str5 = str2;
                            C5628b.m17647a(th2, str5, "buildV4Dot214");
                            bArr6[length6] = 0;
                            c = 1;
                            i9 = length6 + 1;
                            r5 = str5;
                        }
                        int i28 = Integer.parseInt(strArrSplit[c]);
                        if (i28 > 127 || i28 < -128) {
                            i28 = 0;
                        }
                        bArr6[i9] = Byte.parseByte(String.valueOf(i28));
                        length6 = i9 + 1;
                        if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.2d) {
                            byte[] bArrM17756a25 = C5635i.m17756a(this.f20783O, bArr3);
                            System.arraycopy(bArrM17756a25, 0, bArr6, length6, bArrM17756a25.length);
                            length6 += bArrM17756a25.length;
                        }
                        b = 1;
                    } catch (Throwable th3) {
                        th = th3;
                        C5628b.m17647a(th, r5, "buildV4Dot216");
                        byte[] bArrM17600a2 = m17600a(C3775c.f5562a);
                        System.arraycopy(bArrM17600a2, 0, bArr6, length6, bArrM17600a2.length);
                        int length35 = length6 + bArrM17600a2.length;
                        bArr6[length35] = 0;
                        b = 1;
                        bArr6[length35 + 1] = Byte.parseByte("0");
                        length6 = length35 + 2;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    r5 = str2;
                }
            }
            ArrayList<C4089kp> arrayList2 = this.f20775E;
            iMin = Math.min(arrayList2.size(), 25);
            if (iMin != 0) {
                bArr6[length6] = 0;
                length7 = length6 + b;
                bArr = bArr3;
            } else {
                bArr6[length6] = (byte) iMin;
                int length36 = length6 + b;
                boolean z = C5635i.m17771c() >= 17;
                long jM17762b3 = z ? C5635i.m17762b() / 1000 : 0L;
                int i29 = 0;
                while (i29 < iMin) {
                    C4089kp c4089kp = arrayList2.get(i29);
                    byte[] bArrM17600a3 = m17600a(C4089kp.m5376a(c4089kp.f7627a));
                    System.arraycopy(bArrM17600a3, 0, bArr6, length36, bArrM17600a3.length);
                    int length37 = length36 + bArrM17600a3.length;
                    try {
                        byte[] bytes4 = c4089kp.f7628b.getBytes("GBK");
                        bArr6[length37] = (byte) bytes4.length;
                        length37++;
                        System.arraycopy(bytes4, 0, bArr6, length37, bytes4.length);
                        length8 = length37 + bytes4.length;
                        i5 = 1;
                    } catch (Exception unused2) {
                        bArr6[length37] = 0;
                        i5 = 1;
                        length8 = length37 + 1;
                    }
                    int i30 = c4089kp.f7629c;
                    if (i30 > 127 || i30 < -128) {
                        i30 = 0;
                    }
                    bArr6[length8] = Byte.parseByte(String.valueOf(i30));
                    int i31 = length8 + i5;
                    byte[] bArr8 = bArr3;
                    if (!z || (i6 = (int) (jM17762b3 - (c4089kp.f7632f / 1000))) < 0) {
                        i6 = 0;
                    }
                    if (i6 > 65535) {
                        i6 = 65535;
                    }
                    byte[] bArrM17756a26 = C5635i.m17756a(i6, bArr8);
                    System.arraycopy(bArrM17756a26, 0, bArr6, i31, bArrM17756a26.length);
                    int length38 = i31 + bArrM17756a26.length;
                    byte[] bArrM17756a27 = C5635i.m17756a(c4089kp.f7630d, bArr8);
                    System.arraycopy(bArrM17756a27, 0, bArr6, length38, bArrM17756a27.length);
                    length36 = length38 + bArrM17756a27.length;
                    i29++;
                    bArr3 = bArr8;
                }
                bArr = bArr3;
                byte[] bArrM17756a28 = C5635i.m17756a(Integer.parseInt(this.f20776F), bArr);
                System.arraycopy(bArrM17756a28, 0, bArr6, length36, bArrM17756a28.length);
                length7 = length36 + bArrM17756a28.length;
            }
            bArr6[length7] = 0;
            int i32 = length7 + 1;
            try {
                bytes = this.f20777G.getBytes("GBK");
                if (bytes.length > 127) {
                    bytes = null;
                }
            } catch (Throwable unused3) {
                bArr6[i32] = 0;
                length9 = i32 + 1;
            }
            if (bytes != null) {
                bArr6[i32] = 0;
                length9 = length7 + 2;
                i7 = 2;
                bArrM17756a = new byte[i7];
                // fill-array-data instruction
                bArrM17756a[0] = 0;
                bArrM17756a[1] = 0;
                try {
                    zIsEmpty = TextUtils.isEmpty(this.f20779J);
                    if (!zIsEmpty) {
                        bArrM17756a = C5635i.m17756a(this.f20779J.length(), bArr);
                    }
                } catch (Throwable unused4) {
                    i8 = 2;
                }
                try {
                    System.arraycopy(bArrM17756a, 0, bArr6, length9, 2);
                    length10 = length9 + 2;
                    if (!zIsEmpty) {
                        try {
                            byte[] bytes5 = this.f20779J.getBytes("GBK");
                            System.arraycopy(bytes5, 0, bArr6, length10, bytes5.length);
                            length10 += bytes5.length;
                        } catch (Throwable unused5) {
                        }
                    }
                    i8 = 2;
                } catch (Throwable unused6) {
                    i8 = 2;
                    length10 = length9 + i8;
                }
                try {
                    System.arraycopy(C5635i.m17756a(0, bArr), 0, bArr6, length10, i8);
                } catch (Throwable unused7) {
                }
                int i33 = length10 + i8;
                byte[] bArr9 = new byte[i8];
                // fill-array-data instruction
                bArr9[0] = 0;
                bArr9[1] = 0;
                try {
                    System.arraycopy(bArr9, 0, bArr6, i33, i8);
                } catch (Throwable unused8) {
                }
                int i34 = i33 + i8;
                byte[] bArr10 = this.f20778H;
                length11 = bArr10 == null ? bArr10.length : 0;
                byte[] bArrM17756a29 = C5635i.m17756a(length11, (byte[]) null);
                System.arraycopy(bArrM17756a29, 0, bArr6, i34, bArrM17756a29.length);
                int length39 = i34 + bArrM17756a29.length;
                if (length11 > 0) {
                    byte[] bArr11 = this.f20778H;
                    System.arraycopy(bArr11, 0, bArr6, length39, bArr11.length);
                    length39 += this.f20778H.length;
                }
                if (Double.valueOf(C5628b.f20856a).doubleValue() < 5.0d) {
                    List<C5611d> list = this.f20788T;
                    int size3 = list != null ? list.size() : 0;
                    bArr6[length39] = (byte) size3;
                    int i35 = length39 + 1;
                    byte[] bArr12 = new byte[i35];
                    System.arraycopy(bArr6, 0, bArr12, 0, i35);
                    if (size3 > 0) {
                        try {
                            int length40 = i35;
                            for (C5611d c5611d2 : this.f20788T) {
                                int i36 = c5611d2.f20629l;
                                if (i36 == 1 || i36 == 3 || i36 == 4) {
                                    byte[] bArr13 = bArr;
                                    byte b5 = (byte) i36;
                                    if (c5611d2.f20631n) {
                                        b5 = (byte) (b5 | 8);
                                    }
                                    bArr6[length40] = b5;
                                    int i37 = length40 + 1;
                                    bArr2 = bArr13;
                                    try {
                                        byte[] bArrM17756a30 = C5635i.m17756a(c5611d2.f20620c, bArr2);
                                        System.arraycopy(bArrM17756a30, 0, bArr6, i37, bArrM17756a30.length);
                                        int length41 = i37 + bArrM17756a30.length;
                                        byte[] bArrM17768b12 = C5635i.m17768b(c5611d2.f20621d, bArr4);
                                        System.arraycopy(bArrM17768b12, 0, bArr6, length41, bArrM17768b12.length);
                                        length40 = length41 + bArrM17768b12.length;
                                    } catch (Throwable unused9) {
                                        System.arraycopy(bArr12, 0, bArr6, 0, i35);
                                        bArr6[length39] = 0;
                                        length39 = m17597a(this.f20781M, bArr6, i35);
                                        if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.2d) {
                                        }
                                        if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.3d) {
                                        }
                                        byte[] bArr14 = new byte[length39];
                                        System.arraycopy(bArr6, 0, bArr14, 0, length39);
                                        CRC32 crc32 = new CRC32();
                                        crc32.update(bArr14);
                                        byte[] bArrM17757a = C5635i.m17757a(crc32.getValue());
                                        byte[] bArr15 = new byte[length39 + 8];
                                        System.arraycopy(bArr14, 0, bArr15, 0, length39);
                                        System.arraycopy(bArrM17757a, 0, bArr15, length39, 8);
                                        return bArr15;
                                    }
                                } else if (i36 == 2) {
                                    byte b6 = (byte) i36;
                                    if (c5611d2.f20631n) {
                                        b6 = (byte) (b6 | 8);
                                    }
                                    bArr6[length40] = b6;
                                    int i38 = length40 + 1;
                                    byte[] bArrM17756a31 = C5635i.m17756a(c5611d2.f20625h, bArr);
                                    System.arraycopy(bArrM17756a31, 0, bArr6, i38, bArrM17756a31.length);
                                    int length42 = i38 + bArrM17756a31.length;
                                    byte[] bArrM17756a32 = C5635i.m17756a(c5611d2.f20626i, bArr);
                                    System.arraycopy(bArrM17756a32, 0, bArr6, length42, bArrM17756a32.length);
                                    int length43 = length42 + bArrM17756a32.length;
                                    byte[] bArrM17756a33 = C5635i.m17756a(c5611d2.f20627j, bArr);
                                    System.arraycopy(bArrM17756a33, 0, bArr6, length43, bArrM17756a33.length);
                                    length40 = length43 + bArrM17756a33.length;
                                    bArr2 = bArr;
                                } else if (i36 == 5) {
                                    byte b7 = (byte) i36;
                                    if (c5611d2.f20631n) {
                                        b7 = (byte) (b7 | 8);
                                    }
                                    bArr6[length40] = b7;
                                    int i39 = length40 + 1;
                                    byte[] bArrM17756a34 = C5635i.m17756a(c5611d2.f20620c, bArr);
                                    System.arraycopy(bArrM17756a34, 0, bArr6, i39, bArrM17756a34.length);
                                    int length44 = i39 + bArrM17756a34.length;
                                    byte[] bArr16 = bArr;
                                    try {
                                        System.arraycopy(C5635i.m17757a(c5611d2.f20622e), 0, bArr6, length44, 8);
                                        length40 = length44 + 8;
                                        bArr2 = bArr16;
                                    } catch (Throwable unused10) {
                                        bArr2 = bArr16;
                                        System.arraycopy(bArr12, 0, bArr6, 0, i35);
                                        bArr6[length39] = 0;
                                        length39 = m17597a(this.f20781M, bArr6, i35);
                                        if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.2d) {
                                        }
                                        if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.3d) {
                                        }
                                        byte[] bArr142 = new byte[length39];
                                        System.arraycopy(bArr6, 0, bArr142, 0, length39);
                                        CRC32 crc322 = new CRC32();
                                        crc322.update(bArr142);
                                        byte[] bArrM17757a2 = C5635i.m17757a(crc322.getValue());
                                        byte[] bArr152 = new byte[length39 + 8];
                                        System.arraycopy(bArr142, 0, bArr152, 0, length39);
                                        System.arraycopy(bArrM17757a2, 0, bArr152, length39, 8);
                                        return bArr152;
                                    }
                                } else {
                                    bArr2 = bArr;
                                }
                                byte[] bArrM17756a35 = C5635i.m17756a((short) ((C5635i.m17762b() - c5611d2.f20637t) / 1000), bArr2);
                                System.arraycopy(bArrM17756a35, 0, bArr6, length40, bArrM17756a35.length);
                                length40 += bArrM17756a35.length;
                                bArr = bArr2;
                            }
                            bArr2 = bArr;
                            i35 = length40;
                        } catch (Throwable unused11) {
                            bArr2 = bArr;
                        }
                    } else {
                        bArr2 = bArr;
                    }
                    length39 = m17597a(this.f20781M, bArr6, i35);
                } else {
                    bArr2 = bArr;
                }
                if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.2d) {
                    List<C5613f> list2 = this.f20787S;
                    int size4 = list2 == null ? 0 : list2.size();
                    bArr6[length39] = (byte) size4;
                    length39++;
                    if (size4 > 0) {
                        for (C5613f c5613f : this.f20787S) {
                            int iCurrentTimeMillis = ((int) (System.currentTimeMillis() - c5613f.f20664d)) / 1000;
                            if (iCurrentTimeMillis > 65535) {
                                iCurrentTimeMillis = 65535;
                            }
                            System.arraycopy(C5635i.m17756a(iCurrentTimeMillis, bArr2), 0, bArr6, length39, 2);
                            System.arraycopy(C5635i.m17768b((int) Math.round(c5613f.f20663c * 1.0E7d), bArr4), 0, bArr6, length39 + 2, 4);
                            System.arraycopy(C5635i.m17768b((int) Math.round(c5613f.f20662b * 1.0E7d), bArr4), 0, bArr6, length39 + 6, 4);
                            int i40 = length39 + 10;
                            float f = c5613f.f20665e;
                            if (f > 65535.0f) {
                                f = 65535.0f;
                            }
                            System.arraycopy(C5635i.m17756a((int) f, bArr2), 0, bArr6, i40, 2);
                            System.arraycopy(C5635i.m17756a((short) ((c5613f.f20668h | (c5613f.f20661a << 13) | (c5613f.f20667g << 6)) & 65535), bArr2), 0, bArr6, length39 + 12, 2);
                            length39 += 14;
                        }
                    }
                }
                if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.3d) {
                    length39 = m17597a(this.f20782N, bArr6, length39);
                }
                byte[] bArr1422 = new byte[length39];
                System.arraycopy(bArr6, 0, bArr1422, 0, length39);
                CRC32 crc3222 = new CRC32();
                crc3222.update(bArr1422);
                byte[] bArrM17757a22 = C5635i.m17757a(crc3222.getValue());
                byte[] bArr1522 = new byte[length39 + 8];
                System.arraycopy(bArr1422, 0, bArr1522, 0, length39);
                System.arraycopy(bArrM17757a22, 0, bArr1522, length39, 8);
                return bArr1522;
            }
            bArr6[i32] = (byte) bytes.length;
            int i41 = length7 + 2;
            System.arraycopy(bytes, 0, bArr6, i41, bytes.length);
            length9 = bytes.length + i41;
            i7 = 2;
            bArrM17756a = new byte[i7];
            // fill-array-data instruction
            bArrM17756a[0] = 0;
            bArrM17756a[1] = 0;
            zIsEmpty = TextUtils.isEmpty(this.f20779J);
            if (!zIsEmpty) {
            }
            System.arraycopy(bArrM17756a, 0, bArr6, length9, 2);
            length10 = length9 + 2;
            if (!zIsEmpty) {
            }
            i8 = 2;
            System.arraycopy(C5635i.m17756a(0, bArr), 0, bArr6, length10, i8);
            int i332 = length10 + i8;
            byte[] bArr92 = new byte[i8];
            // fill-array-data instruction
            bArr92[0] = 0;
            bArr92[1] = 0;
            System.arraycopy(bArr92, 0, bArr6, i332, i8);
            int i342 = i332 + i8;
            byte[] bArr102 = this.f20778H;
            if (bArr102 == null) {
            }
            byte[] bArrM17756a292 = C5635i.m17756a(length11, (byte[]) null);
            System.arraycopy(bArrM17756a292, 0, bArr6, i342, bArrM17756a292.length);
            int length392 = i342 + bArrM17756a292.length;
            if (length11 > 0) {
            }
            if (Double.valueOf(C5628b.f20856a).doubleValue() < 5.0d) {
            }
            if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.2d) {
            }
            if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.3d) {
            }
            byte[] bArr14222 = new byte[length392];
            System.arraycopy(bArr6, 0, bArr14222, 0, length392);
            CRC32 crc32222 = new CRC32();
            crc32222.update(bArr14222);
            byte[] bArrM17757a222 = C5635i.m17757a(crc32222.getValue());
            byte[] bArr15222 = new byte[length392 + 8];
            System.arraycopy(bArr14222, 0, bArr15222, 0, length392);
            System.arraycopy(bArrM17757a222, 0, bArr15222, length392, 8);
            return bArr15222;
        }
        byte[] bArrM17600a4 = m17600a(this.f20808t);
        bArr6[iM17597a] = (byte) bArrM17600a4.length;
        int i42 = iM17597a + 1;
        System.arraycopy(bArrM17600a4, 0, bArr6, i42, bArrM17600a4.length);
        length = i42 + bArrM17600a4.length;
        int iM17597a22 = m17597a(this.f20812x, bArr6, m17597a(f20770K, bArr6, m17597a(f20769I, bArr6, m17597a(this.f20811w, bArr6, m17597a(this.f20810v, bArr6, length)))));
        bArr6[iM17597a22] = Byte.parseByte(this.f20813y);
        bArr6[iM17597a22 + 1] = Byte.parseByte(this.f20798j);
        int i152 = this.f20814z;
        i = i152 & 3;
        bArr6[iM17597a22 + 2] = (byte) i152;
        length2 = iM17597a22 + 3;
        if (i != 1) {
            byte[] bArrM17756a36 = C5635i.m17756a(this.f20771A.size() <= 0 ? this.f20771A.get(0).f20618a : 0, (byte[]) null);
            System.arraycopy(bArrM17756a36, 0, bArr6, length2, bArrM17756a36.length);
            int length172 = length2 + bArrM17756a36.length;
            if (i != 1) {
            }
            length172 = length3 + length4;
            if (this.f20771A.size() > 0) {
            }
            if (i2 > 127) {
            }
        }
        str = this.f20773C;
        if (str == null) {
            bArr6[length2] = 0;
            i4 = length2 + 1;
        }
        ArrayList<C5611d> arrayList3 = this.f20772B;
        int size22 = arrayList3.size();
        if ((this.f20814z & 4) == 4) {
            b = 1;
            str2 = "Req";
            bArr6[i4] = 0;
            length5 = i4 + 1;
        }
        if (!TextUtils.isEmpty(this.f20774D)) {
            bArr6[length5] = 0;
            length6 = length5 + 1;
        }
        ArrayList<C4089kp> arrayList22 = this.f20775E;
        iMin = Math.min(arrayList22.size(), 25);
        if (iMin != 0) {
        }
        bArr6[length7] = 0;
        int i322 = length7 + 1;
        bytes = this.f20777G.getBytes("GBK");
        if (bytes.length > 127) {
        }
        if (bytes != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0017 A[Catch: all -> 0x0010, LOOP:0: B:10:0x0015->B:11:0x0017, LOOP_END, TryCatch #0 {all -> 0x0010, blocks: (B:4:0x000c, B:13:0x001f, B:15:0x0022, B:17:0x002b, B:18:0x0033, B:9:0x0012, B:11:0x0017), top: B:22:0x000c }] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private byte[] m17600a(String str) {
        int i;
        String[] strArrSplit = str.split(SymbolExpUtil.SYMBOL_COLON);
        byte[] bArr = new byte[6];
        if (strArrSplit != null) {
            try {
                if (strArrSplit.length != 6) {
                    strArrSplit = new String[6];
                    for (i = 0; i < 6; i++) {
                        strArrSplit[i] = "0";
                    }
                }
            } catch (Throwable th) {
                C5628b.m17647a(th, "Req", "getMacBa ".concat(str));
                return m17600a(C3775c.f5562a);
            }
        } else {
            strArrSplit = new String[6];
            while (i < 6) {
            }
        }
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            if (strArrSplit[i2].length() > 2) {
                strArrSplit[i2] = strArrSplit[i2].substring(0, 2);
            }
            bArr[i2] = (byte) Integer.parseInt(strArrSplit[i2], 16);
        }
        return bArr;
    }

    /* JADX INFO: renamed from: b */
    private void m17601b() {
        String[] strArr = {this.f20789a, this.f20791c, this.f20792d, this.f20793e, this.f20794f, this.f20795g, this.f20796h, this.f20797i, this.f20800l, this.f20801m, this.f20802n, this.f20803o, this.f20804p, this.f20805q, this.f20806r, this.f20807s, this.f20808t, this.f20809u, this.f20810v, this.f20811w, this.f20812x, this.f20774D, this.f20776F, this.f20777G, f20769I, this.f20781M, this.f20782N};
        for (int i = 0; i < 27; i++) {
            if (TextUtils.isEmpty(strArr[i])) {
                strArr[i] = "";
            }
        }
        if (TextUtils.isEmpty(this.f20798j)) {
            this.f20798j = "0";
        } else if (!"0".equals(this.f20798j) && !"2".equals(this.f20798j)) {
            this.f20798j = "0";
        }
        if (TextUtils.isEmpty(this.f20799k)) {
            this.f20799k = "0";
        } else if (!"0".equals(this.f20799k) && !"1".equals(this.f20799k)) {
            this.f20799k = "0";
        }
        if (TextUtils.isEmpty(this.f20813y)) {
            this.f20813y = "0";
        } else if (!"1".equals(this.f20813y) && !"2".equals(this.f20813y)) {
            this.f20813y = "0";
        }
        if (!C5612e.m17406a(this.f20814z)) {
            this.f20814z = 0;
        }
        if (this.f20778H == null) {
            this.f20778H = new byte[0];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m17602a(Context context, boolean z, boolean z2, C5612e c5612e, C5616i c5616i, ConnectivityManager connectivityManager, String str, C5614g c5614g) {
        String str2;
        String str3;
        StringBuilder sb;
        String str4;
        NetworkInfo activeNetworkInfo;
        String strM17745a;
        String str5;
        ArrayList<C4089kp> arrayList;
        String strM4293f = C3945fg.m4293f(context);
        int iM17776d = C5635i.m17776d();
        this.f20779J = str;
        this.f20787S = null;
        if (z2) {
            str2 = "api_serverSDK_130905";
            str3 = "S128DF1572465B890OE3F7A13167KLEI";
        } else {
            str2 = "UC_nlp_20131029";
            str3 = "BKZCHMBBSSUK7U8GLUKHBB56CCFF78U";
        }
        String str6 = str3;
        String str7 = str2;
        StringBuilder sb2 = new StringBuilder();
        int iM17430g = c5612e.m17430g();
        int iM17431h = c5612e.m17431h();
        TelephonyManager telephonyManagerM17432i = c5612e.m17432i();
        ArrayList<C5611d> arrayListM17426c = c5612e.m17426c();
        ArrayList<C5611d> arrayListM17427d = c5612e.m17427d();
        ArrayList<C4089kp> arrayListM17493e = c5616i.m17493e();
        String str8 = iM17431h == 2 ? "1" : "0";
        if (telephonyManagerM17432i == null) {
            sb = sb2;
            str4 = "1";
        } else if (!TextUtils.isEmpty(C5628b.f20862g)) {
            str4 = "1";
            sb = sb2;
            if (TextUtils.isEmpty(C5628b.f20862g)) {
                C5628b.f20862g = "888888888888888";
            }
            if (TextUtils.isEmpty(C5628b.f20863h)) {
            }
            if (TextUtils.isEmpty(C5628b.f20863h)) {
                C5628b.f20863h = "888888888888888";
            }
        } else {
            try {
                C5628b.f20862g = C3948fj.m4409g();
                str4 = "1";
            } catch (Throwable th) {
                str4 = "1";
                C5628b.m17647a(th, "Aps", "getApsReq part4");
            }
            sb = sb2;
            if (TextUtils.isEmpty(C5628b.f20862g) && Build.VERSION.SDK_INT < 29) {
                C5628b.f20862g = "888888888888888";
            }
            if (TextUtils.isEmpty(C5628b.f20863h)) {
                try {
                    C5628b.f20863h = C3948fj.m4430w(context);
                } catch (SecurityException unused) {
                } catch (Throwable th2) {
                    C5628b.m17647a(th2, "Aps", "getApsReq part2");
                }
            }
            if (TextUtils.isEmpty(C5628b.f20863h) && Build.VERSION.SDK_INT < 29) {
                C5628b.f20863h = "888888888888888";
            }
        }
        try {
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Throwable th3) {
            C5628b.m17647a(th3, "Aps", "getApsReq part");
            activeNetworkInfo = null;
        }
        boolean zM17488a = c5616i.m17488a(connectivityManager);
        if (C5635i.m17740a(activeNetworkInfo) == -1) {
            strM17745a = "";
            str5 = strM17745a;
        } else {
            strM17745a = C5635i.m17745a(context, telephonyManagerM17432i);
            str5 = zM17488a ? "2" : str4;
        }
        if ((iM17430g & 4) == 4 && !arrayListM17427d.isEmpty()) {
            this.f20772B.clear();
            this.f20772B.addAll(arrayListM17427d);
        } else {
            this.f20772B.clear();
        }
        this.f20771A.clear();
        this.f20771A.addAll(arrayListM17426c);
        StringBuilder sb3 = new StringBuilder();
        if (c5616i.m17499k()) {
            if (zM17488a) {
                WifiInfo wifiInfoM17501m = c5616i.m17501m();
                if (C5616i.m17471a(wifiInfoM17501m)) {
                    sb3.append(wifiInfoM17501m.getBSSID());
                    sb3.append(SymbolExpUtil.SYMBOL_COMMA);
                    int rssi = wifiInfoM17501m.getRssi();
                    if (rssi < -128 || rssi > 127) {
                        rssi = 0;
                    }
                    sb3.append(rssi);
                    sb3.append(SymbolExpUtil.SYMBOL_COMMA);
                    String ssid = wifiInfoM17501m.getSSID();
                    if (wifiInfoM17501m.getSSID().getBytes("UTF-8").length >= 32) {
                        ssid = "unkwn";
                    }
                    sb3.append(ssid.replace(AtomString.ATOM__star_, "."));
                }
            }
            if (arrayListM17493e != null && (arrayList = this.f20775E) != null) {
                arrayList.clear();
                this.f20775E.addAll(arrayListM17493e);
            }
        } else {
            c5616i.m17495g();
            ArrayList<C4089kp> arrayList2 = this.f20775E;
            if (arrayList2 != null) {
                arrayList2.clear();
            }
        }
        this.f20790b = (short) 0;
        if (!z) {
            this.f20790b = (short) 2;
        }
        this.f20791c = str7;
        this.f20792d = str6;
        this.f20794f = Build.MODEL;
        this.f20795g = "android" + Build.VERSION.RELEASE;
        this.f20796h = C5635i.m17764b(context);
        this.f20797i = str8;
        this.f20798j = "0";
        this.f20799k = "0";
        this.f20800l = "0";
        this.f20801m = "0";
        this.f20802n = "0";
        this.f20803o = strM4293f;
        this.f20804p = C5628b.f20862g;
        this.f20805q = C5628b.f20863h;
        this.f20807s = String.valueOf(iM17776d);
        this.f20808t = C5635i.m17788i(context);
        this.f20810v = "6.2.0";
        this.f20811w = null;
        this.f20809u = "";
        this.f20812x = strM17745a;
        this.f20813y = str5;
        this.f20814z = iM17430g;
        this.f20773C = c5612e.m17435l();
        this.f20776F = C5616i.m17474p();
        this.f20774D = sb3.toString();
        this.f20783O = (int) ((C5635i.m17762b() - c5616i.m17504q()) / 1000);
        try {
            if (TextUtils.isEmpty(f20769I)) {
                f20769I = C3948fj.m4411h(context);
            }
        } catch (Throwable unused2) {
        }
        try {
            if (TextUtils.isEmpty(f20770K)) {
                f20770K = C3948fj.m4391a(context);
            }
        } catch (Throwable unused3) {
        }
        try {
            if (TextUtils.isEmpty(this.f20781M)) {
                this.f20781M = C3948fj.m4414i(context);
            }
        } catch (Throwable unused4) {
        }
        try {
            if (TextUtils.isEmpty(this.f20782N)) {
                this.f20782N = C3948fj.m4410g(context);
            }
        } catch (Throwable unused5) {
        }
        try {
            this.f20787S = c5614g.m17463a(this.f20772B, this.f20775E);
            m17599a(this.f20771A, this.f20772B);
        } catch (Throwable th4) {
            th4.printStackTrace();
        }
        sb.delete(0, sb.length());
        sb3.delete(0, sb3.length());
    }

    /* JADX INFO: renamed from: a */
    private void m17599a(ArrayList<C5611d> arrayList, ArrayList<C5611d> arrayList2) {
        if (arrayList2 != null && arrayList2.size() > 0) {
            for (C5611d c5611d : arrayList2) {
                if (c5611d.f20635r && c5611d.f20631n) {
                    m17598a(c5611d, this.f20788T);
                    return;
                }
            }
        }
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        m17598a(arrayList.get(0), this.f20788T);
    }

    /* JADX INFO: renamed from: a */
    private static void m17598a(C5611d c5611d, List<C5611d> list) {
        if (c5611d == null || list == null) {
            return;
        }
        int size = list.size();
        if (size == 0) {
            list.add(c5611d);
            return;
        }
        int i = -1;
        long jMin = LongCompanionObject.MAX_VALUE;
        int i2 = 0;
        int i3 = -1;
        while (true) {
            if (i2 >= size) {
                i = i3;
                break;
            }
            C5611d c5611d2 = list.get(i2);
            if (c5611d.m17394c() != null && c5611d.m17394c().equals(c5611d2.m17394c())) {
                int i4 = c5611d.f20636s;
                if (i4 != c5611d2.f20636s) {
                    c5611d2.f20637t = c5611d.f20637t;
                    c5611d2.f20636s = i4;
                }
            } else {
                jMin = Math.min(jMin, c5611d2.f20637t);
                if (jMin == c5611d2.f20637t) {
                    i3 = i2;
                }
                i2++;
            }
        }
        if (i >= 0) {
            if (size < 3) {
                list.add(c5611d);
            } else {
                if (c5611d.f20637t <= jMin || i >= size) {
                    return;
                }
                list.remove(i);
                list.add(c5611d);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m17597a(String str, byte[] bArr, int i) {
        try {
        } catch (Throwable th) {
            C5628b.m17647a(th, "Req", "copyContentWithByteLen");
            bArr[i] = 0;
        }
        if (TextUtils.isEmpty(str)) {
            bArr[i] = 0;
            return i + 1;
        }
        byte[] bytes = str.getBytes("GBK");
        int length = bytes.length;
        if (length > 127) {
            length = 127;
        }
        bArr[i] = (byte) length;
        int i2 = i + 1;
        System.arraycopy(bytes, 0, bArr, i2, length);
        return i2 + length;
    }
}
