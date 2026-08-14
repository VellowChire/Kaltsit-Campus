package com.tmall.campus.doorlock;

import kotlin.Metadata;

/* JADX INFO: compiled from: VocCallback.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H\u0016J\b\u0010\u0004\u001a\u00020\u0003H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/doorlock/DisconnectCallback;", "", "onDisconnectFailed", "", "onDisconnectSuccess", "biz_voclock_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface DisconnectCallback {
    void onDisconnectFailed();

    void onDisconnectSuccess();
}
