package com.taobao.android.dinamicx.util;

import android.os.Parcelable;

/* JADX INFO: loaded from: classes6.dex */
public interface IDXViewStateSavable {
    void onRestoreInstanceState(Parcelable parcelable);

    Parcelable onSaveInstanceState();
}
