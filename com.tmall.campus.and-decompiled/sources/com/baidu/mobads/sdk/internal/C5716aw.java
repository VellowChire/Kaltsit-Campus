package com.baidu.mobads.sdk.internal;

import android.util.Log;
import androidx.annotation.NonNull;
import com.baidu.mobads.sdk.internal.C5719az;

/* JADX INFO: renamed from: com.baidu.mobads.sdk.internal.aw */
/* JADX INFO: loaded from: classes2.dex */
public class C5716aw extends C5719az.a {

    /* JADX INFO: renamed from: a */
    public static final String f21119a = "debug";

    @Override // com.baidu.mobads.sdk.internal.C5719az.a
    @NonNull
    /* JADX INFO: renamed from: a */
    public String mo18066a() {
        return "debug";
    }

    @Override // com.baidu.mobads.sdk.internal.C5719az.a
    /* JADX INFO: renamed from: a */
    public boolean mo18068a(String str, int i) {
        return C5719az.f21136a.equals(str);
    }

    @Override // com.baidu.mobads.sdk.internal.C5719az.a
    /* JADX INFO: renamed from: a */
    public void mo18067a(int i, String str, String str2, Throwable th) {
        m18065a(i, str, str2);
    }

    /* JADX INFO: renamed from: a */
    private static void m18065a(int i, String str, String str2) {
        try {
            if (i == 7) {
                Log.wtf(str, str2);
            } else {
                Log.println(i, str, str2);
            }
        } catch (Throwable unused) {
        }
    }
}
