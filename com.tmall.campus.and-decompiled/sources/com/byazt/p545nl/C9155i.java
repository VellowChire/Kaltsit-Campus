package com.byazt.p545nl;

import com.byazt.p675tg.InterfaceC10114vf;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: renamed from: com.byazt.nl.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1029, 73})
public class C9155i {

    /* JADX INFO: renamed from: vf */
    public static StringBuffer f40615vf = new StringBuffer();

    /* JADX INFO: renamed from: vf */
    public static void m43027vf(String str, String str2) {
        StringBuffer stringBuffer = f40615vf;
        if (stringBuffer == null || str2 == null) {
            return;
        }
        try {
            if (stringBuffer.length() > 204800) {
                return;
            }
            StringBuffer stringBuffer2 = f40615vf;
            stringBuffer2.append(System.currentTimeMillis());
            stringBuffer2.append(DinamicTokenizer.TokenSEM);
            stringBuffer2.append(str);
            stringBuffer2.append(DinamicTokenizer.TokenSEM);
            stringBuffer2.append(str2);
            stringBuffer2.append('\n');
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: renamed from: vf */
    public static void m43026vf() {
        f40615vf = null;
    }

    /* JADX INFO: renamed from: a */
    public static String m43025a() {
        String string;
        StringBuffer stringBuffer = f40615vf;
        if (stringBuffer == null) {
            string = "";
        } else {
            string = stringBuffer.toString();
        }
        f40615vf = null;
        return string;
    }
}
