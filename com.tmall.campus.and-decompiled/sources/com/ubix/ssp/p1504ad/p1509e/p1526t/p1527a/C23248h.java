package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.h */
/* JADX INFO: loaded from: classes7.dex */
public final class C23248h extends AbstractC23259f {
    private static volatile C23248h[] _emptyArray;
    public a ubixSearchContext;
    public b ubixVideoContext;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.h$a */
    public static final class a extends AbstractC23259f {
        private static volatile a[] _emptyArray;
        public String ubixSearchKeyword;

        public a() {
            clear();
        }

        public static a[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (C23256c.f72580c) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new a[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public static a parseFrom(C23254a c23254a) {
            return new a().mergeFrom(c23254a);
        }

        public static a parseFrom(byte[] bArr) {
            return (a) AbstractC23259f.mergeFrom(new a(), bArr);
        }

        public a clear() {
            this.ubixSearchKeyword = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            return !this.ubixSearchKeyword.equals("") ? iComputeSerializedSize + C23255b.m79699a(1, this.ubixSearchKeyword) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public a mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 10) {
                    this.ubixSearchKeyword = c23254a.m79686v();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            if (!this.ubixSearchKeyword.equals("")) {
                c23255b.m79746b(1, this.ubixSearchKeyword);
            }
            super.writeTo(c23255b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.h$b */
    public static final class b extends AbstractC23259f {
        private static volatile b[] _emptyArray;
        public String ubixAreaId;
        public String ubixAreaName;
        public String ubixCategory;
        public float ubixDuration;
        public String ubixName;
        public String ubixPublishYear;
        public String ubixTheme;
        public String ubixType;
        public String ubixUrl;

        public b() {
            clear();
        }

        public static b[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (C23256c.f72580c) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new b[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public static b parseFrom(C23254a c23254a) {
            return new b().mergeFrom(c23254a);
        }

        public static b parseFrom(byte[] bArr) {
            return (b) AbstractC23259f.mergeFrom(new b(), bArr);
        }

        public b clear() {
            this.ubixName = "";
            this.ubixUrl = "";
            this.ubixAreaId = "";
            this.ubixAreaName = "";
            this.ubixPublishYear = "";
            this.ubixDuration = 0.0f;
            this.ubixType = "";
            this.ubixCategory = "";
            this.ubixTheme = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.ubixName.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(1, this.ubixName);
            }
            if (!this.ubixUrl.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(2, this.ubixUrl);
            }
            if (!this.ubixAreaId.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(3, this.ubixAreaId);
            }
            if (!this.ubixAreaName.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(4, this.ubixAreaName);
            }
            if (!this.ubixPublishYear.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(5, this.ubixPublishYear);
            }
            if (Float.floatToIntBits(this.ubixDuration) != Float.floatToIntBits(0.0f)) {
                iComputeSerializedSize += C23255b.m79694a(6, this.ubixDuration);
            }
            if (!this.ubixType.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(7, this.ubixType);
            }
            if (!this.ubixCategory.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(8, this.ubixCategory);
            }
            return !this.ubixTheme.equals("") ? iComputeSerializedSize + C23255b.m79699a(9, this.ubixTheme) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public b mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 10) {
                    this.ubixName = c23254a.m79686v();
                } else if (iM79687w == 18) {
                    this.ubixUrl = c23254a.m79686v();
                } else if (iM79687w == 26) {
                    this.ubixAreaId = c23254a.m79686v();
                } else if (iM79687w == 34) {
                    this.ubixAreaName = c23254a.m79686v();
                } else if (iM79687w == 42) {
                    this.ubixPublishYear = c23254a.m79686v();
                } else if (iM79687w == 53) {
                    this.ubixDuration = c23254a.m79674j();
                } else if (iM79687w == 58) {
                    this.ubixType = c23254a.m79686v();
                } else if (iM79687w == 66) {
                    this.ubixCategory = c23254a.m79686v();
                } else if (iM79687w == 74) {
                    this.ubixTheme = c23254a.m79686v();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            if (!this.ubixName.equals("")) {
                c23255b.m79746b(1, this.ubixName);
            }
            if (!this.ubixUrl.equals("")) {
                c23255b.m79746b(2, this.ubixUrl);
            }
            if (!this.ubixAreaId.equals("")) {
                c23255b.m79746b(3, this.ubixAreaId);
            }
            if (!this.ubixAreaName.equals("")) {
                c23255b.m79746b(4, this.ubixAreaName);
            }
            if (!this.ubixPublishYear.equals("")) {
                c23255b.m79746b(5, this.ubixPublishYear);
            }
            if (Float.floatToIntBits(this.ubixDuration) != Float.floatToIntBits(0.0f)) {
                c23255b.m79744b(6, this.ubixDuration);
            }
            if (!this.ubixType.equals("")) {
                c23255b.m79746b(7, this.ubixType);
            }
            if (!this.ubixCategory.equals("")) {
                c23255b.m79746b(8, this.ubixCategory);
            }
            if (!this.ubixTheme.equals("")) {
                c23255b.m79746b(9, this.ubixTheme);
            }
            super.writeTo(c23255b);
        }
    }

    public C23248h() {
        clear();
    }

    public static C23248h[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23248h[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23248h parseFrom(C23254a c23254a) {
        return new C23248h().mergeFrom(c23254a);
    }

    public static C23248h parseFrom(byte[] bArr) {
        return (C23248h) AbstractC23259f.mergeFrom(new C23248h(), bArr);
    }

    public C23248h clear() {
        this.ubixVideoContext = null;
        this.ubixSearchContext = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        b bVar = this.ubixVideoContext;
        if (bVar != null) {
            iComputeSerializedSize += C23255b.m79715b(1, bVar);
        }
        a aVar = this.ubixSearchContext;
        return aVar != null ? iComputeSerializedSize + C23255b.m79715b(2, aVar) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23248h mergeFrom(C23254a c23254a) throws C23257d {
        AbstractC23259f abstractC23259f;
        while (true) {
            int iM79687w = c23254a.m79687w();
            if (iM79687w == 0) {
                return this;
            }
            if (iM79687w == 10) {
                if (this.ubixVideoContext == null) {
                    this.ubixVideoContext = new b();
                }
                abstractC23259f = this.ubixVideoContext;
            } else if (iM79687w == 18) {
                if (this.ubixSearchContext == null) {
                    this.ubixSearchContext = new a();
                }
                abstractC23259f = this.ubixSearchContext;
            } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                return this;
            }
            c23254a.m79658a(abstractC23259f);
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public void writeTo(C23255b c23255b) throws C23255b.a {
        b bVar = this.ubixVideoContext;
        if (bVar != null) {
            c23255b.m79756d(1, bVar);
        }
        a aVar = this.ubixSearchContext;
        if (aVar != null) {
            c23255b.m79756d(2, aVar);
        }
        super.writeTo(c23255b);
    }
}
