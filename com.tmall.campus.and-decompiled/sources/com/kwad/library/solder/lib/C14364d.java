package com.kwad.library.solder.lib;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14351a;
import com.kwad.library.solder.lib.p1075a.AbstractC14355e;
import com.kwad.library.solder.lib.p1075a.InterfaceC14353c;
import com.kwad.library.solder.lib.p1075a.InterfaceC14354d;
import com.kwad.library.solder.lib.p1077c.C14362a;
import com.kwad.library.solder.lib.p1077c.C14363b;
import com.kwad.sdk.utils.C15562aq;
import com.kwad.sdk.utils.C15637y;
import java.io.File;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.d */
/* JADX INFO: loaded from: classes5.dex */
final class C14364d implements InterfaceC14353c {
    private final ConcurrentHashMap<String, AbstractC14351a> aEk = new ConcurrentHashMap<>();
    private final Context mContext;

    public C14364d(Context context) {
        this.mContext = context.getApplicationContext();
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14353c
    /* JADX INFO: renamed from: g */
    public final void mo66157g(@NonNull AbstractC14355e abstractC14355e) {
        abstractC14355e.m66168Eb();
        abstractC14355e.m66182cE("Load");
        m66205c(abstractC14355e);
        if (abstractC14355e.isCanceled()) {
            m66206f(abstractC14355e);
            return;
        }
        AbstractC14351a abstractC14351a = this.aEk.get(abstractC14355e.m66168Eb());
        if (abstractC14351a != null && abstractC14351a.isLoaded()) {
            abstractC14355e.m66180c(abstractC14351a);
            abstractC14355e.m66168Eb();
            abstractC14351a.m66141DV();
            m66201a(abstractC14355e, abstractC14351a);
            return;
        }
        C14363b c14363bM66176Ej = abstractC14355e.m66176Ej();
        if (c14363bM66176Ej == null) {
            m66204b(abstractC14355e, new PluginError.LoadError("not pluginInfo", 2006));
            return;
        }
        List<C14362a> listM66177Ek = abstractC14355e.m66177Ek();
        C14362a c14362a = null;
        if (listM66177Ek != null && !listM66177Ek.isEmpty()) {
            for (C14362a c14362a2 : listM66177Ek) {
                if (abstractC14355e.getVersion().equals(c14362a2.version)) {
                    c14362a = c14362a2;
                } else {
                    abstractC14355e.m66164DX().mo66161DN().mo66149G(abstractC14355e.m66168Eb(), c14362a2.version);
                }
            }
        }
        if (c14362a == null) {
            if (!C15562aq.isWifiConnected(this.mContext) && (c14363bM66176Ej.aFv || (c14363bM66176Ej.aFw && abstractC14355e.m66170Ed() > 0))) {
                m66204b(abstractC14355e, new PluginError.NotWifiDownloadError("It can be downloaded only on WiFi", 2007));
                return;
            }
            try {
                if (!abstractC14355e.m66164DX().mo66160DM().mo66190k(abstractC14355e)) {
                    return;
                }
            } catch (Throwable th) {
                m66204b(abstractC14355e, new PluginError.UpdateError(th, 2006));
                return;
            }
        } else {
            String strMo66150I = abstractC14355e.m66164DX().mo66161DN().mo66150I(c14362a.aFr, c14362a.version);
            abstractC14355e.m66183cF(strMo66150I);
            abstractC14355e.m66184cG(strMo66150I);
            abstractC14355e.m66186dg(2);
            abstractC14355e.m66181cB(c14362a.version);
        }
        if (abstractC14355e.getState() == 2 || abstractC14355e.getState() == 3 || abstractC14355e.getState() == 4) {
            String strM66171Ee = abstractC14355e.m66171Ee();
            abstractC14355e.m66168Eb();
            if (TextUtils.isEmpty(strM66171Ee)) {
                m66204b(abstractC14355e, new PluginError.LoadError("path not found", PluginError.ERROR_UPD_FILE_NOT_FOUND));
                return;
            }
            if (abstractC14355e.isCanceled()) {
                m66206f(abstractC14355e);
                return;
            }
            try {
                AbstractC14351a abstractC14351aM66207h = m66207h(abstractC14355e);
                abstractC14355e.m66180c(abstractC14351aM66207h);
                abstractC14355e.m66168Eb();
                m66201a(abstractC14355e, abstractC14351aM66207h);
                return;
            } catch (PluginError.InstallError e) {
                e = e;
                m66204b(abstractC14355e, e);
                return;
            } catch (PluginError.LoadError e2) {
                e = e2;
                m66204b(abstractC14355e, e);
                return;
            } catch (Throwable th2) {
                C14350a.m66138e("PluginLoaderImpl", "load plugin failed, path = " + strM66171Ee, th2);
                m66204b(abstractC14355e, new PluginError.InstallError("load or install plugin failed:" + th2.getMessage(), 4004));
                return;
            }
        }
        m66204b(abstractC14355e, new PluginError.InstallError("state exception", 2002));
    }

    /* JADX INFO: renamed from: h */
    private AbstractC14351a m66207h(AbstractC14355e abstractC14355e) throws PluginError.LoadError {
        m66203b(abstractC14355e);
        AbstractC14351a abstractC14351aM66143a = abstractC14355e.mo66185cH(abstractC14355e.m66171Ee()).m66143a(abstractC14355e.m66176Ej());
        String strM66141DV = abstractC14351aM66143a.m66141DV();
        File file = new File(strM66141DV);
        abstractC14355e.m66168Eb();
        InterfaceC14354d interfaceC14354dM66164DX = abstractC14355e.m66164DX();
        if (!file.exists()) {
            throw new PluginError.LoadError("Apk file not exist.", 3001);
        }
        String strM66168Eb = abstractC14355e.m66168Eb();
        String version = abstractC14355e.getVersion();
        AbstractC14351a abstractC14351aMo66156cy = mo66156cy(strM66168Eb);
        if (abstractC14351aMo66156cy != null) {
            m66200a(abstractC14355e);
            return abstractC14351aMo66156cy;
        }
        abstractC14351aM66143a.m66145cC(strM66168Eb);
        abstractC14351aM66143a.m66144cB(version);
        if (interfaceC14354dM66164DX.mo66161DN().mo66151a(strM66168Eb, version, abstractC14355e.m66175Ei())) {
            String strMo66150I = interfaceC14354dM66164DX.mo66161DN().mo66150I(strM66168Eb, version);
            if (C15637y.m71473hG(strMo66150I)) {
                abstractC14351aM66143a.m66146cD(strMo66150I);
                abstractC14351aM66143a.m66147q(this.mContext, strMo66150I);
                m66202a(strM66168Eb, abstractC14351aM66143a);
                m66200a(abstractC14355e);
                return abstractC14351aM66143a;
            }
        }
        String strMo66152b = interfaceC14354dM66164DX.mo66161DN().mo66152b(abstractC14351aM66143a);
        abstractC14351aM66143a.m66146cD(strMo66152b);
        abstractC14351aM66143a.m66147q(this.mContext, strMo66152b);
        m66202a(strM66168Eb, abstractC14351aM66143a);
        if (strM66141DV.endsWith(interfaceC14354dM66164DX.mo66158DK().m66236Eq())) {
            C15637y.delete(strM66141DV);
        }
        m66200a(abstractC14355e);
        return abstractC14351aM66143a;
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14353c
    /* JADX INFO: renamed from: cy */
    public final synchronized AbstractC14351a mo66156cy(String str) {
        AbstractC14351a abstractC14351a = this.aEk.get(str);
        if (abstractC14351a != null) {
            if (!abstractC14351a.isLoaded()) {
                return null;
            }
        }
        return abstractC14351a;
    }

    /* JADX INFO: renamed from: a */
    private synchronized void m66202a(String str, AbstractC14351a abstractC14351a) {
        if (abstractC14351a != null) {
            if (abstractC14351a.isLoaded()) {
                this.aEk.put(str, abstractC14351a);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m66205c(AbstractC14355e abstractC14355e) {
        abstractC14355e.getState();
        abstractC14355e.m66164DX().mo66162DO().m66229q(abstractC14355e);
    }

    /* JADX INFO: renamed from: b */
    private static void m66203b(AbstractC14355e abstractC14355e) {
        abstractC14355e.getState();
        abstractC14355e.m66186dg(7);
        abstractC14355e.m66164DX().mo66162DO().m66230r(abstractC14355e);
    }

    /* JADX INFO: renamed from: a */
    private static void m66200a(AbstractC14355e abstractC14355e) {
        abstractC14355e.getState();
        abstractC14355e.m66186dg(8);
        abstractC14355e.m66164DX().mo66162DO().m66223a(abstractC14355e);
    }

    /* JADX INFO: renamed from: b */
    private static void m66204b(AbstractC14355e abstractC14355e, PluginError pluginError) {
        abstractC14355e.getState();
        abstractC14355e.m66186dg(6);
        abstractC14355e.m66188q(pluginError);
        abstractC14355e.m66164DX().mo66162DO().m66225c(abstractC14355e, pluginError);
    }

    /* JADX INFO: renamed from: f */
    private static void m66206f(AbstractC14355e abstractC14355e) {
        abstractC14355e.getState();
        abstractC14355e.m66186dg(0);
        abstractC14355e.m66164DX().mo66162DO().m66226n(abstractC14355e);
    }

    /* JADX INFO: renamed from: a */
    private static void m66201a(AbstractC14355e abstractC14355e, AbstractC14351a abstractC14351a) {
        abstractC14355e.getState();
        abstractC14355e.m66186dg(5);
        abstractC14355e.m66164DX().mo66162DO().m66224b(abstractC14355e, abstractC14351a);
    }
}
