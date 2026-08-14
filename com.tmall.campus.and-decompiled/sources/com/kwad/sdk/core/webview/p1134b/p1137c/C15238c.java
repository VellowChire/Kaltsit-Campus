package com.kwad.sdk.core.webview.p1134b.p1137c;

import com.alibaba.dingpaas.aim.AIMFileMimeType;
import com.alibaba.fastjson.support.spring.FastJsonJsonView;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.kwad.sdk.core.webview.b.c.c */
/* JADX INFO: loaded from: classes5.dex */
public final class C15238c {
    private static final List<String> bcW;

    static {
        ArrayList arrayList = new ArrayList();
        bcW = arrayList;
        arrayList.add("application/x-javascript");
        arrayList.add("image/jpeg");
        arrayList.add("image/tiff");
        arrayList.add("text/css");
        arrayList.add("text/html");
        arrayList.add(AIMFileMimeType.MT_IMAGE_GIF);
        arrayList.add("image/png");
        arrayList.add(FastJsonJsonView.DEFAULT_JSONP_CONTENT_TYPE);
        arrayList.add("video/mp4");
        arrayList.add("audio/mpeg");
        arrayList.add("application/json");
        arrayList.add(AIMFileMimeType.MT_IMAGE_WEBP);
        arrayList.add("image/apng");
        arrayList.add("image/svg+xml");
        arrayList.add("application/octet-stream");
    }

    /* JADX INFO: renamed from: fU */
    public static boolean m69571fU(String str) {
        return bcW.contains(str);
    }
}
