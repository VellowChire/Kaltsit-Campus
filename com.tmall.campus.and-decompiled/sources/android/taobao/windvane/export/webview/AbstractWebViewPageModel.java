package android.taobao.windvane.export.webview;

/* JADX INFO: loaded from: classes.dex */
public class AbstractWebViewPageModel implements IWebViewPageModel {
    @Override // android.taobao.windvane.export.webview.IWebViewPageModel
    public void onProperty(String str, Object obj) {
    }

    @Override // android.taobao.windvane.export.webview.IWebViewPageModel
    public void onStage(String str, long j) {
    }

    @Override // android.taobao.windvane.export.webview.IWebViewPageModel
    public final void onStageIfAbsent(String str, long j) {
        onStage(str, j);
    }

    @Override // android.taobao.windvane.export.webview.IWebViewPageModel
    public final void onPropertyIfAbsent(String str, Object obj) {
        onProperty(str, obj);
    }
}
