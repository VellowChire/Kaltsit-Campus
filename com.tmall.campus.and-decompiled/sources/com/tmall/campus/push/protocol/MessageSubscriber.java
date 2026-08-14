package com.tmall.campus.push.protocol;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: MessageSubcriber.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/push/protocol/MessageSubscriber;", "", "onMessageReceived", "", "data", "", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface MessageSubscriber {
    void onMessageReceived(@Nullable String data);
}
