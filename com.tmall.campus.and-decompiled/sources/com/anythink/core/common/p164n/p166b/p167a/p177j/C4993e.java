package com.anythink.core.common.p164n.p166b.p167a.p177j;

import com.anythink.core.common.p164n.p166b.p167a.C4955c;
import com.taobao.android.weex_framework.util.AtomString;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.anythink.core.common.n.b.a.j.e */
/* JADX INFO: loaded from: classes2.dex */
public final class C4993e implements HostnameVerifier {

    /* JADX INFO: renamed from: a */
    public static final C4993e f16016a = new C4993e();

    /* JADX INFO: renamed from: b */
    private static final int f16017b = 2;

    /* JADX INFO: renamed from: c */
    private static final int f16018c = 7;

    private C4993e() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public final boolean verify(String str, SSLSession sSLSession) {
        try {
            return m12447a(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m12447a(String str, X509Certificate x509Certificate) {
        if (C4955c.m12100c(str)) {
            return m12448b(str, x509Certificate);
        }
        return m12449c(str, x509Certificate);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m12448b(String str, X509Certificate x509Certificate) {
        List<String> listM12445a = m12445a(x509Certificate, 7);
        int size = listM12445a.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(listM12445a.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m12449c(String str, X509Certificate x509Certificate) {
        String lowerCase = str.toLowerCase(Locale.US);
        Iterator<String> it = m12445a(x509Certificate, 2).iterator();
        while (it.hasNext()) {
            if (m12446a(lowerCase, it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static List<String> m12444a(X509Certificate x509Certificate) {
        List<String> listM12445a = m12445a(x509Certificate, 7);
        List<String> listM12445a2 = m12445a(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(listM12445a.size() + listM12445a2.size());
        arrayList.addAll(listM12445a);
        arrayList.addAll(listM12445a2);
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m12445a(X509Certificate x509Certificate, int i) {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.emptyList();
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.emptyList();
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m12446a(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str + '.';
            }
            if (!str2.endsWith(".")) {
                str2 = str2 + '.';
            }
            String lowerCase = str2.toLowerCase(Locale.US);
            if (!lowerCase.contains(AtomString.ATOM__star_)) {
                return str.equals(lowerCase);
            }
            if (!lowerCase.startsWith("*.") || lowerCase.indexOf(42, 1) != -1 || str.length() < lowerCase.length() || "*.".equals(lowerCase)) {
                return false;
            }
            String strSubstring = lowerCase.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || str.lastIndexOf(46, length - 1) == -1;
        }
        return false;
    }
}
