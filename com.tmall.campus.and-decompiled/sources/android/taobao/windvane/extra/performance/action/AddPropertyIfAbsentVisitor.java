package android.taobao.windvane.extra.performance.action;

import android.taobao.windvane.export.webview.IWebViewPageModel;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class AddPropertyIfAbsentVisitor extends AddPropertyVisitor {
    public AddPropertyIfAbsentVisitor(String str, Object obj) {
        super(str, obj);
    }

    @Override // android.taobao.windvane.extra.performance.action.AddPropertyVisitor, android.taobao.windvane.extra.performance.action.IPerformanceVisitor
    public void accept(@NonNull IWebViewPageModel iWebViewPageModel) {
        iWebViewPageModel.onPropertyIfAbsent(this.name, this.value);
    }
}
