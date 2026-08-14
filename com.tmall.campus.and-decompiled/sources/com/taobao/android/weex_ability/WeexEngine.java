package com.taobao.android.weex_ability;

import com.taobao.android.weex_ability.page.IMUSNavigationAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class WeexEngine {
    private static WeexEngine sInstance;

    public IConfigAdapter getConfigAdapter() {
        return null;
    }

    public IMUSNavigationAdapter getNavigationAdapter() {
        return null;
    }

    public static WeexEngine getInstance() {
        if (sInstance == null) {
            synchronized (WeexEngine.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new WeexEngine();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private WeexEngine() {
    }

    public IShareModuleAdapter getShareAdapter() {
        return WeexAbilityAdapterFactory.getShareAdapter();
    }
}
