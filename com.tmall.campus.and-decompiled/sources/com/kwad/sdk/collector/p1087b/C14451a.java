package com.kwad.sdk.collector.p1087b;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Process;
import android.os.RemoteException;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.sdk.api.proxy.app.ServiceProxyRemote;
import com.kwad.sdk.collector.AppStatusRules;
import com.kwad.sdk.collector.C14453d;
import com.kwad.sdk.collector.model.InterfaceC14461b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.p1159l.AbstractC15384a;
import com.kwad.sdk.service.C15534c;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15575ba;
import com.kwad.sdk.utils.C15620h;
import com.kwad.sdk.utils.SystemUtil;
import com.p1574uc.webview.export.media.MessageID;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.kwad.sdk.collector.b.a */
/* JADX INFO: loaded from: classes5.dex */
public class C14451a extends AbstractC15384a {
    private static AtomicBoolean aJl = new AtomicBoolean(false);
    public static volatile Message aJm;
    private a aJj = new a(0);
    private Messenger aJk = new Messenger(this.aJj);

    @InvokeBy(invokerClass = C15534c.class, methodId = "initComponentProxyForInvoker")
    public static void register() {
        try {
            int i = ServiceProxyRemote.$r8$clinit;
            C15534c.putComponentProxy(ServiceProxyRemote.class, C14451a.class);
        } catch (Throwable unused) {
        }
    }

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public void onCreate(Service service) {
        super.onCreate(service);
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                WebView.setDataDirectorySuffix(C15575ba.getProcessName(service.getApplicationContext()));
            } catch (Exception e) {
                C14994c.m68247d("RemoteService", "WebView has already been initialized " + e.getMessage());
            }
        }
        C14994c.m68247d("RemoteService", "onCreate processName:" + C15575ba.getProcessName(service));
        if (!SystemUtil.isInMainProcess(service)) {
            C14453d.m66691a(service, new C14453d.a() { // from class: com.kwad.sdk.collector.b.a.1
                @Override // com.kwad.sdk.collector.C14453d.a
                public final void onLoaded() {
                    C14994c.m68247d("RemoteService", "onLoaded");
                    C14451a.aJl.set(true);
                    if (C14451a.aJm != null) {
                        C14451a.this.aJj.handleMessage(C14451a.aJm);
                        C14451a.aJm = null;
                    }
                }

                @Override // com.kwad.sdk.collector.C14453d.a
                /* JADX INFO: renamed from: dk */
                public final void mo66678dk(String str) {
                    C14994c.m68249e("RemoteService", "onLoadError: " + str);
                    C14451a.aJl.set(false);
                }
            });
        } else {
            aJl.set(true);
        }
        this.aJj.m66679a(service);
    }

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public void onDestroy(@NonNull Service service) {
        super.onDestroy(service);
        C14994c.m68247d("RemoteService", MessageID.onDestroy);
        this.aJj.m66679a(null);
        if (m66676bJ(service)) {
            C14994c.m68247d("RemoteService", "goto kill myself");
            Process.killProcess(Process.myPid());
        }
    }

    /* JADX INFO: renamed from: Ih */
    public static AtomicBoolean m66672Ih() {
        return aJl;
    }

    /* JADX INFO: renamed from: a */
    public static void m66674a(@NonNull Context context, ServiceConnection serviceConnection) {
        C14994c.m68247d("RemoteService", "bindASService");
        context.bindService(new Intent(context, (Class<?>) ServiceProxyRemote.class), serviceConnection, 1);
    }

    /* JADX INFO: renamed from: b */
    public static void m66675b(@NonNull Context context, ServiceConnection serviceConnection) {
        C14994c.m68247d("RemoteService", "unbindASService");
        try {
            context.unbindService(serviceConnection);
        } catch (Exception e) {
            C14994c.printStackTrace(e);
        }
    }

    @Override // com.kwad.sdk.p1159l.AbstractC15384a, com.kwad.sdk.api.proxy.IServiceProxy
    public IBinder onBind(@NonNull Service service, Intent intent) {
        return this.aJk.getBinder();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.collector.b.a$a */
    public static class a extends Handler {
        private WeakReference<Service> aJo;

        private a() {
        }

        public /* synthetic */ a(byte b) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m66679a(@Nullable Service service) {
            if (service != null) {
                this.aJo = new WeakReference<>(service);
            } else {
                this.aJo = null;
            }
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            C14994c.m68247d("RemoteService", "handleMessage");
            WeakReference<Service> weakReference = this.aJo;
            Service service = weakReference != null ? weakReference.get() : null;
            if (service == null) {
                return;
            }
            if (!C14451a.m66672Ih().get()) {
                C14994c.m68247d("RemoteService", "save buffered message");
                C14451a.aJm = Message.obtain(message);
                return;
            }
            final Messenger messenger = message.replyTo;
            int i = message.what;
            C14994c.m68247d("RemoteService", "handleMessage what: " + i);
            if (i != 100) {
                return;
            }
            final Bundle bundle = new Bundle();
            C15620h.m71357a(service, new C15620h.b() { // from class: com.kwad.sdk.collector.b.a.a.1
                @Override // com.kwad.sdk.utils.C15620h.b
                /* JADX INFO: renamed from: D */
                public final void mo66680D(List<InterfaceC14461b> list) {
                    C14994c.m68247d("RemoteService", "RemoteService: onAppStatusResult list: " + list);
                    if (list != null && !list.isEmpty()) {
                        C14994c.m68247d("RemoteService", "RemoteService: onAppStatusResult: " + list.size());
                        JSONArray jSONArrayM71369V = C15620h.a.m71369V(list);
                        String string = jSONArrayM71369V != null ? jSONArrayM71369V.toString() : null;
                        C14994c.m68247d("RemoteService", "resultJson :" + string);
                        if (string != null) {
                            AppStatusRules appStatusRulesM71343Uf = C15620h.m71343Uf();
                            ArrayList<AppStatusRules.Strategy> allStrategy = appStatusRulesM71343Uf != null ? appStatusRulesM71343Uf.getAllStrategy() : null;
                            String string2 = allStrategy != null ? C15548ac.m70812Y(allStrategy).toString() : null;
                            bundle.putString("resultJson", string);
                            bundle.putString("allStrategyJson", string2);
                        }
                    }
                    try {
                        Message messageObtain = Message.obtain();
                        messageObtain.what = 101;
                        messageObtain.setData(bundle);
                        messenger.send(messageObtain);
                    } catch (RemoteException unused) {
                    }
                    if (list == null || list.isEmpty()) {
                        return;
                    }
                    Iterator<InterfaceC14461b> it = list.iterator();
                    while (it.hasNext()) {
                        it.next().destroy();
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: bJ */
    private static boolean m66676bJ(Context context) {
        String processName = C15575ba.getProcessName(context);
        return (processName == null || context.getPackageName().equals(processName)) ? false : true;
    }
}
