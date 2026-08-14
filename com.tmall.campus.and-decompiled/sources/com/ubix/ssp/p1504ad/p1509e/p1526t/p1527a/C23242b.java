package com.ubix.ssp.p1504ad.p1509e.p1526t.p1527a;

import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.b */
/* JADX INFO: loaded from: classes7.dex */
public final class C23242b extends AbstractC23259f {
    private static volatile C23242b[] _emptyArray;
    public a[] ubixAcceptedCreativeSpecs;
    public int[] ubixAcceptedInteractionTypes;
    public int ubixAdRenderType;
    public int ubixAdType;
    public String ubixId;
    public int ubixIsSupportCpcSettle;
    public int ubixIsSupportCtrAgent;
    public int ubixIsSupportDpl;
    public int ubixIsSupportMp;
    public int ubixPatchLocation;
    public C23250j[] ubixPmp;
    public String ubixPubSlotId;
    public C23248h ubixSceneContext;
    public boolean ubixSecure;
    public int ubixSensorAuthStatus;
    public String ubixSize;
    public C23250j ubixTradingMode;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.a.b$a */
    public static final class a extends AbstractC23259f {
        private static volatile a[] _emptyArray;
        public C23249i[] ubixAcceptedSizes;
        public int ubixCreativeType;
        public int ubixVideoMaxDuration;
        public int ubixVideoMinDuration;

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
            this.ubixCreativeType = 0;
            this.ubixAcceptedSizes = C23249i.emptyArray();
            this.ubixVideoMinDuration = 0;
            this.ubixVideoMaxDuration = 0;
            this.cachedSize = -1;
            return this;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public int computeSerializedSize() {
            int iComputeSerializedSize = super.computeSerializedSize();
            int i = this.ubixCreativeType;
            if (i != 0) {
                iComputeSerializedSize += C23255b.m79720c(1, i);
            }
            C23249i[] c23249iArr = this.ubixAcceptedSizes;
            if (c23249iArr != null && c23249iArr.length > 0) {
                int i2 = 0;
                while (true) {
                    C23249i[] c23249iArr2 = this.ubixAcceptedSizes;
                    if (i2 >= c23249iArr2.length) {
                        break;
                    }
                    C23249i c23249i = c23249iArr2[i2];
                    if (c23249i != null) {
                        iComputeSerializedSize += C23255b.m79715b(2, c23249i);
                    }
                    i2++;
                }
            }
            int i3 = this.ubixVideoMinDuration;
            if (i3 != 0) {
                iComputeSerializedSize += C23255b.m79720c(3, i3);
            }
            int i4 = this.ubixVideoMaxDuration;
            return i4 != 0 ? iComputeSerializedSize + C23255b.m79720c(4, i4) : iComputeSerializedSize;
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public a mergeFrom(C23254a c23254a) throws C23257d {
            while (true) {
                int iM79687w = c23254a.m79687w();
                if (iM79687w == 0) {
                    return this;
                }
                if (iM79687w == 8) {
                    this.ubixCreativeType = c23254a.m79675k();
                } else if (iM79687w == 18) {
                    int iM79807a = C23261h.m79807a(c23254a, 18);
                    C23249i[] c23249iArr = this.ubixAcceptedSizes;
                    int length = c23249iArr == null ? 0 : c23249iArr.length;
                    int i = iM79807a + length;
                    C23249i[] c23249iArr2 = new C23249i[i];
                    if (length != 0) {
                        System.arraycopy(c23249iArr, 0, c23249iArr2, 0, length);
                    }
                    while (length < i - 1) {
                        C23249i c23249i = new C23249i();
                        c23249iArr2[length] = c23249i;
                        c23254a.m79658a(c23249i);
                        c23254a.m79687w();
                        length++;
                    }
                    C23249i c23249i2 = new C23249i();
                    c23249iArr2[length] = c23249i2;
                    c23254a.m79658a(c23249i2);
                    this.ubixAcceptedSizes = c23249iArr2;
                } else if (iM79687w == 24) {
                    this.ubixVideoMinDuration = c23254a.m79675k();
                } else if (iM79687w == 32) {
                    this.ubixVideoMaxDuration = c23254a.m79675k();
                } else if (!C23261h.m79809b(c23254a, iM79687w)) {
                    return this;
                }
            }
        }

        @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
        public void writeTo(C23255b c23255b) throws C23255b.a {
            int i = this.ubixCreativeType;
            if (i != 0) {
                c23255b.m79764i(1, i);
            }
            C23249i[] c23249iArr = this.ubixAcceptedSizes;
            if (c23249iArr != null && c23249iArr.length > 0) {
                int i2 = 0;
                while (true) {
                    C23249i[] c23249iArr2 = this.ubixAcceptedSizes;
                    if (i2 >= c23249iArr2.length) {
                        break;
                    }
                    C23249i c23249i = c23249iArr2[i2];
                    if (c23249i != null) {
                        c23255b.m79756d(2, c23249i);
                    }
                    i2++;
                }
            }
            int i3 = this.ubixVideoMinDuration;
            if (i3 != 0) {
                c23255b.m79764i(3, i3);
            }
            int i4 = this.ubixVideoMaxDuration;
            if (i4 != 0) {
                c23255b.m79764i(4, i4);
            }
            super.writeTo(c23255b);
        }
    }

    public C23242b() {
        clear();
    }

    public static C23242b[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23242b[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23242b parseFrom(C23254a c23254a) {
        return new C23242b().mergeFrom(c23254a);
    }

    public static C23242b parseFrom(byte[] bArr) {
        return (C23242b) AbstractC23259f.mergeFrom(new C23242b(), bArr);
    }

    public C23242b clear() {
        this.ubixId = "";
        this.ubixAdType = 0;
        this.ubixIsSupportDpl = 0;
        this.ubixAcceptedCreativeSpecs = a.emptyArray();
        this.ubixAcceptedInteractionTypes = C23261h.f72582a;
        this.ubixTradingMode = null;
        this.ubixPmp = C23250j.emptyArray();
        this.ubixSceneContext = null;
        this.ubixIsSupportMp = 0;
        this.ubixPatchLocation = 0;
        this.ubixSecure = false;
        this.ubixIsSupportCtrAgent = 0;
        this.ubixPubSlotId = "";
        this.ubixSize = "";
        this.ubixIsSupportCpcSettle = 0;
        this.ubixAdRenderType = 0;
        this.ubixSensorAuthStatus = 0;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int[] iArr;
        int iComputeSerializedSize = super.computeSerializedSize();
        if (!this.ubixId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(1, this.ubixId);
        }
        int i = this.ubixAdType;
        if (i != 0) {
            iComputeSerializedSize += C23255b.m79720c(2, i);
        }
        int i2 = this.ubixIsSupportDpl;
        if (i2 != 0) {
            iComputeSerializedSize += C23255b.m79720c(3, i2);
        }
        a[] aVarArr = this.ubixAcceptedCreativeSpecs;
        int i3 = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                a[] aVarArr2 = this.ubixAcceptedCreativeSpecs;
                if (i4 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i4];
                if (aVar != null) {
                    iComputeSerializedSize += C23255b.m79715b(4, aVar);
                }
                i4++;
            }
        }
        int[] iArr2 = this.ubixAcceptedInteractionTypes;
        if (iArr2 != null && iArr2.length > 0) {
            int i5 = 0;
            int iM79719c = 0;
            while (true) {
                iArr = this.ubixAcceptedInteractionTypes;
                if (i5 >= iArr.length) {
                    break;
                }
                iM79719c += C23255b.m79719c(iArr[i5]);
                i5++;
            }
            iComputeSerializedSize = iComputeSerializedSize + iM79719c + iArr.length;
        }
        C23250j c23250j = this.ubixTradingMode;
        if (c23250j != null) {
            iComputeSerializedSize += C23255b.m79715b(6, c23250j);
        }
        C23250j[] c23250jArr = this.ubixPmp;
        if (c23250jArr != null && c23250jArr.length > 0) {
            while (true) {
                C23250j[] c23250jArr2 = this.ubixPmp;
                if (i3 >= c23250jArr2.length) {
                    break;
                }
                C23250j c23250j2 = c23250jArr2[i3];
                if (c23250j2 != null) {
                    iComputeSerializedSize += C23255b.m79715b(7, c23250j2);
                }
                i3++;
            }
        }
        C23248h c23248h = this.ubixSceneContext;
        if (c23248h != null) {
            iComputeSerializedSize += C23255b.m79715b(8, c23248h);
        }
        int i6 = this.ubixIsSupportMp;
        if (i6 != 0) {
            iComputeSerializedSize += C23255b.m79720c(9, i6);
        }
        int i7 = this.ubixPatchLocation;
        if (i7 != 0) {
            iComputeSerializedSize += C23255b.m79720c(10, i7);
        }
        boolean z = this.ubixSecure;
        if (z) {
            iComputeSerializedSize += C23255b.m79700a(11, z);
        }
        int i8 = this.ubixIsSupportCtrAgent;
        if (i8 != 0) {
            iComputeSerializedSize += C23255b.m79720c(12, i8);
        }
        if (!this.ubixPubSlotId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(13, this.ubixPubSlotId);
        }
        if (!this.ubixSize.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(14, this.ubixSize);
        }
        int i9 = this.ubixIsSupportCpcSettle;
        if (i9 != 0) {
            iComputeSerializedSize += C23255b.m79720c(15, i9);
        }
        int i10 = this.ubixAdRenderType;
        if (i10 != 0) {
            iComputeSerializedSize += C23255b.m79720c(16, i10);
        }
        int i11 = this.ubixSensorAuthStatus;
        return i11 != 0 ? iComputeSerializedSize + C23255b.m79720c(17, i11) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23242b mergeFrom(C23254a c23254a) throws C23257d {
        AbstractC23259f abstractC23259f;
        while (true) {
            int iM79687w = c23254a.m79687w();
            switch (iM79687w) {
                case 0:
                    return this;
                case 10:
                    this.ubixId = c23254a.m79686v();
                    continue;
                case 16:
                    this.ubixAdType = c23254a.m79675k();
                    continue;
                case 24:
                    this.ubixIsSupportDpl = c23254a.m79675k();
                    continue;
                case 34:
                    int iM79807a = C23261h.m79807a(c23254a, 34);
                    a[] aVarArr = this.ubixAcceptedCreativeSpecs;
                    int length = aVarArr == null ? 0 : aVarArr.length;
                    int i = iM79807a + length;
                    a[] aVarArr2 = new a[i];
                    if (length != 0) {
                        System.arraycopy(aVarArr, 0, aVarArr2, 0, length);
                    }
                    while (length < i - 1) {
                        a aVar = new a();
                        aVarArr2[length] = aVar;
                        c23254a.m79658a(aVar);
                        c23254a.m79687w();
                        length++;
                    }
                    a aVar2 = new a();
                    aVarArr2[length] = aVar2;
                    c23254a.m79658a(aVar2);
                    this.ubixAcceptedCreativeSpecs = aVarArr2;
                    continue;
                case 40:
                    int iM79807a2 = C23261h.m79807a(c23254a, 40);
                    int[] iArr = this.ubixAcceptedInteractionTypes;
                    int length2 = iArr == null ? 0 : iArr.length;
                    int i2 = iM79807a2 + length2;
                    int[] iArr2 = new int[i2];
                    if (length2 != 0) {
                        System.arraycopy(iArr, 0, iArr2, 0, length2);
                    }
                    while (length2 < i2 - 1) {
                        iArr2[length2] = c23254a.m79675k();
                        c23254a.m79687w();
                        length2++;
                    }
                    iArr2[length2] = c23254a.m79675k();
                    this.ubixAcceptedInteractionTypes = iArr2;
                    continue;
                case 42:
                    int iM79662d = c23254a.m79662d(c23254a.m79680p());
                    int iM79659b = c23254a.m79659b();
                    int i3 = 0;
                    while (c23254a.m79656a() > 0) {
                        c23254a.m79675k();
                        i3++;
                    }
                    c23254a.m79669g(iM79659b);
                    int[] iArr3 = this.ubixAcceptedInteractionTypes;
                    int length3 = iArr3 == null ? 0 : iArr3.length;
                    int i4 = i3 + length3;
                    int[] iArr4 = new int[i4];
                    if (length3 != 0) {
                        System.arraycopy(iArr3, 0, iArr4, 0, length3);
                    }
                    while (length3 < i4) {
                        iArr4[length3] = c23254a.m79675k();
                        length3++;
                    }
                    this.ubixAcceptedInteractionTypes = iArr4;
                    c23254a.m79660c(iM79662d);
                    continue;
                case 50:
                    if (this.ubixTradingMode == null) {
                        this.ubixTradingMode = new C23250j();
                    }
                    abstractC23259f = this.ubixTradingMode;
                    break;
                case 58:
                    int iM79807a3 = C23261h.m79807a(c23254a, 58);
                    C23250j[] c23250jArr = this.ubixPmp;
                    int length4 = c23250jArr == null ? 0 : c23250jArr.length;
                    int i5 = iM79807a3 + length4;
                    C23250j[] c23250jArr2 = new C23250j[i5];
                    if (length4 != 0) {
                        System.arraycopy(c23250jArr, 0, c23250jArr2, 0, length4);
                    }
                    while (length4 < i5 - 1) {
                        C23250j c23250j = new C23250j();
                        c23250jArr2[length4] = c23250j;
                        c23254a.m79658a(c23250j);
                        c23254a.m79687w();
                        length4++;
                    }
                    C23250j c23250j2 = new C23250j();
                    c23250jArr2[length4] = c23250j2;
                    c23254a.m79658a(c23250j2);
                    this.ubixPmp = c23250jArr2;
                    continue;
                case 66:
                    if (this.ubixSceneContext == null) {
                        this.ubixSceneContext = new C23248h();
                    }
                    abstractC23259f = this.ubixSceneContext;
                    break;
                case 72:
                    this.ubixIsSupportMp = c23254a.m79675k();
                    continue;
                case 80:
                    this.ubixPatchLocation = c23254a.m79675k();
                    continue;
                case 88:
                    this.ubixSecure = c23254a.m79663d();
                    continue;
                case 96:
                    this.ubixIsSupportCtrAgent = c23254a.m79675k();
                    continue;
                case 106:
                    this.ubixPubSlotId = c23254a.m79686v();
                    continue;
                case 114:
                    this.ubixSize = c23254a.m79686v();
                    continue;
                case 120:
                    this.ubixIsSupportCpcSettle = c23254a.m79675k();
                    continue;
                case 128:
                    this.ubixAdRenderType = c23254a.m79675k();
                    continue;
                case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                    this.ubixSensorAuthStatus = c23254a.m79675k();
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
        if (!this.ubixId.equals("")) {
            c23255b.m79746b(1, this.ubixId);
        }
        int i = this.ubixAdType;
        if (i != 0) {
            c23255b.m79764i(2, i);
        }
        int i2 = this.ubixIsSupportDpl;
        if (i2 != 0) {
            c23255b.m79764i(3, i2);
        }
        a[] aVarArr = this.ubixAcceptedCreativeSpecs;
        int i3 = 0;
        if (aVarArr != null && aVarArr.length > 0) {
            int i4 = 0;
            while (true) {
                a[] aVarArr2 = this.ubixAcceptedCreativeSpecs;
                if (i4 >= aVarArr2.length) {
                    break;
                }
                a aVar = aVarArr2[i4];
                if (aVar != null) {
                    c23255b.m79756d(4, aVar);
                }
                i4++;
            }
        }
        int[] iArr = this.ubixAcceptedInteractionTypes;
        if (iArr != null && iArr.length > 0) {
            int i5 = 0;
            while (true) {
                int[] iArr2 = this.ubixAcceptedInteractionTypes;
                if (i5 >= iArr2.length) {
                    break;
                }
                c23255b.m79764i(5, iArr2[i5]);
                i5++;
            }
        }
        C23250j c23250j = this.ubixTradingMode;
        if (c23250j != null) {
            c23255b.m79756d(6, c23250j);
        }
        C23250j[] c23250jArr = this.ubixPmp;
        if (c23250jArr != null && c23250jArr.length > 0) {
            while (true) {
                C23250j[] c23250jArr2 = this.ubixPmp;
                if (i3 >= c23250jArr2.length) {
                    break;
                }
                C23250j c23250j2 = c23250jArr2[i3];
                if (c23250j2 != null) {
                    c23255b.m79756d(7, c23250j2);
                }
                i3++;
            }
        }
        C23248h c23248h = this.ubixSceneContext;
        if (c23248h != null) {
            c23255b.m79756d(8, c23248h);
        }
        int i6 = this.ubixIsSupportMp;
        if (i6 != 0) {
            c23255b.m79764i(9, i6);
        }
        int i7 = this.ubixPatchLocation;
        if (i7 != 0) {
            c23255b.m79764i(10, i7);
        }
        boolean z = this.ubixSecure;
        if (z) {
            c23255b.m79747b(11, z);
        }
        int i8 = this.ubixIsSupportCtrAgent;
        if (i8 != 0) {
            c23255b.m79764i(12, i8);
        }
        if (!this.ubixPubSlotId.equals("")) {
            c23255b.m79746b(13, this.ubixPubSlotId);
        }
        if (!this.ubixSize.equals("")) {
            c23255b.m79746b(14, this.ubixSize);
        }
        int i9 = this.ubixIsSupportCpcSettle;
        if (i9 != 0) {
            c23255b.m79764i(15, i9);
        }
        int i10 = this.ubixAdRenderType;
        if (i10 != 0) {
            c23255b.m79764i(16, i10);
        }
        int i11 = this.ubixSensorAuthStatus;
        if (i11 != 0) {
            c23255b.m79764i(17, i11);
        }
        super.writeTo(c23255b);
    }
}
