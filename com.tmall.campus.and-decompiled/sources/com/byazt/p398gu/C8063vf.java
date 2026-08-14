package com.byazt.p398gu;

import android.util.SparseArray;
import com.byazt.evl.C7714t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bytedance.sdk.openadsdk.ExitInstallListener;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.gu.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 2247, 16})
public class C8063vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public final ExitInstallListener f34832vf;

    public C8063vf(ExitInstallListener exitInstallListener) {
        this.f34832vf = exitInstallListener;
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.f34832vf != null && C7714t.m33660vf(sparseArray).m33661a().intValue(-99999987) == 223101) {
            this.f34832vf.onExitInstall();
        }
        return null;
    }
}
