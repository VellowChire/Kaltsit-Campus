package org.spongy.pqc.jcajce.provider.util;

import org.spongy.asn1.ASN1Encodable;
import org.spongy.asn1.x509.AlgorithmIdentifier;
import org.spongy.asn1.x509.SubjectPublicKeyInfo;

/* JADX INFO: loaded from: classes9.dex */
public class KeyUtil {
    public static byte[] getEncodedSubjectPublicKeyInfo(AlgorithmIdentifier algorithmIdentifier, ASN1Encodable aSN1Encodable) {
        try {
            return getEncodedSubjectPublicKeyInfo(new SubjectPublicKeyInfo(algorithmIdentifier, aSN1Encodable));
        } catch (Exception unused) {
            return null;
        }
    }

    public static byte[] getEncodedSubjectPublicKeyInfo(SubjectPublicKeyInfo subjectPublicKeyInfo) {
        try {
            return subjectPublicKeyInfo.getEncoded("DER");
        } catch (Exception unused) {
            return null;
        }
    }
}
