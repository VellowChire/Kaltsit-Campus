package com.kwad.components.core.offline.p1016b;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.kwad.components.core.C13568a;
import com.kwad.components.core.offline.moitor.C13819a;
import com.kwad.components.core.offline.moitor.C13821c;
import com.kwad.components.offline.api.IOfflineCompo;
import com.kwad.library.p1070b.C14336a;
import com.kwad.library.solder.lib.C14377i;
import com.kwad.library.solder.lib.ext.InterfaceC14370b;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1076b.C14358a;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.library.solder.p1074a.C14349a;
import com.kwad.sdk.core.network.idc.C15090a;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.service.ServiceProvider;

/* JADX INFO: renamed from: com.kwad.components.core.offline.b.a */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC13787a<T extends IOfflineCompo<?>> {

    /* JADX INFO: renamed from: Kk */
    private long f59333Kk;
    private String abp = "";

    /* JADX INFO: renamed from: a */
    public abstract void mo63986a(Context context, boolean z, T t);

    public abstract String getTag();

    public abstract boolean isEnabled();

    /* JADX INFO: renamed from: tA */
    public abstract String mo63988tA();

    /* JADX INFO: renamed from: tB */
    public abstract String mo63989tB();

    /* JADX INFO: renamed from: tC */
    public abstract String mo63990tC();

    /* JADX INFO: renamed from: tD */
    public abstract String mo63991tD();

    /* JADX INFO: renamed from: tE */
    public abstract String mo63992tE();

    /* JADX INFO: renamed from: ty */
    public abstract String mo63994ty();

    /* JADX INFO: renamed from: tz */
    public abstract String mo63995tz();

    public final void init(Context context) {
        try {
            if (isEnabled()) {
                this.f59333Kk = SystemClock.elapsedRealtime();
                C13819a.m64090c(mo63994ty(), getDuration());
                C14994c.m68247d(getTag(), "init start");
                m63982aB(context);
                return;
            }
            try {
                C14994c.m68247d(getTag(), "del start");
                C14349a.m66134o(context, mo63995tz());
            } catch (Throwable unused) {
            }
        } catch (Throwable th) {
            ServiceProvider.reportSdkCaughtException(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long getDuration() {
        return SystemClock.elapsedRealtime() - this.f59333Kk;
    }

    /* JADX INFO: renamed from: aB */
    private void m63982aB(final Context context) {
        if (C13568a.f58456OA.booleanValue()) {
            C14994c.m68247d(getTag(), "init start disableOffline");
            m63980a(context, false, getClass().getClassLoader());
            return;
        }
        C14363b c14363bM63984tv = m63984tv();
        C14994c.m68247d(getTag(), "load component start pluginInfo: " + c14363bM63984tv);
        C14349a.m66131a(context, c14363bM63984tv, new InterfaceC14370b.a() { // from class: com.kwad.components.core.offline.b.a.1
            long abq;

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo64004a(C14358a c14358a, C14336a c14336a) {
                super.mo64004a(c14358a, c14336a);
                C14994c.m68247d(AbstractC13787a.this.getTag(), "load component resource success");
                C13819a.m64087a(AbstractC13787a.this.mo63994ty(), AbstractC13787a.this.getDuration(), AbstractC13787a.this.abp);
                AbstractC13787a.this.m63980a(context, !"LOCAL".equals(r4.abp), c14336a.m66074DG());
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo64008d(C14358a c14358a) {
                super.mo64008d(c14358a);
                C14994c.m68247d(AbstractC13787a.this.getTag(), "update component resource success");
                C13821c.m64102a(AbstractC13787a.this.mo63994ty(), AbstractC13787a.this.getDuration(), SystemClock.elapsedRealtime() - this.abq, AbstractC13787a.this.abp);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo64005a(C14358a c14358a, PluginError pluginError) {
                super.mo64005a(c14358a, pluginError);
                if (c14358a.getState() == 1) {
                    C13821c.m64103b(AbstractC13787a.this.mo63994ty(), AbstractC13787a.this.getDuration(), pluginError.getCode(), AbstractC13787a.this.abp, pluginError.getMessage());
                }
                C13819a.m64086a(AbstractC13787a.this.mo63994ty(), AbstractC13787a.this.getDuration(), pluginError.getCode(), "cmp_load_error " + pluginError.getMessage(), AbstractC13787a.this.abp);
                C14994c.m68247d(AbstractC13787a.this.getTag(), "load component resource failed error: " + pluginError);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void mo64006b(C14358a c14358a) {
                super.mo64006b(c14358a);
                C14994c.m68247d(AbstractC13787a.this.getTag(), "install component resource start");
                C13819a.m64089b(AbstractC13787a.this.mo63994ty(), AbstractC13787a.this.getDuration(), AbstractC13787a.this.abp);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void mo64003a(C14358a c14358a) {
                super.mo64003a(c14358a);
                C14994c.m68247d(AbstractC13787a.this.getTag(), "install component resource success");
                C13819a.m64092c(AbstractC13787a.this.mo63994ty(), AbstractC13787a.this.getDuration(), AbstractC13787a.this.abp);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public void mo64009e(C14358a c14358a) {
                super.mo64009e(c14358a);
                this.abq = SystemClock.elapsedRealtime();
                AbstractC13787a.this.abp = c14358a.m66173Eg() ? "ASSETS" : "NETWORK";
                C14994c.m68247d(AbstractC13787a.this.getTag(), "update component resource start");
                C13821c.m64104d(AbstractC13787a.this.mo63994ty(), AbstractC13787a.this.getDuration(), AbstractC13787a.this.abp);
            }

            /* JADX INFO: Access modifiers changed from: private */
            @Override // com.kwad.library.solder.lib.ext.InterfaceC14370b.b, com.kwad.library.solder.lib.ext.InterfaceC14370b
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public void mo64007c(C14358a c14358a) {
                super.mo64007c(c14358a);
                C14994c.m68247d(AbstractC13787a.this.getTag(), "load component resource start");
                AbstractC13787a.this.abp = "LOCAL";
                C13819a.m64088b(AbstractC13787a.this.mo63994ty(), AbstractC13787a.this.getDuration(), c14358a.m66164DX().mo66158DK().m66231El());
            }
        });
    }

    /* JADX INFO: renamed from: tv */
    private C14363b m63984tv() {
        C14363b c14363b = new C14363b();
        c14363b.aFr = mo63995tz();
        c14363b.enable = true;
        c14363b.aFv = false;
        c14363b.aFs = C15090a.m68628Mo().m68651eQ(mo63989tB());
        c14363b.version = mo63988tA();
        c14363b.aFu = mo63990tC();
        if (C13568a.f58459OD.booleanValue()) {
            c14363b.aEU = mo63991tD();
            c14363b.aEV = true;
        }
        if (TextUtils.isEmpty(mo63990tC()) || TextUtils.isEmpty(mo63995tz()) || TextUtils.isEmpty(mo63988tA()) || TextUtils.isEmpty(mo63989tB())) {
            C13819a.m64086a(mo63994ty(), getDuration(), 6001, "buildRemotePlugInfo error", this.abp);
        }
        return c14363b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m63980a(Context context, boolean z, ClassLoader classLoader) {
        m63985tw();
        String strMo63992tE = mo63992tE();
        try {
            IOfflineCompo iOfflineCompo = (IOfflineCompo) classLoader.loadClass(strMo63992tE).newInstance();
            C14994c.m68247d(getTag(), "load component instance success: " + iOfflineCompo.getClass().getName() + ", loadFromNet:" + z + ", classLoader:" + classLoader);
            mo63986a(context, z, iOfflineCompo);
        } catch (Throwable th) {
            C13819a.m64086a(mo63994ty(), getDuration(), 4005, "loadClass error", this.abp);
            C14994c.m68250e(getTag(), "loadClass or instance failed: " + strMo63992tE, th);
        }
    }

    /* JADX INFO: renamed from: tw */
    private void m63985tw() {
        C14994c.m68247d(getTag(), "init component start cost: " + getDuration());
        C13819a.m64093d(mo63994ty(), getDuration());
    }

    /* JADX INFO: renamed from: tx */
    public final void m63993tx() {
        C14994c.m68247d(getTag(), "init component success cost: " + getDuration());
        C13819a.m64091c(mo63994ty(), getDuration(), C14377i.m66273DQ().m66280DK().m66231El());
    }

    /* JADX INFO: renamed from: bq */
    public final void m63987bq(int i) {
        C14994c.m68247d(getTag(), "init component error time: " + getDuration());
        C13819a.m64086a(mo63994ty(), getDuration(), 5001, "cmp_init_error, errorCode:" + i, this.abp);
    }
}
