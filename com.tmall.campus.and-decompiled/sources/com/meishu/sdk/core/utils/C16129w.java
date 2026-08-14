package com.meishu.sdk.core.utils;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.meishu.sdk.core.safe.SafeBroadcastReceiver;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.w */
/* JADX INFO: compiled from: HomeWatcher.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16129w {

    /* JADX INFO: renamed from: a */
    public final IntentFilter f60333a = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");

    /* JADX INFO: renamed from: b */
    public final b f60334b = new b();

    /* JADX INFO: renamed from: c */
    public boolean f60335c;

    /* JADX INFO: renamed from: d */
    public boolean f60336d;

    /* JADX INFO: renamed from: e */
    public boolean f60337e;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.w$b */
    /* JADX INFO: compiled from: HomeWatcher.java */
    public static class b extends SafeBroadcastReceiver {

        /* JADX INFO: renamed from: a */
        public final C16129w f60338a;

        @Override // com.meishu.sdk.core.safe.SafeBroadcastReceiver
        /* JADX INFO: renamed from: a */
        public void mo71691a(Context context, Intent intent) {
            C16129w c16129w;
            String stringExtra = intent.getStringExtra("reason");
            LogUtil.dev("HW", "reason:" + stringExtra);
            if ("homekey".equals(stringExtra)) {
                C16129w c16129w2 = this.f60338a;
                if (c16129w2 != null) {
                    c16129w2.f60335c = true;
                    return;
                }
                return;
            }
            if (!"recentapps".equals(stringExtra) || (c16129w = this.f60338a) == null) {
                return;
            }
            c16129w.f60336d = true;
        }

        public b(C16129w c16129w) {
            this.f60338a = c16129w;
        }
    }
}
