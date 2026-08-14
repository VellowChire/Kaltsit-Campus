package com.alibaba.android.ultron.vfw.web;

import com.taobao.vessel.callback.OnLoadListener;

/* JADX INFO: loaded from: classes2.dex */
public class WebLoadListener implements OnLoadListener {
    public String mBizName;
    public String mPageUrl;
    public WebMaskView mWebMaskView;

    public WebLoadListener(WebMaskView webMaskView, String str, String str2) {
        this.mWebMaskView = webMaskView;
        this.mPageUrl = str;
        this.mBizName = str2;
    }
}
