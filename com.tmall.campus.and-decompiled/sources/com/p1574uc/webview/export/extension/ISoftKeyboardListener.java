package com.p1574uc.webview.export.extension;

import android.webkit.ValueCallback;
import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class ISoftKeyboardListener implements IExtender {
    public boolean displaySoftKeyboard(String str, int i, ValueCallback<String> valueCallback) {
        return false;
    }

    public boolean hideSoftKeyboard() {
        return false;
    }

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }

    public boolean onFinishComposingText() {
        return false;
    }
}
