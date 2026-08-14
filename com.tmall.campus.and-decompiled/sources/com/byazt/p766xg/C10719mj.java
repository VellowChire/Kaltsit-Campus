package com.byazt.p766xg;

import android.content.Context;
import android.text.TextUtils;
import com.byazt.p634rp.InterfaceC9827vf;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.byazt.xg.mj */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 317, 120})
public class C10719mj {

    /* JADX INFO: renamed from: vf */
    public static final List<String> f49068vf = new ArrayList(Arrays.asList("1", "3", "2"));

    /* JADX INFO: renamed from: vf */
    public static String m52621vf(Context context, InterfaceC9827vf interfaceC9827vf) {
        return m52623vf(C10720t.m52644vf(context, interfaceC9827vf));
    }

    /* JADX INFO: renamed from: vf */
    public static String m52623vf(String str) {
        str.hashCode();
        switch (str) {
            case "46000":
            case "46002":
            case "46004":
            case "46007":
            case "46008":
                return "1";
            case "46001":
            case "46006":
            case "46009":
                return "2";
            case "46003":
            case "46005":
            case "46011":
                return "3";
            default:
                return "0";
        }
    }

    /* JADX INFO: renamed from: vf */
    public static String m52622vf(InterfaceC9827vf interfaceC9827vf, Context context) {
        String strM52633i = C10720t.m52633i(interfaceC9827vf, context);
        String strM52636mj = C10720t.m52636mj(interfaceC9827vf, context);
        String strM52653w = C10720t.m52653w(interfaceC9827vf, context);
        String strM52654y = C10720t.m52654y(interfaceC9827vf, context);
        if (!C10720t.m52627a(context)) {
            return "5";
        }
        if (TextUtils.isEmpty(strM52633i) || TextUtils.isEmpty(strM52636mj)) {
            if (TextUtils.isEmpty(strM52653w) || TextUtils.isEmpty(strM52654y)) {
                return "4";
            }
            return m52623vf(strM52653w + strM52654y);
        }
        if (TextUtils.isEmpty(strM52653w) || TextUtils.isEmpty(strM52654y)) {
            return m52623vf(strM52633i + strM52636mj);
        }
        String strM52623vf = m52623vf(strM52633i + strM52636mj);
        String strM52623vf2 = m52623vf(strM52653w + strM52654y);
        List<String> list = f49068vf;
        if (list.contains(strM52623vf) && list.contains(strM52623vf2) && !strM52623vf2.equals(strM52623vf)) {
            return "6";
        }
        return list.contains(strM52623vf) ? strM52623vf : list.contains(strM52623vf2) ? strM52623vf2 : "0";
    }
}
