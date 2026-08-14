package io.noties.markwon.ext.tasklist;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import androidx.annotation.AttrRes;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import io.noties.markwon.AbstractMarkwonPlugin;
import io.noties.markwon.MarkwonSpansFactory;
import io.noties.markwon.MarkwonVisitor;
import org.commonmark.parser.Parser;

/* JADX INFO: loaded from: classes8.dex */
public class TaskListPlugin extends AbstractMarkwonPlugin {
    private final Drawable drawable;

    @NonNull
    public static TaskListPlugin create(@NonNull Drawable drawable) {
        return new TaskListPlugin(drawable);
    }

    @NonNull
    public static TaskListPlugin create(@NonNull Context context) {
        int iResolve = resolve(context, android.R.attr.textColorLink);
        return new TaskListPlugin(new TaskListDrawable(iResolve, iResolve, resolve(context, android.R.attr.colorBackground)));
    }

    @NonNull
    public static TaskListPlugin create(@ColorInt int i, @ColorInt int i2, @ColorInt int i3) {
        return new TaskListPlugin(new TaskListDrawable(i, i2, i3));
    }

    private TaskListPlugin(@NonNull Drawable drawable) {
        this.drawable = drawable;
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureParser(@NonNull Parser.Builder builder) {
        builder.postProcessor(new TaskListPostProcessor());
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureSpansFactory(@NonNull MarkwonSpansFactory.Builder builder) {
        builder.setFactory(TaskListItem.class, new TaskListSpanFactory(this.drawable));
    }

    @Override // io.noties.markwon.AbstractMarkwonPlugin, io.noties.markwon.MarkwonPlugin
    public void configureVisitor(@NonNull MarkwonVisitor.Builder builder) {
        builder.mo86420on(TaskListItem.class, new MarkwonVisitor.NodeVisitor<TaskListItem>() { // from class: io.noties.markwon.ext.tasklist.TaskListPlugin.1
            @Override // io.noties.markwon.MarkwonVisitor.NodeVisitor
            public void visit(@NonNull MarkwonVisitor markwonVisitor, @NonNull TaskListItem taskListItem) {
                int length = markwonVisitor.length();
                markwonVisitor.visitChildren(taskListItem);
                TaskListProps.DONE.set(markwonVisitor.renderProps(), Boolean.valueOf(taskListItem.isDone()));
                markwonVisitor.setSpansForNode(taskListItem, length);
                if (markwonVisitor.hasNext(taskListItem)) {
                    markwonVisitor.ensureNewLine();
                }
            }
        });
    }

    private static int resolve(@NonNull Context context, @AttrRes int i) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(new TypedValue().data, new int[]{i});
        try {
            return typedArrayObtainStyledAttributes.getColor(0, 0);
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
