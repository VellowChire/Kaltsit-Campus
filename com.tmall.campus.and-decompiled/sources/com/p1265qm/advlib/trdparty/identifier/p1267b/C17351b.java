package com.p1265qm.advlib.trdparty.identifier.p1267b;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import com.p1265qm.advlib.trdparty.identifier.bean.BaseDevice;
import com.p1265qm.advlib.trdparty.identifier.bean.FcDeviceInfo;
import com.p1265qm.advlib.trdparty.identifier.bean.FyDeviceInfo;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17345b;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17346c;
import com.p1265qm.advlib.trdparty.identifier.p1266a.C17349f;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.p1265qm.advlib.trdparty.identifier.utils.C17355a;
import com.p1265qm.advlib.trdparty.identifier.utils.C17356b;
import com.p1265qm.advlib.trdparty.identifier.utils.C17359e;
import com.p1265qm.advlib.trdparty.identifier.utils.C17362h;
import com.p1265qm.advlib.trdparty.identifier.utils.C17363i;
import com.p1265qm.advlib.trdparty.identifier.utils.C17364j;
import com.p1265qm.advlib.trdparty.identifier.utils.C17365k;
import com.p1265qm.advlib.trdparty.identifier.utils.C17366l;
import com.p1265qm.advlib.trdparty.identifier.utils.C17369o;
import com.p1265qm.advlib.trdparty.identifier.utils.NativeUtils;
import com.p1265qm.advlib.trdparty.identifier.utils.p1270q.C17371a;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.p1580ut.mini.behavior.edgecomputing.datacollector.core.UTDataCollectorNodeColumn;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import com.ubixnow.ooooo.oOO000o;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.b.b */
/* JADX INFO: loaded from: classes6.dex */
public class C17351b {

    /* JADX INFO: renamed from: d */
    public static int f64395d;

    /* JADX INFO: renamed from: e */
    public static long f64396e;

    /* JADX INFO: renamed from: g */
    public static String f64398g;

    /* JADX INFO: renamed from: j */
    public static long f64401j;

    /* JADX INFO: renamed from: n */
    public static volatile String f64405n;

    /* JADX INFO: renamed from: o */
    private static boolean f64406o;

    /* JADX INFO: renamed from: p */
    private static String[] f64407p;

    /* JADX INFO: renamed from: a */
    private static final String[] f64392a = {"com.jifen.ac"};

    /* JADX INFO: renamed from: b */
    private static final String[] f64393b = {"com.jifen.ac"};

    /* JADX INFO: renamed from: c */
    private static final String[] f64394c = {"com.jifen.op"};

    /* JADX INFO: renamed from: f */
    public static Map<String, Long> f64397f = new HashMap();

    /* JADX INFO: renamed from: h */
    public static int f64399h = -1;

    /* JADX INFO: renamed from: i */
    public static int f64400i = 0;

    /* JADX INFO: renamed from: k */
    public static boolean f64402k = false;

    /* JADX INFO: renamed from: l */
    public static boolean f64403l = false;

    /* JADX INFO: renamed from: m */
    public static int f64404m = 0;

    /* JADX INFO: renamed from: q */
    private static boolean f64408q = false;

    /* JADX INFO: renamed from: r */
    private static boolean f64409r = false;

    /* JADX INFO: renamed from: s */
    private static boolean f64410s = false;

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.b.b$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f64411a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FyDeviceInfo f64412b;

        public a(String str, FyDeviceInfo fyDeviceInfo) {
            this.f64411a = str;
            this.f64412b = fyDeviceInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C17373a.m76066a((Object) ("inno_" + this.f64411a));
            C17351b.m75847b(this.f64412b, this.f64411a);
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.b.b$b */
    public class b implements C17363i.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f64413a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FyDeviceInfo f64414b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Map f64415c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Map f64416d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ String f64417e;

        /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.b.b$b$a */
        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                String strM76016b = C17366l.m76016b();
                byte[] bArr = (byte[]) b.this.f64415c.get("cInfo");
                byte[] bArr2 = (byte[]) b.this.f64415c.get("jInfo");
                b bVar = b.this;
                C17351b.m75849b(strM76016b, bArr, bArr2, bVar.f64416d, bVar.f64417e);
            }
        }

        public b(String str, FyDeviceInfo fyDeviceInfo, Map map, Map map2, String str2) {
            this.f64413a = str;
            this.f64414b = fyDeviceInfo;
            this.f64415c = map;
            this.f64416d = map2;
            this.f64417e = str2;
        }

        @Override // com.p1265qm.advlib.trdparty.identifier.utils.C17363i.d
        /* JADX INFO: renamed from: a */
        public void mo75860a(String str) {
            try {
                C17373a.m76066a((Object) ("auto up " + this.f64413a + TextNode.PADDING_TEXT + C17366l.m76017c() + "--" + str));
                if ("changeCp".equals(this.f64413a)) {
                    C17346c.m75788v();
                }
                C17350a.m75805d(System.currentTimeMillis());
                C17351b.m75852c();
                C17351b.m75857d(str, this.f64414b.act, true);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }

        @Override // com.p1265qm.advlib.trdparty.identifier.utils.C17363i.d
        /* JADX INFO: renamed from: b */
        public void mo75861b(String str) {
            try {
                if (TextUtils.isEmpty(str) || !str.contains("UnknownHostException")) {
                    FyDeviceInfo fyDeviceInfo = this.f64414b;
                    fyDeviceInfo.lerr = str;
                    C17351b.m75854c(str, fyDeviceInfo.act, true);
                } else {
                    C17349f.f64390a.execute(new a());
                }
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.b.b$c */
    public class c implements C17363i.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f64419a;

        public c(String str) {
            this.f64419a = str;
        }

        @Override // com.p1265qm.advlib.trdparty.identifier.utils.C17363i.d
        /* JADX INFO: renamed from: a */
        public void mo75860a(String str) {
            try {
                if ("changeCp".equals(this.f64419a)) {
                    C17346c.m75788v();
                }
                C17350a.m75805d(System.currentTimeMillis());
                C17351b.m75852c();
                C17351b.m75857d(str, this.f64419a, true);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }

        @Override // com.p1265qm.advlib.trdparty.identifier.utils.C17363i.d
        /* JADX INFO: renamed from: b */
        public void mo75861b(String str) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    C17351b.m75856d(str);
                }
                C17351b.m75854c(str, this.f64419a, true);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.b.b$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ FcDeviceInfo f64420a;

        public d(FcDeviceInfo fcDeviceInfo) {
            this.f64420a = fcDeviceInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C17351b.m75846b(this.f64420a);
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.b.b$e */
    public class e implements C17363i.d {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ FcDeviceInfo f64421a;

        public e(FcDeviceInfo fcDeviceInfo) {
            this.f64421a = fcDeviceInfo;
        }

        @Override // com.p1265qm.advlib.trdparty.identifier.utils.C17363i.d
        /* JADX INFO: renamed from: a */
        public void mo75860a(String str) {
            try {
                C17373a.m76066a((Object) ("Uptouch " + C17366l.m76015a() + SymbolExpUtil.SYMBOL_COLON + str));
                C17351b.m75857d(str, this.f64421a.act, false);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }

        @Override // com.p1265qm.advlib.trdparty.identifier.utils.C17363i.d
        /* JADX INFO: renamed from: b */
        public void mo75861b(String str) {
            try {
                C17351b.m75854c(str, this.f64421a.act, false);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m75852c() {
        try {
            C17350a.m75807e();
            C17350a.m75804d();
        } catch (Exception e2) {
            C17373a.m76069a((Throwable) e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m75856d(String str) {
        try {
            String strM75997a = C17364j.m75997a(C17346c.m75777k());
            String strM75819k = C17350a.m75819k();
            if (!TextUtils.isEmpty(strM75819k)) {
                if (strM75819k.contains(strM75997a)) {
                    strM75997a = strM75819k;
                } else {
                    strM75997a = strM75819k + SymbolExpUtil.SYMBOL_COMMA + strM75819k;
                }
            }
            C17373a.m76066a((Object) ("SAVE NET STAT:" + strM75997a));
            C17350a.m75803c(strM75997a);
            C17350a.m75800b(str);
        } catch (Exception e2) {
            C17373a.m76069a((Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m75859e(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
                C17371a.m76053a(C17346c.m75777k(), f64392a, str, ".tk");
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75847b(FyDeviceInfo fyDeviceInfo, String str) {
        if (fyDeviceInfo != null) {
            try {
                if (fyDeviceInfo.isEmpty()) {
                    return;
                }
                if (f64397f == null) {
                    f64397f = new HashMap(16);
                }
                if (("auto".equals(str) || "checkinfo".equals(str)) && f64397f.get(str) != null && System.currentTimeMillis() - f64397f.get(str).longValue() < 30000) {
                    return;
                }
                f64397f.put(str, Long.valueOf(System.currentTimeMillis()));
                long jCurrentTimeMillis = System.currentTimeMillis();
                long j = f64396e;
                if (j == 0 || jCurrentTimeMillis - j >= 5000) {
                    f64396e = jCurrentTimeMillis;
                } else {
                    f64396e = jCurrentTimeMillis + 5000;
                    Thread.sleep(5000L);
                }
                if (f64395d == -1) {
                    f64395d = 0;
                }
                if (str != null) {
                    fyDeviceInfo.act = str;
                }
                try {
                    if ("auto".equals(str)) {
                        f64402k = true;
                    }
                    if (AtomString.ATOM_EXT_abs.equals(str)) {
                        f64403l = true;
                    }
                } catch (Throwable th) {
                    C17373a.m76066a((Object) ("error:" + th.getMessage()));
                }
                fyDeviceInfo.reloadSomeData();
                if (C17346c.m75780n() > 0) {
                    fyDeviceInfo.inits = String.valueOf(C17346c.m75780n());
                }
                if (C17346c.m75781o() > 0) {
                    fyDeviceInfo.cbts = String.valueOf(C17346c.m75781o());
                }
                long j2 = InnoMain.f64454ct;
                if (j2 > 0) {
                    fyDeviceInfo.ot2 = String.valueOf(j2);
                }
                fyDeviceInfo.lpt = C17350a.m75821l();
                fyDeviceInfo.lrt = C17350a.m75823m();
                C17350a.m75802c(System.currentTimeMillis());
                if (TextUtils.isEmpty(fyDeviceInfo.imei)) {
                    f64399h = 0;
                } else {
                    f64399h = 1;
                }
                C17369o.m76045d(C17346c.m75777k(), "inno_scshot", "0");
                m75839a(fyDeviceInfo);
                Map<String, byte[]> mapM75851c = m75851c(fyDeviceInfo, str);
                if (TextUtils.isEmpty(f64405n)) {
                    synchronized (C17351b.class) {
                        f64405n = "agzf" + Base64.encodeToString(mapM75851c.get("cInfo"), 11);
                    }
                }
                Map<String, String> mapM75836a = m75836a(mapM75851c.get("cInfo"), mapM75851c.get("jInfo"), fyDeviceInfo);
                C17350a.m75801c();
                C17350a.m75809f();
                String strM76017c = C17366l.m76017c();
                C17373a.m76066a((Object) strM76017c);
                if (mapM75851c.get("cInfo") != null) {
                    C17373a.m76066a((Object) ("***compressed: " + mapM75851c.get("cInfo").length));
                }
                C17363i.m75993a(strM76017c, mapM75851c.get("jInfo"), mapM75851c.get("cInfo"), mapM75836a, new b(str, fyDeviceInfo, mapM75851c, mapM75836a, fyDeviceInfo.act));
            } catch (Exception e2) {
                C17373a.m76069a((Throwable) e2);
            } catch (Throwable th2) {
                C17373a.m76069a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75840a(FyDeviceInfo fyDeviceInfo, String str) {
        if (fyDeviceInfo == null || fyDeviceInfo.isEmpty()) {
            return;
        }
        C17373a.m76066a((Object) ("start auto " + str));
        C17349f.f64390a.execute(new a(str, fyDeviceInfo));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static void m75854c(String str, String str2, boolean z) {
        Log.e("inno", "http访问失败: " + str);
        f64397f.remove(str2);
        m75858e();
        if (z) {
            f64395d = -1;
        }
        if (str != null && str.toLowerCase().contains("ssl") && C17366l.m76018d()) {
            C17355a.m75941a();
            f64408q = true;
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m75858e() {
        try {
            String strM75835a = m75835a(C17346c.m75777k());
            if (C17346c.m75785s() == null || TextUtils.isEmpty(strM75835a) || "null".equals(strM75835a)) {
                return;
            }
            C17346c.m75785s().getOpenid(strM75835a, 0, "");
            C17346c.m75755a((InnoMain.CallBack) null);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m75839a(FyDeviceInfo fyDeviceInfo) {
        try {
            String strM75819k = C17350a.m75819k();
            C17373a.m76066a((Object) ("LOAD lastNetSt:" + strM75819k));
            if (!TextUtils.isEmpty(strM75819k) && strM75819k.length() <= 1024) {
                fyDeviceInfo.netStat = strM75819k;
            } else {
                fyDeviceInfo.netStat = "";
            }
            String strM75817j = C17350a.m75817j();
            fyDeviceInfo.lerr = "";
            if (!TextUtils.isEmpty(strM75817j) && strM75817j.length() <= 1024) {
                fyDeviceInfo.lerr = strM75817j;
            } else {
                fyDeviceInfo.lerr = "";
            }
        } catch (Exception e2) {
            C17373a.m76069a((Throwable) e2);
        }
    }

    /* JADX INFO: renamed from: c */
    private static Map<String, byte[]> m75851c(FyDeviceInfo fyDeviceInfo, String str) {
        byte[] bArrM75932a;
        HashMap map = new HashMap(2);
        String value = fyDeviceInfo.getValue(fyDeviceInfo);
        if (value == null) {
            fyDeviceInfo.cerr += "act=" + fyDeviceInfo.act + " r=null,";
        } else if (value.length() == 0) {
            fyDeviceInfo.cerr += "act=" + fyDeviceInfo.act + " r.len=0,";
        }
        C17373a.m76068a("GET VALUE " + value);
        try {
            boolean z = C17373a.f64574a;
            if (str.equals(MUSEvent.ON_LOAD)) {
                bArrM75932a = NativeUtils.m75932a(value, 98);
                if (bArrM75932a == null || bArrM75932a.length == 0) {
                    bArrM75932a = NativeUtils.m75932a(value, 98);
                }
            } else {
                byte[] bArrM75932a2 = NativeUtils.m75932a(value, z ? 1 : 0);
                if (bArrM75932a2 == null || bArrM75932a2.length == 0) {
                    bArrM75932a = NativeUtils.m75932a(value, z ? 1 : 0);
                } else {
                    bArrM75932a = bArrM75932a2;
                }
            }
            if (bArrM75932a != null && bArrM75932a.length != 0) {
                map.put("cInfo", bArrM75932a);
                map.put("jInfo", null);
            } else {
                if (bArrM75932a == null) {
                    fyDeviceInfo.cerr += "so err,";
                }
                if (bArrM75932a != null) {
                    fyDeviceInfo.cerr += "java err,";
                }
                C17373a.m76070b("*****so文件报错***" + fyDeviceInfo.cerr);
                map.put("cInfo", null);
                map.put("jInfo", C17362h.m75991a(value));
            }
        } catch (Exception e2) {
            C17373a.m76069a((Throwable) e2);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static void m75857d(String str, String str2, boolean z) {
        long j;
        InnoMain.SubChannelReturn subChannelReturn;
        C17373a.m76066a((Object) ("SUCCESS!!!---" + str));
        FyDeviceInfo fyDeviceInfoM75779m = C17346c.m75779m();
        if (z && !MUSEvent.ON_LOAD.equals(str2)) {
            f64398g = C17369o.m76040a(new Date(), oOO000o.OooO00o);
        }
        try {
            if (!z) {
                f64401j = System.currentTimeMillis();
                C17369o.m76045d(C17346c.m75777k(), "inno_YKsuccessTime", String.valueOf(System.currentTimeMillis()));
            } else {
                m75845b();
            }
            if ("auto".equals(str2)) {
                C17369o.m76045d(C17346c.m75777k(), "inno_successdate_nt", String.valueOf(System.currentTimeMillis()));
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        if (z) {
            f64395d = 1;
        }
        if (!f64406o) {
            f64406o = true;
        }
        Map<String, Object> mapM75978a = C17359e.m75978a(str);
        if (mapM75978a == null) {
            return;
        }
        if (!"000".equals(mapM75978a.get("code"))) {
            if (BiddingConst.ADN_ID.VIVO.equals(mapM75978a.get("code"))) {
                C17371a.m76050a(C17346c.m75777k());
            }
            C17373a.m76070b("参数异常: " + mapM75978a);
        }
        if ("000".equals(mapM75978a.get("code")) && "upimei".equals(str2)) {
            C17369o.m76045d(C17346c.m75777k(), "inno_isupimei", "1");
        }
        if (mapM75978a.get("data") != null) {
            Map map = (Map) mapM75978a.get("data");
            if (map.get("token") != null) {
                m75859e(map.get("token").toString());
            }
            if (map.get("acid") != null) {
                m75853c(map.get("acid").toString());
            }
            if (map.get("openid") != null) {
                m75842a(map.get("openid").toString(), map.get("isnew"), "");
            }
            if (map.get("bv") != null) {
                C17350a.m75797a(map.get("ba") != null ? map.get("ba").toString() : null, map.get("bad") != null ? map.get("bad").toString() : null, map.get("bv").toString(), fyDeviceInfoM75779m);
            }
            if (map.get("sav") != null) {
                String string = map.get("sav").toString();
                if (!TextUtils.equals(C17350a.m75834x(), string)) {
                    C17350a.m75822l(string);
                    if (map.get("sa") != null) {
                        C17350a.m75820k(map.get("sa").toString());
                    }
                }
            }
            if (map.get("buv") != null) {
                fyDeviceInfoM75779m.buv = map.get("buv").toString();
                C17350a.m75812g(map.get("buv").toString());
            }
            if (map.get("bu") != null) {
                C17350a.m75810f(map.get("bu").toString());
            }
            if (map.get("deeppath") != null && !"".equals(map.get("deeppath")) && (subChannelReturn = InnoMain.subChannelReturn) != null) {
                subChannelReturn.getResult(map.get("deeppath").toString());
                InnoMain.subChannelReturn = null;
            }
            if (map.get("bpidnv") != null) {
                fyDeviceInfoM75779m.bpidnv = map.get("bpidnv").toString();
                C17350a.m75818j(map.get("bpidnv").toString());
            }
            if (map.get("bpidn") != null) {
                C17350a.m75816i(map.get("bpidn").toString());
            }
            int i = 0;
            if (map.get("ac") != null && map.get("rc") != null && map.get(UTDataCollectorNodeColumn.PAGE) != null) {
                try {
                    f64400i = 0;
                    try {
                        String[] strArrSplit = map.get(UTDataCollectorNodeColumn.PAGE).toString().split(SymbolExpUtil.SYMBOL_COMMA);
                        if (strArrSplit.length > 0) {
                            if (C17355a.f64478a == null) {
                                C17355a.f64478a = new HashMap(16);
                            }
                            for (String str3 : strArrSplit) {
                                C17355a.f64478a.put(str3, Boolean.TRUE);
                            }
                        }
                    } catch (Throwable th2) {
                        C17373a.m76069a(th2);
                    }
                } catch (Throwable th3) {
                    C17373a.m76069a(th3);
                }
            }
            if (map.get("heart_time") != null && !"".equals(map.get("heart_time"))) {
                try {
                    int i2 = Integer.parseInt(map.get("heart_time").toString());
                    if (i2 > 0) {
                        i = i2;
                    }
                    if (i > 0 && i < 30) {
                        i = 30;
                    }
                    f64400i = i * 1000;
                } catch (Throwable th4) {
                    C17373a.m76069a(th4);
                }
            }
            if (map.get("screen") != null && !"".equals(map.get("screen"))) {
                try {
                    C17365k.f64534f = Integer.parseInt(map.get("screen").toString());
                } catch (Throwable th5) {
                    C17373a.m76069a(th5);
                }
            }
            if (map.get("crawler_enable") != null) {
                try {
                    C17356b.f64484a = Integer.parseInt(map.get("crawler_enable").toString());
                } catch (Throwable th6) {
                    C17373a.m76069a(th6);
                }
            }
            if (map.get("server_ts") != null && map.get("crawler_lv") != null && map.get("crawler_cfg") != null) {
                try {
                    j = Long.parseLong(map.get("server_ts").toString()) - (System.currentTimeMillis() / 1000);
                } catch (Throwable th7) {
                    C17373a.m76069a(th7);
                    j = 0;
                }
                try {
                    C17356b.m75945a().m75955a(map.get("crawler_cfg").toString(), j, map.get("crawler_lv").toString());
                } catch (Throwable th8) {
                    C17373a.m76069a(th8);
                }
            }
        }
        m75858e();
    }

    /* JADX INFO: renamed from: a */
    public static void m75838a(FcDeviceInfo fcDeviceInfo) {
        C17373a.m76066a((Object) ("up touch~~ " + fcDeviceInfo.act));
        if (C17346c.m75782p().needFcUpload() && !fcDeviceInfo.isEmpty()) {
            C17349f.f64390a.execute(new d(fcDeviceInfo));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.util.Map<java.lang.String, java.lang.String>] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX INFO: renamed from: a */
    private static Map<String, String> m75836a(byte[] bArr, byte[] bArr2, BaseDevice baseDevice) {
        String strValueOf;
        String strM76037a;
        String str;
        HashMap map;
        ?? r1 = bArr2;
        HashMap map2 = new HashMap(16);
        try {
            strValueOf = String.valueOf(System.currentTimeMillis() / 1000);
            strM76037a = C17369o.m76037a(16);
            str = baseDevice.openid;
            if (!C17371a.m76059b(str)) {
                str = baseDevice.ncuid;
            }
        } catch (Throwable th) {
            th = th;
            r1 = map2;
        }
        try {
            try {
                if (bArr == null || bArr.length <= 0) {
                    HashMap map3 = map2;
                    if (bArr2 != null) {
                        HashMap map4 = map3;
                        byte[] bArr3 = new byte[bArr2.length + "Ji5m,-ngmAX7Pb8qH.b=*a4B!3c&~(@6".getBytes().length + strM76037a.getBytes().length + strValueOf.getBytes().length];
                        System.arraycopy(bArr2, 0, bArr3, 0, bArr2.length);
                        System.arraycopy("Ji5m,-ngmAX7Pb8qH.b=*a4B!3c&~(@6".getBytes(), 0, bArr3, bArr2.length, "Ji5m,-ngmAX7Pb8qH.b=*a4B!3c&~(@6".getBytes().length);
                        System.arraycopy(strM76037a.getBytes(), 0, bArr3, bArr2.length + "Ji5m,-ngmAX7Pb8qH.b=*a4B!3c&~(@6".getBytes().length, strM76037a.getBytes().length);
                        System.arraycopy(strValueOf.getBytes(), 0, bArr3, bArr2.length + "Ji5m,-ngmAX7Pb8qH.b=*a4B!3c&~(@6".getBytes().length + strM76037a.getBytes().length, strValueOf.getBytes().length);
                        String str2 = "p=a&m=g&c=g&e=0&s=mj&r=" + strM76037a + "&t=" + strValueOf + "&v=" + C17369o.m76041a(bArr3) + "&cid=" + baseDevice.cid + "&act=" + baseDevice.act + "&pidn=" + baseDevice.pidn + "&cv=" + baseDevice.f64426cv + "&tk=" + str + "&err=" + baseDevice.lerr;
                        HashMap map5 = map4;
                        map5.put("X-Sign", str2);
                        baseDevice.cerr += "no sign,";
                        r1 = map5;
                        map = map4;
                    } else {
                        baseDevice.cerr += "no javaInfo,";
                        r1 = map3;
                    }
                } else {
                    String strM75930a = NativeUtils.m75930a(bArr, strValueOf, strM76037a);
                    StringBuilder sb = new StringBuilder();
                    HashMap map6 = map2;
                    sb.append("a=0&p=a&m=g&c=z&e=f&s=m3&r=");
                    sb.append(strM76037a);
                    sb.append("&t=");
                    sb.append(strValueOf);
                    sb.append("&v=");
                    sb.append(strM75930a);
                    sb.append("&cid=");
                    sb.append(baseDevice.cid);
                    sb.append("&act=");
                    sb.append(baseDevice.act);
                    sb.append("&pidn=");
                    sb.append(baseDevice.pidn);
                    sb.append("&cv=");
                    sb.append(baseDevice.f64426cv);
                    sb.append("&tk=");
                    sb.append(str);
                    sb.append("&err=");
                    sb.append(baseDevice.lerr);
                    String string = sb.toString();
                    HashMap map7 = map6;
                    map7.put("X-Sign", string);
                    r1 = map7;
                    map = map6;
                }
            } catch (Throwable th2) {
                th = th2;
                C17373a.m76069a(th);
                return r1;
            }
        } catch (Throwable th3) {
            th = th3;
            r1 = map;
            C17373a.m76069a(th);
            return r1;
        }
        return r1;
    }

    /* JADX INFO: renamed from: a */
    public static void m75842a(String str, Object obj, String str2) {
        try {
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
            if (!str.equals(C17345b.m75746d())) {
                C17345b.m75747d(str);
                C17346c.m75779m().openid = str;
                C17369o.m76044c(C17346c.m75777k(), "ACopenid", str);
            }
            int i = 0;
            if (obj != null) {
                try {
                    if ("1".equals(obj.toString())) {
                        try {
                            f64404m = 1;
                            C17369o.m76045d(C17346c.m75777k(), "device_new", "1");
                            InnoMain.IsnewCallback isnewCallback = InnoMain.isnewcallback;
                            if (isnewCallback != null) {
                                isnewCallback.getisnew(1);
                            }
                            i = 1;
                        } catch (Throwable th2) {
                            th = th2;
                            i = 1;
                            C17373a.m76069a(th);
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            try {
                if (C17346c.m75785s() != null) {
                    C17346c.m75785s().getOpenid(str, i, str2);
                    C17346c.m75755a((InnoMain.CallBack) null);
                }
            } catch (Throwable th4) {
                C17373a.m76069a(th4);
            }
            if (C17371a.m76059b(str)) {
                try {
                    if (f64410s) {
                        return;
                    }
                    f64410s = true;
                    String packageName = C17346c.m75777k().getPackageName();
                    C17371a.m76056a("openid", C17346c.m75777k(), str, f64394c, "openid" + packageName);
                    return;
                } catch (Throwable th5) {
                    C17373a.m76069a(th5);
                    return;
                }
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m75853c(String str) {
        try {
            if (!TextUtils.isEmpty(str) && !"null".equals(str)) {
                C17345b.m75741a(str);
                C17346c.m75779m().acid = str;
                C17371a.m76056a("acid", C17346c.m75777k(), str, f64393b, "acid");
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m75835a(Context context) {
        try {
            String strM75746d = C17345b.m75746d();
            if (C17371a.m76059b(strM75746d)) {
                return strM75746d;
            }
            String packageName = context.getPackageName();
            String strM76038a = C17369o.m76038a(context, "ACopenid", "");
            if (!C17371a.m76059b(strM76038a)) {
                strM76038a = C17371a.m76049a("openid", context, f64394c, "openid" + packageName, "ACopenid");
            }
            if (C17371a.m76059b(strM76038a)) {
                C17345b.m75747d(strM76038a);
            }
            return strM76038a;
        } catch (Throwable th) {
            C17373a.m76069a(th);
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static void m75849b(String str, byte[] bArr, byte[] bArr2, Map<String, String> map, String str2) {
        C17363i.m75993a(str, bArr, bArr2, map, new c(str2));
    }

    /* JADX INFO: renamed from: b */
    public static void m75846b(FcDeviceInfo fcDeviceInfo) {
        byte[] bArrM75991a;
        C17373a.m76066a((Object) ("uptouch impl " + fcDeviceInfo.act));
        try {
            if (fcDeviceInfo.isEmpty() || m75850b(fcDeviceInfo.pidn)) {
                return;
            }
            String value = fcDeviceInfo.getValue();
            C17373a.m76068a("GETVALUE:" + value);
            byte[] bArrM75932a = NativeUtils.m75932a(value, 99);
            if (bArrM75932a == null || bArrM75932a.length == 0) {
                bArrM75932a = NativeUtils.m75932a(value, 99);
            }
            String strM76015a = C17366l.m76015a();
            C17373a.m76066a((Object) strM76015a);
            if (bArrM75932a != null) {
                C17373a.m76066a((Object) ("***compressed: " + bArrM75932a.length));
                bArrM75991a = null;
            } else {
                bArrM75991a = C17362h.m75991a(value);
            }
            C17363i.m75993a(strM76015a, bArrM75991a, bArrM75932a, m75836a(bArrM75932a, bArrM75991a, fcDeviceInfo), new e(fcDeviceInfo));
        } catch (Exception e2) {
            C17373a.m76069a((Throwable) e2);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m75855d() {
        String strM75740a = C17345b.m75740a();
        if (!C17371a.m76059b(strM75740a)) {
            strM75740a = C17371a.m76049a("acid", C17346c.m75777k(), f64393b, "acid", "qtac");
        }
        return C17371a.m76059b(strM75740a) ? strM75740a : "";
    }

    /* JADX INFO: renamed from: b */
    private static boolean m75850b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            if (str.toLowerCase().contains(AtomString.ATOM_EXT_push)) {
                return true;
            }
            String[] strArr = f64407p;
            if (strArr == null || strArr.length == 0) {
                f64407p = C17350a.m75830t().split(SymbolExpUtil.SYMBOL_COMMA);
            }
            String[] strArr2 = f64407p;
            if (strArr2.length == 0) {
                return false;
            }
            for (String str2 : strArr2) {
                if (!TextUtils.isEmpty(str2) && str.toLowerCase().contains(str2)) {
                    return true;
                }
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private static void m75845b() {
        C17369o.m76045d(C17346c.m75777k(), "temp_jclip", null);
        C17346c.m75779m().lerr = null;
        C17346c.m75779m().jclip = null;
    }
}
