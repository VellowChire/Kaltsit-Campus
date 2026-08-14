package com.meizu.cloud.pushsdk.p1180a.p1181a;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.KeyGenerator;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.a.a.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16559a {

    /* JADX INFO: renamed from: a */
    public static C16559a f61500a;

    /* JADX INFO: renamed from: b */
    public static final Object f61501b = new Object();

    /* JADX INFO: renamed from: c */
    public byte[] f61502c;

    /* JADX INFO: renamed from: d */
    public byte[] f61503d;

    /* JADX INFO: renamed from: e */
    public byte[] f61504e;

    /* JADX INFO: renamed from: f */
    public byte[] f61505f;

    /* JADX INFO: renamed from: g */
    public byte[] f61506g;

    /* JADX INFO: renamed from: h */
    public PublicKey f61507h;

    /* JADX INFO: renamed from: i */
    public final SharedPreferences f61508i;

    /* JADX INFO: renamed from: j */
    public final SharedPreferences f61509j;

    /* JADX INFO: renamed from: k */
    public long f61510k = 0;

    public C16559a(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.x.y.1", 0);
        this.f61508i = sharedPreferences;
        this.f61509j = context.getSharedPreferences("com.x.y.2", 0);
        Integer.parseInt(sharedPreferences.getString("keyTimeout", "0"));
        sharedPreferences.getLong("createDate", 0L);
        m72343e();
        byte[] bArr = this.f61502c;
        if (bArr != null && bArr.length != 0) {
            byte[] bArr2 = this.f61503d;
            if (bArr2 == null || bArr2.length == 0) {
                PublicKey publicKeyM72337b = m72337b(context);
                this.f61507h = publicKeyM72337b;
                if (publicKeyM72337b != null) {
                    m72346h();
                    return;
                }
                return;
            }
            return;
        }
        PublicKey publicKeyM72337b2 = m72337b(context);
        this.f61507h = publicKeyM72337b2;
        if (publicKeyM72337b2 != null) {
            m72344f();
            return;
        }
        sharedPreferences.edit().clear().apply();
        try {
            m72342d();
            PublicKey publicKeyM72337b3 = m72337b(context);
            this.f61507h = publicKeyM72337b3;
            if (publicKeyM72337b3 != null) {
                m72344f();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static C16559a m72332a() {
        C16559a c16559a = f61500a;
        if (c16559a != null) {
            return c16559a;
        }
        throw new IllegalStateException("KeyMgr is not initialised - invoke at least once with parameterised init/get");
    }

    /* JADX INFO: renamed from: a */
    public static void m72333a(Context context) {
        if (f61500a == null) {
            synchronized (f61501b) {
                try {
                    if (f61500a == null) {
                        f61500a = new C16559a(context);
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final String m72334a(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                try {
                    int i = inputStream.read();
                    if (i == -1) {
                        String string = byteArrayOutputStream.toString();
                        try {
                            byteArrayOutputStream.close();
                            return string;
                        } catch (IOException unused) {
                            return string;
                        }
                    }
                    byteArrayOutputStream.write(i);
                } catch (IOException unused2) {
                }
            } catch (IOException unused3) {
                byteArrayOutputStream.close();
            } catch (Throwable th) {
                try {
                    byteArrayOutputStream.close();
                } catch (IOException unused4) {
                }
                throw th;
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m72335a(String str) {
        this.f61506g = str.getBytes();
        SharedPreferences.Editor editorEdit = this.f61508i.edit();
        editorEdit.putString("sKey64", new String(this.f61506g));
        editorEdit.apply();
    }

    /* JADX INFO: renamed from: a */
    public byte[] m72336a(byte[] bArr) {
        String str;
        byte[] bArr2 = this.f61502c;
        if (bArr2 == null || bArr2.length == 0) {
            str = "rKey null!";
        } else {
            if (bArr != null && bArr.length != 0) {
                m72338b(">>>>>>>>>> encrypt input >>>>>>>>>>\n" + new String(Base64.encode(bArr, 2)));
                m72338b("<<<<<<<<<< encrypt input <<<<<<<<<<");
                try {
                    Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                    cipher.init(1, new SecretKeySpec(this.f61502c, "AES"), new IvParameterSpec(this.f61502c));
                    byte[] bArrDoFinal = cipher.doFinal(bArr);
                    m72338b(">>>>>>>>>> encrypt output >>>>>>>>>>\n" + new String(Base64.encode(bArrDoFinal, 2)));
                    m72338b("<<<<<<<<<< encrypt output <<<<<<<<<<");
                    return bArrDoFinal;
                } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
                    e.printStackTrace();
                    return null;
                }
            }
            str = "input null!";
        }
        m72340c(str);
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final PublicKey m72337b(Context context) {
        m72338b("load publicKey from preference");
        String string = this.f61509j.getString("publicKey", "");
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(string, 2)));
        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            e.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m72338b(String str) {
        DebugLogger.m72304d("HttpKeyMgr", str);
    }

    /* JADX INFO: renamed from: b */
    public byte[] m72339b() {
        return this.f61505f;
    }

    /* JADX INFO: renamed from: c */
    public final void m72340c(String str) {
        DebugLogger.m72305e("HttpKeyMgr", str);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m72341c() {
        return this.f61506g;
    }

    /* JADX INFO: renamed from: d */
    public final void m72342d() throws IOException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(PushConstants.URL_DOWNLOAD_PUBLIC_KEY).openConnection();
            httpURLConnection.setDoInput(true);
            httpURLConnection.setUseCaches(false);
            try {
                httpURLConnection.setRequestMethod("GET");
            } catch (ProtocolException e) {
                e.printStackTrace();
            }
            httpURLConnection.setRequestProperty("Charset", "UTF-8");
            InputStream inputStream = null;
            try {
                m72338b("code = " + httpURLConnection.getResponseCode());
                inputStream = httpURLConnection.getInputStream();
                if (inputStream != null) {
                    String strM72334a = m72334a(inputStream);
                    m72338b("body = " + strM72334a);
                    if (!TextUtils.isEmpty(strM72334a)) {
                        try {
                            JSONObject jSONObject = new JSONObject(strM72334a);
                            if (jSONObject.getInt("code") == 200) {
                                String string = jSONObject.getString("value");
                                SharedPreferences.Editor editorEdit = this.f61509j.edit();
                                editorEdit.putString("publicKey", string);
                                editorEdit.apply();
                            }
                        } catch (Exception e2) {
                            m72340c("downloadPublicKey message error " + e2.getMessage());
                        }
                    }
                }
            } finally {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                httpURLConnection.disconnect();
            }
        } catch (MalformedURLException unused2) {
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m72343e() {
        m72338b("loadKeys");
        String string = this.f61508i.getString("sKey64", "");
        m72338b("saved sKey64: " + string);
        if (!TextUtils.isEmpty(string)) {
            this.f61506g = string.getBytes();
        }
        String string2 = this.f61508i.getString("aKey64", "");
        m72338b("saved aKey64: " + string2);
        if (!TextUtils.isEmpty(string2)) {
            byte[] bytes = string2.getBytes();
            this.f61505f = bytes;
            this.f61503d = Base64.decode(bytes, 2);
        }
        String string3 = this.f61508i.getString("rKey64", "");
        m72338b("saved rKey64: " + string3);
        if (TextUtils.isEmpty(string3)) {
            return;
        }
        byte[] bytes2 = string3.getBytes();
        this.f61504e = bytes2;
        this.f61502c = Base64.decode(bytes2, 2);
        m72338b("saved rKey: " + new String(this.f61502c));
    }

    /* JADX INFO: renamed from: f */
    public final void m72344f() {
        m72345g();
        m72346h();
    }

    /* JADX INFO: renamed from: g */
    public final void m72345g() {
        try {
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
            keyGenerator.init(128);
            byte[] encoded = keyGenerator.generateKey().getEncoded();
            this.f61502c = encoded;
            this.f61504e = Base64.encode(encoded, 2);
            m72338b("***** rKey64: " + new String(this.f61504e));
            SharedPreferences.Editor editorEdit = this.f61508i.edit();
            editorEdit.putString("rKey64", new String(this.f61504e));
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: h */
    public final void m72346h() {
        try {
            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            cipher.init(1, this.f61507h);
            byte[] bArrDoFinal = cipher.doFinal(this.f61502c);
            this.f61503d = bArrDoFinal;
            this.f61505f = Base64.encode(bArrDoFinal, 2);
            m72338b("***** aKey64: " + new String(this.f61505f));
            SharedPreferences.Editor editorEdit = this.f61508i.edit();
            editorEdit.putString("aKey64", new String(this.f61505f));
            editorEdit.apply();
        } catch (InvalidKeyException | NoSuchAlgorithmException | BadPaddingException | IllegalBlockSizeException | NoSuchPaddingException e) {
            e.printStackTrace();
        }
    }
}
