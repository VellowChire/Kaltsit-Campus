package com.beizi.fusion;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.co */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AsyncTaskC6124co extends AbstractAsyncTaskC6755x8 {

    /* JADX INFO: renamed from: d */
    private String f23380d;

    public AsyncTaskC6124co(String str) {
        super(false, false);
        this.f23380d = str;
    }

    @Override // com.beizi.fusion.AbstractAsyncTaskC6755x8
    /* JADX INFO: renamed from: a */
    public String mo19566a() {
        return this.f23380d;
    }

    /* JADX INFO: renamed from: b */
    public void m20501b() {
        C6011ao c6011aoM19559a = C6011ao.m19559a(C6076b4.m20076j().m20093g());
        if (c6011aoM19559a.m19565b(C6076b4.m20076j().m20093g())) {
            executeOnExecutor(C6750x3.m25674c().m25680g(), new Void[0]);
        } else {
            c6011aoM19559a.m19564a(this.f23380d, C6076b4.m20076j().m20093g());
        }
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(C6783y8 c6783y8) {
        if (c6783y8 == null || !c6783y8.m26138d()) {
            return;
        }
        int iM26128a = c6783y8.m26128a();
        String strM26137c = c6783y8.m26137c();
        if (iM26128a != 302 || TextUtils.isEmpty(strM26137c)) {
            return;
        }
        new AsyncTaskC6124co(strM26137c).m20501b();
    }
}
