package com.byazt.p252ab;

import android.text.TextUtils;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p789yh.C10907vf;

/* JADX INFO: renamed from: com.byazt.ab.jq */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1722, 181})
public class C6947jq {
    /* JADX INFO: renamed from: vf */
    public static Object m26494vf(C10907vf c10907vf) {
        InterfaceC6957z interfaceC6957zM26493vf;
        if (c10907vf == null || (interfaceC6957zM26493vf = m26493vf(c10907vf.m53213vf())) == null) {
            return null;
        }
        return interfaceC6957zM26493vf.mo26491vf(null, c10907vf.m53212a());
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceC6957z m26493vf(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        str.hashCode();
        switch (str) {
            case "toNumber":
                return new C6950lg();
            case "toString":
                return new C6952qa();
            case "formatDecimal":
                return new C6951mj();
            case "modArray":
                return new C6949l();
            case "find":
                return new C6955w();
            case "join":
                return new C6943fo();
            case "size":
                return new C6948ju();
            case "includes":
                return new C6956y();
            case "chunk":
                return new C6954vf();
            case "exist":
                return new C6946i();
            case "split":
                return new C6945h();
            case "decodeUrl":
                return new C6940a();
            case "translate":
                return new C6941cz();
            case "encodeUrl":
                return new C6942dt();
            case "isDigit":
                return new C6944g();
            default:
                return null;
        }
    }
}
