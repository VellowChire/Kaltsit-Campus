package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.c */
/* JADX INFO: loaded from: classes7.dex */
public final class C23243c extends AbstractC23259f {
    private static volatile C23243c[] _emptyArray;
    public String ubixAppId;
    public String ubixAppTargetVersion;
    public String[] ubixCategory;
    public a ubixGeo;
    public String ubixInstallTime;
    public boolean ubixIsPaidApp;
    public String ubixName;
    public String ubixPackageName;
    public String ubixPubAppId;
    public String ubixPublisherId;
    public String ubixVersion;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.c$a */
    public static final class a extends AbstractC23259f {
        private static volatile a[] _emptyArray;
        public String ubixCityCode;
        public String ubixCountryCode;
        public String ubixDistrictCode;
        public double ubixLatitude;
        public String ubixLocalTzName;
        public double ubixLongitude;
        public String ubixProvinceCode;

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
            this.ubixLatitude = 0.0d;
            this.ubixLongitude = 0.0d;
            this.ubixLocalTzName = "";
            this.ubixCityCode = "";
            this.ubixProvinceCode = "";
            this.ubixDistrictCode = "";
            this.ubixCountryCode = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (Double.doubleToLongBits(this.ubixLatitude) != Double.doubleToLongBits(0.0d)) {
                iComputeSerializedSize += C23255b.m79693a(1, this.ubixLatitude);
            }
            if (Double.doubleToLongBits(this.ubixLongitude) != Double.doubleToLongBits(0.0d)) {
                iComputeSerializedSize += C23255b.m79693a(2, this.ubixLongitude);
            }
            if (!this.ubixLocalTzName.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(3, this.ubixLocalTzName);
            }
            if (!this.ubixCityCode.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(4, this.ubixCityCode);
            }
            if (!this.ubixProvinceCode.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(5, this.ubixProvinceCode);
            }
            if (!this.ubixDistrictCode.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(6, this.ubixDistrictCode);
            }
            return !this.ubixCountryCode.equals("") ? iComputeSerializedSize + C23255b.m79699a(7, this.ubixCountryCode) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public a mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 9) {
                    this.ubixLatitude = c23254a.m79666f();
                } else if (iM79687w == 17) {
                    this.ubixLongitude = c23254a.m79666f();
                } else if (iM79687w == 26) {
                    this.ubixLocalTzName = c23254a.m79686v();
                } else if (iM79687w == 34) {
                    this.ubixCityCode = c23254a.m79686v();
                } else if (iM79687w == 42) {
                    this.ubixProvinceCode = c23254a.m79686v();
                } else if (iM79687w == 50) {
                    this.ubixDistrictCode = c23254a.m79686v();
                } else if (iM79687w == 58) {
                    this.ubixCountryCode = c23254a.m79686v();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            if (Double.doubleToLongBits(this.ubixLatitude) != Double.doubleToLongBits(0.0d)) {
                c23255b.m79743b(1, this.ubixLatitude);
            }
            if (Double.doubleToLongBits(this.ubixLongitude) != Double.doubleToLongBits(0.0d)) {
                c23255b.m79743b(2, this.ubixLongitude);
            }
            if (!this.ubixLocalTzName.equals("")) {
                c23255b.m79746b(3, this.ubixLocalTzName);
            }
            if (!this.ubixCityCode.equals("")) {
                c23255b.m79746b(4, this.ubixCityCode);
            }
            if (!this.ubixProvinceCode.equals("")) {
                c23255b.m79746b(5, this.ubixProvinceCode);
            }
            if (!this.ubixDistrictCode.equals("")) {
                c23255b.m79746b(6, this.ubixDistrictCode);
            }
            if (!this.ubixCountryCode.equals("")) {
                c23255b.m79746b(7, this.ubixCountryCode);
            }
            super.writeTo(c23255b);
        }
    }

    public C23243c() {
        clear();
    }

    public static C23243c[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23243c[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23243c parseFrom(C23254a c23254a) {
        return new C23243c().mergeFrom(c23254a);
    }

    public static C23243c parseFrom(byte[] bArr) {
        return (C23243c) AbstractC23259f.mergeFrom(new C23243c(), bArr);
    }

    public C23243c clear() {
        this.ubixAppId = "";
        this.ubixName = "";
        this.ubixPackageName = "";
        this.ubixVersion = "";
        this.ubixGeo = null;
        this.ubixIsPaidApp = false;
        this.ubixPublisherId = "";
        this.ubixCategory = C23261h.f72587f;
        this.ubixPubAppId = "";
        this.ubixInstallTime = "";
        this.ubixAppTargetVersion = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.ubixAppId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(1, this.ubixAppId);
        }
        if (!this.ubixName.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(2, this.ubixName);
        }
        if (!this.ubixPackageName.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(3, this.ubixPackageName);
        }
        if (!this.ubixVersion.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(4, this.ubixVersion);
        }
        a aVar = this.ubixGeo;
        if (aVar != null) {
            iComputeSerializedSize += C23255b.m79715b(5, aVar);
        }
        boolean z = this.ubixIsPaidApp;
        if (z) {
            iComputeSerializedSize += C23255b.m79700a(6, z);
        }
        if (!this.ubixPublisherId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(7, this.ubixPublisherId);
        }
        String[] strArr = this.ubixCategory;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            int iM79707a = 0;
            int i2 = 0;
            while (true) {
                String[] strArr2 = this.ubixCategory;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    i2++;
                    iM79707a += C23255b.m79707a(str);
                }
                i++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a + i2;
        }
        if (!this.ubixPubAppId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(9, this.ubixPubAppId);
        }
        if (!this.ubixInstallTime.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(10, this.ubixInstallTime);
        }
        return !this.ubixAppTargetVersion.equals("") ? iComputeSerializedSize + C23255b.m79699a(11, this.ubixAppTargetVersion) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23243c mergeFrom(C23254a c23254a) throws C23257d {
        while (true) {
            int iM79687w = c23254a.m79687w();
            switch (iM79687w) {
                case 0:
                    return this;
                case 10:
                    this.ubixAppId = c23254a.m79686v();
                    break;
                case 18:
                    this.ubixName = c23254a.m79686v();
                    break;
                case 26:
                    this.ubixPackageName = c23254a.m79686v();
                    break;
                case 34:
                    this.ubixVersion = c23254a.m79686v();
                    break;
                case 42:
                    if (this.ubixGeo == null) {
                        this.ubixGeo = new a();
                    }
                    c23254a.m79658a(this.ubixGeo);
                    break;
                case 48:
                    this.ubixIsPaidApp = c23254a.m79663d();
                    break;
                case 58:
                    this.ubixPublisherId = c23254a.m79686v();
                    break;
                case 66:
                    int iM79807a = C23261h.m79807a(c23254a, 66);
                    String[] strArr = this.ubixCategory;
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
                    this.ubixCategory = strArr2;
                    break;
                case 74:
                    this.ubixPubAppId = c23254a.m79686v();
                    break;
                case 82:
                    this.ubixInstallTime = c23254a.m79686v();
                    break;
                case 90:
                    this.ubixAppTargetVersion = c23254a.m79686v();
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
        if (!this.ubixAppId.equals("")) {
            c23255b.m79746b(1, this.ubixAppId);
        }
        if (!this.ubixName.equals("")) {
            c23255b.m79746b(2, this.ubixName);
        }
        if (!this.ubixPackageName.equals("")) {
            c23255b.m79746b(3, this.ubixPackageName);
        }
        if (!this.ubixVersion.equals("")) {
            c23255b.m79746b(4, this.ubixVersion);
        }
        a aVar = this.ubixGeo;
        if (aVar != null) {
            c23255b.m79756d(5, aVar);
        }
        boolean z = this.ubixIsPaidApp;
        if (z) {
            c23255b.m79747b(6, z);
        }
        if (!this.ubixPublisherId.equals("")) {
            c23255b.m79746b(7, this.ubixPublisherId);
        }
        String[] strArr = this.ubixCategory;
        if (strArr != null && strArr.length > 0) {
            int i = 0;
            while (true) {
                String[] strArr2 = this.ubixCategory;
                if (i >= strArr2.length) {
                    break;
                }
                String str = strArr2[i];
                if (str != null) {
                    c23255b.m79746b(8, str);
                }
                i++;
            }
        }
        if (!this.ubixPubAppId.equals("")) {
            c23255b.m79746b(9, this.ubixPubAppId);
        }
        if (!this.ubixInstallTime.equals("")) {
            c23255b.m79746b(10, this.ubixInstallTime);
        }
        if (!this.ubixAppTargetVersion.equals("")) {
            c23255b.m79746b(11, this.ubixAppTargetVersion);
        }
        super.writeTo(c23255b);
    }
}
