package p007cj.mobile.view;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebView;
import p007cj.mobile.view.ext.WebViewScrollListener;

/* JADX INFO: loaded from: classes.dex */
public class ScrollWebView extends WebView {
    public WebViewScrollListener scrollListener;

    public ScrollWebView(Context context) {
        super(context);
    }

    @Override // android.webkit.WebView, android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        WebViewScrollListener webViewScrollListener = this.scrollListener;
        if (webViewScrollListener != null) {
            webViewScrollListener.onScroll(i, i2, i3, i4);
        }
    }

    public void setScrollListener(WebViewScrollListener webViewScrollListener) {
        this.scrollListener = webViewScrollListener;
    }

    public ScrollWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ScrollWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public ScrollWebView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
