package com.alibaba.android.umbrella.link.util;

import androidx.annotation.NonNull;
import com.alibaba.android.umbrella.link.UMStringUtils;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import java.util.Random;

/* JADX INFO: loaded from: classes2.dex */
public final class UMLaunchId {
    public static final Random RANDOM = new Random();
    public static String launchId;

    public static String getLaunchId() {
        if (UMStringUtils.isEmpty(launchId)) {
            synchronized (UMLaunchId.class) {
                try {
                    if (UMStringUtils.isEmpty(launchId)) {
                        launchId = UMLinkLogUtils.getUtdid() + "-" + UMLinkLogUtils.getLLTimestamp() + RANDOM.nextInt(AVMDLDataLoader.KeyIsEnableEventInfo);
                    }
                } finally {
                }
            }
        }
        return launchId;
    }

    public static String createLinkId(@NonNull String str) {
        String str2;
        if (UMStringUtils.isNotEmpty(str)) {
            str2 = "-" + str;
        } else {
            str2 = "";
        }
        return UMLinkLogUtils.getUtdid() + "-" + UMLinkLogUtils.getLLTimestamp() + RANDOM.nextInt(AVMDLDataLoader.KeyIsEnableEventInfo) + str2;
    }
}
