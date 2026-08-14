package android.taobao.windvane.extra.performance.action;

import android.taobao.windvane.export.webview.IWebViewPageModel;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public interface IPerformanceVisitor {
    void accept(@NonNull IWebViewPageModel iWebViewPageModel);
}
