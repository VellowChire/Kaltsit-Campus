package com.meishu.sdk.core.safe;

import com.meishu.sdk.core.exception.C15971a;
import java.util.TimerTask;

/* JADX INFO: renamed from: com.meishu.sdk.core.safe.n */
/* JADX INFO: compiled from: SafeTimerTask.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16038n extends TimerTask {
    /* JADX INFO: renamed from: a */
    public void mo71784a() {
        throw null;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        try {
            mo71784a();
        } catch (Throwable th) {
            th.printStackTrace();
            C15971a.m71707a(th);
        }
    }
}
