package com.p1574uc.webview.export;

import android.graphics.Bitmap;
import com.p1574uc.webview.base.annotations.Api;

/* JADX INFO: compiled from: U4Source */
/* JADX INFO: loaded from: classes8.dex */
@Api
public class WebHistoryItem {
    protected android.webkit.WebHistoryItem mItem = null;

    public String getUrl() {
        return this.mItem.getUrl();
    }

    public String getOriginalUrl() {
        return this.mItem.getOriginalUrl();
    }

    public String getTitle() {
        return this.mItem.getTitle();
    }

    public Bitmap getFavicon() {
        return this.mItem.getFavicon();
    }

    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public synchronized WebHistoryItem m87499clone() {
        return null;
    }
}
