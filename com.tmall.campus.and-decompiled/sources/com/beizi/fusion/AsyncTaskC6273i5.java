package com.beizi.fusion;

import android.text.TextUtils;

/* JADX INFO: renamed from: com.beizi.fusion.i5 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AsyncTaskC6273i5 extends AbstractAsyncTaskC6755x8 {

    /* JADX INFO: renamed from: d */
    private String f24542d;

    public AsyncTaskC6273i5(String str) {
        super(false, false);
        this.f24542d = str;
    }

    @Override // com.beizi.fusion.AbstractAsyncTaskC6755x8
    /* JADX INFO: renamed from: a */
    public String mo19566a() {
        return this.f24542d;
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
        new AsyncTaskC6273i5(strM26137c).execute(new Void[0]);
    }
}
