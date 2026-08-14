package com.byazt.p532mx;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.byazt.p317d.C7467vf;
import com.byazt.p425hx.C8187vf;
import com.byazt.p453j.DownloadNotificationService;
import com.byazt.p495l.C8763vf;
import com.byazt.p505ln.C8826qa;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 69, 1028})
public class DownloadReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: vf */
    public static final String f40012vf = "DownloadReceiver";

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            return;
        }
        if (action.equals("android.net.conn.CONNECTIVITY_CHANGE")) {
            if (C8763vf.m40744vf()) {
                C8763vf.m40742vf(f40012vf, "Received broadcast intent for android.net.conn.CONNECTIVITY_CHANGE");
            }
            m42118vf(context, action);
        } else if (action.equals("android.intent.action.MEDIA_UNMOUNTED") || action.equals("android.intent.action.MEDIA_REMOVED") || action.equals("android.intent.action.MEDIA_BAD_REMOVAL") || action.equals("android.intent.action.MEDIA_EJECT")) {
            m42117a(context, action);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m42118vf(final Context context, final String str) {
        if (C9018t.m42299xj()) {
            C9018t.m42269vf(new Runnable() { // from class: com.byazt.mx.DownloadReceiver.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Intent intent = new Intent(context, (Class<?>) DownloadNotificationService.class);
                        intent.setAction(str);
                        if (C8187vf.m37100t().m37110a("enable_target_34") > 0) {
                            C7467vf.m31853vf().m31859vf(intent);
                        } else {
                            context.startService(intent);
                        }
                    } catch (Throwable th) {
                        C8826qa.m41139vf(th);
                    }
                }
            }, 2000L, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m42117a(final Context context, final String str) {
        C9018t.m42290vf(new Runnable() { // from class: com.byazt.mx.DownloadReceiver.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Intent intent = new Intent(context, (Class<?>) DownloadNotificationService.class);
                    intent.setAction(str);
                    if (C8187vf.m37100t().m37110a("enable_target_34") > 0) {
                        C7467vf.m31853vf().m31859vf(intent);
                    } else {
                        context.startService(intent);
                    }
                } catch (Throwable th) {
                    C8826qa.m41139vf(th);
                }
            }
        });
    }
}
