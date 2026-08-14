package com.huawei.hms.push;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: renamed from: com.huawei.hms.push.p */
/* JADX INFO: compiled from: PushSelfShowThread.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12714p extends Thread {

    /* JADX INFO: renamed from: a */
    public Context f53594a;

    /* JADX INFO: renamed from: b */
    public C12709k f53595b;

    public C12714p(Context context, C12709k c12709k) {
        this.f53594a = context;
        this.f53595b = c12709k;
    }

    /* JADX INFO: renamed from: a */
    public static Intent m57260a(Context context, C12709k c12709k) {
        if (c12709k == null) {
            return null;
        }
        Intent intentM57272b = C12715q.m57272b(context, c12709k.m57208d());
        if (c12709k.m57226n() == null) {
            if (c12709k.m57200a() != null) {
                Intent intent = new Intent(c12709k.m57200a());
                if (C12715q.m57265a(context, c12709k.m57208d(), intent).booleanValue()) {
                    intentM57272b = intent;
                }
            }
            intentM57272b.setPackage(c12709k.m57208d());
            return intentM57272b;
        }
        try {
            Intent uri = Intent.parseUri(c12709k.m57226n(), 0);
            uri.setSelector(null);
            StringBuilder sb = new StringBuilder();
            sb.append("Intent.parseUri(msg.intentUri, 0), action:");
            sb.append(uri.getAction());
            HMSLog.m57334d("PushSelfShowLog", sb.toString());
            return C12715q.m57265a(context, c12709k.m57208d(), uri).booleanValue() ? uri : intentM57272b;
        } catch (Exception e) {
            HMSLog.m57340w("PushSelfShowLog", "intentUri error," + e.toString());
            return intentM57272b;
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m57262b(Context context) {
        if ("cosa".equals(this.f53595b.m57218i())) {
            return m57261a(context);
        }
        return true;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        HMSLog.m57339i("PushSelfShowLog", "enter run()");
        try {
            if (!m57262b(this.f53594a) || m57263b(this.f53594a, this.f53595b)) {
                return;
            }
            C12713o.m57250a(this.f53594a, this.f53595b);
        } catch (Exception e) {
            HMSLog.m57337e("PushSelfShowLog", e.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m57263b(Context context, C12709k c12709k) {
        if (!"cosa".equals(c12709k.m57218i()) || m57260a(context, c12709k) != null) {
            return false;
        }
        HMSLog.m57334d("PushSelfShowLog", "launchCosaApp,intent == null");
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m57261a(Context context) {
        return C12715q.m57273c(context, this.f53595b.m57208d());
    }
}
