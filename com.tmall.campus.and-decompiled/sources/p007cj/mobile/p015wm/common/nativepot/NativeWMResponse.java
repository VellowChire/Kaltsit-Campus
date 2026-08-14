package p007cj.mobile.p015wm.common.nativepot;

import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import p007cj.mobile.p015wm.common.Ilistener.IWMAppDownloadListener;

/* JADX INFO: loaded from: classes.dex */
public interface NativeWMResponse {
    void bindToAdContainer(ViewGroup viewGroup, View view);

    ViewGroup buildContainer();

    HtmlBean buildHtmlView();

    WMVideoBean buildVideoView(WMVideoOption wMVideoOption, WMVideoListener wMVideoListener);

    AdBaseInfo getBaseInfo();

    void notifyAdViewShow();

    void registerClickableViews(List<View> list);

    void setAppDownloadListener(IWMAppDownloadListener iWMAppDownloadListener);
}
