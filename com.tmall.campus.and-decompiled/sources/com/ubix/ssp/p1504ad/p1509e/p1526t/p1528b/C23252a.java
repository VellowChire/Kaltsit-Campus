package com.ubix.ssp.p1504ad.p1509e.p1526t.p1528b;

import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23254a;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23255b;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23256c;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23257d;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23258e;
import com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.C23261h;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.ubix.ssp.ad.e.t.b.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C23252a extends AbstractC23259f {
    private static volatile C23252a[] _emptyArray;
    public String ubixTxAdType;
    public Map<String, String> ubixTxAttrs;
    public String ubixTxBidCpm;
    public String ubixTxCodeError;
    public String ubixTxCreativeUrl;
    public String ubixTxDuration;
    public String ubixTxEventCode;
    public String ubixTxEventGuid;
    public long ubixTxEventTime;
    public String ubixTxMaterialId;
    public String ubixTxRequestId;
    public String ubixTxSlotId;
    public String ubixTxStatusCode;
    public String ubixTxStatusMsg;

    public C23252a() {
        clear();
    }

    public static C23252a[] emptyArray() {
        if (_emptyArray == null) {
            synchronized (C23256c.f72580c) {
                try {
                    if (_emptyArray == null) {
                        _emptyArray = new C23252a[0];
                    }
                } finally {
                }
            }
        }
        return _emptyArray;
    }

    public static C23252a parseFrom(C23254a c23254a) {
        return new C23252a().mergeFrom(c23254a);
    }

    public static C23252a parseFrom(byte[] bArr) {
        return (C23252a) AbstractC23259f.mergeFrom(new C23252a(), bArr);
    }

    public C23252a clear() {
        this.ubixTxEventTime = 0L;
        this.ubixTxEventGuid = "";
        this.ubixTxEventCode = "";
        this.ubixTxSlotId = "";
        this.ubixTxAdType = "";
        this.ubixTxRequestId = "";
        this.ubixTxStatusCode = "";
        this.ubixTxStatusMsg = "";
        this.ubixTxDuration = "";
        this.ubixTxBidCpm = "";
        this.ubixTxMaterialId = "";
        this.ubixTxCreativeUrl = "";
        this.ubixTxCodeError = "";
        this.ubixTxAttrs = null;
        this.cachedSize = -1;
        return this;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public int computeSerializedSize() {
        int iComputeSerializedSize = super.computeSerializedSize();
        long j = this.ubixTxEventTime;
        if (j != 0) {
            iComputeSerializedSize += C23255b.m79714b(1, j);
        }
        if (!this.ubixTxEventGuid.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(2, this.ubixTxEventGuid);
        }
        if (!this.ubixTxEventCode.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(3, this.ubixTxEventCode);
        }
        if (!this.ubixTxSlotId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(4, this.ubixTxSlotId);
        }
        if (!this.ubixTxAdType.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(5, this.ubixTxAdType);
        }
        if (!this.ubixTxRequestId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(6, this.ubixTxRequestId);
        }
        if (!this.ubixTxStatusCode.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(7, this.ubixTxStatusCode);
        }
        if (!this.ubixTxStatusMsg.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(8, this.ubixTxStatusMsg);
        }
        if (!this.ubixTxDuration.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(9, this.ubixTxDuration);
        }
        if (!this.ubixTxBidCpm.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(10, this.ubixTxBidCpm);
        }
        if (!this.ubixTxMaterialId.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(11, this.ubixTxMaterialId);
        }
        if (!this.ubixTxCreativeUrl.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(12, this.ubixTxCreativeUrl);
        }
        if (!this.ubixTxCodeError.equals("")) {
            iComputeSerializedSize += C23255b.m79699a(13, this.ubixTxCodeError);
        }
        Map<String, String> map = this.ubixTxAttrs;
        return map != null ? iComputeSerializedSize + C23256c.m79786a(map, 14, 9, 9) : iComputeSerializedSize;
    }

    @Override // com.ubix.ssp.p1504ad.p1509e.p1526t.p1529c.AbstractC23259f
    public C23252a mergeFrom(C23254a c23254a) throws C23257d {
        C23258e.c cVarM79797a = C23258e.m79797a();
        while (true) {
            int iM79687w = c23254a.m79687w();
            switch (iM79687w) {
                case 0:
                    return this;
                case 8:
                    this.ubixTxEventTime = c23254a.m79676l();
                    break;
                case 18:
                    this.ubixTxEventGuid = c23254a.m79686v();
                    break;
                case 26:
                    this.ubixTxEventCode = c23254a.m79686v();
                    break;
                case 34:
                    this.ubixTxSlotId = c23254a.m79686v();
                    break;
                case 42:
                    this.ubixTxAdType = c23254a.m79686v();
                    break;
                case 50:
                    this.ubixTxRequestId = c23254a.m79686v();
                    break;
                case 58:
                    this.ubixTxStatusCode = c23254a.m79686v();
                    break;
                case 66:
                    this.ubixTxStatusMsg = c23254a.m79686v();
                    break;
                case 74:
                    this.ubixTxDuration = c23254a.m79686v();
                    break;
                case 82:
                    this.ubixTxBidCpm = c23254a.m79686v();
                    break;
                case 90:
                    this.ubixTxMaterialId = c23254a.m79686v();
                    break;
                case 98:
                    this.ubixTxCreativeUrl = c23254a.m79686v();
                    break;
                case 106:
                    this.ubixTxCodeError = c23254a.m79686v();
                    break;
                case 114:
                    this.ubixTxAttrs = C23256c.m79788a(c23254a, this.ubixTxAttrs, cVarM79797a, 9, 9, null, 10, 18);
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
    public void writeTo(C23255b c23255b) throws IOException {
        long j = this.ubixTxEventTime;
        if (j != 0) {
            c23255b.m79760g(1, j);
        }
        if (!this.ubixTxEventGuid.equals("")) {
            c23255b.m79746b(2, this.ubixTxEventGuid);
        }
        if (!this.ubixTxEventCode.equals("")) {
            c23255b.m79746b(3, this.ubixTxEventCode);
        }
        if (!this.ubixTxSlotId.equals("")) {
            c23255b.m79746b(4, this.ubixTxSlotId);
        }
        if (!this.ubixTxAdType.equals("")) {
            c23255b.m79746b(5, this.ubixTxAdType);
        }
        if (!this.ubixTxRequestId.equals("")) {
            c23255b.m79746b(6, this.ubixTxRequestId);
        }
        if (!this.ubixTxStatusCode.equals("")) {
            c23255b.m79746b(7, this.ubixTxStatusCode);
        }
        if (!this.ubixTxStatusMsg.equals("")) {
            c23255b.m79746b(8, this.ubixTxStatusMsg);
        }
        if (!this.ubixTxDuration.equals("")) {
            c23255b.m79746b(9, this.ubixTxDuration);
        }
        if (!this.ubixTxBidCpm.equals("")) {
            c23255b.m79746b(10, this.ubixTxBidCpm);
        }
        if (!this.ubixTxMaterialId.equals("")) {
            c23255b.m79746b(11, this.ubixTxMaterialId);
        }
        if (!this.ubixTxCreativeUrl.equals("")) {
            c23255b.m79746b(12, this.ubixTxCreativeUrl);
        }
        if (!this.ubixTxCodeError.equals("")) {
            c23255b.m79746b(13, this.ubixTxCodeError);
        }
        Map<String, String> map = this.ubixTxAttrs;
        if (map != null) {
            C23256c.m79789a(c23255b, map, 14, 9, 9);
        }
        super.writeTo(c23255b);
    }
}
