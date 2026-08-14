package com.taobao.android.alimuise;

import com.taobao.android.weex_framework.adapter.IMUSHttpAdapter;

/* JADX INFO: loaded from: classes6.dex */
public class MUSHttpAdapterFactory {
    public static IMUSHttpAdapter createHttpAdapter(boolean z, IMUSHttpAdapter iMUSHttpAdapter) {
        return iMUSHttpAdapter;
    }

    private MUSHttpAdapterFactory() {
    }

    public static IMUSHttpAdapter createHttpAdapter(boolean z) {
        return new MUSHttpAdapter();
    }
}
