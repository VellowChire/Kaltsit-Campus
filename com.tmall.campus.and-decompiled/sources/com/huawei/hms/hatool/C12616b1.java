package com.huawei.hms.hatool;

import android.util.Pair;
import com.huawei.secure.android.common.encrypt.hash.SHA;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.huawei.hms.hatool.b1 */
/* JADX INFO: loaded from: classes5.dex */
public class C12616b1 extends C12666v {

    /* JADX INFO: renamed from: com.huawei.hms.hatool.b1$a */
    public static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f53273a;

        static {
            int[] iArr = new int[EnumC12669w0.values().length];
            f53273a = iArr;
            try {
                iArr[EnumC12669w0.SN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f53273a[EnumC12669w0.IMEI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f53273a[EnumC12669w0.UDID.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static C12619c1 m56708a(String str, String str2) {
        C12619c1 c12619c1M57009a = C12666v.m57009a(str, str2);
        C12667v0 c12667v0M57039c = C12671x0.m57034a().m57039c(str, str2);
        c12619c1M57009a.m56745g(C12671x0.m57034a().m57036a(AbstractC12617c.m56716c(str, str2)));
        c12619c1M57009a.m56744f(AbstractC12617c.m56728o(str, str2));
        c12619c1M57009a.m56741c(C12671x0.m57034a().m57042f(str, str2));
        int i = a.f53273a[c12667v0M57039c.m57014a().ordinal()];
        if (i == 1) {
            c12619c1M57009a.m56742d(c12667v0M57039c.m57015b());
        } else if (i == 2) {
            c12619c1M57009a.m56740b(c12667v0M57039c.m57015b());
        } else if (i == 3) {
            c12619c1M57009a.m56743e(c12667v0M57039c.m57015b());
        }
        return c12619c1M57009a;
    }

    /* JADX INFO: renamed from: a */
    public static C12622d1 m56709a(String str, String str2, String str3, String str4) {
        C12622d1 c12622d1M57010a = C12666v.m57010a(str, str2, str3, str4);
        String strM57036a = C12671x0.m57034a().m57036a(AbstractC12617c.m56716c(str2, str3));
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strSha256Encrypt = SHA.sha256Encrypt(AbstractC12614b.m56698c() + strM57036a + jCurrentTimeMillis);
        c12622d1M57010a.m56949f(String.valueOf(jCurrentTimeMillis));
        c12622d1M57010a.m56759g(strSha256Encrypt);
        return c12622d1M57010a;
    }

    /* JADX INFO: renamed from: a */
    public static C12625e1 m56710a(String str, String str2, String str3) {
        C12625e1 c12625e1M57011a = C12666v.m57011a(str, str2, str3);
        Pair<String, String> pairM57041e = C12671x0.m57034a().m57041e(str2, str);
        c12625e1M57011a.m56768f((String) pairM57041e.first);
        c12625e1M57011a.m56769g((String) pairM57041e.second);
        c12625e1M57011a.m56770h(AbstractC12626f.m56777b());
        c12625e1M57011a.m56956d(C12671x0.m57034a().m57040d(str2, str));
        return c12625e1M57011a;
    }

    /* JADX INFO: renamed from: a */
    public static C12658r m56711a(List<C12656q> list, String str, String str2, String str3, String str4) {
        C12672y.m57055c("hmsSdk", "generate UploadData");
        C12658r c12658rM57012a = C12666v.m57012a();
        if (c12658rM57012a == null) {
            return null;
        }
        c12658rM57012a.m56978a(m56709a(C12670x.m57024f().m57025a(), str, str2, str3));
        c12658rM57012a.m56977a(m56708a(str, str2));
        c12658rM57012a.m56979a(m56710a(str2, str, str4));
        c12658rM57012a.m56980a(AbstractC12617c.m56720g(str, str2));
        c12658rM57012a.m56981a(list);
        return c12658rM57012a;
    }

    /* JADX INFO: renamed from: b */
    public static Map<String, String> m56712b(String str, String str2, String str3) {
        Map<String, String> mapM57013b = C12666v.m57013b(str, str3);
        Map<String, String> mapM56722i = AbstractC12617c.m56722i(str, str2);
        if (mapM56722i == null) {
            return mapM57013b;
        }
        mapM57013b.putAll(mapM56722i);
        return mapM57013b;
    }
}
