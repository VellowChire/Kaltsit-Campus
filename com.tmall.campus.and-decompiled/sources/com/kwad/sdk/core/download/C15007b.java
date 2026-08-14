package com.kwad.sdk.core.download;

import android.content.Context;
import android.text.TextUtils;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.AbstractC14441b;
import com.kwad.sdk.C14444c;
import com.kwad.sdk.DownloadTask;
import com.kwad.sdk.InterfaceC15329d;
import com.kwad.sdk.app.C14440b;
import com.kwad.sdk.app.InterfaceC14439a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.p1151g.InterfaceC15341a;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.LruHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: renamed from: com.kwad.sdk.core.download.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C15007b {
    public static final WeakHashMap<String, Integer> aRY = new WeakHashMap<>();
    private static final Map<String, Integer> aRZ = Collections.synchronizedMap(new LruHashMap(10));
    private static final Map<String, String> aSa = new LruHashMap(10);
    private final WeakHashMap<InterfaceC15011c, AdTemplate> aKQ;
    private final Map<InterfaceC15011c, AdTemplate> aKR;
    private final InterfaceC14439a aSb;
    private volatile boolean mHasInit;

    /* JADX INFO: renamed from: com.kwad.sdk.core.download.b$a */
    public static final class a {
        static final C15007b aSj = new C15007b(0);
    }

    public /* synthetic */ C15007b(byte b) {
        this();
    }

    private C15007b() {
        WeakHashMap<InterfaceC15011c, AdTemplate> weakHashMap = new WeakHashMap<>();
        this.aKQ = weakHashMap;
        this.aKR = Collections.synchronizedMap(weakHashMap);
        this.mHasInit = false;
        this.aSb = new InterfaceC14439a() { // from class: com.kwad.sdk.core.download.b.6
            @Override // com.kwad.sdk.app.InterfaceC14439a
            /* JADX INFO: renamed from: V */
            public final void mo61853V(String str) {
                C15007b.this.m68370eF(str);
            }

            @Override // com.kwad.sdk.app.InterfaceC14439a
            /* JADX INFO: renamed from: W */
            public final void mo61854W(String str) {
                C15007b.this.m68369de(str);
            }
        };
    }

    /* JADX INFO: renamed from: Lz */
    public static C15007b m68362Lz() {
        return a.aSj;
    }

    public final synchronized void init(Context context) {
        if (!this.mHasInit && context != null) {
            C14444c.m66614Ey().m66624a(new AbstractC14441b() { // from class: com.kwad.sdk.core.download.b.1
                @Override // com.kwad.sdk.AbstractC14441b, com.kwad.sdk.AbstractC14386a
                /* JADX INFO: renamed from: b */
                public final void mo66298b(DownloadTask downloadTask) {
                    if (downloadTask.getSmallFileSoFarBytes() == 0) {
                        if (C14250a.f59543pe.booleanValue()) {
                            C14994c.m68247d("DownloadStatusManager", "onDownloadStart(), id=" + m68386l(downloadTask));
                        }
                        C15007b.this.m68384ez(m68386l(downloadTask));
                    }
                }

                @Override // com.kwad.sdk.AbstractC14441b, com.kwad.sdk.AbstractC14386a
                /* JADX INFO: renamed from: a */
                public final void mo66296a(DownloadTask downloadTask, int i, int i2) {
                    C15007b.this.m68376a(m68386l(downloadTask), i2 > 0 ? (int) ((i * 100.0f) / i2) : 0, i, i2);
                }

                @Override // com.kwad.sdk.AbstractC14441b, com.kwad.sdk.AbstractC14386a
                /* JADX INFO: renamed from: a */
                public final void mo66295a(DownloadTask downloadTask) {
                    C15007b.this.m68373S(m68386l(downloadTask), downloadTask.getTargetFilePath());
                }

                @Override // com.kwad.sdk.AbstractC14441b, com.kwad.sdk.AbstractC14386a
                /* JADX INFO: renamed from: c */
                public final void mo66299c(DownloadTask downloadTask) {
                    C15007b.this.m68379eA(m68386l(downloadTask));
                }

                @Override // com.kwad.sdk.AbstractC14441b, com.kwad.sdk.AbstractC14386a
                /* JADX INFO: renamed from: a */
                public final void mo66297a(DownloadTask downloadTask, Throwable th) {
                    String str;
                    if (th != null && th.getStackTrace().length > 0) {
                        str = th.getMessage() + " @ " + th.getStackTrace()[0].getFileName() + th.getStackTrace()[0].getClassName() + th.getStackTrace()[0].getLineNumber();
                    } else {
                        str = "";
                    }
                    C15007b.this.m68378c(m68386l(downloadTask), 0, str);
                }

                @Override // com.kwad.sdk.AbstractC14441b, com.kwad.sdk.AbstractC14386a
                /* JADX INFO: renamed from: d */
                public final void mo66300d(DownloadTask downloadTask) {
                    C15007b.this.m68381eC(m68386l(downloadTask));
                }

                @Override // com.kwad.sdk.AbstractC14441b, com.kwad.sdk.AbstractC14386a
                /* JADX INFO: renamed from: e */
                public final void mo66301e(DownloadTask downloadTask) {
                    String strM68386l = m68386l(downloadTask);
                    int i = downloadTask.downloadType;
                    if (i != 0) {
                        C15007b.aRY.put(strM68386l, Integer.valueOf(i));
                    }
                    C15007b.this.m68380eB(strM68386l);
                }

                @Override // com.kwad.sdk.AbstractC14441b, com.kwad.sdk.AbstractC14386a
                /* JADX INFO: renamed from: f */
                public final void mo66302f(DownloadTask downloadTask) {
                    C15007b.this.m68383eE(m68386l(downloadTask));
                }

                /* JADX INFO: renamed from: l */
                private static String m68386l(DownloadTask downloadTask) {
                    String url = downloadTask.getUrl();
                    String str = (String) C15007b.aSa.get(url);
                    if (!TextUtils.isEmpty(str)) {
                        return str;
                    }
                    String strMd5 = C15559an.md5(downloadTask.getUrl());
                    C15007b.aSa.put(url, strMd5);
                    return strMd5;
                }
            });
            C14440b.m66581HO().m66607a(this.aSb);
            this.mHasInit = true;
        }
    }

    /* JADX INFO: renamed from: bS */
    public final synchronized void m68377bS(Context context) {
        if (!this.mHasInit || context == null) {
            return;
        }
        try {
            C14440b.m66581HO().m66608b(this.aSb);
            this.aKR.clear();
            this.mHasInit = false;
        } catch (Throwable th) {
            C14994c.printStackTraceOnly(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m68375a(InterfaceC15011c interfaceC15011c, AdTemplate adTemplate) {
        this.aKR.put(interfaceC15011c, adTemplate);
    }

    /* JADX INFO: renamed from: a */
    public final void m68374a(InterfaceC15011c interfaceC15011c) {
        this.aKR.remove(interfaceC15011c);
    }

    /* JADX INFO: renamed from: ey */
    public static int m68371ey(String str) {
        Integer num;
        if (TextUtils.isEmpty(str) || (num = aRZ.get(str)) == null) {
            return 0;
        }
        return num.intValue();
    }

    /* JADX INFO: renamed from: ez */
    public final void m68384ez(final String str) {
        aRZ.put(str, 1);
        final C15013e c15013e = new C15013e();
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.7
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63295a(str, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m68376a(final String str, final int i, final int i2, final int i3) {
        aRZ.put(str, 2);
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.8
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63293a(str, i, i2, i3);
            }
        });
    }

    /* JADX INFO: renamed from: S */
    public final void m68373S(final String str, final String str2) {
        final C15013e c15013e = new C15013e();
        aRZ.put(str, 8);
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.9
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63296a(str, str2, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: c */
    public final void m68378c(final String str, int i, final String str2) {
        aRZ.put(str, 7);
        final C15013e c15013e = new C15013e();
        final int i2 = 0;
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.10
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63294a(str, i2, str2, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: eA */
    public final void m68379eA(final String str) {
        final C15013e c15013e = new C15013e();
        aRZ.put(str, 4);
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.11
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63300b(str, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: eB */
    public final void m68380eB(final String str) {
        final C15013e c15013e = new C15013e();
        aRZ.put(str, 1);
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.12
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63303c(str, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: eC */
    public final void m68381eC(final String str) {
        final C15013e c15013e = new C15013e();
        aRZ.put(str, 5);
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.13
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63305d(str, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: eD */
    public final void m68382eD(final String str) {
        final C15013e c15013e = new C15013e();
        aRZ.put(str, 9);
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.14
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63306e(str, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: V */
    private void m68363V(final String str) {
        final C15013e c15013e = new C15013e();
        m68368b(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.2
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                String strMo63314qo = interfaceC15011c.mo63314qo();
                C15007b.aRZ.put(strMo63314qo, 12);
                interfaceC15011c.mo63301b(strMo63314qo, str, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: W */
    private void m68364W(final String str) {
        final C15013e c15013e = new C15013e();
        m68368b(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.3
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                String strMo63314qo = interfaceC15011c.mo63314qo();
                C15007b.aRZ.put(strMo63314qo, 0);
                interfaceC15011c.mo63308f(strMo63314qo, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public final void m68385g(final String str, final Throwable th) {
        final C15013e c15013e = new C15013e();
        aRZ.put(str, 11);
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.4
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63297a(str, th, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: eE */
    public final void m68383eE(final String str) {
        final C15013e c15013e = new C15013e();
        m68366a(str, new InterfaceC15341a<InterfaceC15011c>() { // from class: com.kwad.sdk.core.download.b.5
            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.sdk.p1151g.InterfaceC15341a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void accept(InterfaceC15011c interfaceC15011c) {
                interfaceC15011c.mo63309g(str, c15013e);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private void m68366a(String str, InterfaceC15341a<InterfaceC15011c> interfaceC15341a) {
        Set<InterfaceC15011c> setKeySet = this.aKR.keySet();
        synchronized (this.aKR) {
            for (InterfaceC15011c interfaceC15011c : setKeySet) {
                if (interfaceC15011c != null && TextUtils.equals(interfaceC15011c.mo63314qo(), str)) {
                    try {
                        interfaceC15341a.accept(interfaceC15011c);
                    } catch (Exception e) {
                        C14994c.printStackTrace(e);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m68368b(String str, InterfaceC15341a<InterfaceC15011c> interfaceC15341a) {
        Set<InterfaceC15011c> setKeySet = this.aKR.keySet();
        synchronized (this.aKR) {
            for (InterfaceC15011c interfaceC15011c : setKeySet) {
                if (interfaceC15011c != null && TextUtils.equals(str, interfaceC15011c.mo63315qp())) {
                    try {
                        interfaceC15341a.accept(interfaceC15011c);
                    } catch (Exception e) {
                        C14994c.printStackTrace(e);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: FA */
    public final List<AdTemplate> m68372FA() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.aKR) {
            try {
                for (AdTemplate adTemplate : this.aKR.values()) {
                    if (adTemplate != null) {
                        arrayList.add(adTemplate);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: eF */
    public void m68370eF(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m68363V(str);
        InterfaceC15329d interfaceC15329dM66620EA = C14444c.m66614Ey().m66620EA();
        if (interfaceC15329dM66620EA != null) {
            interfaceC15329dM66620EA.mo68416cM(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: de */
    public void m68369de(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        m68364W(str);
    }
}
