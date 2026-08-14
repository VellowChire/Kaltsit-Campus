package com.alibaba.android.utils;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class SPUtils {

    /* JADX INFO: renamed from: sp */
    public final SharedPreferences f4370sp;

    public SPUtils(@NonNull Context context) {
        this.f4370sp = context.getSharedPreferences(context.getPackageName() + "_preferences", 0);
    }

    public boolean getBoolean(String str, boolean z) {
        return this.f4370sp.getBoolean(str, z);
    }

    public void putBoolean(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.f4370sp.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.commit();
    }
}
