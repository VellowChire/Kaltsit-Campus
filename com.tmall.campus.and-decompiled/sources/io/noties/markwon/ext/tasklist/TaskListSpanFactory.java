package io.noties.markwon.ext.tasklist;

import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.noties.markwon.MarkwonConfiguration;
import io.noties.markwon.RenderProps;
import io.noties.markwon.SpanFactory;

/* JADX INFO: loaded from: classes8.dex */
public class TaskListSpanFactory implements SpanFactory {
    private final Drawable drawable;

    public TaskListSpanFactory(@NonNull Drawable drawable) {
        this.drawable = drawable;
    }

    @Override // io.noties.markwon.SpanFactory
    @Nullable
    public Object getSpans(@NonNull MarkwonConfiguration markwonConfiguration, @NonNull RenderProps renderProps) {
        return new TaskListSpan(markwonConfiguration.theme(), this.drawable, TaskListProps.DONE.get(renderProps, Boolean.FALSE).booleanValue());
    }
}
