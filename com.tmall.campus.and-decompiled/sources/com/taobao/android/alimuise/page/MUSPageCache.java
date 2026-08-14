package com.taobao.android.alimuise.page;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex_framework.MUSEnvironment;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class MUSPageCache {

    @Deprecated
    public static boolean CACHE_ON = !MUSEnvironment.isDebuggable();
    private static final String LOG_TAG = "MUSPageCache";

    public boolean isFileExist(@NonNull String str) {
        return false;
    }

    public String loadString(String str) {
        return null;
    }

    @Nullable
    public byte[] loadTemplate(@NonNull String str) {
        return null;
    }

    public void removeAllCache() {
    }

    public void removeCache(String str) {
    }

    public boolean saveString(String str, String str2) {
        return false;
    }

    public boolean saveTemplate(String str, byte[] bArr) {
        return false;
    }

    public static final class Holder {
        private static final MUSPageCache INS = new MUSPageCache();

        private Holder() {
        }
    }

    public static MUSPageCache getInstance() {
        return Holder.INS;
    }

    private MUSPageCache() {
    }
}
