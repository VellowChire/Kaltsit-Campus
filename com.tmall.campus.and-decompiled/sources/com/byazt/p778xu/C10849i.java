package com.byazt.p778xu;

import com.byazt.p612qq.C9649t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.android.weex_framework.util.AtomString;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.byazt.xu.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1517, 73})
public final class C10849i implements HostnameVerifier {

    /* JADX INFO: renamed from: vf */
    public static final C10849i f49403vf = new C10849i();

    private C10849i() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return m53002vf(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    public boolean m53002vf(String str, X509Certificate x509Certificate) {
        if (C9649t.m46141t(str)) {
            return m52997a(str, x509Certificate);
        }
        return m52998t(str, x509Certificate);
    }

    /* JADX INFO: renamed from: a */
    private boolean m52997a(String str, X509Certificate x509Certificate) {
        List<String> listM53000vf = m53000vf(x509Certificate, 7);
        int size = listM53000vf.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(listM53000vf.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private boolean m52998t(String str, X509Certificate x509Certificate) {
        String strM52996vf;
        String lowerCase = str.toLowerCase(Locale.US);
        List<String> listM53000vf = m53000vf(x509Certificate, 2);
        int size = listM53000vf.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            if (m53001vf(lowerCase, listM53000vf.get(i))) {
                return true;
            }
            i++;
            z = true;
        }
        if (z || (strM52996vf = new C10848dt(x509Certificate.getSubjectX500Principal()).m52996vf(AdvanceSetting.CLEAR_NOTIFICATION)) == null) {
            return false;
        }
        return m53001vf(lowerCase, strM52996vf);
    }

    /* JADX INFO: renamed from: vf */
    public static List<String> m52999vf(X509Certificate x509Certificate) {
        List<String> listM53000vf = m53000vf(x509Certificate, 7);
        List<String> listM53000vf2 = m53000vf(x509Certificate, 2);
        ArrayList arrayList = new ArrayList(listM53000vf.size() + listM53000vf2.size());
        arrayList.addAll(listM53000vf);
        arrayList.addAll(listM53000vf2);
        return arrayList;
    }

    /* JADX INFO: renamed from: vf */
    private static List<String> m53000vf(X509Certificate x509Certificate, int i) {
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

    /* JADX INFO: renamed from: vf */
    public boolean m53001vf(String str, String str2) {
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
