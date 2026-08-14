package com.taobao.android.weex_ability;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import com.taobao.android.weex.util.WeexUtils;
import com.taobao.android.weex_framework.module.builtin.storage.IMUSStorageAdapter;
import com.taobao.android.weex_framework.util.MUSLog;

/* JADX INFO: loaded from: classes6.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class WeexAbilityAdapterFactory {
    private static volatile IShareModuleAdapter sShareAdapter;

    @NonNull
    public static IShareModuleAdapter getShareAdapter() {
        if (sShareAdapter != null) {
            return sShareAdapter;
        }
        synchronized (IShareModuleAdapter.class) {
            try {
                if (sShareAdapter != null) {
                    return sShareAdapter;
                }
                sShareAdapter = (IShareModuleAdapter) makeAdapter(WeexAbilityConfig.shareAdapter, IShareModuleAdapter.class, "WeexAbilityConfig.shareAdapter");
                return sShareAdapter;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void setShareAdapter(@NonNull IShareModuleAdapter iShareModuleAdapter) {
        synchronized (IMUSStorageAdapter.class) {
            sShareAdapter = iShareModuleAdapter;
        }
    }

    @Nullable
    public static <T> T makeAdapter(Class<? extends T> cls, Class<T> cls2, String str) {
        if (cls == null) {
            MUSLog.m78525e("WeexAdapter", "makeAdapter clz is null: " + str);
            return null;
        }
        if (cls == cls2) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (Throwable th) {
            String str2 = "Weex adapter create can't fail: " + str;
            MUSLog.m78527e(str2, th);
            WeexUtils.ASSERT(false, str2);
            return null;
        }
    }
}
