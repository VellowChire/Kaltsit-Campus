package com.huawei.hms.opendevice;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.android.hms.openid.C12454R;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.IOUtils;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.RootKeyUtil;
import com.huawei.secure.android.common.encrypt.utils.WorkKeyCryptUtil;
import com.huawei.secure.android.common.util.IOUtil;
import com.kuaishou.weapon.p887p0.C13009t;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.Writer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.opendevice.c */
/* JADX INFO: compiled from: SecretUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12679c {

    /* JADX INFO: renamed from: a */
    public static final String f53451a = "c";

    /* JADX INFO: renamed from: b */
    public static RootKeyUtil f53452b;

    /* JADX INFO: renamed from: c */
    public static Map<String, String> f53453c = new HashMap();

    /* JADX INFO: renamed from: d */
    public static final Object f53454d = new Object();

    /* JADX INFO: renamed from: a */
    public static String m57081a() {
        return "2A57086C86EF54970C1E6EB37BFC72B1";
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m57085a(Context context) {
        byte[] bArrM57079a = AbstractC12677a.m57079a(context.getString(C12454R.string.push_cat_head));
        byte[] bArrM57079a2 = AbstractC12677a.m57079a(context.getString(C12454R.string.push_cat_body));
        return m57086a(m57087a(m57087a(bArrM57079a, bArrM57079a2), AbstractC12677a.m57079a(m57081a())));
    }

    /* JADX INFO: renamed from: b */
    public static RootKeyUtil m57088b(Context context) {
        if (f53452b == null) {
            if (m57097g()) {
                f53452b = RootKeyUtil.newInstance(m57090c(), m57092d(), m57089b(), m57096f());
            } else {
                HMSLog.m57340w(f53451a, "root key util is null, init root key.");
                m57093d(context);
            }
        }
        return f53452b;
    }

    /* JADX INFO: renamed from: c */
    public static String m57091c(Context context) {
        if (!m57097g()) {
            HMSLog.m57339i(f53451a, "work key is empty, execute init.");
            m57093d(context);
        }
        return WorkKeyCryptUtil.decryptWorkKey(m57094e(), m57088b(context));
    }

    /* JADX INFO: renamed from: d */
    public static void m57093d(Context context) {
        synchronized (f53454d) {
            try {
                m57095e(context.getApplicationContext());
                if (m57097g()) {
                    HMSLog.m57339i(f53451a, "The local secret is already in separate file mode.");
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append(C12692p.m57139a(context.getApplicationContext()));
                sb.append("/shared_prefs/LocalAvengers.xml");
                File file = new File(sb.toString());
                if (file.exists()) {
                    IOUtil.deleteSecure(file);
                    HMSLog.m57339i(f53451a, "destroy C, delete file LocalAvengers.xml.");
                }
                byte[] bArrGenerateSecureRandom = EncryptUtil.generateSecureRandom(32);
                byte[] bArrGenerateSecureRandom2 = EncryptUtil.generateSecureRandom(32);
                byte[] bArrGenerateSecureRandom3 = EncryptUtil.generateSecureRandom(32);
                byte[] bArrGenerateSecureRandom4 = EncryptUtil.generateSecureRandom(32);
                String strM57078a = AbstractC12677a.m57078a(bArrGenerateSecureRandom);
                String strM57078a2 = AbstractC12677a.m57078a(bArrGenerateSecureRandom2);
                String strM57078a3 = AbstractC12677a.m57078a(bArrGenerateSecureRandom3);
                f53452b = RootKeyUtil.newInstance(strM57078a, strM57078a2, strM57078a3, bArrGenerateSecureRandom4);
                m57084a(strM57078a, strM57078a2, strM57078a3, AbstractC12677a.m57078a(bArrGenerateSecureRandom4), WorkKeyCryptUtil.encryptWorkKey(AbstractC12677a.m57078a(EncryptUtil.generateSecureRandom(32)), f53452b), context);
                HMSLog.m57339i(f53451a, "generate D.");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m57095e(Context context) throws Throwable {
        if (m57097g()) {
            HMSLog.m57339i(f53451a, "secretKeyCache not empty.");
            return;
        }
        f53453c.clear();
        String strM57139a = C12692p.m57139a(context);
        if (TextUtils.isEmpty(strM57139a)) {
            return;
        }
        String strM57149a = AbstractC12695s.m57149a(strM57139a + "/files/math/m");
        String strM57149a2 = AbstractC12695s.m57149a(strM57139a + "/files/panda/p");
        String strM57149a3 = AbstractC12695s.m57149a(strM57139a + "/files/panda/d");
        String strM57149a4 = AbstractC12695s.m57149a(strM57139a + "/files/math/t");
        String strM57149a5 = AbstractC12695s.m57149a(strM57139a + "/files/s");
        if (C12696t.m57153a(strM57149a, strM57149a2, strM57149a3, strM57149a4, strM57149a5)) {
            f53453c.put(C13009t.f54752m, strM57149a);
            f53453c.put("p", strM57149a2);
            f53453c.put("d", strM57149a3);
            f53453c.put("t", strM57149a4);
            f53453c.put("s", strM57149a5);
        }
    }

    /* JADX INFO: renamed from: f */
    public static String m57096f() {
        return m57082a("t");
    }

    /* JADX INFO: renamed from: g */
    public static boolean m57097g() {
        return !TextUtils.isEmpty(m57094e());
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m57087a(byte[] bArr, byte[] bArr2) {
        if (bArr != null && bArr2 != null && bArr.length != 0 && bArr2.length != 0) {
            int length = bArr.length;
            if (length != bArr2.length) {
                return new byte[0];
            }
            byte[] bArr3 = new byte[length];
            for (int i = 0; i < length; i++) {
                bArr3[i] = (byte) (bArr[i] ^ bArr2[i]);
            }
            return bArr3;
        }
        return new byte[0];
    }

    /* JADX INFO: renamed from: c */
    public static String m57090c() {
        return m57082a(C13009t.f54752m);
    }

    /* JADX INFO: renamed from: b */
    public static String m57089b() {
        return m57082a("d");
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m57086a(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            for (int i = 0; i < bArr.length; i++) {
                bArr[i] = (byte) (bArr[i] >> 2);
            }
            return bArr;
        }
        return new byte[0];
    }

    /* JADX INFO: renamed from: a */
    public static void m57084a(String str, String str2, String str3, String str4, String str5, Context context) throws Throwable {
        String strM57139a = C12692p.m57139a(context.getApplicationContext());
        if (TextUtils.isEmpty(strM57139a)) {
            return;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(strM57139a);
            sb.append("/files/math/m");
            m57083a(C13009t.f54752m, str, sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strM57139a);
            sb2.append("/files/panda/p");
            m57083a("p", str2, sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strM57139a);
            sb3.append("/files/panda/d");
            m57083a("d", str3, sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(strM57139a);
            sb4.append("/files/math/t");
            m57083a("t", str4, sb4.toString());
            StringBuilder sb5 = new StringBuilder();
            sb5.append(strM57139a);
            sb5.append("/files/s");
            m57083a("s", str5, sb5.toString());
        } catch (IOException unused) {
            HMSLog.m57337e(f53451a, "save key IOException.");
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m57094e() {
        return m57082a("s");
    }

    /* JADX INFO: renamed from: d */
    public static String m57092d() {
        return m57082a("p");
    }

    /* JADX INFO: renamed from: a */
    public static void m57083a(String str, String str2, String str3) throws Throwable {
        OutputStreamWriter outputStreamWriter;
        HMSLog.m57339i(f53451a, "save local secret key.");
        BufferedWriter bufferedWriter = null;
        try {
            File file = new File(str3);
            AbstractC12695s.m57151a(file);
            outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), "UTF-8");
            try {
                BufferedWriter bufferedWriter2 = new BufferedWriter(outputStreamWriter);
                try {
                    bufferedWriter2.write(str2);
                    bufferedWriter2.flush();
                    f53453c.put(str, str2);
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter2);
                } catch (Throwable th) {
                    th = th;
                    bufferedWriter = bufferedWriter2;
                    IOUtils.closeQuietly((Writer) outputStreamWriter);
                    IOUtils.closeQuietly((Writer) bufferedWriter);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            outputStreamWriter = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m57082a(String str) {
        String str2 = f53453c.get(str);
        return TextUtils.isEmpty(str2) ? "" : str2;
    }
}
