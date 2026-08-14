package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.n1 */
/* JADX INFO: compiled from: ThreadSerialManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16104n1 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C16107o1 f60238a;

    public C16104n1(C16107o1 c16107o1) {
        this.f60238a = c16107o1;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        while (true) {
            try {
                if (this.f60238a.f60240a.isEmpty()) {
                    return;
                } else {
                    this.f60238a.m71937a();
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                    return;
                } finally {
                    this.f60238a.f60243d = false;
                }
            }
        }
    }
}
