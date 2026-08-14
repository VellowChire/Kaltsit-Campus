package com.huawei.hms.hatool;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: renamed from: com.huawei.hms.hatool.y0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC12673y0 {
    /* JADX INFO: renamed from: a */
    public final C12667v0 m57061a(int i, Context context) {
        String strM57064b;
        if (i != 0) {
            strM57064b = m57067f();
            if (!TextUtils.isEmpty(strM57064b)) {
                return new C12667v0(EnumC12669w0.UDID, strM57064b);
            }
        } else {
            strM57064b = "";
        }
        if ((i & 2) != 0) {
            strM57064b = m57064b(context);
            if (!TextUtils.isEmpty(strM57064b)) {
                return new C12667v0(EnumC12669w0.IMEI, strM57064b);
            }
        }
        if ((i & 1) == 0) {
            return new C12667v0(EnumC12669w0.EMPTY, strM57064b);
        }
        return new C12667v0(EnumC12669w0.SN, m57065c(context));
    }

    /* JADX INFO: renamed from: a */
    public C12667v0 m57062a(Context context) {
        String strMo57046c = mo57046c();
        if (!TextUtils.isEmpty(strMo57046c)) {
            return new C12667v0(EnumC12669w0.UDID, strMo57046c);
        }
        String strMo57043a = mo57043a();
        if (!TextUtils.isEmpty(strMo57043a)) {
            return new C12667v0(EnumC12669w0.IMEI, strMo57043a);
        }
        boolean zM57066e = m57066e();
        String strMo57045b = mo57045b();
        return !TextUtils.isEmpty(strMo57045b) ? zM57066e ? new C12667v0(EnumC12669w0.SN, strMo57045b) : new C12667v0(EnumC12669w0.UDID, mo57044a(strMo57045b)) : zM57066e ? m57061a(mo57047d(), context) : m57063b(mo57047d(), context);
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo57043a();

    /* JADX INFO: renamed from: a */
    public abstract String mo57044a(String str);

    /* JADX INFO: renamed from: b */
    public final C12667v0 m57063b(int i, Context context) {
        String strM57065c;
        if ((i & 4) != 0 && (i & 1) != 0) {
            return new C12667v0(EnumC12669w0.UDID, mo57044a(m57065c(context)));
        }
        if ((i & 1) != 0) {
            strM57065c = m57065c(context);
            if (!TextUtils.isEmpty(strM57065c)) {
                return new C12667v0(EnumC12669w0.SN, strM57065c);
            }
        } else {
            strM57065c = "";
        }
        if ((i & 2) == 0) {
            return new C12667v0(EnumC12669w0.EMPTY, strM57065c);
        }
        return new C12667v0(EnumC12669w0.IMEI, m57064b(context));
    }

    /* JADX INFO: renamed from: b */
    public abstract String mo57045b();

    /* JADX INFO: renamed from: b */
    public final String m57064b(Context context) {
        C12644l c12644lM56836b = C12635i.m56831c().m56836b();
        if (TextUtils.isEmpty(c12644lM56836b.m56922m())) {
            c12644lM56836b.m56913h(C12675z0.m57075f(context));
        }
        return c12644lM56836b.m56922m();
    }

    /* JADX INFO: renamed from: c */
    public abstract String mo57046c();

    /* JADX INFO: renamed from: c */
    public final String m57065c(Context context) {
        C12644l c12644lM56836b = C12635i.m56831c().m56836b();
        if (TextUtils.isEmpty(c12644lM56836b.m56897a())) {
            c12644lM56836b.m56921l(C12675z0.m57077h(context));
        }
        return c12644lM56836b.m56897a();
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo57047d();

    /* JADX INFO: renamed from: e */
    public final boolean m57066e() {
        C12644l c12644lM56836b = C12635i.m56831c().m56836b();
        if (TextUtils.isEmpty(c12644lM56836b.m56914i())) {
            c12644lM56836b.m56907e(AbstractC12626f.m56773a());
        }
        return !TextUtils.isEmpty(c12644lM56836b.m56914i());
    }

    /* JADX INFO: renamed from: f */
    public final String m57067f() {
        C12644l c12644lM56836b = C12635i.m56831c().m56836b();
        if (TextUtils.isEmpty(c12644lM56836b.m56902c())) {
            c12644lM56836b.m56923m(C12675z0.m57073c());
        }
        return c12644lM56836b.m56902c();
    }
}
