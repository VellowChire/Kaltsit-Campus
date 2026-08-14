package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: com.huawei.hms.hatool.x */
/* JADX INFO: loaded from: classes5.dex */
public class C12670x {

    /* JADX INFO: renamed from: b */
    public static C12670x f53434b = new C12670x();

    /* JADX INFO: renamed from: a */
    public a f53435a = new a();

    /* JADX INFO: renamed from: com.huawei.hms.hatool.x$a */
    public class a {

        /* JADX INFO: renamed from: a */
        public String f53436a;

        /* JADX INFO: renamed from: b */
        public String f53437b;

        /* JADX INFO: renamed from: c */
        public String f53438c;

        /* JADX INFO: renamed from: d */
        public long f53439d = 0;

        public a() {
        }

        /* JADX INFO: renamed from: a */
        public void m57030a(long j) {
            C12670x.this.f53435a.f53439d = j;
        }

        /* JADX INFO: renamed from: a */
        public void m57031a(String str) {
            C12670x.this.f53435a.f53438c = str;
        }

        /* JADX INFO: renamed from: b */
        public void m57032b(String str) {
            C12670x.this.f53435a.f53436a = str;
        }

        /* JADX INFO: renamed from: c */
        public void m57033c(String str) {
            C12670x.this.f53435a.f53437b = str;
        }
    }

    /* JADX INFO: renamed from: f */
    public static C12670x m57024f() {
        return f53434b;
    }

    /* JADX INFO: renamed from: a */
    public String m57025a() {
        return this.f53435a.f53438c;
    }

    /* JADX INFO: renamed from: b */
    public long m57026b() {
        return this.f53435a.f53439d;
    }

    /* JADX INFO: renamed from: c */
    public String m57027c() {
        return this.f53435a.f53437b;
    }

    /* JADX INFO: renamed from: d */
    public void m57028d() throws Throwable {
        long jM57026b = m57026b();
        if (jM57026b != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jM57026b > 43200000) {
                String str = this.f53435a.f53436a;
                String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
                String strM56760a = C12623e.m56760a(str, strGenerateSecureRandomStr);
                this.f53435a.m57030a(jCurrentTimeMillis);
                this.f53435a.m57033c(strGenerateSecureRandomStr);
                this.f53435a.m57031a(strM56760a);
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String strM57029e = m57029e();
        if (TextUtils.isEmpty(strM57029e)) {
            C12672y.m57060f("hmsSdk", "get rsa pubkey config error");
            return;
        }
        String strGenerateSecureRandomStr2 = EncryptUtil.generateSecureRandomStr(16);
        String strM56760a2 = C12623e.m56760a(strM57029e, strGenerateSecureRandomStr2);
        this.f53435a.m57032b(strM57029e);
        this.f53435a.m57030a(jCurrentTimeMillis2);
        this.f53435a.m57033c(strGenerateSecureRandomStr2);
        this.f53435a.m57031a(strM56760a2);
    }

    /* JADX INFO: renamed from: e */
    public final String m57029e() throws Throwable {
        InputStream inputStreamOpen;
        Throwable th;
        try {
            inputStreamOpen = AbstractC12614b.m56702f().getResources().getAssets().open("hianalytics_njjn");
            try {
                try {
                    String strM56983a = C12659r0.m56983a(inputStreamOpen);
                    C12659r0.m56984a((Closeable) inputStreamOpen);
                    return strM56983a;
                } catch (IOException unused) {
                    C12672y.m57060f("hmsSdk", "read pubKey error,the file is corrupted");
                    C12659r0.m56984a((Closeable) inputStreamOpen);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                C12659r0.m56984a((Closeable) inputStreamOpen);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpen = null;
        } catch (Throwable th3) {
            inputStreamOpen = null;
            th = th3;
            C12659r0.m56984a((Closeable) inputStreamOpen);
            throw th;
        }
    }
}
