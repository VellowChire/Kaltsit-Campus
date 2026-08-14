package com.p1574uc.webview.internal.interfaces;

import com.p1574uc.webview.base.annotations.Interface;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface IImageInfoListener {
    void onFocusImageUpdated(String str);

    void onImageAdded(String str, String str2, int i, int i2, int i3);

    void onImageDeleted(String str);

    void onImageUpdated(String str, int i);
}
