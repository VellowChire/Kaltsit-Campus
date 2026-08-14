package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.safe.RunnableC16036l;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.q */
/* JADX INFO: compiled from: ErrorReportUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16111q extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String[] f60250a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ int f60251b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f60252c;

    public C16111q(String[] strArr, int i, String str) {
        this.f60250a = strArr;
        this.f60251b = i;
        this.f60252c = str;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        try {
            String[] strArr = this.f60250a;
            if (strArr != null) {
                C16063a0.m71819a(strArr[0], Integer.valueOf(this.f60251b), this.f60252c);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }
}
