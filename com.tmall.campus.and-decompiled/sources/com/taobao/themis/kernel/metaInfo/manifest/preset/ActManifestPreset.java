package com.taobao.themis.kernel.metaInfo.manifest.preset;

import com.alibaba.fastjson.JSON;
import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ActManifestPreset.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class ActManifestPreset implements IPresetProvider {

    @NotNull
    public static final ActManifestPreset INSTANCE = new ActManifestPreset();

    @NotNull
    public static final String content = "{\n  \"appInfo\": {\n    \"name\": \"会场框架预设\",\n    \"appId\": \"1011398\",\n    \"version\": \"1.0.2\"\n  },\n  \"container\": {\n    \"pages\": [\n      {\n        \"renderer\": \"web\",\n        \"external\": true,\n        \"id\": \"entry\",\n        \"url\": \"https://pages-fast.m.taobao.com\"\n      },\n      {\n        \"renderer\": \"web\",\n        \"external\": true,\n        \"pageType\": \"swiper\",\n        \"children\": [\n          \"entry\"\n        ],\n        \"id\": \"main\",\n        \"groupConfig\": {\n          \"swiperEnable\": false\n        }\n      }\n    ],\n    \"solution\": {\n      \"type\": \"tabs\"\n    },\n    \"tabBar\": {\n      \"mode\": \"act\",\n      \"invisible\": true,\n      \"items\": [\n        {\n          \"iconNormal\": \"https://img.alicdn.com/imgextra/i3/O1CN01M61D7f1rnf2UNw06a_!!6000000005676-2-tps-100-124.png\",\n          \"iconSelected\": \"https://img.alicdn.com/imgextra/i2/O1CN01EpZJhF1Ejkdv1bgrY_!!6000000000388-2-tps-100-124.png\",\n          \"pageId\": \"main\"\n        }\n      ]\n    },\n    \"window\": {\n      \"navBarHide\": true\n    }\n  },\n  \"variables\": [\n    {\n      \"path\": \"$.container.pages[0].url\",\n      \"value\": \"${navigationUrl}\"\n    },\n    {\n      \"path\": \"$.appInfo.appId\",\n      \"value\": \"${appId}\"\n    }\n  ]\n}";

    @Override // com.taobao.themis.kernel.metaInfo.manifest.preset.IPresetProvider
    @Nullable
    public AppManifest getManifestPreset(@NotNull PresetBaseInfo baseInfo) {
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        if (Intrinsics.areEqual(baseInfo.getName(), "act")) {
            return (AppManifest) JSON.parseObject(content, AppManifest.class);
        }
        return null;
    }
}
