package com.xiaomi.mipush.sdk;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.os.Handler;
import android.view.Window;
import android.view.WindowManager;
import com.alipay.sdk.p048m.p087u.C3774b;
import com.google.android.material.badge.BadgeDrawable;
import com.xiaomi.channel.commonutils.logger.AbstractC24090b;

/* JADX INFO: loaded from: classes8.dex */
public final class NotificationClickedActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public BroadcastReceiver f75923a;

    /* JADX INFO: renamed from: a */
    public Handler f75924a;

    /* JADX INFO: renamed from: a */
    public final void m83803a(Intent intent) {
        if (intent != null) {
            try {
                Intent intent2 = (Intent) intent.getParcelableExtra("mipush_serviceIntent");
                if (intent2 != null) {
                    intent2.putExtra("is_clicked_activity_call", true);
                    AbstractC24090b.m83716b("clicked activity start service.");
                    startService(intent2);
                }
            } catch (Exception e) {
                AbstractC24090b.m83713a(e);
            }
        }
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.height = 1;
        attributes.width = 1;
        attributes.gravity = BadgeDrawable.TOP_START;
        window.setAttributes(attributes);
        Handler handler = new Handler();
        this.f75924a = handler;
        handler.postDelayed(new RunnableC24118ab(this), C3774b.f5560a);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_clicked_activity_finish");
        C24119ac c24119ac = new C24119ac(this);
        this.f75923a = c24119ac;
        try {
            registerReceiver(c24119ac, intentFilter, C24140d.m83955a(this), null);
        } catch (Exception unused) {
        }
        m83803a(getIntent());
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f75924a.removeCallbacksAndMessages(null);
        try {
            unregisterReceiver(this.f75923a);
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m83803a(intent);
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
    }
}
