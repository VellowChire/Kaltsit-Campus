package com.kwad.sdk.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Message;
import android.os.Messenger;
import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresPermission;
import androidx.annotation.WorkerThread;
import com.kwad.sdk.api.proxy.app.ServiceProxyRemote;
import com.kwad.sdk.collector.AppStatusRules;
import com.kwad.sdk.collector.C14450b;
import com.kwad.sdk.collector.C14452c;
import com.kwad.sdk.collector.C14458i;
import com.kwad.sdk.collector.C14459j;
import com.kwad.sdk.collector.InterfaceC14457h;
import com.kwad.sdk.collector.model.C14462c;
import com.kwad.sdk.collector.model.InterfaceC14461b;
import com.kwad.sdk.collector.p1087b.C14451a;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14960c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.threads.C15164c;
import com.kwad.sdk.core.threads.GlobalThreadPools;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.service.C15535d;
import com.kwad.sdk.service.ServiceProvider;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.utils.h */
/* JADX INFO: loaded from: classes5.dex */
public class C15620h {
    private static Handler arT;
    private static WeakReference<Context> arZ;
    private static Messenger boh;
    private static volatile ExecutorService boi;
    private static volatile AppStatusRules boj;
    private static InterfaceC14457h bok;
    private static ServiceConnection serviceConnection = new ServiceConnection() { // from class: com.kwad.sdk.utils.h.1
        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                Messenger messenger = new Messenger(iBinder);
                Message messageObtain = Message.obtain();
                messageObtain.what = 100;
                if (C15620h.m71344Ug()) {
                    messageObtain.replyTo = C15620h.boh;
                    try {
                        messenger.send(messageObtain);
                        return;
                    } catch (RemoteException unused) {
                        return;
                    }
                }
                C14994c.m68256w("AppStatusHelper", "clientMessenger init error");
            } catch (SecurityException e) {
                C14994c.printStackTraceOnly(e);
                C15535d.gatherException(e);
            }
        }
    };

    /* JADX INFO: renamed from: com.kwad.sdk.utils.h$b */
    public interface b {
        /* JADX INFO: renamed from: D */
        void mo66680D(List<InterfaceC14461b> list);
    }

    /* JADX INFO: renamed from: Uf */
    public static AppStatusRules m71343Uf() {
        return boj;
    }

    /* JADX INFO: renamed from: a */
    public static void m71356a(Context context, long j, InterfaceC14457h interfaceC14457h) {
        if (C15579be.useStoragePermissionDisable() || C14969e.m68211ao(8192L) || context == null || C15615d.m71333cM(context)) {
            return;
        }
        bok = interfaceC14457h;
        boolean zIsInMainProcess = SystemUtil.isInMainProcess(context);
        C14994c.m68247d("AppStatusHelper", "isMainProcess: " + zIsInMainProcess);
        if (zIsInMainProcess) {
            arZ = new WeakReference<>(context);
            if (arT == null) {
                arT = new Handler(Looper.getMainLooper());
            }
            arT.postDelayed(new AnonymousClass2(context), 30000L);
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.h$2, reason: invalid class name */
    public class AnonymousClass2 extends AbstractRunnableC15583bi {

        /* JADX INFO: renamed from: dK */
        final /* synthetic */ Context f59720dK;

        public AnonymousClass2(Context context) {
            this.f59720dK = context;
        }

        @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
        public final void doTask() {
            C14452c.m66681a(this.f59720dK, new C14452c.a() { // from class: com.kwad.sdk.utils.h.2.1
                @Override // com.kwad.sdk.collector.C14452c.a
                /* JADX INFO: renamed from: b */
                public final void mo66688b(AppStatusRules appStatusRules) {
                    appStatusRules.initStatus(AnonymousClass2.this.f59720dK);
                    AppStatusRules unused = C15620h.boj = appStatusRules;
                    C15620h.m71358b(AnonymousClass2.this.f59720dK, C15620h.boj);
                    C15620h.m71361cO(AnonymousClass2.this.f59720dK);
                    boolean zM71251eE = C15594bt.m71251eE(AnonymousClass2.this.f59720dK);
                    boolean zIsAppStatusTargetNotEmpty = AppStatusRules.isAppStatusTargetNotEmpty(C15620h.boj);
                    C14994c.m68247d("AppStatusHelper", "appStatusTargetNotEmpty: " + zIsAppStatusTargetNotEmpty + ", permissionGranted: " + zM71251eE);
                    if (zM71251eE && zIsAppStatusTargetNotEmpty) {
                        long jObtainDefaultScanInterval = C15620h.boj.obtainDefaultScanInterval();
                        if (jObtainDefaultScanInterval <= 0) {
                            C15620h.m71363cQ(AnonymousClass2.this.f59720dK);
                        } else {
                            C15620h.m71359c(AnonymousClass2.this.f59720dK, jObtainDefaultScanInterval);
                        }
                    }
                    boolean zIsUploadTargetNotEmpty = AppStatusRules.isUploadTargetNotEmpty(C15620h.boj);
                    boolean z = C15620h.boj.obtainUploadConfigFileMaxSize() > 0;
                    C14994c.m68247d("AppStatusHelper", "uploadTargetNotEmpty: " + zIsUploadTargetNotEmpty + ", enableUpload: " + z);
                    if (zIsUploadTargetNotEmpty && z && zM71251eE) {
                        C15620h.m71345Uh();
                        C15620h.boi.submit(new Runnable() { // from class: com.kwad.sdk.utils.h.2.1.1
                            @Override // java.lang.Runnable
                            public final void run() {
                                try {
                                    C14459j.m66709a(AnonymousClass2.this.f59720dK, C15620h.boj);
                                } catch (Throwable th) {
                                    C15535d.gatherException(th);
                                    C14994c.printStackTraceOnly(th);
                                }
                            }
                        });
                    }
                }

                @Override // com.kwad.sdk.collector.C14452c.a
                /* JADX INFO: renamed from: x */
                public final void mo66689x(int i, String str) {
                    C14994c.m68249e("AppStatusHelper", "fetchAppStatusConfig onFetchError: " + str + ", code: " + i);
                }
            });
        }
    }

    @WorkerThread
    /* JADX INFO: renamed from: cO */
    public static void m71361cO(Context context) {
        if (boj == null) {
            boj = m71362cP(context);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Ug */
    public static boolean m71344Ug() {
        if (boh == null) {
            try {
                boh = new Messenger(new c(Looper.getMainLooper()));
            } catch (Throwable unused) {
            }
        }
        return boh != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: b */
    public static void m71358b(Context context, AppStatusRules appStatusRules) {
        File file = new File(context.getFilesDir(), "LOCAL_APP_STATUS_RULES_JSON");
        String string = appStatusRules.toJson().toString();
        if (TextUtils.isEmpty(string)) {
            return;
        }
        C15326h.m69887k(file.getAbsolutePath(), C14537c.encodeKsSdk(string), false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Uh */
    public static void m71345Uh() {
        if (boi == null) {
            synchronized (C15620h.class) {
                try {
                    if (boi == null) {
                        ExecutorService executorServiceM69225Oh = GlobalThreadPools.m69225Oh();
                        boi = executorServiceM69225Oh;
                        C15164c.m69248a((ThreadPoolExecutor) executorServiceM69225Oh, "appStatusHelper");
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @Nullable
    @WorkerThread
    /* JADX INFO: renamed from: cP */
    private static AppStatusRules m71362cP(Context context) {
        File file = new File(context.getFilesDir(), "LOCAL_APP_STATUS_RULES_JSON");
        if (!file.exists()) {
            return null;
        }
        try {
            String strM69870J = C15326h.m69870J(file);
            if (TextUtils.isEmpty(strM69870J)) {
                return null;
            }
            if (C14537c.isEncodeKsSdk(strM69870J)) {
                strM69870J = C14537c.decodeKsSdk(strM69870J);
            }
            JSONObject jSONObject = new JSONObject(strM69870J);
            AppStatusRules appStatusRules = new AppStatusRules();
            appStatusRules.parseJson(jSONObject);
            return appStatusRules;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m71359c(final Context context, final long j) {
        if (arT == null) {
            arT = new Handler(Looper.getMainLooper());
        }
        arT.post(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.utils.h.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15620h.m71363cQ(context);
                C15620h.arT.postDelayed(this, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cQ */
    public static void m71363cQ(Context context) {
        if (context == null) {
            return;
        }
        boolean zM71346Ui = m71346Ui();
        C14994c.m68247d("AppStatusHelper", "isServiceAvailable: " + zM71346Ui);
        if (zM71346Ui) {
            C14451a.m66674a(context, serviceConnection);
        } else {
            m71357a(context, new d(null));
        }
    }

    /* JADX INFO: renamed from: Ui */
    private static boolean m71346Ui() {
        try {
            int i = ServiceProxyRemote.$r8$clinit;
            Context context = ServiceProvider.getContext();
            return context.getPackageManager().queryIntentServices(new Intent(context, (Class<?>) ServiceProxyRemote.class), 65536).size() > 0;
        } catch (ClassNotFoundException e) {
            C14994c.printStackTraceOnly(e);
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m71357a(final Context context, final b bVar) {
        if (context == null || C15579be.useStoragePermissionDisable() || C14969e.m68211ao(8192L) || C15615d.m71333cM(context)) {
            return;
        }
        m71345Uh();
        boi.submit(new Runnable() { // from class: com.kwad.sdk.utils.h.4
            @Override // java.lang.Runnable
            public final void run() {
                List listM71364cR;
                try {
                    HashSet hashSet = new HashSet();
                    if (!C15594bt.m71251eE(context) || (listM71364cR = C15620h.m71364cR(context)) == null) {
                        return;
                    }
                    Iterator it = listM71364cR.iterator();
                    while (it.hasNext()) {
                        C14994c.m68247d("AppStatusHelper", "AppRunningInfo: " + ((InterfaceC14461b) it.next()));
                    }
                    hashSet.addAll(listM71364cR);
                    if (bVar != null) {
                        bVar.mo66680D(new ArrayList(hashSet));
                    }
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                    C15535d.gatherException(th);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: cR */
    public static List<InterfaceC14461b> m71364cR(Context context) {
        if (!C15594bt.m71251eE(context)) {
            return new ArrayList();
        }
        if (boj == null) {
            boj = m71362cP(context);
        }
        return m71365cS(context);
    }

    @RequiresPermission("android.permission.WRITE_EXTERNAL_STORAGE")
    /* JADX INFO: renamed from: cS */
    private static List<InterfaceC14461b> m71365cS(Context context) {
        ArrayList arrayList = new ArrayList();
        if (C15579be.useStoragePermissionDisable() || C14969e.m68211ao(8192L) || C15615d.m71333cM(context)) {
            return arrayList;
        }
        AppStatusRules appStatusRulesM71343Uf = m71343Uf();
        for (AppStatusRules.Strategy strategy : C14458i.m66707c(appStatusRulesM71343Uf)) {
            arrayList.addAll(m71355a(strategy));
            strategy.setNeedSaveLaunchTime(System.currentTimeMillis());
        }
        AppStatusRules.Strategy strategyM66708d = C14458i.m66708d(appStatusRulesM71343Uf);
        arrayList.addAll(m71355a(strategyM66708d));
        strategyM66708d.setNeedSaveLaunchTime(System.currentTimeMillis());
        return m71342U(arrayList);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    private static List<InterfaceC14461b> m71355a(AppStatusRules.Strategy strategy) {
        boolean zIsNeedLaunch = strategy.isNeedLaunch();
        C14994c.m68247d("AppStatusHelper", "analysisByFile, strategy: " + strategy.getName() + ", needLaunch: " + zIsNeedLaunch);
        if (!zIsNeedLaunch) {
            return new ArrayList();
        }
        return C14450b.m66671HX().mo66668a(strategy);
    }

    /* JADX INFO: renamed from: U */
    private static List<InterfaceC14461b> m71342U(List<InterfaceC14461b> list) {
        return list.isEmpty() ? list : new ArrayList(new LinkedHashSet(list));
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.h$a */
    public static class a implements InterfaceC14555b {
        private String appName;
        private List<Long> boq = new ArrayList();
        private String packageName;

        private a(String str, String str2) {
            this.appName = str;
            this.packageName = str2;
        }

        public a() {
        }

        @Nullable
        /* JADX INFO: renamed from: V */
        public static JSONArray m71369V(List<InterfaceC14461b> list) {
            List<a> listM71370W;
            try {
                listM71370W = m71370W(list);
            } catch (Exception e) {
                C15535d.gatherException(e);
                listM71370W = null;
            }
            if (listM71370W == null) {
                return null;
            }
            JSONArray jSONArray = new JSONArray();
            Iterator<a> it = listM71370W.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().toJson());
            }
            return jSONArray;
        }

        @Nullable
        /* JADX INFO: renamed from: W */
        private static List<a> m71370W(List<InterfaceC14461b> list) {
            a aVar;
            if (list != null && list.size() != 0) {
                HashMap map = new HashMap();
                try {
                    for (InterfaceC14461b interfaceC14461b : list) {
                        String strM66724b = C14462c.m66724b(interfaceC14461b);
                        if (map.containsKey(strM66724b)) {
                            aVar = (a) map.get(strM66724b);
                        } else {
                            a aVar2 = new a(C14462c.m66720a(interfaceC14461b), C14462c.m66724b(interfaceC14461b));
                            map.put(strM66724b, aVar2);
                            aVar = aVar2;
                        }
                        long jM66726c = C14462c.m66726c(interfaceC14461b) / 1000;
                        if (aVar != null) {
                            aVar.m71371bd(jM66726c);
                        }
                    }
                    return new ArrayList(map.values());
                } catch (ClassCastException e) {
                    C14994c.printStackTraceOnly(e);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: bd */
        private void m71371bd(long j) {
            this.boq.add(Long.valueOf(j));
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final void parseJson(@Nullable JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.appName = jSONObject.optString("appName");
            this.packageName = jSONObject.optString("packageName");
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("runningTimes");
            if (jSONArrayOptJSONArray != null) {
                this.boq.clear();
                int length = jSONArrayOptJSONArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        this.boq.add(Long.valueOf(jSONArrayOptJSONArray.getLong(i)));
                    } catch (JSONException e) {
                        C14994c.printStackTraceOnly(e);
                    }
                }
            }
        }

        @Override // com.kwad.sdk.core.InterfaceC14555b
        public final JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            C15548ac.putValue(jSONObject, "appName", this.appName);
            C15548ac.putValue(jSONObject, "packageName", this.packageName);
            JSONArray jSONArray = new JSONArray();
            Iterator<Long> it = this.boq.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().longValue());
            }
            C15548ac.putValue(jSONObject, "runningTimes", jSONArray);
            return jSONObject;
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.h$d */
    public static class d implements b {
        private b bos = null;

        public d(b bVar) {
        }

        @Override // com.kwad.sdk.utils.C15620h.b
        /* JADX INFO: renamed from: D */
        public final void mo66680D(List<InterfaceC14461b> list) {
            JSONArray jSONArrayM71369V = a.m71369V(list);
            if (jSONArrayM71369V != null) {
                C15620h.bok.mo66703c(jSONArrayM71369V);
            }
            b bVar = this.bos;
            if (bVar != null) {
                bVar.mo66680D(list);
            }
        }
    }

    /* JADX INFO: renamed from: com.kwad.sdk.utils.h$c */
    public static class c extends Handler {
        public c(@NonNull Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NonNull Message message) {
            super.handleMessage(message);
            if (message.what != 101) {
                return;
            }
            try {
                m71373c(message);
            } catch (Throwable th) {
                C14994c.printStackTraceOnly(th);
            }
        }

        /* JADX INFO: renamed from: c */
        private void m71373c(Message message) {
            ArrayList arrayList;
            List listM70813a;
            Bundle data = message.getData();
            List<AppStatusRules.Strategy> listM70813a2 = null;
            if (data != null) {
                try {
                    if (data.containsKey("resultJson")) {
                        listM70813a = C15548ac.m70813a(data.getString("resultJson"), new InterfaceC14960c<a>() { // from class: com.kwad.sdk.utils.h.c.1
                            @Override // com.kwad.sdk.core.InterfaceC14960c
                            /* JADX INFO: renamed from: IA */
                            public final /* synthetic */ InterfaceC14555b mo66964IA() {
                                return m71375Ur();
                            }

                            /* JADX INFO: renamed from: Ur */
                            private static a m71375Ur() {
                                return new a();
                            }
                        });
                        arrayList = null;
                    } else {
                        arrayList = (ArrayList) data.getSerializable("data");
                        listM70813a = null;
                    }
                } catch (Throwable unused) {
                    arrayList = null;
                    listM70813a = null;
                }
                if (arrayList != null) {
                    C14994c.m68247d("AppStatusHelper", "ClientHandler: handleMessage data size: " + arrayList.size());
                    m71374c((ArrayList<InterfaceC14461b>) arrayList);
                }
                if (listM70813a != null) {
                    m71372X(listM70813a);
                }
            }
            if (C15620h.arZ != null && C15620h.arZ.get() != null && data != null) {
                if (data.containsKey("allStrategyJson")) {
                    String string = data.getString("allStrategyJson");
                    if (string != null) {
                        listM70813a2 = C15548ac.m70813a(string, new InterfaceC14960c<AppStatusRules.Strategy>() { // from class: com.kwad.sdk.utils.h.c.2
                            @Override // com.kwad.sdk.core.InterfaceC14960c
                            /* JADX INFO: renamed from: IA */
                            public final /* synthetic */ InterfaceC14555b mo66964IA() {
                                return m71376Us();
                            }

                            /* JADX INFO: renamed from: Us */
                            private static AppStatusRules.Strategy m71376Us() {
                                return new AppStatusRules.Strategy();
                            }
                        });
                    }
                } else {
                    listM70813a2 = (ArrayList) data.getSerializable("allStrategy");
                }
                if (listM70813a2 != null) {
                    for (AppStatusRules.Strategy strategy : listM70813a2) {
                        long needSaveLaunchTime = strategy.getNeedSaveLaunchTime();
                        if (needSaveLaunchTime >= 0) {
                            C14458i.m66704a((Context) C15620h.arZ.get(), strategy, needSaveLaunchTime);
                        }
                    }
                }
            }
            if (C15620h.arZ == null || C15620h.serviceConnection == null) {
                return;
            }
            C14994c.m68247d("AppStatusHelper", "unbindASService");
            C14451a.m66675b((Context) C15620h.arZ.get(), C15620h.serviceConnection);
        }

        /* JADX INFO: renamed from: c */
        private static void m71374c(ArrayList<InterfaceC14461b> arrayList) {
            JSONArray jSONArrayM71369V;
            if (arrayList == null || (jSONArrayM71369V = a.m71369V(arrayList)) == null) {
                return;
            }
            C15620h.bok.mo66703c(jSONArrayM71369V);
        }

        /* JADX INFO: renamed from: X */
        private static void m71372X(List<a> list) {
            if (list == null) {
                return;
            }
            C15620h.bok.mo66703c(C15548ac.m70812Y(list));
        }
    }
}
