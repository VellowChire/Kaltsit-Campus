package org.spongy.jcajce.util;

import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes9.dex */
public interface JcaJceHelper {
    CertificateFactory createCertificateFactory(String str) throws CertificateException, NoSuchProviderException;
}
