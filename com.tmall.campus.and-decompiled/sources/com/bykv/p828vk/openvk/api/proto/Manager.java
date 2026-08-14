package com.bykv.p828vk.openvk.api.proto;

import android.content.Context;

/* JADX INFO: loaded from: classes4.dex */
public interface Manager {
    Loader createLoader(Context context);

    Bridge getBridge(int i);

    ValueSet values();
}
