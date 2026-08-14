package com.xiaomi.push.service;

import android.app.Service;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.database.ContentObserver;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Messenger;
import android.os.Parcelable;
import android.os.Process;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.channel.commonutils.logger.C24089a;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.push.AbstractC24303fl;
import com.xiaomi.push.AbstractC24321gc;
import com.xiaomi.push.C24166ac;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24179ap;
import com.xiaomi.push.C24198bh;
import com.xiaomi.push.C24203bm;
import com.xiaomi.push.C24208br;
import com.xiaomi.push.C24234ct;
import com.xiaomi.push.C24244dc;
import com.xiaomi.push.C24267ea;
import com.xiaomi.push.C24277ek;
import com.xiaomi.push.C24278el;
import com.xiaomi.push.C24283er;
import com.xiaomi.push.C24292fa;
import com.xiaomi.push.C24299fh;
import com.xiaomi.push.C24304fm;
import com.xiaomi.push.C24309fr;
import com.xiaomi.push.C24314fw;
import com.xiaomi.push.C24319ga;
import com.xiaomi.push.C24320gb;
import com.xiaomi.push.C24323ge;
import com.xiaomi.push.C24335gq;
import com.xiaomi.push.C24342gx;
import com.xiaomi.push.C24344gz;
import com.xiaomi.push.C24346ha;
import com.xiaomi.push.C24349hd;
import com.xiaomi.push.C24355hj;
import com.xiaomi.push.C24372i;
import com.xiaomi.push.C24374ib;
import com.xiaomi.push.C24377ie;
import com.xiaomi.push.C24378if;
import com.xiaomi.push.C24388ip;
import com.xiaomi.push.C24394iv;
import com.xiaomi.push.C24414l;
import com.xiaomi.push.C24526t;
import com.xiaomi.push.EnumC24351hf;
import com.xiaomi.push.EnumC24356hk;
import com.xiaomi.push.EnumC24417o;
import com.xiaomi.push.InterfaceC24306fo;
import com.xiaomi.push.InterfaceC24308fq;
import com.xiaomi.push.service.C24462aw;
import com.xiaomi.push.service.C24506h;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class XMPushService extends Service implements InterfaceC24306fo {

    /* JADX INFO: renamed from: a */
    public ContentObserver f77824a;

    /* JADX INFO: renamed from: a */
    public C24299fh f77826a;

    /* JADX INFO: renamed from: a */
    public AbstractC24303fl f77827a;

    /* JADX INFO: renamed from: a */
    public C24304fm f77828a;

    /* JADX INFO: renamed from: a */
    public C24428e f77830a;

    /* JADX INFO: renamed from: a */
    public C24439p f77831a;

    /* JADX INFO: renamed from: a */
    public C24473bg f77833a;

    /* JADX INFO: renamed from: a */
    public C24503e f77834a;

    /* JADX INFO: renamed from: a */
    public String f77837a;

    /* JADX INFO: renamed from: b */
    public ContentObserver f77841b;

    /* JADX INFO: renamed from: a */
    public int f77822a = 0;

    /* JADX INFO: renamed from: b */
    public int f77840b = 0;

    /* JADX INFO: renamed from: a */
    public long f77823a = 0;

    /* JADX INFO: renamed from: a */
    public Class f77836a = XMJobService.class;

    /* JADX INFO: renamed from: a */
    public C24461av f77832a = null;

    /* JADX INFO: renamed from: a */
    public C24506h f77835a = null;

    /* JADX INFO: renamed from: a */
    public Messenger f77825a = null;

    /* JADX INFO: renamed from: a */
    public Collection<InterfaceC24450aj> f77839a = Collections.synchronizedCollection(new ArrayList());

    /* JADX INFO: renamed from: a */
    public ArrayList<InterfaceC24435l> f77838a = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public InterfaceC24308fq f77829a = new C24489bw(this);

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$a */
    public class C24424a extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public C24462aw.b f77843a;

        public C24424a(C24462aw.b bVar) {
            super(9);
            this.f77843a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "bind the client. " + this.f77843a.f77963g;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            String str;
            try {
                if (!XMPushService.this.m85935c()) {
                    AbstractC24090b.m83718d("trying bind while the connection is not created, quit!");
                    return;
                }
                C24462aw c24462awM86124a = C24462aw.m86124a();
                C24462aw.b bVar = this.f77843a;
                C24462aw.b bVarM86126a = c24462awM86124a.m86126a(bVar.f77963g, bVar.f77957b);
                if (bVarM86126a == null) {
                    str = "ignore bind because the channel " + this.f77843a.f77963g + " is removed ";
                } else if (bVarM86126a.f77951a == C24462aw.c.unbind) {
                    bVarM86126a.m86151a(C24462aw.c.binding, 0, 0, (String) null, (String) null);
                    XMPushService.this.f77827a.mo84871a(bVarM86126a);
                    C24344gz.m85105a(XMPushService.this, bVarM86126a);
                    return;
                } else {
                    str = "trying duplicate bind, ingore! " + bVarM86126a.f77951a;
                }
                AbstractC24090b.m83710a(str);
            } catch (Exception e) {
                AbstractC24090b.m83718d("Meet error when trying to bind. " + e);
                XMPushService.this.m85904a(10, e);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$b */
    public static class C24425b extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public final C24462aw.b f77844a;

        public C24425b(C24462aw.b bVar) {
            super(12);
            this.f77844a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "bind time out. chid=" + this.f77844a.f77963g;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            this.f77844a.m86151a(C24462aw.c.unbind, 1, 21, (String) null, (String) null);
        }

        public boolean equals(Object obj) {
            if (obj instanceof C24425b) {
                return TextUtils.equals(((C24425b) obj).f77844a.f77963g, this.f77844a.f77963g);
            }
            return false;
        }

        public int hashCode() {
            return this.f77844a.f77963g.hashCode();
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$c */
    public class C24426c extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public C24292fa f77845a;

        public C24426c(C24292fa c24292fa) {
            super(8);
            this.f77845a = c24292fa;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            XMPushService.this.f77832a.m86118a(this.f77845a);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$d */
    public class C24427d extends AbstractC24432i {
        public C24427d() {
            super(1);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "do reconnect..";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            if (XMPushService.this.m85920a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.m85922a(xMPushService.getApplicationContext())) {
                    XMPushService.this.m85941f();
                    return;
                }
            }
            AbstractC24090b.m83710a("should not connect. quit the job.");
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$e */
    public class C24428e extends BroadcastReceiver {
        public C24428e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$f */
    public class C24429f extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public Exception f77850a;

        /* JADX INFO: renamed from: b */
        public int f77851b;

        public C24429f(int i, Exception exc) {
            super(2);
            this.f77851b = i;
            this.f77850a = exc;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "disconnect the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            XMPushService.this.m85904a(this.f77851b, this.f77850a);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$g */
    public class C24430g extends AbstractC24432i {
        public C24430g() {
            super(65535);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "Init Job";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            XMPushService.this.m85895c();
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$h */
    public class C24431h extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public Intent f77853a;

        public C24431h(Intent intent) {
            super(15);
            this.f77853a = intent;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "Handle intent action = " + this.f77853a.getAction();
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            XMPushService.this.m85932c(this.f77853a);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$i */
    public static abstract class AbstractC24432i extends C24506h.b {
        public AbstractC24432i(int i) {
            super(i);
        }

        /* JADX INFO: renamed from: a */
        public abstract String mo84945a();

        /* JADX INFO: renamed from: a */
        public abstract void mo84946a();

        @Override // java.lang.Runnable
        public void run() {
            int i = this.f78096a;
            if (i != 4 && i != 8) {
                AbstractC24090b.m83711a(C24089a.f75863a, mo84945a());
            }
            mo84946a();
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$j */
    public class C24433j extends AbstractC24432i {
        public C24433j() {
            super(5);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "ask the job queue to quit";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            XMPushService.this.f77835a.m86243a();
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$k */
    public class C24434k extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public AbstractC24321gc f77856a;

        public C24434k(AbstractC24321gc abstractC24321gc) {
            super(8);
            this.f77856a = abstractC24321gc;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "receive a message.";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            XMPushService.this.f77832a.m86120a(this.f77856a);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$l */
    public interface InterfaceC24435l {
        /* JADX INFO: renamed from: a */
        void mo85116a();
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$m */
    public class C24436m extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public boolean f77859a;

        public C24436m(boolean z) {
            super(4);
            this.f77859a = z;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "send ping..";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            if (XMPushService.this.m85935c()) {
                try {
                    if (!this.f77859a) {
                        C24344gz.m85100a();
                    }
                    XMPushService.this.f77827a.mo84909b(this.f77859a);
                } catch (C24314fw e) {
                    AbstractC24090b.m83713a(e);
                    XMPushService.this.m85904a(10, e);
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$n */
    public class C24437n extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public C24462aw.b f77861a;

        public C24437n(C24462aw.b bVar) {
            super(4);
            this.f77861a = bVar;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "rebind the client. " + this.f77861a.f77963g;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            try {
                this.f77861a.m86151a(C24462aw.c.unbind, 1, 16, (String) null, (String) null);
                AbstractC24303fl abstractC24303fl = XMPushService.this.f77827a;
                C24462aw.b bVar = this.f77861a;
                abstractC24303fl.mo84872a(bVar.f77963g, bVar.f77957b);
                XMPushService xMPushService = XMPushService.this;
                xMPushService.m85910a(xMPushService.new C24424a(this.f77861a), 300L);
            } catch (C24314fw e) {
                AbstractC24090b.m83713a(e);
                XMPushService.this.m85904a(10, e);
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$o */
    public class C24438o extends AbstractC24432i {
        public C24438o() {
            super(3);
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "reset the connection.";
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            XMPushService.this.m85904a(11, (Exception) null);
            if (XMPushService.this.m85920a()) {
                XMPushService xMPushService = XMPushService.this;
                if (xMPushService.m85922a(xMPushService.getApplicationContext())) {
                    XMPushService.this.m85941f();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$p */
    public class C24439p extends BroadcastReceiver {
        public C24439p() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            XMPushService.this.onStart(intent, 1);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.XMPushService$q */
    public class C24440q extends AbstractC24432i {

        /* JADX INFO: renamed from: a */
        public C24462aw.b f77865a;

        /* JADX INFO: renamed from: a */
        public String f77866a;

        /* JADX INFO: renamed from: b */
        public int f77867b;

        /* JADX INFO: renamed from: b */
        public String f77868b;

        public C24440q(C24462aw.b bVar, int i, String str, String str2) {
            super(9);
            this.f77865a = bVar;
            this.f77867b = i;
            this.f77866a = str;
            this.f77868b = str2;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public String mo84945a() {
            return "unbind the channel. " + this.f77865a.f77963g;
        }

        @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
        /* JADX INFO: renamed from: a */
        public void mo84946a() {
            if (this.f77865a.f77951a != C24462aw.c.unbind && XMPushService.this.f77827a != null) {
                try {
                    AbstractC24303fl abstractC24303fl = XMPushService.this.f77827a;
                    C24462aw.b bVar = this.f77865a;
                    abstractC24303fl.mo84872a(bVar.f77963g, bVar.f77957b);
                } catch (C24314fw e) {
                    AbstractC24090b.m83713a(e);
                    XMPushService.this.m85904a(10, e);
                }
            }
            this.f77865a.m86151a(C24462aw.c.unbind, this.f77867b, 0, this.f77868b, this.f77866a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m85890a(String str) {
        String str2;
        if (EnumC24417o.China.name().equals(str)) {
            C24234ct.m84350a("cn.app.chat.xiaomi.net", "cn.app.chat.xiaomi.net");
            C24234ct.m84350a("cn.app.chat.xiaomi.net", "111.13.141.211:443");
            C24234ct.m84350a("cn.app.chat.xiaomi.net", "39.156.81.172:443");
            C24234ct.m84350a("cn.app.chat.xiaomi.net", "111.202.1.250:443");
            C24234ct.m84350a("cn.app.chat.xiaomi.net", "123.125.102.213:443");
            C24234ct.m84350a("resolver.msg.xiaomi.net", "111.13.142.153:443");
            C24234ct.m84350a("resolver.msg.xiaomi.net", "111.202.1.252:443");
            return;
        }
        if (EnumC24417o.Global.name().equals(str)) {
            str2 = "app.chat.global.xiaomi.net";
        } else {
            if (!EnumC24417o.Europe.name().equals(str)) {
                if (EnumC24417o.Russia.name().equals(str)) {
                    C24234ct.m84350a("ru.app.chat.global.xiaomi.net", "ru.app.chat.global.xiaomi.net");
                } else if (!EnumC24417o.India.name().equals(str)) {
                    return;
                } else {
                    C24234ct.m84350a("ru.app.chat.global.xiaomi.net", "idmb.app.chat.global.xiaomi.net");
                }
                C24234ct.m84350a("resolver.msg.global.xiaomi.net", "161.117.97.14:443");
                C24234ct.m84350a("resolver.msg.global.xiaomi.net", "161.117.180.178:443");
            }
            str2 = "fr.app.chat.global.xiaomi.net";
        }
        C24234ct.m84350a(str2, str2);
        C24234ct.m84350a("resolver.msg.global.xiaomi.net", "161.117.97.14:443");
        C24234ct.m84350a("resolver.msg.global.xiaomi.net", "161.117.180.178:443");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m85895c() {
        String str;
        C24441a c24441aM85951a = C24441a.m85951a(getApplicationContext());
        String strM85952a = c24441aM85951a.m85952a();
        AbstractC24090b.m83710a("region of cache is " + strM85952a);
        if (TextUtils.isEmpty(strM85952a)) {
            strM85952a = m85926b();
        } else {
            m85912a(c24441aM85951a);
        }
        if (TextUtils.isEmpty(strM85952a)) {
            this.f77837a = EnumC24417o.China.name();
        } else {
            this.f77837a = strM85952a;
            c24441aM85951a.m85955a(strM85952a);
            if (EnumC24417o.Global.name().equals(this.f77837a)) {
                str = "app.chat.global.xiaomi.net";
            } else if (EnumC24417o.Europe.name().equals(this.f77837a)) {
                str = "fr.app.chat.global.xiaomi.net";
            } else if (EnumC24417o.Russia.name().equals(this.f77837a)) {
                str = "ru.app.chat.global.xiaomi.net";
            } else if (EnumC24417o.India.name().equals(this.f77837a)) {
                str = "idmb.app.chat.global.xiaomi.net";
            }
            C24304fm.m84917a(str);
        }
        if (EnumC24417o.China.name().equals(this.f77837a)) {
            C24304fm.m84917a("cn.app.chat.xiaomi.net");
        }
        m85890a(this.f77837a);
        if (m85946h()) {
            C24499cf c24499cf = new C24499cf(this, 11);
            m85909a(c24499cf);
            C24511m.m86290a(new C24500cg(this, c24499cf));
        }
        try {
            if (C24526t.m86356a()) {
                this.f77834a.m86227a(this);
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
    }

    /* JADX INFO: renamed from: a */
    public AbstractC24303fl m85897a() {
        return this.f77827a;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC24321gc m85898a(AbstractC24321gc abstractC24321gc, String str, String str2) {
        StringBuilder sb;
        String str3;
        C24462aw c24462awM86124a = C24462aw.m86124a();
        List<String> listM86130a = c24462awM86124a.m86130a(str);
        if (listM86130a.isEmpty()) {
            sb = new StringBuilder();
            str3 = "open channel should be called first before sending a packet, pkg=";
        } else {
            abstractC24321gc.m85023o(str);
            str = abstractC24321gc.m85014k();
            if (TextUtils.isEmpty(str)) {
                str = listM86130a.get(0);
                abstractC24321gc.m85017l(str);
            }
            C24462aw.b bVarM86126a = c24462awM86124a.m86126a(str, abstractC24321gc.m85018m());
            if (!m85935c()) {
                sb = new StringBuilder();
                str3 = "drop a packet as the channel is not connected, chid=";
            } else {
                if (bVarM86126a != null && bVarM86126a.f77951a == C24462aw.c.binded) {
                    if (TextUtils.equals(str2, bVarM86126a.f77965i)) {
                        return abstractC24321gc;
                    }
                    sb = new StringBuilder();
                    sb.append("invalid session. ");
                    sb.append(str2);
                    AbstractC24090b.m83710a(sb.toString());
                    return null;
                }
                sb = new StringBuilder();
                str3 = "drop a packet as the channel is not opened, chid=";
            }
        }
        sb.append(str3);
        sb.append(str);
        AbstractC24090b.m83710a(sb.toString());
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C24462aw.b m85899a(String str, Intent intent) {
        C24462aw.b bVarM86126a = C24462aw.m86124a().m86126a(str, intent.getStringExtra(AbstractC24467ba.f78009p));
        if (bVarM86126a == null) {
            bVarM86126a = new C24462aw.b(this);
        }
        bVarM86126a.f77963g = intent.getStringExtra(AbstractC24467ba.f78012s);
        bVarM86126a.f77957b = intent.getStringExtra(AbstractC24467ba.f78009p);
        bVarM86126a.f77959c = intent.getStringExtra(AbstractC24467ba.f78013u);
        bVarM86126a.f77953a = intent.getStringExtra(AbstractC24467ba.f77984A);
        bVarM86126a.f77961e = intent.getStringExtra(AbstractC24467ba.f78017y);
        bVarM86126a.f77962f = intent.getStringExtra(AbstractC24467ba.f78018z);
        bVarM86126a.f77955a = intent.getBooleanExtra(AbstractC24467ba.f78016x, false);
        bVarM86126a.f77964h = intent.getStringExtra(AbstractC24467ba.f78015w);
        bVarM86126a.f77965i = intent.getStringExtra(AbstractC24467ba.f77988E);
        bVarM86126a.f77960d = intent.getStringExtra(AbstractC24467ba.f78014v);
        bVarM86126a.f77952a = this.f77834a;
        bVarM86126a.m86149a((Messenger) intent.getParcelableExtra(AbstractC24467ba.f77992I));
        bVarM86126a.f77945a = getApplicationContext();
        C24462aw.m86124a().m86135a(bVarM86126a);
        return bVarM86126a;
    }

    /* JADX INFO: renamed from: a */
    public C24503e m85900a() {
        return new C24503e();
    }

    /* JADX INFO: renamed from: a */
    public final String m85901a() {
        String strM85848a = C24414l.m85848a("ro.miui.region");
        return TextUtils.isEmpty(strM85848a) ? C24414l.m85848a("ro.product.locale.region") : strM85848a;
    }

    /* JADX INFO: renamed from: a */
    public void m85902a() {
        if (System.currentTimeMillis() - this.f77823a >= C24309fr.m84928a() && C24198bh.m84155d(this)) {
            m85930b(true);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85903a(int i) {
        this.f77835a.m86244a(i);
    }

    /* JADX INFO: renamed from: a */
    public void m85904a(int i, Exception exc) {
        StringBuilder sb = new StringBuilder();
        sb.append("disconnect ");
        sb.append(hashCode());
        sb.append(", ");
        AbstractC24303fl abstractC24303fl = this.f77827a;
        sb.append(abstractC24303fl == null ? null : Integer.valueOf(abstractC24303fl.hashCode()));
        AbstractC24090b.m83710a(sb.toString());
        AbstractC24303fl abstractC24303fl2 = this.f77827a;
        if (abstractC24303fl2 != null) {
            abstractC24303fl2.mo84906b(i, exc);
            this.f77827a = null;
        }
        m85903a(7);
        m85903a(4);
        C24462aw.m86124a().m86133a(this, i);
    }

    /* JADX INFO: renamed from: a */
    public final void m85905a(BroadcastReceiver broadcastReceiver) {
        if (broadcastReceiver != null) {
            try {
                unregisterReceiver(broadcastReceiver);
            } catch (IllegalArgumentException e) {
                AbstractC24090b.m83713a(e);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ba  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m85906a(Intent intent) {
        long j;
        C24292fa c24292faM84817a;
        String stringExtra = intent.getStringExtra(AbstractC24467ba.f77984A);
        String stringExtra2 = intent.getStringExtra(AbstractC24467ba.f77988E);
        Bundle bundleExtra = intent.getBundleExtra("ext_packet");
        C24462aw c24462awM86124a = C24462aw.m86124a();
        if (bundleExtra != null) {
            C24320gb c24320gb = (C24320gb) m85898a(new C24320gb(bundleExtra), stringExtra, stringExtra2);
            if (c24320gb == null) {
                return;
            } else {
                c24292faM84817a = C24292fa.m84817a(c24320gb, c24462awM86124a.m86126a(c24320gb.m85014k(), c24320gb.m85018m()).f77964h);
            }
        } else {
            byte[] byteArrayExtra = intent.getByteArrayExtra("ext_raw_packet");
            if (byteArrayExtra != null) {
                try {
                    j = Long.parseLong(intent.getStringExtra(AbstractC24467ba.f78009p));
                } catch (NumberFormatException unused) {
                    j = 0;
                }
                String stringExtra3 = intent.getStringExtra(AbstractC24467ba.f78010q);
                String stringExtra4 = intent.getStringExtra(AbstractC24467ba.f78011r);
                String stringExtra5 = intent.getStringExtra("ext_chid");
                C24462aw.b bVarM86126a = c24462awM86124a.m86126a(stringExtra5, String.valueOf(j));
                if (bVarM86126a != null) {
                    C24292fa c24292fa = new C24292fa();
                    try {
                        c24292fa.m84824a(Integer.parseInt(stringExtra5));
                    } catch (NumberFormatException unused2) {
                    }
                    c24292fa.m84827a("SECMSG", (String) null);
                    if (TextUtils.isEmpty(stringExtra3)) {
                        stringExtra3 = "xiaomi.com";
                    }
                    c24292fa.m84825a(j, stringExtra3, stringExtra4);
                    c24292fa.m84826a(intent.getStringExtra("ext_pkt_id"));
                    c24292fa.m84829a(byteArrayExtra, bVarM86126a.f77964h);
                    AbstractC24090b.m83710a("send a message: chid=" + stringExtra5 + ", packetId=" + intent.getStringExtra("ext_pkt_id"));
                    c24292faM84817a = c24292fa;
                } else {
                    c24292faM84817a = null;
                }
            }
        }
        if (c24292faM84817a != null) {
            m85933c(new C24476bj(this, c24292faM84817a));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m85907a(Intent intent, int i) {
        byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
        boolean booleanExtra = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
        C24377ie c24377ie = new C24377ie();
        try {
            C24388ip.m85765a(c24377ie, byteArrayExtra);
            C24173aj.m84029a(getApplicationContext()).m84037a((C24173aj.a) new C24466b(c24377ie, new WeakReference(this), booleanExtra), i);
        } catch (C24394iv unused) {
            AbstractC24090b.m83718d("aw_ping : send help app ping  error");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85908a(C24292fa c24292fa) throws C24314fw {
        AbstractC24303fl abstractC24303fl = this.f77827a;
        if (abstractC24303fl == null) {
            throw new C24314fw("try send msg while connection is null.");
        }
        abstractC24303fl.mo84877b(c24292fa);
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84887a(AbstractC24303fl abstractC24303fl) {
        AbstractC24090b.m83717c("begin to connect...");
        C24342gx.m85087a().mo84887a(abstractC24303fl);
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84888a(AbstractC24303fl abstractC24303fl, int i, Exception exc) {
        C24342gx.m85087a().mo84888a(abstractC24303fl, i, exc);
        if (m85948i()) {
            return;
        }
        m85917a(false);
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: a */
    public void mo84889a(AbstractC24303fl abstractC24303fl, Exception exc) {
        C24342gx.m85087a().mo84889a(abstractC24303fl, exc);
        m85934c(false);
        if (m85948i()) {
            return;
        }
        m85917a(false);
    }

    /* JADX INFO: renamed from: a */
    public void m85909a(AbstractC24432i abstractC24432i) {
        m85910a(abstractC24432i, 0L);
    }

    /* JADX INFO: renamed from: a */
    public void m85910a(AbstractC24432i abstractC24432i, long j) {
        try {
            this.f77835a.m86247a(abstractC24432i, j);
        } catch (IllegalStateException e) {
            AbstractC24090b.m83710a("can't execute job err = " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85911a(InterfaceC24435l interfaceC24435l) {
        synchronized (this.f77838a) {
            this.f77838a.add(interfaceC24435l);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m85912a(C24441a c24441a) {
        String str;
        String str2;
        if (c24441a == null || !TextUtils.isEmpty(c24441a.m85956b()) || TextUtils.isEmpty(c24441a.m85952a())) {
            str = "no need to check country code";
        } else {
            String strM85901a = "com.xiaomi.xmsf".equals(getPackageName()) ? m85901a() : C24414l.m85854b();
            if (!TextUtils.isEmpty(strM85901a)) {
                String strName = C24414l.m85846a(strM85901a).name();
                if (TextUtils.equals(strName, c24441a.m85952a())) {
                    c24441a.m85957b(strM85901a);
                    str2 = "update country code";
                } else {
                    str2 = "not update country code, because not equals " + strName;
                }
                AbstractC24090b.m83710a(str2);
                return;
            }
            str = "check no country code";
        }
        AbstractC24090b.m83716b(str);
    }

    /* JADX INFO: renamed from: a */
    public void m85913a(C24462aw.b bVar) {
        if (bVar != null) {
            long jM86145a = bVar.m86145a();
            AbstractC24090b.m83710a("schedule rebind job in " + (jM86145a / 1000));
            m85910a(new C24424a(bVar), jM86145a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m85914a(String str, int i) {
        Collection<C24462aw.b> collectionM86129a = C24462aw.m86124a().m86129a(str);
        if (collectionM86129a != null) {
            for (C24462aw.b bVar : collectionM86129a) {
                if (bVar != null) {
                    m85909a(new C24440q(bVar, i, null, null));
                }
            }
        }
        C24462aw.m86124a().m86136a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m85915a(String str, String str2, int i, String str3, String str4) {
        C24462aw.b bVarM86126a = C24462aw.m86124a().m86126a(str, str2);
        if (bVarM86126a != null) {
            m85909a(new C24440q(bVarM86126a, i, str4, str3));
        }
        C24462aw.m86124a().m86137a(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m85916a(String str, byte[] bArr, boolean z) {
        Collection<C24462aw.b> collectionM86129a = C24462aw.m86124a().m86129a("5");
        if (collectionM86129a.isEmpty()) {
            if (!z) {
                return;
            }
        } else if (collectionM86129a.iterator().next().f77951a == C24462aw.c.binded) {
            m85909a(new C24490bx(this, 4, str, bArr));
            return;
        } else if (!z) {
            return;
        }
        C24514p.m86307b(str, bArr);
    }

    /* JADX INFO: renamed from: a */
    public void m85917a(boolean z) {
        this.f77833a.m86175a(z);
    }

    /* JADX INFO: renamed from: a */
    public void m85918a(byte[] bArr, String str) {
        if (bArr == null) {
            C24514p.m86303a(this, str, bArr, 70000003, "null payload");
            AbstractC24090b.m83710a("register request without payload");
            return;
        }
        C24374ib c24374ib = new C24374ib();
        try {
            C24388ip.m85765a(c24374ib, bArr);
            if (c24374ib.f77424a == EnumC24351hf.Registration) {
                C24378if c24378if = new C24378if();
                try {
                    C24388ip.m85765a(c24378if, c24374ib.m85484a());
                    C24514p.m86305a(c24374ib.m85487b(), bArr);
                    m85909a(new C24513o(this, c24374ib.m85487b(), c24378if.m85557b(), c24378if.m85562c(), bArr));
                    C24278el.m84713a(getApplicationContext()).m84719a(c24374ib.m85487b(), "E100003", c24378if.m85550a(), 6002, null);
                } catch (C24394iv e) {
                    AbstractC24090b.m83718d("app register error. " + e);
                    C24514p.m86303a(this, str, bArr, 70000003, " data action error.");
                }
            } else {
                C24514p.m86303a(this, str, bArr, 70000003, " registration action required.");
                AbstractC24090b.m83710a("register request with invalid payload");
            }
        } catch (C24394iv e2) {
            AbstractC24090b.m83718d("app register fail. " + e2);
            C24514p.m86303a(this, str, bArr, 70000003, " data container error.");
        }
    }

    /* JADX INFO: renamed from: a */
    public void m85919a(C24292fa[] c24292faArr) throws C24314fw {
        AbstractC24303fl abstractC24303fl = this.f77827a;
        if (abstractC24303fl == null) {
            throw new C24314fw("try send msg while connection is null.");
        }
        abstractC24303fl.mo84874a(c24292faArr);
    }

    /* JADX INFO: renamed from: a */
    public boolean m85920a() {
        boolean zM84153b = C24198bh.m84153b(this);
        boolean z = false;
        boolean z2 = C24462aw.m86124a().m86125a() > 0;
        boolean z3 = !m85931b();
        boolean zM85946h = m85946h();
        boolean z4 = !m85944g();
        boolean z5 = !m85942f();
        if (zM84153b && z2 && z3 && zM85946h && z4 && z5) {
            z = true;
        }
        if (!z) {
            AbstractC24090b.m83719e(String.format("not conn, net=%s;cnt=%s;!dis=%s;enb=%s;!spm=%s;!eps=%s", Boolean.valueOf(zM84153b), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(zM85946h), Boolean.valueOf(z4), Boolean.valueOf(z5)));
        }
        return z;
    }

    /* JADX INFO: renamed from: a */
    public boolean m85921a(int i) {
        return this.f77835a.m86249a(i);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m85922a(Context context) {
        try {
            C24179ap.m84057a();
            for (int i = 100; i > 0; i--) {
                if (C24198bh.m84154c(context)) {
                    AbstractC24090b.m83710a("network connectivity ok.");
                    return true;
                }
                try {
                    Thread.sleep(100L);
                } catch (Exception unused) {
                }
            }
            return false;
        } catch (Exception unused2) {
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m85923a(String str, Intent intent) {
        C24462aw.b bVarM86126a = C24462aw.m86124a().m86126a(str, intent.getStringExtra(AbstractC24467ba.f78009p));
        boolean z = false;
        if (bVarM86126a == null || str == null) {
            return false;
        }
        String stringExtra = intent.getStringExtra(AbstractC24467ba.f77988E);
        String stringExtra2 = intent.getStringExtra(AbstractC24467ba.f78015w);
        if (!TextUtils.isEmpty(bVarM86126a.f77965i) && !TextUtils.equals(stringExtra, bVarM86126a.f77965i)) {
            AbstractC24090b.m83710a("session changed. old session=" + bVarM86126a.f77965i + ", new session=" + stringExtra + " chid = " + str);
            z = true;
        }
        if (stringExtra2.equals(bVarM86126a.f77964h)) {
            return z;
        }
        AbstractC24090b.m83710a("security changed. chid = " + str + " sechash = " + C24203bm.m84191a(stringExtra2));
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final int[] m85924a() {
        String[] strArrSplit;
        String strM86102a = C24457ar.m86099a(getApplicationContext()).m86102a(EnumC24356hk.FallDownTimeRange.m85185a(), "");
        if (!TextUtils.isEmpty(strM86102a) && (strArrSplit = strM86102a.split(SymbolExpUtil.SYMBOL_COMMA)) != null && strArrSplit.length >= 2) {
            int[] iArr = new int[2];
            try {
                iArr[0] = Integer.valueOf(strArrSplit[0]).intValue();
                int iIntValue = Integer.valueOf(strArrSplit[1]).intValue();
                iArr[1] = iIntValue;
                int i = iArr[0];
                if (i >= 0 && i <= 23 && iIntValue >= 0 && iIntValue <= 23 && i != iIntValue) {
                    return iArr;
                }
            } catch (NumberFormatException e) {
                AbstractC24090b.m83718d("parse falldown time range failure: " + e);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public C24503e m85925b() {
        return this.f77834a;
    }

    /* JADX INFO: renamed from: b */
    public final String m85926b() {
        String strM85854b;
        C24179ap.m84057a();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Object obj = new Object();
        String strName = null;
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            C24470bd c24470bdM86159a = C24470bd.m86159a(this);
            strM85854b = null;
            while (true) {
                if (!TextUtils.isEmpty(strM85854b) && c24470bdM86159a.m86160a() != 0) {
                    break;
                }
                if (TextUtils.isEmpty(strM85854b)) {
                    strM85854b = m85901a();
                }
                try {
                    synchronized (obj) {
                        obj.wait(100L);
                    }
                } catch (InterruptedException unused) {
                }
            }
        } else {
            strM85854b = C24414l.m85854b();
        }
        if (!TextUtils.isEmpty(strM85854b)) {
            C24441a.m85951a(getApplicationContext()).m85957b(strM85854b);
            strName = C24414l.m85846a(strM85854b).name();
        }
        AbstractC24090b.m83710a("wait region :" + strName + " cost = " + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return strName;
    }

    /* JADX INFO: renamed from: b */
    public void m85927b() {
        Iterator it = new ArrayList(this.f77838a).iterator();
        while (it.hasNext()) {
            ((InterfaceC24435l) it.next()).mo85116a();
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m85928b(Intent intent) {
        String stringExtra = intent.getStringExtra(AbstractC24467ba.f77984A);
        String stringExtra2 = intent.getStringExtra(AbstractC24467ba.f77988E);
        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("ext_packets");
        int length = parcelableArrayExtra.length;
        C24320gb[] c24320gbArr = new C24320gb[length];
        intent.getBooleanExtra("ext_encrypt", true);
        for (int i = 0; i < parcelableArrayExtra.length; i++) {
            C24320gb c24320gb = new C24320gb((Bundle) parcelableArrayExtra[i]);
            c24320gbArr[i] = c24320gb;
            C24320gb c24320gb2 = (C24320gb) m85898a(c24320gb, stringExtra, stringExtra2);
            c24320gbArr[i] = c24320gb2;
            if (c24320gb2 == null) {
                return;
            }
        }
        C24462aw c24462awM86124a = C24462aw.m86124a();
        C24292fa[] c24292faArr = new C24292fa[length];
        for (int i2 = 0; i2 < length; i2++) {
            C24320gb c24320gb3 = c24320gbArr[i2];
            c24292faArr[i2] = C24292fa.m84817a(c24320gb3, c24462awM86124a.m86126a(c24320gb3.m85014k(), c24320gb3.m85018m()).f77964h);
        }
        m85933c(new C24493c(this, c24292faArr));
    }

    @Override // com.xiaomi.push.InterfaceC24306fo
    /* JADX INFO: renamed from: b */
    public void mo84890b(AbstractC24303fl abstractC24303fl) {
        C24342gx.m85087a().mo84890b(abstractC24303fl);
        m85934c(true);
        this.f77833a.m86174a();
        if (!C24283er.m84766a() && !m85948i()) {
            AbstractC24090b.m83710a("reconnection successful, reactivate alarm.");
            C24283er.m84765a(true);
        }
        Iterator<C24462aw.b> it = C24462aw.m86124a().m86128a().iterator();
        while (it.hasNext()) {
            m85909a(new C24424a(it.next()));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m85929b(AbstractC24432i abstractC24432i) {
        this.f77835a.m86245a(abstractC24432i.f78096a, abstractC24432i);
    }

    /* JADX INFO: renamed from: b */
    public final void m85930b(boolean z) {
        this.f77823a = System.currentTimeMillis();
        if (m85935c()) {
            if (C24198bh.m84153b(this)) {
                m85933c(new C24436m(z));
                return;
            }
            m85933c(new C24429f(17, null));
        }
        m85917a(true);
    }

    /* JADX INFO: renamed from: b */
    public boolean m85931b() {
        try {
            Class<?> clsM86352a = C24526t.m86352a(this, "miui.os.Build");
            Field field = clsM86352a.getField("IS_CM_CUSTOMIZATION_TEST");
            Field field2 = clsM86352a.getField("IS_CU_CUSTOMIZATION_TEST");
            Field field3 = clsM86352a.getField("IS_CT_CUSTOMIZATION_TEST");
            if (!field.getBoolean(null) && !field2.getBoolean(null)) {
                if (!field3.getBoolean(null)) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m85932c(Intent intent) {
        String str;
        C24503e c24503e;
        int i;
        String str2;
        boolean z;
        String str3;
        AbstractC24432i c24437n;
        String str4;
        String strM84192b;
        int intExtra;
        SharedPreferences sharedPreferences;
        String str5;
        ApplicationInfo applicationInfo;
        C24476bj c24476bj;
        C24462aw c24462awM86124a = C24462aw.m86124a();
        boolean z2 = true;
        if (AbstractC24467ba.f77999d.equalsIgnoreCase(intent.getAction()) || AbstractC24467ba.f78005j.equalsIgnoreCase(intent.getAction())) {
            String stringExtra = intent.getStringExtra(AbstractC24467ba.f78012s);
            if (!TextUtils.isEmpty(intent.getStringExtra(AbstractC24467ba.f78015w))) {
                if (TextUtils.isEmpty(stringExtra)) {
                    str = "channel id is empty, do nothing!";
                    AbstractC24090b.m83718d(str);
                    return;
                }
                boolean zM85923a = m85923a(stringExtra, intent);
                C24462aw.b bVarM85899a = m85899a(stringExtra, intent);
                if (C24198bh.m84154c(this)) {
                    if (m85935c()) {
                        C24462aw.c cVar = bVarM85899a.f77951a;
                        if (cVar == C24462aw.c.unbind) {
                            c24437n = new C24424a(bVarM85899a);
                        } else if (zM85923a) {
                            c24437n = new C24437n(bVarM85899a);
                        } else if (cVar == C24462aw.c.binding) {
                            str3 = String.format("the client is binding. %1$s %2$s.", bVarM85899a.f77963g, C24462aw.b.m86142a(bVarM85899a.f77957b));
                        } else {
                            if (cVar != C24462aw.c.binded) {
                                return;
                            }
                            c24503e = this.f77834a;
                            i = 0;
                            str2 = null;
                            z = true;
                        }
                        m85933c(c24437n);
                        return;
                    }
                    m85917a(true);
                    return;
                }
                c24503e = this.f77834a;
                i = 2;
                str2 = null;
                z = false;
                c24503e.m86230a(this, bVarM85899a, z, i, str2);
                return;
            }
            str3 = "security is empty. ignore.";
            AbstractC24090b.m83710a(str3);
            return;
        }
        if (AbstractC24467ba.f78004i.equalsIgnoreCase(intent.getAction())) {
            String stringExtra2 = intent.getStringExtra(AbstractC24467ba.f77984A);
            String stringExtra3 = intent.getStringExtra(AbstractC24467ba.f78012s);
            String stringExtra4 = intent.getStringExtra(AbstractC24467ba.f78009p);
            AbstractC24090b.m83710a("Service called close channel chid = " + stringExtra3 + " res = " + C24462aw.b.m86142a(stringExtra4));
            if (TextUtils.isEmpty(stringExtra3)) {
                Iterator<String> it = c24462awM86124a.m86130a(stringExtra2).iterator();
                while (it.hasNext()) {
                    m85914a(it.next(), 2);
                }
                return;
            } else if (TextUtils.isEmpty(stringExtra4)) {
                m85914a(stringExtra3, 2);
                return;
            } else {
                m85915a(stringExtra3, stringExtra4, 2, null, null);
                return;
            }
        }
        if (AbstractC24467ba.f78000e.equalsIgnoreCase(intent.getAction())) {
            m85906a(intent);
            return;
        }
        if (AbstractC24467ba.f78002g.equalsIgnoreCase(intent.getAction())) {
            m85928b(intent);
            return;
        }
        if (AbstractC24467ba.f78001f.equalsIgnoreCase(intent.getAction())) {
            AbstractC24321gc abstractC24321gcM85898a = m85898a(new C24319ga(intent.getBundleExtra("ext_packet")), intent.getStringExtra(AbstractC24467ba.f77984A), intent.getStringExtra(AbstractC24467ba.f77988E));
            if (abstractC24321gcM85898a == null) {
                return;
            } else {
                c24476bj = new C24476bj(this, C24292fa.m84817a(abstractC24321gcM85898a, c24462awM86124a.m86126a(abstractC24321gcM85898a.m85014k(), abstractC24321gcM85898a.m85018m()).f77964h));
            }
        } else {
            if (!AbstractC24467ba.f78003h.equalsIgnoreCase(intent.getAction())) {
                if (!AbstractC24467ba.f78006k.equals(intent.getAction())) {
                    String string = null;
                    string = null;
                    bVarM86126a = null;
                    C24462aw.b bVarM86126a = null;
                    if (!AbstractC24467ba.f78007l.equals(intent.getAction())) {
                        if ("android.intent.action.SCREEN_ON".equals(intent.getAction()) || "android.intent.action.SCREEN_OFF".equals(intent.getAction())) {
                            if ("android.intent.action.SCREEN_ON".equals(intent.getAction())) {
                                if (m85948i()) {
                                    return;
                                }
                                AbstractC24090b.m83710a("exit falldown mode, activate alarm.");
                                m85939e();
                                if (m85935c() || m85938d()) {
                                    return;
                                }
                                m85917a(true);
                                return;
                            }
                            if (!"android.intent.action.SCREEN_OFF".equals(intent.getAction()) || !m85948i() || !C24283er.m84766a()) {
                                return;
                            } else {
                                str4 = "enter falldown mode, stop alarm.";
                            }
                        } else if ("com.xiaomi.mipush.REGISTER_APP".equals(intent.getAction())) {
                            if (C24470bd.m86159a(getApplicationContext()).m86162a() && C24470bd.m86159a(getApplicationContext()).m86160a() == 0) {
                                str5 = "register without being provisioned. " + intent.getStringExtra("mipush_app_package");
                            } else {
                                byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
                                String stringExtra5 = intent.getStringExtra("mipush_app_package");
                                boolean booleanExtra = intent.getBooleanExtra("mipush_env_chanage", false);
                                int intExtra2 = intent.getIntExtra("mipush_env_type", 1);
                                C24512n.m86292a(this).m86299d(stringExtra5);
                                if (!booleanExtra || "com.xiaomi.xmsf".equals(getPackageName())) {
                                    m85918a(byteArrayExtra, stringExtra5);
                                    return;
                                }
                                c24437n = new C24501ch(this, 14, intExtra2, byteArrayExtra, stringExtra5);
                            }
                        } else {
                            if ("com.xiaomi.mipush.SEND_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                String stringExtra6 = intent.getStringExtra("mipush_app_package");
                                byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                                boolean booleanExtra2 = intent.getBooleanExtra("com.xiaomi.mipush.MESSAGE_CACHE", true);
                                if ("com.xiaomi.mipush.UNREGISTER_APP".equals(intent.getAction())) {
                                    C24512n.m86292a(this).m86293a(stringExtra6);
                                    if (C24414l.m85851a(getApplicationContext())) {
                                        C24524y.m86334a(stringExtra6);
                                    }
                                }
                                m85916a(stringExtra6, byteArrayExtra2, booleanExtra2);
                                return;
                            }
                            if (!AbstractC24471be.f78024a.equals(intent.getAction())) {
                                if (AbstractC24471be.f78025b.equals(intent.getAction())) {
                                    String stringExtra7 = intent.getStringExtra("data_cleared_pkg_name");
                                    if (TextUtils.isEmpty(stringExtra7)) {
                                        return;
                                    }
                                    try {
                                        sharedPreferences = getSharedPreferences("pref_registered_pkg_names", 0);
                                        if (sharedPreferences != null) {
                                            try {
                                                string = sharedPreferences.getString(stringExtra7, null);
                                            } catch (Throwable th) {
                                                th = th;
                                                AbstractC24090b.m83710a("Fail to get sp or appId : " + th);
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sharedPreferences = null;
                                    }
                                    if (!TextUtils.isEmpty(string)) {
                                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                        editorEdit.remove(stringExtra7);
                                        editorEdit.commit();
                                        if (C24445ad.m86006b((Context) this, stringExtra7)) {
                                            C24445ad.m86003b((Context) this, stringExtra7);
                                        }
                                        C24445ad.m85986a((Context) this, stringExtra7);
                                        if (m85935c()) {
                                            try {
                                                C24525z.m86344a(this, C24525z.m86348b(stringExtra7, string));
                                                AbstractC24090b.m83710a("send app data cleared Message pkgName is : " + stringExtra7);
                                            } catch (C24314fw e) {
                                                AbstractC24090b.m83718d("Fail to send Message: " + e);
                                                m85904a(10, e);
                                            }
                                        }
                                    }
                                    C24451al.m86028a((Context) this, stringExtra7);
                                    if (C24414l.m85851a(getApplicationContext())) {
                                        C24524y.m86334a(stringExtra7);
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.CLEAR_NOTIFICATION".equals(intent.getAction())) {
                                    String stringExtra8 = intent.getStringExtra(AbstractC24467ba.f77984A);
                                    int intExtra3 = intent.getIntExtra(AbstractC24467ba.f77985B, -2);
                                    if (TextUtils.isEmpty(stringExtra8)) {
                                        return;
                                    }
                                    if (intExtra3 >= -1) {
                                        C24445ad.m85987a(this, stringExtra8, intExtra3);
                                        return;
                                    } else {
                                        C24445ad.m85989a(this, stringExtra8, intent.getStringExtra(AbstractC24467ba.f77990G), intent.getStringExtra(AbstractC24467ba.f77991H));
                                        return;
                                    }
                                }
                                if ("com.xiaomi.mipush.SET_NOTIFICATION_TYPE".equals(intent.getAction())) {
                                    String stringExtra9 = intent.getStringExtra(AbstractC24467ba.f77984A);
                                    String stringExtra10 = intent.getStringExtra(AbstractC24467ba.f77989F);
                                    if (intent.hasExtra(AbstractC24467ba.f77987D)) {
                                        intExtra = intent.getIntExtra(AbstractC24467ba.f77987D, 0);
                                        strM84192b = C24203bm.m84192b(stringExtra9 + intExtra);
                                    } else {
                                        strM84192b = C24203bm.m84192b(stringExtra9);
                                        intExtra = 0;
                                        z = true;
                                    }
                                    if (!TextUtils.isEmpty(stringExtra9) && TextUtils.equals(stringExtra10, strM84192b)) {
                                        if (z) {
                                            C24445ad.m86003b((Context) this, stringExtra9);
                                            return;
                                        } else {
                                            C24445ad.m86004b(this, stringExtra9, intExtra);
                                            return;
                                        }
                                    }
                                    str = "invalid notification for " + stringExtra9;
                                    AbstractC24090b.m83718d(str);
                                    return;
                                }
                                if ("com.xiaomi.mipush.DISABLE_PUSH".equals(intent.getAction())) {
                                    String stringExtra11 = intent.getStringExtra("mipush_app_package");
                                    if (!TextUtils.isEmpty(stringExtra11)) {
                                        C24512n.m86292a(this).m86295b(stringExtra11);
                                    }
                                    if ("com.xiaomi.xmsf".equals(getPackageName())) {
                                        return;
                                    }
                                    m85904a(19, (Exception) null);
                                    m85939e();
                                    stopSelf();
                                    return;
                                }
                                if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction()) || "com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                    String stringExtra12 = intent.getStringExtra("mipush_app_package");
                                    byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                                    String stringExtra13 = intent.getStringExtra("mipush_app_id");
                                    String stringExtra14 = intent.getStringExtra("mipush_app_token");
                                    if ("com.xiaomi.mipush.DISABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                        C24512n.m86292a(this).m86297c(stringExtra12);
                                    }
                                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction())) {
                                        C24512n.m86292a(this).m86300e(stringExtra12);
                                        C24512n.m86292a(this).m86301f(stringExtra12);
                                    }
                                    if (byteArrayExtra3 == null) {
                                        C24514p.m86303a(this, stringExtra12, byteArrayExtra3, 70000003, "null payload");
                                        return;
                                    }
                                    C24514p.m86307b(stringExtra12, byteArrayExtra3);
                                    m85909a(new C24513o(this, stringExtra12, stringExtra13, stringExtra14, byteArrayExtra3));
                                    if ("com.xiaomi.mipush.ENABLE_PUSH_MESSAGE".equals(intent.getAction()) && this.f77830a == null) {
                                        this.f77830a = new C24428e();
                                        registerReceiver(this.f77830a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                                        return;
                                    }
                                    return;
                                }
                                if ("com.xiaomi.mipush.SEND_TINYDATA".equals(intent.getAction())) {
                                    String stringExtra15 = intent.getStringExtra("mipush_app_package");
                                    byte[] byteArrayExtra4 = intent.getByteArrayExtra("mipush_payload");
                                    C24355hj c24355hj = new C24355hj();
                                    try {
                                        C24388ip.m85765a(c24355hj, byteArrayExtra4);
                                        C24349hd.m85130a(this).m85134a(c24355hj, stringExtra15);
                                        return;
                                    } catch (C24394iv e2) {
                                        AbstractC24090b.m83713a(e2);
                                        return;
                                    }
                                }
                                if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction())) {
                                    AbstractC24090b.m83710a("Service called on timer");
                                    if (!m85948i()) {
                                        C24283er.m84765a(false);
                                        if (!m85940e()) {
                                            return;
                                        }
                                    } else if (!C24283er.m84766a()) {
                                        return;
                                    } else {
                                        str4 = "enter falldown mode, stop alarm";
                                    }
                                } else {
                                    if (!"com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                                        if ("com.xiaomi.mipush.thirdparty".equals(intent.getAction())) {
                                            AbstractC24090b.m83710a("on thirdpart push :" + intent.getStringExtra("com.xiaomi.mipush.thirdparty_DESC"));
                                            C24283er.m84764a(this, intent.getIntExtra("com.xiaomi.mipush.thirdparty_LEVEL", 0));
                                            return;
                                        }
                                        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                                            m85936d();
                                            return;
                                        }
                                        if ("action_cr_config".equals(intent.getAction())) {
                                            boolean booleanExtra3 = intent.getBooleanExtra("action_cr_event_switch", false);
                                            long longExtra = intent.getLongExtra("action_cr_event_frequency", 86400L);
                                            boolean booleanExtra4 = intent.getBooleanExtra("action_cr_perf_switch", false);
                                            long longExtra2 = intent.getLongExtra("action_cr_perf_frequency", 86400L);
                                            boolean booleanExtra5 = intent.getBooleanExtra("action_cr_event_en", true);
                                            long longExtra3 = intent.getLongExtra("action_cr_max_file_size", 1048576L);
                                            Config configBuild = Config.getBuilder().setEventUploadSwitchOpen(booleanExtra3).setEventUploadFrequency(longExtra).setPerfUploadSwitchOpen(booleanExtra4).setPerfUploadFrequency(longExtra2).setAESKey(C24208br.m84211a(getApplicationContext())).setEventEncrypted(booleanExtra5).setMaxFileLength(longExtra3).build(getApplicationContext());
                                            if ("com.xiaomi.xmsf".equals(getPackageName()) || longExtra <= 0 || longExtra2 <= 0 || longExtra3 <= 0) {
                                                return;
                                            }
                                            C24277ek.m84708a(getApplicationContext(), configBuild);
                                            return;
                                        }
                                        if (!"action_help_ping".equals(intent.getAction())) {
                                            if ("action_aw_app_logic".equals(intent.getAction())) {
                                                m85937d(intent);
                                                return;
                                            }
                                            return;
                                        }
                                        boolean booleanExtra6 = intent.getBooleanExtra("extra_help_ping_switch", false);
                                        int intExtra4 = intent.getIntExtra("extra_help_ping_frequency", 0);
                                        if (intExtra4 >= 0 && intExtra4 < 30) {
                                            AbstractC24090b.m83717c("aw_ping: frquency need > 30s.");
                                            intExtra4 = 30;
                                        }
                                        z = intExtra4 >= 0 ? booleanExtra6 : false;
                                        AbstractC24090b.m83710a("aw_ping: receive a aw_ping message. switch: " + z + " frequency: " + intExtra4);
                                        if (!z || intExtra4 <= 0 || "com.xiaomi.xmsf".equals(getPackageName())) {
                                            return;
                                        }
                                        m85907a(intent, intExtra4);
                                        return;
                                    }
                                    AbstractC24090b.m83710a("Service called on check alive.");
                                    if (!m85940e()) {
                                        return;
                                    }
                                }
                                m85930b(false);
                                return;
                            }
                            String stringExtra16 = intent.getStringExtra("uninstall_pkg_name");
                            if (stringExtra16 == null || TextUtils.isEmpty(stringExtra16.trim())) {
                                return;
                            }
                            try {
                                PackageInfo packageInfo = getPackageManager().getPackageInfo(stringExtra16, 0);
                                if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || !C24372i.m85423a(applicationInfo.uid)) {
                                    z2 = false;
                                } else {
                                    AbstractC24090b.m83710a("xspace's app fake uninstalled " + stringExtra16);
                                }
                            } catch (PackageManager.NameNotFoundException unused) {
                            }
                            if (!"com.xiaomi.channel".equals(stringExtra16) || C24462aw.m86124a().m86129a("1").isEmpty() || !z2) {
                                SharedPreferences sharedPreferences2 = getSharedPreferences("pref_registered_pkg_names", 0);
                                String string2 = sharedPreferences2.getString(stringExtra16, null);
                                if (TextUtils.isEmpty(string2) || !z2) {
                                    return;
                                }
                                SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                                editorEdit2.remove(stringExtra16);
                                editorEdit2.commit();
                                if (C24445ad.m86006b((Context) this, stringExtra16)) {
                                    C24445ad.m86003b((Context) this, stringExtra16);
                                }
                                C24445ad.m85986a((Context) this, stringExtra16);
                                if (!m85935c() || string2 == null) {
                                    return;
                                }
                                try {
                                    C24525z.m86344a(this, C24525z.m86338a(stringExtra16, string2));
                                    AbstractC24090b.m83710a("uninstall " + stringExtra16 + " msg sent");
                                    return;
                                } catch (C24314fw e3) {
                                    AbstractC24090b.m83718d("Fail to send Message: " + e3.getMessage());
                                    m85904a(10, e3);
                                    return;
                                }
                            }
                            m85914a("1", 0);
                            str5 = "close the miliao channel as the app is uninstalled.";
                        }
                        AbstractC24090b.m83710a(str4);
                        C24283er.m84762a();
                        return;
                    }
                    String stringExtra17 = intent.getStringExtra(AbstractC24467ba.f77984A);
                    List<String> listM86130a = c24462awM86124a.m86130a(stringExtra17);
                    if (!listM86130a.isEmpty()) {
                        String stringExtra18 = intent.getStringExtra(AbstractC24467ba.f78012s);
                        String stringExtra19 = intent.getStringExtra(AbstractC24467ba.f78009p);
                        if (TextUtils.isEmpty(stringExtra18)) {
                            stringExtra18 = listM86130a.get(0);
                        }
                        if (TextUtils.isEmpty(stringExtra19)) {
                            Collection<C24462aw.b> collectionM86129a = c24462awM86124a.m86129a(stringExtra18);
                            if (collectionM86129a != null && !collectionM86129a.isEmpty()) {
                                bVarM86126a = collectionM86129a.iterator().next();
                            }
                        } else {
                            bVarM86126a = c24462awM86124a.m86126a(stringExtra18, stringExtra19);
                        }
                        if (bVarM86126a != null) {
                            if (intent.hasExtra(AbstractC24467ba.f78017y)) {
                                bVarM86126a.f77961e = intent.getStringExtra(AbstractC24467ba.f78017y);
                            }
                            if (intent.hasExtra(AbstractC24467ba.f78018z)) {
                                bVarM86126a.f77962f = intent.getStringExtra(AbstractC24467ba.f78018z);
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    str5 = "open channel should be called first before update info, pkg=" + stringExtra17;
                    AbstractC24090b.m83710a(str5);
                    return;
                }
                String stringExtra20 = intent.getStringExtra(AbstractC24467ba.f78012s);
                String stringExtra21 = intent.getStringExtra(AbstractC24467ba.f78009p);
                if (stringExtra20 == null) {
                    return;
                }
                AbstractC24090b.m83710a("request reset connection from chid = " + stringExtra20);
                C24462aw.b bVarM86126a2 = C24462aw.m86124a().m86126a(stringExtra20, stringExtra21);
                if (bVarM86126a2 == null || !bVarM86126a2.f77964h.equals(intent.getStringExtra(AbstractC24467ba.f78015w)) || bVarM86126a2.f77951a != C24462aw.c.binded) {
                    return;
                }
                AbstractC24303fl abstractC24303flM85897a = m85897a();
                if (abstractC24303flM85897a != null && abstractC24303flM85897a.m84902a(System.currentTimeMillis() - 15000)) {
                    return;
                } else {
                    c24437n = new C24438o();
                }
                m85933c(c24437n);
                return;
            }
            AbstractC24321gc abstractC24321gcM85898a2 = m85898a(new C24323ge(intent.getBundleExtra("ext_packet")), intent.getStringExtra(AbstractC24467ba.f77984A), intent.getStringExtra(AbstractC24467ba.f77988E));
            if (abstractC24321gcM85898a2 == null) {
                return;
            } else {
                c24476bj = new C24476bj(this, C24292fa.m84817a(abstractC24321gcM85898a2, c24462awM86124a.m86126a(abstractC24321gcM85898a2.m85014k(), abstractC24321gcM85898a2.m85018m()).f77964h));
            }
        }
        m85933c(c24476bj);
    }

    /* JADX INFO: renamed from: c */
    public final void m85933c(AbstractC24432i abstractC24432i) {
        this.f77835a.m86246a(abstractC24432i);
    }

    /* JADX INFO: renamed from: c */
    public final void m85934c(boolean z) {
        try {
            if (C24526t.m86356a()) {
                if (!z) {
                    sendBroadcast(new Intent("miui.intent.action.NETWORK_BLOCKED"));
                    return;
                }
                sendBroadcast(new Intent("miui.intent.action.NETWORK_CONNECTED"));
                for (InterfaceC24450aj interfaceC24450aj : (InterfaceC24450aj[]) this.f77839a.toArray(new InterfaceC24450aj[0])) {
                    interfaceC24450aj.mo86023a();
                }
            }
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
        }
    }

    /* JADX INFO: renamed from: c */
    public boolean m85935c() {
        AbstractC24303fl abstractC24303fl = this.f77827a;
        return abstractC24303fl != null && abstractC24303fl.m84912c();
    }

    /* JADX INFO: renamed from: d */
    public final void m85936d() {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo != null) {
            StringBuilder sb = new StringBuilder();
            sb.append("network changed,");
            sb.append("[type: " + activeNetworkInfo.getTypeName() + "[" + activeNetworkInfo.getSubtypeName() + "], state: " + activeNetworkInfo.getState() + "/" + activeNetworkInfo.getDetailedState());
            AbstractC24090b.m83710a(sb.toString());
            NetworkInfo.State state = activeNetworkInfo.getState();
            if (state == NetworkInfo.State.SUSPENDED || state == NetworkInfo.State.UNKNOWN) {
                return;
            }
        } else {
            AbstractC24090b.m83710a("network changed, no active network");
        }
        if (C24342gx.m85087a() != null) {
            C24342gx.m85087a().m85085a();
        }
        C24335gq.m85064a((Context) this);
        this.f77826a.m84913d();
        if (C24198bh.m84153b(this)) {
            if (m85935c() && m85940e()) {
                m85930b(false);
            }
            if (!m85935c() && !m85938d()) {
                this.f77835a.m86244a(1);
                m85909a(new C24427d());
            }
            C24244dc.m84411a(this).m84415a();
        } else {
            m85909a(new C24429f(2, null));
        }
        m85939e();
    }

    /* JADX INFO: renamed from: d */
    public final void m85937d(Intent intent) {
        int i;
        try {
            C24267ea.m84676a(getApplicationContext()).m84686a(new C24469bc());
            String stringExtra = intent.getStringExtra("mipush_app_package");
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            if (byteArrayExtra == null) {
                return;
            }
            C24377ie c24377ie = new C24377ie();
            C24388ip.m85765a(c24377ie, byteArrayExtra);
            String strM85523b = c24377ie.m85523b();
            Map<String, String> mapM85515a = c24377ie.m85515a();
            if (mapM85515a != null) {
                String str = mapM85515a.get("extra_help_aw_info");
                String str2 = mapM85515a.get("extra_aw_app_online_cmd");
                if (TextUtils.isEmpty(str2)) {
                    return;
                }
                try {
                    i = Integer.parseInt(str2);
                } catch (NumberFormatException unused) {
                    i = 0;
                }
                int i2 = i;
                if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(strM85523b) || TextUtils.isEmpty(str)) {
                    return;
                }
                C24267ea.m84676a(getApplicationContext()).m84683a(this, str, i2, stringExtra, strM85523b);
            }
        } catch (C24394iv e) {
            AbstractC24090b.m83718d("aw_logic: translate fail. " + e.getMessage());
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m85938d() {
        AbstractC24303fl abstractC24303fl = this.f77827a;
        return abstractC24303fl != null && abstractC24303fl.m84910b();
    }

    /* JADX INFO: renamed from: e */
    public final void m85939e() {
        if (!m85920a()) {
            C24283er.m84762a();
        } else {
            if (C24283er.m84766a()) {
                return;
            }
            C24283er.m84765a(true);
        }
    }

    /* JADX INFO: renamed from: e */
    public final boolean m85940e() {
        if (System.currentTimeMillis() - this.f77823a < 30000) {
            return false;
        }
        return C24198bh.m84155d(this);
    }

    /* JADX INFO: renamed from: f */
    public final void m85941f() {
        String str;
        AbstractC24303fl abstractC24303fl = this.f77827a;
        if (abstractC24303fl == null || !abstractC24303fl.m84910b()) {
            AbstractC24303fl abstractC24303fl2 = this.f77827a;
            if (abstractC24303fl2 == null || !abstractC24303fl2.m84912c()) {
                this.f77828a.m84924b(C24198bh.m84144a((Context) this));
                m85943g();
                if (this.f77827a == null) {
                    C24462aw.m86124a().m86132a(this);
                    m85934c(false);
                    return;
                }
                return;
            }
            str = "try to connect while is connected.";
        } else {
            str = "try to connect while connecting.";
        }
        AbstractC24090b.m83718d(str);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m85942f() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.Secure.getInt(getContentResolver(), "EXTREME_POWER_MODE_ENABLE", 0) == 1;
    }

    /* JADX INFO: renamed from: g */
    public final void m85943g() {
        try {
            this.f77826a.m84900a(this.f77829a, new C24492bz(this));
            this.f77826a.m84942e();
            this.f77827a = this.f77826a;
        } catch (C24314fw e) {
            AbstractC24090b.m83712a("fail to create Slim connection", e);
            this.f77826a.mo84906b(3, e);
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m85944g() {
        return "com.xiaomi.xmsf".equals(getPackageName()) && Settings.System.getInt(getContentResolver(), "power_supersave_mode_open", 0) == 1;
    }

    /* JADX INFO: renamed from: h */
    public final void m85945h() {
    }

    /* JADX INFO: renamed from: h */
    public final boolean m85946h() {
        return "com.xiaomi.xmsf".equals(getPackageName()) || !C24512n.m86292a(this).m86296b(getPackageName());
    }

    /* JADX INFO: renamed from: i */
    public final void m85947i() {
        synchronized (this.f77838a) {
            this.f77838a.clear();
        }
    }

    /* JADX INFO: renamed from: i */
    public final boolean m85948i() {
        return getApplicationContext().getPackageName().equals("com.xiaomi.xmsf") && m85949j() && !C24372i.m85430b((Context) this) && !C24372i.m85424a(getApplicationContext());
    }

    /* JADX INFO: renamed from: j */
    public final boolean m85949j() {
        int iIntValue = Integer.valueOf(String.format("%tH", new Date())).intValue();
        int i = this.f77822a;
        int i2 = this.f77840b;
        if (i > i2) {
            if (iIntValue >= i || iIntValue < i2) {
                return true;
            }
        } else if (i < i2 && iIntValue >= i && iIntValue < i2) {
            return true;
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m85950k() {
        if (TextUtils.equals(getPackageName(), "com.xiaomi.xmsf")) {
            return false;
        }
        return C24457ar.m86099a(this).m86107a(EnumC24356hk.ForegroundServiceSwitch.m85185a(), false);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return this.f77825a.getBinder();
    }

    @Override // android.app.Service
    public void onCreate() {
        String[] strArrSplit;
        super.onCreate();
        AbstractC24090b.m83707a(getApplicationContext());
        C24526t.m86355a((Context) this);
        C24510l c24510lM86283a = C24511m.m86283a((Context) this);
        if (c24510lM86283a != null) {
            C24166ac.m84016a(c24510lM86283a.f78118a);
        }
        this.f77825a = new Messenger(new HandlerC24494ca(this));
        C24468bb.m86157a(this);
        C24495cb c24495cb = new C24495cb(this, null, 5222, "xiaomi.com", null);
        this.f77828a = c24495cb;
        c24495cb.m84920a(true);
        this.f77826a = new C24299fh(this, this.f77828a);
        this.f77834a = m85900a();
        C24283er.m84763a(this);
        this.f77826a.m84899a(this);
        this.f77832a = new C24461av(this);
        this.f77833a = new C24473bg(this);
        new C24504f().m86234a();
        C24342gx.m85088a().m85096a(this);
        this.f77835a = new C24506h("Connection Controller Thread");
        C24462aw c24462awM86124a = C24462aw.m86124a();
        c24462awM86124a.m86138b();
        c24462awM86124a.m86134a(new C24496cc(this));
        if (m85950k()) {
            m85945h();
        }
        C24349hd.m85130a(this).m85133a(new C24508j(this), "UPLOADER_PUSH_CHANNEL");
        m85911a(new C24346ha(this));
        m85911a(new C24487bu(this));
        m85909a(new C24430g());
        this.f77839a.add(C24480bn.m86197a(this));
        if (m85946h()) {
            this.f77830a = new C24428e();
            registerReceiver(this.f77830a, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
        }
        if ("com.xiaomi.xmsf".equals(getPackageName())) {
            Uri uriFor = Settings.Secure.getUriFor("EXTREME_POWER_MODE_ENABLE");
            if (uriFor != null) {
                this.f77824a = new C24497cd(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor, false, this.f77824a);
                } catch (Throwable th) {
                    AbstractC24090b.m83710a("register observer err:" + th.getMessage());
                }
            }
            Uri uriFor2 = Settings.System.getUriFor("power_supersave_mode_open");
            if (uriFor2 != null) {
                this.f77841b = new C24498ce(this, new Handler(Looper.getMainLooper()));
                try {
                    getContentResolver().registerContentObserver(uriFor2, false, this.f77841b);
                } catch (Throwable th2) {
                    AbstractC24090b.m83718d("register super-power-mode observer err:" + th2.getMessage());
                }
            }
            int[] iArrM85924a = m85924a();
            if (iArrM85924a != null) {
                this.f77831a = new C24439p();
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                registerReceiver(this.f77831a, intentFilter);
                this.f77822a = iArrM85924a[0];
                this.f77840b = iArrM85924a[1];
                AbstractC24090b.m83710a("falldown initialized: " + this.f77822a + SymbolExpUtil.SYMBOL_COMMA + this.f77840b);
            }
        }
        String str = "";
        if (c24510lM86283a != null) {
            try {
                if (!TextUtils.isEmpty(c24510lM86283a.f78119a) && (strArrSplit = c24510lM86283a.f78119a.split(DinamicConstant.DINAMIC_PREFIX_AT)) != null && strArrSplit.length > 0) {
                    str = strArrSplit[0];
                }
            } catch (Exception unused) {
            }
        }
        AbstractC24090b.m83719e("XMPushService created. pid=" + Process.myPid() + ", uid=" + Process.myUid() + ", uuid=" + str);
    }

    @Override // android.app.Service
    public void onDestroy() {
        C24428e c24428e = this.f77830a;
        if (c24428e != null) {
            m85905a(c24428e);
            this.f77830a = null;
        }
        C24439p c24439p = this.f77831a;
        if (c24439p != null) {
            m85905a(c24439p);
            this.f77831a = null;
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f77824a != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f77824a);
            } catch (Throwable th) {
                AbstractC24090b.m83710a("unregister observer err:" + th.getMessage());
            }
        }
        if ("com.xiaomi.xmsf".equals(getPackageName()) && this.f77841b != null) {
            try {
                getContentResolver().unregisterContentObserver(this.f77841b);
            } catch (Throwable th2) {
                AbstractC24090b.m83718d("unregister super-power-mode err:" + th2.getMessage());
            }
        }
        this.f77839a.clear();
        this.f77835a.m86250b();
        m85909a(new C24491by(this, 2));
        m85909a(new C24433j());
        C24462aw.m86124a().m86138b();
        C24462aw.m86124a().m86133a(this, 15);
        C24462aw.m86124a().m86131a();
        this.f77826a.m84907b(this);
        C24478bl.m86182a().m86188a();
        C24283er.m84762a();
        m85947i();
        super.onDestroy();
        AbstractC24090b.m83710a("Service destroyed");
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        C24431h c24431h;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (intent == null) {
            AbstractC24090b.m83718d("onStart() with intent NULL");
        } else {
            AbstractC24090b.m83710a(String.format("onStart() with intent.Action = %s, chid = %s, pkg = %s|%s", intent.getAction(), intent.getStringExtra(AbstractC24467ba.f78012s), intent.getStringExtra(AbstractC24467ba.f77984A), intent.getStringExtra("mipush_app_package")));
        }
        if (intent != null && intent.getAction() != null) {
            if ("com.xiaomi.push.timer".equalsIgnoreCase(intent.getAction()) || "com.xiaomi.push.check_alive".equalsIgnoreCase(intent.getAction())) {
                if (this.f77835a.m86248a()) {
                    AbstractC24090b.m83718d("ERROR, the job controller is blocked.");
                    C24462aw.m86124a().m86133a(this, 14);
                    stopSelf();
                } else {
                    c24431h = new C24431h(intent);
                    m85909a(c24431h);
                }
            } else if (!"com.xiaomi.push.network_status_changed".equalsIgnoreCase(intent.getAction())) {
                c24431h = new C24431h(intent);
                m85909a(c24431h);
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (jCurrentTimeMillis2 > 50) {
            AbstractC24090b.m83717c("[Prefs] spend " + jCurrentTimeMillis2 + " ms, too more times.");
        }
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        onStart(intent, i2);
        return 1;
    }
}
