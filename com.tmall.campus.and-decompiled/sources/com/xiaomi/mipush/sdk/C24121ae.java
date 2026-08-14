package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.xiaomi.mipush.sdk.ae */
/* JADX INFO: loaded from: classes8.dex */
public class C24121ae {

    /* JADX INFO: renamed from: a */
    public static volatile C24121ae f75933a;

    /* JADX INFO: renamed from: a */
    public Context f75934a;

    /* JADX INFO: renamed from: a */
    public List<C24159w> f75935a = new ArrayList();

    public C24121ae(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f75934a = applicationContext;
        if (applicationContext == null) {
            this.f75934a = context;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C24121ae m83825a(Context context) {
        if (f75933a == null) {
            synchronized (C24121ae.class) {
                try {
                    if (f75933a == null) {
                        f75933a = new C24121ae(context);
                    }
                } finally {
                }
            }
        }
        return f75933a;
    }

    /* JADX INFO: renamed from: a */
    public int m83826a(String str) {
        synchronized (this.f75935a) {
            try {
                C24159w c24159w = new C24159w();
                c24159w.f76030a = str;
                if (this.f75935a.contains(c24159w)) {
                    for (C24159w c24159w2 : this.f75935a) {
                        if (c24159w2.equals(c24159w)) {
                            return c24159w2.f76029a;
                        }
                    }
                }
                return 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public synchronized String m83827a(EnumC24135at enumC24135at) {
        return this.f75934a.getSharedPreferences("mipush_extra", 0).getString(enumC24135at.name(), "");
    }

    /* JADX INFO: renamed from: a */
    public synchronized void m83828a(EnumC24135at enumC24135at, String str) {
        SharedPreferences sharedPreferences = this.f75934a.getSharedPreferences("mipush_extra", 0);
        sharedPreferences.edit().putString(enumC24135at.name(), str).commit();
    }

    /* JADX INFO: renamed from: a */
    public void m83829a(String str) {
        synchronized (this.f75935a) {
            try {
                C24159w c24159w = new C24159w();
                c24159w.f76029a = 0;
                c24159w.f76030a = str;
                if (this.f75935a.contains(c24159w)) {
                    this.f75935a.remove(c24159w);
                }
                this.f75935a.add(c24159w);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public boolean m83830a(String str) {
        synchronized (this.f75935a) {
            try {
                C24159w c24159w = new C24159w();
                c24159w.f76030a = str;
                return this.f75935a.contains(c24159w);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public void m83831b(String str) {
        synchronized (this.f75935a) {
            try {
                C24159w c24159w = new C24159w();
                c24159w.f76030a = str;
                if (this.f75935a.contains(c24159w)) {
                    Iterator<C24159w> it = this.f75935a.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C24159w next = it.next();
                        if (c24159w.equals(next)) {
                            c24159w = next;
                            break;
                        }
                    }
                }
                c24159w.f76029a++;
                this.f75935a.remove(c24159w);
                this.f75935a.add(c24159w);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m83832c(String str) {
        synchronized (this.f75935a) {
            try {
                C24159w c24159w = new C24159w();
                c24159w.f76030a = str;
                if (this.f75935a.contains(c24159w)) {
                    this.f75935a.remove(c24159w);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
