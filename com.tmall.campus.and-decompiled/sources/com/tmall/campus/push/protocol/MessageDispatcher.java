package com.tmall.campus.push.protocol;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: MessageDispatcher.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR&\u0010\u000f\u001a\u0014\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u000e0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/push/protocol/MessageDispatcher;", "", "", "type", "Lcom/tmall/campus/push/protocol/MessageSubscriber;", "subscriber", "", "subscribe", "(Ljava/lang/String;Lcom/tmall/campus/push/protocol/MessageSubscriber;)V", "Lcom/tmall/campus/push/protocol/MessageInfo;", "message", "dispatchMessage", "(Lcom/tmall/campus/push/protocol/MessageInfo;)V", "Ljava/util/concurrent/ConcurrentHashMap;", "", "subscribersMap", "Ljava/util/concurrent/ConcurrentHashMap;", "<init>", "()V", "campus_push_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nMessageDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MessageDispatcher.kt\ncom/tmall/campus/push/protocol/MessageDispatcher\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,39:1\n72#2,2:40\n1#3:42\n*S KotlinDebug\n*F\n+ 1 MessageDispatcher.kt\ncom/tmall/campus/push/protocol/MessageDispatcher\n*L\n12#1:40,2\n12#1:42\n*E\n"})
public final class MessageDispatcher {

    @NotNull
    public static final MessageDispatcher INSTANCE = new MessageDispatcher();

    @NotNull
    public static final ConcurrentHashMap<String, List<MessageSubscriber>> subscribersMap = new ConcurrentHashMap<>();

    public final synchronized void subscribe(@NotNull String type, @NotNull MessageSubscriber subscriber) {
        List<MessageSubscriber> listPutIfAbsent;
        try {
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(subscriber, "subscriber");
            ConcurrentHashMap<String, List<MessageSubscriber>> concurrentHashMap = subscribersMap;
            List<MessageSubscriber> arrayList = concurrentHashMap.get(type);
            if (arrayList == null && (listPutIfAbsent = concurrentHashMap.putIfAbsent(type, (arrayList = new ArrayList<>()))) != null) {
                arrayList = listPutIfAbsent;
            }
            List<MessageSubscriber> list = arrayList;
            Intrinsics.checkNotNull(list);
            synchronized (list) {
                list.add(subscriber);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void dispatchMessage(@NotNull MessageInfo message) {
        Intrinsics.checkNotNullParameter(message, "message");
        List<MessageSubscriber> list = subscribersMap.get(message.getType());
        if (list == null) {
            return;
        }
        synchronized (list) {
            try {
                Iterator<MessageSubscriber> it = list.iterator();
                while (it.hasNext()) {
                    it.next().onMessageReceived(message.getData());
                }
                Unit unit = Unit.INSTANCE;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
