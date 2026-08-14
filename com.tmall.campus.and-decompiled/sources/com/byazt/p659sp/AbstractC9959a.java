package com.byazt.p659sp;

import com.byazt.p675tg.InterfaceC10114vf;

/* JADX INFO: renamed from: com.byazt.sp.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 4, 63})
public abstract class AbstractC9959a<T> {

    /* JADX INFO: renamed from: vf */
    public volatile T f44839vf;

    /* JADX INFO: renamed from: vf */
    public abstract T mo48095vf(Object... objArr);

    /* JADX INFO: renamed from: a */
    public final T m48094a(Object... objArr) {
        if (this.f44839vf == null) {
            synchronized (this) {
                try {
                    if (this.f44839vf == null) {
                        this.f44839vf = mo48095vf(objArr);
                    }
                } finally {
                }
            }
        }
        return this.f44839vf;
    }
}
