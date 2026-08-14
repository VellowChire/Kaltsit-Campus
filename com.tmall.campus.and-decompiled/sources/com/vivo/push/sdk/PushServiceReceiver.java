package com.vivo.push.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.NetworkInfo;
import android.os.Handler;
import android.os.HandlerThread;
import com.vivo.push.C24045e;
import com.vivo.push.PushClient;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.C24079q;
import com.vivo.push.util.ContextDelegate;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class PushServiceReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a */
    private static HandlerThread f75783a;

    /* JADX INFO: renamed from: b */
    private static Handler f75784b;

    /* JADX INFO: renamed from: c */
    private static RunnableC24060a f75785c = new RunnableC24060a();

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Context context2 = ContextDelegate.getContext(context);
        String action = intent.getAction();
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(action) || "android.intent.action.ACTION_POWER_CONNECTED".equals(action) || "android.intent.action.ACTION_POWER_DISCONNECTED".equals(action)) {
            if (f75783a == null) {
                HandlerThread handlerThread = new HandlerThread("PushServiceReceiver");
                f75783a = handlerThread;
                handlerThread.start();
                f75784b = new Handler(f75783a.getLooper());
            }
            C24077o.m83645d("PushServiceReceiver", context2.getPackageName() + ": start PushSerevice for by " + action + "  ; handler : " + f75784b);
            RunnableC24060a.m83573a(f75785c, context2, action);
            f75784b.removeCallbacks(f75785c);
            f75784b.postDelayed(f75785c, 2000L);
        }
    }

    /* JADX INFO: renamed from: com.vivo.push.sdk.PushServiceReceiver$a */
    public static class RunnableC24060a implements Runnable {

        /* JADX INFO: renamed from: a */
        private Context f75786a;

        /* JADX INFO: renamed from: b */
        private String f75787b;

        @Override // java.lang.Runnable
        public final void run() {
            NetworkInfo networkInfoM83650a = C24079q.m83650a(this.f75786a);
            if (networkInfoM83650a == null || !networkInfoM83650a.isConnectedOrConnecting()) {
                C24077o.m83645d("PushServiceReceiver", this.f75786a.getPackageName() + ": 无网络  by " + this.f75787b);
                C24077o.m83636a(this.f75786a, "触发静态广播:无网络(" + this.f75787b + SymbolExpUtil.SYMBOL_COMMA + this.f75786a.getPackageName() + ")");
                return;
            }
            C24077o.m83645d("PushServiceReceiver", this.f75786a.getPackageName() + ": 执行开始出发动作: " + this.f75787b);
            C24077o.m83636a(this.f75786a, "触发静态广播(" + this.f75787b + SymbolExpUtil.SYMBOL_COMMA + this.f75786a.getPackageName() + ")");
            C24045e.m83498a().m83512a(this.f75786a);
            if (ClientConfigManagerImpl.getInstance(this.f75786a).isCancleBroadcastReceiver()) {
                return;
            }
            PushClient.getInstance(this.f75786a).initialize();
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m83573a(RunnableC24060a runnableC24060a, Context context, String str) {
            runnableC24060a.f75786a = ContextDelegate.getContext(context);
            runnableC24060a.f75787b = str;
        }
    }
}
