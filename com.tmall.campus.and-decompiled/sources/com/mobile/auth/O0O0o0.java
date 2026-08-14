package com.mobile.auth;

import android.content.Context;
import android.text.TextUtils;
import com.cmic.sso.sdk.C11513a;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.mobile.auth.O0OO0O;
import com.mobile.auth.O0OOO00;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.ultron.datamodel.imp.ProtocolConst;

/* JADX INFO: loaded from: classes5.dex */
public class O0O0o0 {
    private static String O000000o = null;
    private static String O00000Oo = null;
    private static int O00000o = -1;
    private static long O00000o0;

    private static int O000000o(String str) {
        String strO00000Oo;
        if (TextUtils.isEmpty(O00000Oo)) {
            strO00000Oo = O0OO0O.O00000Oo("pre_sim_key", "");
            O00000Oo = strO00000Oo;
        } else {
            strO00000Oo = O00000Oo;
        }
        if (TextUtils.isEmpty(strO00000Oo)) {
            return 0;
        }
        return strO00000Oo.equals(str) ? 1 : 2;
    }

    public static long O000000o() {
        long jO000000o;
        long j;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (TextUtils.isEmpty(O000000o)) {
            String strO00000Oo = O0OO0O.O00000Oo("phonescripcache", "");
            jO000000o = O0OO0O.O000000o("phonescripstarttime", 0L);
            if (TextUtils.isEmpty(strO00000Oo)) {
                j = 0;
            }
            return Math.max(j / 1000, 0L);
        }
        O0O0O.O00000Oo("PhoneScripUtils", O00000Oo + TextNode.PADDING_TEXT + O00000o0);
        jO000000o = O00000o0;
        j = (jO000000o - jCurrentTimeMillis) - 10000;
        return Math.max(j / 1000, 0L);
    }

    public static String O000000o(Context context) {
        if (!TextUtils.isEmpty(O000000o)) {
            return O000000o;
        }
        String strO00000Oo = O0OO0O.O00000Oo("phonescripcache", "");
        if (TextUtils.isEmpty(strO00000Oo)) {
            O0O0O.O000000o("PhoneScripUtils", "null");
            return null;
        }
        O00000o0 = O0OO0O.O000000o("phonescripstarttime", 0L);
        O00000Oo = O0OO0O.O00000Oo("pre_sim_key", "");
        O00000o = O0OO0O.O000000o("phonescripversion", -1);
        String strO00000Oo2 = O0O0O0o.O00000Oo(context, strO00000Oo);
        O000000o = strO00000Oo2;
        return strO00000Oo2;
    }

    public static void O000000o(final Context context, final String str, long j, final String str2, String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || j <= 0) {
            return;
        }
        O0O0O.O00000Oo("PhoneScripUtils", "save phone scrip simKey = " + str2);
        O000000o = str;
        long j2 = j * 1000;
        O00000o0 = System.currentTimeMillis() + j2;
        O0O0O.O00000Oo("sLifeTime", O00000o0 + "");
        O00000Oo = str2;
        O00000o = 2;
        if (!ProtocolConst.KEY_OPERATOR.equals(str3)) {
            O0OOO00.O000000o(new O0OOO00.O000000o() { // from class: com.mobile.auth.O0O0o0.1
                @Override // com.mobile.auth.O0OOO00.O000000o
                public void O000000o() {
                    O0O0O.O00000Oo("PhoneScripUtils", "start save scrip to sp in sub thread");
                    O0O0o0.O00000Oo(context, str, O0O0o0.O00000o0, str2);
                }
            });
        } else if (j2 > C12930bg.f54279s) {
            O00000o0 = System.currentTimeMillis() + C12930bg.f54279s;
        } else {
            O00000o0 = System.currentTimeMillis() + j2;
        }
    }

    public static void O000000o(boolean z, boolean z2) {
        O0OO0O.O000000o O000000o2 = O0OO0O.O000000o();
        O000000o2.O000000o("phonescripstarttime");
        O000000o2.O000000o("phonescripcache");
        O000000o2.O000000o("pre_sim_key");
        O000000o2.O000000o("phonescripversion");
        if (z2) {
            O000000o2.O000000o();
        } else {
            O000000o2.O00000Oo();
        }
        if (z) {
            O000000o = null;
            O00000Oo = null;
            O00000o0 = 0L;
            O00000o = -1;
        }
    }

    private static boolean O000000o(long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        O0O0O.O00000Oo("PhoneScripUtils", j + "");
        O0O0O.O00000Oo("PhoneScripUtils", jCurrentTimeMillis + "");
        return j - jCurrentTimeMillis > 10000;
    }

    public static boolean O000000o(C11513a c11513a) {
        int iO000000o = O000000o(c11513a.m55689b("scripKey"));
        c11513a.m55682a("imsiState", iO000000o + "");
        O0O0O.O00000Oo("PhoneScripUtils", "simState = " + iO000000o);
        if (iO000000o == 0) {
            return false;
        }
        if (O00000o == -1) {
            O00000o = O0OO0O.O000000o("phonescripversion", -1);
        }
        if (O00000o != 2) {
            O000000o(true, false);
            O0O0O0o.O000000o();
            O0O0O.O00000Oo("PhoneScripUtils", "phoneScriptVersion change");
            return false;
        }
        if (iO000000o != 2) {
            return O00000o0();
        }
        O000000o(true, false);
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O00000Oo(Context context, String str, long j, String str2) {
        String strO000000o = O0O0O0o.O000000o(context, str);
        if (TextUtils.isEmpty(strO000000o)) {
            return;
        }
        O0OO0O.O000000o O000000o2 = O0OO0O.O000000o();
        O000000o2.O000000o("phonescripcache", strO000000o);
        O000000o2.O000000o("phonescripstarttime", j);
        O000000o2.O000000o("phonescripversion", 2);
        O000000o2.O000000o("pre_sim_key", str2);
        O000000o2.O00000Oo();
    }

    private static boolean O00000o0() {
        if (TextUtils.isEmpty(O000000o)) {
            return !TextUtils.isEmpty(O0OO0O.O00000Oo("phonescripcache", "")) && O000000o(O0OO0O.O000000o("phonescripstarttime", 0L));
        }
        O0O0O.O00000Oo("PhoneScripUtils", O00000Oo + TextNode.PADDING_TEXT + O00000o0);
        return O000000o(O00000o0);
    }
}
