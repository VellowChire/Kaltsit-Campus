package com.byazt.rfk;

import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.rfk.InterfaceC9740a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: renamed from: com.byazt.rfk.t */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 89, 15})
public abstract class AbstractC9744t<T, F extends InterfaceC9740a> {

    /* JADX INFO: renamed from: a */
    public T f43818a;

    /* JADX INFO: renamed from: t */
    public F f43819t;

    /* JADX INFO: renamed from: vf */
    public final List<InterfaceC9746w<?>> f43820vf = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: vf */
    public final void m46977vf(InterfaceC9746w<?> interfaceC9746w) {
        if (interfaceC9746w != null) {
            this.f43820vf.add(interfaceC9746w);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m46976a(InterfaceC9746w<?> interfaceC9746w) {
        if (interfaceC9746w != null) {
            this.f43820vf.remove(interfaceC9746w);
        }
    }

    public final F getContext() {
        return this.f43819t;
    }
}
