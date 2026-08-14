package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import com.taobao.login4android.biz.alipaysso.AlipayConstant;
import java.util.UUID;

/* JADX INFO: renamed from: com.huawei.hms.hatool.x0 */
/* JADX INFO: loaded from: classes5.dex */
public class C12671x0 {

    /* JADX INFO: renamed from: b */
    public static C12671x0 f53441b;

    /* JADX INFO: renamed from: a */
    public Context f53442a;

    /* JADX INFO: renamed from: com.huawei.hms.hatool.x0$a */
    public static class a extends AbstractC12673y0 {

        /* JADX INFO: renamed from: a */
        public String f53443a;

        /* JADX INFO: renamed from: b */
        public String f53444b;

        public a(String str, String str2) {
            this.f53443a = str;
            this.f53444b = str2;
        }

        @Override // com.huawei.hms.hatool.AbstractC12673y0
        /* JADX INFO: renamed from: a */
        public String mo57043a() {
            return AbstractC12611a.m56679d(this.f53443a, this.f53444b);
        }

        @Override // com.huawei.hms.hatool.AbstractC12673y0
        /* JADX INFO: renamed from: a */
        public String mo57044a(String str) {
            return SHA.sha256Encrypt(str);
        }

        @Override // com.huawei.hms.hatool.AbstractC12673y0
        /* JADX INFO: renamed from: b */
        public String mo57045b() {
            return AbstractC12611a.m56682g(this.f53443a, this.f53444b);
        }

        @Override // com.huawei.hms.hatool.AbstractC12673y0
        /* JADX INFO: renamed from: c */
        public String mo57046c() {
            return AbstractC12611a.m56685j(this.f53443a, this.f53444b);
        }

        @Override // com.huawei.hms.hatool.AbstractC12673y0
        /* JADX INFO: renamed from: d */
        public int mo57047d() {
            return (AbstractC12611a.m56686k(this.f53443a, this.f53444b) ? 4 : 0) | (AbstractC12611a.m56680e(this.f53443a, this.f53444b) ? 2 : 0) | (AbstractC12611a.m56683h(this.f53443a, this.f53444b) ? 1 : 0);
        }
    }

    /* JADX INFO: renamed from: a */
    public static C12671x0 m57034a() {
        C12671x0 c12671x0;
        synchronized (C12671x0.class) {
            try {
                if (f53441b == null) {
                    f53441b = new C12671x0();
                }
                c12671x0 = f53441b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c12671x0;
    }

    /* JADX INFO: renamed from: a */
    public String m57035a(String str, String str2) {
        return AbstractC12629g.m56795a(this.f53442a, str, str2);
    }

    /* JADX INFO: renamed from: a */
    public String m57036a(boolean z) {
        if (!z) {
            return "";
        }
        String strM56706j = AbstractC12614b.m56706j();
        if (TextUtils.isEmpty(strM56706j)) {
            strM56706j = C12630g0.m56800a(this.f53442a, "global_v2", AlipayConstant.SSO_ALIPAY_UUID_KEY, "");
            if (TextUtils.isEmpty(strM56706j)) {
                strM56706j = UUID.randomUUID().toString().replace("-", "");
                C12630g0.m56805b(this.f53442a, "global_v2", AlipayConstant.SSO_ALIPAY_UUID_KEY, strM56706j);
            }
            AbstractC12614b.m56699c(strM56706j);
        }
        return strM56706j;
    }

    /* JADX INFO: renamed from: a */
    public void m57037a(Context context) {
        if (this.f53442a == null) {
            this.f53442a = context;
        }
    }

    /* JADX INFO: renamed from: b */
    public String m57038b(String str, String str2) {
        return AbstractC12629g.m56796b(this.f53442a, str, str2);
    }

    /* JADX INFO: renamed from: c */
    public C12667v0 m57039c(String str, String str2) {
        return new a(str, str2).m57062a(this.f53442a);
    }

    /* JADX INFO: renamed from: d */
    public String m57040d(String str, String str2) {
        return AbstractC12613a1.m56693b(str, str2);
    }

    /* JADX INFO: renamed from: e */
    public Pair<String, String> m57041e(String str, String str2) {
        if (!AbstractC12611a.m56681f(str, str2)) {
            return new Pair<>("", "");
        }
        String strM56924n = C12635i.m56831c().m56836b().m56924n();
        String strM56925o = C12635i.m56831c().m56836b().m56925o();
        if (!TextUtils.isEmpty(strM56924n) && !TextUtils.isEmpty(strM56925o)) {
            return new Pair<>(strM56924n, strM56925o);
        }
        Pair<String, String> pairM57074e = C12675z0.m57074e(this.f53442a);
        C12635i.m56831c().m56836b().m56915i((String) pairM57074e.first);
        C12635i.m56831c().m56836b().m56917j((String) pairM57074e.second);
        return pairM57074e;
    }

    /* JADX INFO: renamed from: f */
    public String m57042f(String str, String str2) {
        return AbstractC12613a1.m56692a(str, str2);
    }
}
