package com.tmall.campus.p1499ui.event;

import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TabChangeEvent.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/ui/event/TabChangeEvent;", "", "sorted", "", "(Ljava/lang/Integer;)V", "getSorted", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class TabChangeEvent {

    @Nullable
    public final Integer sorted;

    public TabChangeEvent(@Nullable Integer num) {
        this.sorted = num;
    }

    @Nullable
    public final Integer getSorted() {
        return this.sorted;
    }
}
