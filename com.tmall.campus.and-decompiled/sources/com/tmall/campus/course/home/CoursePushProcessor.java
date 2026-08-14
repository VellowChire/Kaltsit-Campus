package com.tmall.campus.course.home;

import com.alibaba.fastjson.JSON;
import com.tmall.campus.baseapi.eventbus.LiveEventBus;
import com.tmall.campus.push.protocol.MessageDispatcher;
import com.tmall.campus.push.protocol.MessageSubscriber;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: CoursePushProcessor.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0014B\t\b\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0015\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\bJ\u0019\u0010\f\u001a\u00020\u00022\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u000e\u0010\u0004R \u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0015"}, m86443d2 = {"Lcom/tmall/campus/course/home/CoursePushProcessor;", "Lcom/tmall/campus/push/protocol/MessageSubscriber;", "", "init", "()V", "Lcom/tmall/campus/course/home/CoursePushProcessor$AITaskStatusObserver;", "observer", "registerObserver", "(Lcom/tmall/campus/course/home/CoursePushProcessor$AITaskStatusObserver;)V", "unregisterObserver", "", "data", "onMessageReceived", "(Ljava/lang/String;)V", "cleanupObservers", "", "Ljava/lang/ref/WeakReference;", "observers", "Ljava/util/List;", "<init>", "AITaskStatusObserver", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nCoursePushProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CoursePushProcessor.kt\ncom/tmall/campus/course/home/CoursePushProcessor\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,91:1\n1747#2,3:92\n1855#2,2:95\n*S KotlinDebug\n*F\n+ 1 CoursePushProcessor.kt\ncom/tmall/campus/course/home/CoursePushProcessor\n*L\n35#1:92,3\n69#1:95,2\n*E\n"})
public final class CoursePushProcessor implements MessageSubscriber {

    @NotNull
    public static final CoursePushProcessor INSTANCE = new CoursePushProcessor();

    @NotNull
    public static final List<WeakReference<AITaskStatusObserver>> observers = new ArrayList();

    /* JADX INFO: compiled from: CoursePushProcessor.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m86443d2 = {"Lcom/tmall/campus/course/home/CoursePushProcessor$AITaskStatusObserver;", "", "onAITaskStatusReceived", "", "result", "Lcom/tmall/campus/course/home/AITaskStatusResult;", "biz_course_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public interface AITaskStatusObserver {
        void onAITaskStatusReceived(@NotNull AITaskStatusResult result);
    }

    public final void init() {
        MessageDispatcher.INSTANCE.subscribe("AI_COURSE", this);
    }

    public final void registerObserver(@NotNull AITaskStatusObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        cleanupObservers();
        List<WeakReference<AITaskStatusObserver>> list = observers;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == observer) {
                    return;
                }
            }
        }
        observers.add(new WeakReference<>(observer));
    }

    public final void unregisterObserver(@NotNull final AITaskStatusObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        CollectionsKt__MutableCollectionsKt.removeAll((List) observers, (Function1) new Function1<WeakReference<AITaskStatusObserver>, Boolean>() { // from class: com.tmall.campus.course.home.CoursePushProcessor.unregisterObserver.1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull WeakReference<AITaskStatusObserver> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.get() == observer || it.get() == null);
            }
        });
    }

    public final void cleanupObservers() {
        CollectionsKt__MutableCollectionsKt.removeAll((List) observers, (Function1) new Function1<WeakReference<AITaskStatusObserver>, Boolean>() { // from class: com.tmall.campus.course.home.CoursePushProcessor.cleanupObservers.1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final Boolean invoke(@NotNull WeakReference<AITaskStatusObserver> it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return Boolean.valueOf(it.get() == null);
            }
        });
    }

    @Override // com.tmall.campus.push.protocol.MessageSubscriber
    public void onMessageReceived(@Nullable String data) {
        if (data == null) {
            return;
        }
        try {
            AITaskStatusResult aITaskStatusResult = (AITaskStatusResult) JSON.parseObject(data, AITaskStatusResult.class);
            cleanupObservers();
            Iterator<T> it = observers.iterator();
            int i = 0;
            while (it.hasNext()) {
                AITaskStatusObserver aITaskStatusObserver = (AITaskStatusObserver) ((WeakReference) it.next()).get();
                if (aITaskStatusObserver != null) {
                    try {
                        Intrinsics.checkNotNull(aITaskStatusResult);
                        aITaskStatusObserver.onAITaskStatusReceived(aITaskStatusResult);
                        i++;
                    } catch (Exception unused) {
                    }
                }
            }
            if (i == 0) {
                LiveEventBus liveEventBus = LiveEventBus.INSTANCE;
                Intrinsics.checkNotNull(aITaskStatusResult);
                LiveEventBus.send$default(liveEventBus, aITaskStatusResult, false, false, 6, null);
            }
        } catch (Exception unused2) {
        }
    }
}
