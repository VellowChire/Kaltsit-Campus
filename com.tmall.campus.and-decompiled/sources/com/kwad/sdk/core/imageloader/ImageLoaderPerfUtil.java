package com.kwad.sdk.core.imageloader;

import com.kwad.sdk.commercial.C14471c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15621i;

/* JADX INFO: loaded from: classes5.dex */
public class ImageLoaderPerfUtil {
    private static final String TAG = "ImageLoaderPerfUtil";

    public static ImageLoaderInfo getInfo() {
        ImageLoaderInfo imageLoaderInfo = new ImageLoaderInfo();
        imageLoaderInfo.totalCount = C15554ai.m70865VB();
        imageLoaderInfo.successCount = C15554ai.m70866VC();
        imageLoaderInfo.failedCount = C15554ai.m70867VD();
        imageLoaderInfo.duration = C15554ai.m70889Vz();
        return imageLoaderInfo;
    }

    public static void report() {
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.sdk.core.imageloader.ImageLoaderPerfUtil.1
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public void doTask() {
                ImageLoaderInfo info = ImageLoaderPerfUtil.getInfo();
                if (info.totalCount == 0) {
                    C14994c.m68256w(ImageLoaderPerfUtil.TAG, "info.totalCount == 0");
                    return;
                }
                C14994c.m68247d(ImageLoaderPerfUtil.TAG, "ImageLoaderInfo:" + info.toJson().toString());
                C14471c.m66822r(info);
            }
        });
    }
}
