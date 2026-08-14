package com.byazt.p697uf;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.byazt.p295cb.C7321l;
import com.byazt.p360f.C7735t;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p697uf.InterfaceC10205t;
import com.kuaishou.weapon.p887p0.C13009t;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.uf.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 498, 16})
public class C10206vf {

    /* JADX INFO: renamed from: dt */
    public static String f46149dt = "";

    /* JADX INFO: renamed from: i */
    public static String f46150i = "";

    /* JADX INFO: renamed from: mj */
    public static volatile C10206vf f46151mj = null;

    /* JADX INFO: renamed from: w */
    public static String f46152w = "";

    /* JADX INFO: renamed from: vf */
    public InterfaceC10205t f46160vf;

    /* JADX INFO: renamed from: z */
    public Context f46162z;

    /* JADX INFO: renamed from: y */
    public boolean f46161y = true;

    /* JADX INFO: renamed from: g */
    public boolean f46155g = false;

    /* JADX INFO: renamed from: fo */
    public volatile boolean f46154fo = false;

    /* JADX INFO: renamed from: l */
    public final List<Pair<C10203a, InterfaceC10204dt>> f46158l = new ArrayList();

    /* JADX INFO: renamed from: a */
    public final List<Object> f46153a = new ArrayList();

    /* JADX INFO: renamed from: ju */
    public final ServiceConnection f46157ju = new ServiceConnection() { // from class: com.byazt.uf.vf.1
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (C10206vf.this.f46159t) {
                try {
                    C10206vf.this.m49845vf(false);
                    C10206vf.this.f46160vf = InterfaceC10205t.vf.m49836vf(iBinder);
                    C10206vf.this.m49842t();
                    Iterator<Object> it = C10206vf.this.f46153a.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (C10206vf.this.f46159t) {
                try {
                    C10206vf.this.m49845vf(false);
                    C10206vf c10206vf = C10206vf.this;
                    c10206vf.f46160vf = null;
                    Iterator<Object> it = c10206vf.f46153a.iterator();
                    while (it.hasNext()) {
                        it.next();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    };

    /* JADX INFO: renamed from: h */
    public String f46156h = "";

    /* JADX INFO: renamed from: t */
    public final Object f46159t = new Object();

    private C10206vf() {
    }

    /* JADX INFO: renamed from: vf */
    public static C10206vf m49839vf() {
        if (f46151mj == null) {
            synchronized (C10206vf.class) {
                try {
                    if (f46151mj == null) {
                        f46151mj = new C10206vf();
                    }
                } finally {
                }
            }
        }
        return f46151mj;
    }

    /* JADX INFO: renamed from: vf */
    public boolean m49846vf(Context context, boolean z) {
        if (TextUtils.isEmpty(f46149dt)) {
            JSONObject jSONObjectM30801g = C7321l.m30801g();
            String strOptString = jSONObjectM30801g.optString("s");
            f46149dt = C7735t.m33802vf(jSONObjectM30801g.optString("q"), strOptString);
            f46150i = C7735t.m33802vf(jSONObjectM30801g.optString(C13009t.f54748i), strOptString);
            f46152w = C7735t.m33802vf(jSONObjectM30801g.optString("w"), strOptString);
        }
        this.f46155g = z;
        if (context == null) {
            return true;
        }
        this.f46162z = context.getApplicationContext();
        if (TextUtils.isEmpty(f46152w)) {
            f46152w = this.f46162z.getPackageName();
        }
        if (this.f46160vf != null || m49841dt()) {
            return true;
        }
        return this.f46162z.bindService(m49843vf(context), this.f46157ju, 33);
    }

    /* JADX INFO: renamed from: a */
    public void m49840a() {
        if (this.f46160vf != null) {
            this.f46162z.unbindService(this.f46157ju);
            this.f46160vf = null;
        }
        this.f46153a.clear();
        this.f46158l.clear();
    }

    /* JADX INFO: renamed from: vf */
    public Intent m49843vf(Context context) {
        Intent intent = new Intent();
        intent.setAction(f46149dt);
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            return null;
        }
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            if (f46150i.equals(str)) {
                ComponentName componentName = new ComponentName(str, str2);
                Intent intent2 = new Intent(intent);
                intent2.setComponent(componentName);
                return intent2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    public void m49844vf(C10203a c10203a, InterfaceC10204dt interfaceC10204dt) {
        synchronized (this.f46159t) {
            try {
                c10203a.f46141i = f46152w;
                if (TextUtils.isEmpty(c10203a.f46144w)) {
                    c10203a.f46144w = this.f46156h;
                }
                InterfaceC10205t interfaceC10205t = this.f46160vf;
                if (interfaceC10205t != null) {
                    try {
                        interfaceC10205t.mo49835vf(c10203a, interfaceC10204dt);
                    } catch (RemoteException e) {
                        C8826qa.m41139vf(e);
                    }
                } else if (m49841dt() || m49846vf(this.f46162z, this.f46155g)) {
                    this.f46158l.add(Pair.create(c10203a, interfaceC10204dt));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void m49842t() {
        for (Pair<C10203a, InterfaceC10204dt> pair : this.f46158l) {
            try {
                this.f46160vf.mo49835vf((C10203a) pair.first, (InterfaceC10204dt) pair.second);
            } catch (RemoteException e) {
                C8826qa.m41139vf(e);
            }
        }
        this.f46158l.clear();
    }

    /* JADX INFO: renamed from: dt */
    public boolean m49841dt() {
        return this.f46154fo;
    }

    /* JADX INFO: renamed from: vf */
    public void m49845vf(boolean z) {
        this.f46154fo = z;
    }
}
