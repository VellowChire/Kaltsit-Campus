package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.g */
/* JADX INFO: loaded from: classes7.dex */
public final class C23247g extends AbstractC23259f {
    private static volatile C23247g[] _emptyArray;
    public c[] ubixAnalysisAskList;
    public boolean ubixAnalysisInstallChkEnable;
    public int ubixAnalysisInstallChkInr;
    public c[] ubixAskList;
    public String ubixBannedRequestParams;
    public int ubixBannerMaxRequestTimes;
    public boolean ubixCacheDisabled;
    public a ubixCollectModule;
    public boolean ubixDerestrictOaid;
    public int ubixDeveloperDetect;
    public boolean ubixDeveloperRespond;
    public int ubixDeviceIdChkInr;
    public int ubixDownloadCfmSw;
    public int ubixDpBackupTimeout;
    public int ubixDpBackupType;
    public boolean ubixDpImproveEnable;
    public String[] ubixH5DpBlockList;
    public int ubixH5DpBlockMode;
    public boolean ubixH5DpBlockSwitch;
    public int ubixImpMoniInr;
    public boolean ubixInstallChkEnable;
    public int ubixInstallChkInr;
    public int ubixInstallChkType;
    public int ubixIpChkInr;
    public int ubixIpChkMode;
    public boolean ubixListenPackageInstall;
    public int ubixProbeEnable;
    public b ubixReplaceDomain;
    public int ubixRestrictInteraction;
    public int ubixRestrictPersonalization;
    public int ubixRetryInr;
    public String[] ubixSchemaList;
    public int ubixStatus;
    public String ubixTechExt;
    public String ubixWxAppId;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.g$a */
    public static final class a extends AbstractC23259f {
        private static volatile a[] _emptyArray;
        public int ubixCollectType;
        public String ubixDomain;
        public int ubixEnable;
        public C26305a ubixMode;
        public int ubixStatus;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.g$a$a, reason: collision with other inner class name */
        public static final class C26305a extends AbstractC23259f {
            private static volatile C26305a[] _emptyArray;
            public int ubixCount;
            public int ubixTimes;

            public C26305a() {
                clear();
            }

            public static C26305a[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new C26305a[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static C26305a parseFrom(C23254a c23254a) {
                return new C26305a().mergeFrom(c23254a);
            }

            public static C26305a parseFrom(byte[] bArr) {
                return (C26305a) AbstractC23259f.mergeFrom(new C26305a(), bArr);
            }

            public C26305a clear() {
                this.ubixTimes = 0;
                this.ubixCount = 0;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                int i = this.ubixTimes;
                if (i != 0) {
                    iComputeSerializedSize += C23255b.m79720c(1, i);
                }
                int i2 = this.ubixCount;
                return i2 != 0 ? iComputeSerializedSize + C23255b.m79720c(2, i2) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public C26305a mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 8) {
                        this.ubixTimes = c23254a.m79675k();
                    } else if (iM79687w == 16) {
                        this.ubixCount = c23254a.m79675k();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                int i = this.ubixTimes;
                if (i != 0) {
                    c23255b.m79764i(1, i);
                }
                int i2 = this.ubixCount;
                if (i2 != 0) {
                    c23255b.m79764i(2, i2);
                }
                super.writeTo(c23255b);
            }
        }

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
            this.ubixStatus = 0;
            this.ubixMode = null;
            this.ubixDomain = "";
            this.ubixEnable = 0;
            this.ubixCollectType = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            int i = this.ubixStatus;
            if (i != 0) {
                iComputeSerializedSize += C23255b.m79720c(1, i);
            }
            C26305a c26305a = this.ubixMode;
            if (c26305a != null) {
                iComputeSerializedSize += C23255b.m79715b(2, c26305a);
            }
            if (!this.ubixDomain.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(3, this.ubixDomain);
            }
            int i2 = this.ubixEnable;
            if (i2 != 0) {
                iComputeSerializedSize += C23255b.m79720c(4, i2);
            }
            int i3 = this.ubixCollectType;
            return i3 != 0 ? iComputeSerializedSize + C23255b.m79720c(5, i3) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public a mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 8) {
                    this.ubixStatus = c23254a.m79675k();
                } else if (iM79687w == 18) {
                    if (this.ubixMode == null) {
                        this.ubixMode = new C26305a();
                    }
                    c23254a.m79658a(this.ubixMode);
                } else if (iM79687w == 26) {
                    this.ubixDomain = c23254a.m79686v();
                } else if (iM79687w == 32) {
                    this.ubixEnable = c23254a.m79675k();
                } else if (iM79687w == 40) {
                    this.ubixCollectType = c23254a.m79675k();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            int i = this.ubixStatus;
            if (i != 0) {
                c23255b.m79764i(1, i);
            }
            C26305a c26305a = this.ubixMode;
            if (c26305a != null) {
                c23255b.m79756d(2, c26305a);
            }
            if (!this.ubixDomain.equals("")) {
                c23255b.m79746b(3, this.ubixDomain);
            }
            int i2 = this.ubixEnable;
            if (i2 != 0) {
                c23255b.m79764i(4, i2);
            }
            int i3 = this.ubixCollectType;
            if (i3 != 0) {
                c23255b.m79764i(5, i3);
            }
            super.writeTo(c23255b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.g$b */
    public static final class b extends AbstractC23259f {
        private static volatile b[] _emptyArray;
        public String ubixAdUrl;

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
            this.ubixAdUrl = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            return !this.ubixAdUrl.equals("") ? iComputeSerializedSize + C23255b.m79699a(1, this.ubixAdUrl) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public b mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 10) {
                    this.ubixAdUrl = c23254a.m79686v();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            if (!this.ubixAdUrl.equals("")) {
                c23255b.m79746b(1, this.ubixAdUrl);
            }
            super.writeTo(c23255b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.g$c */
    public static final class c extends AbstractC23259f {
        private static volatile c[] _emptyArray;
        public String ubixAskName;
        public String ubixInstallTag;
        public String ubixNotInstallTag;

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
            this.ubixAskName = "";
            this.ubixInstallTag = "";
            this.ubixNotInstallTag = "";
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.ubixAskName.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(1, this.ubixAskName);
            }
            if (!this.ubixInstallTag.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(2, this.ubixInstallTag);
            }
            return !this.ubixNotInstallTag.equals("") ? iComputeSerializedSize + C23255b.m79699a(3, this.ubixNotInstallTag) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public c mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 10) {
                    this.ubixAskName = c23254a.m79686v();
                } else if (iM79687w == 18) {
                    this.ubixInstallTag = c23254a.m79686v();
                } else if (iM79687w == 26) {
                    this.ubixNotInstallTag = c23254a.m79686v();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            if (!this.ubixAskName.equals("")) {
                c23255b.m79746b(1, this.ubixAskName);
            }
            if (!this.ubixInstallTag.equals("")) {
                c23255b.m79746b(2, this.ubixInstallTag);
            }
            if (!this.ubixNotInstallTag.equals("")) {
                c23255b.m79746b(3, this.ubixNotInstallTag);
            }
            super.writeTo(c23255b);
        }
    }

    public C23247g() {
        clear();
    }

    public static C23247g[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23247g[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23247g parseFrom(C23254a c23254a) {
        return new C23247g().mergeFrom(c23254a);
    }

    public static C23247g parseFrom(byte[] bArr) {
        return (C23247g) AbstractC23259f.mergeFrom(new C23247g(), bArr);
    }

    public C23247g clear() {
        this.ubixStatus = 0;
        this.ubixProbeEnable = 0;
        this.ubixReplaceDomain = null;
        this.ubixCollectModule = null;
        String[] strArr = C23261h.f72587f;
        this.ubixSchemaList = strArr;
        this.ubixDownloadCfmSw = 0;
        this.ubixInstallChkInr = 0;
        this.ubixRetryInr = 0;
        this.ubixCacheDisabled = false;
        this.ubixAnalysisInstallChkEnable = false;
        this.ubixAnalysisAskList = c.emptyArray();
        this.ubixAnalysisInstallChkInr = 0;
        this.ubixInstallChkEnable = false;
        this.ubixAskList = c.emptyArray();
        this.ubixInstallChkType = 0;
        this.ubixDeviceIdChkInr = 0;
        this.ubixWxAppId = "";
        this.ubixDpImproveEnable = false;
        this.ubixRestrictPersonalization = 0;
        this.ubixDerestrictOaid = false;
        this.ubixDeveloperDetect = 0;
        this.ubixDeveloperRespond = false;
        this.ubixIpChkMode = 0;
        this.ubixIpChkInr = 0;
        this.ubixH5DpBlockSwitch = false;
        this.ubixH5DpBlockList = strArr;
        this.ubixListenPackageInstall = false;
        this.ubixBannerMaxRequestTimes = 0;
        this.ubixBannedRequestParams = "";
        this.ubixTechExt = "";
        this.ubixImpMoniInr = 0;
        this.ubixDpBackupType = 0;
        this.ubixDpBackupTimeout = 0;
        this.ubixRestrictInteraction = 0;
        this.ubixH5DpBlockMode = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        int i = this.ubixStatus;
        if (i != 0) {
            iComputeSerializedSize += C23255b.m79720c(1, i);
        }
        int i2 = this.ubixProbeEnable;
        if (i2 != 0) {
            iComputeSerializedSize += C23255b.m79720c(2, i2);
        }
        b bVar = this.ubixReplaceDomain;
        if (bVar != null) {
            iComputeSerializedSize += C23255b.m79715b(3, bVar);
        }
        a aVar = this.ubixCollectModule;
        if (aVar != null) {
            iComputeSerializedSize += C23255b.m79715b(4, aVar);
        }
        String[] strArr = this.ubixSchemaList;
        int i3 = 0;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            int iM79707a = 0;
            int i5 = 0;
            while (true) {
                String[] strArr2 = this.ubixSchemaList;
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
        int i6 = this.ubixDownloadCfmSw;
        if (i6 != 0) {
            iComputeSerializedSize += C23255b.m79720c(6, i6);
        }
        int i7 = this.ubixInstallChkInr;
        if (i7 != 0) {
            iComputeSerializedSize += C23255b.m79720c(7, i7);
        }
        int i8 = this.ubixRetryInr;
        if (i8 != 0) {
            iComputeSerializedSize += C23255b.m79720c(8, i8);
        }
        boolean z = this.ubixCacheDisabled;
        if (z) {
            iComputeSerializedSize += C23255b.m79700a(9, z);
        }
        boolean z2 = this.ubixAnalysisInstallChkEnable;
        if (z2) {
            iComputeSerializedSize += C23255b.m79700a(10, z2);
        }
        c[] cVarArr = this.ubixAnalysisAskList;
        if (cVarArr != null && cVarArr.length > 0) {
            int i9 = 0;
            while (true) {
                c[] cVarArr2 = this.ubixAnalysisAskList;
                if (i9 >= cVarArr2.length) {
                    break;
                }
                c cVar = cVarArr2[i9];
                if (cVar != null) {
                    iComputeSerializedSize += C23255b.m79715b(11, cVar);
                }
                i9++;
            }
        }
        int i10 = this.ubixAnalysisInstallChkInr;
        if (i10 != 0) {
            iComputeSerializedSize += C23255b.m79720c(12, i10);
        }
        boolean z3 = this.ubixInstallChkEnable;
        if (z3) {
            iComputeSerializedSize += C23255b.m79700a(13, z3);
        }
        c[] cVarArr3 = this.ubixAskList;
        if (cVarArr3 != null && cVarArr3.length > 0) {
            int i11 = 0;
            while (true) {
                c[] cVarArr4 = this.ubixAskList;
                if (i11 >= cVarArr4.length) {
                    break;
                }
                c cVar2 = cVarArr4[i11];
                if (cVar2 != null) {
                    iComputeSerializedSize += C23255b.m79715b(14, cVar2);
                }
                i11++;
            }
        }
        int i12 = this.ubixInstallChkType;
        if (i12 != 0) {
            iComputeSerializedSize += C23255b.m79720c(15, i12);
        }
        int i13 = this.ubixDeviceIdChkInr;
        if (i13 != 0) {
            iComputeSerializedSize += C23255b.m79720c(16, i13);
        }
        if (!this.ubixWxAppId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(17, this.ubixWxAppId);
        }
        boolean z4 = this.ubixDpImproveEnable;
        if (z4) {
            iComputeSerializedSize += C23255b.m79700a(18, z4);
        }
        int i14 = this.ubixRestrictPersonalization;
        if (i14 != 0) {
            iComputeSerializedSize += C23255b.m79720c(19, i14);
        }
        boolean z5 = this.ubixDerestrictOaid;
        if (z5) {
            iComputeSerializedSize += C23255b.m79700a(20, z5);
        }
        int i15 = this.ubixDeveloperDetect;
        if (i15 != 0) {
            iComputeSerializedSize += C23255b.m79720c(21, i15);
        }
        boolean z6 = this.ubixDeveloperRespond;
        if (z6) {
            iComputeSerializedSize += C23255b.m79700a(22, z6);
        }
        int i16 = this.ubixIpChkMode;
        if (i16 != 0) {
            iComputeSerializedSize += C23255b.m79720c(23, i16);
        }
        int i17 = this.ubixIpChkInr;
        if (i17 != 0) {
            iComputeSerializedSize += C23255b.m79720c(24, i17);
        }
        boolean z7 = this.ubixH5DpBlockSwitch;
        if (z7) {
            iComputeSerializedSize += C23255b.m79700a(25, z7);
        }
        String[] strArr3 = this.ubixH5DpBlockList;
        if (strArr3 != null && strArr3.length > 0) {
            int iM79707a2 = 0;
            int i18 = 0;
            while (true) {
                String[] strArr4 = this.ubixH5DpBlockList;
                if (i3 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i3];
                if (str2 != null) {
                    i18++;
                    iM79707a2 += C23255b.m79707a(str2);
                }
                i3++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79707a2 + (i18 * 2);
        }
        boolean z8 = this.ubixListenPackageInstall;
        if (z8) {
            iComputeSerializedSize += C23255b.m79700a(27, z8);
        }
        int i19 = this.ubixBannerMaxRequestTimes;
        if (i19 != 0) {
            iComputeSerializedSize += C23255b.m79720c(28, i19);
        }
        if (!this.ubixBannedRequestParams.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(29, this.ubixBannedRequestParams);
        }
        if (!this.ubixTechExt.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(30, this.ubixTechExt);
        }
        int i20 = this.ubixImpMoniInr;
        if (i20 != 0) {
            iComputeSerializedSize += C23255b.m79720c(31, i20);
        }
        int i21 = this.ubixDpBackupType;
        if (i21 != 0) {
            iComputeSerializedSize += C23255b.m79720c(32, i21);
        }
        int i22 = this.ubixDpBackupTimeout;
        if (i22 != 0) {
            iComputeSerializedSize += C23255b.m79720c(33, i22);
        }
        int i23 = this.ubixRestrictInteraction;
        if (i23 != 0) {
            iComputeSerializedSize += C23255b.m79720c(34, i23);
        }
        int i24 = this.ubixH5DpBlockMode;
        return i24 != 0 ? iComputeSerializedSize + C23255b.m79720c(35, i24) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23247g mergeFrom(C23254a c23254a) throws C23257d {
        AbstractC23259f abstractC23259f;
        while (true) {
            int iM79687w = c23254a.m79687w();
            switch (iM79687w) {
                case 0:
                    return this;
                case 8:
                    this.ubixStatus = c23254a.m79675k();
                    continue;
                case 16:
                    this.ubixProbeEnable = c23254a.m79675k();
                    continue;
                case 26:
                    if (this.ubixReplaceDomain == null) {
                        this.ubixReplaceDomain = new b();
                    }
                    abstractC23259f = this.ubixReplaceDomain;
                    break;
                case 34:
                    if (this.ubixCollectModule == null) {
                        this.ubixCollectModule = new a();
                    }
                    abstractC23259f = this.ubixCollectModule;
                    break;
                case 42:
                    int iM79807a = C23261h.m79807a(c23254a, 42);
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
                case 48:
                    this.ubixDownloadCfmSw = c23254a.m79675k();
                    continue;
                case 56:
                    this.ubixInstallChkInr = c23254a.m79675k();
                    continue;
                case 64:
                    this.ubixRetryInr = c23254a.m79675k();
                    continue;
                case 72:
                    this.ubixCacheDisabled = c23254a.m79663d();
                    continue;
                case 80:
                    this.ubixAnalysisInstallChkEnable = c23254a.m79663d();
                    continue;
                case 90:
                    int iM79807a2 = C23261h.m79807a(c23254a, 90);
                    c[] cVarArr = this.ubixAnalysisAskList;
                    int length2 = cVarArr == null ? 0 : cVarArr.length;
                    int i2 = iM79807a2 + length2;
                    c[] cVarArr2 = new c[i2];
                    if (length2 != 0) {
                        System.arraycopy(cVarArr, 0, cVarArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        c cVar = new c();
                        cVarArr2[length2] = cVar;
                        c23254a.m79658a(cVar);
                        c23254a.m79687w();
                        length2++;
                    }
                    c cVar2 = new c();
                    cVarArr2[length2] = cVar2;
                    c23254a.m79658a(cVar2);
                    this.ubixAnalysisAskList = cVarArr2;
                    continue;
                case 96:
                    this.ubixAnalysisInstallChkInr = c23254a.m79675k();
                    continue;
                case 104:
                    this.ubixInstallChkEnable = c23254a.m79663d();
                    continue;
                case 114:
                    int iM79807a3 = C23261h.m79807a(c23254a, 114);
                    c[] cVarArr3 = this.ubixAskList;
                    int length3 = cVarArr3 == null ? 0 : cVarArr3.length;
                    int i3 = iM79807a3 + length3;
                    c[] cVarArr4 = new c[i3];
                    if (length3 != 0) {
                        System.arraycopy(cVarArr3, 0, cVarArr4, 0, length3);
                    }
                    while (length3 < i3 - 1) {
                        c cVar3 = new c();
                        cVarArr4[length3] = cVar3;
                        c23254a.m79658a(cVar3);
                        c23254a.m79687w();
                        length3++;
                    }
                    c cVar4 = new c();
                    cVarArr4[length3] = cVar4;
                    c23254a.m79658a(cVar4);
                    this.ubixAskList = cVarArr4;
                    continue;
                case 120:
                    this.ubixInstallChkType = c23254a.m79675k();
                    continue;
                case 128:
                    this.ubixDeviceIdChkInr = c23254a.m79675k();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                    this.ubixWxAppId = c23254a.m79686v();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                    this.ubixDpImproveEnable = c23254a.m79663d();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF /* 152 */:
                    this.ubixRestrictPersonalization = c23254a.m79675k();
                    continue;
                case 160:
                    this.ubixDerestrictOaid = c23254a.m79663d();
                    continue;
                case 168:
                    this.ubixDeveloperDetect = c23254a.m79675k();
                    continue;
                case 176:
                    this.ubixDeveloperRespond = c23254a.m79663d();
                    continue;
                case 184:
                    this.ubixIpChkMode = c23254a.m79675k();
                    continue;
                case 192:
                    this.ubixIpChkInr = c23254a.m79675k();
                    continue;
                case 200:
                    this.ubixH5DpBlockSwitch = c23254a.m79663d();
                    continue;
                case 210:
                    int iM79807a4 = C23261h.m79807a(c23254a, 210);
                    String[] strArr3 = this.ubixH5DpBlockList;
                    int length4 = strArr3 == null ? 0 : strArr3.length;
                    int i4 = iM79807a4 + length4;
                    String[] strArr4 = new String[i4];
                    if (length4 != 0) {
                        System.arraycopy(strArr3, 0, strArr4, 0, length4);
                    }
                    while (length4 < i4 - 1) {
                        strArr4[length4] = c23254a.m79686v();
                        c23254a.m79687w();
                        length4++;
                    }
                    strArr4[length4] = c23254a.m79686v();
                    this.ubixH5DpBlockList = strArr4;
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIACODEC_DROP_NONREF /* 216 */:
                    this.ubixListenPackageInstall = c23254a.m79663d();
                    continue;
                case 224:
                    this.ubixBannerMaxRequestTimes = c23254a.m79675k();
                    continue;
                case 234:
                    this.ubixBannedRequestParams = c23254a.m79686v();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE /* 242 */:
                    this.ubixTechExt = c23254a.m79686v();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_SEEK_INTERRUPT /* 248 */:
                    this.ubixImpMoniInr = c23254a.m79675k();
                    continue;
                case 256:
                    this.ubixDpBackupType = c23254a.m79675k();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_SAVED_HOST_TIME /* 264 */:
                    this.ubixDpBackupTimeout = c23254a.m79675k();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_HTTP_REQ_FINSIH_TIME /* 272 */:
                    this.ubixRestrictInteraction = c23254a.m79675k();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEOCODEC_PIXEL_ALIGN /* 280 */:
                    this.ubixH5DpBlockMode = c23254a.m79675k();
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
        int i = this.ubixStatus;
        if (i != 0) {
            c23255b.m79764i(1, i);
        }
        int i2 = this.ubixProbeEnable;
        if (i2 != 0) {
            c23255b.m79764i(2, i2);
        }
        b bVar = this.ubixReplaceDomain;
        if (bVar != null) {
            c23255b.m79756d(3, bVar);
        }
        a aVar = this.ubixCollectModule;
        if (aVar != null) {
            c23255b.m79756d(4, aVar);
        }
        String[] strArr = this.ubixSchemaList;
        int i3 = 0;
        if (strArr != null && strArr.length > 0) {
            int i4 = 0;
            while (true) {
                String[] strArr2 = this.ubixSchemaList;
                if (i4 >= strArr2.length) {
                    break;
                }
                String str = strArr2[i4];
                if (str != null) {
                    c23255b.m79746b(5, str);
                }
                i4++;
            }
        }
        int i5 = this.ubixDownloadCfmSw;
        if (i5 != 0) {
            c23255b.m79764i(6, i5);
        }
        int i6 = this.ubixInstallChkInr;
        if (i6 != 0) {
            c23255b.m79764i(7, i6);
        }
        int i7 = this.ubixRetryInr;
        if (i7 != 0) {
            c23255b.m79764i(8, i7);
        }
        boolean z = this.ubixCacheDisabled;
        if (z) {
            c23255b.m79747b(9, z);
        }
        boolean z2 = this.ubixAnalysisInstallChkEnable;
        if (z2) {
            c23255b.m79747b(10, z2);
        }
        c[] cVarArr = this.ubixAnalysisAskList;
        if (cVarArr != null && cVarArr.length > 0) {
            int i8 = 0;
            while (true) {
                c[] cVarArr2 = this.ubixAnalysisAskList;
                if (i8 >= cVarArr2.length) {
                    break;
                }
                c cVar = cVarArr2[i8];
                if (cVar != null) {
                    c23255b.m79756d(11, cVar);
                }
                i8++;
            }
        }
        int i9 = this.ubixAnalysisInstallChkInr;
        if (i9 != 0) {
            c23255b.m79764i(12, i9);
        }
        boolean z3 = this.ubixInstallChkEnable;
        if (z3) {
            c23255b.m79747b(13, z3);
        }
        c[] cVarArr3 = this.ubixAskList;
        if (cVarArr3 != null && cVarArr3.length > 0) {
            int i10 = 0;
            while (true) {
                c[] cVarArr4 = this.ubixAskList;
                if (i10 >= cVarArr4.length) {
                    break;
                }
                c cVar2 = cVarArr4[i10];
                if (cVar2 != null) {
                    c23255b.m79756d(14, cVar2);
                }
                i10++;
            }
        }
        int i11 = this.ubixInstallChkType;
        if (i11 != 0) {
            c23255b.m79764i(15, i11);
        }
        int i12 = this.ubixDeviceIdChkInr;
        if (i12 != 0) {
            c23255b.m79764i(16, i12);
        }
        if (!this.ubixWxAppId.equals("")) {
            c23255b.m79746b(17, this.ubixWxAppId);
        }
        boolean z4 = this.ubixDpImproveEnable;
        if (z4) {
            c23255b.m79747b(18, z4);
        }
        int i13 = this.ubixRestrictPersonalization;
        if (i13 != 0) {
            c23255b.m79764i(19, i13);
        }
        boolean z5 = this.ubixDerestrictOaid;
        if (z5) {
            c23255b.m79747b(20, z5);
        }
        int i14 = this.ubixDeveloperDetect;
        if (i14 != 0) {
            c23255b.m79764i(21, i14);
        }
        boolean z6 = this.ubixDeveloperRespond;
        if (z6) {
            c23255b.m79747b(22, z6);
        }
        int i15 = this.ubixIpChkMode;
        if (i15 != 0) {
            c23255b.m79764i(23, i15);
        }
        int i16 = this.ubixIpChkInr;
        if (i16 != 0) {
            c23255b.m79764i(24, i16);
        }
        boolean z7 = this.ubixH5DpBlockSwitch;
        if (z7) {
            c23255b.m79747b(25, z7);
        }
        String[] strArr3 = this.ubixH5DpBlockList;
        if (strArr3 != null && strArr3.length > 0) {
            while (true) {
                String[] strArr4 = this.ubixH5DpBlockList;
                if (i3 >= strArr4.length) {
                    break;
                }
                String str2 = strArr4[i3];
                if (str2 != null) {
                    c23255b.m79746b(26, str2);
                }
                i3++;
            }
        }
        boolean z8 = this.ubixListenPackageInstall;
        if (z8) {
            c23255b.m79747b(27, z8);
        }
        int i17 = this.ubixBannerMaxRequestTimes;
        if (i17 != 0) {
            c23255b.m79764i(28, i17);
        }
        if (!this.ubixBannedRequestParams.equals("")) {
            c23255b.m79746b(29, this.ubixBannedRequestParams);
        }
        if (!this.ubixTechExt.equals("")) {
            c23255b.m79746b(30, this.ubixTechExt);
        }
        int i18 = this.ubixImpMoniInr;
        if (i18 != 0) {
            c23255b.m79764i(31, i18);
        }
        int i19 = this.ubixDpBackupType;
        if (i19 != 0) {
            c23255b.m79764i(32, i19);
        }
        int i20 = this.ubixDpBackupTimeout;
        if (i20 != 0) {
            c23255b.m79764i(33, i20);
        }
        int i21 = this.ubixRestrictInteraction;
        if (i21 != 0) {
            c23255b.m79764i(34, i21);
        }
        int i22 = this.ubixH5DpBlockMode;
        if (i22 != 0) {
            c23255b.m79764i(35, i22);
        }
        super.writeTo(c23255b);
    }
}
