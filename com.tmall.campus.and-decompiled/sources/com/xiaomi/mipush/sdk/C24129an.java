package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24198bh;
import com.xiaomi.push.C24203bm;
import com.xiaomi.push.C24240cz;
import com.xiaomi.push.C24278el;
import com.xiaomi.push.C24355hj;
import com.xiaomi.push.C24364hs;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24378if;
import com.xiaomi.push.C24384il;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24352hg;
import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.EnumC24361hp;
import com.xiaomi.push.InterfaceC24389iq;
import com.xiaomi.push.service.AbstractC24467ba;
import com.xiaomi.push.service.C24457ar;
import com.xiaomi.push.service.C24460au;
import com.xiaomi.push.service.C24470bd;
import com.xiaomi.push.service.C24502d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.an */
/* JADX INFO: loaded from: classes8.dex */
public class C24129an {

    /* JADX INFO: renamed from: a */
    public static C24129an f75951a = null;

    /* JADX INFO: renamed from: a */
    public static final ArrayList<a> f75952a = new ArrayList<>();

    /* JADX INFO: renamed from: b */
    public static boolean f75953b = false;

    /* JADX INFO: renamed from: a */
    public Context f75954a;

    /* JADX INFO: renamed from: a */
    public Handler f75956a;

    /* JADX INFO: renamed from: a */
    public Messenger f75957a;

    /* JADX INFO: renamed from: a */
    public boolean f75961a;

    /* JADX INFO: renamed from: a */
    public List<Message> f75960a = new ArrayList();

    /* JADX INFO: renamed from: c */
    public boolean f75962c = false;

    /* JADX INFO: renamed from: a */
    public Intent f75955a = null;

    /* JADX INFO: renamed from: a */
    public Integer f75958a = null;

    /* JADX INFO: renamed from: a */
    public String f75959a = null;

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.an$a */
    public static class a<T extends InterfaceC24389iq<T, ?>> {

        /* JADX INFO: renamed from: a */
        public EnumC24351hf f75963a;

        /* JADX INFO: renamed from: a */
        public T f75964a;

        /* JADX INFO: renamed from: a */
        public boolean f75965a;
    }

    public C24129an(Context context) {
        this.f75961a = false;
        this.f75956a = null;
        this.f75954a = context.getApplicationContext();
        this.f75961a = m83900c();
        f75953b = m83904d();
        this.f75956a = new HandlerC24130ao(this, Looper.getMainLooper());
        if (C24414l.m85851a(context)) {
            C24502d.m86221a(new C24131ap(this));
        }
        Intent intentM83892b = m83892b();
        if (intentM83892b != null) {
            m83894b(intentM83892b);
        }
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C24129an m83860a(Context context) {
        try {
            if (f75951a == null) {
                f75951a = new C24129an(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f75951a;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized int m83866a() {
        return this.f75954a.getSharedPreferences("mipush_extra", 0).getInt("service_boot_mode", -1);
    }

    /* JADX INFO: renamed from: a */
    public final Intent m83867a() {
        return (!m83890a() || "com.xiaomi.xmsf".equals(this.f75954a.getPackageName())) ? m83905e() : m83901d();
    }

    /* JADX INFO: renamed from: a */
    public final Message m83868a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    /* JADX INFO: renamed from: a */
    public final String m83869a() {
        try {
            return this.f75954a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 106 ? "com.xiaomi.push.service.XMPushService" : "com.xiaomi.xmsf.push.service.XMPushService";
        } catch (Exception unused) {
            return "com.xiaomi.xmsf.push.service.XMPushService";
        }
    }

    /* JADX INFO: renamed from: a */
    public void m83870a() {
        m83894b(m83867a());
    }

    /* JADX INFO: renamed from: a */
    public void m83871a(int i) {
        m83872a(i, 0);
    }

    /* JADX INFO: renamed from: a */
    public void m83872a(int i, int i2) {
        Intent intentM83867a = m83867a();
        intentM83867a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM83867a.putExtra(AbstractC24467ba.f77984A, this.f75954a.getPackageName());
        intentM83867a.putExtra(AbstractC24467ba.f77985B, i);
        intentM83867a.putExtra(AbstractC24467ba.f77986C, i2);
        m83899c(intentM83867a);
    }

    /* JADX INFO: renamed from: a */
    public void m83873a(int i, String str) {
        Intent intentM83867a = m83867a();
        intentM83867a.setAction("com.xiaomi.mipush.thirdparty");
        intentM83867a.putExtra("com.xiaomi.mipush.thirdparty_LEVEL", i);
        intentM83867a.putExtra("com.xiaomi.mipush.thirdparty_DESC", str);
        m83894b(intentM83867a);
    }

    /* JADX INFO: renamed from: a */
    public void m83874a(Intent intent) {
        intent.fillIn(m83867a(), 24);
        m83899c(intent);
    }

    /* JADX INFO: renamed from: a */
    public final void m83875a(C24355hj c24355hj) {
        Intent intentM83867a = m83867a();
        byte[] bArrM85766a = C24388ip.m85766a(c24355hj);
        if (bArrM85766a == null) {
            AbstractC24090b.m83710a("send TinyData failed, because tinyDataBytes is null.");
            return;
        }
        intentM83867a.setAction("com.xiaomi.mipush.SEND_TINYDATA");
        intentM83867a.putExtra("mipush_payload", bArrM85766a);
        m83894b(intentM83867a);
    }

    /* JADX INFO: renamed from: a */
    public final void m83876a(C24378if c24378if, boolean z) {
        C24278el.m84713a(this.f75954a.getApplicationContext()).m84719a(this.f75954a.getPackageName(), "E100003", c24378if.m85550a(), 6001, null);
        this.f75955a = null;
        C24138b.m83918a(this.f75954a).f75983a = c24378if.m85550a();
        Intent intentM83867a = m83867a();
        byte[] bArrM85766a = C24388ip.m85766a(C24123ah.m83833a(this.f75954a, c24378if, EnumC24351hf.Registration));
        if (bArrM85766a == null) {
            AbstractC24090b.m83710a("register fail, because msgBytes is null.");
            return;
        }
        intentM83867a.setAction("com.xiaomi.mipush.REGISTER_APP");
        intentM83867a.putExtra("mipush_app_id", C24138b.m83918a(this.f75954a).m83920a());
        intentM83867a.putExtra("mipush_payload", bArrM85766a);
        intentM83867a.putExtra("mipush_session", this.f75959a);
        intentM83867a.putExtra("mipush_env_chanage", z);
        intentM83867a.putExtra("mipush_env_type", C24138b.m83918a(this.f75954a).m83919a());
        if (C24198bh.m84153b(this.f75954a) && m83895b()) {
            m83899c(intentM83867a);
        } else {
            this.f75955a = intentM83867a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m83877a(C24384il c24384il) {
        byte[] bArrM85766a = C24388ip.m85766a(C24123ah.m83833a(this.f75954a, c24384il, EnumC24351hf.UnRegistration));
        if (bArrM85766a == null) {
            AbstractC24090b.m83710a("unregister fail, because msgBytes is null.");
            return;
        }
        Intent intentM83867a = m83867a();
        intentM83867a.setAction("com.xiaomi.mipush.UNREGISTER_APP");
        intentM83867a.putExtra("mipush_app_id", C24138b.m83918a(this.f75954a).m83920a());
        intentM83867a.putExtra("mipush_payload", bArrM85766a);
        m83899c(intentM83867a);
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC24389iq<T, ?>> void m83878a(T t, EnumC24351hf enumC24351hf, C24364hs c24364hs) {
        m83880a(t, enumC24351hf, !enumC24351hf.equals(EnumC24351hf.Registration), c24364hs);
    }

    /* JADX INFO: renamed from: a */
    public <T extends InterfaceC24389iq<T, ?>> void m83879a(T t, EnumC24351hf enumC24351hf, boolean z) {
        a aVar = new a();
        aVar.f75964a = t;
        aVar.f75963a = enumC24351hf;
        aVar.f75965a = z;
        ArrayList<a> arrayList = f75952a;
        synchronized (arrayList) {
            try {
                arrayList.add(aVar);
                if (arrayList.size() > 10) {
                    arrayList.remove(0);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC24389iq<T, ?>> void m83880a(T t, EnumC24351hf enumC24351hf, boolean z, C24364hs c24364hs) {
        m83882a(t, enumC24351hf, z, true, c24364hs, true);
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC24389iq<T, ?>> void m83881a(T t, EnumC24351hf enumC24351hf, boolean z, C24364hs c24364hs, boolean z2) {
        m83882a(t, enumC24351hf, z, true, c24364hs, z2);
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC24389iq<T, ?>> void m83882a(T t, EnumC24351hf enumC24351hf, boolean z, boolean z2, C24364hs c24364hs, boolean z3) {
        m83883a(t, enumC24351hf, z, z2, c24364hs, z3, this.f75954a.getPackageName(), C24138b.m83918a(this.f75954a).m83920a());
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC24389iq<T, ?>> void m83883a(T t, EnumC24351hf enumC24351hf, boolean z, boolean z2, C24364hs c24364hs, boolean z3, String str, String str2) {
        m83884a(t, enumC24351hf, z, z2, c24364hs, z3, str, str2, true);
    }

    /* JADX INFO: renamed from: a */
    public final <T extends InterfaceC24389iq<T, ?>> void m83884a(T t, EnumC24351hf enumC24351hf, boolean z, boolean z2, C24364hs c24364hs, boolean z3, String str, String str2, boolean z4) {
        if (!C24138b.m83918a(this.f75954a).m83935c()) {
            if (z2) {
                m83879a(t, enumC24351hf, z);
                return;
            } else {
                AbstractC24090b.m83710a("drop the message before initialization.");
                return;
            }
        }
        Context context = this.f75954a;
        C24374ib c24374ibM83834a = z4 ? C24123ah.m83834a(context, t, enumC24351hf, z, str, str2) : C24123ah.m83838b(context, t, enumC24351hf, z, str, str2);
        if (c24364hs != null) {
            c24374ibM83834a.m85474a(c24364hs);
        }
        byte[] bArrM85766a = C24388ip.m85766a(c24374ibM83834a);
        if (bArrM85766a == null) {
            AbstractC24090b.m83710a("send message fail, because msgBytes is null.");
            return;
        }
        C24240cz.m84394a(this.f75954a.getPackageName(), this.f75954a, t, enumC24351hf, bArrM85766a.length);
        Intent intentM83867a = m83867a();
        intentM83867a.setAction("com.xiaomi.mipush.SEND_MESSAGE");
        intentM83867a.putExtra("mipush_payload", bArrM85766a);
        intentM83867a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", z3);
        m83899c(intentM83867a);
    }

    /* JADX INFO: renamed from: a */
    public final void m83885a(String str, EnumC24135at enumC24135at, EnumC24141e enumC24141e) {
        C24121ae.m83825a(this.f75954a).m83828a(enumC24135at, "syncing");
        m83886a(str, enumC24135at, false, C24145i.m83969a(this.f75954a, enumC24141e));
    }

    /* JADX INFO: renamed from: a */
    public final void m83886a(String str, EnumC24135at enumC24135at, boolean z, HashMap<String, String> map) {
        C24377ie c24377ie;
        String str2;
        if (C24138b.m83918a(this.f75954a).m83932b() && C24198bh.m84153b(this.f75954a)) {
            C24377ie c24377ie2 = new C24377ie();
            c24377ie2.m85512a(true);
            Intent intentM83867a = m83867a();
            if (TextUtils.isEmpty(str)) {
                str = C24460au.m86117a();
                c24377ie2.m85509a(str);
                c24377ie = z ? new C24377ie(str, true) : null;
                synchronized (C24121ae.class) {
                    C24121ae.m83825a(this.f75954a).m83829a(str);
                }
            } else {
                c24377ie2.m85509a(str);
                c24377ie = z ? new C24377ie(str, true) : null;
            }
            switch (C24134as.f75970a[enumC24135at.ordinal()]) {
                case 1:
                    EnumC24361hp enumC24361hp = EnumC24361hp.DisablePushMessage;
                    c24377ie2.m85526c(enumC24361hp.f77187a);
                    c24377ie.m85526c(enumC24361hp.f77187a);
                    if (map != null) {
                        c24377ie2.m85511a(map);
                        c24377ie.m85511a(map);
                    }
                    str2 = "com.xiaomi.mipush.DISABLE_PUSH_MESSAGE";
                    intentM83867a.setAction(str2);
                    break;
                case 2:
                    EnumC24361hp enumC24361hp2 = EnumC24361hp.EnablePushMessage;
                    c24377ie2.m85526c(enumC24361hp2.f77187a);
                    c24377ie.m85526c(enumC24361hp2.f77187a);
                    if (map != null) {
                        c24377ie2.m85511a(map);
                        c24377ie.m85511a(map);
                    }
                    str2 = "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE";
                    intentM83867a.setAction(str2);
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    c24377ie2.m85526c(EnumC24361hp.ThirdPartyRegUpdate.f77187a);
                    if (map != null) {
                        c24377ie2.m85511a(map);
                    }
                    break;
            }
            AbstractC24090b.m83719e("type:" + enumC24135at + ", " + str);
            c24377ie2.m85522b(C24138b.m83918a(this.f75954a).m83920a());
            c24377ie2.m85530d(this.f75954a.getPackageName());
            EnumC24351hf enumC24351hf = EnumC24351hf.Notification;
            m83880a(c24377ie2, enumC24351hf, false, (C24364hs) null);
            if (z) {
                c24377ie.m85522b(C24138b.m83918a(this.f75954a).m83920a());
                c24377ie.m85530d(this.f75954a.getPackageName());
                Context context = this.f75954a;
                byte[] bArrM85766a = C24388ip.m85766a(C24123ah.m83834a(context, c24377ie, enumC24351hf, false, context.getPackageName(), C24138b.m83918a(this.f75954a).m83920a()));
                if (bArrM85766a != null) {
                    C24240cz.m84394a(this.f75954a.getPackageName(), this.f75954a, c24377ie, enumC24351hf, bArrM85766a.length);
                    intentM83867a.putExtra("mipush_payload", bArrM85766a);
                    intentM83867a.putExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                    intentM83867a.putExtra("mipush_app_id", C24138b.m83918a(this.f75954a).m83920a());
                    intentM83867a.putExtra("mipush_app_token", C24138b.m83918a(this.f75954a).m83929b());
                    m83899c(intentM83867a);
                }
            }
            Message messageObtain = Message.obtain();
            messageObtain.what = 19;
            int iOrdinal = enumC24135at.ordinal();
            messageObtain.obj = str;
            messageObtain.arg1 = iOrdinal;
            this.f75956a.sendMessageDelayed(messageObtain, 5000L);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m83887a(String str, String str2) {
        Intent intentM83867a = m83867a();
        intentM83867a.setAction("com.xiaomi.mipush.CLEAR_NOTIFICATION");
        intentM83867a.putExtra(AbstractC24467ba.f77984A, this.f75954a.getPackageName());
        intentM83867a.putExtra(AbstractC24467ba.f77990G, str);
        intentM83867a.putExtra(AbstractC24467ba.f77991H, str2);
        m83899c(intentM83867a);
    }

    /* JADX INFO: renamed from: a */
    public final void m83888a(boolean z) {
        m83889a(z, (String) null);
    }

    /* JADX INFO: renamed from: a */
    public final void m83889a(boolean z, String str) {
        EnumC24135at enumC24135at;
        C24121ae c24121aeM83825a;
        EnumC24135at enumC24135at2;
        if (z) {
            C24121ae c24121aeM83825a2 = C24121ae.m83825a(this.f75954a);
            enumC24135at = EnumC24135at.DISABLE_PUSH;
            c24121aeM83825a2.m83828a(enumC24135at, "syncing");
            c24121aeM83825a = C24121ae.m83825a(this.f75954a);
            enumC24135at2 = EnumC24135at.ENABLE_PUSH;
        } else {
            C24121ae c24121aeM83825a3 = C24121ae.m83825a(this.f75954a);
            enumC24135at = EnumC24135at.ENABLE_PUSH;
            c24121aeM83825a3.m83828a(enumC24135at, "syncing");
            c24121aeM83825a = C24121ae.m83825a(this.f75954a);
            enumC24135at2 = EnumC24135at.DISABLE_PUSH;
        }
        c24121aeM83825a.m83828a(enumC24135at2, "");
        m83886a(str, enumC24135at, true, (HashMap<String, String>) null);
    }

    /* JADX INFO: renamed from: a */
    public boolean m83890a() {
        return this.f75961a && 1 == C24138b.m83918a(this.f75954a).m83919a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m83891a(int i) {
        if (!C24138b.m83918a(this.f75954a).m83932b()) {
            return false;
        }
        m83898c(i);
        C24377ie c24377ie = new C24377ie();
        c24377ie.m85509a(C24460au.m86117a());
        c24377ie.m85522b(C24138b.m83918a(this.f75954a).m83920a());
        c24377ie.m85530d(this.f75954a.getPackageName());
        c24377ie.m85526c(EnumC24361hp.ClientABTest.f77187a);
        HashMap map = new HashMap();
        c24377ie.f77460a = map;
        map.put("boot_mode", i + "");
        m83860a(this.f75954a).m83880a(c24377ie, EnumC24351hf.Notification, false, (C24364hs) null);
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final Intent m83892b() {
        if (!"com.xiaomi.xmsf".equals(this.f75954a.getPackageName())) {
            return m83896c();
        }
        AbstractC24090b.m83717c("pushChannel xmsf create own channel");
        return m83905e();
    }

    /* JADX INFO: renamed from: b */
    public final void m83893b() {
        Intent intentM83867a = m83867a();
        intentM83867a.setAction("com.xiaomi.mipush.DISABLE_PUSH");
        m83899c(intentM83867a);
    }

    /* JADX INFO: renamed from: b */
    public final void m83894b(Intent intent) {
        try {
            if (C24414l.m85850a()) {
                this.f75954a.startService(intent);
            } else {
                m83903d(intent);
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
    }

    /* JADX INFO: renamed from: b */
    public boolean m83895b() {
        if (!m83890a() || !m83907e()) {
            return true;
        }
        if (this.f75958a == null) {
            Integer numValueOf = Integer.valueOf(C24470bd.m86159a(this.f75954a).m86160a());
            this.f75958a = numValueOf;
            if (numValueOf.intValue() == 0) {
                this.f75954a.getContentResolver().registerContentObserver(C24470bd.m86159a(this.f75954a).m86161a(), false, new C24132aq(this, new Handler(Looper.getMainLooper())));
            }
        }
        return this.f75958a.intValue() != 0;
    }

    /* JADX INFO: renamed from: c */
    public final Intent m83896c() {
        if (m83890a()) {
            AbstractC24090b.m83717c("pushChannel app start miui china channel");
            return m83901d();
        }
        AbstractC24090b.m83717c("pushChannel app start  own channel");
        return m83905e();
    }

    /* JADX INFO: renamed from: c */
    public void m83897c() {
        Intent intent = this.f75955a;
        if (intent != null) {
            m83899c(intent);
            this.f75955a = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public final synchronized void m83898c(int i) {
        this.f75954a.getSharedPreferences("mipush_extra", 0).edit().putInt("service_boot_mode", i).commit();
    }

    /* JADX INFO: renamed from: c */
    public final void m83899c(Intent intent) {
        C24457ar c24457arM86099a = C24457ar.m86099a(this.f75954a);
        int iM85185a = EnumC24356hk.ServiceBootMode.m85185a();
        EnumC24352hg enumC24352hg = EnumC24352hg.START;
        int iM86100a = c24457arM86099a.m86100a(iM85185a, enumC24352hg.m85140a());
        int iM83866a = m83866a();
        EnumC24352hg enumC24352hg2 = EnumC24352hg.BIND;
        boolean z = iM86100a == enumC24352hg2.m85140a() && f75953b;
        int iM85140a = z ? enumC24352hg2.m85140a() : enumC24352hg.m85140a();
        if (iM85140a != iM83866a) {
            m83891a(iM85140a);
        }
        if (z) {
            m83903d(intent);
        } else {
            m83894b(intent);
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m83900c() {
        try {
            PackageInfo packageInfo = this.f75954a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 105;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final Intent m83901d() {
        Intent intent = new Intent();
        String packageName = this.f75954a.getPackageName();
        intent.setPackage("com.xiaomi.xmsf");
        intent.setClassName("com.xiaomi.xmsf", m83869a());
        intent.putExtra("mipush_app_package", packageName);
        m83908f();
        return intent;
    }

    /* JADX INFO: renamed from: d */
    public void m83902d() {
        ArrayList<a> arrayList = f75952a;
        synchronized (arrayList) {
            boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
            for (a aVar : arrayList) {
                m83882a(aVar.f75964a, aVar.f75963a, aVar.f75965a, false, null, true);
                if (!z) {
                    try {
                        Thread.sleep(100L);
                    } catch (InterruptedException unused) {
                    }
                }
            }
            f75952a.clear();
        }
    }

    /* JADX INFO: renamed from: d */
    public final synchronized void m83903d(Intent intent) {
        try {
            if (this.f75962c) {
                Message messageM83868a = m83868a(intent);
                if (this.f75960a.size() >= 50) {
                    this.f75960a.remove(0);
                }
                this.f75960a.add(messageM83868a);
                return;
            }
            if (this.f75957a == null) {
                this.f75954a.bindService(intent, new ServiceConnectionC24133ar(this), 1);
                this.f75962c = true;
                this.f75960a.clear();
                this.f75960a.add(m83868a(intent));
            } else {
                try {
                    this.f75957a.send(m83868a(intent));
                } catch (RemoteException unused) {
                    this.f75957a = null;
                    this.f75962c = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m83904d() {
        if (m83890a()) {
            try {
                return this.f75954a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4).versionCode >= 108;
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: e */
    public final Intent m83905e() {
        Intent intent = new Intent();
        String packageName = this.f75954a.getPackageName();
        m83909g();
        intent.setComponent(new ComponentName(this.f75954a, "com.xiaomi.push.service.XMPushService"));
        intent.putExtra("mipush_app_package", packageName);
        return intent;
    }

    /* JADX INFO: renamed from: e */
    public void m83906e() {
        Intent intentM83867a = m83867a();
        intentM83867a.setAction("com.xiaomi.mipush.SET_NOTIFICATION_TYPE");
        intentM83867a.putExtra(AbstractC24467ba.f77984A, this.f75954a.getPackageName());
        intentM83867a.putExtra(AbstractC24467ba.f77989F, C24203bm.m84192b(this.f75954a.getPackageName()));
        m83899c(intentM83867a);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m83907e() {
        String packageName = this.f75954a.getPackageName();
        return packageName.contains("miui") || packageName.contains("xiaomi") || (this.f75954a.getApplicationInfo().flags & 1) != 0;
    }

    /* JADX INFO: renamed from: f */
    public final void m83908f() {
        try {
            PackageManager packageManager = this.f75954a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f75954a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 2) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 2, 1);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: g */
    public final void m83909g() {
        try {
            PackageManager packageManager = this.f75954a.getPackageManager();
            ComponentName componentName = new ComponentName(this.f75954a, "com.xiaomi.push.service.XMPushService");
            if (packageManager.getComponentEnabledSetting(componentName) == 1) {
                return;
            }
            packageManager.setComponentEnabledSetting(componentName, 1, 1);
        } catch (Throwable unused) {
        }
    }
}
