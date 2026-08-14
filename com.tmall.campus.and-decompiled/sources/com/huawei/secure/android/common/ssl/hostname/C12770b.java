package com.huawei.secure.android.common.ssl.hostname;

import com.ali.user.mobile.rpc.ApiConstants;
import com.huawei.secure.android.common.ssl.util.C12777g;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.taobao.android.dinamic.DinamicConstant;
import com.taobao.android.weex_framework.common.MUSConstants;
import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.net.ssl.SSLException;
import kotlin.text.Typography;

/* JADX INFO: renamed from: com.huawei.secure.android.common.ssl.hostname.b */
/* JADX INFO: loaded from: classes5.dex */
public class C12770b {

    /* JADX INFO: renamed from: a */
    private static final Pattern f53888a = Pattern.compile("^(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)(\\.(25[0-5]|2[0-4]\\d|[0-1]?\\d?\\d)){3}$");

    /* JADX INFO: renamed from: b */
    private static final String[] f53889b;

    static {
        String[] strArr = {"ac", "co", "com", "ed", "edu", MUSConstants.ReturnTypes.f71281GO, "gouv", "gov", ApiConstants.ApiField.INFO, "lg", "ne", "net", DinamicConstant.OR_PREFIX, "org"};
        f53889b = strArr;
        Arrays.sort(strArr);
    }

    /* JADX INFO: renamed from: a */
    public static final void m57485a(String str, X509Certificate x509Certificate, boolean z) throws SSLException {
        String[] strArrM57488a = m57488a(x509Certificate);
        String[] strArrM57490b = m57490b(x509Certificate);
        C12777g.m57537a("", "cn is : " + Arrays.toString(strArrM57488a));
        C12777g.m57537a("", "san is : " + Arrays.toString(strArrM57490b));
        m57486a(str, strArrM57488a, strArrM57490b, z);
    }

    /* JADX INFO: renamed from: b */
    public static String[] m57490b(X509Certificate x509Certificate) {
        Collection<List<?>> subjectAlternativeNames;
        LinkedList linkedList = new LinkedList();
        try {
            subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
        } catch (CertificateParsingException e) {
            C12777g.m57538a("", "Error parsing certificate.", e);
            subjectAlternativeNames = null;
        }
        if (subjectAlternativeNames != null) {
            for (List<?> list : subjectAlternativeNames) {
                if (((Integer) list.get(0)).intValue() == 2) {
                    linkedList.add((String) list.get(1));
                }
            }
        }
        if (linkedList.isEmpty()) {
            return null;
        }
        String[] strArr = new String[linkedList.size()];
        linkedList.toArray(strArr);
        return strArr;
    }

    /* JADX INFO: renamed from: c */
    private static boolean m57491c(String str) {
        return f53888a.matcher(str).matches();
    }

    /* JADX INFO: renamed from: a */
    public static final void m57486a(String str, String[] strArr, String[] strArr2, boolean z) throws SSLException {
        String str2;
        LinkedList linkedList = new LinkedList();
        if (strArr != null && strArr.length > 0 && (str2 = strArr[0]) != null) {
            linkedList.add(str2);
        }
        if (strArr2 != null) {
            for (String str3 : strArr2) {
                if (str3 != null) {
                    linkedList.add(str3);
                }
            }
        }
        if (!linkedList.isEmpty()) {
            StringBuffer stringBuffer = new StringBuffer();
            String lowerCase = str.trim().toLowerCase(Locale.ENGLISH);
            Iterator it = linkedList.iterator();
            boolean zEquals = false;
            while (it.hasNext()) {
                String lowerCase2 = ((String) it.next()).toLowerCase(Locale.ENGLISH);
                stringBuffer.append(" <");
                stringBuffer.append(lowerCase2);
                stringBuffer.append(Typography.greater);
                if (it.hasNext()) {
                    stringBuffer.append(" OR");
                }
                if (lowerCase2.startsWith("*.") && lowerCase2.indexOf(46, 2) != -1 && m57487a(lowerCase2) && !m57491c(str)) {
                    boolean zEndsWith = lowerCase.endsWith(lowerCase2.substring(1));
                    if (zEndsWith && z) {
                        zEquals = m57489b(lowerCase) == m57489b(lowerCase2);
                    } else {
                        zEquals = zEndsWith;
                    }
                } else {
                    zEquals = lowerCase.equals(lowerCase2);
                }
                if (zEquals) {
                    break;
                }
            }
            if (zEquals) {
                return;
            }
            throw new SSLException("hostname in certificate didn't match: <" + str + "> !=" + ((Object) stringBuffer));
        }
        throw new SSLException("Certificate for <" + str + "> doesn't contain CN or DNS subjectAlt");
    }

    /* JADX INFO: renamed from: b */
    public static int m57489b(String str) {
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (str.charAt(i2) == '.') {
                i++;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m57487a(String str) {
        int length = str.length();
        if (length < 7 || length > 9) {
            return true;
        }
        int i = length - 3;
        if (str.charAt(i) == '.') {
            return Arrays.binarySearch(f53889b, str.substring(2, i)) < 0;
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public static String[] m57488a(X509Certificate x509Certificate) {
        List<String> listM57484b = new C12769a(x509Certificate.getSubjectX500Principal()).m57484b(AdvanceSetting.CLEAR_NOTIFICATION);
        if (listM57484b.isEmpty()) {
            return null;
        }
        String[] strArr = new String[listM57484b.size()];
        listM57484b.toArray(strArr);
        return strArr;
    }
}
