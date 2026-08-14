package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* JADX INFO: renamed from: com.huawei.hms.hatool.d0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12621d0 {

    /* JADX INFO: renamed from: c */
    public static C12621d0 f53282c;

    /* JADX INFO: renamed from: a */
    public String f53283a;

    /* JADX INFO: renamed from: b */
    public String f53284b;

    /* JADX INFO: renamed from: f */
    public static C12621d0 m56749f() {
        if (f53282c == null) {
            m56750g();
        }
        return f53282c;
    }

    /* JADX INFO: renamed from: g */
    public static synchronized void m56750g() {
        if (f53282c == null) {
            f53282c = new C12621d0();
        }
    }

    /* JADX INFO: renamed from: a */
    public String m56751a() {
        if (TextUtils.isEmpty(this.f53283a)) {
            this.f53283a = m56755c();
        }
        return this.f53283a;
    }

    /* JADX INFO: renamed from: a */
    public final String m56752a(String str) {
        String strDecrypt = m56758e() ? AesGcmKS.decrypt("analytics_keystore", str) : "";
        if (TextUtils.isEmpty(strDecrypt)) {
            C12672y.m57055c("hmsSdk", "deCrypt work key first");
            strDecrypt = C12620d.m56747a(str, m56757d());
            if (TextUtils.isEmpty(strDecrypt)) {
                strDecrypt = EncryptUtil.generateSecureRandomStr(16);
                m56756c(m56753b(strDecrypt));
                if (m56758e()) {
                    C12618c0.m56730d();
                }
            } else if (m56758e()) {
                m56756c(m56753b(strDecrypt));
                C12618c0.m56730d();
            }
        }
        return strDecrypt;
    }

    /* JADX INFO: renamed from: b */
    public final String m56753b(String str) {
        return m56758e() ? AesGcmKS.encrypt("analytics_keystore", str) : C12620d.m56748b(str, m56757d());
    }

    /* JADX INFO: renamed from: b */
    public void m56754b() {
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        if (m56756c(m56753b(strGenerateSecureRandomStr))) {
            this.f53283a = strGenerateSecureRandomStr;
        }
    }

    /* JADX INFO: renamed from: c */
    public final String m56755c() {
        String strM56800a = C12630g0.m56800a(AbstractC12614b.m56702f(), "Privacy_MY", "PrivacyData", "");
        if (!TextUtils.isEmpty(strM56800a)) {
            return m56752a(strM56800a);
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        m56756c(m56753b(strGenerateSecureRandomStr));
        return strGenerateSecureRandomStr;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m56756c(String str) {
        C12672y.m57055c("hmsSdk", "refresh sp aes key");
        if (TextUtils.isEmpty(str)) {
            C12672y.m57055c("hmsSdk", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        C12630g0.m56805b(AbstractC12614b.m56702f(), "Privacy_MY", "PrivacyData", str);
        C12630g0.m56804b(AbstractC12614b.m56702f(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }

    /* JADX INFO: renamed from: d */
    public final String m56757d() {
        if (TextUtils.isEmpty(this.f53284b)) {
            this.f53284b = new C12618c0().m56731a();
        }
        return this.f53284b;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m56758e() {
        return true;
    }
}
