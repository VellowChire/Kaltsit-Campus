package com.kwad.sdk.core.network.idc;

import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.C15349h;
import com.kwad.sdk.C15352i;
import com.kwad.sdk.core.network.AbstractC15084d;
import com.kwad.sdk.core.network.C15081c;
import com.kwad.sdk.core.network.idc.p1124a.C15091a;
import com.kwad.sdk.core.network.idc.p1124a.C15092b;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.export.proxy.AdHttpProxy;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15621i;
import java.net.URLDecoder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.sdk.core.network.idc.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C15090a {
    private static final int aUl;
    private final Map<String, String> aUg;
    private final C15092b aUh;
    private final Random aUi;
    private final Map<String, AtomicBoolean> aUj;
    private final Map<String, C15091a> aUk;
    private volatile int aUm;
    private volatile boolean aUn;
    private Context mContext;

    public /* synthetic */ C15090a(byte b) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ boolean m68634a(C15090a c15090a, boolean z) {
        c15090a.aUn = false;
        return false;
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.network.idc.a$a */
    public static final class a {
        private static final C15090a aUq = new C15090a(0);
    }

    private C15090a() {
        this.aUg = new ConcurrentHashMap(8);
        this.aUh = new C15092b();
        this.aUi = new Random(System.currentTimeMillis());
        HashMap map = new HashMap();
        this.aUj = map;
        this.aUk = new ConcurrentHashMap(4);
        this.aUm = 0;
        this.aUn = false;
        map.put("api", new AtomicBoolean(false));
        map.put("ulog", new AtomicBoolean(false));
        map.put("zt", new AtomicBoolean(false));
        map.put("cdn", new AtomicBoolean(false));
    }

    /* JADX INFO: renamed from: Mo */
    public static C15090a m68628Mo() {
        return a.aUq;
    }

    static {
        aUl = C14250a.f59543pe.booleanValue() ? 0 : 60000;
    }

    public final void init(final Context context) {
        this.mContext = context.getApplicationContext();
        this.aUn = true;
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.network.idc.a.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15090a.this.aUg.putAll(C15093b.m68666bW(context));
                C15090a.this.m68629Mp();
                if (!C15090a.this.aUh.isEmpty()) {
                    Iterator<String> it = C15090a.this.aUh.m68659Mv().iterator();
                    while (it.hasNext()) {
                        C15090a.this.m68641eO(it.next());
                    }
                }
                C14994c.m68247d("IdcManager", "idc prepare done.");
                C15090a.m68634a(C15090a.this, false);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: Mp */
    public void m68629Mp() {
        C15092b c15092bM68665bV = C15093b.m68665bV(this.mContext);
        if (c15092bM68665bV.isEmpty()) {
            c15092bM68665bV = C15093b.m68664bU(this.mContext);
        }
        this.aUh.m68660a(c15092bM68665bV);
    }

    /* JADX INFO: renamed from: a */
    public final void m68646a(C15092b c15092b, int i) {
        this.aUm = i * 1000;
        C14994c.m68247d("IdcManager", "updateIdcData,rollback interval = " + i);
        if (i == 0) {
            this.aUk.clear();
        }
        this.aUh.m68660a(c15092b);
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.network.idc.a.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15093b.m68662a(C15090a.this.mContext, C15090a.this.aUh);
            }
        });
    }

    @WorkerThread
    /* JADX INFO: renamed from: Y */
    private void m68630Y(@NonNull String str, String str2) {
        String host;
        StringBuilder sb;
        List<String> listM68661eR = this.aUh.m68661eR(str2);
        if (listM68661eR.isEmpty() || (host = Uri.parse(str).getHost()) == null || host.isEmpty()) {
            return;
        }
        C14994c.m68247d("IdcManager", ">>> switchHost start, try get lock, type = " + str2 + ", old host = " + host);
        AtomicBoolean atomicBoolean = this.aUj.get(str2);
        if (atomicBoolean.compareAndSet(false, true)) {
            try {
                String strM68642eP = m68642eP(str2);
                if (TextUtils.isEmpty(strM68642eP) || host.equals(strM68642eP)) {
                    int size = listM68661eR.size();
                    int iIndexOf = listM68661eR.indexOf(host);
                    boolean z = iIndexOf >= 0;
                    if (z) {
                        size--;
                    }
                    if (size <= 0) {
                        atomicBoolean.set(false);
                        sb = new StringBuilder("<<< switchHost end, type = ");
                    } else {
                        int iNextInt = this.aUi.nextInt(size) + 1;
                        if (z) {
                            iNextInt += iIndexOf;
                        }
                        int size2 = iNextInt % listM68661eR.size();
                        String str3 = listM68661eR.get(size2);
                        C14994c.m68247d("IdcManager", "switchHost success, type = " + str2 + ", old host = " + host + ",new host = " + str3 + ",hostList = " + listM68661eR + ", key = " + size2);
                        m68635aa(str2, str3);
                        if (m68643q(str2, size2)) {
                            m68640eM(str2);
                        }
                        atomicBoolean.set(false);
                        sb = new StringBuilder("<<< switchHost end, type = ");
                    }
                } else {
                    atomicBoolean.set(false);
                    sb = new StringBuilder("<<< switchHost end, type = ");
                }
                sb.append(str2);
                sb.append(", old host = ");
                sb.append(host);
                C14994c.m68247d("IdcManager", sb.toString());
            } catch (Throwable th) {
                atomicBoolean.set(false);
                C14994c.m68247d("IdcManager", "<<< switchHost end, type = " + str2 + ", old host = " + host);
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m68643q(String str, int i) {
        return "api".equals(str) && i > 0 && !this.aUk.containsKey(str) && this.aUm > 0;
    }

    /* JADX INFO: renamed from: eM */
    private void m68640eM(String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C14994c.m68247d("IdcManager", "save switched host, type = " + str);
        this.aUk.put(str, new C15091a(jElapsedRealtime, false));
    }

    /* JADX INFO: renamed from: Mq */
    public final boolean m68644Mq() {
        return !this.aUk.isEmpty();
    }

    /* JADX INFO: renamed from: eN */
    public final void m68650eN(String str) {
        int i = this.aUm;
        if (this.aUn || i <= 0) {
            C14994c.m68247d("IdcManager", "performHostRollback is invalid, by in prepare = " + this.aUn + ",rollbackInterval = " + i);
            return;
        }
        C15091a c15091a = this.aUk.get(str);
        if (c15091a != null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - c15091a.m68655Mt();
            boolean z = jElapsedRealtime > ((long) Math.max(i, aUl));
            C14994c.m68247d("IdcManager", "handleHostRollback: isAvailable = " + z + ",interval = " + jElapsedRealtime + ",rollbackInterval = " + i + ",hostType = hostType");
            if (z) {
                AtomicBoolean atomicBoolean = this.aUj.get(str);
                try {
                    if (atomicBoolean.compareAndSet(false, true)) {
                        try {
                            boolean zM68654Ms = c15091a.m68654Ms();
                            C14994c.m68247d("IdcManager", "handleHostRollback: isInRollback = " + zM68654Ms);
                            if (!zM68654Ms) {
                                c15091a.m68656bF(true);
                                if (m68641eO(str)) {
                                    this.aUk.remove(str);
                                    C14994c.m68247d("IdcManager", "handleHostRollback success,remove switched host, type = " + str);
                                } else {
                                    C14994c.m68247d("IdcManager", "rollbackToMainHost failed, reset attempt time.");
                                    m68640eM(str);
                                }
                            }
                            atomicBoolean.set(false);
                            C14994c.m68247d("IdcManager", "handleHostRollback end, release lock.host = " + str);
                        } catch (Exception e) {
                            C14994c.m68249e("IdcManager", "handleHostRollback failed by " + e.getMessage());
                            atomicBoolean.set(false);
                            C14994c.m68247d("IdcManager", "handleHostRollback end, release lock.host = " + str);
                        }
                    }
                } catch (Throwable th) {
                    atomicBoolean.set(false);
                    C14994c.m68247d("IdcManager", "handleHostRollback end, release lock.host = " + str);
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    /* JADX INFO: renamed from: eO */
    public boolean m68641eO(String str) {
        boolean zM70998hT;
        String strM68642eP = m68642eP(str);
        List<String> listM68661eR = this.aUh.m68661eR(str);
        if (listM68661eR.isEmpty()) {
            return false;
        }
        String str2 = listM68661eR.get(0);
        if (TextUtils.equals(str2, strM68642eP)) {
            return true;
        }
        if ("api".equals(str)) {
            zM70998hT = m68638c(C14250a.f59543pe.booleanValue() ? "beta2-ad-open-api.test.gifshow.com" : str2, this.mContext);
        } else {
            zM70998hT = C15562aq.m70998hT(str2);
        }
        C14994c.m68247d("IdcManager", "perform ping action for " + str + ",mainHost = " + str2 + ",isSuccess = " + zM70998hT);
        if (zM70998hT) {
            m68635aa(str, str2);
        }
        return zM70998hT;
    }

    @Nullable
    /* JADX INFO: renamed from: Z */
    public final String m68645Z(String str, String str2) {
        String str3 = this.aUg.get(str);
        return TextUtils.isEmpty(str3) ? str2 : str3;
    }

    /* JADX INFO: renamed from: eP */
    private String m68642eP(String str) {
        return this.aUg.get(str);
    }

    /* JADX INFO: renamed from: aa */
    private void m68635aa(String str, String str2) {
        C14994c.m68247d("IdcManager", "updateCurrentIdc: hostType = " + str + ",new host = " + str2);
        this.aUg.put(str, str2);
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.network.idc.a.3
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15093b.m68663a(C15090a.this.mContext, (Map<String, String>) C15090a.this.aUg);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m68647a(String str, int i, Throwable th) {
        m68648a(str, "ulog", new DomainException(i, th));
    }

    /* JADX INFO: renamed from: h */
    public final void m68652h(String str, Throwable th) {
        m68648a(str, "cdn", new DomainException(th));
    }

    /* JADX INFO: renamed from: a */
    public final void m68648a(String str, String str2, DomainException domainException) {
        if (str != null && m68632a(domainException)) {
            m68630Y(str, str2);
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m68632a(DomainException domainException) {
        if (domainException.getHttpCode() >= 500) {
            return true;
        }
        return domainException.isConnectException();
    }

    /* JADX INFO: renamed from: eQ */
    public final String m68651eQ(String str) {
        return m68649ab(str, "cdn");
    }

    /* JADX INFO: renamed from: ab */
    public final String m68649ab(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String strM68642eP = m68642eP(str2);
        if (strM68642eP == null || strM68642eP.isEmpty()) {
            return str;
        }
        Uri uri = Uri.parse(str);
        if (TextUtils.isEmpty(uri.getPath()) || strM68642eP.equals(uri.getHost())) {
            return str;
        }
        Uri.Builder builder = new Uri.Builder();
        builder.authority(strM68642eP);
        if (TextUtils.isEmpty(uri.getScheme())) {
            builder.scheme("https");
        } else {
            builder.scheme(uri.getScheme());
        }
        builder.path(uri.getPath());
        if (!TextUtils.isEmpty(uri.getQuery())) {
            builder.query(uri.getQuery());
        }
        return URLDecoder.decode(builder.build().toString());
    }

    @WorkerThread
    /* JADX INFO: renamed from: c */
    private static boolean m68638c(final String str, Context context) {
        boolean zIsNetworkConnected = C15562aq.isNetworkConnected(context);
        C14994c.m68247d("IdcManager", "connect host = " + str + ",isNetworkConnected = " + zIsNetworkConnected);
        if (zIsNetworkConnected && str != null) {
            AdHttpProxy adHttpProxyM69943EG = C15349h.m69943EG();
            AbstractC15084d abstractC15084d = new AbstractC15084d() { // from class: com.kwad.sdk.core.network.idc.a.4
                @Override // com.kwad.sdk.core.network.AbstractC15084d, com.kwad.sdk.core.network.AbstractC15076b
                public final void buildBaseBody() {
                }

                @Override // com.kwad.sdk.core.network.AbstractC15084d, com.kwad.sdk.core.network.AbstractC15076b
                public final void buildBaseHeader() {
                }

                @Override // com.kwad.sdk.core.network.AbstractC15076b, com.kwad.sdk.core.network.InterfaceC15086f
                public final String getUrl() {
                    return C15352i.m69978cN("https://" + str);
                }
            };
            C15081c c15081cDoGet = adHttpProxyM69943EG.doGet(abstractC15084d.getUrl(), Collections.emptyMap());
            C14994c.m68247d("IdcManager", "perform connect host:" + abstractC15084d.getUrl());
            if (c15081cDoGet != null) {
                C14994c.m68247d("IdcManager", "connect host response, rawCode = " + c15081cDoGet.aSW + ",body = " + c15081cDoGet.aSY);
                if (c15081cDoGet.aSW == 200) {
                    return true;
                }
            }
        }
        return false;
    }
}
