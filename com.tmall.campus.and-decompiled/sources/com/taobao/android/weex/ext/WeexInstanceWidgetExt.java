package com.taobao.android.weex.ext;

import androidx.annotation.MainThread;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public interface WeexInstanceWidgetExt {

    public interface ICreateWidgetComponentListener {
        void createWidgetComponent(int i, HashMap<String, String> map);

        void destroyWidgetComponent(int i);
    }

    void createWidgetComponent(int i, HashMap<String, String> map);

    @MainThread
    void destroyWidgetComponent(int i);

    @MainThread
    void setCreateWidgetComponentListener(ICreateWidgetComponentListener iCreateWidgetComponentListener);
}
