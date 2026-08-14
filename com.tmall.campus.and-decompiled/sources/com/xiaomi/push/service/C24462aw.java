package com.xiaomi.push.service;

import android.content.Context;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import com.taobao.android.dinamic.DinamicConstant;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.mtop.intf.Mtop;

/* JADX INFO: renamed from: com.xiaomi.push.service.aw */
/* JADX INFO: loaded from: classes8.dex */
public class C24462aw {

    /* JADX INFO: renamed from: a */
    public static C24462aw f77941a;

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<String, HashMap<String, b>> f77943a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a */
    public List<a> f77942a = new ArrayList();

    /* JADX INFO: renamed from: com.xiaomi.push.service.aw$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo86139a();
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.aw$b */
    public static class b {

        /* JADX INFO: renamed from: a */
        public Context f77945a;

        /* JADX INFO: renamed from: a */
        public Messenger f77947a;

        /* JADX INFO: renamed from: a */
        public XMPushService f77949a;

        /* JADX INFO: renamed from: a */
        public C24503e f77952a;

        /* JADX INFO: renamed from: a */
        public String f77953a;

        /* JADX INFO: renamed from: a */
        public boolean f77955a;

        /* JADX INFO: renamed from: b */
        public String f77957b;

        /* JADX INFO: renamed from: c */
        public String f77959c;

        /* JADX INFO: renamed from: d */
        public String f77960d;

        /* JADX INFO: renamed from: e */
        public String f77961e;

        /* JADX INFO: renamed from: f */
        public String f77962f;

        /* JADX INFO: renamed from: g */
        public String f77963g;

        /* JADX INFO: renamed from: h */
        public String f77964h;

        /* JADX INFO: renamed from: i */
        public String f77965i;

        /* JADX INFO: renamed from: a */
        public c f77951a = c.unbind;

        /* JADX INFO: renamed from: a */
        public int f77944a = 0;

        /* JADX INFO: renamed from: a */
        public List<a> f77954a = new ArrayList();

        /* JADX INFO: renamed from: b */
        public c f77956b = null;

        /* JADX INFO: renamed from: b */
        public boolean f77958b = false;

        /* JADX INFO: renamed from: a */
        public XMPushService.C24425b f77948a = new XMPushService.C24425b(this);

        /* JADX INFO: renamed from: a */
        public IBinder.DeathRecipient f77946a = null;

        /* JADX INFO: renamed from: a */
        public final C26326b f77950a = new C26326b();

        /* JADX INFO: renamed from: com.xiaomi.push.service.aw$b$a */
        public interface a {
            /* JADX INFO: renamed from: a */
            void mo85075a(c cVar, c cVar2, int i);
        }

        /* JADX INFO: renamed from: com.xiaomi.push.service.aw$b$b, reason: collision with other inner class name */
        public class C26326b extends XMPushService.AbstractC24432i {

            /* JADX INFO: renamed from: a */
            public String f77967a;

            /* JADX INFO: renamed from: b */
            public int f77968b;

            /* JADX INFO: renamed from: b */
            public String f77969b;

            /* JADX INFO: renamed from: c */
            public int f77970c;

            public C26326b() {
                super(0);
            }

            /* JADX INFO: renamed from: a */
            public XMPushService.AbstractC24432i m86155a(int i, int i2, String str, String str2) {
                this.f77968b = i;
                this.f77970c = i2;
                this.f77969b = str2;
                this.f77967a = str;
                return this;
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
            /* JADX INFO: renamed from: a */
            public String mo84945a() {
                return "notify job";
            }

            @Override // com.xiaomi.push.service.XMPushService.AbstractC24432i
            /* JADX INFO: renamed from: a */
            public void mo84946a() {
                if (b.this.m86152a(this.f77968b, this.f77970c, this.f77969b)) {
                    b.this.m86148a(this.f77968b, this.f77970c, this.f77967a, this.f77969b);
                    return;
                }
                AbstractC24090b.m83716b(" ignore notify client :" + b.this.f77963g);
            }
        }

        /* JADX INFO: renamed from: com.xiaomi.push.service.aw$b$c */
        public class c implements IBinder.DeathRecipient {

            /* JADX INFO: renamed from: a */
            public final Messenger f77971a;

            /* JADX INFO: renamed from: a */
            public final b f77972a;

            public c(b bVar, Messenger messenger) {
                this.f77972a = bVar;
                this.f77971a = messenger;
            }

            @Override // android.os.IBinder.DeathRecipient
            public void binderDied() {
                AbstractC24090b.m83716b("peer died, chid = " + this.f77972a.f77963g);
                b.this.f77949a.m85910a(new C24464ay(this, 0), 0L);
                if ("9".equals(this.f77972a.f77963g) && "com.xiaomi.xmsf".equals(b.this.f77949a.getPackageName())) {
                    b.this.f77949a.m85910a(new C24465az(this, 0), 60000L);
                }
            }
        }

        public b() {
        }

        public b(XMPushService xMPushService) {
            this.f77949a = xMPushService;
            m86150a(new C24463ax(this));
        }

        /* JADX INFO: renamed from: a */
        public static String m86142a(String str) {
            int iLastIndexOf;
            return (TextUtils.isEmpty(str) || (iLastIndexOf = str.lastIndexOf("/")) == -1) ? "" : str.substring(iLastIndexOf + 1);
        }

        /* JADX INFO: renamed from: a */
        public long m86145a() {
            return (((long) ((Math.random() * 20.0d) - 10.0d)) + ((long) ((this.f77944a + 1) * 15))) * 1000;
        }

        /* JADX INFO: renamed from: a */
        public String m86146a(int i) {
            return i != 1 ? i != 2 ? i != 3 ? "unknown" : "KICK" : "CLOSE" : Mtop.InterfaceC25476Id.OPEN;
        }

        /* JADX INFO: renamed from: a */
        public void m86147a() {
            try {
                Messenger messenger = this.f77947a;
                if (messenger != null && this.f77946a != null) {
                    messenger.getBinder().unlinkToDeath(this.f77946a, 0);
                }
            } catch (Exception unused) {
            }
            this.f77956b = null;
        }

        /* JADX INFO: renamed from: a */
        public final void m86148a(int i, int i2, String str, String str2) {
            c cVar = this.f77951a;
            this.f77956b = cVar;
            if (i == 2) {
                this.f77952a.m86228a(this.f77945a, this, i2);
                return;
            }
            if (i == 3) {
                this.f77952a.m86229a(this.f77945a, this, str2, str);
                return;
            }
            if (i == 1) {
                boolean z = cVar == c.binded;
                if (!z && "wait".equals(str2)) {
                    this.f77944a++;
                } else if (z) {
                    this.f77944a = 0;
                    if (this.f77947a != null) {
                        try {
                            this.f77947a.send(Message.obtain(null, 16, this.f77949a.f77825a));
                        } catch (RemoteException unused) {
                        }
                    }
                }
                this.f77952a.m86230a(this.f77949a, this, z, i2, str);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m86149a(Messenger messenger) {
            m86147a();
            try {
                if (messenger != null) {
                    this.f77947a = messenger;
                    this.f77958b = true;
                    this.f77946a = new c(this, messenger);
                    messenger.getBinder().linkToDeath(this.f77946a, 0);
                } else {
                    AbstractC24090b.m83716b("peer linked with old sdk chid = " + this.f77963g);
                }
            } catch (Exception e) {
                AbstractC24090b.m83716b("peer linkToDeath err: " + e.getMessage());
                this.f77947a = null;
                this.f77958b = false;
            }
        }

        /* JADX INFO: renamed from: a */
        public void m86150a(a aVar) {
            synchronized (this.f77954a) {
                this.f77954a.add(aVar);
            }
        }

        /* JADX INFO: renamed from: a */
        public void m86151a(c cVar, int i, int i2, String str, String str2) {
            boolean z;
            synchronized (this.f77954a) {
                try {
                    Iterator<a> it = this.f77954a.iterator();
                    while (it.hasNext()) {
                        it.next().mo85075a(this.f77951a, cVar, i2);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            c cVar2 = this.f77951a;
            if (cVar2 != cVar) {
                AbstractC24090b.m83710a(String.format("update the client %7$s status. %1$s->%2$s %3$s %4$s %5$s %6$s", cVar2, cVar, m86146a(i), AbstractC24467ba.m86156a(i2), str, str2, this.f77963g));
                this.f77951a = cVar;
            }
            if (this.f77952a == null) {
                AbstractC24090b.m83718d("status changed while the client dispatcher is missing");
                return;
            }
            if (cVar == c.binding) {
                return;
            }
            int i3 = (this.f77956b == null || !(z = this.f77958b)) ? 0 : (this.f77947a == null || !z) ? 10100 : 1000;
            this.f77949a.m85929b(this.f77950a);
            if (m86154b(i, i2, str2)) {
                m86148a(i, i2, str, str2);
            } else {
                this.f77949a.m85910a(this.f77950a.m86155a(i, i2, str, str2), i3);
            }
        }

        /* JADX INFO: renamed from: a */
        public final boolean m86152a(int i, int i2, String str) {
            boolean z;
            StringBuilder sb;
            String str2;
            c cVar = this.f77956b;
            if (cVar == null || !(z = this.f77958b)) {
                return true;
            }
            if (cVar == this.f77951a) {
                sb = new StringBuilder();
                str2 = " status recovered, don't notify client:";
            } else {
                if (this.f77947a != null && z) {
                    AbstractC24090b.m83716b("Peer alive notify status to client:" + this.f77963g);
                    return true;
                }
                sb = new StringBuilder();
                str2 = "peer died, ignore notify ";
            }
            sb.append(str2);
            sb.append(this.f77963g);
            AbstractC24090b.m83716b(sb.toString());
            return false;
        }

        /* JADX INFO: renamed from: b */
        public void m86153b(a aVar) {
            synchronized (this.f77954a) {
                this.f77954a.remove(aVar);
            }
        }

        /* JADX INFO: renamed from: b */
        public final boolean m86154b(int i, int i2, String str) {
            if (i == 1) {
                return (this.f77951a == c.binded || !this.f77949a.m85935c() || i2 == 21 || (i2 == 7 && "wait".equals(str))) ? false : true;
            }
            if (i == 2) {
                return this.f77949a.m85935c();
            }
            if (i != 3) {
                return false;
            }
            return !"wait".equals(str);
        }
    }

    /* JADX INFO: renamed from: com.xiaomi.push.service.aw$c */
    public enum c {
        unbind,
        binding,
        binded
    }

    /* JADX INFO: renamed from: a */
    public static synchronized C24462aw m86124a() {
        try {
            if (f77941a == null) {
                f77941a = new C24462aw();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f77941a;
    }

    /* JADX INFO: renamed from: a */
    public synchronized int m86125a() {
        return this.f77943a.size();
    }

    /* JADX INFO: renamed from: a */
    public synchronized b m86126a(String str, String str2) {
        HashMap<String, b> map = this.f77943a.get(str);
        if (map == null) {
            return null;
        }
        return map.get(m86127a(str2));
    }

    /* JADX INFO: renamed from: a */
    public final String m86127a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int iIndexOf = str.indexOf(DinamicConstant.DINAMIC_PREFIX_AT);
        return iIndexOf > 0 ? str.substring(0, iIndexOf) : str;
    }

    /* JADX INFO: renamed from: a */
    public synchronized ArrayList<b> m86128a() {
        ArrayList<b> arrayList;
        arrayList = new ArrayList<>();
        Iterator<HashMap<String, b>> it = this.f77943a.values().iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().values());
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public synchronized Collection<b> m86129a(String str) {
        if (this.f77943a.containsKey(str)) {
            return ((HashMap) this.f77943a.get(str).clone()).values();
        }
        return new ArrayList();
    }

    /* JADX INFO: renamed from: a */
    public synchronized List<String> m86130a(String str) {
        ArrayList arrayList;
        arrayList = new ArrayList();
        Iterator<HashMap<String, b>> it = this.f77943a.values().iterator();
        while (it.hasNext()) {
            for (b bVar : it.next().values()) {
                if (str.equals(bVar.f77953a)) {
                    arrayList.add(bVar.f77963g);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86131a() {
        try {
            Iterator<b> it = m86128a().iterator();
            while (it.hasNext()) {
                it.next().m86147a();
            }
            this.f77943a.clear();
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86132a(Context context) {
        Iterator<HashMap<String, b>> it = this.f77943a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().m86151a(c.unbind, 1, 3, (String) null, (String) null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86133a(Context context, int i) {
        Iterator<HashMap<String, b>> it = this.f77943a.values().iterator();
        while (it.hasNext()) {
            Iterator<b> it2 = it.next().values().iterator();
            while (it2.hasNext()) {
                it2.next().m86151a(c.unbind, 2, i, (String) null, (String) null);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86134a(a aVar) {
        this.f77942a.add(aVar);
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86135a(b bVar) {
        try {
            HashMap<String, b> map = this.f77943a.get(bVar.f77963g);
            if (map == null) {
                map = new HashMap<>();
                this.f77943a.put(bVar.f77963g, map);
            }
            map.put(m86127a(bVar.f77957b), bVar);
            Iterator<a> it = this.f77942a.iterator();
            while (it.hasNext()) {
                it.next().mo86139a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86136a(String str) {
        try {
            HashMap<String, b> map = this.f77943a.get(str);
            if (map != null) {
                Iterator<b> it = map.values().iterator();
                while (it.hasNext()) {
                    it.next().m86147a();
                }
                map.clear();
                this.f77943a.remove(str);
            }
            Iterator<a> it2 = this.f77942a.iterator();
            while (it2.hasNext()) {
                it2.next().mo86139a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m86137a(String str, String str2) {
        try {
            HashMap<String, b> map = this.f77943a.get(str);
            if (map != null) {
                b bVar = map.get(m86127a(str2));
                if (bVar != null) {
                    bVar.m86147a();
                }
                map.remove(m86127a(str2));
                if (map.isEmpty()) {
                    this.f77943a.remove(str);
                }
            }
            Iterator<a> it = this.f77942a.iterator();
            while (it.hasNext()) {
                it.next().mo86139a();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m86138b() {
        this.f77942a.clear();
    }
}
