package com.taobao.themis.utils.p1476io;

import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ByteArrayPool.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m86443d2 = {"Lcom/taobao/themis/utils/io/ByteArrayPool;", "", "ConcurrentLinkedList", "themis_utils_release"}, m86444k = 1, m86445mv = {1, 6, 0})
public final class ByteArrayPool {

    /* JADX INFO: compiled from: ByteArrayPool.kt */
    @Metadata(m86442d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0015\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010\u0007J\u000f\u0010\b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\t¨\u0006\n"}, m86443d2 = {"Lcom/taobao/themis/utils/io/ByteArrayPool$ConcurrentLinkedList;", "T", "Ljava/util/LinkedList;", "(Lcom/taobao/themis/utils/io/ByteArrayPool;)V", "offer", "", "o", "(Ljava/lang/Object;)Z", "poll", "()Ljava/lang/Object;", "themis_utils_release"}, m86444k = 1, m86445mv = {1, 6, 0}, m86447xi = 48)
    public final class ConcurrentLinkedList<T> extends LinkedList<T> {
        final /* synthetic */ ByteArrayPool this$0;

        public ConcurrentLinkedList(ByteArrayPool this$0) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
        }

        public /* bridge */ int getSize() {
            return super.size();
        }

        @Override // java.util.LinkedList, java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public final /* bridge */ T remove(int i) {
            return (T) removeAt(i);
        }

        public /* bridge */ Object removeAt(int i) {
            return super.remove(i);
        }

        @Override // java.util.LinkedList, java.util.AbstractCollection, java.util.Collection, java.util.List, java.util.Deque
        public final /* bridge */ int size() {
            return getSize();
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        @Nullable
        public T poll() {
            T t;
            synchronized (this) {
                t = (T) super.poll();
            }
            return t;
        }

        @Override // java.util.LinkedList, java.util.Deque, java.util.Queue
        public boolean offer(T o) {
            boolean zOffer;
            synchronized (this) {
                zOffer = super.offer(o);
            }
            return zOffer;
        }
    }
}
