package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.e */
/* JADX INFO: loaded from: classes7.dex */
public final class C23245e extends AbstractC23259f {
    private static volatile C23245e[] _emptyArray;
    public C23241a[] ubixAds;
    public long ubixExpirationTimestamp;
    public String ubixExt;
    public long ubixProcessingTimeMs;
    public String ubixRequestId;
    public long ubixStatusCode;

    public C23245e() {
        clear();
    }

    public static C23245e[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23245e[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23245e parseFrom(C23254a c23254a) {
        return new C23245e().mergeFrom(c23254a);
    }

    public static C23245e parseFrom(byte[] bArr) {
        return (C23245e) AbstractC23259f.mergeFrom(new C23245e(), bArr);
    }

    public C23245e clear() {
        this.ubixRequestId = "";
        this.ubixAds = C23241a.emptyArray();
        this.ubixProcessingTimeMs = 0L;
        this.ubixStatusCode = 0L;
        this.ubixExpirationTimestamp = 0L;
        this.ubixExt = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.ubixRequestId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(1, this.ubixRequestId);
        }
        C23241a[] c23241aArr = this.ubixAds;
        if (c23241aArr != null && c23241aArr.length > 0) {
            int i = 0;
            while (true) {
                C23241a[] c23241aArr2 = this.ubixAds;
                if (i >= c23241aArr2.length) {
                    break;
                }
                C23241a c23241a = c23241aArr2[i];
                if (c23241a != null) {
                    iComputeSerializedSize += C23255b.m79715b(2, c23241a);
                }
                i++;
            }
        }
        long j = this.ubixProcessingTimeMs;
        if (j != 0) {
            iComputeSerializedSize += C23255b.m79714b(3, j);
        }
        long j2 = this.ubixStatusCode;
        if (j2 != 0) {
            iComputeSerializedSize += C23255b.m79714b(4, j2);
        }
        long j3 = this.ubixExpirationTimestamp;
        if (j3 != 0) {
            iComputeSerializedSize += C23255b.m79714b(5, j3);
        }
        return !this.ubixExt.equals("") ? iComputeSerializedSize + C23255b.m79699a(6, this.ubixExt) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23245e mergeFrom(C23254a c23254a) throws C23257d {
        while (true) {
            int iM79687w = c23254a.m79687w();
            if (iM79687w == 0) {
                return this;
            }
            if (iM79687w == 10) {
                this.ubixRequestId = c23254a.m79686v();
            } else if (iM79687w == 18) {
                int iM79807a = C23261h.m79807a(c23254a, 18);
                C23241a[] c23241aArr = this.ubixAds;
                int length = c23241aArr == null ? 0 : c23241aArr.length;
                int i = iM79807a + length;
                C23241a[] c23241aArr2 = new C23241a[i];
                if (length != 0) {
                    System.arraycopy(c23241aArr, 0, c23241aArr2, 0, length);
                }
                while (length < i - 1) {
                    C23241a c23241a = new C23241a();
                    c23241aArr2[length] = c23241a;
                    c23254a.m79658a(c23241a);
                    c23254a.m79687w();
                    length++;
                }
                C23241a c23241a2 = new C23241a();
                c23241aArr2[length] = c23241a2;
                c23254a.m79658a(c23241a2);
                this.ubixAds = c23241aArr2;
            } else if (iM79687w == 24) {
                this.ubixProcessingTimeMs = c23254a.m79676l();
            } else if (iM79687w == 32) {
                this.ubixStatusCode = c23254a.m79676l();
            } else if (iM79687w == 40) {
                this.ubixExpirationTimestamp = c23254a.m79676l();
            } else if (iM79687w == 50) {
                this.ubixExt = c23254a.m79686v();
            } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                return this;
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public void writeTo(C23255b c23255b) throws C23255b.a {
        if (!this.ubixRequestId.equals("")) {
            c23255b.m79746b(1, this.ubixRequestId);
        }
        C23241a[] c23241aArr = this.ubixAds;
        if (c23241aArr != null && c23241aArr.length > 0) {
            int i = 0;
            while (true) {
                C23241a[] c23241aArr2 = this.ubixAds;
                if (i >= c23241aArr2.length) {
                    break;
                }
                C23241a c23241a = c23241aArr2[i];
                if (c23241a != null) {
                    c23255b.m79756d(2, c23241a);
                }
                i++;
            }
        }
        long j = this.ubixProcessingTimeMs;
        if (j != 0) {
            c23255b.m79760g(3, j);
        }
        long j2 = this.ubixStatusCode;
        if (j2 != 0) {
            c23255b.m79760g(4, j2);
        }
        long j3 = this.ubixExpirationTimestamp;
        if (j3 != 0) {
            c23255b.m79760g(5, j3);
        }
        if (!this.ubixExt.equals("")) {
            c23255b.m79746b(6, this.ubixExt);
        }
        super.writeTo(c23255b);
    }
}
