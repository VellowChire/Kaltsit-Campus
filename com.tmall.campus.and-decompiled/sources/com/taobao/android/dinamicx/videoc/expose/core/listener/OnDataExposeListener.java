package com.taobao.android.dinamicx.videoc.expose.core.listener;

import android.util.Pair;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public interface OnDataExposeListener<ExposeKey, ExposeData> {
    void onBatchDataExpose(@NonNull List<Pair<ExposeKey, ExposeData>> list, String str);

    void onDataExpose(ExposeKey exposekey, ExposeData exposedata, String str);
}
