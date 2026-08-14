package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.d */
/* JADX INFO: loaded from: classes7.dex */
public final class C23244d extends AbstractC23259f {
    private static volatile C23244d[] _emptyArray;
    public C23242b[] ubixAdSlots;
    public String ubixApiVersion;
    public C23243c ubixApp;
    public C23246f ubixDevice;
    public String ubixIpv4;
    public String ubixIpv6;
    public int ubixIsSupportMacro;
    public String ubixRequestId;
    public String ubixUa;
    public C23251k ubixUser;

    public C23244d() {
        clear();
    }

    public static C23244d[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23244d[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23244d parseFrom(C23254a c23254a) {
        return new C23244d().mergeFrom(c23254a);
    }

    public static C23244d parseFrom(byte[] bArr) {
        return (C23244d) AbstractC23259f.mergeFrom(new C23244d(), bArr);
    }

    public C23244d clear() {
        this.ubixRequestId = "";
        this.ubixApiVersion = "";
        this.ubixUser = null;
        this.ubixApp = null;
        this.ubixDevice = null;
        this.ubixAdSlots = C23242b.emptyArray();
        this.ubixUa = "";
        this.ubixIpv4 = "";
        this.ubixIsSupportMacro = 0;
        this.ubixIpv6 = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.ubixRequestId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(1, this.ubixRequestId);
        }
        if (!this.ubixApiVersion.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(2, this.ubixApiVersion);
        }
        C23251k c23251k = this.ubixUser;
        if (c23251k != null) {
            iComputeSerializedSize += C23255b.m79715b(3, c23251k);
        }
        C23243c c23243c = this.ubixApp;
        if (c23243c != null) {
            iComputeSerializedSize += C23255b.m79715b(4, c23243c);
        }
        C23246f c23246f = this.ubixDevice;
        if (c23246f != null) {
            iComputeSerializedSize += C23255b.m79715b(5, c23246f);
        }
        C23242b[] c23242bArr = this.ubixAdSlots;
        if (c23242bArr != null && c23242bArr.length > 0) {
            int i = 0;
            while (true) {
                C23242b[] c23242bArr2 = this.ubixAdSlots;
                if (i >= c23242bArr2.length) {
                    break;
                }
                C23242b c23242b = c23242bArr2[i];
                if (c23242b != null) {
                    iComputeSerializedSize += C23255b.m79715b(6, c23242b);
                }
                i++;
            }
        }
        if (!this.ubixUa.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(7, this.ubixUa);
        }
        if (!this.ubixIpv4.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(8, this.ubixIpv4);
        }
        int i2 = this.ubixIsSupportMacro;
        if (i2 != 0) {
            iComputeSerializedSize += C23255b.m79720c(9, i2);
        }
        return !this.ubixIpv6.equals("") ? iComputeSerializedSize + C23255b.m79699a(10, this.ubixIpv6) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23244d mergeFrom(C23254a c23254a) throws C23257d {
        AbstractC23259f abstractC23259f;
        while (true) {
            int iM79687w = c23254a.m79687w();
            switch (iM79687w) {
                case 0:
                    return this;
                case 10:
                    this.ubixRequestId = c23254a.m79686v();
                    continue;
                case 18:
                    this.ubixApiVersion = c23254a.m79686v();
                    continue;
                case 26:
                    if (this.ubixUser == null) {
                        this.ubixUser = new C23251k();
                    }
                    abstractC23259f = this.ubixUser;
                    break;
                case 34:
                    if (this.ubixApp == null) {
                        this.ubixApp = new C23243c();
                    }
                    abstractC23259f = this.ubixApp;
                    break;
                case 42:
                    if (this.ubixDevice == null) {
                        this.ubixDevice = new C23246f();
                    }
                    abstractC23259f = this.ubixDevice;
                    break;
                case 50:
                    int iM79807a = C23261h.m79807a(c23254a, 50);
                    C23242b[] c23242bArr = this.ubixAdSlots;
                    int length = c23242bArr == null ? 0 : c23242bArr.length;
                    int i = iM79807a + length;
                    C23242b[] c23242bArr2 = new C23242b[i];
                    if (length != 0) {
                        System.arraycopy(c23242bArr, 0, c23242bArr2, 0, length);
                    }
                    while (length < i - 1) {
                        C23242b c23242b = new C23242b();
                        c23242bArr2[length] = c23242b;
                        c23254a.m79658a(c23242b);
                        c23254a.m79687w();
                        length++;
                    }
                    C23242b c23242b2 = new C23242b();
                    c23242bArr2[length] = c23242b2;
                    c23254a.m79658a(c23242b2);
                    this.ubixAdSlots = c23242bArr2;
                    continue;
                case 58:
                    this.ubixUa = c23254a.m79686v();
                    continue;
                case 66:
                    this.ubixIpv4 = c23254a.m79686v();
                    continue;
                case 72:
                    this.ubixIsSupportMacro = c23254a.m79675k();
                    continue;
                case 82:
                    this.ubixIpv6 = c23254a.m79686v();
                    continue;
                default:
                    if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                    continue;
                    break;
            }
            c23254a.m79658a(abstractC23259f);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public void writeTo(C23255b c23255b) throws C23255b.a {
        if (!this.ubixRequestId.equals("")) {
            c23255b.m79746b(1, this.ubixRequestId);
        }
        if (!this.ubixApiVersion.equals("")) {
            c23255b.m79746b(2, this.ubixApiVersion);
        }
        C23251k c23251k = this.ubixUser;
        if (c23251k != null) {
            c23255b.m79756d(3, c23251k);
        }
        C23243c c23243c = this.ubixApp;
        if (c23243c != null) {
            c23255b.m79756d(4, c23243c);
        }
        C23246f c23246f = this.ubixDevice;
        if (c23246f != null) {
            c23255b.m79756d(5, c23246f);
        }
        C23242b[] c23242bArr = this.ubixAdSlots;
        if (c23242bArr != null && c23242bArr.length > 0) {
            int i = 0;
            while (true) {
                C23242b[] c23242bArr2 = this.ubixAdSlots;
                if (i >= c23242bArr2.length) {
                    break;
                }
                C23242b c23242b = c23242bArr2[i];
                if (c23242b != null) {
                    c23255b.m79756d(6, c23242b);
                }
                i++;
            }
        }
        if (!this.ubixUa.equals("")) {
            c23255b.m79746b(7, this.ubixUa);
        }
        if (!this.ubixIpv4.equals("")) {
            c23255b.m79746b(8, this.ubixIpv4);
        }
        int i2 = this.ubixIsSupportMacro;
        if (i2 != 0) {
            c23255b.m79764i(9, i2);
        }
        if (!this.ubixIpv6.equals("")) {
            c23255b.m79746b(10, this.ubixIpv6);
        }
        super.writeTo(c23255b);
    }
}
