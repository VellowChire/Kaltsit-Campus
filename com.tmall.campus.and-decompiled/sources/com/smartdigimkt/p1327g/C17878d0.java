package com.smartdigimkt.p1327g;

import android.text.TextUtils;
import android.util.Pair;
import com.smartdigimkt.p1333h.AbstractC17999c;
import com.smartdigimkt.p1333h.RejectedExecutionHandlerC17998b;
import com.smartdigimkt.p1333h.ThreadFactoryC17997a;
import com.smartdigimkt.p1351k.C18118a;
import com.smartdigimkt.p1442y4.AbstractC19244h;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.smartdigimkt.g.d0 */
/* JADX INFO: loaded from: classes6.dex */
public final class C17878d0 extends AbstractC17873b {

    /* JADX INFO: renamed from: g */
    public static final /* synthetic */ int f66094g = 0;

    /* JADX INFO: renamed from: c */
    public final C17900z f66095c;

    /* JADX INFO: renamed from: d */
    public InterfaceC17871a f66096d;

    /* JADX INFO: renamed from: e */
    public long f66097e;

    /* JADX INFO: renamed from: f */
    public final C17889o f66098f;

    public C17878d0(C17889o c17889o, C17892r c17892r) {
        ConcurrentHashMap concurrentHashMap;
        super(c17892r);
        this.f66098f = c17889o;
        if (c17889o != null) {
            String str = this.f66084b;
            Pair pair = (TextUtils.isEmpty(str) || (concurrentHashMap = c17889o.f66124d) == null) ? null : (Pair) concurrentHashMap.get(str);
            if (pair != null) {
                c17892r.f66145h = ((Integer) pair.first).intValue();
                c17892r.f66163z = ((Boolean) pair.second).booleanValue();
            }
        }
        C17900z c17900z = new C17900z();
        c17900z.f66189a = c17892r.f66139b;
        c17900z.f66190b = c17892r.f66153p ? AbstractC19244h.m78292p() : "";
        c17900z.f66194f = c17892r.f66145h;
        c17900z.f66192d = c17892r.m76858b();
        c17900z.f66193e = c17892r.f66161x;
        c17900z.f66196h = 20971520;
        c17900z.f66191c = c17892r.m76856a();
        c17900z.f66198j = new C17876c0(this);
        if (AbstractC17999c.f66558a == null) {
            AbstractC17999c.f66558a = new ThreadPoolExecutor(0, 6, 60L, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactoryC17997a(), new RejectedExecutionHandlerC17998b());
        }
        c17900z.f66199k = AbstractC17999c.f66558a;
        c17900z.f66195g = 60000L;
        this.f66095c = c17900z;
    }

    /* JADX INFO: renamed from: a */
    public final void m76845a(C18118a c18118a) {
        this.f66096d = c18118a;
        C17900z c17900z = this.f66095c;
        if (TextUtils.isEmpty(c17900z.f66189a) || TextUtils.isEmpty(c17900z.f66191c) || c17900z.f66199k == null) {
            c17900z.m76869a(3, "url, filePath or executorService can not be empty. url: " + c17900z.f66189a + " filePath: " + c17900z.f66191c + " executorService: " + c17900z.f66199k);
            return;
        }
        int i = c17900z.f66197i;
        if (i == 2 || i == 3) {
            return;
        }
        c17900z.f66197i = 2;
        C17876c0 c17876c0 = c17900z.f66198j;
        if (c17876c0 != null) {
            c17876c0.m76843a(2);
        }
        c17900z.f66200l = new C17899y(c17900z);
        c17900z.f66199k.execute(new C17893s(c17900z));
    }
}
