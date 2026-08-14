package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;
import com.xiaomi.push.C24166ac;
import com.xiaomi.push.C24332gn;
import com.xiaomi.push.C24414l;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class ServiceClient {

    /* JADX INFO: renamed from: a */
    public static ServiceClient f77809a;

    /* JADX INFO: renamed from: a */
    public Context f77811a;

    /* JADX INFO: renamed from: a */
    public boolean f77814a;

    /* JADX INFO: renamed from: b */
    public Messenger f77815b;

    /* JADX INFO: renamed from: b */
    public static String f77810b = C24332gn.m85049a(5) + "-";

    /* JADX INFO: renamed from: a */
    public static long f77808a = 0;

    /* JADX INFO: renamed from: a */
    public Messenger f77812a = null;

    /* JADX INFO: renamed from: a */
    public List<Message> f77813a = new ArrayList();

    /* JADX INFO: renamed from: b */
    public boolean f77816b = false;

    public ServiceClient(Context context) {
        this.f77814a = false;
        this.f77811a = context.getApplicationContext();
        if (m85881a()) {
            AbstractC24090b.m83717c("use miui push service");
            this.f77814a = true;
        }
    }

    public static ServiceClient getInstance(Context context) {
        if (f77809a == null) {
            f77809a = new ServiceClient(context);
        }
        return f77809a;
    }

    /* JADX INFO: renamed from: a */
    public final Message m85879a(Intent intent) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 17;
        messageObtain.obj = intent;
        return messageObtain;
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m85880a(Intent intent) {
        try {
            if (this.f77816b) {
                Message messageM85879a = m85879a(intent);
                if (this.f77813a.size() >= 50) {
                    this.f77813a.remove(0);
                }
                this.f77813a.add(messageM85879a);
                return;
            }
            if (this.f77815b == null) {
                this.f77811a.bindService(intent, new ServiceConnectionC24477bk(this), 1);
                this.f77816b = true;
                this.f77813a.clear();
                this.f77813a.add(m85879a(intent));
            } else {
                try {
                    this.f77815b.send(m85879a(intent));
                } catch (RemoteException unused) {
                    this.f77815b = null;
                    this.f77816b = false;
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m85881a() {
        if (C24166ac.f76045e) {
            return false;
        }
        try {
            PackageInfo packageInfo = this.f77811a.getPackageManager().getPackageInfo("com.xiaomi.xmsf", 4);
            if (packageInfo == null) {
                return false;
            }
            return packageInfo.versionCode >= 104;
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean startServiceSafely(Intent intent) {
        try {
            if (C24414l.m85850a()) {
                this.f77811a.startService(intent);
                return true;
            }
            m85880a(intent);
            return true;
        } catch (Exception e) {
            AbstractC24090b.m83713a(e);
            return false;
        }
    }
}
