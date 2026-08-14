package com.smartdigimkt.dlopt.common.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.smartdigimkt.p1321f.C17839u;
import com.smartdigimkt.p1327g.C17878d0;
import com.smartdigimkt.p1327g.C17892r;
import com.smartdigimkt.p1339i.C18030i;
import com.smartdigimkt.p1339i.RunnableC18029h;
import com.smartdigimkt.p1351k.BinderC18119b;
import com.smartdigimkt.p1351k.C18118a;
import com.smartdigimkt.p1435x3.C19202e;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class ApkDownloadService extends Service {

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f65619b = 0;

    /* JADX INFO: renamed from: a */
    public final HashMap f65620a = new HashMap();

    /* JADX INFO: renamed from: a */
    public final void m76631a(String str) {
        try {
            C17839u c17839uM76803a = C17839u.m76803a(getApplicationContext());
            C17892r c17892r = (C17892r) c17839uM76803a.f65986c.get(str);
            if (c17892r == null) {
                return;
            }
            C17878d0 c17878d0 = new C17878d0(c17839uM76803a.f65998o, c17892r);
            c17878d0.m76845a(new C18118a(this, c17839uM76803a));
            this.f65620a.put(str, c17878d0);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        if (intent != null) {
            m76631a(intent.getStringExtra("extra_unique_id"));
        }
        return new BinderC18119b(this);
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        C18030i c18030iM77030a = C18030i.m77030a(getApplicationContext());
        c18030iM77030a.getClass();
        C19202e.m78157a().m78162a(new RunnableC18029h(c18030iM77030a));
        super.onTaskRemoved(intent);
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        return super.onUnbind(intent);
    }
}
