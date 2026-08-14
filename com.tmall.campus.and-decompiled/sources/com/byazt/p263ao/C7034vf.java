package com.byazt.p263ao;

import androidx.core.view.PointerIconCompat;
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
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* JADX INFO: renamed from: com.byazt.ao.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, PointerIconCompat.TYPE_HORIZONTAL_DOUBLE_ARROW, 16})
public final class C7034vf implements HostnameVerifier {

    /* JADX INFO: renamed from: vf */
    public static final C7034vf f28543vf = new C7034vf();

    /* JADX INFO: renamed from: a */
    public static final Pattern f28542a = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    private C7034vf() {
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        try {
            return m27054vf(str, (X509Certificate) sSLSession.getPeerCertificates()[0]);
        } catch (SSLException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: vf */
    private boolean m27054vf(String str, X509Certificate x509Certificate) {
        if (m27052vf(str)) {
            return m27049a(str, x509Certificate);
        }
        return m27050t(str, x509Certificate);
    }

    /* JADX INFO: renamed from: a */
    private boolean m27049a(String str, X509Certificate x509Certificate) {
        List<String> listM27051vf = m27051vf(x509Certificate, 7);
        int size = listM27051vf.size();
        for (int i = 0; i < size; i++) {
            if (str.equalsIgnoreCase(listM27051vf.get(i))) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t */
    private boolean m27050t(String str, X509Certificate x509Certificate) {
        String strM27039vf;
        String lowerCase = str.toLowerCase(Locale.US);
        List<String> listM27051vf = m27051vf(x509Certificate, 2);
        int size = listM27051vf.size();
        int i = 0;
        boolean z = false;
        while (i < size) {
            if (m27053vf(lowerCase, listM27051vf.get(i))) {
                return true;
            }
            i++;
            z = true;
        }
        if (z || (strM27039vf = new C7031a(x509Certificate.getSubjectX500Principal()).m27039vf(AdvanceSetting.CLEAR_NOTIFICATION)) == null) {
            return false;
        }
        return m27053vf(lowerCase, strM27039vf);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m27052vf(String str) {
        return f28542a.matcher(str).matches();
    }

    /* JADX INFO: renamed from: vf */
    private static List<String> m27051vf(X509Certificate x509Certificate, int i) {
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
    private boolean m27053vf(String str, String str2) {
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
