package com.kwad.components.p890ad.reward.p940c;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.components.core.webview.jshandler.C14079j;
import com.kwad.components.p890ad.reward.C13290g;
import com.kwad.components.p890ad.reward.p942e.C13278f;
import com.kwad.sdk.core.adlog.C14552c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.model.AdGlobalConfigInfo;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.C15550ae;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.c.a */
/* JADX INFO: loaded from: classes5.dex */
public class C13262a {

    /* JADX INFO: renamed from: vb */
    private static volatile C13262a f56549vb;

    /* JADX INFO: renamed from: uj */
    private C13290g f56550uj;

    /* JADX INFO: renamed from: vc */
    @Nullable
    private C13263b f56551vc;

    /* JADX INFO: renamed from: vd */
    private volatile boolean f56552vd = false;

    /* JADX INFO: renamed from: ve */
    private volatile boolean f56553ve = false;

    /* JADX INFO: renamed from: vf */
    private List<WeakReference<C14079j>> f56554vf = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: ih */
    public static C13262a m60954ih() {
        if (f56549vb == null) {
            synchronized (C13262a.class) {
                try {
                    if (f56549vb == null) {
                        f56549vb = new C13262a();
                    }
                } finally {
                }
            }
        }
        return f56549vb;
    }

    private C13262a() {
    }

    public final synchronized void reset() {
        this.f56551vc = null;
        this.f56553ve = false;
        this.f56552vd = false;
        this.f56550uj = null;
    }

    public final void setCallerContext(C13290g c13290g) {
        this.f56550uj = c13290g;
    }

    /* JADX INFO: renamed from: e */
    public final synchronized void m60959e(AdTemplate adTemplate, int i) {
        C14994c.m68247d("CurrentExtraRewardHolder", "updateExtraReward: " + i);
        C13290g c13290g = this.f56550uj;
        if (c13290g != null && c13290g.m61097hi() && i == C13263b.STATUS_NONE) {
            C14994c.m68247d("CurrentExtraRewardHolder", "updateExtraReward: cant update to status 2");
            return;
        }
        C13263b c13263bM60960ii = m60954ih().m60960ii();
        c13263bM60960ii.m60961ak(i);
        m60954ih().m60958a(adTemplate, c13263bM60960ii);
    }

    /* JADX INFO: renamed from: a */
    public final synchronized void m60958a(AdTemplate adTemplate, C13263b c13263b) {
        if (adTemplate == null) {
            return;
        }
        try {
            C14994c.m68247d("CurrentExtraRewardHolder", "updateExtraReward: " + c13263b.toJson().toString());
            this.f56551vc = c13263b;
            if (c13263b.f56558vj == C13263b.f56555vg && !this.f56552vd) {
                this.f56552vd = true;
                C13264c.m60963a(this.f56551vc, C13278f.m60989O(adTemplate.getUniqueId()));
                C14552c.m67185l(adTemplate, isNeoScan());
            }
            for (WeakReference<C14079j> weakReference : this.f56554vf) {
                if (weakReference.get() == null) {
                    this.f56554vf.remove(weakReference);
                } else {
                    C13263b c13263bM60960ii = m60960ii();
                    C14994c.m68247d("CurrentExtraRewardHolder", "GetNativeDataHandler callback: " + c13263bM60960ii.toJson().toString());
                    weakReference.get().m65121a(c13263bM60960ii);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private boolean isNeoScan() {
        AdGlobalConfigInfo adGlobalConfigInfo = this.f56550uj.mAdResultData.adGlobalConfigInfo;
        return adGlobalConfigInfo != null && adGlobalConfigInfo.neoPageType == 1;
    }

    @NonNull
    /* JADX INFO: renamed from: ii */
    public final synchronized C13263b m60960ii() {
        try {
            if (this.f56551vc == null) {
                C13263b c13263bM60965il = C13264c.m60965il();
                this.f56551vc = c13263bM60965il;
                c13263bM60965il.f56558vj = 0;
            }
            C14994c.m68247d("CurrentExtraRewardHolder", "getCurrentExtraReward: " + this.f56551vc.f56558vj);
        } catch (Throwable th) {
            throw th;
        }
        return this.f56551vc;
    }

    /* JADX INFO: renamed from: ij */
    private synchronized boolean m60955ij() {
        C13263b c13263b = this.f56551vc;
        if (c13263b != null) {
            if (c13263b.f56558vj == C13263b.f56555vg) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final void m60957a(C14079j c14079j) {
        C14994c.m68247d("CurrentExtraRewardHolder", "addGetNativeHandler: " + c14079j);
        if (c14079j != null) {
            this.f56554vf.add(new WeakReference<>(c14079j));
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m60956R(Context context) {
        boolean zM60955ij = m60955ij();
        C14994c.m68247d("CurrentExtraRewardHolder", "checkStatusAndToast isCurrentHadExtra: " + zM60955ij + ", hadToast: " + this.f56553ve);
        if (this.f56553ve || !zM60955ij) {
            return;
        }
        this.f56553ve = true;
        C15550ae.m70825V(context, "恭喜获得第2份奖励");
    }
}
