package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.f */
/* JADX INFO: loaded from: classes7.dex */
public final class C23246f extends AbstractC23259f {
    private static volatile C23246f[] _emptyArray;
    public a[] ubixAppPopupInfo;
    public int ubixAuthStatus;
    public int ubixBatteryPower;
    public c ubixCaidInfo;
    public int ubixCarrierCode;
    public String ubixCarrierType;
    public int ubixConnType;
    public String ubixCountryCode;
    public int ubixCpuNum;
    public String ubixCustomOsName;
    public String ubixCustomOsVersion;
    public float ubixDensity;
    public String ubixDeviceName;
    public int ubixDeviceType;
    public b ubixDid;
    public long ubixDiskCapacity;
    public float ubixDpi;
    public String ubixHuaweiVerCodeOfAg;
    public String ubixHuaweiVerCodeOfHms;
    public String ubixHwMachine;
    public String ubixHwModel;
    public boolean ubixIsDebugMode;
    public String ubixLanguage;
    public String ubixMbTime;
    public long ubixMemCapacity;
    public String ubixModel;
    public int ubixOrientation;
    public int ubixOsType;
    public String ubixOsVersion;
    public String[] ubixSchemaList;
    public C23249i ubixScreenSize;
    public int ubixSimStatus;
    public String ubixStartupTime;
    public String[] ubixTagList;
    public String ubixTimeZone;
    public String[] ubixUntagList;
    public String ubixVendor;
    public String ubixVivoStoreVer;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.f$a */
    public static final class a extends AbstractC23259f {
        private static volatile a[] _emptyArray;
        public int ubixIsPopup;
        public String ubixTagId;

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
            this.ubixTagId = "";
            this.ubixIsPopup = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.ubixTagId.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(1, this.ubixTagId);
            }
            int i = this.ubixIsPopup;
            return i != 0 ? iComputeSerializedSize + C23255b.m79720c(2, i) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public a mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 10) {
                    this.ubixTagId = c23254a.m79686v();
                } else if (iM79687w == 16) {
                    this.ubixIsPopup = c23254a.m79675k();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            if (!this.ubixTagId.equals("")) {
                c23255b.m79746b(1, this.ubixTagId);
            }
            int i = this.ubixIsPopup;
            if (i != 0) {
                c23255b.m79764i(2, i);
            }
            super.writeTo(c23255b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.f$b */
    public static final class b extends AbstractC23259f {
        private static volatile b[] _emptyArray;
        public String ubixAndroidId;
        public String ubixAndroidIdMd5;
        public String ubixId;
        public String ubixIdfa;
        public String ubixIdfamd5;
        public String ubixIdfv;
        public String ubixImei;
        public String ubixImeiMd5;
        public String ubixImsi;
        public String ubixMac;
        public String ubixMacMd5;
        public String ubixOaid;
        public String ubixOaidMd5;
        public String ubixSsid;
        public String ubixWifiMac;
        public String ubixWifiMacMd5;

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
            this.ubixId = "";
            this.ubixIdfa = "";
            this.ubixIdfv = "";
            this.ubixImei = "";
            this.ubixImeiMd5 = "";
            this.ubixAndroidId = "";
            this.ubixOaid = "";
            this.ubixMac = "";
            this.ubixWifiMac = "";
            this.ubixSsid = "";
            this.ubixImsi = "";
            this.ubixIdfamd5 = "";
            this.ubixAndroidIdMd5 = "";
            this.ubixMacMd5 = "";
            this.ubixOaidMd5 = "";
            this.ubixWifiMacMd5 = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.ubixId.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(1, this.ubixId);
            }
            if (!this.ubixIdfa.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(2, this.ubixIdfa);
            }
            if (!this.ubixIdfv.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(3, this.ubixIdfv);
            }
            if (!this.ubixImei.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(4, this.ubixImei);
            }
            if (!this.ubixImeiMd5.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(5, this.ubixImeiMd5);
            }
            if (!this.ubixAndroidId.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(6, this.ubixAndroidId);
            }
            if (!this.ubixOaid.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(7, this.ubixOaid);
            }
            if (!this.ubixMac.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(8, this.ubixMac);
            }
            if (!this.ubixWifiMac.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(9, this.ubixWifiMac);
            }
            if (!this.ubixSsid.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(10, this.ubixSsid);
            }
            if (!this.ubixImsi.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(11, this.ubixImsi);
            }
            if (!this.ubixIdfamd5.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(12, this.ubixIdfamd5);
            }
            if (!this.ubixAndroidIdMd5.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(14, this.ubixAndroidIdMd5);
            }
            if (!this.ubixMacMd5.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(15, this.ubixMacMd5);
            }
            if (!this.ubixOaidMd5.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(16, this.ubixOaidMd5);
            }
            return !this.ubixWifiMacMd5.equals("") ? iComputeSerializedSize + C23255b.m79699a(17, this.ubixWifiMacMd5) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public b mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                switch (iM79687w) {
                    case 0:
                        return this;
                    case 10:
                        this.ubixId = c23254a.m79686v();
                        break;
                    case 18:
                        this.ubixIdfa = c23254a.m79686v();
                        break;
                    case 26:
                        this.ubixIdfv = c23254a.m79686v();
                        break;
                    case 34:
                        this.ubixImei = c23254a.m79686v();
                        break;
                    case 42:
                        this.ubixImeiMd5 = c23254a.m79686v();
                        break;
                    case 50:
                        this.ubixAndroidId = c23254a.m79686v();
                        break;
                    case 58:
                        this.ubixOaid = c23254a.m79686v();
                        break;
                    case 66:
                        this.ubixMac = c23254a.m79686v();
                        break;
                    case 74:
                        this.ubixWifiMac = c23254a.m79686v();
                        break;
                    case 82:
                        this.ubixSsid = c23254a.m79686v();
                        break;
                    case 90:
                        this.ubixImsi = c23254a.m79686v();
                        break;
                    case 98:
                        this.ubixIdfamd5 = c23254a.m79686v();
                        break;
                    case 114:
                        this.ubixAndroidIdMd5 = c23254a.m79686v();
                        break;
                    case 122:
                        this.ubixMacMd5 = c23254a.m79686v();
                        break;
                    case 130:
                        this.ubixOaidMd5 = c23254a.m79686v();
                        break;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                        this.ubixWifiMacMd5 = c23254a.m79686v();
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
            if (!this.ubixId.equals("")) {
                c23255b.m79746b(1, this.ubixId);
            }
            if (!this.ubixIdfa.equals("")) {
                c23255b.m79746b(2, this.ubixIdfa);
            }
            if (!this.ubixIdfv.equals("")) {
                c23255b.m79746b(3, this.ubixIdfv);
            }
            if (!this.ubixImei.equals("")) {
                c23255b.m79746b(4, this.ubixImei);
            }
            if (!this.ubixImeiMd5.equals("")) {
                c23255b.m79746b(5, this.ubixImeiMd5);
            }
            if (!this.ubixAndroidId.equals("")) {
                c23255b.m79746b(6, this.ubixAndroidId);
            }
            if (!this.ubixOaid.equals("")) {
                c23255b.m79746b(7, this.ubixOaid);
            }
            if (!this.ubixMac.equals("")) {
                c23255b.m79746b(8, this.ubixMac);
            }
            if (!this.ubixWifiMac.equals("")) {
                c23255b.m79746b(9, this.ubixWifiMac);
            }
            if (!this.ubixSsid.equals("")) {
                c23255b.m79746b(10, this.ubixSsid);
            }
            if (!this.ubixImsi.equals("")) {
                c23255b.m79746b(11, this.ubixImsi);
            }
            if (!this.ubixIdfamd5.equals("")) {
                c23255b.m79746b(12, this.ubixIdfamd5);
            }
            if (!this.ubixAndroidIdMd5.equals("")) {
                c23255b.m79746b(14, this.ubixAndroidIdMd5);
            }
            if (!this.ubixMacMd5.equals("")) {
                c23255b.m79746b(15, this.ubixMacMd5);
            }
            if (!this.ubixOaidMd5.equals("")) {
                c23255b.m79746b(16, this.ubixOaidMd5);
            }
            if (!this.ubixWifiMacMd5.equals("")) {
                c23255b.m79746b(17, this.ubixWifiMacMd5);
            }
            super.writeTo(c23255b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.f$c */
    public static final class c extends AbstractC23259f {
        private static volatile c[] _emptyArray;
        public String ubixBirthTime;
        public long ubixDiskCapacity;
        public String ubixMbTime;
        public long ubixMemCapacity;
        public String ubixMntId;
        public String ubixModel;
        public String ubixStartupTime;

        public c() {
            clear();
        }

        public static c[] emptyArray() {
            if (_emptyArray == null) {
                synchronized (C23256c.f72580c) {
                    try {
                        if (_emptyArray == null) {
                            _emptyArray = new c[0];
                        }
                    } finally {
                    }
                }
            }
            return _emptyArray;
        }

        public static c parseFrom(C23254a c23254a) {
            return new c().mergeFrom(c23254a);
        }

        public static c parseFrom(byte[] bArr) {
            return (c) AbstractC23259f.mergeFrom(new c(), bArr);
        }

        public c clear() {
            this.ubixMbTime = "";
            this.ubixStartupTime = "";
            this.ubixDiskCapacity = 0L;
            this.ubixMemCapacity = 0L;
            this.ubixBirthTime = "";
            this.ubixModel = "";
            this.ubixMntId = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.ubixMbTime.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(1, this.ubixMbTime);
            }
            if (!this.ubixStartupTime.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(2, this.ubixStartupTime);
            }
            long j = this.ubixDiskCapacity;
            if (j != 0) {
                iComputeSerializedSize += C23255b.m79714b(3, j);
            }
            long j2 = this.ubixMemCapacity;
            if (j2 != 0) {
                iComputeSerializedSize += C23255b.m79714b(4, j2);
            }
            if (!this.ubixBirthTime.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(5, this.ubixBirthTime);
            }
            if (!this.ubixModel.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(6, this.ubixModel);
            }
            return !this.ubixMntId.equals("") ? iComputeSerializedSize + C23255b.m79699a(7, this.ubixMntId) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public c mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 10) {
                    this.ubixMbTime = c23254a.m79686v();
                } else if (iM79687w == 18) {
                    this.ubixStartupTime = c23254a.m79686v();
                } else if (iM79687w == 24) {
                    this.ubixDiskCapacity = c23254a.m79676l();
                } else if (iM79687w == 32) {
                    this.ubixMemCapacity = c23254a.m79676l();
                } else if (iM79687w == 42) {
                    this.ubixBirthTime = c23254a.m79686v();
                } else if (iM79687w == 50) {
                    this.ubixModel = c23254a.m79686v();
                } else if (iM79687w == 58) {
                    this.ubixMntId = c23254a.m79686v();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            if (!this.ubixMbTime.equals("")) {
                c23255b.m79746b(1, this.ubixMbTime);
            }
            if (!this.ubixStartupTime.equals("")) {
                c23255b.m79746b(2, this.ubixStartupTime);
            }
            long j = this.ubixDiskCapacity;
            if (j != 0) {
                c23255b.m79760g(3, j);
            }
            long j2 = this.ubixMemCapacity;
            if (j2 != 0) {
                c23255b.m79760g(4, j2);
            }
            if (!this.ubixBirthTime.equals("")) {
                c23255b.m79746b(5, this.ubixBirthTime);
            }
            if (!this.ubixModel.equals("")) {
                c23255b.m79746b(6, this.ubixModel);
            }
            if (!this.ubixMntId.equals("")) {
                c23255b.m79746b(7, this.ubixMntId);
            }
            super.writeTo(c23255b);
        }
    }

    public C23246f() {
        clear();
    }

    public static C23246f[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23246f[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23246f parseFrom(C23254a c23254a) {
        return new C23246f().mergeFrom(c23254a);
    }

    public static C23246f parseFrom(byte[] bArr) {
        return (C23246f) AbstractC23259f.mergeFrom(new C23246f(), bArr);
    }

    public C23246f clear() {
        this.ubixDid = null;
        this.ubixDeviceType = 0;
        this.ubixOsType = 0;
        this.ubixOsVersion = "";
        this.ubixVendor = "";
        this.ubixModel = "";
        this.ubixHwModel = "";
        this.ubixHwMachine = "";
        this.ubixLanguage = "";
        this.ubixConnType = 0;
        this.ubixScreenSize = null;
        this.ubixDpi = 0.0f;
        this.ubixDeviceName = "";
        this.ubixOrientation = 0;
        this.ubixCarrierType = "";
        this.ubixCarrierCode = 0;
        this.ubixStartupTime = "";
        this.ubixMbTime = "";
        this.ubixCpuNum = 0;
        this.ubixDiskCapacity = 0L;
        this.ubixMemCapacity = 0L;
        this.ubixAuthStatus = 0;
        this.ubixBatteryPower = 0;
        this.ubixVivoStoreVer = "";
        this.ubixHuaweiVerCodeOfHms = "";
        this.ubixHuaweiVerCodeOfAg = "";
        String[] strArr = C23261h.f72587f;
        this.ubixSchemaList = strArr;
        this.ubixTimeZone = "";
        this.ubixCountryCode = "";
        this.ubixCaidInfo = null;
        this.ubixTagList = strArr;
        this.ubixUntagList = strArr;
        this.ubixDensity = 0.0f;
        this.ubixCustomOsName = "";
        this.ubixCustomOsVersion = "";
        this.ubixAppPopupInfo = a.emptyArray();
        this.ubixSimStatus = 0;
        this.ubixIsDebugMode = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        b bVar = this.ubixDid;
        if (bVar != null) {
            iComputeSerializedSize += C23255b.m79715b(1, bVar);
        }
        int i = this.ubixDeviceType;
        if (i != 0) {
            iComputeSerializedSize += C23255b.m79720c(2, i);
        }
        int i2 = this.ubixOsType;
        if (i2 != 0) {
            iComputeSerializedSize += C23255b.m79720c(3, i2);
        }
        if (!this.ubixOsVersion.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(4, this.ubixOsVersion);
        }
        if (!this.ubixVendor.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(5, this.ubixVendor);
        }
        if (!this.ubixModel.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(6, this.ubixModel);
        }
        if (!this.ubixHwModel.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(7, this.ubixHwModel);
        }
        if (!this.ubixHwMachine.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(8, this.ubixHwMachine);
        }
        if (!this.ubixLanguage.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(9, this.ubixLanguage);
        }
        int i3 = this.ubixConnType;
        if (i3 != 0) {
            iComputeSerializedSize += C23255b.m79720c(10, i3);
        }
        C23249i c23249i = this.ubixScreenSize;
        if (c23249i != null) {
            iComputeSerializedSize += C23255b.m79715b(11, c23249i);
        }
        if (Float.floatToIntBits(this.ubixDpi) != Float.floatToIntBits(0.0f)) {
            iComputeSerializedSize += C23255b.m79694a(12, this.ubixDpi);
        }
        if (!this.ubixDeviceName.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(13, this.ubixDeviceName);
        }
        int i4 = this.ubixOrientation;
        if (i4 != 0) {
            iComputeSerializedSize += C23255b.m79720c(14, i4);
        }
        if (!this.ubixCarrierType.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(15, this.ubixCarrierType);
        }
        int i5 = this.ubixCarrierCode;
        if (i5 != 0) {
            iComputeSerializedSize += C23255b.m79720c(16, i5);
        }
        if (!this.ubixStartupTime.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(18, this.ubixStartupTime);
        }
        if (!this.ubixMbTime.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(19, this.ubixMbTime);
        }
        int i6 = this.ubixCpuNum;
        if (i6 != 0) {
            iComputeSerializedSize += C23255b.m79720c(20, i6);
        }
        long j = this.ubixDiskCapacity;
        if (j != 0) {
            iComputeSerializedSize += C23255b.m79714b(21, j);
        }
        long j2 = this.ubixMemCapacity;
        if (j2 != 0) {
            iComputeSerializedSize += C23255b.m79714b(22, j2);
        }
        int i7 = this.ubixAuthStatus;
        if (i7 != 0) {
            iComputeSerializedSize += C23255b.m79720c(23, i7);
        }
        int i8 = this.ubixBatteryPower;
        if (i8 != 0) {
            iComputeSerializedSize += C23255b.m79720c(24, i8);
        }
        if (!this.ubixVivoStoreVer.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(25, this.ubixVivoStoreVer);
        }
        if (!this.ubixHuaweiVerCodeOfHms.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(26, this.ubixHuaweiVerCodeOfHms);
        }
        if (!this.ubixHuaweiVerCodeOfAg.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(27, this.ubixHuaweiVerCodeOfAg);
        }
        String[] strArr = this.ubixSchemaList;
        int i9 = 0;
        if (strArr != null && strArr.length > 0) {
            int i10 = 0;
            int iM79707a = 0;
            int i11 = 0;
            while (true) {
                String[] strArr2 = this.ubixSchemaList;
                if (i10 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i10];
                if (str != null) {
                    i11++;
                    iM79707a += C23255b.m79707a(str);
                }
                i10++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a + (i11 * 2);
        }
        if (!this.ubixTimeZone.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(29, this.ubixTimeZone);
        }
        if (!this.ubixCountryCode.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(30, this.ubixCountryCode);
        }
        c cVar = this.ubixCaidInfo;
        if (cVar != null) {
            iComputeSerializedSize += C23255b.m79715b(31, cVar);
        }
        String[] strArr3 = this.ubixTagList;
        if (strArr3 != null && strArr3.length > 0) {
            int i12 = 0;
            int iM79707a2 = 0;
            int i13 = 0;
            while (true) {
                String[] strArr4 = this.ubixTagList;
                if (i12 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i12];
                if (str2 != null) {
                    i13++;
                    iM79707a2 += C23255b.m79707a(str2);
                }
                i12++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a2 + (i13 * 2);
        }
        String[] strArr5 = this.ubixUntagList;
        if (strArr5 != null && strArr5.length > 0) {
            int i14 = 0;
            int iM79707a3 = 0;
            int i15 = 0;
            while (true) {
                String[] strArr6 = this.ubixUntagList;
                if (i14 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i14];
                if (str3 != null) {
                    i15++;
                    iM79707a3 += C23255b.m79707a(str3);
                }
                i14++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a3 + (i15 * 2);
        }
        if (Float.floatToIntBits(this.ubixDensity) != Float.floatToIntBits(0.0f)) {
            iComputeSerializedSize += C23255b.m79694a(34, this.ubixDensity);
        }
        if (!this.ubixCustomOsName.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(35, this.ubixCustomOsName);
        }
        if (!this.ubixCustomOsVersion.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(36, this.ubixCustomOsVersion);
        }
        a[] aVarArr = this.ubixAppPopupInfo;
        if (aVarArr != null && aVarArr.length > 0) {
            while (true) {
                a[] aVarArr2 = this.ubixAppPopupInfo;
                if (i9 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i9];
                if (aVar != null) {
                    iComputeSerializedSize += C23255b.m79715b(37, aVar);
                }
                i9++;
            }
        }
        int i16 = this.ubixSimStatus;
        if (i16 != 0) {
            iComputeSerializedSize += C23255b.m79720c(38, i16);
        }
        boolean z = this.ubixIsDebugMode;
        return z ? iComputeSerializedSize + C23255b.m79700a(39, z) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23246f mergeFrom(C23254a c23254a) throws C23257d {
        AbstractC23259f abstractC23259f;
        while (true) {
            int iM79687w = c23254a.m79687w();
            switch (iM79687w) {
                case 0:
                    return this;
                case 10:
                    if (this.ubixDid == null) {
                        this.ubixDid = new b();
                    }
                    abstractC23259f = this.ubixDid;
                    break;
                case 16:
                    this.ubixDeviceType = c23254a.m79675k();
                    continue;
                case 24:
                    this.ubixOsType = c23254a.m79675k();
                    continue;
                case 34:
                    this.ubixOsVersion = c23254a.m79686v();
                    continue;
                case 42:
                    this.ubixVendor = c23254a.m79686v();
                    continue;
                case 50:
                    this.ubixModel = c23254a.m79686v();
                    continue;
                case 58:
                    this.ubixHwModel = c23254a.m79686v();
                    continue;
                case 66:
                    this.ubixHwMachine = c23254a.m79686v();
                    continue;
                case 74:
                    this.ubixLanguage = c23254a.m79686v();
                    continue;
                case 80:
                    this.ubixConnType = c23254a.m79675k();
                    continue;
                case 90:
                    if (this.ubixScreenSize == null) {
                        this.ubixScreenSize = new C23249i();
                    }
                    abstractC23259f = this.ubixScreenSize;
                    break;
                case 101:
                    this.ubixDpi = c23254a.m79674j();
                    continue;
                case 106:
                    this.ubixDeviceName = c23254a.m79686v();
                    continue;
                case 112:
                    this.ubixOrientation = c23254a.m79675k();
                    continue;
                case 122:
                    this.ubixCarrierType = c23254a.m79686v();
                    continue;
                case 128:
                    this.ubixCarrierCode = c23254a.m79675k();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK /* 146 */:
                    this.ubixStartupTime = c23254a.m79686v();
                    continue;
                case 154:
                    this.ubixMbTime = c23254a.m79686v();
                    continue;
                case 160:
                    this.ubixCpuNum = c23254a.m79675k();
                    continue;
                case 168:
                    this.ubixDiskCapacity = c23254a.m79676l();
                    continue;
                case 176:
                    this.ubixMemCapacity = c23254a.m79676l();
                    continue;
                case 184:
                    this.ubixAuthStatus = c23254a.m79675k();
                    continue;
                case 192:
                    this.ubixBatteryPower = c23254a.m79675k();
                    continue;
                case 202:
                    this.ubixVivoStoreVer = c23254a.m79686v();
                    continue;
                case 210:
                    this.ubixHuaweiVerCodeOfHms = c23254a.m79686v();
                    continue;
                case 218:
                    this.ubixHuaweiVerCodeOfAg = c23254a.m79686v();
                    continue;
                case 226:
                    int iM79807a = C23261h.m79807a(c23254a, 226);
                    String[] strArr = this.ubixSchemaList;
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
                    this.ubixSchemaList = strArr2;
                    continue;
                case 234:
                    this.ubixTimeZone = c23254a.m79686v();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE /* 242 */:
                    this.ubixCountryCode = c23254a.m79686v();
                    continue;
                case 250:
                    if (this.ubixCaidInfo == null) {
                        this.ubixCaidInfo = new c();
                    }
                    abstractC23259f = this.ubixCaidInfo;
                    break;
                case 258:
                    int iM79807a2 = C23261h.m79807a(c23254a, 258);
                    String[] strArr3 = this.ubixTagList;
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
                    this.ubixTagList = strArr4;
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_PACKET_TIME /* 266 */:
                    int iM79807a3 = C23261h.m79807a(c23254a, MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_FIRST_PACKET_TIME);
                    String[] strArr5 = this.ubixUntagList;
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
                    this.ubixUntagList = strArr6;
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_READ_MODE /* 277 */:
                    this.ubixDensity = c23254a.m79674j();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_GET_LOW_UI_FPS /* 282 */:
                    this.ubixCustomOsName = c23254a.m79686v();
                    continue;
                case 290:
                    this.ubixCustomOsVersion = c23254a.m79686v();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX /* 298 */:
                    int iM79807a4 = C23261h.m79807a(c23254a, MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX);
                    a[] aVarArr = this.ubixAppPopupInfo;
                    int length4 = aVarArr == null ? 0 : aVarArr.length;
                    int i4 = iM79807a4 + length4;
                    a[] aVarArr2 = new a[i4];
                    if (length4 != 0) {
                        System.arraycopy(aVarArr, 0, aVarArr2, 0, length4);
                    }
                    while (length4 < i4 - 1) {
                        a aVar = new a();
                        aVarArr2[length4] = aVar;
                        c23254a.m79658a(aVar);
                        c23254a.m79687w();
                        length4++;
                    }
                    a aVar2 = new a();
                    aVarArr2[length4] = aVar2;
                    c23254a.m79658a(aVar2);
                    this.ubixAppPopupInfo = aVarArr2;
                    continue;
                case 304:
                    this.ubixSimStatus = c23254a.m79675k();
                    continue;
                case 312:
                    this.ubixIsDebugMode = c23254a.m79663d();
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
        b bVar = this.ubixDid;
        if (bVar != null) {
            c23255b.m79756d(1, bVar);
        }
        int i = this.ubixDeviceType;
        if (i != 0) {
            c23255b.m79764i(2, i);
        }
        int i2 = this.ubixOsType;
        if (i2 != 0) {
            c23255b.m79764i(3, i2);
        }
        if (!this.ubixOsVersion.equals("")) {
            c23255b.m79746b(4, this.ubixOsVersion);
        }
        if (!this.ubixVendor.equals("")) {
            c23255b.m79746b(5, this.ubixVendor);
        }
        if (!this.ubixModel.equals("")) {
            c23255b.m79746b(6, this.ubixModel);
        }
        if (!this.ubixHwModel.equals("")) {
            c23255b.m79746b(7, this.ubixHwModel);
        }
        if (!this.ubixHwMachine.equals("")) {
            c23255b.m79746b(8, this.ubixHwMachine);
        }
        if (!this.ubixLanguage.equals("")) {
            c23255b.m79746b(9, this.ubixLanguage);
        }
        int i3 = this.ubixConnType;
        if (i3 != 0) {
            c23255b.m79764i(10, i3);
        }
        C23249i c23249i = this.ubixScreenSize;
        if (c23249i != null) {
            c23255b.m79756d(11, c23249i);
        }
        if (Float.floatToIntBits(this.ubixDpi) != Float.floatToIntBits(0.0f)) {
            c23255b.m79744b(12, this.ubixDpi);
        }
        if (!this.ubixDeviceName.equals("")) {
            c23255b.m79746b(13, this.ubixDeviceName);
        }
        int i4 = this.ubixOrientation;
        if (i4 != 0) {
            c23255b.m79764i(14, i4);
        }
        if (!this.ubixCarrierType.equals("")) {
            c23255b.m79746b(15, this.ubixCarrierType);
        }
        int i5 = this.ubixCarrierCode;
        if (i5 != 0) {
            c23255b.m79764i(16, i5);
        }
        if (!this.ubixStartupTime.equals("")) {
            c23255b.m79746b(18, this.ubixStartupTime);
        }
        if (!this.ubixMbTime.equals("")) {
            c23255b.m79746b(19, this.ubixMbTime);
        }
        int i6 = this.ubixCpuNum;
        if (i6 != 0) {
            c23255b.m79764i(20, i6);
        }
        long j = this.ubixDiskCapacity;
        if (j != 0) {
            c23255b.m79760g(21, j);
        }
        long j2 = this.ubixMemCapacity;
        if (j2 != 0) {
            c23255b.m79760g(22, j2);
        }
        int i7 = this.ubixAuthStatus;
        if (i7 != 0) {
            c23255b.m79764i(23, i7);
        }
        int i8 = this.ubixBatteryPower;
        if (i8 != 0) {
            c23255b.m79764i(24, i8);
        }
        if (!this.ubixVivoStoreVer.equals("")) {
            c23255b.m79746b(25, this.ubixVivoStoreVer);
        }
        if (!this.ubixHuaweiVerCodeOfHms.equals("")) {
            c23255b.m79746b(26, this.ubixHuaweiVerCodeOfHms);
        }
        if (!this.ubixHuaweiVerCodeOfAg.equals("")) {
            c23255b.m79746b(27, this.ubixHuaweiVerCodeOfAg);
        }
        String[] strArr = this.ubixSchemaList;
        int i9 = 0;
        if (strArr != null && strArr.length > 0) {
            int i10 = 0;
            while (true) {
                String[] strArr2 = this.ubixSchemaList;
                if (i10 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i10];
                if (str != null) {
                    c23255b.m79746b(28, str);
                }
                i10++;
            }
        }
        if (!this.ubixTimeZone.equals("")) {
            c23255b.m79746b(29, this.ubixTimeZone);
        }
        if (!this.ubixCountryCode.equals("")) {
            c23255b.m79746b(30, this.ubixCountryCode);
        }
        c cVar = this.ubixCaidInfo;
        if (cVar != null) {
            c23255b.m79756d(31, cVar);
        }
        String[] strArr3 = this.ubixTagList;
        if (strArr3 != null && strArr3.length > 0) {
            int i11 = 0;
            while (true) {
                String[] strArr4 = this.ubixTagList;
                if (i11 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i11];
                if (str2 != null) {
                    c23255b.m79746b(32, str2);
                }
                i11++;
            }
        }
        String[] strArr5 = this.ubixUntagList;
        if (strArr5 != null && strArr5.length > 0) {
            int i12 = 0;
            while (true) {
                String[] strArr6 = this.ubixUntagList;
                if (i12 >= strArr6.length) {
                    break;
                }
                String str3 = strArr6[i12];
                if (str3 != null) {
                    c23255b.m79746b(33, str3);
                }
                i12++;
            }
        }
        if (Float.floatToIntBits(this.ubixDensity) != Float.floatToIntBits(0.0f)) {
            c23255b.m79744b(34, this.ubixDensity);
        }
        if (!this.ubixCustomOsName.equals("")) {
            c23255b.m79746b(35, this.ubixCustomOsName);
        }
        if (!this.ubixCustomOsVersion.equals("")) {
            c23255b.m79746b(36, this.ubixCustomOsVersion);
        }
        a[] aVarArr = this.ubixAppPopupInfo;
        if (aVarArr != null && aVarArr.length > 0) {
            while (true) {
                a[] aVarArr2 = this.ubixAppPopupInfo;
                if (i9 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i9];
                if (aVar != null) {
                    c23255b.m79756d(37, aVar);
                }
                i9++;
            }
        }
        int i13 = this.ubixSimStatus;
        if (i13 != 0) {
            c23255b.m79764i(38, i13);
        }
        boolean z = this.ubixIsDebugMode;
        if (z) {
            c23255b.m79747b(39, z);
        }
        super.writeTo(c23255b);
    }
}
