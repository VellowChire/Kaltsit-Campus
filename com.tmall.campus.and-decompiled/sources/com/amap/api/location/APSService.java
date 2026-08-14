package com.amap.api.location;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.amap.api.col.p0933l.C3938f;
import com.anythink.core.common.p183r.C5084g;
import com.anythink.core.p215e.C5271j;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.baidu.mobads.sdk.api.IAdInterListener;
import com.p1574uc.webview.export.media.MessageID;

/* JADX INFO: loaded from: classes2.dex */
public class APSService extends Service {

    /* JADX INFO: renamed from: a */
    C3938f f9147a;

    /* JADX INFO: renamed from: b */
    int f9148b = 0;

    /* JADX INFO: renamed from: c */
    boolean f9149c = false;

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        try {
            return this.f9147a.m4230a(intent);
        } catch (Throwable th) {
            C5628b.m17647a(th, "APSService", "onBind");
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m6815a(Context context) {
        try {
            if (this.f9147a == null) {
                this.f9147a = new C3938f(context);
            }
            this.f9147a.m4231a();
        } catch (Throwable th) {
            C5628b.m17647a(th, "APSService", "onCreate");
        }
        super.onCreate();
    }

    @Override // android.app.Service
    public void onCreate() {
        m6815a(this);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int i3;
        if (intent != null) {
            try {
                int intExtra = intent.getIntExtra(C5084g.f16817a, 0);
                if (intExtra == 1) {
                    int intExtra2 = intent.getIntExtra("i", 0);
                    Notification notification = (Notification) intent.getParcelableExtra(IAdInterListener.AdReqParam.HEIGHT);
                    if (intExtra2 != 0 && notification != null) {
                        startForeground(intExtra2, notification);
                        this.f9149c = true;
                        this.f9148b++;
                    }
                } else if (intExtra == 2) {
                    if (intent.getBooleanExtra(C5271j.f18472a, true) && (i3 = this.f9148b) > 0) {
                        this.f9148b = i3 - 1;
                    }
                    if (this.f9148b <= 0) {
                        stopForeground(true);
                        this.f9149c = false;
                    } else {
                        stopForeground(false);
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    @Override // android.app.Service
    public void onDestroy() {
        try {
            this.f9147a.m4232b();
            if (this.f9149c) {
                stopForeground(true);
            }
        } catch (Throwable th) {
            C5628b.m17647a(th, "APSService", MessageID.onDestroy);
        }
        super.onDestroy();
    }
}
