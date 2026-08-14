package com.p1574uc.webview.internal.interfaces;

import android.webkit.ValueCallback;
import com.p1574uc.webview.base.annotations.Interface;
import java.util.Set;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Interface
public interface IGeolocationPermissions {
    void allow(String str);

    void clear(String str);

    void clearAll();

    void getAllowed(String str, ValueCallback<Boolean> valueCallback);

    void getOrigins(ValueCallback<Set<String>> valueCallback);
}
