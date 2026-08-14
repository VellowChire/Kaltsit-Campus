package com.taobao.android.nav;

import android.content.Intent;

/* JADX INFO: loaded from: classes6.dex */
interface Node<T> {
    void addNext(T t);

    boolean execute(Intent intent, NavContext navContext);

    T getNext();
}
