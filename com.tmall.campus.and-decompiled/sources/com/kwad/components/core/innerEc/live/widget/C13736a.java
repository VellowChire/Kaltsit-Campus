package com.kwad.components.core.innerEc.live.widget;

import java.util.Observable;
import java.util.Observer;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.kwad.components.core.innerEc.live.widget.a */
/* JADX INFO: loaded from: classes5.dex */
public final class C13736a<T> extends Observable {

    /* JADX INFO: renamed from: XZ */
    private T f59221XZ;

    /* JADX INFO: renamed from: Ya */
    private final CopyOnWriteArrayList<Observer> f59222Ya = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: Yb */
    private boolean f59223Yb = false;

    /* JADX INFO: renamed from: Yc */
    private Throwable f59224Yc = null;

    private C13736a(T t) {
        this.f59221XZ = t;
    }

    /* JADX INFO: renamed from: h */
    public static <T> C13736a<T> m63816h(T t) {
        return new C13736a<>(null);
    }

    public final void onNext(T t) {
        if (this.f59223Yb || this.f59224Yc != null) {
            return;
        }
        this.f59221XZ = t;
        setChanged();
        notifyObservers(t);
    }

    @Override // java.util.Observable
    public final void addObserver(Observer observer) {
        if (!this.f59223Yb && this.f59224Yc == null) {
            this.f59222Ya.add(observer);
            super.addObserver(observer);
            observer.update(this, this.f59221XZ);
        }
    }
}
