package com.meishu.sdk.core.utils;

import com.meishu.sdk.core.bquery.InterfaceC15949h;
import com.meishu.sdk.core.safe.RunnableC16036l;
import java.io.File;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.r1 */
/* JADX INFO: compiled from: VideoLoadManager.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16116r1 extends RunnableC16036l {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ InterfaceC15949h f60287a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f60288b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ File f60289c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ boolean f60290d;

    public C16116r1(VideoLoadManager videoLoadManager, InterfaceC15949h interfaceC15949h, String str, File file, boolean z) {
        this.f60287a = interfaceC15949h;
        this.f60288b = str;
        this.f60289c = file;
        this.f60290d = z;
    }

    @Override // com.meishu.sdk.core.safe.RunnableC16036l
    public void safeRun() {
        this.f60287a.mo71665a(this.f60288b, this.f60289c, this.f60290d);
    }
}
