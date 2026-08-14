package com.kwad.sdk.core.webview.p1134b;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.webkit.WebResourceResponse;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14960c;
import com.kwad.sdk.core.NetworkMonitor;
import com.kwad.sdk.core.config.C14967c;
import com.kwad.sdk.core.config.C14969e;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.core.webview.p1134b.p1136b.C15234a;
import com.kwad.sdk.core.webview.p1134b.p1136b.C15235b;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15236a;
import com.kwad.sdk.core.webview.p1134b.p1137c.C15237b;
import com.kwad.sdk.crash.utils.C15320b;
import com.kwad.sdk.crash.utils.C15326h;
import com.kwad.sdk.p1152h.p1153a.C15350a;
import com.kwad.sdk.p1152h.p1153a.C15351b;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15527e;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15592br;
import com.kwad.sdk.utils.C15621i;
import com.kwad.sdk.utils.C15637y;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.a */
/* JADX INFO: loaded from: classes5.dex */
public class C15230a {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile C15230a bcC;
    private long alK;
    private Context mContext;
    private volatile boolean mHasInit = false;
    private final List<C15351b> bcD = new CopyOnWriteArrayList();
    private final List<String> bcE = new CopyOnWriteArrayList();
    private final List<String> bcF = new CopyOnWriteArrayList();
    private final NetworkMonitor.InterfaceC14533a bcG = new NetworkMonitor.InterfaceC14533a() { // from class: com.kwad.sdk.core.webview.b.a.2
        @Override // com.kwad.sdk.core.NetworkMonitor.InterfaceC14533a
        /* JADX INFO: renamed from: a */
        public final void mo63292a(NetworkMonitor.NetworkState networkState) {
            if (networkState == NetworkMonitor.NetworkState.NETWORK_WIFI || networkState == NetworkMonitor.NetworkState.NETWORK_MOBILE) {
                C15230a.this.m69529PI();
            }
        }
    };

    private C15230a() {
    }

    /* JADX INFO: renamed from: PH */
    public static C15230a m69506PH() {
        if (bcC == null) {
            synchronized (C15230a.class) {
                try {
                    if (bcC == null) {
                        bcC = new C15230a();
                    }
                } finally {
                }
            }
        }
        return bcC;
    }

    public final synchronized void init(final Context context) {
        if (!this.mHasInit && context != null) {
            this.mContext = ServiceProvider.m70651Ud();
            this.mHasInit = true;
            C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.webview.b.a.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    try {
                        if (C14969e.m68213b(C14967c.aOH)) {
                            C15230a.this.alK = System.currentTimeMillis();
                            C15230a.this.m69523cq(context);
                            C15230a.this.m69529PI();
                            NetworkMonitor.getInstance().m67022a(C15230a.this.mContext, C15230a.this.bcG);
                        }
                    } catch (Throwable th) {
                        ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(th);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: wN */
    public final long m69531wN() {
        return this.alK;
    }

    /* JADX INFO: renamed from: PI */
    public final void m69529PI() {
        if (C14969e.m68176Kb()) {
            C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.webview.b.a.3
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    int i;
                    try {
                        List<C15351b> listM69507PJ = C15230a.this.m69507PJ();
                        if (listM69507PJ != null && !listM69507PJ.isEmpty()) {
                            C15230a.this.m69505M(listM69507PJ);
                            for (C15351b c15351b : listM69507PJ) {
                                if (c15351b != null && c15351b.packageType == 1 && ((i = c15351b.loadType) == 1 || (i == 2 && C15562aq.isWifiConnected(C15230a.this.mContext)))) {
                                    C15230a.this.m69515a(c15351b);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        ((InterfaceC15527e) ServiceProvider.get(InterfaceC15527e.class)).gatherException(th);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m69515a(@NonNull C15351b c15351b) {
        if (this.bcF.contains(c15351b.bgG) || TextUtils.isEmpty(c15351b.packageUrl)) {
            return;
        }
        C15234a.m69545a(c15351b, new C15234a.a() { // from class: com.kwad.sdk.core.webview.b.a.4
            @Override // com.kwad.sdk.core.webview.p1134b.p1136b.C15234a.a
            /* JADX INFO: renamed from: c */
            public final void mo69532c(C15351b c15351b2) {
                C15230a.this.bcF.add(c15351b2.bgG);
                C14994c.m68247d("HybridPackageManager", "download onStart: " + c15351b2.toString());
            }

            @Override // com.kwad.sdk.core.webview.p1134b.p1136b.C15234a.a
            /* JADX INFO: renamed from: d */
            public final void mo69533d(C15351b c15351b2) {
                C14994c.m68247d("HybridPackageManager", "download success: " + c15351b2.toString());
                if (C15235b.m69546a(C15230a.this.mContext, c15351b2)) {
                    C14994c.m68247d("HybridPackageManager", "install success: " + c15351b2.toString());
                    C15230a.this.bcD.add(c15351b2);
                    C15230a c15230a = C15230a.this;
                    c15230a.m69522cp(c15230a.mContext);
                    C15237b.m69558a(c15351b2, 4);
                }
                C15230a.this.bcF.remove(c15351b2.bgG);
            }

            @Override // com.kwad.sdk.core.webview.p1134b.p1136b.C15234a.a
            /* JADX INFO: renamed from: e */
            public final void mo69534e(C15351b c15351b2) {
                C14994c.m68247d("HybridPackageManager", "download failure: " + c15351b2.toString());
                C15230a.this.bcF.remove(c15351b2.bgG);
            }
        });
    }

    @Nullable
    /* JADX INFO: renamed from: ad */
    public final WebResourceResponse m69530ad(String str, String str2) {
        if (!this.mHasInit) {
            return null;
        }
        String strM69555fO = C15236a.m69555fO(str);
        if (!TextUtils.isEmpty(strM69555fO)) {
            C15237b.m69566d(str2, strM69555fO, str);
            WebResourceResponse webResourceResponseM69517ae = m69517ae(strM69555fO, str);
            C15237b.m69567e(str2, strM69555fO, str);
            return webResourceResponseM69517ae;
        }
        return m69526fJ(str);
    }

    /* JADX INFO: renamed from: ae */
    private WebResourceResponse m69517ae(String str, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            C15237b.a aVar = new C15237b.a();
            this.bcE.add(str);
            WebResourceResponse webResourceResponseM69510a = m69510a(str, str2, aVar, false);
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            if (webResourceResponseM69510a != null) {
                C14994c.m68247d("HybridPackageManager", "load success time:" + jCurrentTimeMillis2 + "--url:" + str2);
                C15237b.m69561a(str2, str, 1, "", jCurrentTimeMillis2);
            } else {
                C14994c.m68247d("HybridPackageManager", "load fail errorMsg:" + aVar.msg + "-url:" + str2);
                C15237b.m69561a(str2, str, 2, aVar.msg, jCurrentTimeMillis2);
            }
            return webResourceResponseM69510a;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
            C15237b.m69561a(str2, str, 2, "HybridWebViewClient中 Exception " + Log.getStackTraceString(th), System.currentTimeMillis() - jCurrentTimeMillis);
            return null;
        }
    }

    /* JADX INFO: renamed from: fJ */
    private WebResourceResponse m69526fJ(String str) {
        try {
            C15237b.a aVar = new C15237b.a();
            synchronized (this.bcD) {
                try {
                    Iterator<String> it = this.bcE.iterator();
                    while (it.hasNext()) {
                        WebResourceResponse webResourceResponseM69510a = m69510a(it.next(), str, aVar, true);
                        if (webResourceResponseM69510a != null) {
                            return webResourceResponseM69510a;
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    private WebResourceResponse m69510a(@NonNull String str, String str2, C15237b.a aVar, boolean z) {
        C15351b c15351bM69528fL = m69528fL(str);
        if (c15351bM69528fL == null) {
            C15351b c15351bM69527fK = m69527fK(str);
            if (c15351bM69527fK == null) {
                aVar.msg = "配置文件没有下发该zip资源";
                return null;
            }
            aVar.msg = "资源未下载:" + c15351bM69527fK.loadType;
            m69520b(c15351bM69527fK);
            return null;
        }
        return C15233b.m69536a(this.mContext, str2, c15351bM69528fL, aVar, z);
    }

    /* JADX INFO: renamed from: fK */
    private C15351b m69527fK(String str) {
        List<C15351b> listM69507PJ = m69507PJ();
        if (listM69507PJ != null && !listM69507PJ.isEmpty()) {
            for (C15351b c15351b : listM69507PJ) {
                if (C15592br.isEquals(str, c15351b.bgG)) {
                    return c15351b;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: fL */
    private C15351b m69528fL(String str) {
        synchronized (this.bcD) {
            try {
                if (!TextUtils.isEmpty(str) && this.bcD.size() > 0) {
                    for (C15351b c15351b : this.bcD) {
                        if (TextUtils.equals(str, c15351b.bgG)) {
                            return c15351b;
                        }
                    }
                    return null;
                }
                return null;
            } finally {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    /* JADX INFO: renamed from: PJ */
    public List<C15351b> m69507PJ() {
        List<C15350a> list;
        List<C15351b> list2;
        SdkConfigData sdkConfigDataM68124JS = C14969e.m68124JS();
        if (sdkConfigDataM68124JS == null || (list = sdkConfigDataM68124JS.h5PreloadConfigs) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (C15350a c15350a : list) {
            if (c15350a != null && (list2 = c15350a.bgF) != null) {
                for (C15351b c15351b : list2) {
                    m69516a(c15351b, c15350a);
                    if (c15351b.isValid()) {
                        arrayList.add(c15351b);
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    private void m69516a(C15351b c15351b, C15350a c15350a) {
        c15351b.bgG = c15350a.sceneId;
        if (TextUtils.isEmpty(c15351b.packageUrl)) {
            return;
        }
        String strM69556fP = C15236a.m69556fP(c15351b.packageUrl);
        if (TextUtils.isEmpty(strM69556fP)) {
            return;
        }
        c15351b.bgH = strM69556fP;
        c15351b.bgI = C15236a.m69548L(this.mContext, strM69556fP);
    }

    /* JADX INFO: renamed from: b */
    private void m69520b(@NonNull final C15351b c15351b) {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.webview.b.a.5
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                C15351b c15351b2 = c15351b;
                if (c15351b2 != null) {
                    C15230a.this.m69515a(c15351b2);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public void m69505M(List<C15351b> list) {
        synchronized (this.bcD) {
            try {
                m69523cq(this.mContext);
                for (C15351b c15351b : this.bcD) {
                    if (list.contains(c15351b)) {
                        if (C15637y.m71474hH(C15236a.m69550N(this.mContext, c15351b.bgH))) {
                            list.remove(c15351b);
                        }
                    } else {
                        C15637y.m71465ad(new File(c15351b.bgI));
                        this.bcD.remove(c15351b);
                    }
                }
                m69522cp(this.mContext);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cp */
    public void m69522cp(Context context) {
        String string;
        FileOutputStream fileOutputStream;
        synchronized (this.bcD) {
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    File fileM69553ct = C15236a.m69553ct(context);
                    string = C15548ac.m70812Y(this.bcD).toString();
                    fileOutputStream = new FileOutputStream(fileM69553ct);
                } catch (Exception unused) {
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                fileOutputStream.write(string.getBytes());
                C15320b.closeQuietly(fileOutputStream);
            } catch (Exception unused2) {
                fileOutputStream2 = fileOutputStream;
                C14994c.m68249e("updatePackageIndexFile", "read packageIndex file error");
                C15320b.closeQuietly(fileOutputStream2);
            } catch (Throwable th2) {
                th = th2;
                fileOutputStream2 = fileOutputStream;
                C15320b.closeQuietly(fileOutputStream2);
                throw th;
            }
            this.bcE.clear();
            for (C15351b c15351b : this.bcD) {
                if (c15351b.bgK) {
                    this.bcE.add(c15351b.bgG);
                }
            }
        }
    }

    @Deprecated
    /* JADX INFO: renamed from: a */
    private static List<C15351b> m69511a(String str, @NonNull InterfaceC14960c<C15351b> interfaceC14960c) {
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return arrayList;
        }
        try {
            JSONArray jSONArray = new JSONArray(str);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                C15351b c15351b = (C15351b) interfaceC14960c.mo66964IA();
                c15351b.parseJson(jSONObject);
                arrayList.add(c15351b);
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: cq */
    public void m69523cq(Context context) {
        FileInputStream fileInputStream;
        List<C15351b> listM69511a;
        synchronized (this.bcD) {
            FileInputStream fileInputStream2 = null;
            List<C15351b> list = null;
            FileInputStream fileInputStream3 = null;
            try {
                File fileM69553ct = C15236a.m69553ct(context);
                if (C15637y.m71444Q(fileM69553ct)) {
                    fileInputStream = new FileInputStream(fileM69553ct);
                    try {
                        try {
                            listM69511a = m69511a(C15326h.m69882b(new InputStreamReader(fileInputStream)), new InterfaceC14960c<C15351b>() { // from class: com.kwad.sdk.core.webview.b.a.6
                                @Override // com.kwad.sdk.core.InterfaceC14960c
                                /* JADX INFO: renamed from: IA */
                                public final /* synthetic */ InterfaceC14555b mo66964IA() {
                                    return m69535PK();
                                }

                                /* JADX INFO: renamed from: PK */
                                private static C15351b m69535PK() {
                                    return new C15351b();
                                }
                            });
                            fileInputStream3 = fileInputStream;
                        } catch (Exception e) {
                            e = e;
                            e.printStackTrace();
                            C15320b.closeQuietly(fileInputStream);
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        C15320b.closeQuietly(fileInputStream2);
                        throw th;
                    }
                } else {
                    listM69511a = null;
                }
                C15320b.closeQuietly(fileInputStream3);
                list = listM69511a;
            } catch (Exception e2) {
                e = e2;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                C15320b.closeQuietly(fileInputStream2);
                throw th;
            }
            if (list != null) {
                this.bcD.clear();
                this.bcD.addAll(list);
            }
            this.bcE.clear();
            for (C15351b c15351b : this.bcD) {
                if (!C15637y.m71474hH(C15236a.m69550N(this.mContext, c15351b.bgH))) {
                    this.bcD.remove(c15351b);
                }
                if (c15351b.bgK) {
                    this.bcE.add(c15351b.bgG);
                }
            }
        }
    }
}
