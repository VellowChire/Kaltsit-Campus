package com.alibaba.analytics.core.device;

import android.content.Context;
import android.content.SharedPreferences;
import com.alibaba.analytics.utils.SPHelper;
import com.alibaba.analytics.utils.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class PersistentConfiguration {
    public String mConfigName;
    public Context mContext;
    public SharedPreferences.Editor mEditor = null;
    public SharedPreferences mSp;

    public PersistentConfiguration(Context context, String str, String str2, boolean z, boolean z2) {
        this.mSp = null;
        this.mConfigName = str2;
        this.mContext = context;
        if (context != null) {
            this.mSp = context.getSharedPreferences(str2, 0);
        }
    }

    public final void initEditor() {
        SharedPreferences sharedPreferences;
        if (this.mEditor != null || (sharedPreferences = this.mSp) == null) {
            return;
        }
        this.mEditor = sharedPreferences.edit();
    }

    public void putString(String str, String str2) {
        initEditor();
        SharedPreferences.Editor editor = this.mEditor;
        if (editor != null) {
            editor.putString(str, str2);
        }
    }

    public boolean commit() {
        Context context;
        SharedPreferences.Editor editor = this.mEditor;
        if (editor != null) {
            SPHelper.apply(editor);
        }
        if (this.mSp == null || (context = this.mContext) == null) {
            return true;
        }
        this.mSp = context.getSharedPreferences(this.mConfigName, 0);
        return true;
    }

    public String getString(String str) {
        SharedPreferences sharedPreferences = this.mSp;
        if (sharedPreferences != null) {
            String string = sharedPreferences.getString(str, "");
            if (!StringUtils.isEmpty(string)) {
                return string;
            }
        }
        return "";
    }
}
