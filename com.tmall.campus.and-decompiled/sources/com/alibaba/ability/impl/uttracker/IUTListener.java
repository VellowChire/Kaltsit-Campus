package com.alibaba.ability.impl.uttracker;

import com.p1580ut.mini.UTTracker;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: IUTListener.kt */
/* JADX INFO: loaded from: classes2.dex */
public interface IUTListener {
    void send(@Nullable UTTracker uTTracker, @Nullable Map<String, String> map);

    void updatePageName(@Nullable UTTracker uTTracker, @Nullable Object obj, @Nullable String str);
}
