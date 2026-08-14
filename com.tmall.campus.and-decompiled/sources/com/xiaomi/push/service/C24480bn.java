package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import com.kuaishou.weapon.p887p0.C12930bg;
import com.xiaomi.push.C24170ag;
import com.xiaomi.push.C24173aj;
import com.xiaomi.push.C24198bh;
import com.xiaomi.push.C24421r;
import java.util.concurrent.ConcurrentHashMap;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: renamed from: com.xiaomi.push.service.bn */
/* JADX INFO: loaded from: classes8.dex */
public final class C24480bn implements InterfaceC24450aj {

    /* JADX INFO: renamed from: a */
    public static volatile C24480bn f78048a;

    /* JADX INFO: renamed from: a */
    public long f78049a;

    /* JADX INFO: renamed from: a */
    public Context f78050a;

    /* JADX INFO: renamed from: a */
    public SharedPreferences f78051a;

    /* JADX INFO: renamed from: a */
    public volatile boolean f78053a = false;

    /* JADX INFO: renamed from: a */
    public ConcurrentHashMap<String, a> f78052a = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: com.xiaomi.push.service.bn$a */
    public static abstract class a implements Runnable {

        /* JADX INFO: renamed from: a */
        public long f78054a;

        /* JADX INFO: renamed from: a */
        public String f78055a;

        public a(String str, long j) {
            this.f78055a = str;
            this.f78054a = j;
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo85958a(C24480bn c24480bn);

        @Override // java.lang.Runnable
        public void run() {
            if (C24480bn.f78048a != null) {
                Context context = C24480bn.f78048a.f78050a;
                if (C24198bh.m84155d(context)) {
                    if (System.currentTimeMillis() - C24480bn.f78048a.f78051a.getLong(":ts-" + this.f78055a, 0L) > this.f78054a || C24170ag.m84023a(context)) {
                        C24421r.m85873a(C24480bn.f78048a.f78051a.edit().putLong(":ts-" + this.f78055a, System.currentTimeMillis()));
                        mo85958a(C24480bn.f78048a);
                    }
                }
            }
        }
    }

    public C24480bn(Context context) {
        this.f78050a = context.getApplicationContext();
        this.f78051a = context.getSharedPreferences("sync", 0);
    }

    /* JADX INFO: renamed from: a */
    public static C24480bn m86197a(Context context) {
        if (f78048a == null) {
            synchronized (C24480bn.class) {
                try {
                    if (f78048a == null) {
                        f78048a = new C24480bn(context);
                    }
                } finally {
                }
            }
        }
        return f78048a;
    }

    /* JADX INFO: renamed from: a */
    public String m86200a(String str, String str2) {
        return this.f78051a.getString(str + SymbolExpUtil.SYMBOL_COLON + str2, "");
    }

    @Override // com.xiaomi.push.service.InterfaceC24450aj
    /* JADX INFO: renamed from: a */
    public void mo86023a() {
        if (this.f78053a) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f78049a < C12930bg.f54279s) {
            return;
        }
        this.f78049a = jCurrentTimeMillis;
        this.f78053a = true;
        C24173aj.m84029a(this.f78050a).m84035a(new RunnableC24481bo(this), (int) (Math.random() * 10.0d));
    }

    /* JADX INFO: renamed from: a */
    public void m86201a(a aVar) {
        if (this.f78052a.putIfAbsent(aVar.f78055a, aVar) == null) {
            C24173aj.m84029a(this.f78050a).m84035a(aVar, ((int) (Math.random() * 30.0d)) + 10);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m86202a(String str, String str2, String str3) {
        C24421r.m85873a(f78048a.f78051a.edit().putString(str + SymbolExpUtil.SYMBOL_COLON + str2, str3));
    }
}
