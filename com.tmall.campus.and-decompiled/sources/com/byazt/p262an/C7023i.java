package com.byazt.p262an;

import com.byazt.p430ib.C8246jq;
import com.byazt.p430ib.C8248l;
import com.byazt.p430ib.C8250mg;
import com.byazt.p430ib.C8260tn;
import com.byazt.p430ib.InterfaceC8247ju;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.Comparator;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.network.util.Constants;

/* JADX INFO: renamed from: com.byazt.an.i */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 1710, 73})
public final class C7023i {

    /* JADX INFO: renamed from: vf */
    public static final Pattern f28513vf = Pattern.compile(" +([^ \"=]*)=(:?\"([^\"]*)\"|([^ \"=]*)) *(:?,|$)");

    /* JADX INFO: renamed from: vf */
    public static long m27001vf(C8250mg c8250mg) {
        return m27000vf(c8250mg.m37487mj());
    }

    /* JADX INFO: renamed from: vf */
    public static long m27000vf(C8246jq c8246jq) {
        return m27002vf(c8246jq.m37457vf(Constants.Protocol.CONTENT_LENGTH));
    }

    /* JADX INFO: renamed from: vf */
    private static long m27002vf(String str) {
        if (str == null) {
            return -1L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Set<String> m26996a(C8246jq c8246jq) {
        Set<String> setEmptySet = Collections.emptySet();
        int iM37455vf = c8246jq.m37455vf();
        for (int i = 0; i < iM37455vf; i++) {
            if ("Vary".equalsIgnoreCase(c8246jq.m37456vf(i))) {
                String strM37452a = c8246jq.m37452a(i);
                if (setEmptySet.isEmpty()) {
                    setEmptySet = new TreeSet<>((Comparator<? super String>) String.CASE_INSENSITIVE_ORDER);
                }
                for (String str : strM37452a.split(SymbolExpUtil.SYMBOL_COMMA)) {
                    setEmptySet.add(str.trim());
                }
            }
        }
        return setEmptySet;
    }

    /* JADX INFO: renamed from: a */
    public static C8246jq m26995a(C8250mg c8250mg) {
        return m27003vf(c8250mg.m37480fo().m37489vf().m37660t(), c8250mg.m37487mj());
    }

    /* JADX INFO: renamed from: vf */
    public static C8246jq m27003vf(C8246jq c8246jq, C8246jq c8246jq2) {
        Set<String> setM26996a = m26996a(c8246jq2);
        if (setM26996a.isEmpty()) {
            return new C8246jq.vf().m37464vf();
        }
        C8246jq.vf vfVar = new C8246jq.vf();
        int iM37455vf = c8246jq.m37455vf();
        for (int i = 0; i < iM37455vf; i++) {
            String strM37456vf = c8246jq.m37456vf(i);
            if (setM26996a.contains(strM37456vf)) {
                vfVar.m37463vf(strM37456vf, c8246jq.m37452a(i));
            }
        }
        return vfVar.m37464vf();
    }

    /* JADX INFO: renamed from: vf */
    public static void m27004vf(InterfaceC8247ju interfaceC8247ju, C8260tn c8260tn, C8246jq c8246jq) {
        if (interfaceC8247ju == InterfaceC8247ju.f36052vf) {
            return;
        }
        C8248l.m37472vf(c8260tn, c8246jq).isEmpty();
    }

    /* JADX INFO: renamed from: t */
    public static boolean m26997t(C8250mg c8250mg) {
        if (c8250mg.m37489vf().m37656a().equals("HEAD")) {
            return false;
        }
        int iM37488t = c8250mg.m37488t();
        return (((iM37488t >= 100 && iM37488t < 200) || iM37488t == 204 || iM37488t == 304) && m27001vf(c8250mg) == -1 && !"chunked".equalsIgnoreCase(c8250mg.m37490vf("Transfer-Encoding"))) ? false : true;
    }

    /* JADX INFO: renamed from: vf */
    public static int m26999vf(String str, int i, String str2) {
        while (i < str.length() && str2.indexOf(str.charAt(i)) == -1) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: vf */
    public static int m26998vf(String str, int i) {
        char cCharAt;
        while (i < str.length() && ((cCharAt = str.charAt(i)) == ' ' || cCharAt == '\t')) {
            i++;
        }
        return i;
    }

    /* JADX INFO: renamed from: a */
    public static int m26994a(String str, int i) {
        try {
            long j = Long.parseLong(str);
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            if (j < 0) {
                return 0;
            }
            return (int) j;
        } catch (NumberFormatException unused) {
            return i;
        }
    }
}
