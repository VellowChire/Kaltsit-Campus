package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C23241a extends AbstractC23259f {
    private static volatile C23241a[] _emptyArray;
    public String ubixAdId;
    public String ubixAdProjectId;
    public long ubixBidPrice;
    public int ubixBidType;
    public a ubixCreative;
    public long ubixExpirationTimestamp;
    public boolean ubixFeedbackSwitch;
    public int ubixSettleType;
    public b ubixStrategy;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a */
    public static final class a extends AbstractC23259f {
        private static volatile a[] _emptyArray;
        public C26304a ubixAdStyle;
        public String ubixAppChannel;
        public String ubixAppDesc;
        public String ubixAppLcpNumber;
        public String ubixAppName;
        public float ubixAppPackageSize;
        public String ubixAppPublisher;
        public long ubixAppSize;
        public String ubixAppSuitableAge;
        public boolean ubixAutoRefreshSw;
        public String ubixBrandName;
        public String ubixButtonText;
        public String ubixCreativeId;
        public int ubixCreativeType;
        public String ubixDealId;
        public String ubixDeeplinkUrl;
        public String ubixDescription;
        public String ubixDownAppVersion;
        public String ubixDownloadUrl;
        public String ubixIcon;
        public b[] ubixImage;
        public int ubixInteractionType;
        public String ubixIntroduceLink;
        public d ubixMacroStrategy;
        public k ubixMp;
        public String ubixPackageName;
        public String ubixPackageTagId;
        public String ubixPermissionLink;
        public String ubixPrivacyLink;
        public f ubixRenderModel;
        public int ubixReplacementType;
        public String ubixSource;
        public h ubixSuperIntents;
        public String ubixTargetUrl;
        public int ubixTargetUrlType;
        public int ubixTemplateId;
        public String ubixTitle;
        public i[] ubixTrackingEvent;
        public String ubixUniversalLink;
        public j ubixVideo;
        public String[] ubixWinNoticeUrl;

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$a, reason: collision with other inner class name */
        public static final class C26304a extends AbstractC23259f {
            private static volatile C26304a[] _emptyArray;
            public e ubixMargin;

            public C26304a() {
                clear();
            }

            public static C26304a[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new C26304a[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static C26304a parseFrom(C23254a c23254a) {
                return new C26304a().mergeFrom(c23254a);
            }

            public static C26304a parseFrom(byte[] bArr) {
                return (C26304a) AbstractC23259f.mergeFrom(new C26304a(), bArr);
            }

            public C26304a clear() {
                this.ubixMargin = null;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                e eVar = this.ubixMargin;
                return eVar != null ? iComputeSerializedSize + C23255b.m79715b(1, eVar) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public C26304a mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 10) {
                        if (this.ubixMargin == null) {
                            this.ubixMargin = new e();
                        }
                        c23254a.m79658a(this.ubixMargin);
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                e eVar = this.ubixMargin;
                if (eVar != null) {
                    c23255b.m79756d(1, eVar);
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$b */
        public static final class b extends AbstractC23259f {
            private static volatile b[] _emptyArray;
            public int ubixHeight;
            public String ubixUrl;
            public int ubixWidth;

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
                this.ubixUrl = "";
                this.ubixWidth = 0;
                this.ubixHeight = 0;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                if (!this.ubixUrl.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(1, this.ubixUrl);
                }
                int i = this.ubixWidth;
                if (i != 0) {
                    iComputeSerializedSize += C23255b.m79732f(2, i);
                }
                int i2 = this.ubixHeight;
                return i2 != 0 ? iComputeSerializedSize + C23255b.m79732f(3, i2) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public b mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 10) {
                        this.ubixUrl = c23254a.m79686v();
                    } else if (iM79687w == 16) {
                        this.ubixWidth = c23254a.m79688x();
                    } else if (iM79687w == 24) {
                        this.ubixHeight = c23254a.m79688x();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                if (!this.ubixUrl.equals("")) {
                    c23255b.m79746b(1, this.ubixUrl);
                }
                int i = this.ubixWidth;
                if (i != 0) {
                    c23255b.m79778m(2, i);
                }
                int i2 = this.ubixHeight;
                if (i2 != 0) {
                    c23255b.m79778m(3, i2);
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$c */
        public static final class c extends AbstractC23259f {
            private static volatile c[] _emptyArray;
            public String ubixKey;
            public int ubixType;
            public String ubixValue;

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
                this.ubixKey = "";
                this.ubixValue = "";
                this.ubixType = 0;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                if (!this.ubixKey.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(1, this.ubixKey);
                }
                if (!this.ubixValue.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(2, this.ubixValue);
                }
                int i = this.ubixType;
                return i != 0 ? iComputeSerializedSize + C23255b.m79720c(3, i) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public c mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 10) {
                        this.ubixKey = c23254a.m79686v();
                    } else if (iM79687w == 18) {
                        this.ubixValue = c23254a.m79686v();
                    } else if (iM79687w == 24) {
                        this.ubixType = c23254a.m79675k();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                if (!this.ubixKey.equals("")) {
                    c23255b.m79746b(1, this.ubixKey);
                }
                if (!this.ubixValue.equals("")) {
                    c23255b.m79746b(2, this.ubixValue);
                }
                int i = this.ubixType;
                if (i != 0) {
                    c23255b.m79764i(3, i);
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$d */
        public static final class d extends AbstractC23259f {
            private static volatile d[] _emptyArray;
            public String ubixAccOffset;
            public int ubixAccTimes;
            public String ubixAngleOffset;
            public String ubixLogicalSize;
            public g ubixSldConfig;

            public d() {
                clear();
            }

            public static d[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new d[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static d parseFrom(C23254a c23254a) {
                return new d().mergeFrom(c23254a);
            }

            public static d parseFrom(byte[] bArr) {
                return (d) AbstractC23259f.mergeFrom(new d(), bArr);
            }

            public d clear() {
                this.ubixSldConfig = null;
                this.ubixLogicalSize = "";
                this.ubixAccOffset = "";
                this.ubixAngleOffset = "";
                this.ubixAccTimes = 0;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                g gVar = this.ubixSldConfig;
                if (gVar != null) {
                    iComputeSerializedSize += C23255b.m79715b(1, gVar);
                }
                if (!this.ubixLogicalSize.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(2, this.ubixLogicalSize);
                }
                if (!this.ubixAccOffset.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(3, this.ubixAccOffset);
                }
                if (!this.ubixAngleOffset.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(4, this.ubixAngleOffset);
                }
                int i = this.ubixAccTimes;
                return i != 0 ? iComputeSerializedSize + C23255b.m79720c(5, i) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public d mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 10) {
                        if (this.ubixSldConfig == null) {
                            this.ubixSldConfig = new g();
                        }
                        c23254a.m79658a(this.ubixSldConfig);
                    } else if (iM79687w == 18) {
                        this.ubixLogicalSize = c23254a.m79686v();
                    } else if (iM79687w == 26) {
                        this.ubixAccOffset = c23254a.m79686v();
                    } else if (iM79687w == 34) {
                        this.ubixAngleOffset = c23254a.m79686v();
                    } else if (iM79687w == 40) {
                        this.ubixAccTimes = c23254a.m79675k();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                g gVar = this.ubixSldConfig;
                if (gVar != null) {
                    c23255b.m79756d(1, gVar);
                }
                if (!this.ubixLogicalSize.equals("")) {
                    c23255b.m79746b(2, this.ubixLogicalSize);
                }
                if (!this.ubixAccOffset.equals("")) {
                    c23255b.m79746b(3, this.ubixAccOffset);
                }
                if (!this.ubixAngleOffset.equals("")) {
                    c23255b.m79746b(4, this.ubixAngleOffset);
                }
                int i = this.ubixAccTimes;
                if (i != 0) {
                    c23255b.m79764i(5, i);
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$e */
        public static final class e extends AbstractC23259f {
            private static volatile e[] _emptyArray;
            public float ubixBottom;
            public float ubixLeft;
            public float ubixRight;
            public float ubixTop;

            public e() {
                clear();
            }

            public static e[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new e[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static e parseFrom(C23254a c23254a) {
                return new e().mergeFrom(c23254a);
            }

            public static e parseFrom(byte[] bArr) {
                return (e) AbstractC23259f.mergeFrom(new e(), bArr);
            }

            public e clear() {
                this.ubixLeft = 0.0f;
                this.ubixTop = 0.0f;
                this.ubixRight = 0.0f;
                this.ubixBottom = 0.0f;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                if (Float.floatToIntBits(this.ubixLeft) != Float.floatToIntBits(0.0f)) {
                    iComputeSerializedSize += C23255b.m79694a(1, this.ubixLeft);
                }
                if (Float.floatToIntBits(this.ubixTop) != Float.floatToIntBits(0.0f)) {
                    iComputeSerializedSize += C23255b.m79694a(2, this.ubixTop);
                }
                if (Float.floatToIntBits(this.ubixRight) != Float.floatToIntBits(0.0f)) {
                    iComputeSerializedSize += C23255b.m79694a(3, this.ubixRight);
                }
                return Float.floatToIntBits(this.ubixBottom) != Float.floatToIntBits(0.0f) ? iComputeSerializedSize + C23255b.m79694a(4, this.ubixBottom) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public e mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 13) {
                        this.ubixLeft = c23254a.m79674j();
                    } else if (iM79687w == 21) {
                        this.ubixTop = c23254a.m79674j();
                    } else if (iM79687w == 29) {
                        this.ubixRight = c23254a.m79674j();
                    } else if (iM79687w == 37) {
                        this.ubixBottom = c23254a.m79674j();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                if (Float.floatToIntBits(this.ubixLeft) != Float.floatToIntBits(0.0f)) {
                    c23255b.m79744b(1, this.ubixLeft);
                }
                if (Float.floatToIntBits(this.ubixTop) != Float.floatToIntBits(0.0f)) {
                    c23255b.m79744b(2, this.ubixTop);
                }
                if (Float.floatToIntBits(this.ubixRight) != Float.floatToIntBits(0.0f)) {
                    c23255b.m79744b(3, this.ubixRight);
                }
                if (Float.floatToIntBits(this.ubixBottom) != Float.floatToIntBits(0.0f)) {
                    c23255b.m79744b(4, this.ubixBottom);
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$f */
        public static final class f extends AbstractC23259f {
            private static volatile f[] _emptyArray;
            public int ubixHorizontalMargin;
            public int ubixIngorePercent;
            public int ubixRenderMode;
            public int ubixVerticalMargin;

            public f() {
                clear();
            }

            public static f[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new f[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static f parseFrom(C23254a c23254a) {
                return new f().mergeFrom(c23254a);
            }

            public static f parseFrom(byte[] bArr) {
                return (f) AbstractC23259f.mergeFrom(new f(), bArr);
            }

            public f clear() {
                this.ubixRenderMode = 0;
                this.ubixIngorePercent = 0;
                this.ubixHorizontalMargin = 0;
                this.ubixVerticalMargin = 0;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                int i = this.ubixRenderMode;
                if (i != 0) {
                    iComputeSerializedSize += C23255b.m79720c(1, i);
                }
                int i2 = this.ubixIngorePercent;
                if (i2 != 0) {
                    iComputeSerializedSize += C23255b.m79720c(2, i2);
                }
                int i3 = this.ubixHorizontalMargin;
                if (i3 != 0) {
                    iComputeSerializedSize += C23255b.m79720c(3, i3);
                }
                int i4 = this.ubixVerticalMargin;
                return i4 != 0 ? iComputeSerializedSize + C23255b.m79720c(4, i4) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public f mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 8) {
                        this.ubixRenderMode = c23254a.m79675k();
                    } else if (iM79687w == 16) {
                        this.ubixIngorePercent = c23254a.m79675k();
                    } else if (iM79687w == 24) {
                        this.ubixHorizontalMargin = c23254a.m79675k();
                    } else if (iM79687w == 32) {
                        this.ubixVerticalMargin = c23254a.m79675k();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                int i = this.ubixRenderMode;
                if (i != 0) {
                    c23255b.m79764i(1, i);
                }
                int i2 = this.ubixIngorePercent;
                if (i2 != 0) {
                    c23255b.m79764i(2, i2);
                }
                int i3 = this.ubixHorizontalMargin;
                if (i3 != 0) {
                    c23255b.m79764i(3, i3);
                }
                int i4 = this.ubixVerticalMargin;
                if (i4 != 0) {
                    c23255b.m79764i(4, i4);
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$g */
        public static final class g extends AbstractC23259f {
            private static volatile g[] _emptyArray;
            public String ubixDefault;
            public String ubixMapping;

            public g() {
                clear();
            }

            public static g[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new g[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static g parseFrom(C23254a c23254a) {
                return new g().mergeFrom(c23254a);
            }

            public static g parseFrom(byte[] bArr) {
                return (g) AbstractC23259f.mergeFrom(new g(), bArr);
            }

            public g clear() {
                this.ubixMapping = "";
                this.ubixDefault = "";
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                if (!this.ubixMapping.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(1, this.ubixMapping);
                }
                return !this.ubixDefault.equals("") ? iComputeSerializedSize + C23255b.m79699a(2, this.ubixDefault) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public g mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 10) {
                        this.ubixMapping = c23254a.m79686v();
                    } else if (iM79687w == 18) {
                        this.ubixDefault = c23254a.m79686v();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                if (!this.ubixMapping.equals("")) {
                    c23255b.m79746b(1, this.ubixMapping);
                }
                if (!this.ubixDefault.equals("")) {
                    c23255b.m79746b(2, this.ubixDefault);
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$h */
        public static final class h extends AbstractC23259f {
            private static volatile h[] _emptyArray;
            public String ubixClassName;
            public c[] ubixIntentExtra;
            public String ubixPackageName;

            public h() {
                clear();
            }

            public static h[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new h[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static h parseFrom(C23254a c23254a) {
                return new h().mergeFrom(c23254a);
            }

            public static h parseFrom(byte[] bArr) {
                return (h) AbstractC23259f.mergeFrom(new h(), bArr);
            }

            public h clear() {
                this.ubixPackageName = "";
                this.ubixClassName = "";
                this.ubixIntentExtra = c.emptyArray();
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                if (!this.ubixPackageName.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(1, this.ubixPackageName);
                }
                if (!this.ubixClassName.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(2, this.ubixClassName);
                }
                c[] cVarArr = this.ubixIntentExtra;
                if (cVarArr != null && cVarArr.length > 0) {
                    int i = 0;
                    while (true) {
                        c[] cVarArr2 = this.ubixIntentExtra;
                        if (i >= cVarArr2.length) {
                            break;
                        }
                        c cVar = cVarArr2[i];
                        if (cVar != null) {
                            iComputeSerializedSize += C23255b.m79715b(3, cVar);
                        }
                        i++;
                    }
                }
                return iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public h mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 10) {
                        this.ubixPackageName = c23254a.m79686v();
                    } else if (iM79687w == 18) {
                        this.ubixClassName = c23254a.m79686v();
                    } else if (iM79687w == 26) {
                        int iM79807a = C23261h.m79807a(c23254a, 26);
                        c[] cVarArr = this.ubixIntentExtra;
                        int length = cVarArr == null ? 0 : cVarArr.length;
                        int i = iM79807a + length;
                        c[] cVarArr2 = new c[i];
                        if (length != 0) {
                            System.arraycopy(cVarArr, 0, cVarArr2, 0, length);
                        }
                        while (length < i - 1) {
                            c cVar = new c();
                            cVarArr2[length] = cVar;
                            c23254a.m79658a(cVar);
                            c23254a.m79687w();
                            length++;
                        }
                        c cVar2 = new c();
                        cVarArr2[length] = cVar2;
                        c23254a.m79658a(cVar2);
                        this.ubixIntentExtra = cVarArr2;
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                if (!this.ubixPackageName.equals("")) {
                    c23255b.m79746b(1, this.ubixPackageName);
                }
                if (!this.ubixClassName.equals("")) {
                    c23255b.m79746b(2, this.ubixClassName);
                }
                c[] cVarArr = this.ubixIntentExtra;
                if (cVarArr != null && cVarArr.length > 0) {
                    int i = 0;
                    while (true) {
                        c[] cVarArr2 = this.ubixIntentExtra;
                        if (i >= cVarArr2.length) {
                            break;
                        }
                        c cVar = cVarArr2[i];
                        if (cVar != null) {
                            c23255b.m79756d(3, cVar);
                        }
                        i++;
                    }
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$i */
        public static final class i extends AbstractC23259f {
            private static volatile i[] _emptyArray;
            public int ubixEvent;
            public String[] ubixUrls;

            public i() {
                clear();
            }

            public static i[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new i[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static i parseFrom(C23254a c23254a) {
                return new i().mergeFrom(c23254a);
            }

            public static i parseFrom(byte[] bArr) {
                return (i) AbstractC23259f.mergeFrom(new i(), bArr);
            }

            public i clear() {
                this.ubixEvent = 0;
                this.ubixUrls = C23261h.f72587f;
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                int i = this.ubixEvent;
                if (i != 0) {
                    iComputeSerializedSize += C23255b.m79720c(1, i);
                }
                String[] strArr = this.ubixUrls;
                if (strArr == null || strArr.length <= 0) {
                    return iComputeSerializedSize;
                }
                int i2 = 0;
                int iM79707a = 0;
                int i3 = 0;
                while (true) {
                    String[] strArr2 = this.ubixUrls;
                    if (i2 >= strArr2.length) {
                        return iComputeSerializedSize + iM79707a + i3;
                    }
                    String str = strArr2[i2];
                    if (str != null) {
                        i3++;
                        iM79707a += C23255b.m79707a(str);
                    }
                    i2++;
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public i mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 8) {
                        this.ubixEvent = c23254a.m79675k();
                    } else if (iM79687w == 18) {
                        int iM79807a = C23261h.m79807a(c23254a, 18);
                        String[] strArr = this.ubixUrls;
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
                        this.ubixUrls = strArr2;
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                int i = this.ubixEvent;
                if (i != 0) {
                    c23255b.m79764i(1, i);
                }
                String[] strArr = this.ubixUrls;
                if (strArr != null && strArr.length > 0) {
                    int i2 = 0;
                    while (true) {
                        String[] strArr2 = this.ubixUrls;
                        if (i2 >= strArr2.length) {
                            break;
                        }
                        String str = strArr2[i2];
                        if (str != null) {
                            c23255b.m79746b(2, str);
                        }
                        i2++;
                    }
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$j */
        public static final class j extends AbstractC23259f {
            private static volatile j[] _emptyArray;
            public int ubixBitrate;
            public String ubixCodingFormat;
            public String ubixCoverImage;
            public float ubixDuration;
            public String ubixFormat;
            public int ubixHeight;
            public float ubixSize;
            public String ubixUrl;
            public int ubixWidth;

            public j() {
                clear();
            }

            public static j[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new j[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static j parseFrom(C23254a c23254a) {
                return new j().mergeFrom(c23254a);
            }

            public static j parseFrom(byte[] bArr) {
                return (j) AbstractC23259f.mergeFrom(new j(), bArr);
            }

            public j clear() {
                this.ubixUrl = "";
                this.ubixCoverImage = "";
                this.ubixDuration = 0.0f;
                this.ubixSize = 0.0f;
                this.ubixWidth = 0;
                this.ubixHeight = 0;
                this.ubixBitrate = 0;
                this.ubixFormat = "";
                this.ubixCodingFormat = "";
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                if (!this.ubixUrl.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(1, this.ubixUrl);
                }
                if (!this.ubixCoverImage.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(2, this.ubixCoverImage);
                }
                if (Float.floatToIntBits(this.ubixDuration) != Float.floatToIntBits(0.0f)) {
                    iComputeSerializedSize += C23255b.m79694a(3, this.ubixDuration);
                }
                if (Float.floatToIntBits(this.ubixSize) != Float.floatToIntBits(0.0f)) {
                    iComputeSerializedSize += C23255b.m79694a(4, this.ubixSize);
                }
                int i = this.ubixWidth;
                if (i != 0) {
                    iComputeSerializedSize += C23255b.m79720c(5, i);
                }
                int i2 = this.ubixHeight;
                if (i2 != 0) {
                    iComputeSerializedSize += C23255b.m79720c(6, i2);
                }
                int i3 = this.ubixBitrate;
                if (i3 != 0) {
                    iComputeSerializedSize += C23255b.m79720c(7, i3);
                }
                if (!this.ubixFormat.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(8, this.ubixFormat);
                }
                return !this.ubixCodingFormat.equals("") ? iComputeSerializedSize + C23255b.m79699a(9, this.ubixCodingFormat) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public j mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 10) {
                        this.ubixUrl = c23254a.m79686v();
                    } else if (iM79687w == 18) {
                        this.ubixCoverImage = c23254a.m79686v();
                    } else if (iM79687w == 29) {
                        this.ubixDuration = c23254a.m79674j();
                    } else if (iM79687w == 37) {
                        this.ubixSize = c23254a.m79674j();
                    } else if (iM79687w == 40) {
                        this.ubixWidth = c23254a.m79675k();
                    } else if (iM79687w == 48) {
                        this.ubixHeight = c23254a.m79675k();
                    } else if (iM79687w == 56) {
                        this.ubixBitrate = c23254a.m79675k();
                    } else if (iM79687w == 66) {
                        this.ubixFormat = c23254a.m79686v();
                    } else if (iM79687w == 74) {
                        this.ubixCodingFormat = c23254a.m79686v();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                if (!this.ubixUrl.equals("")) {
                    c23255b.m79746b(1, this.ubixUrl);
                }
                if (!this.ubixCoverImage.equals("")) {
                    c23255b.m79746b(2, this.ubixCoverImage);
                }
                if (Float.floatToIntBits(this.ubixDuration) != Float.floatToIntBits(0.0f)) {
                    c23255b.m79744b(3, this.ubixDuration);
                }
                if (Float.floatToIntBits(this.ubixSize) != Float.floatToIntBits(0.0f)) {
                    c23255b.m79744b(4, this.ubixSize);
                }
                int i = this.ubixWidth;
                if (i != 0) {
                    c23255b.m79764i(5, i);
                }
                int i2 = this.ubixHeight;
                if (i2 != 0) {
                    c23255b.m79764i(6, i2);
                }
                int i3 = this.ubixBitrate;
                if (i3 != 0) {
                    c23255b.m79764i(7, i3);
                }
                if (!this.ubixFormat.equals("")) {
                    c23255b.m79746b(8, this.ubixFormat);
                }
                if (!this.ubixCodingFormat.equals("")) {
                    c23255b.m79746b(9, this.ubixCodingFormat);
                }
                super.writeTo(c23255b);
            }
        }

        /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$a$k */
        public static final class k extends AbstractC23259f {
            private static volatile k[] _emptyArray;
            public String ubixAppId;
            public String ubixPath;
            public String ubixUsername;

            public k() {
                clear();
            }

            public static k[] emptyArray() {
                if (_emptyArray == null) {
                    synchronized (C23256c.f72580c) {
                        try {
                            if (_emptyArray == null) {
                                _emptyArray = new k[0];
                            }
                        } finally {
                        }
                    }
                }
                return _emptyArray;
            }

            public static k parseFrom(C23254a c23254a) {
                return new k().mergeFrom(c23254a);
            }

            public static k parseFrom(byte[] bArr) {
                return (k) AbstractC23259f.mergeFrom(new k(), bArr);
            }

            public k clear() {
                this.ubixUsername = "";
                this.ubixAppId = "";
                this.ubixPath = "";
                this.cachedSize = -1;
                return this;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public int computeSerializedSize() {
                int iComputeSerializedSize = super.computeSerializedSize();
                if (!this.ubixUsername.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(1, this.ubixUsername);
                }
                if (!this.ubixAppId.equals("")) {
                    iComputeSerializedSize += C23255b.m79699a(2, this.ubixAppId);
                }
                return !this.ubixPath.equals("") ? iComputeSerializedSize + C23255b.m79699a(3, this.ubixPath) : iComputeSerializedSize;
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public k mergeFrom(C23254a c23254a) throws C23257d {
                while (true) {
                    int iM79687w = c23254a.m79687w();
                    if (iM79687w == 0) {
                        return this;
                    }
                    if (iM79687w == 10) {
                        this.ubixUsername = c23254a.m79686v();
                    } else if (iM79687w == 18) {
                        this.ubixAppId = c23254a.m79686v();
                    } else if (iM79687w == 26) {
                        this.ubixPath = c23254a.m79686v();
                    } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                        return this;
                    }
                }
            }

            @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
            public void writeTo(C23255b c23255b) throws C23255b.a {
                if (!this.ubixUsername.equals("")) {
                    c23255b.m79746b(1, this.ubixUsername);
                }
                if (!this.ubixAppId.equals("")) {
                    c23255b.m79746b(2, this.ubixAppId);
                }
                if (!this.ubixPath.equals("")) {
                    c23255b.m79746b(3, this.ubixPath);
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
            this.ubixCreativeId = "";
            this.ubixCreativeType = 0;
            this.ubixInteractionType = 0;
            this.ubixTitle = "";
            this.ubixDescription = "";
            this.ubixAppName = "";
            this.ubixPackageName = "";
            this.ubixIcon = "";
            this.ubixImage = b.emptyArray();
            this.ubixVideo = null;
            this.ubixTargetUrlType = 0;
            this.ubixTargetUrl = "";
            this.ubixDownloadUrl = "";
            this.ubixDeeplinkUrl = "";
            this.ubixTrackingEvent = i.emptyArray();
            this.ubixWinNoticeUrl = C23261h.f72587f;
            this.ubixDealId = "";
            this.ubixTemplateId = 0;
            this.ubixSource = "";
            this.ubixMp = null;
            this.ubixUniversalLink = "";
            this.ubixAppChannel = "";
            this.ubixAppDesc = "";
            this.ubixAppPackageSize = 0.0f;
            this.ubixAppPublisher = "";
            this.ubixDownAppVersion = "";
            this.ubixPrivacyLink = "";
            this.ubixPermissionLink = "";
            this.ubixBrandName = "";
            this.ubixButtonText = "";
            this.ubixIntroduceLink = "";
            this.ubixAppSize = 0L;
            this.ubixAppLcpNumber = "";
            this.ubixAppSuitableAge = "";
            this.ubixPackageTagId = "";
            this.ubixSuperIntents = null;
            this.ubixRenderModel = null;
            this.ubixReplacementType = 0;
            this.ubixAutoRefreshSw = false;
            this.ubixAdStyle = null;
            this.ubixMacroStrategy = null;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.ubixCreativeId.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(1, this.ubixCreativeId);
            }
            int i2 = this.ubixCreativeType;
            if (i2 != 0) {
                iComputeSerializedSize += C23255b.m79720c(2, i2);
            }
            int i3 = this.ubixInteractionType;
            if (i3 != 0) {
                iComputeSerializedSize += C23255b.m79720c(3, i3);
            }
            if (!this.ubixTitle.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(4, this.ubixTitle);
            }
            if (!this.ubixDescription.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(5, this.ubixDescription);
            }
            if (!this.ubixAppName.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(6, this.ubixAppName);
            }
            if (!this.ubixPackageName.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(7, this.ubixPackageName);
            }
            if (!this.ubixIcon.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(8, this.ubixIcon);
            }
            b[] bVarArr = this.ubixImage;
            int i4 = 0;
            if (bVarArr != null && bVarArr.length > 0) {
                int i5 = 0;
                while (true) {
                    b[] bVarArr2 = this.ubixImage;
                    if (i5 >= bVarArr2.length) {
                        break;
                    }
                    b bVar = bVarArr2[i5];
                    if (bVar != null) {
                        iComputeSerializedSize += C23255b.m79715b(9, bVar);
                    }
                    i5++;
                }
            }
            j jVar = this.ubixVideo;
            if (jVar != null) {
                iComputeSerializedSize += C23255b.m79715b(10, jVar);
            }
            int i6 = this.ubixTargetUrlType;
            if (i6 != 0) {
                iComputeSerializedSize += C23255b.m79720c(11, i6);
            }
            if (!this.ubixTargetUrl.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(12, this.ubixTargetUrl);
            }
            if (!this.ubixDownloadUrl.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(13, this.ubixDownloadUrl);
            }
            if (!this.ubixDeeplinkUrl.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(14, this.ubixDeeplinkUrl);
            }
            i[] iVarArr = this.ubixTrackingEvent;
            if (iVarArr != null && iVarArr.length > 0) {
                int i7 = 0;
                while (true) {
                    i[] iVarArr2 = this.ubixTrackingEvent;
                    if (i7 >= iVarArr2.length) {
                        break;
                    }
                    i iVar = iVarArr2[i7];
                    if (iVar != null) {
                        iComputeSerializedSize += C23255b.m79715b(15, iVar);
                    }
                    i7++;
                }
            }
            String[] strArr = this.ubixWinNoticeUrl;
            if (strArr != null && strArr.length > 0) {
                int iM79707a = 0;
                int i8 = 0;
                while (true) {
                    String[] strArr2 = this.ubixWinNoticeUrl;
                    if (i4 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i4];
                    if (str != null) {
                        i8++;
                        iM79707a += C23255b.m79707a(str);
                    }
                    i4++;
                }
                iComputeSerializedSize = iComputeSerializedSize + iM79707a + (i8 * 2);
            }
            if (!this.ubixDealId.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(17, this.ubixDealId);
            }
            int i9 = this.ubixTemplateId;
            if (i9 != 0) {
                iComputeSerializedSize += C23255b.m79720c(18, i9);
            }
            if (!this.ubixSource.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(19, this.ubixSource);
            }
            k kVar = this.ubixMp;
            if (kVar != null) {
                iComputeSerializedSize += C23255b.m79715b(20, kVar);
            }
            if (!this.ubixUniversalLink.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(21, this.ubixUniversalLink);
            }
            if (!this.ubixAppChannel.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(22, this.ubixAppChannel);
            }
            if (!this.ubixAppDesc.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(23, this.ubixAppDesc);
            }
            if (Float.floatToIntBits(this.ubixAppPackageSize) != Float.floatToIntBits(0.0f)) {
                iComputeSerializedSize += C23255b.m79694a(24, this.ubixAppPackageSize);
            }
            if (!this.ubixAppPublisher.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(25, this.ubixAppPublisher);
            }
            if (!this.ubixDownAppVersion.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(26, this.ubixDownAppVersion);
            }
            if (!this.ubixPrivacyLink.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(27, this.ubixPrivacyLink);
            }
            if (!this.ubixPermissionLink.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(28, this.ubixPermissionLink);
            }
            if (!this.ubixBrandName.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(29, this.ubixBrandName);
            }
            if (!this.ubixButtonText.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(30, this.ubixButtonText);
            }
            if (!this.ubixIntroduceLink.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(35, this.ubixIntroduceLink);
            }
            long j2 = this.ubixAppSize;
            if (j2 != 0) {
                iComputeSerializedSize += C23255b.m79714b(36, j2);
            }
            if (!this.ubixAppLcpNumber.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(37, this.ubixAppLcpNumber);
            }
            if (!this.ubixAppSuitableAge.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(38, this.ubixAppSuitableAge);
            }
            if (!this.ubixPackageTagId.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(39, this.ubixPackageTagId);
            }
            h hVar = this.ubixSuperIntents;
            if (hVar != null) {
                iComputeSerializedSize += C23255b.m79715b(40, hVar);
            }
            f fVar = this.ubixRenderModel;
            if (fVar != null) {
                iComputeSerializedSize += C23255b.m79715b(41, fVar);
            }
            int i10 = this.ubixReplacementType;
            if (i10 != 0) {
                iComputeSerializedSize += C23255b.m79720c(42, i10);
            }
            boolean z = this.ubixAutoRefreshSw;
            if (z) {
                iComputeSerializedSize += C23255b.m79700a(43, z);
            }
            C26304a c26304a = this.ubixAdStyle;
            if (c26304a != null) {
                iComputeSerializedSize += C23255b.m79715b(44, c26304a);
            }
            d dVar = this.ubixMacroStrategy;
            return dVar != null ? iComputeSerializedSize + C23255b.m79715b(45, dVar) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public a mergeFrom(C23254a c23254a) throws C23257d {
            AbstractC23259f abstractC23259f;
            while (true) {
                int iM79687w = c23254a.m79687w();
                switch (iM79687w) {
                    case 0:
                        return this;
                    case 10:
                        this.ubixCreativeId = c23254a.m79686v();
                        continue;
                    case 16:
                        this.ubixCreativeType = c23254a.m79675k();
                        continue;
                    case 24:
                        this.ubixInteractionType = c23254a.m79675k();
                        continue;
                    case 34:
                        this.ubixTitle = c23254a.m79686v();
                        continue;
                    case 42:
                        this.ubixDescription = c23254a.m79686v();
                        continue;
                    case 50:
                        this.ubixAppName = c23254a.m79686v();
                        continue;
                    case 58:
                        this.ubixPackageName = c23254a.m79686v();
                        continue;
                    case 66:
                        this.ubixIcon = c23254a.m79686v();
                        continue;
                    case 74:
                        int iM79807a = C23261h.m79807a(c23254a, 74);
                        b[] bVarArr = this.ubixImage;
                        int length = bVarArr == null ? 0 : bVarArr.length;
                        int i2 = iM79807a + length;
                        b[] bVarArr2 = new b[i2];
                        if (length != 0) {
                            System.arraycopy(bVarArr, 0, bVarArr2, 0, length);
                        }
                        while (length < i2 - 1) {
                            b bVar = new b();
                            bVarArr2[length] = bVar;
                            c23254a.m79658a(bVar);
                            c23254a.m79687w();
                            length++;
                        }
                        b bVar2 = new b();
                        bVarArr2[length] = bVar2;
                        c23254a.m79658a(bVar2);
                        this.ubixImage = bVarArr2;
                        continue;
                    case 82:
                        if (this.ubixVideo == null) {
                            this.ubixVideo = new j();
                        }
                        abstractC23259f = this.ubixVideo;
                        break;
                    case 88:
                        this.ubixTargetUrlType = c23254a.m79675k();
                        continue;
                    case 98:
                        this.ubixTargetUrl = c23254a.m79686v();
                        continue;
                    case 106:
                        this.ubixDownloadUrl = c23254a.m79686v();
                        continue;
                    case 114:
                        this.ubixDeeplinkUrl = c23254a.m79686v();
                        continue;
                    case 122:
                        int iM79807a2 = C23261h.m79807a(c23254a, 122);
                        i[] iVarArr = this.ubixTrackingEvent;
                        int length2 = iVarArr == null ? 0 : iVarArr.length;
                        int i3 = iM79807a2 + length2;
                        i[] iVarArr2 = new i[i3];
                        if (length2 != 0) {
                            System.arraycopy(iVarArr, 0, iVarArr2, 0, length2);
                        }
                        while (length2 < i3 - 1) {
                            i iVar = new i();
                            iVarArr2[length2] = iVar;
                            c23254a.m79658a(iVar);
                            c23254a.m79687w();
                            length2++;
                        }
                        i iVar2 = new i();
                        iVarArr2[length2] = iVar2;
                        c23254a.m79658a(iVar2);
                        this.ubixTrackingEvent = iVarArr2;
                        continue;
                    case 130:
                        int iM79807a3 = C23261h.m79807a(c23254a, 130);
                        String[] strArr = this.ubixWinNoticeUrl;
                        int length3 = strArr == null ? 0 : strArr.length;
                        int i4 = iM79807a3 + length3;
                        String[] strArr2 = new String[i4];
                        if (length3 != 0) {
                            System.arraycopy(strArr, 0, strArr2, 0, length3);
                        }
                        while (length3 < i4 - 1) {
                            strArr2[length3] = c23254a.m79686v();
                            c23254a.m79687w();
                            length3++;
                        }
                        strArr2[length3] = c23254a.m79686v();
                        this.ubixWinNoticeUrl = strArr2;
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                        this.ubixDealId = c23254a.m79686v();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                        this.ubixTemplateId = c23254a.m79675k();
                        continue;
                    case 154:
                        this.ubixSource = c23254a.m79686v();
                        continue;
                    case 162:
                        if (this.ubixMp == null) {
                            this.ubixMp = new k();
                        }
                        abstractC23259f = this.ubixMp;
                        break;
                    case 170:
                        this.ubixUniversalLink = c23254a.m79686v();
                        continue;
                    case 178:
                        this.ubixAppChannel = c23254a.m79686v();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEODECODER_FPS /* 186 */:
                        this.ubixAppDesc = c23254a.m79686v();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_ORIGINAL_RETRY /* 197 */:
                        this.ubixAppPackageSize = c23254a.m79674j();
                        continue;
                    case 202:
                        this.ubixAppPublisher = c23254a.m79686v();
                        continue;
                    case 210:
                        this.ubixDownAppVersion = c23254a.m79686v();
                        continue;
                    case 218:
                        this.ubixPrivacyLink = c23254a.m79686v();
                        continue;
                    case 226:
                        this.ubixPermissionLink = c23254a.m79686v();
                        continue;
                    case 234:
                        this.ubixBrandName = c23254a.m79686v();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_FRAG_RANGE /* 242 */:
                        this.ubixButtonText = c23254a.m79686v();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_LOW_UI_FPS /* 282 */:
                        this.ubixIntroduceLink = c23254a.m79686v();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE /* 288 */:
                        this.ubixAppSize = c23254a.m79676l();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_LIVE_START_INDEX /* 298 */:
                        this.ubixAppLcpNumber = c23254a.m79686v();
                        continue;
                    case 306:
                        this.ubixAppSuitableAge = c23254a.m79686v();
                        continue;
                    case 314:
                        this.ubixPackageTagId = c23254a.m79686v();
                        continue;
                    case 322:
                        if (this.ubixSuperIntents == null) {
                            this.ubixSuperIntents = new h();
                        }
                        abstractC23259f = this.ubixSuperIntents;
                        break;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_SET_AVPH_OPEN_VIDEO_FIRST /* 330 */:
                        if (this.ubixRenderModel == null) {
                            this.ubixRenderModel = new f();
                        }
                        abstractC23259f = this.ubixRenderModel;
                        break;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_VIDEO_DEVICE_WAIT_START_TIME /* 336 */:
                        this.ubixReplacementType = c23254a.m79675k();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_GET_FIRST_AUDIO_PTS /* 344 */:
                        this.ubixAutoRefreshSw = c23254a.m79663d();
                        continue;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_ENABLE_CERT_VERIFY /* 354 */:
                        if (this.ubixAdStyle == null) {
                            this.ubixAdStyle = new C26304a();
                        }
                        abstractC23259f = this.ubixAdStyle;
                        break;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_DEMUXER_STALL_THRESHOLD /* 362 */:
                        if (this.ubixMacroStrategy == null) {
                            this.ubixMacroStrategy = new d();
                        }
                        abstractC23259f = this.ubixMacroStrategy;
                        break;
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
            if (!this.ubixCreativeId.equals("")) {
                c23255b.m79746b(1, this.ubixCreativeId);
            }
            int i2 = this.ubixCreativeType;
            if (i2 != 0) {
                c23255b.m79764i(2, i2);
            }
            int i3 = this.ubixInteractionType;
            if (i3 != 0) {
                c23255b.m79764i(3, i3);
            }
            if (!this.ubixTitle.equals("")) {
                c23255b.m79746b(4, this.ubixTitle);
            }
            if (!this.ubixDescription.equals("")) {
                c23255b.m79746b(5, this.ubixDescription);
            }
            if (!this.ubixAppName.equals("")) {
                c23255b.m79746b(6, this.ubixAppName);
            }
            if (!this.ubixPackageName.equals("")) {
                c23255b.m79746b(7, this.ubixPackageName);
            }
            if (!this.ubixIcon.equals("")) {
                c23255b.m79746b(8, this.ubixIcon);
            }
            b[] bVarArr = this.ubixImage;
            int i4 = 0;
            if (bVarArr != null && bVarArr.length > 0) {
                int i5 = 0;
                while (true) {
                    b[] bVarArr2 = this.ubixImage;
                    if (i5 >= bVarArr2.length) {
                        break;
                    }
                    b bVar = bVarArr2[i5];
                    if (bVar != null) {
                        c23255b.m79756d(9, bVar);
                    }
                    i5++;
                }
            }
            j jVar = this.ubixVideo;
            if (jVar != null) {
                c23255b.m79756d(10, jVar);
            }
            int i6 = this.ubixTargetUrlType;
            if (i6 != 0) {
                c23255b.m79764i(11, i6);
            }
            if (!this.ubixTargetUrl.equals("")) {
                c23255b.m79746b(12, this.ubixTargetUrl);
            }
            if (!this.ubixDownloadUrl.equals("")) {
                c23255b.m79746b(13, this.ubixDownloadUrl);
            }
            if (!this.ubixDeeplinkUrl.equals("")) {
                c23255b.m79746b(14, this.ubixDeeplinkUrl);
            }
            i[] iVarArr = this.ubixTrackingEvent;
            if (iVarArr != null && iVarArr.length > 0) {
                int i7 = 0;
                while (true) {
                    i[] iVarArr2 = this.ubixTrackingEvent;
                    if (i7 >= iVarArr2.length) {
                        break;
                    }
                    i iVar = iVarArr2[i7];
                    if (iVar != null) {
                        c23255b.m79756d(15, iVar);
                    }
                    i7++;
                }
            }
            String[] strArr = this.ubixWinNoticeUrl;
            if (strArr != null && strArr.length > 0) {
                while (true) {
                    String[] strArr2 = this.ubixWinNoticeUrl;
                    if (i4 >= strArr2.length) {
                        break;
                    }
                    String str = strArr2[i4];
                    if (str != null) {
                        c23255b.m79746b(16, str);
                    }
                    i4++;
                }
            }
            if (!this.ubixDealId.equals("")) {
                c23255b.m79746b(17, this.ubixDealId);
            }
            int i8 = this.ubixTemplateId;
            if (i8 != 0) {
                c23255b.m79764i(18, i8);
            }
            if (!this.ubixSource.equals("")) {
                c23255b.m79746b(19, this.ubixSource);
            }
            k kVar = this.ubixMp;
            if (kVar != null) {
                c23255b.m79756d(20, kVar);
            }
            if (!this.ubixUniversalLink.equals("")) {
                c23255b.m79746b(21, this.ubixUniversalLink);
            }
            if (!this.ubixAppChannel.equals("")) {
                c23255b.m79746b(22, this.ubixAppChannel);
            }
            if (!this.ubixAppDesc.equals("")) {
                c23255b.m79746b(23, this.ubixAppDesc);
            }
            if (Float.floatToIntBits(this.ubixAppPackageSize) != Float.floatToIntBits(0.0f)) {
                c23255b.m79744b(24, this.ubixAppPackageSize);
            }
            if (!this.ubixAppPublisher.equals("")) {
                c23255b.m79746b(25, this.ubixAppPublisher);
            }
            if (!this.ubixDownAppVersion.equals("")) {
                c23255b.m79746b(26, this.ubixDownAppVersion);
            }
            if (!this.ubixPrivacyLink.equals("")) {
                c23255b.m79746b(27, this.ubixPrivacyLink);
            }
            if (!this.ubixPermissionLink.equals("")) {
                c23255b.m79746b(28, this.ubixPermissionLink);
            }
            if (!this.ubixBrandName.equals("")) {
                c23255b.m79746b(29, this.ubixBrandName);
            }
            if (!this.ubixButtonText.equals("")) {
                c23255b.m79746b(30, this.ubixButtonText);
            }
            if (!this.ubixIntroduceLink.equals("")) {
                c23255b.m79746b(35, this.ubixIntroduceLink);
            }
            long j2 = this.ubixAppSize;
            if (j2 != 0) {
                c23255b.m79760g(36, j2);
            }
            if (!this.ubixAppLcpNumber.equals("")) {
                c23255b.m79746b(37, this.ubixAppLcpNumber);
            }
            if (!this.ubixAppSuitableAge.equals("")) {
                c23255b.m79746b(38, this.ubixAppSuitableAge);
            }
            if (!this.ubixPackageTagId.equals("")) {
                c23255b.m79746b(39, this.ubixPackageTagId);
            }
            h hVar = this.ubixSuperIntents;
            if (hVar != null) {
                c23255b.m79756d(40, hVar);
            }
            f fVar = this.ubixRenderModel;
            if (fVar != null) {
                c23255b.m79756d(41, fVar);
            }
            int i9 = this.ubixReplacementType;
            if (i9 != 0) {
                c23255b.m79764i(42, i9);
            }
            boolean z = this.ubixAutoRefreshSw;
            if (z) {
                c23255b.m79747b(43, z);
            }
            C26304a c26304a = this.ubixAdStyle;
            if (c26304a != null) {
                c23255b.m79756d(44, c26304a);
            }
            d dVar = this.ubixMacroStrategy;
            if (dVar != null) {
                c23255b.m79756d(45, dVar);
            }
            super.writeTo(c23255b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.a$b */
    public static final class b extends AbstractC23259f {
        private static volatile b[] _emptyArray;
        public String ubixCR;
        public int ubixCRI;
        public int ubixCRT;
        public int ubixCS;
        public String ubixExt;
        public int ubixOC;
        public int ubixOCI;
        public int ubixOCT;
        public int ubixODI;
        public int ubixODL;
        public int ubixODR;
        public String ubixRepkg;
        public boolean ubixReswitch;
        public boolean ubixRmpkg;
        public int ubixShR;
        public float ubixShV;
        public int ubixSlR;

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
            this.ubixCR = "";
            this.ubixCRI = 0;
            this.ubixCRT = 0;
            this.ubixCS = 0;
            this.ubixSlR = 0;
            this.ubixShR = 0;
            this.ubixOC = 0;
            this.ubixODR = 0;
            this.ubixODI = 0;
            this.ubixODL = 0;
            this.ubixOCI = 0;
            this.ubixOCT = 0;
            this.ubixRepkg = "";
            this.ubixReswitch = false;
            this.ubixShV = 0.0f;
            this.ubixExt = "";
            this.ubixRmpkg = false;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            if (!this.ubixCR.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(5, this.ubixCR);
            }
            int i = this.ubixCRI;
            if (i != 0) {
                iComputeSerializedSize += C23255b.m79720c(6, i);
            }
            int i2 = this.ubixCRT;
            if (i2 != 0) {
                iComputeSerializedSize += C23255b.m79720c(7, i2);
            }
            int i3 = this.ubixCS;
            if (i3 != 0) {
                iComputeSerializedSize += C23255b.m79720c(8, i3);
            }
            int i4 = this.ubixSlR;
            if (i4 != 0) {
                iComputeSerializedSize += C23255b.m79720c(9, i4);
            }
            int i5 = this.ubixShR;
            if (i5 != 0) {
                iComputeSerializedSize += C23255b.m79720c(10, i5);
            }
            int i6 = this.ubixOC;
            if (i6 != 0) {
                iComputeSerializedSize += C23255b.m79720c(11, i6);
            }
            int i7 = this.ubixODR;
            if (i7 != 0) {
                iComputeSerializedSize += C23255b.m79720c(12, i7);
            }
            int i8 = this.ubixODI;
            if (i8 != 0) {
                iComputeSerializedSize += C23255b.m79720c(13, i8);
            }
            int i9 = this.ubixODL;
            if (i9 != 0) {
                iComputeSerializedSize += C23255b.m79720c(14, i9);
            }
            int i10 = this.ubixOCI;
            if (i10 != 0) {
                iComputeSerializedSize += C23255b.m79720c(15, i10);
            }
            int i11 = this.ubixOCT;
            if (i11 != 0) {
                iComputeSerializedSize += C23255b.m79720c(16, i11);
            }
            if (!this.ubixRepkg.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(17, this.ubixRepkg);
            }
            boolean z = this.ubixReswitch;
            if (z) {
                iComputeSerializedSize += C23255b.m79700a(18, z);
            }
            if (Float.floatToIntBits(this.ubixShV) != Float.floatToIntBits(0.0f)) {
                iComputeSerializedSize += C23255b.m79694a(19, this.ubixShV);
            }
            if (!this.ubixExt.equals("")) {
                iComputeSerializedSize += C23255b.m79699a(20, this.ubixExt);
            }
            boolean z2 = this.ubixRmpkg;
            return z2 ? iComputeSerializedSize + C23255b.m79700a(21, z2) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public b mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                switch (iM79687w) {
                    case 0:
                        return this;
                    case 42:
                        this.ubixCR = c23254a.m79686v();
                        break;
                    case 48:
                        this.ubixCRI = c23254a.m79675k();
                        break;
                    case 56:
                        this.ubixCRT = c23254a.m79675k();
                        break;
                    case 64:
                        this.ubixCS = c23254a.m79675k();
                        break;
                    case 72:
                        this.ubixSlR = c23254a.m79675k();
                        break;
                    case 80:
                        this.ubixShR = c23254a.m79675k();
                        break;
                    case 88:
                        this.ubixOC = c23254a.m79675k();
                        break;
                    case 96:
                        this.ubixODR = c23254a.m79675k();
                        break;
                    case 104:
                        this.ubixODI = c23254a.m79675k();
                        break;
                    case 112:
                        this.ubixODL = c23254a.m79675k();
                        break;
                    case 120:
                        this.ubixOCI = c23254a.m79675k();
                        break;
                    case 128:
                        this.ubixOCT = c23254a.m79675k();
                        break;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME /* 138 */:
                        this.ubixRepkg = c23254a.m79686v();
                        break;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                        this.ubixReswitch = c23254a.m79663d();
                        break;
                    case 157:
                        this.ubixShV = c23254a.m79674j();
                        break;
                    case 162:
                        this.ubixExt = c23254a.m79686v();
                        break;
                    case 168:
                        this.ubixRmpkg = c23254a.m79663d();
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
            if (!this.ubixCR.equals("")) {
                c23255b.m79746b(5, this.ubixCR);
            }
            int i = this.ubixCRI;
            if (i != 0) {
                c23255b.m79764i(6, i);
            }
            int i2 = this.ubixCRT;
            if (i2 != 0) {
                c23255b.m79764i(7, i2);
            }
            int i3 = this.ubixCS;
            if (i3 != 0) {
                c23255b.m79764i(8, i3);
            }
            int i4 = this.ubixSlR;
            if (i4 != 0) {
                c23255b.m79764i(9, i4);
            }
            int i5 = this.ubixShR;
            if (i5 != 0) {
                c23255b.m79764i(10, i5);
            }
            int i6 = this.ubixOC;
            if (i6 != 0) {
                c23255b.m79764i(11, i6);
            }
            int i7 = this.ubixODR;
            if (i7 != 0) {
                c23255b.m79764i(12, i7);
            }
            int i8 = this.ubixODI;
            if (i8 != 0) {
                c23255b.m79764i(13, i8);
            }
            int i9 = this.ubixODL;
            if (i9 != 0) {
                c23255b.m79764i(14, i9);
            }
            int i10 = this.ubixOCI;
            if (i10 != 0) {
                c23255b.m79764i(15, i10);
            }
            int i11 = this.ubixOCT;
            if (i11 != 0) {
                c23255b.m79764i(16, i11);
            }
            if (!this.ubixRepkg.equals("")) {
                c23255b.m79746b(17, this.ubixRepkg);
            }
            boolean z = this.ubixReswitch;
            if (z) {
                c23255b.m79747b(18, z);
            }
            if (Float.floatToIntBits(this.ubixShV) != Float.floatToIntBits(0.0f)) {
                c23255b.m79744b(19, this.ubixShV);
            }
            if (!this.ubixExt.equals("")) {
                c23255b.m79746b(20, this.ubixExt);
            }
            boolean z2 = this.ubixRmpkg;
            if (z2) {
                c23255b.m79747b(21, z2);
            }
            super.writeTo(c23255b);
        }
    }

    public C23241a() {
        clear();
    }

    public static C23241a[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23241a[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23241a parseFrom(C23254a c23254a) {
        return new C23241a().mergeFrom(c23254a);
    }

    public static C23241a parseFrom(byte[] bArr) {
        return (C23241a) AbstractC23259f.mergeFrom(new C23241a(), bArr);
    }

    public C23241a clear() {
        this.ubixAdId = "";
        this.ubixCreative = null;
        this.ubixBidPrice = 0L;
        this.ubixStrategy = null;
        this.ubixBidType = 0;
        this.ubixSettleType = 0;
        this.ubixAdProjectId = "";
        this.ubixExpirationTimestamp = 0L;
        this.ubixFeedbackSwitch = false;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.ubixAdId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(1, this.ubixAdId);
        }
        a aVar = this.ubixCreative;
        if (aVar != null) {
            iComputeSerializedSize += C23255b.m79715b(2, aVar);
        }
        long j = this.ubixBidPrice;
        if (j != 0) {
            iComputeSerializedSize += C23255b.m79729e(3, j);
        }
        b bVar = this.ubixStrategy;
        if (bVar != null) {
            iComputeSerializedSize += C23255b.m79715b(4, bVar);
        }
        int i = this.ubixBidType;
        if (i != 0) {
            iComputeSerializedSize += C23255b.m79720c(5, i);
        }
        int i2 = this.ubixSettleType;
        if (i2 != 0) {
            iComputeSerializedSize += C23255b.m79720c(6, i2);
        }
        if (!this.ubixAdProjectId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(7, this.ubixAdProjectId);
        }
        long j2 = this.ubixExpirationTimestamp;
        if (j2 != 0) {
            iComputeSerializedSize += C23255b.m79714b(8, j2);
        }
        boolean z = this.ubixFeedbackSwitch;
        return z ? iComputeSerializedSize + C23255b.m79700a(9, z) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23241a mergeFrom(C23254a c23254a) throws C23257d {
        AbstractC23259f abstractC23259f;
        while (true) {
            int iM79687w = c23254a.m79687w();
            if (iM79687w == 0) {
                return this;
            }
            if (iM79687w != 10) {
                if (iM79687w == 18) {
                    if (this.ubixCreative == null) {
                        this.ubixCreative = new a();
                    }
                    abstractC23259f = this.ubixCreative;
                } else if (iM79687w == 24) {
                    this.ubixBidPrice = c23254a.m79689y();
                } else if (iM79687w == 34) {
                    if (this.ubixStrategy == null) {
                        this.ubixStrategy = new b();
                    }
                    abstractC23259f = this.ubixStrategy;
                } else if (iM79687w == 40) {
                    this.ubixBidType = c23254a.m79675k();
                } else if (iM79687w == 48) {
                    this.ubixSettleType = c23254a.m79675k();
                } else if (iM79687w == 58) {
                    this.ubixAdProjectId = c23254a.m79686v();
                } else if (iM79687w == 64) {
                    this.ubixExpirationTimestamp = c23254a.m79676l();
                } else if (iM79687w == 72) {
                    this.ubixFeedbackSwitch = c23254a.m79663d();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
                c23254a.m79658a(abstractC23259f);
            } else {
                this.ubixAdId = c23254a.m79686v();
            }
        }
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public void writeTo(C23255b c23255b) throws C23255b.a {
        if (!this.ubixAdId.equals("")) {
            c23255b.m79746b(1, this.ubixAdId);
        }
        a aVar = this.ubixCreative;
        if (aVar != null) {
            c23255b.m79756d(2, aVar);
        }
        long j = this.ubixBidPrice;
        if (j != 0) {
            c23255b.m79769j(3, j);
        }
        b bVar = this.ubixStrategy;
        if (bVar != null) {
            c23255b.m79756d(4, bVar);
        }
        int i = this.ubixBidType;
        if (i != 0) {
            c23255b.m79764i(5, i);
        }
        int i2 = this.ubixSettleType;
        if (i2 != 0) {
            c23255b.m79764i(6, i2);
        }
        if (!this.ubixAdProjectId.equals("")) {
            c23255b.m79746b(7, this.ubixAdProjectId);
        }
        long j2 = this.ubixExpirationTimestamp;
        if (j2 != 0) {
            c23255b.m79760g(8, j2);
        }
        boolean z = this.ubixFeedbackSwitch;
        if (z) {
            c23255b.m79747b(9, z);
        }
        super.writeTo(c23255b);
    }
}
