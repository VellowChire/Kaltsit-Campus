package com.huawei.secure.android.common.ssl.util;

import android.net.http.SslCertificate;
import java.io.ByteArrayInputStream;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Principal;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateFactory;
import java.security.cert.CertificateNotYetValidException;
import java.security.cert.X509CRL;
import java.security.cert.X509CRLEntry;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.util.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12772b {

    /* JADX INFO: renamed from: a */
    private static final String f53909a = "b";

    /* JADX INFO: renamed from: b */
    private static final int f53910b = 5;

    /* JADX INFO: renamed from: a */
    public static X509Certificate m57507a(String str) {
        try {
            return (X509Certificate) CertificateFactory.getInstance("X509").generateCertificate(new ByteArrayInputStream(str.getBytes()));
        } catch (CertificateException e) {
            C12777g.m57539b(f53909a, "generateX509FromStr: CertificateException" + e.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m57515b(X509Certificate[] x509CertificateArr) {
        Date date = new Date();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            try {
                x509Certificate.checkValidity(date);
            } catch (CertificateExpiredException e) {
                e = e;
                C12777g.m57539b(f53909a, "verifyCertificateDate: exception : " + e.getMessage());
                return false;
            } catch (CertificateNotYetValidException e2) {
                e = e2;
                C12777g.m57539b(f53909a, "verifyCertificateDate: exception : " + e.getMessage());
                return false;
            } catch (Exception e3) {
                C12777g.m57539b(f53909a, "verifyCertificateDate : exception : " + e3.getMessage());
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57512a(X509Certificate x509Certificate, X509Certificate[] x509CertificateArr, X509CRL x509crl, String str) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        return !m57511a(x509Certificate, x509CertificateArr) && !m57514a(x509CertificateArr, x509crl) && m57509a(x509CertificateArr[x509CertificateArr.length - 1], str) && m57515b(x509CertificateArr);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57514a(X509Certificate[] x509CertificateArr, X509CRL x509crl) {
        ArrayList arrayList = new ArrayList();
        for (X509Certificate x509Certificate : x509CertificateArr) {
            arrayList.add(x509Certificate.getSerialNumber());
        }
        if (x509crl == null) {
            return true;
        }
        try {
            Set<? extends X509CRLEntry> revokedCertificates = x509crl.getRevokedCertificates();
            if (revokedCertificates == null || revokedCertificates.isEmpty()) {
                return true;
            }
            Iterator<? extends X509CRLEntry> it = revokedCertificates.iterator();
            while (it.hasNext()) {
                if (arrayList.contains(it.next().getSerialNumber())) {
                    C12777g.m57539b(f53909a, "verify: certificate revoked");
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            C12777g.m57539b(f53909a, "verify: revoked verify exception : " + e.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57509a(X509Certificate x509Certificate, String str) {
        if (str.equals(x509Certificate.getSubjectDN().getName())) {
            return true;
        }
        C12777g.m57539b(f53909a, "verify: subject name is error");
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57510a(X509Certificate x509Certificate, X509Certificate x509Certificate2) {
        try {
            x509Certificate2.verify(x509Certificate.getPublicKey());
            if (m57515b(new X509Certificate[]{x509Certificate, x509Certificate2})) {
                return true;
            }
            C12777g.m57539b(f53909a, "verify: date not right");
            return false;
        } catch (InvalidKeyException e) {
            C12777g.m57539b(f53909a, "verify: publickey InvalidKeyException " + e.getMessage());
            return false;
        } catch (NoSuchAlgorithmException e2) {
            C12777g.m57539b(f53909a, "verify: publickey NoSuchAlgorithmException " + e2.getMessage());
            return false;
        } catch (NoSuchProviderException e3) {
            C12777g.m57539b(f53909a, "verify: publickey NoSuchProviderException " + e3.getMessage());
            return false;
        } catch (SignatureException e4) {
            C12777g.m57539b(f53909a, "verify: publickey SignatureException " + e4.getMessage());
            return false;
        } catch (CertificateException e5) {
            C12777g.m57539b(f53909a, "verify: publickey CertificateException " + e5.getMessage());
            return false;
        } catch (Exception e6) {
            C12777g.m57539b(f53909a, "verify: Exception " + e6.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57511a(X509Certificate x509Certificate, X509Certificate[] x509CertificateArr) throws NoSuchAlgorithmException, SignatureException, InvalidKeyException, CertificateException, NoSuchProviderException {
        Principal principal = null;
        int i = 0;
        while (i < x509CertificateArr.length) {
            X509Certificate x509Certificate2 = x509CertificateArr[i];
            Principal issuerDN = x509Certificate2.getIssuerDN();
            Principal subjectDN = x509Certificate2.getSubjectDN();
            if (principal != null) {
                if (issuerDN.equals(principal)) {
                    x509CertificateArr[i].verify(x509CertificateArr[i - 1].getPublicKey());
                } else {
                    C12777g.m57539b(f53909a, "verify: principalIssuer not match");
                    return false;
                }
            }
            i++;
            principal = subjectDN;
        }
        return m57510a(x509Certificate, x509CertificateArr[0]) && m57515b(x509CertificateArr) && m57508a(x509Certificate) && m57513a(x509CertificateArr);
    }

    /* JADX INFO: renamed from: a */
    public static X509Certificate m57506a(SslCertificate sslCertificate) {
        byte[] byteArray = SslCertificate.saveState(sslCertificate).getByteArray("x509-certificate");
        if (byteArray != null) {
            try {
                return (X509Certificate) CertificateFactory.getInstance("X.509").generateCertificate(new ByteArrayInputStream(byteArray));
            } catch (CertificateException e) {
                C12777g.m57538a(f53909a, "exception", e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57513a(X509Certificate[] x509CertificateArr) {
        for (int i = 0; i < x509CertificateArr.length - 1; i++) {
            if (!m57508a(x509CertificateArr[i])) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57508a(X509Certificate x509Certificate) {
        if (x509Certificate == null || x509Certificate.getBasicConstraints() == -1) {
            return false;
        }
        return x509Certificate.getKeyUsage()[5];
    }
}
