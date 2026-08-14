package com.tmall.ighw.wireless.task.gen;

import com.tmall.campus.bizwebview.BizWebViewInitJob;
import com.tmall.ighw.wireless.task.runtime.ITaskLoader;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class TaskLoader$$campus_biz_webview implements ITaskLoader {
    @Override // com.tmall.ighw.wireless.task.runtime.ITaskLoader
    public void loadInto(List<Runnable> list) {
        list.add(new BizWebViewInitJob());
    }
}
