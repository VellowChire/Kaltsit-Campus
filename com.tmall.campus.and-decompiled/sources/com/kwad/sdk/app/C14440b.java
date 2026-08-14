package com.kwad.sdk.app;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.components.InterfaceC14525p;
import com.kwad.sdk.core.p1106c.AbstractC14964d;
import com.kwad.sdk.core.p1106c.C14962b;
import com.kwad.sdk.core.p1106c.InterfaceC14963c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.core.response.model.AdInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15524b;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.C15566au;
import com.kwad.sdk.utils.C15626n;
import com.kwad.sdk.utils.C15632t;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.app.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14440b {
    private static final Map<String, String> aIQ = new HashMap();

    /* JADX INFO: renamed from: SW */
    private final AtomicBoolean f59578SW;
    private final AtomicBoolean aIR;
    private final AtomicBoolean aIS;
    private final AtomicBoolean aIT;
    private final List<String> aIU;
    private final List<String> aIV;
    private final AbstractC14964d aIW;
    private final BroadcastReceiver aIX;
    private Context mContext;
    private final List<InterfaceC14439a> mListeners;

    public /* synthetic */ C14440b(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.app.b$a */
    public static class a {
        private static final C14440b aJa = new C14440b(0);
    }

    private C14440b() {
        this.aIR = new AtomicBoolean();
        this.aIS = new AtomicBoolean();
        this.f59578SW = new AtomicBoolean();
        this.aIT = new AtomicBoolean();
        this.mListeners = new CopyOnWriteArrayList();
        this.aIU = new CopyOnWriteArrayList();
        this.aIV = new CopyOnWriteArrayList();
        this.aIW = new AbstractC14964d() { // from class: com.kwad.sdk.app.b.1
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToForeground() {
                super.onBackToForeground();
                try {
                    C14440b.this.m66585HS();
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }
        };
        this.aIX = new BroadcastReceiver() { // from class: com.kwad.sdk.app.b.3
            Intent aIZ;

            /* JADX INFO: renamed from: d */
            private boolean m66609d(Intent intent) {
                boolean z = TextUtils.equals(this.aIZ.getAction(), intent.getAction()) && this.aIZ.getFlags() == intent.getFlags() && TextUtils.equals(this.aIZ.getDataString(), intent.getDataString());
                this.aIZ = intent;
                return z;
            }

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                Uri data;
                if (intent == null) {
                    return;
                }
                try {
                    if (this.aIZ == null) {
                        this.aIZ = intent;
                    } else if (m66609d(intent)) {
                        return;
                    }
                    C14994c.m68247d("AppInstallManager", "onReceive intent: " + intent.toString());
                    String action = intent.getAction();
                    if (TextUtils.isEmpty(action) || (data = intent.getData()) == null) {
                        return;
                    }
                    String schemeSpecificPart = data.getSchemeSpecificPart();
                    if (TextUtils.isEmpty(schemeSpecificPart)) {
                        return;
                    }
                    C14440b.this.mContext = context;
                    if (TextUtils.equals("android.intent.action.PACKAGE_ADDED", action)) {
                        C14440b.this.m66577D(context, schemeSpecificPart);
                    } else if (TextUtils.equals("android.intent.action.PACKAGE_REMOVED", action)) {
                        C14440b.this.m66599de(schemeSpecificPart);
                    }
                } catch (Throwable th) {
                    C14994c.printStackTrace(th);
                }
            }
        };
    }

    /* JADX INFO: renamed from: HO */
    public static C14440b m66581HO() {
        return a.aJa;
    }

    public final synchronized void init() {
        try {
            if (this.aIS.get()) {
                return;
            }
            if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70152Ge()) {
                m66584HR();
                if (((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70151Gd()) {
                    C14962b.m68046LW();
                    if (C14962b.isAppOnForeground()) {
                        m66587HU();
                    }
                    m66582HP();
                } else {
                    m66587HU();
                }
                this.aIS.set(true);
            }
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: HP */
    private void m66582HP() {
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.app.b.2
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToBackground() {
                super.onBackToBackground();
                try {
                    C14440b.this.m66586HT();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }

            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToForeground() {
                super.onBackToForeground();
                try {
                    C14440b.this.m66585HS();
                    C14440b.this.m66587HU();
                } catch (Throwable th) {
                    C14994c.printStackTraceOnly(th);
                }
            }
        });
    }

    /* JADX INFO: renamed from: HQ */
    private void m66583HQ() {
        if (this.aIT.get()) {
            return;
        }
        C14962b.m68046LW();
        C14962b.m68049a(this.aIW);
        this.aIT.set(true);
    }

    /* JADX INFO: renamed from: HR */
    private void m66584HR() {
        if (this.aIT.get()) {
            C14962b.m68046LW();
            C14962b.m68050b((InterfaceC14963c) this.aIW);
            this.aIT.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: HS */
    public void m66585HS() {
        Context contextM70651Ud = ServiceProvider.m70651Ud();
        m66596bx(contextM70651Ud);
        Iterator<AdTemplate> it = ((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).mo70109FA().iterator();
        while (it.hasNext()) {
            AdInfo adInfoM69168eO = C15136e.m69168eO(it.next());
            int iM68852bH = C15132a.m68852bH(adInfoM69168eO);
            String strM68795aE = C15132a.m68795aE(adInfoM69168eO);
            if (iM68852bH != 12) {
                if (C15566au.m71036ax(contextM70651Ud, strM68795aE)) {
                    m66577D(contextM70651Ud, strM68795aE);
                }
            } else if (!C15566au.m71036ax(contextM70651Ud, strM68795aE)) {
                m66599de(strM68795aE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: HT */
    public void m66586HT() {
        if (this.f59578SW.get()) {
            ServiceProvider.m70651Ud().unregisterReceiver(this.aIX);
            this.f59578SW.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: HU */
    public void m66587HU() {
        if (this.f59578SW.get()) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.PACKAGE_ADDED");
        intentFilter.addAction("android.intent.action.PACKAGE_REMOVED");
        intentFilter.addDataScheme("package");
        ServiceProvider.m70651Ud().registerReceiver(this.aIX, intentFilter);
        this.f59578SW.set(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public void m66577D(Context context, @NonNull String str) {
        C14994c.m68247d("AppInstallManager", "installApp packageName: " + str);
        m66580G(context, str);
        m66602dh(str);
        m66578E(context, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: de */
    public void m66599de(@NonNull String str) {
        C14994c.m68247d("AppInstallManager", "unInstallApp packageName: " + str);
        m66604dj(str);
        m66603di(str);
        m66600df(str);
    }

    /* JADX INFO: renamed from: E */
    private void m66578E(Context context, String str) {
        C14962b.m68046LW();
        if (C14962b.isAppOnForeground()) {
            m66579F(context, str);
            return;
        }
        this.aIU.add(str);
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.app.b.4
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToForeground() {
                if (C14440b.this.aIU.size() > 0) {
                    for (int i = 0; i < C14440b.this.aIU.size(); i++) {
                        C14440b.m66579F(C14440b.this.mContext, (String) C14440b.this.aIU.get(i));
                    }
                    C14440b.this.aIU.clear();
                }
                C14962b.m68046LW();
                C14962b.m68050b((InterfaceC14963c) this);
            }
        });
    }

    /* JADX INFO: renamed from: df */
    private void m66600df(String str) {
        C14962b.m68046LW();
        if (C14962b.isAppOnForeground()) {
            m66601dg(str);
            return;
        }
        this.aIV.add(str);
        C14962b.m68046LW();
        C14962b.m68049a(new AbstractC14964d() { // from class: com.kwad.sdk.app.b.5
            @Override // com.kwad.sdk.core.p1106c.AbstractC14964d, com.kwad.sdk.core.p1106c.InterfaceC14963c
            public final void onBackToForeground() {
                if (C14440b.this.aIV.size() > 0) {
                    for (int i = 0; i < C14440b.this.aIV.size(); i++) {
                        C14440b.m66601dg((String) C14440b.this.aIV.get(i));
                    }
                    C14440b.this.aIV.clear();
                }
                C14962b.m68046LW();
                C14962b.m68050b((InterfaceC14963c) this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static void m66579F(Context context, @NonNull String str) {
        try {
            InterfaceC14525p interfaceC14525p = (InterfaceC14525p) C14513d.m67002f(InterfaceC14525p.class);
            if (interfaceC14525p == null || !C15632t.m71425UK()) {
                return;
            }
            ((InterfaceC15524b) ServiceProvider.get(InterfaceC15524b.class)).mo70105e(interfaceC14525p.mo60092e(context, str), 1);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: dg */
    public static void m66601dg(@NonNull String str) {
        try {
            InterfaceC14525p interfaceC14525p = (InterfaceC14525p) C14513d.m67002f(InterfaceC14525p.class);
            if (interfaceC14525p == null || !C15632t.m71425UK()) {
                return;
            }
            ((InterfaceC15524b) ServiceProvider.get(InterfaceC15524b.class)).mo70105e(interfaceC14525p.mo60087D(str), 2);
        } catch (Throwable th) {
            C14994c.printStackTrace(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m66607a(InterfaceC14439a interfaceC14439a) {
        if (interfaceC14439a == null) {
            return;
        }
        m66583HQ();
        this.mListeners.add(interfaceC14439a);
    }

    /* JADX INFO: renamed from: b */
    public final void m66608b(InterfaceC14439a interfaceC14439a) {
        if (interfaceC14439a == null) {
            return;
        }
        m66583HQ();
        this.mListeners.remove(interfaceC14439a);
    }

    /* JADX INFO: renamed from: dh */
    private void m66602dh(String str) {
        Iterator<InterfaceC14439a> it = this.mListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo61853V(str);
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        }
    }

    /* JADX INFO: renamed from: di */
    private void m66603di(String str) {
        Iterator<InterfaceC14439a> it = this.mListeners.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo61854W(str);
            } catch (Throwable th) {
                C14994c.printStackTrace(th);
            }
        }
    }

    public final String getVersion(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        m66595bw(context);
        return aIQ.get(str);
    }

    /* JADX INFO: renamed from: bw */
    private synchronized void m66595bw(Context context) {
        if (this.aIR.get()) {
            return;
        }
        m66580G(context, "com.smile.gifmaker");
        m66580G(context, "com.kuaishou.nebula");
        m66580G(context, "com.tencent.mm");
        this.aIR.set(true);
    }

    /* JADX INFO: renamed from: bx */
    private void m66596bx(Context context) {
        if (this.aIR.get()) {
            for (String str : aIQ.keySet()) {
                String str2 = aIQ.get(str);
                String strM71398S = C15626n.m71398S(context, str);
                if (!TextUtils.isEmpty(strM71398S) && !TextUtils.equals(str2, strM71398S)) {
                    m66577D(context, str);
                } else if (TextUtils.isEmpty(strM71398S) && !TextUtils.isEmpty(str2)) {
                    m66599de(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: G */
    private static void m66580G(Context context, String str) {
        str.hashCode();
        switch (str) {
            case "com.tencent.mm":
                aIQ.put("com.tencent.mm", C15626n.m71398S(context, "com.tencent.mm"));
                break;
            case "com.kuaishou.nebula":
                aIQ.put("com.kuaishou.nebula", C15626n.m71398S(context, "com.kuaishou.nebula"));
                break;
            case "com.smile.gifmaker":
                aIQ.put("com.smile.gifmaker", C15626n.m71398S(context, "com.smile.gifmaker"));
                break;
        }
    }

    /* JADX INFO: renamed from: dj */
    private static void m66604dj(String str) {
        str.hashCode();
        switch (str) {
            case "com.tencent.mm":
                aIQ.put("com.tencent.mm", "");
                break;
            case "com.kuaishou.nebula":
                aIQ.put("com.kuaishou.nebula", "");
                break;
            case "com.smile.gifmaker":
                aIQ.put("com.smile.gifmaker", "");
                break;
        }
    }
}
