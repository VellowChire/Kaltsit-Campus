package org.spongy.asn1;

/* JADX INFO: loaded from: classes8.dex */
public class BERFactory {
    public static final BERSequence EMPTY_SEQUENCE = new BERSequence();
    public static final BERSet EMPTY_SET = new BERSet();

    public static BERSequence createSequence(ASN1EncodableVector aSN1EncodableVector) {
        return aSN1EncodableVector.size() < 1 ? EMPTY_SEQUENCE : new BERSequence(aSN1EncodableVector);
    }
}
