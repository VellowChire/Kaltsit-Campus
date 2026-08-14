package com.beizi.fusion;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.beizi.fusion.qm */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6529qm {

    /* JADX INFO: renamed from: b */
    private static C6529qm f25956b;

    /* JADX INFO: renamed from: c */
    private static Map f25957c = new HashMap();

    /* JADX INFO: renamed from: a */
    private boolean f25958a = false;

    /* JADX INFO: renamed from: com.beizi.fusion.qm$a */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            try {
                StringBuilder sb = new StringBuilder();
                for (Map.Entry entry : C6529qm.f25957c.entrySet()) {
                    if (sb.length() > 0) {
                        sb.append("&");
                    }
                    String str = (String) entry.getKey();
                    String str2 = (String) entry.getValue();
                    sb.append(str);
                    sb.append(SymbolExpUtil.SYMBOL_COLON);
                    sb.append(str2);
                }
                if (sb.length() > 0) {
                    String strM21994b = AbstractC6271i3.m21994b(sb.toString());
                    if (TextUtils.isEmpty(strM21994b)) {
                        return;
                    }
                    AbstractC6136d8.m20679a(C6508q1.m23854i().m23874n(), "sdk_version_control", strM21994b);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static synchronized C6529qm m24020b() {
        try {
            if (f25956b == null) {
                synchronized (C6529qm.class) {
                    f25956b = new C6529qm();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return f25956b;
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m24021a(String str) {
        String[] strArrSplit;
        String[] strArrSplit2;
        try {
            if (f25957c == null) {
                return 0;
            }
            try {
                if (!this.f25958a) {
                    String strM20678a = AbstractC6136d8.m20678a(C6508q1.m23854i().m23874n(), "sdk_version_control");
                    if (!TextUtils.isEmpty(strM20678a)) {
                        String strM21993a = AbstractC6271i3.m21993a(strM20678a);
                        if (!TextUtils.isEmpty(strM21993a)) {
                            if (strM21993a.contains("&")) {
                                String[] strArrSplit3 = strM21993a.split("&");
                                if (strArrSplit3 != null && strArrSplit3.length > 0) {
                                    for (String str2 : strArrSplit3) {
                                        if (!TextUtils.isEmpty(str2) && str2.contains(SymbolExpUtil.SYMBOL_COLON) && (strArrSplit2 = str2.split(SymbolExpUtil.SYMBOL_COLON)) != null && strArrSplit2.length == 2) {
                                            f25957c.put(strArrSplit2[0], strArrSplit2[1]);
                                        }
                                    }
                                }
                            } else if (strM21993a.contains(SymbolExpUtil.SYMBOL_COLON) && (strArrSplit = strM21993a.split(SymbolExpUtil.SYMBOL_COLON)) != null && strArrSplit.length == 2) {
                                f25957c.put(strArrSplit[0], strArrSplit[1]);
                            }
                        }
                    }
                }
                this.f25958a = true;
                if (f25957c.containsKey(str)) {
                    String str3 = (String) f25957c.get(str);
                    if ("2".equals(str3)) {
                        return 2;
                    }
                    if ("1".equals(str3)) {
                        return 1;
                    }
                }
            } catch (Exception unused) {
                this.f25958a = true;
            }
            return 0;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m24022a(String str, int i) {
        if (i == 0) {
            return;
        }
        try {
            Map map = f25957c;
            if (map != null) {
                if (map.containsKey(str)) {
                    if (String.valueOf(i).equals((String) f25957c.get(str))) {
                        return;
                    }
                }
                f25957c.put(str, String.valueOf(i));
                C6677w3.m25192b().m25197f().execute(new a());
            }
        } catch (Exception unused) {
        }
    }
}
