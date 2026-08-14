package com.huawei.hms.availableupdate;

import android.content.Context;
import android.content.SharedPreferences;

/* JADX INFO: renamed from: com.huawei.hms.availableupdate.a */
/* JADX INFO: compiled from: DownloadRecord.java */
/* JADX INFO: loaded from: classes5.dex */
public class C12498a {

    /* JADX INFO: renamed from: a */
    public String f53015a;

    /* JADX INFO: renamed from: b */
    public int f53016b;

    /* JADX INFO: renamed from: c */
    public String f53017c;

    /* JADX INFO: renamed from: d */
    public int f53018d;

    /* JADX INFO: renamed from: a */
    public void m56287a(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.huawei.hms.update.DOWNLOAD_RECORD" + str, 0);
        this.f53015a = sharedPreferences.getString("mUri", "");
        this.f53016b = sharedPreferences.getInt("mSize", 0);
        this.f53017c = sharedPreferences.getString("mHash", "");
        this.f53018d = sharedPreferences.getInt("mReceived", 0);
    }

    /* JADX INFO: renamed from: b */
    public final void m56290b(Context context, String str) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("com.huawei.hms.update.DOWNLOAD_RECORD" + str, 0).edit();
        editorEdit.putString("mUri", this.f53015a);
        editorEdit.putInt("mSize", this.f53016b);
        editorEdit.putString("mHash", this.f53017c);
        editorEdit.putInt("mReceived", this.f53018d);
        editorEdit.commit();
    }

    /* JADX INFO: renamed from: a */
    public void m56288a(String str, int i, String str2) {
        this.f53015a = str;
        this.f53016b = i;
        this.f53017c = str2;
        this.f53018d = 0;
    }

    /* JADX INFO: renamed from: a */
    public void m56286a(Context context, int i, String str) {
        this.f53018d = i;
        m56290b(context, str);
    }

    /* JADX INFO: renamed from: b */
    public int m56289b() {
        return this.f53016b;
    }

    /* JADX INFO: renamed from: b */
    public boolean m56291b(String str, int i, String str2) {
        String str3;
        String str4;
        return str != null && str2 != null && (str3 = this.f53015a) != null && str3.equals(str) && this.f53016b == i && (str4 = this.f53017c) != null && str4.equals(str2) && this.f53018d <= this.f53016b;
    }

    /* JADX INFO: renamed from: a */
    public int m56285a() {
        return this.f53018d;
    }
}
