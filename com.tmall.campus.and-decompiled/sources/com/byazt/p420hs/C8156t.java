package com.byazt.p420hs;

import android.text.TextUtils;
import com.byazt.p472jy.C8581vf;
import com.byazt.p551nt.C9221a;
import com.byazt.p551nt.C9229gn;
import com.byazt.p551nt.C9246vf;
import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.hs.t */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 900, 15})
public class C8156t {

    /* JADX INFO: renamed from: a */
    public static String f35507a;

    /* JADX INFO: renamed from: vf */
    public static String f35508vf;

    /* JADX INFO: renamed from: vf */
    public static String m36864vf() {
        return C9229gn.m43513vf(m36862i() + "/api/ad/union/mediation/config/");
    }

    /* JADX INFO: renamed from: a */
    public static String m36860a() {
        return C9229gn.m43513vf("https://" + C8155a.m36855a().m41492lg());
    }

    /* JADX INFO: renamed from: t */
    public static String m36863t() {
        return C9229gn.m43513vf(m36862i() + "/api/ad/union/mediation/exchange/");
    }

    /* JADX INFO: renamed from: dt */
    public static String m36861dt() {
        return C9229gn.m43513vf(m36862i() + "/api/ad/union/mediation/reward_video/reward/");
    }

    /* JADX INFO: renamed from: i */
    private static String m36862i() {
        String strM36865w = m36865w();
        return !TextUtils.isEmpty(strM36865w) ? strM36865w : "https://gromore.pangolin-sdk-toutiao.com";
    }

    /* JADX INFO: renamed from: w */
    private static String m36865w() {
        String string = C8581vf.m39682vf().getString("server_dist_host", null);
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        if (TextUtils.equals(string, f35508vf) && !TextUtils.isEmpty(f35507a)) {
            return f35507a;
        }
        f35508vf = string;
        f35507a = null;
        if (!TextUtils.isEmpty(string)) {
            f35507a = C9246vf.m43606a(f35508vf, C9221a.m43480vf());
        }
        if (TextUtils.isEmpty(f35507a)) {
            return null;
        }
        String str = "https://" + f35507a;
        f35507a = str;
        return str;
    }
}
