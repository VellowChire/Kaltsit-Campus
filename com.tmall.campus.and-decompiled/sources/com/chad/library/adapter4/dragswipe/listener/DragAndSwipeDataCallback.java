package com.chad.library.adapter4.dragswipe.listener;

import kotlin.Metadata;

/* JADX INFO: compiled from: DragAndSwipeDataCallback.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m86442d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0005H&¨\u0006\t"}, m86443d2 = {"Lcom/chad/library/adapter4/dragswipe/listener/DragAndSwipeDataCallback;", "", "dataMove", "", "fromPosition", "", "toPosition", "dataRemoveAt", "position", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public interface DragAndSwipeDataCallback {
    void dataMove(int fromPosition, int toPosition);

    void dataRemoveAt(int position);
}
