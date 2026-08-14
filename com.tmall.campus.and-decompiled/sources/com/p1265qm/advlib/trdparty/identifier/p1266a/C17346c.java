package com.p1265qm.advlib.trdparty.identifier.p1266a;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.alipay.sdk.p048m.p085s.C3770a;
import com.p1265qm.advlib.trdparty.identifier.bean.FyDeviceInfo;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17350a;
import com.p1265qm.advlib.trdparty.identifier.p1267b.C17351b;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoCustomController;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.InnoMain;
import com.p1265qm.advlib.trdparty.identifier.p1268pb.Option;
import com.p1265qm.advlib.trdparty.identifier.utils.AppInfomation;
import com.p1265qm.advlib.trdparty.identifier.utils.C17355a;
import com.p1265qm.advlib.trdparty.identifier.utils.C17357c;
import com.p1265qm.advlib.trdparty.identifier.utils.C17365k;
import com.p1265qm.advlib.trdparty.identifier.utils.C17367m;
import com.p1265qm.advlib.trdparty.identifier.utils.C17369o;
import com.p1265qm.advlib.trdparty.identifier.utils.NativeUtils;
import com.p1265qm.advlib.trdparty.identifier.utils.NetworkConnectChangedReceiver;
import com.p1265qm.advlib.trdparty.identifier.utils.p1271r.C17373a;
import com.taobao.tao.log.TLogConstant;
import com.ubixnow.ooooo.oO00OOOo;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.c */
/* JADX INFO: loaded from: classes6.dex */
public class C17346c {

    /* JADX INFO: renamed from: a */
    @SuppressLint({"StaticFieldLeak"})
    public static Context f64363a = null;

    /* JADX INFO: renamed from: b */
    public static boolean f64364b = false;

    /* JADX INFO: renamed from: c */
    public static Hashtable<String, Object> f64365c = null;

    /* JADX INFO: renamed from: d */
    private static FyDeviceInfo f64366d = null;

    /* JADX INFO: renamed from: e */
    private static Option f64367e = null;

    /* JADX INFO: renamed from: f */
    private static InnoMain.CallBack f64368f = null;

    /* JADX INFO: renamed from: g */
    private static InnoCustomController f64369g = null;

    /* JADX INFO: renamed from: h */
    private static String f64370h = "";

    /* JADX INFO: renamed from: i */
    private static String f64371i = "";

    /* JADX INFO: renamed from: j */
    private static String f64372j = "";

    /* JADX INFO: renamed from: k */
    public static String f64373k = "";

    /* JADX INFO: renamed from: l */
    private static String f64374l = "";

    /* JADX INFO: renamed from: m */
    private static int f64375m;

    /* JADX INFO: renamed from: n */
    public static long f64376n;

    /* JADX INFO: renamed from: o */
    private static int f64377o;

    /* JADX INFO: renamed from: p */
    private static volatile String f64378p;

    /* JADX INFO: renamed from: q */
    private static boolean f64379q;

    /* JADX INFO: renamed from: r */
    private static Timer f64380r;

    /* JADX INFO: renamed from: s */
    private static int f64381s;

    /* JADX INFO: renamed from: t */
    private static Timer f64382t;

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.c$a */
    public class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f64383a;

        public a(Context context) {
            this.f64383a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            String strM75835a = C17351b.m75835a(this.f64383a);
            if (TextUtils.isEmpty(strM75835a)) {
                return;
            }
            C17346c.m75757a(strM75835a);
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.c$b */
    public class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f64384a;

        public b(Context context) {
            this.f64384a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            Context context = this.f64384a;
            C17369o.f64564a = context.getSharedPreferences(context.getPackageName(), 0);
            try {
                NativeUtils.m75937c();
            } catch (Exception e) {
                C17373a.m76069a((Throwable) e);
            }
            try {
                C17346c.m75773g();
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.c$c */
    public class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f64385a;

        public c(Context context) {
            this.f64385a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                NetworkConnectChangedReceiver.m75940a(this.f64385a);
                C17355a c17355a = new C17355a();
                ((Application) this.f64385a).registerActivityLifecycleCallbacks(c17355a);
                c17355a.m75944d();
            } catch (Exception e) {
                C17373a.m76069a((Throwable) e);
            }
            C17346c.m75792z();
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.c$d */
    public class d implements Runnable {

        /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.c$d$a */
        public class a extends TimerTask {
            public a() {
            }

            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                C17346c.m75784r();
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C17350a.m75809f();
                C17350a.m75806d(C17369o.m76043b("NetworkMessage"));
                if (C17346c.f64366d == null) {
                    FyDeviceInfo unused = C17346c.f64366d = new FyDeviceInfo();
                }
                C17346c.f64366d.setCp(C17346c.f64365c);
                C17346c.f64366d.loadFyData(C17346c.f64363a);
                C17351b.m75847b(C17346c.m75779m(), "auto");
                C17346c.m75787u();
                try {
                    if (C17346c.f64380r != null) {
                        C17346c.f64380r.cancel();
                        Timer unused2 = C17346c.f64380r = null;
                        int unused3 = C17346c.f64381s = 0;
                    }
                    Timer unused4 = C17346c.f64380r = new Timer();
                    C17346c.f64380r.schedule(new a(), 20000L, 20000L);
                } catch (Throwable th) {
                    C17373a.m76069a(th);
                }
                NativeUtils.m75933a(new byte[0]);
                NativeUtils.m75936b(new byte[0]);
            } catch (Exception e) {
                C17373a.m76069a((Throwable) e);
            }
        }
    }

    /* JADX INFO: renamed from: com.qm.advlib.trdparty.identifier.a.c$e */
    public class e extends TimerTask {
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            C17346c.m75791y();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static void m75773g() {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
                declaredMethod.setAccessible(true);
                Object objInvoke = declaredMethod.invoke(null, new Object[0]);
                Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
                declaredField.setAccessible(true);
                declaredField.setBoolean(objInvoke, true);
            } catch (Throwable th2) {
                C17373a.m76069a(th2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static String m75774h() {
        return f64370h;
    }

    /* JADX INFO: renamed from: i */
    public static String m75775i() {
        return f64374l;
    }

    /* JADX INFO: renamed from: j */
    public static String m75776j() {
        return f64372j;
    }

    /* JADX INFO: renamed from: k */
    public static Context m75777k() {
        return f64363a;
    }

    /* JADX INFO: renamed from: l */
    public static InnoCustomController m75778l() {
        return f64369g;
    }

    /* JADX INFO: renamed from: m */
    public static FyDeviceInfo m75779m() {
        Hashtable<String, Object> hashtable;
        FyDeviceInfo fyDeviceInfo = f64366d;
        if (fyDeviceInfo != null && (hashtable = f64365c) != null) {
            fyDeviceInfo.setCp(hashtable);
        }
        return f64366d;
    }

    /* JADX INFO: renamed from: n */
    public static int m75780n() {
        return f64375m;
    }

    /* JADX INFO: renamed from: o */
    public static int m75781o() {
        return f64377o;
    }

    /* JADX INFO: renamed from: p */
    public static Option m75782p() {
        return f64367e;
    }

    /* JADX INFO: renamed from: q */
    public static String m75783q() {
        return f64371i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static void m75784r() {
        if (f64364b) {
            try {
                f64381s++;
                if (TextUtils.isEmpty(InnoMain.checkInfo(m75777k())) && f64381s <= 2) {
                    return;
                }
                f64380r.cancel();
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: s */
    public static InnoMain.CallBack m75785s() {
        return f64368f;
    }

    /* JADX INFO: renamed from: t */
    public static Map<String, Object> m75786t() {
        return f64365c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static void m75787u() {
        if (m75782p().getReport() == 1) {
            try {
                Timer timer = f64382t;
                if (timer != null) {
                    timer.cancel();
                    f64382t = null;
                }
                Timer timer2 = new Timer();
                f64382t = timer2;
                timer2.schedule(new e(), m75782p().getInterval() * 1000, m75782p().getInterval() * 1000);
            } catch (Throwable th) {
                C17373a.m76069a(th);
            }
        }
    }

    /* JADX INFO: renamed from: v */
    public static void m75788v() {
        Hashtable<String, Object> hashtable = f64365c;
        if (hashtable == null) {
            return;
        }
        hashtable.remove("action");
    }

    /* JADX INFO: renamed from: w */
    public static void m75789w() {
        Option optionM75782p = m75782p();
        optionM75782p.setReport(1);
        m75756a(optionM75782p);
        Timer timer = f64382t;
        if (timer != null) {
            timer.cancel();
        }
        f64382t = null;
        m75787u();
    }

    /* JADX INFO: renamed from: x */
    public static void m75790x() {
        Option optionM75782p = m75782p();
        optionM75782p.setReport(3);
        m75756a(optionM75782p);
        Timer timer = f64382t;
        if (timer != null) {
            timer.cancel();
        }
        f64382t = null;
    }

    /* JADX INFO: renamed from: y */
    public static void m75791y() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static void m75792z() {
        if (f64364b) {
            C17349f.f64390a.execute(new d());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m75763b(String str) {
        TextUtils.isEmpty(str);
        if (f64364b) {
            C17351b.m75840a(m75779m(), "upJsInfo");
        }
    }

    /* JADX INFO: renamed from: c */
    public static String m75766c(Context context) {
        return C17367m.m76019a(context).m76026f();
    }

    /* JADX INFO: renamed from: d */
    public static String m75767d(Context context) {
        return C17367m.m76019a(context).m76028h();
    }

    /* JADX INFO: renamed from: e */
    public static String m75769e(Context context) {
        return AppInfomation.m75916v();
    }

    /* JADX INFO: renamed from: f */
    public static synchronized String m75771f(Context context) {
        if (!TextUtils.isEmpty(C17351b.f64405n)) {
            return C17351b.f64405n;
        }
        if (!TextUtils.isEmpty(f64378p)) {
            return f64378p;
        }
        HashMap map = new HashMap(10);
        if (f64366d == null) {
            map.put("account", f64370h);
            map.put(InnoMain.INNO_KEY_PRODUCT, f64371i);
            map.put(InnoMain.INNO_KEY_CID, f64372j);
            map.put("oaid", f64373k);
            map.put("ncuid", AppInfomation.m75917v(context));
            map.put("cuid", AppInfomation.m75911s(context));
            map.put("mac", AppInfomation.m75916v());
            C17367m c17367mM76019a = C17367m.m76019a(context);
            map.put("imsi", c17367mM76019a.m76028h());
            map.put("imei", c17367mM76019a.m76026f());
            map.put(oO00OOOo.OooO0OO, AppInfomation.m75871a(context));
            map.put("did", AppInfomation.m75894k(context));
            map.put("cv", "1.0.2");
            map.put(C3770a.f5521w, AppInfomation.m75882e(context));
            map.put("sdcid", AppInfomation.m75923y());
        } else {
            map.put("account", f64370h);
            map.put(InnoMain.INNO_KEY_PRODUCT, f64371i);
            map.put(InnoMain.INNO_KEY_CID, f64372j);
            map.put("oaid", f64373k);
            map.put("ncuid", f64366d.ncuid);
            map.put("cuid", f64366d.cuid);
            map.put("mac", f64366d.mac);
            map.put("imsi", f64366d.imsi);
            map.put("imei", f64366d.imei);
            map.put(oO00OOOo.OooO0OO, f64366d.aid);
            map.put("did", f64366d.did);
            map.put("cv", f64366d.f64426cv);
            map.put(C3770a.f5521w, f64366d.f64422av);
            map.put("sdcid", f64366d.sdcid);
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : map.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                if (sb.length() > 0) {
                    sb.append((char) 30);
                }
                sb.append((String) entry.getKey());
                sb.append(TLogConstant.CONTENT_FIELD_SEPARATOR);
                sb.append((String) entry.getValue());
            }
        }
        byte[] bArrM75935b = NativeUtils.m75935b(sb.toString());
        if (bArrM75935b != null && bArrM75935b.length != 0) {
            f64378p = "agzf" + Base64.encodeToString(bArrM75935b, 11);
            return f64378p;
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public static void m75754a(Context context, String str, String str2, String str3, String str4, Option option, InnoMain.CallBack callBack, InnoCustomController innoCustomController) {
        f64370h = str;
        f64371i = str2;
        f64374l = str4;
        m75753a(context, str3, option, callBack, innoCustomController);
    }

    /* JADX INFO: renamed from: b */
    public static void m75764b(Map<String, Object> map) {
        if (map.containsKey("account")) {
            f64370h = (String) map.get("account");
        }
        if (map.containsKey(InnoMain.INNO_KEY_PRODUCT)) {
            f64371i = (String) map.get(InnoMain.INNO_KEY_PRODUCT);
        }
        if (map.containsKey(InnoMain.INNO_KEY_CID)) {
            f64372j = (String) map.get(InnoMain.INNO_KEY_CID);
        }
        if (map.containsKey("oaid")) {
            f64373k = (String) map.get("oaid");
        }
        if (map.containsKey(InnoMain.INNO_KEY_CONTROLLER)) {
            f64369g = (InnoCustomController) map.get(InnoMain.INNO_KEY_CONTROLLER);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75753a(Context context, String str, Option option, InnoMain.CallBack callBack, InnoCustomController innoCustomController) {
        if (context == null || f64364b) {
            return;
        }
        if (context.getApplicationContext() == null) {
            f64363a = context;
        } else {
            f64363a = context.getApplicationContext();
        }
        f64368f = callBack;
        if (innoCustomController != null) {
            f64369g = innoCustomController;
        }
        C17349f.f64390a.execute(new a(context));
        f64372j = str;
        f64364b = true;
        try {
            f64376n = System.currentTimeMillis();
            C17373a.m76066a((Object) ("TIME start" + f64376n));
            try {
                C17349f.f64390a.execute(new b(context));
            } catch (Exception e2) {
                C17373a.m76069a((Throwable) e2);
            }
            if (option == null) {
                try {
                    option = new Option();
                } catch (Exception e3) {
                    C17373a.m76069a((Throwable) e3);
                }
            }
            f64379q = option.isbReportJSData();
            if (option.getInterval() < 60) {
                option.setInterval(60);
            }
            if (!option.isUpGyro() && !option.isUpTouch() && option.getReport() == 1) {
                option.setReport(3);
            }
            f64367e = option;
            C17349f.f64390a.execute(new c(context));
            f64375m = (int) (System.currentTimeMillis() - f64376n);
        } catch (Exception e4) {
            C17373a.m76069a((Throwable) e4);
        }
    }

    /* JADX INFO: renamed from: b */
    public static List<PackageInfo> m75761b(Context context) {
        return C17357c.m75960a(context).m75970i();
    }

    /* JADX INFO: renamed from: a */
    public static void m75757a(String str) {
        if (m75785s() == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            m75785s().getOpenid(str, 0, "");
            m75755a((InnoMain.CallBack) null);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75756a(Option option) {
        f64367e = option;
    }

    /* JADX INFO: renamed from: a */
    public static void m75758a(String str, Object obj) {
        try {
            if (f64365c == null) {
                f64365c = new Hashtable<>();
            }
            f64365c.put(str, obj);
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75759a(Map<String, Object> map) {
        try {
            if (f64365c == null) {
                f64365c = new Hashtable<>();
            }
            boolean z = false;
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                if (obj != null) {
                    if (str.equals("oaid")) {
                        f64373k = (String) obj;
                    }
                    if (f64365c.get(str) == null || !f64365c.get(str).toString().equals(obj)) {
                        f64365c.put(str, obj);
                        z = true;
                    }
                }
            }
            if (z && f64364b) {
                C17351b.m75840a(m75779m(), "changeCp");
                if (TextUtils.equals(C17369o.m76042b(f64363a, "device_new", "0"), "1")) {
                    C17369o.m76045d(f64363a, "device_new", "0");
                    C17369o.m76045d(f64363a, "task_check_login", "1");
                    C17365k.f64535g = 1;
                    C17365k.m76007b(m75777k());
                }
            }
        } catch (Throwable th) {
            C17373a.m76069a(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75755a(InnoMain.CallBack callBack) {
        f64368f = callBack;
        if (callBack == null) {
            f64377o = (int) (System.currentTimeMillis() - f64376n);
            C17373a.m76066a((Object) ("class load time = " + InnoMain.f64454ct + "\nstart time = " + f64376n + "\ninit time = " + f64375m + "\ncall back time = " + f64377o));
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m75760a(boolean z) {
        C17344a.m75738a(z);
    }

    /* JADX INFO: renamed from: a */
    public static String m75750a(Context context) {
        return AppInfomation.m75871a(context);
    }
}
