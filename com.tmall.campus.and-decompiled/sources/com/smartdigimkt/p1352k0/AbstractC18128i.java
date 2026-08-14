package com.smartdigimkt.p1352k0;

import android.util.Pair;
import com.bykv.p828vk.component.ttvideo.player.C11367C;
import com.mxchip.nordicscanner.ScanResult;
import com.smartdigimkt.p1315e0.C17775s;
import com.smartdigimkt.p1315e0.C17781y;
import com.smartdigimkt.p1328g0.AbstractC17901a;
import com.smartdigimkt.p1340i0.C18035d;
import com.smartdigimkt.p1420v0.AbstractC19081a;
import com.smartdigimkt.p1420v0.AbstractC19083c;
import com.smartdigimkt.p1420v0.AbstractC19088h;
import com.smartdigimkt.p1420v0.AbstractC19090j;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import com.smartdigimkt.p1420v0.C19091k;
import com.smartdigimkt.p1420v0.C19092l;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.tao.log.TLogConstant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: renamed from: com.smartdigimkt.k0.i */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC18128i {

    /* JADX INFO: renamed from: a */
    public static final int f67272a = AbstractC19100t.m78036a("vide");

    /* JADX INFO: renamed from: b */
    public static final int f67273b = AbstractC19100t.m78036a("soun");

    /* JADX INFO: renamed from: c */
    public static final int f67274c = AbstractC19100t.m78036a("text");

    /* JADX INFO: renamed from: d */
    public static final int f67275d = AbstractC19100t.m78036a("sbtl");

    /* JADX INFO: renamed from: e */
    public static final int f67276e = AbstractC19100t.m78036a("subt");

    /* JADX INFO: renamed from: f */
    public static final int f67277f = AbstractC19100t.m78036a("clcp");

    /* JADX INFO: renamed from: g */
    public static final int f67278g = AbstractC19100t.m78036a(AtomString.ATOM_meta);

    /* JADX INFO: renamed from: a */
    public static C18138s m77219a(C18120a c18120a, C18121b c18121b, long j, C18035d c18035d, boolean z, boolean z2) throws C17781y {
        long jM78017f;
        C18121b c18121b2;
        long j2;
        C18138s c18138s;
        long[] jArr;
        long[] jArr2;
        Pair pairCreate;
        C18121b c18121bM77210c;
        Pair pair;
        int i;
        int i2;
        int i3;
        int i4;
        C18035d c18035d2;
        int i5;
        int i6;
        String str;
        int i7;
        C18139t[] c18139tArr;
        char c;
        char c2;
        int i8;
        int i9;
        String str2;
        int i10;
        C18139t[] c18139tArr2;
        int iM78016e;
        C18035d c18035d3;
        int i11;
        int i12;
        int iM78019h;
        int i13;
        int i14;
        C18035d c18035d4;
        int i15;
        String str3;
        int iM78007a;
        C17775s c17775sM76750a;
        int i16;
        String str4;
        long j3;
        List listSingletonList;
        C18035d c18035d5 = c18035d;
        C18120a c18120aM77209b = c18120a.m77209b(AbstractC18122c.f67172F);
        C19092l c19092l = c18120aM77209b.m77210c(AbstractC18122c.f67196T).f67161P0;
        c19092l.m78014c(16);
        int iM78008a = c19092l.m78008a();
        int i17 = iM78008a == f67273b ? 1 : iM78008a == f67272a ? 2 : (iM78008a == f67274c || iM78008a == f67275d || iM78008a == f67276e || iM78008a == f67277f) ? 3 : iM78008a == f67278g ? 4 : -1;
        if (i17 == -1) {
            return null;
        }
        C19092l c19092l2 = c18120a.m77210c(AbstractC18122c.f67192P).f67161P0;
        c19092l2.m78014c(8);
        int iM78008a2 = (c19092l2.m78008a() >> 24) & 255;
        c19092l2.m78014c(c19092l2.f70349b + (iM78008a2 == 0 ? 8 : 16));
        int iM78008a3 = c19092l2.m78008a();
        c19092l2.m78014c(c19092l2.f70349b + 4);
        int i18 = c19092l2.f70349b;
        int i19 = iM78008a2 == 0 ? 4 : 8;
        int i20 = 0;
        while (true) {
            if (i20 >= i19) {
                c19092l2.m78014c(c19092l2.f70349b + i19);
                break;
            }
            if (c19092l2.f70348a[i18 + i20] != -1) {
                jM78017f = iM78008a2 == 0 ? c19092l2.m78017f() : c19092l2.m78020i();
                if (jM78017f == 0) {
                    break;
                }
            } else {
                i20++;
            }
        }
        jM78017f = -9223372036854775807L;
        c19092l2.m78014c(c19092l2.f70349b + 16);
        int iM78008a4 = c19092l2.m78008a();
        int iM78008a5 = c19092l2.m78008a();
        c19092l2.m78014c(c19092l2.f70349b + 4);
        int iM78008a6 = c19092l2.m78008a();
        int iM78008a7 = c19092l2.m78008a();
        int i21 = (iM78008a4 == 0 && iM78008a5 == 65536 && iM78008a6 == -65536 && iM78008a7 == 0) ? 90 : (iM78008a4 == 0 && iM78008a5 == -65536 && iM78008a6 == 65536 && iM78008a7 == 0) ? 270 : (iM78008a4 == -65536 && iM78008a5 == 0 && iM78008a6 == 0 && iM78008a7 == -65536) ? 180 : 0;
        if (j == -9223372036854775807L) {
            c18121b2 = c18121b;
            j2 = jM78017f;
        } else {
            c18121b2 = c18121b;
            j2 = j;
        }
        C19092l c19092l3 = c18121b2.f67161P0;
        c19092l3.m78014c(8);
        int iM78008a8 = c19092l3.m78008a();
        int i22 = AbstractC18122c.f67204b;
        c19092l3.m78014c(c19092l3.f70349b + (((iM78008a8 >> 24) & 255) == 0 ? 8 : 16));
        long jM78017f2 = c19092l3.m78017f();
        long jM78038a = j2 != -9223372036854775807L ? AbstractC19100t.m78038a(j2, C11367C.MICROS_PER_SECOND, jM78017f2) : -9223372036854775807L;
        C18120a c18120aM77209b2 = c18120aM77209b.m77209b(AbstractC18122c.f67174G).m77209b(AbstractC18122c.f67176H);
        C19092l c19092l4 = c18120aM77209b.m77210c(AbstractC18122c.f67195S).f67161P0;
        c19092l4.m78014c(8);
        int iM78008a9 = (c19092l4.m78008a() >> 24) & 255;
        c19092l4.m78014c(c19092l4.f70349b + (iM78008a9 == 0 ? 8 : 16));
        long jM78017f3 = c19092l4.m78017f();
        c19092l4.m78014c(c19092l4.f70349b + (iM78008a9 == 0 ? 4 : 8));
        int iM78021j = c19092l4.m78021j();
        Pair pairCreate2 = Pair.create(Long.valueOf(jM78017f3), "" + ((char) (((iM78021j >> 10) & 31) + 96)) + ((char) (((iM78021j >> 5) & 31) + 96)) + ((char) ((iM78021j & 31) + 96)));
        C19092l c19092l5 = c18120aM77209b2.m77210c(AbstractC18122c.f67197U).f67161P0;
        String str5 = (String) pairCreate2.second;
        c19092l5.m78014c(12);
        int iM78008a10 = c19092l5.m78008a();
        C18139t[] c18139tArr3 = new C18139t[iM78008a10];
        int i23 = 0;
        C17775s c17775s = null;
        int i24 = 0;
        int i25 = 0;
        while (i23 < iM78008a10) {
            int i26 = c19092l5.f70349b;
            int iM78008a11 = c19092l5.m78008a();
            String str6 = "childAtomSize should be positive";
            AbstractC19081a.m77997a("childAtomSize should be positive", iM78008a11 > 0);
            int iM78008a12 = c19092l5.m78008a();
            if (iM78008a12 == AbstractC18122c.f67206c || iM78008a12 == AbstractC18122c.f67208d || iM78008a12 == AbstractC18122c.f67203a0 || iM78008a12 == AbstractC18122c.f67225l0 || iM78008a12 == AbstractC18122c.f67210e || iM78008a12 == AbstractC18122c.f67212f || iM78008a12 == AbstractC18122c.f67214g || iM78008a12 == AbstractC18122c.f67183K0 || iM78008a12 == AbstractC18122c.f67185L0) {
                pair = pairCreate2;
                String str7 = "childAtomSize should be positive";
                i = i21;
                i2 = iM78008a10;
                i3 = i17;
                i4 = i23;
                c19092l5.m78014c(i26 + 16);
                c19092l5.m78014c(c19092l5.f70349b + 16);
                int iM78021j2 = c19092l5.m78021j();
                int iM78021j3 = c19092l5.m78021j();
                c19092l5.m78014c(c19092l5.f70349b + 50);
                int i27 = c19092l5.f70349b;
                if (iM78008a12 == AbstractC18122c.f67203a0) {
                    Pair pairM77218a = m77218a(c19092l5, i26, iM78008a11);
                    if (pairM77218a != null) {
                        iM78008a12 = ((Integer) pairM77218a.first).intValue();
                        if (c18035d5 == null) {
                            c18035d3 = null;
                        } else {
                            String str8 = ((C18139t) pairM77218a.second).f67393a;
                            c18035d3 = AbstractC19100t.m78043a(c18035d5.f66661c, str8) ? c18035d5 : new C18035d(str8, c18035d5.f66659a);
                        }
                        c18139tArr3[i4] = (C18139t) pairM77218a.second;
                    } else {
                        c18035d3 = c18035d5;
                    }
                    c19092l5.m78014c(i27);
                    c18035d2 = c18035d3;
                } else {
                    c18035d2 = c18035d5;
                }
                float fM78019h = 1.0f;
                int i28 = -1;
                boolean z3 = false;
                String str9 = null;
                byte[] bArrCopyOfRange = null;
                List listSingletonList2 = null;
                while (i27 - i26 < iM78008a11) {
                    c19092l5.m78014c(i27);
                    int i29 = c19092l5.f70349b;
                    int iM78008a13 = c19092l5.m78008a();
                    if (iM78008a13 == 0 && c19092l5.f70349b - i26 == iM78008a11) {
                        break;
                    }
                    String str10 = str7;
                    AbstractC19081a.m77997a(str10, iM78008a13 > 0);
                    int iM78008a14 = c19092l5.m78008a();
                    if (iM78008a14 != AbstractC18122c.f67178I) {
                        i8 = iM78008a3;
                        i9 = iM78008a11;
                        str2 = str5;
                        i10 = i26;
                        str7 = str10;
                        c18139tArr2 = c18139tArr3;
                        if (iM78008a14 != AbstractC18122c.f67180J) {
                            if (iM78008a14 == AbstractC18122c.f67187M0) {
                                if (str9 != null) {
                                    throw new IllegalStateException();
                                }
                                str9 = iM78008a12 == AbstractC18122c.f67183K0 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                            } else if (iM78008a14 == AbstractC18122c.f67216h) {
                                if (str9 != null) {
                                    throw new IllegalStateException();
                                }
                                str9 = "video/3gpp";
                            } else if (iM78008a14 != AbstractC18122c.f67182K) {
                                if (iM78008a14 == AbstractC18122c.f67221j0) {
                                    c19092l5.m78014c(i29 + 8);
                                    fM78019h = c19092l5.m78019h() / c19092l5.m78019h();
                                    z3 = true;
                                } else if (iM78008a14 == AbstractC18122c.f67179I0) {
                                    int i30 = i29 + 8;
                                    while (i30 - i29 < iM78008a13) {
                                        c19092l5.m78014c(i30);
                                        int iM78008a15 = c19092l5.m78008a();
                                        if (c19092l5.m78008a() == AbstractC18122c.f67181J0) {
                                            bArrCopyOfRange = Arrays.copyOfRange(c19092l5.f70348a, i30, iM78008a15 + i30);
                                        } else {
                                            i30 += iM78008a15;
                                        }
                                    }
                                    bArrCopyOfRange = null;
                                } else if (iM78008a14 == AbstractC18122c.f67177H0) {
                                    int iM78016e2 = c19092l5.m78016e();
                                    c19092l5.m78014c(c19092l5.f70349b + 3);
                                    if (iM78016e2 == 0) {
                                        int iM78016e3 = c19092l5.m78016e();
                                        if (iM78016e3 == 0) {
                                            i28 = 0;
                                        } else if (iM78016e3 == 1) {
                                            i28 = 1;
                                        } else if (iM78016e3 == 2) {
                                            i28 = 2;
                                        } else if (iM78016e3 == 3) {
                                            i28 = 3;
                                        }
                                    }
                                }
                                i27 += iM78008a13;
                                str5 = str2;
                                iM78008a11 = i9;
                                c18139tArr3 = c18139tArr2;
                                i26 = i10;
                                iM78008a3 = i8;
                            } else {
                                if (str9 != null) {
                                    throw new IllegalStateException();
                                }
                                Pair pairM77217a = m77217a(i29, c19092l5);
                                str9 = (String) pairM77217a.first;
                                listSingletonList2 = Collections.singletonList((byte[]) pairM77217a.second);
                            }
                            i27 += iM78008a13;
                            str5 = str2;
                            iM78008a11 = i9;
                            c18139tArr3 = c18139tArr2;
                            i26 = i10;
                            iM78008a3 = i8;
                        } else {
                            if (str9 != null) {
                                throw new IllegalStateException();
                            }
                            c19092l5.m78014c(i29 + 8);
                            try {
                                c19092l5.m78014c(c19092l5.f70349b + 21);
                                int iM78016e4 = c19092l5.m78016e() & 3;
                                int iM78016e5 = c19092l5.m78016e();
                                int i31 = c19092l5.f70349b;
                                int i32 = 0;
                                for (int i33 = 0; i33 < iM78016e5; i33++) {
                                    c19092l5.m78014c(c19092l5.f70349b + 1);
                                    int iM78021j4 = c19092l5.m78021j();
                                    for (int i34 = 0; i34 < iM78021j4; i34++) {
                                        int iM78021j5 = c19092l5.m78021j();
                                        i32 += iM78021j5 + 4;
                                        c19092l5.m78014c(c19092l5.f70349b + iM78021j5);
                                    }
                                }
                                c19092l5.m78014c(i31);
                                byte[] bArr = new byte[i32];
                                int i35 = 0;
                                for (int i36 = 0; i36 < iM78016e5; i36++) {
                                    c19092l5.m78014c(c19092l5.f70349b + 1);
                                    int iM78021j6 = c19092l5.m78021j();
                                    int i37 = 0;
                                    while (i37 < iM78021j6) {
                                        int iM78021j7 = c19092l5.m78021j();
                                        System.arraycopy(AbstractC19090j.f70340a, 0, bArr, i35, 4);
                                        int i38 = i35 + 4;
                                        System.arraycopy(c19092l5.f70348a, c19092l5.f70349b, bArr, i38, iM78021j7);
                                        i35 = i38 + iM78021j7;
                                        c19092l5.m78014c(c19092l5.f70349b + iM78021j7);
                                        i37++;
                                        iM78016e5 = iM78016e5;
                                    }
                                }
                                listSingletonList2 = i32 == 0 ? null : Collections.singletonList(bArr);
                                str9 = "video/hevc";
                                iM78016e = iM78016e4 + 1;
                            } catch (ArrayIndexOutOfBoundsException e) {
                                throw new C17781y("Error parsing HEVC config", e);
                            }
                        }
                    } else {
                        if (str9 != null) {
                            throw new IllegalStateException();
                        }
                        c19092l5.m78014c(i29 + 8);
                        try {
                            c19092l5.m78014c(c19092l5.f70349b + 4);
                            iM78016e = (c19092l5.m78016e() & 3) + 1;
                            if (iM78016e == 3) {
                                throw new IllegalStateException();
                            }
                            ArrayList arrayList = new ArrayList();
                            int iM78016e6 = c19092l5.m78016e() & 31;
                            int i39 = 0;
                            while (i39 < iM78016e6) {
                                int iM78021j8 = c19092l5.m78021j();
                                String str11 = str5;
                                int i40 = c19092l5.f70349b;
                                String str12 = str10;
                                c19092l5.m78014c(i40 + iM78021j8);
                                byte[] bArr2 = c19092l5.f70348a;
                                int i41 = iM78008a11;
                                byte[] bArr3 = new byte[iM78021j8 + 4];
                                System.arraycopy(AbstractC19083c.f70327a, 0, bArr3, 0, 4);
                                System.arraycopy(bArr2, i40, bArr3, 4, iM78021j8);
                                arrayList.add(bArr3);
                                i39++;
                                str5 = str11;
                                iM78008a11 = i41;
                                str10 = str12;
                                c18139tArr3 = c18139tArr3;
                                i26 = i26;
                                iM78008a3 = iM78008a3;
                            }
                            i8 = iM78008a3;
                            i9 = iM78008a11;
                            str2 = str5;
                            i10 = i26;
                            str7 = str10;
                            c18139tArr2 = c18139tArr3;
                            int i42 = 0;
                            for (int iM78016e7 = c19092l5.m78016e(); i42 < iM78016e7; iM78016e7 = iM78016e7) {
                                int iM78021j9 = c19092l5.m78021j();
                                int i43 = c19092l5.f70349b;
                                c19092l5.m78014c(i43 + iM78021j9);
                                byte[] bArr4 = c19092l5.f70348a;
                                byte[] bArr5 = new byte[iM78021j9 + 4];
                                System.arraycopy(AbstractC19083c.f70327a, 0, bArr5, 0, 4);
                                System.arraycopy(bArr4, i43, bArr5, 4, iM78021j9);
                                arrayList.add(bArr5);
                                i42++;
                            }
                            float f = iM78016e6 > 0 ? AbstractC19090j.m78006a((byte[]) arrayList.get(0), iM78016e, ((byte[]) arrayList.get(0)).length).f70339a : 1.0f;
                            if (!z3) {
                                fM78019h = f;
                            }
                            str9 = "video/avc";
                            listSingletonList2 = arrayList;
                        } catch (ArrayIndexOutOfBoundsException e2) {
                            throw new C17781y("Error parsing AVC config", e2);
                        }
                    }
                    i25 = iM78016e;
                    i27 += iM78008a13;
                    str5 = str2;
                    iM78008a11 = i9;
                    c18139tArr3 = c18139tArr2;
                    i26 = i10;
                    iM78008a3 = i8;
                }
                i5 = iM78008a3;
                i6 = iM78008a11;
                str = str5;
                i7 = i26;
                c18139tArr = c18139tArr3;
                c = 4;
                c2 = TLogConstant.CONTENT_FIELD_SEPARATOR;
                if (str9 != null) {
                    c17775s = new C17775s(Integer.toString(i5), null, str9, null, -1, -1, iM78021j2, iM78021j3, -1.0f, i, fM78019h, bArrCopyOfRange, i28, null, -1, -1, -1, -1, -1, 0, null, -1, LongCompanionObject.MAX_VALUE, listSingletonList2, c18035d2, null);
                }
            } else {
                if (iM78008a12 == AbstractC18122c.f67220j || iM78008a12 == AbstractC18122c.f67205b0 || iM78008a12 == AbstractC18122c.f67230o || iM78008a12 == AbstractC18122c.f67234q || iM78008a12 == AbstractC18122c.f67238s || iM78008a12 == AbstractC18122c.f67244v || iM78008a12 == AbstractC18122c.f67240t || iM78008a12 == AbstractC18122c.f67242u || iM78008a12 == AbstractC18122c.f67251y0 || iM78008a12 == AbstractC18122c.f67253z0 || iM78008a12 == AbstractC18122c.f67226m || iM78008a12 == AbstractC18122c.f67228n || iM78008a12 == AbstractC18122c.f67222k || iM78008a12 == AbstractC18122c.f67191O0) {
                    c19092l5.m78014c(i26 + 16);
                    if (z2) {
                        int iM78021j10 = c19092l5.m78021j();
                        i2 = iM78008a10;
                        c19092l5.m78014c(c19092l5.f70349b + 6);
                        i11 = iM78021j10;
                    } else {
                        i2 = iM78008a10;
                        c19092l5.m78014c(c19092l5.f70349b + 8);
                        i11 = 0;
                    }
                    if (i11 == 0 || i11 == 1) {
                        int iM78021j11 = c19092l5.m78021j();
                        c19092l5.m78014c(c19092l5.f70349b + 6);
                        byte[] bArr6 = c19092l5.f70348a;
                        i3 = i17;
                        int i44 = c19092l5.f70349b;
                        pair = pairCreate2;
                        int i45 = ((bArr6[i44] & 255) << 8) | (bArr6[i44 + 1] & 255);
                        c19092l5.f70349b = i44 + 4;
                        if (i11 == 1) {
                            c19092l5.m78014c(i44 + 20);
                        }
                        i12 = i45;
                        iM78019h = iM78021j11;
                    } else if (i11 == 2) {
                        c19092l5.m78014c(c19092l5.f70349b + 16);
                        int iRound = (int) Math.round(Double.longBitsToDouble(c19092l5.m78011b()));
                        iM78019h = c19092l5.m78019h();
                        c19092l5.m78014c(c19092l5.f70349b + 20);
                        pair = pairCreate2;
                        i3 = i17;
                        i12 = iRound;
                    }
                    int i46 = c19092l5.f70349b;
                    if (iM78008a12 == AbstractC18122c.f67205b0) {
                        Pair pairM77218a2 = m77218a(c19092l5, i26, iM78008a11);
                        if (pairM77218a2 != null) {
                            int iIntValue = ((Integer) pairM77218a2.first).intValue();
                            if (c18035d5 == null) {
                                i16 = iIntValue;
                                i13 = i12;
                                i14 = iM78019h;
                                c18035d4 = null;
                            } else {
                                i16 = iIntValue;
                                String str13 = ((C18139t) pairM77218a2.second).f67393a;
                                i13 = i12;
                                if (AbstractC19100t.m78043a(c18035d5.f66661c, str13)) {
                                    c18035d4 = c18035d5;
                                    i14 = iM78019h;
                                } else {
                                    i14 = iM78019h;
                                    c18035d4 = new C18035d(str13, c18035d5.f66659a);
                                }
                            }
                            c18139tArr3[i23] = (C18139t) pairM77218a2.second;
                            iM78008a12 = i16;
                        } else {
                            i13 = i12;
                            i14 = iM78019h;
                            c18035d4 = c18035d5;
                        }
                        c19092l5.m78014c(i46);
                    } else {
                        i13 = i12;
                        i14 = iM78019h;
                        c18035d4 = c18035d5;
                    }
                    String str14 = iM78008a12 == AbstractC18122c.f67230o ? "audio/ac3" : iM78008a12 == AbstractC18122c.f67234q ? "audio/eac3" : iM78008a12 == AbstractC18122c.f67238s ? "audio/vnd.dts" : (iM78008a12 == AbstractC18122c.f67240t || iM78008a12 == AbstractC18122c.f67242u) ? "audio/vnd.dts.hd" : iM78008a12 == AbstractC18122c.f67244v ? "audio/vnd.dts.hd;profile=lbr" : iM78008a12 == AbstractC18122c.f67251y0 ? "audio/3gpp" : iM78008a12 == AbstractC18122c.f67253z0 ? "audio/amr-wb" : (iM78008a12 == AbstractC18122c.f67226m || iM78008a12 == AbstractC18122c.f67228n) ? "audio/raw" : iM78008a12 == AbstractC18122c.f67222k ? "audio/mpeg" : iM78008a12 == AbstractC18122c.f67191O0 ? "audio/alac" : null;
                    int iIntValue2 = i13;
                    int iIntValue3 = i14;
                    byte[] bArr7 = null;
                    while (i46 - i26 < iM78008a11) {
                        c19092l5.m78014c(i46);
                        int iM78008a16 = c19092l5.m78008a();
                        AbstractC19081a.m77997a(str6, iM78008a16 > 0);
                        int iM78008a17 = c19092l5.m78008a();
                        int i47 = i21;
                        int i48 = AbstractC18122c.f67182K;
                        int i49 = i23;
                        if (iM78008a17 == i48 || (z2 && iM78008a17 == AbstractC18122c.f67224l)) {
                            if (iM78008a17 != i48) {
                                i15 = c19092l5.f70349b;
                                while (true) {
                                    if (i15 - i46 >= iM78008a16) {
                                        str3 = str6;
                                        i15 = -1;
                                        break;
                                    }
                                    c19092l5.m78014c(i15);
                                    int iM78008a18 = c19092l5.m78008a();
                                    AbstractC19081a.m77997a(str6, iM78008a18 > 0);
                                    str3 = str6;
                                    if (c19092l5.m78008a() == AbstractC18122c.f67182K) {
                                        break;
                                    }
                                    i15 += iM78008a18;
                                    str6 = str3;
                                }
                            } else {
                                i15 = i46;
                                str3 = str6;
                            }
                            if (i15 != -1) {
                                Pair pairM77217a2 = m77217a(i15, c19092l5);
                                str14 = (String) pairM77217a2.first;
                                byte[] bArr8 = (byte[]) pairM77217a2.second;
                                if ("audio/mp4a-latm".equals(str14)) {
                                    C19091k c19091k = new C19091k(bArr8);
                                    int iM78007a2 = c19091k.m78007a(5);
                                    if (iM78007a2 == 31) {
                                        iM78007a2 = c19091k.m78007a(6) + 32;
                                    }
                                    int iM78007a3 = c19091k.m78007a(4);
                                    if (iM78007a3 == 15) {
                                        iM78007a = c19091k.m78007a(24);
                                    } else {
                                        if (iM78007a3 >= 13) {
                                            throw new IllegalArgumentException();
                                        }
                                        iM78007a = AbstractC19083c.f70328b[iM78007a3];
                                    }
                                    int iM78007a4 = c19091k.m78007a(4);
                                    if (iM78007a2 == 5 || iM78007a2 == 29) {
                                        int iM78007a5 = c19091k.m78007a(4);
                                        if (iM78007a5 == 15) {
                                            iM78007a = c19091k.m78007a(24);
                                        } else {
                                            if (iM78007a5 >= 13) {
                                                throw new IllegalArgumentException();
                                            }
                                            iM78007a = AbstractC19083c.f70328b[iM78007a5];
                                        }
                                        int iM78007a6 = c19091k.m78007a(5);
                                        if (iM78007a6 == 31) {
                                            iM78007a6 = c19091k.m78007a(6) + 32;
                                        }
                                        if (iM78007a6 == 22) {
                                            iM78007a4 = c19091k.m78007a(4);
                                        }
                                    }
                                    int i50 = AbstractC19083c.f70329c[iM78007a4];
                                    if (i50 == -1) {
                                        throw new IllegalArgumentException();
                                    }
                                    Pair pairCreate3 = Pair.create(Integer.valueOf(iM78007a), Integer.valueOf(i50));
                                    iIntValue2 = ((Integer) pairCreate3.first).intValue();
                                    iIntValue3 = ((Integer) pairCreate3.second).intValue();
                                }
                                bArr7 = bArr8;
                            }
                        } else {
                            if (iM78008a17 == AbstractC18122c.f67232p) {
                                c19092l5.m78014c(i46 + 8);
                                String string = Integer.toString(iM78008a3);
                                int i51 = AbstractC17901a.f66202b[(c19092l5.m78016e() & 192) >> 6];
                                int iM78016e8 = c19092l5.m78016e();
                                int i52 = AbstractC17901a.f66203c[(iM78016e8 & 56) >> 3];
                                if ((iM78016e8 & 4) != 0) {
                                    i52++;
                                }
                                c17775sM76750a = C17775s.m76750a(string, "audio/ac3", i52, i51, -1, null, c18035d4, str5);
                            } else if (iM78008a17 == AbstractC18122c.f67236r) {
                                c19092l5.m78014c(i46 + 8);
                                String string2 = Integer.toString(iM78008a3);
                                c19092l5.m78014c(c19092l5.f70349b + 2);
                                int i53 = AbstractC17901a.f66202b[(c19092l5.m78016e() & 192) >> 6];
                                int iM78016e9 = c19092l5.m78016e();
                                int i54 = AbstractC17901a.f66203c[(iM78016e9 & 14) >> 1];
                                if ((iM78016e9 & 1) != 0) {
                                    i54++;
                                }
                                if (((c19092l5.m78016e() & 30) >> 1) > 0 && (c19092l5.m78016e() & 2) != 0) {
                                    i54 += 2;
                                }
                                c17775sM76750a = C17775s.m76750a(string2, (c19092l5.f70350c - c19092l5.f70349b <= 0 || (c19092l5.m78016e() & 1) == 0) ? "audio/eac3" : "audio/eac3-joc", i54, i53, -1, null, c18035d4, str5);
                            } else if (iM78008a17 == AbstractC18122c.f67246w) {
                                c17775sM76750a = C17775s.m76750a(Integer.toString(iM78008a3), str14, iIntValue3, iIntValue2, -1, null, c18035d4, str5);
                            } else {
                                if (iM78008a17 == AbstractC18122c.f67191O0) {
                                    byte[] bArr9 = new byte[iM78008a16];
                                    c19092l5.m78014c(i46);
                                    c19092l5.m78010a(bArr9, 0, iM78008a16);
                                    bArr7 = bArr9;
                                }
                                str3 = str6;
                            }
                            c17775s = c17775sM76750a;
                            str3 = str6;
                        }
                        i46 += iM78008a16;
                        str6 = str3;
                        i21 = i47;
                        i23 = i49;
                    }
                    i = i21;
                    i4 = i23;
                    if (c17775s == null && str14 != null) {
                        c17775s = C17775s.m76750a(Integer.toString(iM78008a3), str14, iIntValue3, iIntValue2, "audio/raw".equals(str14) ? 2 : -1, bArr7 == null ? null : Collections.singletonList(bArr7), c18035d4, str5);
                    }
                    i5 = iM78008a3;
                    i6 = iM78008a11;
                    str = str5;
                    i7 = i26;
                    c18139tArr = c18139tArr3;
                    c = 4;
                    c2 = TLogConstant.CONTENT_FIELD_SEPARATOR;
                } else {
                    int i55 = AbstractC18122c.f67223k0;
                    if (iM78008a12 == i55 || iM78008a12 == AbstractC18122c.f67243u0 || iM78008a12 == AbstractC18122c.f67245v0 || iM78008a12 == AbstractC18122c.f67247w0 || iM78008a12 == AbstractC18122c.f67249x0) {
                        c19092l5.m78014c(i26 + 16);
                        if (iM78008a12 == i55) {
                            str4 = "application/ttml+xml";
                        } else {
                            if (iM78008a12 == AbstractC18122c.f67243u0) {
                                int i56 = iM78008a11 - 16;
                                byte[] bArr10 = new byte[i56];
                                c19092l5.m78010a(bArr10, 0, i56);
                                listSingletonList = Collections.singletonList(bArr10);
                                str4 = "application/x-quicktime-tx3g";
                                j3 = Long.MAX_VALUE;
                            } else if (iM78008a12 == AbstractC18122c.f67245v0) {
                                str4 = "application/x-mp4-vtt";
                            } else if (iM78008a12 == AbstractC18122c.f67247w0) {
                                str4 = "application/ttml+xml";
                                j3 = 0;
                                listSingletonList = null;
                            } else {
                                if (iM78008a12 != AbstractC18122c.f67249x0) {
                                    throw new IllegalStateException();
                                }
                                str4 = "application/x-mp4-cea-608";
                                j3 = Long.MAX_VALUE;
                                listSingletonList = null;
                                i24 = 1;
                            }
                            c17775s = new C17775s(Integer.toString(iM78008a3), null, str4, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, str5, -1, j3, listSingletonList, null, null);
                        }
                        j3 = Long.MAX_VALUE;
                        listSingletonList = null;
                        c17775s = new C17775s(Integer.toString(iM78008a3), null, str4, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, str5, -1, j3, listSingletonList, null, null);
                    } else if (iM78008a12 == AbstractC18122c.f67189N0) {
                        c17775s = new C17775s(Integer.toString(iM78008a3), null, "application/x-camera-motion", null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, LongCompanionObject.MAX_VALUE, null, null, null);
                    } else {
                        i2 = iM78008a10;
                    }
                    pair = pairCreate2;
                    i5 = iM78008a3;
                    i = i21;
                    i6 = iM78008a11;
                    str = str5;
                    i2 = iM78008a10;
                    i7 = i26;
                    i3 = i17;
                    i4 = i23;
                    c18139tArr = c18139tArr3;
                    c = 4;
                    c2 = TLogConstant.CONTENT_FIELD_SEPARATOR;
                }
                pair = pairCreate2;
                i5 = iM78008a3;
                i = i21;
                i6 = iM78008a11;
                str = str5;
                i7 = i26;
                i3 = i17;
                i4 = i23;
                c18139tArr = c18139tArr3;
                c = 4;
                c2 = TLogConstant.CONTENT_FIELD_SEPARATOR;
            }
            c19092l5.m78014c(i7 + i6);
            i23 = i4 + 1;
            str5 = str;
            iM78008a10 = i2;
            c18035d5 = c18035d;
            i17 = i3;
            pairCreate2 = pair;
            i21 = i;
            c18139tArr3 = c18139tArr;
            iM78008a3 = i5;
        }
        Pair pair2 = pairCreate2;
        int i57 = iM78008a3;
        int i58 = i17;
        C18139t[] c18139tArr4 = c18139tArr3;
        if (z) {
            c18138s = null;
            jArr = null;
            jArr2 = null;
        } else {
            C18120a c18120aM77209b3 = c18120a.m77209b(AbstractC18122c.f67193Q);
            if (c18120aM77209b3 == null || (c18121bM77210c = c18120aM77209b3.m77210c(AbstractC18122c.f67194R)) == null) {
                c18138s = null;
                pairCreate = Pair.create(null, null);
            } else {
                C19092l c19092l6 = c18121bM77210c.f67161P0;
                c19092l6.m78014c(8);
                int iM78008a19 = (c19092l6.m78008a() >> 24) & 255;
                int iM78019h2 = c19092l6.m78019h();
                long[] jArr3 = new long[iM78019h2];
                long[] jArr4 = new long[iM78019h2];
                for (int i59 = 0; i59 < iM78019h2; i59++) {
                    jArr3[i59] = iM78008a19 == 1 ? c19092l6.m78020i() : c19092l6.m78017f();
                    jArr4[i59] = iM78008a19 == 1 ? c19092l6.m78011b() : c19092l6.m78008a();
                    byte[] bArr11 = c19092l6.f70348a;
                    int i60 = c19092l6.f70349b;
                    int i61 = (bArr11[i60] & 255) << 8;
                    c19092l6.f70349b = i60 + 2;
                    if (((short) ((bArr11[i60 + 1] & 255) | i61)) != 1) {
                        throw new IllegalArgumentException("Unsupported media rate.");
                    }
                    c19092l6.m78014c(i60 + 4);
                }
                pairCreate = Pair.create(jArr3, jArr4);
                c18138s = null;
            }
            long[] jArr5 = (long[]) pairCreate.first;
            jArr = (long[]) pairCreate.second;
            jArr2 = jArr5;
        }
        return c17775s == null ? c18138s : new C18138s(i57, i58, ((Long) pair2.first).longValue(), jM78017f2, jM78038a, c17775s, i24, c18139tArr4, i25, jArr2, jArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static Pair m77218a(C19092l c19092l, int i, int i2) {
        int i3;
        int i4;
        int i5 = c19092l.f70349b;
        while (true) {
            C18139t c18139t = null;
            Pair pairCreate = null;
            bArr = null;
            byte[] bArr = null;
            if (i5 - i >= i2) {
                return null;
            }
            c19092l.m78014c(i5);
            int iM78008a = c19092l.m78008a();
            AbstractC19081a.m77997a("childAtomSize should be positive", iM78008a > 0);
            if (c19092l.m78008a() == AbstractC18122c.f67199W) {
                int i6 = i5 + 8;
                String strM78015d = null;
                Integer numValueOf = null;
                int i7 = 0;
                int i8 = -1;
                while (i6 - i5 < iM78008a) {
                    c19092l.m78014c(i6);
                    int iM78008a2 = c19092l.m78008a();
                    int iM78008a3 = c19092l.m78008a();
                    if (iM78008a3 == AbstractC18122c.f67207c0) {
                        numValueOf = Integer.valueOf(c19092l.m78008a());
                    } else if (iM78008a3 == AbstractC18122c.f67200X) {
                        c19092l.m78014c(c19092l.f70349b + 4);
                        strM78015d = c19092l.m78015d();
                    } else if (iM78008a3 == AbstractC18122c.f67201Y) {
                        i8 = i6;
                        i7 = iM78008a2;
                    }
                    i6 += iM78008a2;
                }
                if ("cenc".equals(strM78015d) || "cbc1".equals(strM78015d) || "cens".equals(strM78015d) || "cbcs".equals(strM78015d)) {
                    AbstractC19081a.m77997a("frma atom is mandatory", numValueOf != null);
                    AbstractC19081a.m77997a("schi atom is mandatory", i8 != -1);
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            break;
                        }
                        c19092l.m78014c(i9);
                        int iM78008a4 = c19092l.m78008a();
                        if (c19092l.m78008a() == AbstractC18122c.f67202Z) {
                            int iM78008a5 = (c19092l.m78008a() >> 24) & 255;
                            c19092l.m78014c(c19092l.f70349b + 1);
                            if (iM78008a5 == 0) {
                                c19092l.m78014c(c19092l.f70349b + 1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int iM78016e = c19092l.m78016e();
                                i3 = iM78016e & 15;
                                i4 = (iM78016e & 240) >> 4;
                            }
                            Object[] objArr = c19092l.m78016e() == 1;
                            int iM78016e2 = c19092l.m78016e();
                            byte[] bArr2 = new byte[16];
                            c19092l.m78010a(bArr2, 0, 16);
                            if (objArr != false && iM78016e2 == 0) {
                                int iM78016e3 = c19092l.m78016e();
                                byte[] bArr3 = new byte[iM78016e3];
                                c19092l.m78010a(bArr3, 0, iM78016e3);
                                bArr = bArr3;
                            }
                            c18139t = new C18139t(strM78015d, iM78016e2, bArr2, i4, i3, bArr);
                            numValueOf = numValueOf;
                        } else {
                            i9 += iM78008a4;
                        }
                    }
                    AbstractC19081a.m77997a("tenc atom is mandatory", c18139t != null);
                    pairCreate = Pair.create(numValueOf, c18139t);
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iM78008a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Pair m77217a(int i, C19092l c19092l) {
        c19092l.m78014c(i + 12);
        c19092l.m78014c(c19092l.f70349b + 1);
        m77216a(c19092l);
        c19092l.m78014c(c19092l.f70349b + 2);
        int iM78016e = c19092l.m78016e();
        if ((iM78016e & 128) != 0) {
            c19092l.m78014c(c19092l.f70349b + 2);
        }
        if ((iM78016e & 64) != 0) {
            c19092l.m78014c(c19092l.f70349b + c19092l.m78021j());
        }
        if ((iM78016e & 32) != 0) {
            c19092l.m78014c(c19092l.f70349b + 2);
        }
        c19092l.m78014c(c19092l.f70349b + 1);
        m77216a(c19092l);
        String strM78003a = AbstractC19088h.m78003a(c19092l.m78016e());
        if (!"audio/mpeg".equals(strM78003a) && !"audio/vnd.dts".equals(strM78003a) && !"audio/vnd.dts.hd".equals(strM78003a)) {
            c19092l.m78014c(c19092l.f70349b + 12);
            c19092l.m78014c(c19092l.f70349b + 1);
            int iM77216a = m77216a(c19092l);
            byte[] bArr = new byte[iM77216a];
            c19092l.m78010a(bArr, 0, iM77216a);
            return Pair.create(strM78003a, bArr);
        }
        return Pair.create(strM78003a, null);
    }

    /* JADX INFO: renamed from: a */
    public static int m77216a(C19092l c19092l) {
        int iM78016e = c19092l.m78016e();
        int i = iM78016e & ScanResult.TX_POWER_NOT_PRESENT;
        while ((iM78016e & 128) == 128) {
            iM78016e = c19092l.m78016e();
            i = (i << 7) | (iM78016e & ScanResult.TX_POWER_NOT_PRESENT);
        }
        return i;
    }
}
