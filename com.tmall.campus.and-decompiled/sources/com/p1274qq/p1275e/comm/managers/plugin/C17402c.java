package com.p1274qq.p1275e.comm.managers.plugin;

import android.text.TextUtils;
import android.util.Base64;
import com.taobao.android.dxcommon.expression.DXNanoExpressionOPCode;
import java.io.File;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

/* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.c */
/* JADX INFO: loaded from: classes6.dex */
class C17402c {

    /* JADX INFO: renamed from: c */
    public static final byte[] f64834c = {82, 83, 65, 47, 69, 67, 66, 47, 80, 75, 67, 83, DXNanoExpressionOPCode.OP_LOAD, 80, 97, 100, 100, 105, 110, 103};

    /* JADX INFO: renamed from: a */
    public PublicKey f64835a;

    /* JADX INFO: renamed from: b */
    public final boolean f64836b;

    /* JADX INFO: renamed from: com.qq.e.comm.managers.plugin.c$b */
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final C17402c f64837a = new C17402c();
    }

    public C17402c() {
        boolean z;
        try {
            this.f64835a = m76250b("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQDKta2b5Vw5YkWHCAj4rJCwS227\r/35FZ29e4I6pS2B8zSq2RgBpXUuMg7oZF1Qt3x0iyg8PeyblyNeCRB6gIMehFThe\r1Y7m1FaQyaZp+CJYOTLM4/THKp9UndrEgJ/5a83vP1375YCV2lMvWARrNlBep4RN\rnESUJhQz58Gr/F39TwIDAQAB");
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        this.f64836b = z;
    }

    /* JADX INFO: renamed from: a */
    public final String m76247a(String str) {
        if (this.f64835a == null) {
            return null;
        }
        byte[] bArrDecode = Base64.decode(str, 0);
        try {
            Cipher cipher = Cipher.getInstance(new String(f64834c, "UTF-8"));
            cipher.init(2, this.f64835a);
            return new String(cipher.doFinal(bArrDecode), "UTF-8").trim();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public final PublicKey m76250b(String str) throws Exception {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
        } catch (NullPointerException unused) {
            throw new Exception("公钥数据为空");
        } catch (NoSuchAlgorithmException unused2) {
            throw new Exception("无此算法");
        } catch (InvalidKeySpecException unused3) {
            throw new Exception("公钥非法");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C17402c m76246a() {
        return b.f64837a;
    }

    /* JADX INFO: renamed from: a */
    public boolean m76249a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        if (this.f64836b) {
            return str2.equals(m76247a(str));
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    public boolean m76248a(String str, File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        return m76249a(str, C17403d.m76252a(file));
    }
}
