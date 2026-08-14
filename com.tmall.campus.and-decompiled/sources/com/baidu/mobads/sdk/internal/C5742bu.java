package com.baidu.mobads.sdk.internal;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.Base64;
import com.baidu.mobads.sdk.internal.C5750cb;
import java.io.File;
import java.io.FileInputStream;
import java.io.FilenameFilter;
import java.security.DigestInputStream;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bu */
/* JADX INFO: loaded from: classes2.dex */
public class C5742bu extends File {

    /* JADX INFO: renamed from: a */
    public static final String f21336a = "LocalApkFile";

    /* JADX INFO: renamed from: b */
    private static final long f21337b = 6916965592955692235L;

    /* JADX INFO: renamed from: h */
    private static ClassLoader f21338h;

    /* JADX INFO: renamed from: c */
    private C5747bz f21339c;

    /* JADX INFO: renamed from: d */
    private Class<?> f21340d;

    /* JADX INFO: renamed from: e */
    private Context f21341e;

    /* JADX INFO: renamed from: f */
    private PublicKey f21342f;

    /* JADX INFO: renamed from: g */
    private C5743bv f21343g;

    public C5742bu(String str, Context context) {
        this(str, context, null);
    }

    public C5742bu(String str, Context context, C5747bz c5747bz) {
        super(str);
        this.f21340d = null;
        this.f21341e = null;
        this.f21343g = C5743bv.m18291a();
        this.f21341e = context;
        this.f21339c = c5747bz;
        if (c5747bz != null) {
            try {
                this.f21342f = m18285c("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDBcp8gg3O7bjdnz+pSxg+JH/mbcKfm7dEjcRqVNAFwG7bTpLwDQh40bZJzrcBKQWbD6kArR6TPuQUCMQ09/y55Vk1P2Kq7vJGGisFpjlqv2qlg8drLdhXkLQUt/SeZVJgT+CNxVbuzxAF61EEf8M0MHi1I2dm6n6lOA6fomiCD9wIDAQAB");
            } catch (Exception unused) {
                this.f21342f = null;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m18287a() throws Throwable {
        if (this.f21339c != null) {
            String strM18282a = m18282a(new File(getAbsolutePath()));
            String strM18284b = m18284b(this.f21339c.m18326d());
            if (strM18282a.equalsIgnoreCase(strM18284b)) {
                return;
            }
            throw new C5750cb.a("doCheckApkIntegrity failed, md5sum: " + strM18282a + ", checksum in json info: " + strM18284b);
        }
        this.f21343g.m18294a(f21336a, "built-in apk, no need to check");
    }

    /* JADX INFO: renamed from: b */
    public Class<?> m18289b() throws C5750cb.a {
        if (this.f21340d == null) {
            File file = new File(getAbsolutePath());
            try {
                this.f21340d = m18283b(file);
            } catch (Exception unused) {
                file.delete();
            }
        }
        return this.f21340d;
    }

    /* JADX INFO: renamed from: a */
    public void m18288a(String str) {
        renameTo(new File(str));
    }

    /* JADX INFO: renamed from: c */
    public double m18290c() {
        C5747bz c5747bz = this.f21339c;
        if (c5747bz == null) {
            return 0.0d;
        }
        return c5747bz.m18324b();
    }

    /* JADX INFO: renamed from: b */
    private String m18284b(String str) {
        if (this.f21342f == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(2, this.f21342f);
            return new String(cipher.doFinal(bArrDecode), "UTF-8").trim();
        } catch (Exception e) {
            this.f21343g.m18306c("ErrorWhileVerifySigNature", e);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static PublicKey m18285c(String str) throws Exception {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (NullPointerException unused) {
            throw new Exception("NullPointerException");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("NoSuchAlgorithmException");
        } catch (InvalidKeySpecException unused3) {
            throw new Exception("InvalidKeySpecException");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x009d A[Catch: Exception -> 0x0099, TRY_LEAVE, TryCatch #6 {Exception -> 0x0099, blocks: (B:44:0x0095, B:48:0x009d), top: B:58:0x0095 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0095 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private String m18282a(File file) throws Throwable {
        DigestInputStream digestInputStream;
        FileInputStream fileInputStream = null;
        try {
            FileInputStream fileInputStream2 = new FileInputStream(file);
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                digestInputStream = new DigestInputStream(fileInputStream2, messageDigest);
                try {
                    while (digestInputStream.read(new byte[4096]) != -1) {
                    }
                    String str = "";
                    for (byte b : messageDigest.digest()) {
                        str = str + Integer.toString((b & 255) + 256, 16).substring(1);
                    }
                    try {
                        fileInputStream2.close();
                        digestInputStream.close();
                    } catch (Exception e) {
                        this.f21343g.m18294a(f21336a, e.getMessage());
                    }
                    return str;
                } catch (Exception e2) {
                    e = e2;
                    fileInputStream = fileInputStream2;
                    try {
                        this.f21343g.m18294a(f21336a, e.getMessage());
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e3) {
                                this.f21343g.m18294a(f21336a, e3.getMessage());
                                return "";
                            }
                        }
                        if (digestInputStream == null) {
                            return "";
                        }
                        digestInputStream.close();
                        return "";
                    } catch (Throwable th) {
                        th = th;
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Exception e4) {
                                this.f21343g.m18294a(f21336a, e4.getMessage());
                                throw th;
                            }
                        }
                        if (digestInputStream != null) {
                            digestInputStream.close();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                    }
                    if (digestInputStream != null) {
                    }
                    throw th;
                }
            } catch (Exception e5) {
                e = e5;
                digestInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                digestInputStream = null;
            }
        } catch (Exception e6) {
            e = e6;
            digestInputStream = null;
        } catch (Throwable th4) {
            th = th4;
            digestInputStream = null;
        }
    }

    /* JADX INFO: renamed from: d */
    private void m18286d() {
        File[] fileArrListFiles = this.f21341e.getFilesDir().listFiles(new a());
        for (int i = 0; fileArrListFiles != null && i < fileArrListFiles.length; i++) {
            if (fileArrListFiles[i].getAbsolutePath().contains("__xadsdk__remote__final__")) {
                this.f21343g.m18294a(f21336a, "clearDexCacheFiles-->" + i + "--" + fileArrListFiles[i].getAbsolutePath());
                fileArrListFiles[i].delete();
            }
        }
    }

    @TargetApi(14)
    /* JADX INFO: renamed from: b */
    private Class<?> m18283b(File file) throws C5750cb.a {
        Class<?> cls;
        this.f21343g.m18294a(f21336a, "Android version:" + C5735bn.m18234a(this.f21341e).m18248c());
        Class<?> cls2 = null;
        try {
            synchronized (C5750cb.class) {
                String absolutePath = file.getAbsolutePath();
                ClassLoader classLoader = getClass().getClassLoader();
                String absolutePath2 = this.f21341e.getFilesDir().getAbsolutePath();
                String str = C5823z.f21856aQ;
                ClassLoader classLoaderM17999a = C5708ao.m17999a(absolutePath, absolutePath2, (String) null, classLoader);
                f21338h = classLoaderM17999a;
                cls = Class.forName(str, true, classLoaderM17999a);
                this.f21343g.m18294a(f21336a, "dexPath=" + absolutePath + ", cl=" + classLoader + ", dir=" + absolutePath2 + ", len=" + file.length() + ", list=" + file.list() + ", class=" + cls);
            }
            cls2 = cls;
        } catch (Exception e) {
            this.f21343g.m18294a(f21336a, e.getMessage());
        }
        this.f21343g.m18294a(f21336a, "jar.path=" + file.getAbsolutePath() + ", clz=" + cls2);
        return cls2;
    }

    /* JADX INFO: renamed from: a */
    public static ClassLoader m18281a(Context context) {
        ClassLoader classLoader = f21338h;
        return classLoader != null ? classLoader : C5715av.m18046a(context.getApplicationContext());
    }

    /* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.bu$a */
    public class a implements FilenameFilter {
        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return true;
        }

        public a() {
        }
    }
}
