package com.ubix.ssp.p1504ad.core.util.myoaid.impl.huawei;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.anythink.core.common.p117d.C4559i;
import com.ubix.ssp.p1504ad.p1509e.p1531v.C23329t;
import java.io.UnsupportedEncodingException;
import java.lang.ref.SoftReference;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.util.Locale;
import javax.crypto.Cipher;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.PBEKeySpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.e */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractC23155e {

    /* JADX INFO: renamed from: a */
    private static final byte[] f71744a = new byte[0];

    /* JADX INFO: renamed from: b */
    private static final byte[] f71745b = new byte[0];

    /* JADX INFO: renamed from: c */
    private static SoftReference<byte[]> f71746c;

    /* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.e$a */
    public static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ b f71747a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f71748b;

        public a(b bVar, String str) {
            this.f71747a = bVar;
            this.f71748b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f71747a.m78952d(this.f71748b);
        }
    }

    /* JADX INFO: renamed from: com.ubix.ssp.ad.core.util.myoaid.impl.huawei.e$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static final Long f71749a = Long.valueOf(C4559i.l.f11441c);

        /* JADX INFO: renamed from: b */
        private static final byte[] f71750b = new byte[0];

        /* JADX INFO: renamed from: c */
        private static volatile b f71751c;

        /* JADX INFO: renamed from: d */
        private SharedPreferences f71752d;

        /* JADX INFO: renamed from: e */
        private SharedPreferences f71753e;

        /* JADX INFO: renamed from: f */
        private SharedPreferences f71754f;

        /* JADX INFO: renamed from: g */
        private final byte[] f71755g = new byte[0];

        /* JADX INFO: renamed from: h */
        private final byte[] f71756h = new byte[0];

        /* JADX INFO: renamed from: i */
        private final byte[] f71757i = new byte[0];

        /* JADX INFO: renamed from: j */
        private Context f71758j;

        private b(Context context) {
            this.f71752d = null;
            this.f71753e = null;
            this.f71754f = null;
            try {
                this.f71758j = context.getApplicationContext();
                Context contextM78957a = AbstractC23156f.m78957a(context);
                this.f71752d = contextM78957a.getSharedPreferences("identifier_sp_story_book_file", 4);
                this.f71753e = contextM78957a.getSharedPreferences("identifier_hiad_sp_bed_rock_file", 4);
                this.f71754f = contextM78957a.getSharedPreferences("identifier_hiad_sp_red_stone_file", 4);
            } catch (Throwable th) {
                Log.w("Aes128", "get SharedPreference error: " + th.getClass().getSimpleName());
            }
        }

        /* JADX INFO: renamed from: a */
        public static b m78944a(Context context) {
            b bVar;
            if (f71751c != null) {
                return f71751c;
            }
            synchronized (f71750b) {
                try {
                    if (f71751c == null) {
                        f71751c = new b(context);
                    }
                    bVar = f71751c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return bVar;
        }

        /* JADX INFO: renamed from: a */
        public String m78945a() {
            synchronized (this.f71756h) {
                try {
                    SharedPreferences sharedPreferences = this.f71754f;
                    if (sharedPreferences == null) {
                        return "";
                    }
                    String string = sharedPreferences.getString("read_first_chapter", "");
                    if (TextUtils.isEmpty(string)) {
                        return string;
                    }
                    return AbstractC23155e.m78933c(string, AbstractC23155e.m78943f(this.f71758j));
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: a */
        public void m78946a(String str) {
            synchronized (this.f71756h) {
                try {
                    if (this.f71754f != null) {
                        byte[] bArrM78943f = AbstractC23155e.m78943f(this.f71758j);
                        this.f71754f.edit().putString("read_first_chapter", AbstractC23155e.m78938d(str, bArrM78943f)).apply();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m78947b() {
            synchronized (this.f71757i) {
                try {
                    SharedPreferences sharedPreferences = this.f71752d;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putLong("read_first_chapter_time", System.currentTimeMillis()).apply();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m78948b(String str) {
            synchronized (this.f71755g) {
                try {
                    SharedPreferences sharedPreferences = this.f71753e;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("get_a_book", str).commit();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public void m78949c(String str) {
            synchronized (this.f71757i) {
                try {
                    SharedPreferences sharedPreferences = this.f71752d;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putString("catch_a_cat", str).commit();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: c */
        public boolean m78950c() {
            synchronized (this.f71757i) {
                try {
                    SharedPreferences sharedPreferences = this.f71752d;
                    if (sharedPreferences == null) {
                        return false;
                    }
                    long j = sharedPreferences.getLong("read_first_chapter_time", -1L);
                    if (j < 0) {
                        return false;
                    }
                    return j + f71749a.longValue() > System.currentTimeMillis();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m78951d() {
            synchronized (this.f71757i) {
                try {
                    SharedPreferences sharedPreferences = this.f71752d;
                    if (sharedPreferences != null) {
                        sharedPreferences.edit().putBoolean("has_read_first_chapter", true).apply();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public void m78952d(String str) {
            synchronized (this.f71757i) {
                this.f71752d.edit().putString("read_second_chapter", str).apply();
            }
        }

        /* JADX INFO: renamed from: e */
        public boolean m78953e() {
            boolean z;
            synchronized (this.f71757i) {
                SharedPreferences sharedPreferences = this.f71752d;
                z = false;
                if (sharedPreferences != null) {
                    z = sharedPreferences.getBoolean("has_read_first_chapter", false);
                }
            }
            return z;
        }

        /* JADX INFO: renamed from: f */
        public String m78954f() {
            String string;
            synchronized (this.f71755g) {
                SharedPreferences sharedPreferences = this.f71753e;
                string = sharedPreferences != null ? sharedPreferences.getString("get_a_book", null) : null;
            }
            return string;
        }

        /* JADX INFO: renamed from: g */
        public String m78955g() {
            synchronized (this.f71757i) {
                SharedPreferences sharedPreferences = this.f71752d;
                if (sharedPreferences == null) {
                    return null;
                }
                String string = sharedPreferences.getString("catch_a_cat", null);
                if (string == null) {
                    string = AbstractC23155e.m78939d(AbstractC23155e.m78940d());
                    m78949c(string);
                }
                return string;
            }
        }

        /* JADX INFO: renamed from: h */
        public String m78956h() {
            String string;
            synchronized (this.f71757i) {
                string = this.f71752d.getString("read_second_chapter", "");
            }
            return string;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m78912a(Context context) {
        String strM78913a;
        if (context == null) {
            return "";
        }
        synchronized (f71745b) {
            try {
                b bVarM78944a = b.m78944a(context);
                String strM78954f = bVarM78944a.m78954f();
                if (strM78954f != null) {
                    String strM78933c = m78933c(strM78954f, m78936c(context));
                    strM78913a = TextUtils.isEmpty(strM78933c) ? m78913a(context, bVarM78944a) : strM78933c;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return strM78913a;
    }

    /* JADX INFO: renamed from: a */
    private static String m78913a(Context context, b bVar) {
        String strM78939d = m78939d(m78917a());
        bVar.m78948b(m78938d(strM78939d, m78936c(context)));
        return strM78939d;
    }

    /* JADX INFO: renamed from: a */
    public static String m78914a(String str, String str2) {
        String strM78933c;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        synchronized (f71744a) {
            try {
                strM78933c = m78933c(str, m78931b(str2));
            } catch (Throwable th) {
                Log.w("Aes128", "decrypt oaid ex: " + th.getClass().getSimpleName());
                return null;
            }
        }
        return strM78933c;
    }

    /* JADX INFO: renamed from: a */
    private static String m78915a(String str, byte[] bArr) {
        byte[] bArrM78918a;
        byte[] bArrM78922a;
        if (TextUtils.isEmpty(str) || bArr == null || bArr.length < 16 || !m78935c() || (bArrM78922a = m78922a(str, bArr, (bArrM78918a = m78918a(12)))) == null || bArrM78922a.length == 0) {
            return "";
        }
        return m78939d(bArrM78918a) + m78939d(bArrM78922a);
    }

    /* JADX INFO: renamed from: a */
    private static boolean m78916a(byte[] bArr) {
        return bArr != null && bArr.length >= 12;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m78917a() {
        return m78918a(16);
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m78918a(int i) {
        byte[] bArr = new byte[i];
        m78928b().nextBytes(bArr);
        return bArr;
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m78919a(Context context, String str) {
        return m78921a(str, "245d64e65dc9fe70d4d62aa6b941221fa92a3fb07db7a4858e43bf1dbf2972e9", "9b38b1ce5d9b5bba1a6539ad75eae153555c74f5b95e6cdfe5019a6a0e56f466");
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m78920a(String str) {
        byte[] bArr = new byte[0];
        try {
            return m78931b(str);
        } catch (Throwable th) {
            Log.e("Aes128", "hex string 2 byte: " + th.getClass().getSimpleName());
            return bArr;
        }
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m78921a(String str, String str2, String str3) {
        byte[] bArrM78920a = m78920a(str);
        byte[] bArrM78920a2 = m78920a(str2);
        return m78923a(m78923a(bArrM78920a, bArrM78920a2), m78920a(str3));
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m78922a(String str, byte[] bArr, byte[] bArr2) {
        if (!TextUtils.isEmpty(str) && m78929b(bArr) && m78916a(bArr2) && m78935c()) {
            try {
                return m78924a(str.getBytes("UTF-8"), bArr, bArr2);
            } catch (UnsupportedEncodingException e) {
                Log.e("Aes128", "GCM encrypt data error" + e.getMessage());
            }
        } else {
            C23329t.m80223e("Aes128", "gcm encrypt param is not right");
        }
        return new byte[0];
    }

    /* JADX INFO: renamed from: a */
    private static byte[] m78923a(byte[] bArr, byte[] bArr2) {
        if (bArr.length <= bArr2.length) {
            bArr2 = bArr;
            bArr = bArr2;
        }
        int length = bArr.length;
        int length2 = bArr2.length;
        byte[] bArr3 = new byte[length];
        int i = 0;
        while (i < length2) {
            bArr3[i] = (byte) (bArr2[i] ^ bArr[i]);
            i++;
        }
        while (i < bArr.length) {
            bArr3[i] = bArr[i];
            i++;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m78924a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        String str;
        if (bArr == null || bArr.length == 0) {
            str = "encrypt, contentBytes invalid.";
        } else if (bArr2 == null || bArr2.length < 16) {
            str = "encrypt, keyBytes invalid.";
        } else if (!m78935c()) {
            str = "encrypt, osVersion too low.";
        } else if (bArr3 == null || bArr3.length < 12) {
            str = "encrypt, random invalid.";
        } else {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr2, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                cipher.init(1, secretKeySpec, m78934c(bArr3));
                return cipher.doFinal(bArr);
            } catch (GeneralSecurityException e) {
                Log.e("Aes128", "GCM encrypt data error" + e.getMessage());
            }
        }
        C23329t.m80223e("Aes128", str);
        return new byte[0];
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m78925a(char[] cArr, byte[] bArr) {
        return SecretKeyFactory.getInstance(Build.VERSION.SDK_INT > 26 ? "PBKDF2WithHmacSHA256" : "PBKDF2WithHmacSHA1").generateSecret(new PBEKeySpec(cArr, bArr, 10000, 256)).getEncoded();
    }

    /* JADX INFO: renamed from: b */
    private static String m78926b(int i) {
        try {
            SecureRandom secureRandomM78928b = m78928b();
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(Integer.toHexString(secureRandomM78928b.nextInt(16)));
            }
            return sb.toString();
        } catch (Throwable th) {
            Log.w("Aes128", "generate aes key1 err:" + th.getClass().getSimpleName());
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m78927b(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length >= 16 && m78935c()) {
            try {
                SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
                Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
                String strM78932c = m78932c(str);
                String strM78937d = m78937d(str);
                if (TextUtils.isEmpty(strM78932c) || TextUtils.isEmpty(strM78937d)) {
                    C23329t.m80223e("Aes128", "ivParameter or encrypedWord is null");
                    return "";
                }
                cipher.init(2, secretKeySpec, m78934c(m78920a(strM78932c)));
                return new String(cipher.doFinal(m78920a(strM78937d)), "UTF-8");
            } catch (UnsupportedEncodingException e) {
                e = e;
                Log.e("Aes128", "GCM decrypt data exception: " + e.getMessage());
                return "";
            } catch (GeneralSecurityException e2) {
                e = e2;
                Log.e("Aes128", "GCM decrypt data exception: " + e.getMessage());
                return "";
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: b */
    private static SecureRandom m78928b() {
        SecureRandom instanceStrong;
        try {
            instanceStrong = SecureRandom.getInstanceStrong();
        } catch (Exception e) {
            Log.w("Aes128", "getInstanceStrong, exception: " + e.getClass().getSimpleName());
            instanceStrong = null;
        }
        return instanceStrong == null ? new SecureRandom() : instanceStrong;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m78929b(byte[] bArr) {
        return bArr != null && bArr.length >= 16;
    }

    /* JADX INFO: renamed from: b */
    private static byte[] m78930b(Context context) {
        C23329t.m80223e("Aes128", "regenerateWorkKey");
        b.m78944a(context).m78948b("");
        return m78920a(m78912a(context));
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m78931b(String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return new byte[0];
        }
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        int length = upperCase.length() / 2;
        byte[] bArr = new byte[length];
        byte[] bytes = upperCase.getBytes("UTF-8");
        for (int i = 0; i < length; i++) {
            StringBuilder sb = new StringBuilder();
            sb.append("0x");
            int i2 = i * 2;
            sb.append(new String(new byte[]{bytes[i2]}, "UTF-8"));
            bArr[i] = (byte) (((byte) (Byte.decode(sb.toString()).byteValue() << 4)) ^ Byte.decode("0x" + new String(new byte[]{bytes[i2 + 1]}, "UTF-8")).byteValue());
        }
        return bArr;
    }

    /* JADX INFO: renamed from: c */
    private static String m78932c(String str) {
        if (!TextUtils.isEmpty(str) && str.length() >= 24) {
            return str.substring(0, 24);
        }
        C23329t.m80223e("Aes128", "IV is invalid.");
        return "";
    }

    /* JADX INFO: renamed from: c */
    public static String m78933c(String str, byte[] bArr) {
        if (!TextUtils.isEmpty(str) && str.length() >= 32 && bArr != null && bArr.length != 0) {
            try {
                if (m78935c()) {
                    return m78927b(str, bArr);
                }
            } catch (Throwable th) {
                Log.w("Aes128", "fail to decrypt: " + th.getClass().getSimpleName());
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    private static AlgorithmParameterSpec m78934c(byte[] bArr) {
        return new GCMParameterSpec(128, bArr);
    }

    /* JADX INFO: renamed from: c */
    private static boolean m78935c() {
        return true;
    }

    /* JADX INFO: renamed from: c */
    private static byte[] m78936c(Context context) {
        String str;
        if (context == null) {
            return new byte[0];
        }
        b bVarM78944a = b.m78944a(context);
        try {
            return m78925a(m78939d(m78941d(context)).toCharArray(), m78920a(bVarM78944a.m78955g()));
        } catch (NoSuchAlgorithmException unused) {
            str = "get userRootKey NoSuchAlgorithmException";
            Log.w("Aes128", str);
            return null;
        } catch (InvalidKeySpecException unused2) {
            str = "get userRootKey InvalidKeySpecException";
            Log.w("Aes128", str);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m78937d(String str) {
        return (TextUtils.isEmpty(str) || str.length() < 24) ? "" : str.substring(24);
    }

    /* JADX INFO: renamed from: d */
    public static String m78938d(String str, byte[] bArr) {
        StringBuilder sb;
        if (!TextUtils.isEmpty(str) && bArr != null && bArr.length != 0) {
            try {
                if (m78935c()) {
                    return m78915a(str, bArr);
                }
            } catch (Exception e) {
                e = e;
                sb = new StringBuilder();
                sb.append("fail to cipher: ");
                sb.append(e.getClass().getSimpleName());
                Log.w("Aes128", sb.toString());
            } catch (Throwable th) {
                e = th;
                sb = new StringBuilder();
                sb.append("fail to cipher: ");
                sb.append(e.getClass().getSimpleName());
                Log.w("Aes128", sb.toString());
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: d */
    public static String m78939d(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m78940d() {
        return m78918a(16);
    }

    /* JADX INFO: renamed from: d */
    private static byte[] m78941d(Context context) {
        return m78919a(context, m78942e(context));
    }

    /* JADX INFO: renamed from: e */
    private static String m78942e(Context context) {
        b bVarM78944a = b.m78944a(context);
        String strM78956h = bVarM78944a.m78956h();
        if (!TextUtils.isEmpty(strM78956h)) {
            return strM78956h;
        }
        String strM78926b = m78926b(64);
        AbstractC23156f.f71759a.execute(new a(bVarM78944a, strM78926b));
        return strM78926b;
    }

    /* JADX INFO: renamed from: f */
    public static byte[] m78943f(Context context) {
        byte[] bArr;
        byte[] bArrM78930b;
        synchronized (f71745b) {
            SoftReference<byte[]> softReference = f71746c;
            bArr = softReference != null ? softReference.get() : null;
            if (bArr == null) {
                try {
                    bArrM78930b = m78931b(m78912a(context));
                } catch (UnsupportedEncodingException unused) {
                    Log.w("Aes128", "getWorkKeyBytes UnsupportedEncodingException");
                    bArrM78930b = m78930b(context);
                } catch (Throwable th) {
                    Log.w("Aes128", "getWorkKeyBytes " + th.getClass().getSimpleName());
                    bArrM78930b = m78930b(context);
                }
                bArr = bArrM78930b;
                f71746c = new SoftReference<>(bArr);
            }
        }
        return bArr;
    }
}
