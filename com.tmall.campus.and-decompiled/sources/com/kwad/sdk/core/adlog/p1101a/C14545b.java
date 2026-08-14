package com.kwad.sdk.core.adlog.p1101a;

import androidx.annotation.Nullable;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.InterfaceC14960c;
import com.kwad.sdk.core.adlog.C14543a;
import com.kwad.sdk.core.adlog.C14547b;
import com.kwad.sdk.core.adlog.p1102b.C14548a;
import com.kwad.sdk.core.adlog.p1103c.C14553a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15530h;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15548ac;
import com.kwad.sdk.utils.C15563ar;
import com.kwad.sdk.utils.C15599by;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.adlog.a.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14545b {
    private final C14546c aLR;
    private final List<C14544a> aLS;

    public /* synthetic */ C14545b(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.sdk.core.adlog.a.b$a */
    public static final class a {
        private static final C14545b aLU = new C14545b(0);
    }

    private C14545b() {
        this.aLS = new CopyOnWriteArrayList();
        this.aLR = (C14546c) C15548ac.m70818b(((InterfaceC15530h) ServiceProvider.get(InterfaceC15530h.class)).mo70155Gh(), new InterfaceC14960c<C14546c>() { // from class: com.kwad.sdk.core.adlog.a.b.1
            @Override // com.kwad.sdk.core.InterfaceC14960c
            /* JADX INFO: renamed from: IA */
            public final /* synthetic */ InterfaceC14555b mo66964IA() {
                return m67074Jb();
            }

            /* JADX INFO: renamed from: Jb */
            private static C14546c m67074Jb() {
                return new C14546c();
            }
        });
    }

    /* JADX INFO: renamed from: IV */
    public static C14545b m67065IV() {
        return a.aLU;
    }

    /* JADX INFO: renamed from: a */
    public final void m67073a(@Nullable C14544a c14544a, String str, JSONObject jSONObject, C14553a c14553a, int i, String str2) {
        try {
            if (m67067IZ()) {
                return;
            }
            if (!m67068Ja() || m67070d(c14553a)) {
                if (c14544a == null) {
                    if (c14553a != null) {
                        C14543a.a aVar = c14553a.m67205Jg() == null ? new C14543a.a() : c14553a.m67205Jg();
                        aVar.aLf = 1;
                        c14553a.m67206a(aVar);
                        C15548ac.putValue(jSONObject, "clientExtData", c14553a.f59590QZ.toJson().toString());
                    }
                    c14544a = C14544a.m67058IU().m67062dW(str).m67064j(jSONObject).m67060c(c14553a).m67059ay(System.currentTimeMillis());
                }
                c14544a.m67061dJ(i).m67063dX(str2);
                C14548a.m67081a(c14544a, this.aLR, this.aLS.size());
                int i2 = c14544a.retryCount;
                C14546c c14546c = this.aLR;
                if (i2 >= c14546c.aLW) {
                    C14548a.m67087c(c14544a, c14546c, this.aLS.size());
                    C14994c.m68254i("AdLogCacheManager", "addCache fail limit retryCount: " + c14544a.retryCount + ", log: " + c14544a);
                    return;
                }
                if (this.aLS.size() >= this.aLR.aLY) {
                    C14544a c14544aM67066IX = m67066IX();
                    C14994c.m68254i("AdLogCacheManager", "addCache limit size: " + this.aLS.size() + ", remove log：" + c14544aM67066IX);
                    C14548a.m67089e(c14544aM67066IX, this.aLR, this.aLS.size());
                }
                m67069a(c14544a);
                C14994c.m68254i("AdLogCacheManager", "addCache success size: " + this.aLS.size() + ", log: " + c14544a);
                C14548a.m67085b(c14544a, this.aLR, this.aLS.size());
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: IW */
    public final void m67071IW() {
        try {
            if (m67067IZ() || C15563ar.m71001R(this.aLS)) {
                return;
            }
            C15599by.runOnUiThread(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.adlog.a.b.2
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    C14547b.m67076IS();
                }
            });
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m67069a(C14544a c14544a) {
        this.aLS.add(c14544a);
    }

    @Nullable
    /* JADX INFO: renamed from: IX */
    private synchronized C14544a m67066IX() {
        if (C15563ar.m71001R(this.aLS)) {
            return null;
        }
        return this.aLS.remove(0);
    }

    @Nullable
    /* JADX INFO: renamed from: IY */
    public final C14544a m67072IY() {
        C14544a c14544aM67066IX = m67066IX();
        if (c14544aM67066IX == null) {
            return null;
        }
        C14548a.m67088d(c14544aM67066IX, this.aLR, this.aLS.size());
        long jCurrentTimeMillis = System.currentTimeMillis() - c14544aM67066IX.aLO;
        C14546c c14546c = this.aLR;
        if (jCurrentTimeMillis > c14546c.aLX * 1000) {
            C14548a.m67086b(c14544aM67066IX, c14546c, this.aLS.size(), jCurrentTimeMillis);
            C14994c.m68254i("AdLogCacheManager", "getCache fail expired cacheTime: " + jCurrentTimeMillis + ", adLogCache：" + c14544aM67066IX);
            return null;
        }
        c14544aM67066IX.retryCount++;
        C14548a.m67082a(c14544aM67066IX, c14546c, this.aLS.size(), jCurrentTimeMillis);
        C14994c.m68254i("AdLogCacheManager", "getCache success：" + c14544aM67066IX);
        return c14544aM67066IX;
    }

    /* JADX INFO: renamed from: IZ */
    private boolean m67067IZ() {
        C14546c c14546c = this.aLR;
        return c14546c == null || !c14546c.aLV;
    }

    /* JADX INFO: renamed from: Ja */
    private boolean m67068Ja() {
        C14546c c14546c = this.aLR;
        return c14546c != null && c14546c.aLZ;
    }

    /* JADX INFO: renamed from: d */
    private static boolean m67070d(C14553a c14553a) {
        if (c14553a == null) {
            return false;
        }
        int i = c14553a.aKI;
        return i == 1 || i == 2;
    }
}
