package p007cj.mobile;

import android.webkit.ValueCallback;
import p007cj.mobile.p012fw.widget.web.AdTemplateWebView;

/* JADX INFO: renamed from: cj.mobile._2 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC1441_2 implements Runnable {

    /* JADX INFO: renamed from: _a */
    public final /* synthetic */ String f202_a;

    /* JADX INFO: renamed from: _b */
    public final /* synthetic */ String f203_b;

    /* JADX INFO: renamed from: _c */
    public final /* synthetic */ AdTemplateWebView f204_c;

    /* JADX INFO: renamed from: cj.mobile._2$_a */
    public class _a implements ValueCallback<String> {
        @Override // android.webkit.ValueCallback
        public final /* bridge */ /* synthetic */ void onReceiveValue(String str) {
        }
    }

    public RunnableC1441_2(AdTemplateWebView adTemplateWebView, String str, String str2) {
        this.f204_c = adTemplateWebView;
        this.f202_a = str;
        this.f203_b = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.f204_c.f2978_a) {
            return;
        }
        Object[] objArr = new Object[2];
        objArr[0] = this.f202_a;
        String str = this.f203_b;
        objArr[1] = (str == null || str.isEmpty()) ? "" : this.f203_b;
        this.f204_c.evaluateJavascript(String.format("javascript:%s(%s)", objArr), new _a());
    }
}
