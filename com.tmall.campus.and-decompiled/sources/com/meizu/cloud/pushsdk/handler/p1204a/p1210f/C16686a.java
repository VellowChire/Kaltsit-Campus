package com.meizu.cloud.pushsdk.handler.p1204a.p1210f;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.text.TextUtils;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MessageV3;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSetting;
import com.meizu.cloud.pushsdk.notification.model.AdvanceSettingEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.meizu.cloud.pushsdk.handler.a.f.a */
/* JADX INFO: loaded from: classes5.dex */
public class C16686a {

    /* JADX INFO: renamed from: a */
    public Context f62080a;

    /* JADX INFO: renamed from: b */
    public List<Intent> f62081b;

    /* JADX INFO: renamed from: c */
    public BroadcastReceiver f62082c;

    public C16686a(Context context) {
        this.f62080a = context.getApplicationContext();
        m73112b();
    }

    /* JADX INFO: renamed from: a */
    public final void m73109a() {
        List<Intent> list = this.f62081b;
        if (list == null || list.size() == 0) {
            return;
        }
        int size = this.f62081b.size();
        Iterator<Intent> it = this.f62081b.iterator();
        int i = 0;
        while (it.hasNext()) {
            Intent next = it.next();
            if (i != size - 1) {
                try {
                    m73110a(next);
                } catch (Exception e) {
                    DebugLogger.m72305e("BrightNotification", "send bright notification error " + e.getMessage());
                }
            }
            DebugLogger.m72304d("BrightNotification", "start bright notification service " + next);
            this.f62080a.startService(next);
            it.remove();
            i++;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m73110a(Intent intent) {
        MessageV3 messageV3 = (MessageV3) intent.getParcelableExtra(PushConstants.EXTRA_APP_PUSH_BRIGHT_NOTIFICATION_MESSAGE);
        if (messageV3 == null) {
            return;
        }
        AdvanceSetting advanceSetting = messageV3.getAdvanceSetting();
        AdvanceSettingEx advanceSettingEx = messageV3.getAdvanceSettingEx();
        if (advanceSetting == null || advanceSettingEx == null) {
            return;
        }
        advanceSettingEx.setSoundTitle(null);
        advanceSetting.getNotifyType().setSound(false);
        advanceSetting.getNotifyType().setLights(false);
        advanceSetting.getNotifyType().setVibrate(false);
    }

    /* JADX INFO: renamed from: a */
    public void m73111a(Intent intent, String str) {
        if (intent == null || TextUtils.isEmpty(str)) {
            return;
        }
        List<Intent> list = this.f62081b;
        if (list != null) {
            Iterator<Intent> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Intent next = it.next();
                MessageV3 messageV3 = (MessageV3) next.getParcelableExtra(PushConstants.EXTRA_APP_PUSH_BRIGHT_NOTIFICATION_MESSAGE);
                if (messageV3 != null && messageV3.getUploadDataPackageName() != null && str.equalsIgnoreCase(messageV3.getUploadDataPackageName())) {
                    this.f62081b.remove(next);
                    break;
                }
            }
        } else {
            this.f62081b = new ArrayList();
        }
        this.f62081b.add(intent);
        DebugLogger.m72304d("BrightNotification", "add bright notification intent, intent list: " + this.f62081b);
    }

    /* JADX INFO: renamed from: b */
    public final void m73112b() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.USER_PRESENT");
        if (this.f62082c == null) {
            this.f62082c = new BroadcastReceiver() { // from class: com.meizu.cloud.pushsdk.handler.a.f.a.1
                @Override // android.content.BroadcastReceiver
                public void onReceive(Context context, Intent intent) {
                    if ("android.intent.action.USER_PRESENT".equalsIgnoreCase(intent.getAction())) {
                        C16686a.this.m73109a();
                    }
                }
            };
        }
        this.f62080a.registerReceiver(this.f62082c, intentFilter);
    }
}
