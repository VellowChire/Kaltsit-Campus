package com.alipay.sdk.p048m.p067j;

import android.text.TextUtils;
import com.alipay.sdk.p048m.p071l.C3721a;
import com.alipay.sdk.p048m.p073m.C3731a;
import com.alipay.sdk.p048m.p087u.C3786n;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.alipay.sdk.m.j.a */
/* JADX INFO: loaded from: classes2.dex */
public class C3712a {

    /* JADX INFO: renamed from: a */
    public static String f5050a = "";

    /* JADX INFO: renamed from: b */
    public static final C3731a.b f5051b;

    /* JADX INFO: renamed from: c */
    public static final C3731a.b f5052c;

    /* JADX INFO: renamed from: d */
    public static List<C3731a.b> f5053d;

    static {
        C3731a.b bVar = new C3731a.b(C3786n.f5621b, 73, C3721a.f5190l);
        f5051b = bVar;
        f5052c = new C3731a.b("hk.alipay.wallet", 40, "e6b1bdcb890370f2f2419fe06d0fdf7628ad0083d52da1ecfe991164711bbf9297e75353de96f1740695d07610567b1240549af9cbd87d06919ac31c859ad37ab6907c311b4756e1e208775989a4f691bff4bbbc58174d2a96b1d0d970a05114d7ee57dfc33b1bafaf6e0d820e838427018b6435f903df04ba7fd34d73f843df9434b164e0220baabb10c8978c3f4c6b7da79d8220a968356d15090dea07df9606f665cbec14d218dd3d691cce2866a58840971b6a57b76af88b1a65fdffd2c080281a6ab20be5879e0330eb7ff70871ce684e7174ada5dc3159c461375a0796b17ce7beca83cf34f65976d237aee993db48d34a4e344f4d8b7e99119168bdd7");
        f5053d = Collections.singletonList(bVar);
    }

    /* JADX INFO: renamed from: a */
    public static void m2573a(String str) {
        f5050a = str;
        str.hashCode();
        if (str.equals("hk")) {
            f5053d = Collections.singletonList(f5052c);
        } else {
            f5053d = Collections.singletonList(f5051b);
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m2574b() {
        return TextUtils.isEmpty(f5050a) || TextUtils.equals(AdvanceSetting.CLEAR_NOTIFICATION, f5050a);
    }

    /* JADX INFO: renamed from: a */
    public static String m2572a() {
        return f5050a;
    }
}
