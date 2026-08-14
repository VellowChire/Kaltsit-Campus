package com.taobao.network.lifecycle;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes6.dex */
public class Subject {
    public List<Observer> observers = new CopyOnWriteArrayList();

    public void notify(Object obj) {
        Iterator<Observer> it = this.observers.iterator();
        while (it.hasNext()) {
            it.next().call(obj);
        }
    }

    public static Subject instance() {
        return Holder.INSTANCE;
    }

    public static class Holder {
        public static final Subject INSTANCE = new Subject();
    }
}
