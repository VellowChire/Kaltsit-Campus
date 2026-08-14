package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.k */
/* JADX INFO: loaded from: classes7.dex */
public final class C23251k extends AbstractC23259f {
    private static volatile C23251k[] _emptyArray;
    public int ubixAge;
    public String[] ubixCategory;
    public String ubixExt;
    public String[] ubixForwardTags;
    public int ubixGender;
    public String[] ubixInstalledApps;
    public String[] ubixKeywords;
    public int ubixLimitPersonalized;
    public int ubixLimitProgrammaticAd;
    public String ubixUid;

    public C23251k() {
        clear();
    }

    public static C23251k[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23251k[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23251k parseFrom(C23254a c23254a) {
        return new C23251k().mergeFrom(c23254a);
    }

    public static C23251k parseFrom(byte[] bArr) {
        return (C23251k) AbstractC23259f.mergeFrom(new C23251k(), bArr);
    }

    public C23251k clear() {
        this.ubixUid = "";
        this.ubixGender = 0;
        this.ubixAge = 0;
        String[] strArr = C23261h.f72587f;
        this.ubixKeywords = strArr;
        this.ubixExt = "";
        this.ubixCategory = strArr;
        this.ubixForwardTags = strArr;
        this.ubixInstalledApps = strArr;
        this.ubixLimitPersonalized = 0;
        this.ubixLimitProgrammaticAd = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.ubixUid.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(1, this.ubixUid);
        }
        int i = this.ubixGender;
        if (i != 0) {
            iComputeSerializedSize += C23255b.m79732f(2, i);
        }
        int i2 = this.ubixAge;
        if (i2 != 0) {
            iComputeSerializedSize += C23255b.m79732f(3, i2);
        }
        String[] strArr = this.ubixKeywords;
        int i3 = 0;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            int iM79707a = 0;
            int i5 = 0;
            while (true) {
                String[] strArr2 = this.ubixKeywords;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    i5++;
                    iM79707a += C23255b.m79707a(str);
                }
                i4++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a + i5;
        }
        String[] strArr3 = this.ubixCategory;
        if (strArr3 != null && strArr3.length > 0) {
            int i6 = 0;
            int iM79707a2 = 0;
            int i7 = 0;
            while (true) {
                String[] strArr4 = this.ubixCategory;
                if (i6 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i6];
                if (str2 != null) {
                    i7++;
                    iM79707a2 += C23255b.m79707a(str2);
                }
                i6++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a2 + i7;
        }
        if (!this.ubixExt.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(6, this.ubixExt);
        }
        String[] strArr5 = this.ubixForwardTags;
        if (strArr5 != null && strArr5.length > 0) {
            int i8 = 0;
            int iM79707a3 = 0;
            int i9 = 0;
            while (true) {
                String[] strArr6 = this.ubixForwardTags;
                if (i8 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i8];
                if (str3 != null) {
                    i9++;
                    iM79707a3 += C23255b.m79707a(str3);
                }
                i8++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a3 + i9;
        }
        String[] strArr7 = this.ubixInstalledApps;
        if (strArr7 != null && strArr7.length > 0) {
            int iM79707a4 = 0;
            int i10 = 0;
            while (true) {
                String[] strArr8 = this.ubixInstalledApps;
                if (i3 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i3];
                if (str4 != null) {
                    i10++;
                    iM79707a4 += C23255b.m79707a(str4);
                }
                i3++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a4 + i10;
        }
        int i11 = this.ubixLimitPersonalized;
        if (i11 != 0) {
            iComputeSerializedSize += C23255b.m79732f(9, i11);
        }
        int i12 = this.ubixLimitProgrammaticAd;
        return i12 != 0 ? iComputeSerializedSize + C23255b.m79732f(10, i12) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23251k mergeFrom(C23254a c23254a) throws C23257d {
        while (true) {
            int iM79687w = c23254a.m79687w();
            switch (iM79687w) {
                case 0:
                    return this;
                case 10:
                    this.ubixUid = c23254a.m79686v();
                    break;
                case 16:
                    this.ubixGender = c23254a.m79688x();
                    break;
                case 24:
                    this.ubixAge = c23254a.m79688x();
                    break;
                case 34:
                    int iM79807a = C23261h.m79807a(c23254a, 34);
                    String[] strArr = this.ubixKeywords;
                    int length = strArr == null ? 0 : strArr.length;
                    int i = iM79807a + length;
                    String[] strArr2 = new String[i];
                    if (length != 0) {
                        System.arraycopy(strArr, 0, strArr2, 0, length);
                    }
                    while (length < i - 1) {
                        strArr2[length] = c23254a.m79686v();
                        c23254a.m79687w();
                        length++;
                    }
                    strArr2[length] = c23254a.m79686v();
                    this.ubixKeywords = strArr2;
                    break;
                case 42:
                    int iM79807a2 = C23261h.m79807a(c23254a, 42);
                    String[] strArr3 = this.ubixCategory;
                    int length2 = strArr3 == null ? 0 : strArr3.length;
                    int i2 = iM79807a2 + length2;
                    String[] strArr4 = new String[i2];
                    if (length2 != 0) {
                        System.arraycopy(strArr3, 0, strArr4, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        strArr4[length2] = c23254a.m79686v();
                        c23254a.m79687w();
                        length2++;
                    }
                    strArr4[length2] = c23254a.m79686v();
                    this.ubixCategory = strArr4;
                    break;
                case 50:
                    this.ubixExt = c23254a.m79686v();
                    break;
                case 58:
                    int iM79807a3 = C23261h.m79807a(c23254a, 58);
                    String[] strArr5 = this.ubixForwardTags;
                    int length3 = strArr5 == null ? 0 : strArr5.length;
                    int i3 = iM79807a3 + length3;
                    String[] strArr6 = new String[i3];
                    if (length3 != 0) {
                        System.arraycopy(strArr5, 0, strArr6, 0, length3);
                    }
                    while (length3 < i3 - 1) {
                        strArr6[length3] = c23254a.m79686v();
                        c23254a.m79687w();
                        length3++;
                    }
                    strArr6[length3] = c23254a.m79686v();
                    this.ubixForwardTags = strArr6;
                    break;
                case 66:
                    int iM79807a4 = C23261h.m79807a(c23254a, 66);
                    String[] strArr7 = this.ubixInstalledApps;
                    int length4 = strArr7 == null ? 0 : strArr7.length;
                    int i4 = iM79807a4 + length4;
                    String[] strArr8 = new String[i4];
                    if (length4 != 0) {
                        System.arraycopy(strArr7, 0, strArr8, 0, length4);
                    }
                    while (length4 < i4 - 1) {
                        strArr8[length4] = c23254a.m79686v();
                        c23254a.m79687w();
                        length4++;
                    }
                    strArr8[length4] = c23254a.m79686v();
                    this.ubixInstalledApps = strArr8;
                    break;
                case 72:
                    this.ubixLimitPersonalized = c23254a.m79688x();
                    break;
                case 80:
                    this.ubixLimitProgrammaticAd = c23254a.m79688x();
                    break;
                default:
                    if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                    break;
                    break;
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public void writeTo(C23255b c23255b) throws C23255b.a {
        if (!this.ubixUid.equals("")) {
            c23255b.m79746b(1, this.ubixUid);
        }
        int i = this.ubixGender;
        if (i != 0) {
            c23255b.m79778m(2, i);
        }
        int i2 = this.ubixAge;
        if (i2 != 0) {
            c23255b.m79778m(3, i2);
        }
        String[] strArr = this.ubixKeywords;
        int i3 = 0;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.ubixKeywords;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    c23255b.m79746b(4, str);
                }
                i4++;
            }
        }
        String[] strArr3 = this.ubixCategory;
        if (strArr3 != null && strArr3.length > 0) {
            int i5 = 0;
            while (true) {
                String[] strArr4 = this.ubixCategory;
                if (i5 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i5];
                if (str2 != null) {
                    c23255b.m79746b(5, str2);
                }
                i5++;
            }
        }
        if (!this.ubixExt.equals("")) {
            c23255b.m79746b(6, this.ubixExt);
        }
        String[] strArr5 = this.ubixForwardTags;
        if (strArr5 != null && strArr5.length > 0) {
            int i6 = 0;
            while (true) {
                String[] strArr6 = this.ubixForwardTags;
                if (i6 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i6];
                if (str3 != null) {
                    c23255b.m79746b(7, str3);
                }
                i6++;
            }
        }
        String[] strArr7 = this.ubixInstalledApps;
        if (strArr7 != null && strArr7.length > 0) {
            while (true) {
                String[] strArr8 = this.ubixInstalledApps;
                if (i3 >= strArr8.length) {
                    break;
                }
                String str4 = strArr8[i3];
                if (str4 != null) {
                    c23255b.m79746b(8, str4);
                }
                i3++;
            }
        }
        int i7 = this.ubixLimitPersonalized;
        if (i7 != 0) {
            c23255b.m79778m(9, i7);
        }
        int i8 = this.ubixLimitProgrammaticAd;
        if (i8 != 0) {
            c23255b.m79778m(10, i8);
        }
        super.writeTo(c23255b);
    }
}
