package org.spongy.asn1;

import java.util.Vector;

/* JADX INFO: loaded from: classes8.dex */
public class ASN1EncodableVector {

    /* JADX INFO: renamed from: v */
    public final Vector f78680v = new Vector();

    public void add(ASN1Encodable aSN1Encodable) {
        this.f78680v.addElement(aSN1Encodable);
    }

    public ASN1Encodable get(int i) {
        return (ASN1Encodable) this.f78680v.elementAt(i);
    }

    public int size() {
        return this.f78680v.size();
    }
}
