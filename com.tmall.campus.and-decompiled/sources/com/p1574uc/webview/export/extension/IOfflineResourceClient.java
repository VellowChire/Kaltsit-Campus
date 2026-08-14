package com.p1574uc.webview.export.extension;

import com.p1574uc.webview.base.IExtender;
import com.p1574uc.webview.base.annotations.Api;
import com.p1574uc.webview.export.WebResourceResponse;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public abstract class IOfflineResourceClient implements IExtender {
    public static final int RESOURCE_TYPE_AOT_CACHE = 3;
    public static final int RESOURCE_TYPE_AOT_COVERAGE = 2;
    public static final int RESOURCE_TYPE_AOT_SCRIPT = 1;

    public WebResourceResponse getResource(int i, String str) {
        return null;
    }

    @Override // com.p1574uc.webview.base.IExtender
    public Object invoke(int i, Object[] objArr) {
        return null;
    }
}
