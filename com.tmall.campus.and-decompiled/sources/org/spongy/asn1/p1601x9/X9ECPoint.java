package org.spongy.asn1.p1601x9;

import org.spongy.asn1.ASN1Object;
import org.spongy.asn1.ASN1OctetString;
import org.spongy.asn1.ASN1Primitive;
import org.spongy.asn1.DEROctetString;
import org.spongy.math.p1606ec.ECCurve;
import org.spongy.math.p1606ec.ECPoint;
import org.spongy.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
public class X9ECPoint extends ASN1Object {

    /* JADX INFO: renamed from: c */
    public ECCurve f78743c;
    public final ASN1OctetString encoding;

    /* JADX INFO: renamed from: p */
    public ECPoint f78744p;

    public X9ECPoint(ECPoint eCPoint) {
        this(eCPoint, false);
    }

    public X9ECPoint(ECPoint eCPoint, boolean z) {
        this.f78744p = eCPoint.normalize();
        this.encoding = new DEROctetString(eCPoint.getEncoded(z));
    }

    public X9ECPoint(ECCurve eCCurve, byte[] bArr) {
        this.f78743c = eCCurve;
        this.encoding = new DEROctetString(Arrays.clone(bArr));
    }

    public X9ECPoint(ECCurve eCCurve, ASN1OctetString aSN1OctetString) {
        this(eCCurve, aSN1OctetString.getOctets());
    }

    public synchronized ECPoint getPoint() {
        try {
            if (this.f78744p == null) {
                this.f78744p = this.f78743c.decodePoint(this.encoding.getOctets()).normalize();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f78744p;
    }

    @Override // org.spongy.asn1.ASN1Object, org.spongy.asn1.ASN1Encodable
    public ASN1Primitive toASN1Primitive() {
        return this.encoding;
    }
}
