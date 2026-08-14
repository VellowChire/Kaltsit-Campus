package com.smartdigimkt.p1321f;

import com.smartdigimkt.dlopt.api.ATApkDialogClickListener;

/* JADX INFO: renamed from: com.smartdigimkt.f.e */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC17823e implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ ATApkDialogClickListener f65948a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f65949b;

    public RunnableC17823e(ATApkDialogClickListener aTApkDialogClickListener, int i) {
        this.f65948a = aTApkDialogClickListener;
        this.f65949b = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ATApkDialogClickListener aTApkDialogClickListener = this.f65948a;
        if (aTApkDialogClickListener != null) {
            aTApkDialogClickListener.onShowResult(this.f65949b);
        }
    }
}
