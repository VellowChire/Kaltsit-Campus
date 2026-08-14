package com.xiaomi.push;

import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.xiaomi.push.q */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC24420q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ C24418p f77804a;

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ String f77805a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ String f77806b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ String f77807c;

    public RunnableC24420q(C24418p c24418p, String str, String str2, String str3) {
        this.f77804a = c24418p;
        this.f77805a = str;
        this.f77806b = str2;
        this.f77807c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        SharedPreferences.Editor editorEdit = this.f77804a.f77795a.getSharedPreferences(this.f77805a, 4).edit();
        editorEdit.putString(this.f77806b, this.f77807c);
        editorEdit.commit();
    }
}
