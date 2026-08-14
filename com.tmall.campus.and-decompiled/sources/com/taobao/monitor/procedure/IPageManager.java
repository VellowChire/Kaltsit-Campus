package com.taobao.monitor.procedure;

import android.view.View;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public interface IPageManager {
    @NonNull
    IPage getPage(View view);

    @NonNull
    IPage getPageGroup(View view);
}
