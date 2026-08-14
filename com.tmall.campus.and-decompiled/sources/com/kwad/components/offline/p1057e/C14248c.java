package com.kwad.components.offline.p1057e;

import android.content.Context;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import com.ksad.annotation.invoker.InvokeBy;
import com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13783a;
import com.kwad.components.core.offline.p1008a.p1014f.InterfaceC13786c;
import com.kwad.components.core.offline.p1016b.AbstractC13787a;
import com.kwad.components.core.offline.p1016b.C13810b;
import com.kwad.components.core.request.AbstractC13946i;
import com.kwad.components.core.request.C13945h;
import com.kwad.components.offline.api.InitCallBack;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import com.kwad.components.offline.api.p1051tk.ITkOfflineCompo;
import com.kwad.components.offline.api.p1051tk.TkLoggerReporter;
import com.kwad.components.offline.api.p1051tk.model.report.TKDownloadMsg;
import com.kwad.library.solder.lib.C14377i;
import com.kwad.sdk.C15472o;
import com.kwad.sdk.components.C14513d;
import com.kwad.sdk.core.p1118h.C15045a;
import com.kwad.sdk.core.response.model.SdkConfigData;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15621i;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: com.kwad.components.offline.e.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C14248c extends AbstractC13787a<ITkOfflineCompo> {
    private static long axV;
    private final List<InterfaceC13783a> axU;
    private final AtomicBoolean axW;

    public /* synthetic */ C14248c(byte b) {
        this();
    }

    /* JADX INFO: renamed from: com.kwad.components.offline.e.c$a */
    public static final class a {
        private static final C14248c ayg = new C14248c(0);
    }

    /* JADX INFO: renamed from: At */
    public static C14248c m65551At() {
        return a.ayg;
    }

    private C14248c() {
        this.axU = new CopyOnWriteArrayList();
        this.axW = new AtomicBoolean(false);
    }

    @InvokeBy(invokerClass = C13810b.class, methodId = "initOC")
    /* JADX INFO: renamed from: aV */
    public static void m65556aV(Context context) {
        axV = SystemClock.elapsedRealtime();
        m65551At().init(context);
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final boolean isEnabled() {
        return C15045a.m68521Oy();
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: ty */
    public final String mo63994ty() {
        return "TK";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    public final String getTag() {
        return "TkInitModule";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tz */
    public final String mo63995tz() {
        return ITkOfflineCompo.PACKAGE_NAME;
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tA */
    public final String mo63988tA() {
        return "5.4.10.1";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tB */
    public final String mo63989tB() {
        return "https://p2-lm.adkwai.com/udata/pkg/KS-Android-KSAdSDk/offline_components/tk/ks_so-tachikomaNoSoRelease-5.4.10.1-d7b01836ac-302.zip";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tC */
    public final String mo63990tC() {
        return "3417a286b580c59aea51c52aac97f996";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tD */
    public final String mo63991tD() {
        return "ks_tk_54101";
    }

    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: tE */
    public final String mo63992tE() {
        return ITkOfflineCompo.IMPL;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.kwad.components.core.offline.p1016b.AbstractC13787a
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void mo63986a(Context context, boolean z, ITkOfflineCompo iTkOfflineCompo) {
        iTkOfflineCompo.init(context, new C14249d(), new AnonymousClass1(iTkOfflineCompo, z, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - axV, context));
    }

    /* JADX INFO: renamed from: com.kwad.components.offline.e.c$1, reason: invalid class name */
    public class AnonymousClass1 implements InitCallBack {
        final /* synthetic */ ITkOfflineCompo axX;
        final /* synthetic */ boolean axY;
        final /* synthetic */ long axZ;
        final /* synthetic */ long aya;

        /* JADX INFO: renamed from: dK */
        final /* synthetic */ Context f59539dK;

        public AnonymousClass1(ITkOfflineCompo iTkOfflineCompo, boolean z, long j, long j2, Context context) {
            this.axX = iTkOfflineCompo;
            this.axY = z;
            this.axZ = j;
            this.aya = j2;
            this.f59539dK = context;
        }

        @Override // com.kwad.components.offline.api.InitCallBack
        public final void onSuccess(boolean z) {
            try {
                final C14246b c14246b = new C14246b(this.axX);
                C14513d.m67000a(InterfaceC13786c.class, c14246b);
                C14248c.this.axW.set(true);
                int i = z ? 2 : 1;
                int i2 = this.axY ? 2 : 1;
                C14248c.this.m65557b(i, i2, SystemClock.elapsedRealtime() - this.axZ, this.aya);
                TkLoggerReporter.get().reportTKSOLoad(ILoggerReporter.Category.APM_LOG, new TKDownloadMsg().setDownloadState(3).setOfflineLoadTime(this.aya).setSoLoadTime(SystemClock.elapsedRealtime() - this.axZ).setInitSdkTimeConsuming(SystemClock.elapsedRealtime() - C15472o.m70427Gs().m70450GW()).setThreadPoolCoreSize(C14377i.m66273DQ().m66280DK().m66231El()).setOfflineSource(i2).setSoSource(i).toJson());
                C14248c.this.m63993tx();
                C13945h.m64628b(new AbstractC13946i() { // from class: com.kwad.components.offline.e.c.1.1
                    @Override // com.kwad.components.core.request.AbstractC13946i, com.kwad.components.core.request.C13945h.a
                    /* JADX INFO: renamed from: d */
                    public final void mo64640d(@NonNull final SdkConfigData sdkConfigData) {
                        super.mo64640d(sdkConfigData);
                        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.offline.e.c.1.1.1
                            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                            public final void doTask() {
                                C261551 c261551 = C261551.this;
                                c14246b.onConfigRefresh(AnonymousClass1.this.f59539dK, sdkConfigData.toJson());
                            }
                        });
                    }
                });
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }

        @Override // com.kwad.components.offline.api.InitCallBack
        public final void onError(int i) {
            C14248c.this.m63987bq(i);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m65559a(InterfaceC13783a interfaceC13783a) {
        if (interfaceC13783a == null) {
            return;
        }
        try {
            if (this.axW.get()) {
                interfaceC13783a.mo62692a(1, 1, 0L, 0L);
            }
            this.axU.add(interfaceC13783a);
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m65560b(InterfaceC13783a interfaceC13783a) {
        if (interfaceC13783a == null) {
            return;
        }
        this.axU.remove(interfaceC13783a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public void m65557b(int i, int i2, long j, long j2) {
        Iterator<InterfaceC13783a> it = this.axU.iterator();
        while (it.hasNext()) {
            try {
                it.next().mo62692a(i, i2, j, j2);
            } catch (Throwable th) {
                ServiceProvider.reportSdkCaughtException(th);
            }
        }
    }
}
