package android.taobao.windvane.extra.performance.action;

import android.taobao.windvane.export.webview.IWebViewPageModel;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes.dex */
public class AddPropertyVisitor implements IPerformanceVisitor {
    public final String name;
    public final Object value;

    public AddPropertyVisitor(String str, Object obj) {
        this.name = str;
        this.value = obj;
    }

    @Override // android.taobao.windvane.extra.performance.action.IPerformanceVisitor
    public void accept(@NonNull IWebViewPageModel iWebViewPageModel) {
        iWebViewPageModel.onProperty(this.name, this.value);
    }
}
