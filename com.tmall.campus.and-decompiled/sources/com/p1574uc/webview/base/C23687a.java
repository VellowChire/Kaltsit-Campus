package com.p1574uc.webview.base;

import android.text.TextUtils;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1574uc.webview.base.p1576io.C23700d;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Locale;
import kotlin.p1590io.encoding.Base64;

/* JADX INFO: renamed from: com.uc.webview.base.a */
/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
public final class C23687a {

    /* JADX INFO: renamed from: a */
    private static final String f74055a = "a";

    /* JADX INFO: renamed from: b */
    private static final byte[] f74056b = {38, 40, 85, 99, 83, 100, 107, 56, 56, 40, 56, 56, 35, Base64.padSymbol, Base64.padSymbol, Base64.padSymbol};

    /* JADX INFO: renamed from: com.uc.webview.base.a$b */
    /* JADX INFO: compiled from: U4Source */
    public static final class b {

        /* JADX INFO: renamed from: c */
        private final String f74060c;

        /* JADX INFO: renamed from: d */
        private final String f74061d;

        /* JADX INFO: renamed from: a */
        public byte[] f74058a = null;

        /* JADX INFO: renamed from: b */
        public File f74059b = null;

        /* JADX INFO: renamed from: e */
        private String f74062e = null;

        /* JADX INFO: renamed from: a */
        public static b m81531a() {
            return new b("MD5", "%032x");
        }

        /* JADX INFO: renamed from: b */
        public static b m81532b() {
            return new b("SHA-1", "%040x");
        }

        public b(String str, String str2) {
            this.f74060c = str;
            this.f74061d = str2;
        }

        /* JADX INFO: renamed from: c */
        public final String m81535c() {
            if (TextUtils.isEmpty(this.f74062e)) {
                this.f74062e = this.f74059b != null ? m81534e() : m81533d();
            }
            return this.f74062e;
        }

        /* JADX INFO: renamed from: d */
        private String m81533d() {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(this.f74060c);
                messageDigest.update(this.f74058a);
                return String.format(Locale.CHINA, this.f74061d, new BigInteger(1, messageDigest.digest()));
            } catch (Throwable th) {
                Log.m81518e(C23687a.f74055a, "dataDigest failed", th);
                return null;
            }
        }

        /* JADX INFO: renamed from: e */
        private String m81534e() {
            BufferedInputStream bufferedInputStream;
            byte[] bArr = new byte[131072];
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(this.f74060c);
                bufferedInputStream = new BufferedInputStream(new FileInputStream(this.f74059b));
                while (true) {
                    try {
                        int i = bufferedInputStream.read(bArr, 0, 131072);
                        if (i != -1) {
                            messageDigest.update(bArr, 0, i);
                        } else {
                            return String.format(Locale.CHINA, this.f74061d, new BigInteger(1, messageDigest.digest()));
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            Log.m81518e(C23687a.f74055a, "fileDigest failed", th);
                            return null;
                        } finally {
                            C23700d.m81636a(bufferedInputStream);
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedInputStream = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.a$a */
    /* JADX INFO: compiled from: U4Source */
    public static class a {

        /* JADX INFO: renamed from: a */
        protected byte[] f74057a;

        public a(byte[] bArr) {
            this.f74057a = bArr;
        }

        /* JADX INFO: renamed from: a */
        public byte[] mo81530a() {
            return this.f74057a;
        }
    }

    /* JADX INFO: renamed from: com.uc.webview.base.a$c */
    /* JADX INFO: compiled from: U4Source */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private static final int[] f74063a = {Opcodes.IAND, 147, SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_INDEX_CACHE, 101, 198, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_QCOM_LOW_LATENCY, MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS};

        /* JADX INFO: renamed from: a */
        public static String m81536a(String str) {
            try {
                return new String(android.util.Base64.encode(m81537a(str.getBytes()), 2), Charset.forName("UTF-8"));
            } catch (Throwable th) {
                Log.m81516d(C23687a.f74055a, "encode failed", th);
                return null;
            }
        }

        /* JADX INFO: renamed from: b */
        public static String m81538b(String str) {
            try {
                return new String(m81539b(android.util.Base64.decode(str, 2)), Charset.forName("UTF-8"));
            } catch (Throwable th) {
                Log.m81516d(C23687a.f74055a, "decode failed", th);
                return null;
            }
        }

        /* JADX INFO: renamed from: a */
        private static byte[] m81537a(byte[] bArr) {
            byte[] bArr2 = null;
            if (bArr == null) {
                return null;
            }
            int length = bArr.length;
            try {
                bArr2 = new byte[length + 2];
                byte b = 0;
                for (int i = 0; i < length; i++) {
                    byte b2 = bArr[i];
                    bArr2[i] = (byte) (f74063a[i % 8] ^ b2);
                    b = (byte) (b ^ b2);
                }
                int[] iArr = f74063a;
                bArr2[length] = (byte) (iArr[0] ^ b);
                bArr2[length + 1] = (byte) (iArr[1] ^ b);
            } catch (Exception unused) {
            }
            return bArr2;
        }

        /* JADX INFO: renamed from: b */
        private static byte[] m81539b(byte[] bArr) {
            if (bArr != null && bArr.length >= 2) {
                int length = bArr.length;
                int i = length - 2;
                try {
                    byte[] bArr2 = new byte[i];
                    byte b = 0;
                    for (int i2 = 0; i2 < i; i2++) {
                        byte b2 = (byte) (bArr[i2] ^ f74063a[i2 % 8]);
                        bArr2[i2] = b2;
                        b = (byte) (b ^ b2);
                    }
                    byte b3 = bArr[i];
                    int[] iArr = f74063a;
                    if (b3 == ((byte) ((iArr[0] ^ b) & 255)) && bArr[length - 1] == ((byte) ((iArr[1] ^ b) & 255))) {
                        return bArr2;
                    }
                } catch (Exception unused) {
                }
            }
            return null;
        }
    }
}
