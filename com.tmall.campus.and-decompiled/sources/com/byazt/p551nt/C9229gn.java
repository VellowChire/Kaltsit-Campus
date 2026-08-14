package com.byazt.p551nt;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.byazt.p420hs.C8157vf;
import com.byazt.p483kk.C8651a;
import com.byazt.p575oy.C9420y;
import com.byazt.p675tg.InterfaceC10114vf;
import com.ubixnow.ooooo.oO00OOOo;

/* JADX INFO: renamed from: com.byazt.nt.gn */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 819, 1750})
public class C9229gn {

    /* JADX INFO: renamed from: vf */
    public static String f41026vf;

    /* JADX INFO: renamed from: vf */
    public static boolean m43514vf() {
        return C8651a.m40002a() && C9420y.m44864qa().m44931sh();
    }

    /* JADX INFO: renamed from: vf */
    public static String m43513vf(String str) {
        try {
            if (!m43514vf()) {
                return str;
            }
            String strM36874c = C8157vf.m36867l().m36874c();
            if (TextUtils.isEmpty(strM36874c)) {
                return str;
            }
            C8651a.m40009vf("TestHelperUtils", "AnyDoorId=" + strM36874c);
            return Uri.parse(str).buildUpon().appendQueryParameter(m43512a(), strM36874c).appendQueryParameter(oO00OOOo.OooO0OO, "5001121").toString();
        } catch (Throwable unused) {
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m43512a() {
        if (TextUtils.isEmpty(f41026vf)) {
            f41026vf = new String(Base64.decode("ZGV2aWNlX2lk", 0));
        }
        return f41026vf;
    }
}
