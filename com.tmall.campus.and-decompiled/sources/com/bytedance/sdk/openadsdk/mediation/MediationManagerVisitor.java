package com.bytedance.sdk.openadsdk.mediation;

import android.os.Bundle;
import com.byazt.p652sh.C9925lg;
import com.byazt.p673te.C10110a;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.TTAdManager;
import com.bytedance.sdk.openadsdk.TTAdSdk;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 94, 95, 96, 97, 1786})
public class MediationManagerVisitor {

    /* JADX INFO: renamed from: a */
    private static volatile Object f52265a;

    /* JADX INFO: renamed from: vf */
    private static volatile MediationManagerVisitor f52266vf;

    /* JADX INFO: renamed from: t */
    private C10110a f52267t;

    private MediationManagerVisitor() {
    }

    public static MediationManagerVisitor getInstance() {
        if (f52266vf == null) {
            synchronized (MediationManagerVisitor.class) {
                try {
                    if (f52266vf == null) {
                        f52266vf = new MediationManagerVisitor();
                    }
                } finally {
                }
            }
        }
        return f52266vf;
    }

    public synchronized IMediationManager getMediationManager() {
        try {
            Bundle bundle = new Bundle();
            bundle.putString("mediation_manager", "mediation_manager");
            TTAdManager adManager = TTAdSdk.getAdManager();
            Object obj = f52265a;
            if (adManager != null) {
                f52265a = adManager.getExtra(null, bundle);
            }
            if (f52265a == null) {
                return null;
            }
            if (this.f52267t == null) {
                this.f52267t = new C10110a(C9925lg.m47917vf(f52265a));
            } else if (obj != f52265a) {
                this.f52267t.m49240vf(C9925lg.m47917vf(f52265a));
            }
            return this.f52267t;
        } catch (Throwable th) {
            throw th;
        }
    }
}
