package com.tmall.campus.p1499ui.task;

import android.content.Intent;
import android.view.View;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.huawei.hms.support.api.entity.core.CommonCode;
import com.p1574uc.webview.export.media.MessageID;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: TaskManager.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0015\u0012\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c¢\u0006\u0004\b&\u0010'J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\t\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0013\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ!\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u001b\u0010\u0014R\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00170\u001c8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R \u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\"0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u001e\u0010%\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010\u001e¨\u0006)"}, m86443d2 = {"Lcom/tmall/campus/ui/task/TaskManager;", "Landroidx/lifecycle/DefaultLifecycleObserver;", "Landroid/view/View;", "view", "", "setRootView", "(Landroid/view/View;)V", "getRootView", "()Landroid/view/View;", "clearRootView", "()V", "Landroid/content/Intent;", CommonCode.Resolution.HAS_RESOLUTION_FROM_APK, "registerTasksFromIntent", "(Landroid/content/Intent;)V", "", "taskId", "", "browseTime", "addPageViewTask", "(Ljava/lang/String;Ljava/lang/Integer;)V", "startTask", "(Ljava/lang/String;)V", "Landroidx/lifecycle/LifecycleOwner;", "owner", MessageID.onDestroy, "(Landroidx/lifecycle/LifecycleOwner;)V", "registerPageBrowseTask", "Ljava/lang/ref/WeakReference;", "lifecycle", "Ljava/lang/ref/WeakReference;", "getLifecycle", "()Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ConcurrentHashMap;", "Lcom/tmall/campus/ui/task/ITask;", "taskMap", "Ljava/util/concurrent/ConcurrentHashMap;", "weakRootView", "<init>", "(Ljava/lang/ref/WeakReference;)V", "Companion", "campus_ui_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nTaskManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskManager.kt\ncom/tmall/campus/ui/task/TaskManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,108:1\n1855#2,2:109\n*S KotlinDebug\n*F\n+ 1 TaskManager.kt\ncom/tmall/campus/ui/task/TaskManager\n*L\n104#1:109,2\n*E\n"})
public final class TaskManager implements DefaultLifecycleObserver {

    @NotNull
    public final WeakReference<LifecycleOwner> lifecycle;

    @NotNull
    public final ConcurrentHashMap<String, ITask> taskMap;

    @Nullable
    public WeakReference<View> weakRootView;

    public TaskManager(@NotNull WeakReference<LifecycleOwner> lifecycle) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.lifecycle = lifecycle;
        this.taskMap = new ConcurrentHashMap<>();
    }

    @NotNull
    public final WeakReference<LifecycleOwner> getLifecycle() {
        return this.lifecycle;
    }

    public final void setRootView(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.weakRootView = new WeakReference<>(view);
    }

    @Nullable
    public final View getRootView() {
        WeakReference<View> weakReference = this.weakRootView;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final void clearRootView() {
        WeakReference<View> weakReference = this.weakRootView;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.weakRootView = null;
    }

    public final void registerTasksFromIntent(@Nullable Intent intent) {
        if (intent == null) {
            return;
        }
        String stringExtra = intent.getStringExtra("browseTaskId");
        String stringExtra2 = intent.getStringExtra("browseTime");
        if (stringExtra == null || StringsKt__StringsJVMKt.isBlank(stringExtra) || stringExtra2 == null || StringsKt__StringsJVMKt.isBlank(stringExtra2)) {
            return;
        }
        registerPageBrowseTask(stringExtra, StringsKt__StringNumberConversionsKt.toIntOrNull(stringExtra2));
    }

    public final void registerPageBrowseTask(final String taskId, Integer browseTime) {
        Lifecycle lifecycle;
        View rootView = getRootView();
        if (rootView == null || browseTime == null || this.taskMap.containsKey(taskId) || browseTime.intValue() <= 0) {
            return;
        }
        final PageBrowseTask pageBrowseTask = new PageBrowseTask(rootView, browseTime.intValue(), taskId, null, 8, null);
        pageBrowseTask.setOnComplete(new Function0<Unit>() { // from class: com.tmall.campus.ui.task.TaskManager$registerPageBrowseTask$task$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Lifecycle lifecycle2;
                this.this$0.taskMap.remove(taskId);
                LifecycleOwner lifecycleOwner = this.this$0.getLifecycle().get();
                if (lifecycleOwner == null || (lifecycle2 = lifecycleOwner.getLifecycle()) == null) {
                    return;
                }
                lifecycle2.removeObserver(pageBrowseTask);
            }
        });
        LifecycleOwner lifecycleOwner = this.lifecycle.get();
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(pageBrowseTask);
        }
        this.taskMap.put(taskId, pageBrowseTask);
    }

    public final void addPageViewTask(@Nullable String taskId, @Nullable Integer browseTime) {
        if (taskId == null) {
            return;
        }
        registerPageBrowseTask(taskId, browseTime);
    }

    public final void startTask(@NotNull String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        ITask iTask = this.taskMap.get(taskId);
        if (iTask != null) {
            iTask.startTask();
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver, androidx.lifecycle.FullLifecycleObserver
    public void onDestroy(@NotNull LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.onDestroy(owner);
        Collection<ITask> collectionValues = this.taskMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((ITask) it.next()).stopTask();
        }
        this.taskMap.clear();
        clearRootView();
    }
}
