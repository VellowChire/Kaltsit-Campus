package com.ubix.ssp.p1504ad.p1509e.p1526t.p1528b;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.b.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C23253b extends AbstractC23259f {
    private static volatile C23253b[] _emptyArray;
    public String ubixTxAndroidId;
    public String ubixTxAppId;
    public String ubixTxAppVersion;
    public String ubixTxClientId;
    public String ubixTxDeviceBrand;
    public String ubixTxDeviceModel;
    public int ubixTxEnv;
    public C23252a[] ubixTxEvents;
    public String ubixTxIdfa;
    public String ubixTxIdfv;
    public String ubixTxOaid;
    public String ubixTxOsType;
    public String ubixTxOsVersion;
    public String ubixTxPackageName;
    public String ubixTxSdkVersion;
    public long ubixTxUploadTime;

    public C23253b() {
        clear();
    }

    public static C23253b[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23253b[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23253b parseFrom(C23254a c23254a) {
        return new C23253b().mergeFrom(c23254a);
    }

    public static C23253b parseFrom(byte[] bArr) {
        return (C23253b) AbstractC23259f.mergeFrom(new C23253b(), bArr);
    }

    public C23253b clear() {
        this.ubixTxClientId = "";
        this.ubixTxAppId = "";
        this.ubixTxUploadTime = 0L;
        this.ubixTxEnv = 0;
        this.ubixTxOsType = "";
        this.ubixTxOsVersion = "";
        this.ubixTxSdkVersion = "";
        this.ubixTxAppVersion = "";
        this.ubixTxDeviceBrand = "";
        this.ubixTxDeviceModel = "";
        this.ubixTxPackageName = "";
        this.ubixTxEvents = C23252a.emptyArray();
        this.ubixTxIdfa = "";
        this.ubixTxIdfv = "";
        this.ubixTxOaid = "";
        this.ubixTxAndroidId = "";
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.ubixTxClientId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(1, this.ubixTxClientId);
        }
        if (!this.ubixTxAppId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(2, this.ubixTxAppId);
        }
        long j = this.ubixTxUploadTime;
        if (j != 0) {
            iComputeSerializedSize += C23255b.m79714b(3, j);
        }
        int i = this.ubixTxEnv;
        if (i != 0) {
            iComputeSerializedSize += C23255b.m79720c(4, i);
        }
        if (!this.ubixTxOsType.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(5, this.ubixTxOsType);
        }
        if (!this.ubixTxOsVersion.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(6, this.ubixTxOsVersion);
        }
        if (!this.ubixTxSdkVersion.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(7, this.ubixTxSdkVersion);
        }
        if (!this.ubixTxAppVersion.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(8, this.ubixTxAppVersion);
        }
        if (!this.ubixTxDeviceBrand.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(9, this.ubixTxDeviceBrand);
        }
        if (!this.ubixTxDeviceModel.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(10, this.ubixTxDeviceModel);
        }
        if (!this.ubixTxPackageName.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(11, this.ubixTxPackageName);
        }
        C23252a[] c23252aArr = this.ubixTxEvents;
        if (c23252aArr != null && c23252aArr.length > 0) {
            int i2 = 0;
            while (true) {
                C23252a[] c23252aArr2 = this.ubixTxEvents;
                if (i2 >= c23252aArr2.length) {
                    break;
                }
                C23252a c23252a = c23252aArr2[i2];
                if (c23252a != null) {
                    iComputeSerializedSize += C23255b.m79715b(12, c23252a);
                }
                i2++;
            }
        }
        if (!this.ubixTxIdfa.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(13, this.ubixTxIdfa);
        }
        if (!this.ubixTxIdfv.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(14, this.ubixTxIdfv);
        }
        if (!this.ubixTxOaid.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(15, this.ubixTxOaid);
        }
        return !this.ubixTxAndroidId.equals("") ? iComputeSerializedSize + C23255b.m79699a(16, this.ubixTxAndroidId) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23253b mergeFrom(C23254a c23254a) throws C23257d {
        while (true) {
            int iM79687w = c23254a.m79687w();
            switch (iM79687w) {
                case 0:
                    return this;
                case 10:
                    this.ubixTxClientId = c23254a.m79686v();
                    break;
                case 18:
                    this.ubixTxAppId = c23254a.m79686v();
                    break;
                case 24:
                    this.ubixTxUploadTime = c23254a.m79676l();
                    break;
                case 32:
                    this.ubixTxEnv = c23254a.m79675k();
                    break;
                case 42:
                    this.ubixTxOsType = c23254a.m79686v();
                    break;
                case 50:
                    this.ubixTxOsVersion = c23254a.m79686v();
                    break;
                case 58:
                    this.ubixTxSdkVersion = c23254a.m79686v();
                    break;
                case 66:
                    this.ubixTxAppVersion = c23254a.m79686v();
                    break;
                case 74:
                    this.ubixTxDeviceBrand = c23254a.m79686v();
                    break;
                case 82:
                    this.ubixTxDeviceModel = c23254a.m79686v();
                    break;
                case 90:
                    this.ubixTxPackageName = c23254a.m79686v();
                    break;
                case 98:
                    int iM79807a = C23261h.m79807a(c23254a, 98);
                    C23252a[] c23252aArr = this.ubixTxEvents;
                    int length = c23252aArr == null ? 0 : c23252aArr.length;
                    int i = iM79807a + length;
                    C23252a[] c23252aArr2 = new C23252a[i];
                    if (length != 0) {
                        System.arraycopy(c23252aArr, 0, c23252aArr2, 0, length);
                    }
                    while (length < i - 1) {
                        C23252a c23252a = new C23252a();
                        c23252aArr2[length] = c23252a;
                        c23254a.m79658a(c23252a);
                        c23254a.m79687w();
                        length++;
                    }
                    C23252a c23252a2 = new C23252a();
                    c23252aArr2[length] = c23252a2;
                    c23254a.m79658a(c23252a2);
                    this.ubixTxEvents = c23252aArr2;
                    break;
                case 106:
                    this.ubixTxIdfa = c23254a.m79686v();
                    break;
                case 114:
                    this.ubixTxIdfv = c23254a.m79686v();
                    break;
                case 122:
                    this.ubixTxOaid = c23254a.m79686v();
                    break;
                case 130:
                    this.ubixTxAndroidId = c23254a.m79686v();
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
        if (!this.ubixTxClientId.equals("")) {
            c23255b.m79746b(1, this.ubixTxClientId);
        }
        if (!this.ubixTxAppId.equals("")) {
            c23255b.m79746b(2, this.ubixTxAppId);
        }
        long j = this.ubixTxUploadTime;
        if (j != 0) {
            c23255b.m79760g(3, j);
        }
        int i = this.ubixTxEnv;
        if (i != 0) {
            c23255b.m79764i(4, i);
        }
        if (!this.ubixTxOsType.equals("")) {
            c23255b.m79746b(5, this.ubixTxOsType);
        }
        if (!this.ubixTxOsVersion.equals("")) {
            c23255b.m79746b(6, this.ubixTxOsVersion);
        }
        if (!this.ubixTxSdkVersion.equals("")) {
            c23255b.m79746b(7, this.ubixTxSdkVersion);
        }
        if (!this.ubixTxAppVersion.equals("")) {
            c23255b.m79746b(8, this.ubixTxAppVersion);
        }
        if (!this.ubixTxDeviceBrand.equals("")) {
            c23255b.m79746b(9, this.ubixTxDeviceBrand);
        }
        if (!this.ubixTxDeviceModel.equals("")) {
            c23255b.m79746b(10, this.ubixTxDeviceModel);
        }
        if (!this.ubixTxPackageName.equals("")) {
            c23255b.m79746b(11, this.ubixTxPackageName);
        }
        C23252a[] c23252aArr = this.ubixTxEvents;
        if (c23252aArr != null && c23252aArr.length > 0) {
            int i2 = 0;
            while (true) {
                C23252a[] c23252aArr2 = this.ubixTxEvents;
                if (i2 >= c23252aArr2.length) {
                    break;
                }
                C23252a c23252a = c23252aArr2[i2];
                if (c23252a != null) {
                    c23255b.m79756d(12, c23252a);
                }
                i2++;
            }
        }
        if (!this.ubixTxIdfa.equals("")) {
            c23255b.m79746b(13, this.ubixTxIdfa);
        }
        if (!this.ubixTxIdfv.equals("")) {
            c23255b.m79746b(14, this.ubixTxIdfv);
        }
        if (!this.ubixTxOaid.equals("")) {
            c23255b.m79746b(15, this.ubixTxOaid);
        }
        if (!this.ubixTxAndroidId.equals("")) {
            c23255b.m79746b(16, this.ubixTxAndroidId);
        }
        super.writeTo(c23255b);
    }
}
