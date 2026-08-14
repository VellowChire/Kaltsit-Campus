package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.i */
/* JADX INFO: loaded from: classes7.dex */
public final class C23249i extends AbstractC23259f {
    private static volatile C23249i[] _emptyArray;
    public int ubixHeight;
    public String ubixRatio;
    public int ubixWidth;

    public C23249i() {
        clear();
    }

    public static C23249i[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23249i[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23249i parseFrom(C23254a c23254a) {
        return new C23249i().mergeFrom(c23254a);
    }

    public static C23249i parseFrom(byte[] bArr) {
        return (C23249i) AbstractC23259f.mergeFrom(new C23249i(), bArr);
    }

    public C23249i clear() {
        this.ubixWidth = 0;
        this.ubixHeight = 0;
        this.ubixRatio = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i = this.ubixWidth;
        if (i != 0) {
            iComputeSerializedSize += C23255b.m79732f(1, i);
        }
        int i2 = this.ubixHeight;
        if (i2 != 0) {
            iComputeSerializedSize += C23255b.m79732f(2, i2);
        }
        return !this.ubixRatio.equals("") ? iComputeSerializedSize + C23255b.m79699a(3, this.ubixRatio) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23249i mergeFrom(C23254a c23254a) throws C23257d {
        while (true) {
            int iM79687w = c23254a.m79687w();
            if (iM79687w == 0) {
                return this;
            }
            if (iM79687w == 8) {
                this.ubixWidth = c23254a.m79688x();
            } else if (iM79687w == 16) {
                this.ubixHeight = c23254a.m79688x();
            } else if (iM79687w == 26) {
                this.ubixRatio = c23254a.m79686v();
            } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                return this;
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public void writeTo(C23255b c23255b) throws C23255b.a {
        int i = this.ubixWidth;
        if (i != 0) {
            c23255b.m79778m(1, i);
        }
        int i2 = this.ubixHeight;
        if (i2 != 0) {
            c23255b.m79778m(2, i2);
        }
        if (!this.ubixRatio.equals("")) {
            c23255b.m79746b(3, this.ubixRatio);
        }
        super.writeTo(c23255b);
    }
}
