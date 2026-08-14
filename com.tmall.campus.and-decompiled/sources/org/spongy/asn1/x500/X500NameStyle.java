package org.spongy.asn1.x500;

/* JADX INFO: loaded from: classes8.dex */
public interface X500NameStyle {
    boolean areEqual(X500Name x500Name, X500Name x500Name2);

    int calculateHashCode(X500Name x500Name);

    String toString(X500Name x500Name);
}
