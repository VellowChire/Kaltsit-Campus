package com.taobao.android.nav;

/* JADX INFO: loaded from: classes6.dex */
public interface Chain<T> {
    boolean runWithNavContext(NavContext navContext);

    Chain then(T t);
}
