package com.taobao.application.common;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes6.dex */
public interface IAppPreferences {
    public static final IAppPreferences DEFAULT = new IAppPreferences() { // from class: com.taobao.application.common.IAppPreferences.1
        @Override // com.taobao.application.common.IAppPreferences
        public boolean getBoolean(String str, boolean z) {
            return z;
        }

        @Override // com.taobao.application.common.IAppPreferences
        public int getInt(String str, int i) {
            return i;
        }

        @Override // com.taobao.application.common.IAppPreferences
        public long getLong(String str, long j) {
            return j;
        }

        @Override // com.taobao.application.common.IAppPreferences
        @Nullable
        public String getString(String str, @Nullable String str2) {
            return str2;
        }
    };

    boolean getBoolean(String str, boolean z);

    int getInt(String str, int i);

    long getLong(String str, long j);

    @Nullable
    String getString(String str, @Nullable String str2);
}
