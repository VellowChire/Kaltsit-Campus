package com.taobao.android.nav;

import android.content.Intent;

/* JADX INFO: loaded from: classes6.dex */
public interface NavProcessor {
    String name();

    boolean process(Intent intent, NavContext navContext);

    boolean skip();
}
