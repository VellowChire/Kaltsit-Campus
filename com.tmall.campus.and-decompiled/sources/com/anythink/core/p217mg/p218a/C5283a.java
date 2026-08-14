package com.anythink.core.p217mg.p218a;

import android.os.SystemClock;
import com.anythink.core.common.p121h.C4619ar;
import com.anythink.core.common.p121h.C4652bx;
import com.anythink.core.common.p202v.C5201o;
import com.anythink.core.p217mg.api.MgAdInfo;
import com.anythink.core.p217mg.api.MgComparedResult;
import com.anythink.core.p217mg.api.MgPreLoadAdRequest;
import com.anythink.core.p217mg.api.MgPreLoadCallback;
import com.anythink.core.p217mg.api.MgPreLoadCallbackRegister;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: renamed from: com.anythink.core.mg.a.a */
/* JADX INFO: loaded from: classes2.dex */
public class C5283a {

    /* JADX INFO: renamed from: a */
    private static final String f18859a = "a";

    /* JADX INFO: renamed from: b */
    private final AtomicBoolean f18860b = new AtomicBoolean(false);

    /* JADX INFO: renamed from: c */
    private final Object f18861c = new Object();

    /* JADX INFO: renamed from: e */
    private final AtomicReference<MgComparedResult> f18863e = new AtomicReference<>();

    /* JADX INFO: renamed from: d */
    private final List<InterfaceC5284b> f18862d = new ArrayList(2);

    /* JADX INFO: renamed from: a */
    private static boolean m15810a(int i) {
        return i == 0 || i == 9 || i == 8 || i == 5;
    }

    /* JADX INFO: renamed from: a */
    public final void m15816a(InterfaceC5284b interfaceC5284b) {
        synchronized (this.f18861c) {
            this.f18862d.add(interfaceC5284b);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m15808a(MgComparedResult mgComparedResult) {
        ArrayList<InterfaceC5284b> arrayList;
        this.f18863e.set(mgComparedResult);
        if (this.f18862d.isEmpty() || !this.f18860b.compareAndSet(false, true)) {
            return;
        }
        if (mgComparedResult == null) {
            mgComparedResult = MgComparedResult.create();
        }
        synchronized (this.f18861c) {
            arrayList = new ArrayList(this.f18862d);
            this.f18862d.clear();
        }
        if (arrayList.isEmpty()) {
            return;
        }
        for (InterfaceC5284b interfaceC5284b : arrayList) {
            if (interfaceC5284b != null) {
                interfaceC5284b.mo8730a(mgComparedResult);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m15809a(MgPreLoadAdRequest mgPreLoadAdRequest, C4652bx c4652bx, MgAdInfo mgAdInfo, long j, boolean z) {
        MgComparedResult mgComparedResultCreate = MgComparedResult.create(c4652bx, mgAdInfo, j > 0 ? SystemClock.elapsedRealtime() - j : 0L, z);
        if (mgPreLoadAdRequest != null) {
            mgPreLoadAdRequest.setMgComparedResult(mgComparedResultCreate);
        }
        m15808a(mgComparedResultCreate);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m15813b(C4619ar c4619ar, C4652bx c4652bx) {
        MgPreLoadAdRequest preLoadInfo;
        return (c4652bx == null || c4619ar == null || c4619ar.m9078b() == null || (preLoadInfo = c4619ar.m9078b().getPreLoadInfo()) == null || !preLoadInfo.isEnableCpEcpm()) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public final MgComparedResult m15814a() {
        return this.f18863e.get();
    }

    /* JADX INFO: renamed from: a */
    private boolean m15811a(C4652bx c4652bx) {
        MgComparedResult mgComparedResultM15814a = m15814a();
        if (mgComparedResultM15814a != null && mgComparedResultM15814a.isMgWin()) {
            double uSDEcpm = mgComparedResultM15814a.getMgAdInfo() != null ? mgComparedResultM15814a.getMgAdInfo().getUSDEcpm() : 0.0d;
            if (uSDEcpm > 0.0d && C5201o.m14603a(c4652bx) < uSDEcpm) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    private C4652bx m15812b(C4652bx c4652bx) {
        MgComparedResult mgComparedResultM15814a = m15814a();
        if (C5201o.m14603a(c4652bx) > ((mgComparedResultM15814a == null || mgComparedResultM15814a.getMgAdInfo() == null) ? 0.0d : mgComparedResultM15814a.getMgAdInfo().getUSDEcpm())) {
            return c4652bx;
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m15815a(C4619ar c4619ar, final C4652bx c4652bx) {
        MgPreLoadAdRequest preLoadInfo;
        if (c4652bx != null && c4619ar != null) {
            try {
                if (c4619ar.m9078b() != null && (preLoadInfo = c4619ar.m9078b().getPreLoadInfo()) != null && preLoadInfo.isEnableCpEcpm()) {
                    final MgPreLoadAdRequest preLoadInfo2 = c4619ar.m9078b().getPreLoadInfo();
                    MgPreLoadCallbackRegister preLoadCallbackRegister = preLoadInfo2 != null ? preLoadInfo2.getPreLoadCallbackRegister() : null;
                    MgAdInfo mgAdInfo = preLoadCallbackRegister != null ? preLoadCallbackRegister.getMgAdInfo() : null;
                    if (preLoadCallbackRegister != null && !MgAdInfo.isMgAdInfoValid(mgAdInfo)) {
                        final long jElapsedRealtime = SystemClock.elapsedRealtime();
                        preLoadCallbackRegister.registerPreLoadCallback(new MgPreLoadCallback() { // from class: com.anythink.core.mg.a.a.1
                            @Override // com.anythink.core.p217mg.api.MgPreLoadCallback
                            public final void onMgAdInfo(MgAdInfo mgAdInfo2, boolean z) {
                                C5283a.this.m15809a(preLoadInfo2, c4652bx, mgAdInfo2, jElapsedRealtime, z);
                            }
                        });
                        preLoadCallbackRegister.startTimeoutCountDown(preLoadInfo2.getCpEcpmTimeout());
                        return;
                    }
                    m15809a(preLoadInfo2, c4652bx, mgAdInfo, 0L, false);
                    return;
                }
            } catch (Throwable unused) {
                m15808a(MgComparedResult.create());
                return;
            }
        }
        m15808a(MgComparedResult.create());
    }
}
