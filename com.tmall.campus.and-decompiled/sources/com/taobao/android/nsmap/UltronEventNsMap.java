package com.taobao.android.nsmap;

import com.alibaba.ability.map.CategoryMapCenter;
import com.alibaba.android.ultron.event.UltronBaseSubscriber;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TbNsMapCenter.kt */
/* JADX INFO: loaded from: classes6.dex */
public final class UltronEventNsMap extends CategoryMapCenter<UltronBaseSubscriber> {

    @NotNull
    public static final UltronEventNsMap INSTANCE = new UltronEventNsMap();

    private UltronEventNsMap() {
    }
}
