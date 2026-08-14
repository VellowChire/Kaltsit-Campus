package com.xiaomi.push;

import android.content.Context;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24224ch;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: com.xiaomi.push.ca */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24218ca implements Runnable {

    /* JADX INFO: renamed from: a */
    public String f76193a;

    /* JADX INFO: renamed from: a */
    public WeakReference<Context> f76194a;

    public RunnableC24218ca(String str, WeakReference<Context> weakReference) {
        this.f76193a = str;
        this.f76194a = weakReference;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        WeakReference<Context> weakReference = this.f76194a;
        if (weakReference == null || (context = weakReference.get()) == null) {
            return;
        }
        if (C24228cn.m84306a(this.f76193a) <= C24216bz.f76187a) {
            AbstractC24090b.m83716b("=====> do not need clean db");
            return;
        }
        C24221cd c24221cdM84291a = C24221cd.m84291a(this.f76193a);
        C24220cc c24220ccM84287a = C24220cc.m84287a(this.f76193a);
        c24221cdM84291a.m84303a(c24220ccM84287a);
        c24220ccM84287a.m84303a(C24219cb.m84284a(context, this.f76193a, 1000));
        C24224ch.m84294a(context).m84297a((C24224ch.a) c24221cdM84291a);
    }
}
