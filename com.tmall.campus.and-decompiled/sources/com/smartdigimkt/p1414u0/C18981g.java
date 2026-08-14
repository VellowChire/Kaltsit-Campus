package com.smartdigimkt.p1414u0;

import android.net.Uri;
import android.util.Base64;
import com.smartdigimkt.p1315e0.C17781y;
import com.smartdigimkt.p1420v0.AbstractC19100t;
import java.net.URLDecoder;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.smartdigimkt.u0.g */
/* JADX INFO: loaded from: classes6.dex */
public final class C18981g implements InterfaceC18983i {

    /* JADX INFO: renamed from: a */
    public C18985k f70087a;

    /* JADX INFO: renamed from: b */
    public int f70088b;

    /* JADX INFO: renamed from: c */
    public byte[] f70089c;

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final long mo77891a(C18985k c18985k) throws C17781y {
        this.f70087a = c18985k;
        Uri uri = c18985k.f70090a;
        String scheme = uri.getScheme();
        if (!"data".equals(scheme)) {
            throw new C17781y("Unsupported scheme: " + scheme);
        }
        String schemeSpecificPart = uri.getSchemeSpecificPart();
        int i = AbstractC19100t.f70365a;
        String[] strArrSplit = schemeSpecificPart.split(SymbolExpUtil.SYMBOL_COMMA, -1);
        if (strArrSplit.length != 2) {
            throw new C17781y("Unexpected URI format: " + uri);
        }
        String str = strArrSplit[1];
        if (strArrSplit[0].contains(";base64")) {
            try {
                this.f70089c = Base64.decode(str, 0);
            } catch (IllegalArgumentException e) {
                throw new C17781y("Error while parsing Base64 encoded string: " + str, e);
            }
        } else {
            this.f70089c = URLDecoder.decode(str, "US-ASCII").getBytes();
        }
        return this.f70089c.length;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    public final void close() {
        this.f70087a = null;
        this.f70089c = null;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final int mo77890a(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            return 0;
        }
        int length = this.f70089c.length - this.f70088b;
        if (length == 0) {
            return -1;
        }
        int iMin = Math.min(i2, length);
        System.arraycopy(this.f70089c, this.f70088b, bArr, i, iMin);
        this.f70088b += iMin;
        return iMin;
    }

    @Override // com.smartdigimkt.p1414u0.InterfaceC18983i
    /* JADX INFO: renamed from: a */
    public final Uri mo77892a() {
        C18985k c18985k = this.f70087a;
        if (c18985k != null) {
            return c18985k.f70090a;
        }
        return null;
    }
}
