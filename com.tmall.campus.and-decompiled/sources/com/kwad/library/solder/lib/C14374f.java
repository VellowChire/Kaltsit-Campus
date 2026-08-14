package com.kwad.library.solder.lib;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import com.kwad.library.solder.lib.ext.PluginError;
import com.kwad.library.solder.lib.p1075a.AbstractC14355e;
import com.kwad.library.solder.lib.p1075a.InterfaceC14356f;
import com.kwad.sdk.utils.C15559an;
import com.kwad.sdk.utils.C15637y;
import java.io.File;

/* JADX INFO: renamed from: com.kwad.library.solder.lib.f */
/* JADX INFO: loaded from: classes5.dex */
final class C14374f implements InterfaceC14356f {
    private InterfaceC14356f.a aEw;
    private final Context mContext;

    public C14374f(Context context) {
        this.mContext = context.getApplicationContext();
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14356f
    /* JADX INFO: renamed from: k */
    public final boolean mo66190k(@NonNull AbstractC14355e abstractC14355e) {
        abstractC14355e.m66168Eb();
        abstractC14355e.m66182cE("Update");
        m66265e(abstractC14355e);
        if (abstractC14355e.m66169Ec()) {
            abstractC14355e.m66164DX().mo66161DN().mo66153cw(abstractC14355e.m66168Eb());
        }
        if (abstractC14355e.isCanceled()) {
            m66266f(abstractC14355e);
            return false;
        }
        try {
            abstractC14355e.m66164DX().mo66161DN().mo66148DI();
            if (abstractC14355e.m66173Eg()) {
                try {
                    File fileMo66155e = abstractC14355e.m66164DX().mo66161DN().mo66155e(abstractC14355e.m66174Eh(), false);
                    if (abstractC14355e.isCanceled()) {
                        m66266f(abstractC14355e);
                        return false;
                    }
                    try {
                        C15637y.m71458a(this.mContext, abstractC14355e.m66174Eh(), fileMo66155e);
                        abstractC14355e.m66183cF(fileMo66155e.getAbsolutePath());
                        abstractC14355e.m66186dg(3);
                        m66267l(abstractC14355e);
                    } catch (Throwable th) {
                        C14350a.m66139e("PluginUpdaterImpl", th);
                        m66263a(abstractC14355e, new PluginError.UpdateError(th, 2004));
                    }
                } catch (Throwable th2) {
                    th2.getLocalizedMessage();
                    m66263a(abstractC14355e, new PluginError.UpdateError(th2, 2003));
                    return false;
                }
            } else {
                abstractC14355e.m66168Eb();
                abstractC14355e.getDownloadUrl();
                try {
                    File fileMo66155e2 = abstractC14355e.m66164DX().mo66161DN().mo66155e(abstractC14355e.getDownloadUrl(), abstractC14355e.m66164DX().mo66158DK().m66239Et());
                    if (abstractC14355e.m66175Ei() != null && fileMo66155e2.exists() && TextUtils.equals(C15559an.getFileMD5Digest(fileMo66155e2), abstractC14355e.m66175Ei())) {
                        abstractC14355e.m66183cF(fileMo66155e2.getAbsolutePath());
                        abstractC14355e.m66186dg(4);
                        m66267l(abstractC14355e);
                        return true;
                    }
                    try {
                        m66264a(abstractC14355e, fileMo66155e2);
                        abstractC14355e.m66183cF(fileMo66155e2.getAbsolutePath());
                        abstractC14355e.m66186dg(4);
                        m66267l(abstractC14355e);
                    } catch (PluginError.CancelError unused) {
                        m66266f(abstractC14355e);
                        return false;
                    } catch (PluginError.UpdateError e) {
                        C14350a.m66137e("PluginUpdaterImpl", "Download plugin fail, error = " + e.getLocalizedMessage());
                        abstractC14355e.m66188q(e);
                        m66263a(abstractC14355e, e);
                        return false;
                    }
                } catch (Throwable th3) {
                    C14350a.m66137e("PluginUpdaterImpl", "Can not get temp file, error = " + th3.getLocalizedMessage());
                    m66263a(abstractC14355e, new PluginError.UpdateError(th3, 2003));
                    return false;
                }
            }
            return true;
        } catch (Throwable th4) {
            C14350a.m66139e("PluginUpdaterImpl", th4);
            m66263a(abstractC14355e, new PluginError.UpdateError(th4, 2005));
            return false;
        }
    }

    @Override // com.kwad.library.solder.lib.p1075a.InterfaceC14356f
    /* JADX INFO: renamed from: a */
    public final InterfaceC14356f mo66189a(InterfaceC14356f.a aVar) {
        this.aEw = aVar;
        return this;
    }

    /* JADX INFO: renamed from: e */
    private static void m66265e(AbstractC14355e abstractC14355e) {
        abstractC14355e.getState();
        abstractC14355e.m66164DX().mo66162DO().m66227o(abstractC14355e);
    }

    /* JADX INFO: renamed from: f */
    private static void m66266f(AbstractC14355e abstractC14355e) {
        abstractC14355e.getState();
        abstractC14355e.m66186dg(0);
        abstractC14355e.m66164DX().mo66162DO().m66226n(abstractC14355e);
    }

    /* JADX INFO: renamed from: a */
    private static void m66263a(AbstractC14355e abstractC14355e, PluginError.UpdateError updateError) {
        abstractC14355e.getState();
        abstractC14355e.m66186dg(1);
        abstractC14355e.m66188q(updateError);
        abstractC14355e.m66164DX().mo66162DO().m66225c(abstractC14355e, updateError);
    }

    /* JADX INFO: renamed from: l */
    private static void m66267l(AbstractC14355e abstractC14355e) {
        abstractC14355e.getState();
        abstractC14355e.m66164DX().mo66162DO().m66228p(abstractC14355e);
    }

    /* JADX INFO: renamed from: a */
    private void m66264a(AbstractC14355e abstractC14355e, File file) throws PluginError.UpdateError {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Log.d("PluginUpdaterImpl", "start download pluginId: " + abstractC14355e.m66168Eb());
        InterfaceC14356f.a aVar = this.aEw;
        if (aVar == null) {
            throw new PluginError.UpdateError("update ", 2008);
        }
        aVar.mo66191a(abstractC14355e, file);
        Log.i("PluginUpdaterImpl", "finish download pluginId: " + abstractC14355e.m66168Eb() + " cost:" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
