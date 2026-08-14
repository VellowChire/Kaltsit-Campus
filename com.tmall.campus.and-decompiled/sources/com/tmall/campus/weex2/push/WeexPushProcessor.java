package com.tmall.campus.weex2.push;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: WeexPushProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/weex2/push/WeexPushProcessor;", "", "()V", "init", "", "campus_weex2_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class WeexPushProcessor {

    @NotNull
    public static final WeexPushProcessor INSTANCE = new WeexPushProcessor();

    public final void init() {
        PaySucProcessor.INSTANCE.init();
        PayUpdateProcessor.INSTANCE.init();
    }
}
