package com.taobao.login4android.config;

import android.content.SharedPreferences;
import com.ali.user.mobile.app.dataprovider.DataProviderFactory;

/* JADX INFO: loaded from: classes6.dex */
public class OrangeCacheHelper {
    private static final String SP_NAME = "login_orange_cache";
    private static volatile OrangeCacheHelper sInstance;
    private SharedPreferences mPreferences = DataProviderFactory.getDataProvider().getContext().getSharedPreferences(SP_NAME, 0);

    public static OrangeCacheHelper getInstance() {
        if (sInstance == null) {
            synchronized (OrangeCacheHelper.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new OrangeCacheHelper();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private OrangeCacheHelper() {
    }

    public void putBoolean(String str, boolean z) {
        SharedPreferences.Editor editorEdit = this.mPreferences.edit();
        editorEdit.putBoolean(str, z);
        editorEdit.apply();
    }

    public boolean getBoolean(String str, boolean z) {
        return this.mPreferences.getBoolean(str, z);
    }

    public void putString(String str, String str2) {
        SharedPreferences.Editor editorEdit = this.mPreferences.edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public String getString(String str, String str2) {
        return this.mPreferences.getString(str, str2);
    }
}
