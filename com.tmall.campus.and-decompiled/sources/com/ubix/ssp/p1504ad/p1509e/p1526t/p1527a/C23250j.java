package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.j */
/* JADX INFO: loaded from: classes7.dex */
public final class C23250j extends AbstractC23259f {
    private static volatile C23250j[] _emptyArray;
    public String ubixDealId;
    public long ubixFloorCpm;
    public int ubixType;

    public C23250j() {
        clear();
    }

    public static C23250j[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23250j[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23250j parseFrom(C23254a c23254a) {
        return new C23250j().mergeFrom(c23254a);
    }

    public static C23250j parseFrom(byte[] bArr) {
        return (C23250j) AbstractC23259f.mergeFrom(new C23250j(), bArr);
    }

    public C23250j clear() {
        this.ubixType = 0;
        this.ubixDealId = "";
        this.ubixFloorCpm = 0L;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i = this.ubixType;
        if (i != 0) {
            iComputeSerializedSize += C23255b.m79720c(1, i);
        }
        if (!this.ubixDealId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(2, this.ubixDealId);
        }
        long j = this.ubixFloorCpm;
        return j != 0 ? iComputeSerializedSize + C23255b.m79729e(3, j) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23250j mergeFrom(C23254a c23254a) throws C23257d {
        while (true) {
            int iM79687w = c23254a.m79687w();
            if (iM79687w == 0) {
                return this;
            }
            if (iM79687w == 8) {
                this.ubixType = c23254a.m79675k();
            } else if (iM79687w == 18) {
                this.ubixDealId = c23254a.m79686v();
            } else if (iM79687w == 24) {
                this.ubixFloorCpm = c23254a.m79689y();
            } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                return this;
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public void writeTo(C23255b c23255b) throws C23255b.a {
        int i = this.ubixType;
        if (i != 0) {
            c23255b.m79764i(1, i);
        }
        if (!this.ubixDealId.equals("")) {
            c23255b.m79746b(2, this.ubixDealId);
        }
        long j = this.ubixFloorCpm;
        if (j != 0) {
            c23255b.m79769j(3, j);
        }
        super.writeTo(c23255b);
    }
}
