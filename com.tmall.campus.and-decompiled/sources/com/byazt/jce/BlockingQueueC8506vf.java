package com.byazt.jce;

import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.byazt.jce.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE, 16})
public final class BlockingQueueC8506vf<T> implements BlockingQueue<T> {

    /* JADX INFO: renamed from: vf */
    public final BlockingQueue<T> f37472vf;

    public BlockingQueueC8506vf(BlockingQueue blockingQueue) {
        if (blockingQueue == null) {
            this.f37472vf = new SynchronousQueue();
        } else {
            this.f37472vf = blockingQueue;
        }
    }

    @Override // java.util.concurrent.BlockingQueue
    public T take() throws InterruptedException {
        return this.f37472vf.take();
    }

    @Override // java.util.concurrent.BlockingQueue
    public T poll(long j, TimeUnit timeUnit) throws InterruptedException {
        try {
            return this.f37472vf.poll(j, timeUnit);
        } catch (IllegalMonitorStateException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    public final String m38957vf() {
        return this.f37472vf.getClass().getName();
    }

    /* JADX INFO: renamed from: a */
    public final BlockingQueue m38955a() {
        return this.f37472vf;
    }

    /* JADX INFO: renamed from: t */
    public int m38956t() {
        return this.f37472vf.size();
    }

    @Override // java.util.Collection
    public final int size() {
        return m38956t();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue, java.util.Collection
    public boolean add(T t) {
        return this.f37472vf.add(t);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection collection) {
        return this.f37472vf.addAll(collection);
    }

    @Override // java.util.Collection
    public void clear() {
        this.f37472vf.clear();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public boolean contains(Object obj) {
        return this.f37472vf.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection collection) {
        return this.f37472vf.containsAll(collection);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection collection) {
        return this.f37472vf.drainTo(collection);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int drainTo(Collection collection, int i) {
        return this.f37472vf.drainTo(collection, i);
    }

    @Override // java.util.Queue
    public T element() {
        return this.f37472vf.element();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f37472vf.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f37472vf.iterator();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Queue
    public boolean offer(T t) {
        return this.f37472vf.offer(t);
    }

    @Override // java.util.concurrent.BlockingQueue
    public boolean offer(T t, long j, TimeUnit timeUnit) throws InterruptedException {
        return this.f37472vf.offer(t, j, timeUnit);
    }

    @Override // java.util.Queue
    public T peek() {
        return this.f37472vf.peek();
    }

    @Override // java.util.Queue
    public T poll() {
        return this.f37472vf.poll();
    }

    @Override // java.util.concurrent.BlockingQueue
    public void put(T t) throws InterruptedException {
        this.f37472vf.put(t);
    }

    @Override // java.util.concurrent.BlockingQueue
    public int remainingCapacity() {
        return this.f37472vf.remainingCapacity();
    }

    @Override // java.util.Queue
    public T remove() {
        return this.f37472vf.remove();
    }

    @Override // java.util.concurrent.BlockingQueue, java.util.Collection
    public boolean remove(Object obj) {
        return this.f37472vf.remove(obj);
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection collection) {
        return this.f37472vf.removeAll(collection);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection collection) {
        return this.f37472vf.retainAll(collection);
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return new Object[0];
    }

    @Override // java.util.Collection
    public <T> T[] toArray(T[] tArr) {
        if (tArr.length > 0) {
            tArr[0] = null;
        }
        return tArr;
    }
}
