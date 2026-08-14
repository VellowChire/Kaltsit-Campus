package com.ubixnow.ooooo;

import com.ubixnow.core.api.UMNAdManager;
import com.ubixnow.utils.BaseUtils;
import java.io.File;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: compiled from: MaterialCheckUtils.java */
/* JADX INFO: loaded from: classes8.dex */
public class o0oO0O0o {
    private static final String OooO00o = "-------MaterialCheckUtils";
    public static String OooO0O0 = "wlist";
    public static String OooO0OO = "currentlist";
    public static final int OooO0oO = 1;
    public static final int OooO0oo = 2;
    public static ConcurrentHashMap<String, Integer> OooO0Oo = new ConcurrentHashMap<>();
    public static ConcurrentHashMap<String, Integer> OooO0o0 = new ConcurrentHashMap<>();
    public static int OooO0o = 60000;

    /* JADX INFO: compiled from: MaterialCheckUtils.java */
    public static class OooO00o implements Runnable {
        public final /* synthetic */ int OooO00o;

        public OooO00o(int i) {
            this.OooO00o = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            o0oO0O0o.OooO00o(o0oO0O0o.OooO0OO, false);
            o0oO0O0o.OooO00o(o0oO0O0o.OooO0O0, true);
            int i = this.OooO00o;
            if (i == 2) {
                new o0O0O0o0().OooO0O0();
            } else if (i == 3) {
                new o0O00oO0().OooO0O0();
            }
        }
    }

    /* JADX INFO: compiled from: MaterialCheckUtils.java */
    public interface OooO0O0 {
        void onFail(int i, String str);

        void onResponse(int i);
    }

    public static void OooO00o(int i) {
        long jOooO0Oo = oO00OOOo.OooO0Oo("wlist_lastTime");
        long jOooO0Oo2 = oO00OOOo.OooO0Oo("blist_lastTime");
        if (i == 2 || i == 3) {
            if (i == 2) {
                OooO0O0 = "wlist";
                if (System.currentTimeMillis() - jOooO0Oo < OooO0o * 30) {
                    ConcurrentHashMap<String, Integer> concurrentHashMap = OooO0Oo;
                    if (concurrentHashMap == null || concurrentHashMap.size() != 0) {
                        return;
                    }
                    OooO00o(OooO0O0, true);
                    return;
                }
                oO00OOOo.OooO00o("wlist_lastTime", System.currentTimeMillis());
            } else if (i == 3) {
                OooO0O0 = "bList";
                if (System.currentTimeMillis() - jOooO0Oo2 < OooO0o * 30) {
                    ConcurrentHashMap<String, Integer> concurrentHashMap2 = OooO0o0;
                    if (concurrentHashMap2 == null || concurrentHashMap2.size() != 0) {
                        return;
                    }
                    OooO00o(OooO0O0, false);
                    return;
                }
                oO00OOOo.OooO00o("blist_lastTime", System.currentTimeMillis());
            }
            oO00o00O.OooO0O0("----Whitelis: ", "---请求列表接口 审核方式 " + i);
            C23660u.OooO00o().OooO0OO(new OooO00o(i));
        }
    }

    private static void OooO0O0(int i, String str, String str2, String str3, String str4, OooO0O0 oooO0O0) {
        o0OOo000 o0ooo000 = new o0OOo000();
        o0ooo000.OooO0Oo = UMNAdManager.getInstance().mConfig.appId;
        o0ooo000.OooO0OO = o0000O0.OooO0O0;
        o0ooo000.OooO0oO = str2;
        o0ooo000.OooO0oo = str3;
        o0ooo000.OooO = str4;
        o0ooo000.OooO0o = str;
        o0ooo000.OooO0o0 = i;
        if (oO00o00O.OooO00o) {
            oO00o00O.OooO0O0("--------Material", "request: " + oO000Oo0.OooO0OO(o0ooo000));
        }
        new o0O0oo0o(o0ooo000, oooO0O0).OooO0O0();
    }

    public static void OooO00o(int i, String str, String str2, String str3, String str4, OooO0O0 oooO0O0) {
        try {
            oO00o00O.OooO0O0(OooO00o, "---Map b size " + OooO0o0.size() + " w: " + OooO0Oo.size());
            String[] strArrSplit = str4.split(SymbolExpUtil.SYMBOL_COMMA);
            int i2 = 0;
            if (o0oO0Ooo.OooO0O0 == 3) {
                while (i2 < strArrSplit.length) {
                    if (OooO0o0.containsKey(strArrSplit[i2])) {
                        oO00o00O.OooO0O0(OooO00o, "黑名单map包含该md5 " + str4);
                        oooO0O0.onResponse(2);
                        return;
                    }
                    i2++;
                }
            } else {
                while (i2 < strArrSplit.length) {
                    if (OooO0Oo.containsKey(strArrSplit[i2])) {
                        i2++;
                    } else {
                        oO00o00O.OooO0O0(OooO00o, "白名单map不含该md5 " + strArrSplit[i2]);
                    }
                }
                oO00o00O.OooO0O0(OooO00o, "白名单包含该md5，审核通过 ");
                oooO0O0.onResponse(1);
                return;
            }
            OooO0O0(i, str, str2, str3, str4, oooO0O0);
        } catch (Exception unused) {
        }
    }

    public static synchronized void OooO00o(String str, boolean z) {
        try {
            if (BaseUtils.getExternalDir() == null) {
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(BaseUtils.getExternalDir().getPath());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(OooO0O0);
            sb.append(str2);
            sb.append(str);
            String string = sb.toString();
            oO00o00O.OooO0O0(OooO00o, "---Map path " + string);
            if (!new File(string).exists()) {
                return;
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) oO00O0o0.OooO0Oo(string);
            if (concurrentHashMap != null) {
                if (z) {
                    OooO0Oo = new ConcurrentHashMap<>(concurrentHashMap);
                } else {
                    OooO0o0 = new ConcurrentHashMap<>(concurrentHashMap);
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
