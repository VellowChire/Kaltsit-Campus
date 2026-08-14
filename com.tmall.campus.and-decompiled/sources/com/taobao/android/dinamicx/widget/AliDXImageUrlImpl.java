package com.taobao.android.dinamicx.widget;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.taobao.android.dinamicx.widget.DXImageWidgetNode;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.tao.util.ImageStrategyDecider;

/* JADX INFO: loaded from: classes6.dex */
public class AliDXImageUrlImpl implements IDXWebImageUrlInterface {
    @Override // com.taobao.android.dinamicx.widget.IDXWebImageUrlInterface
    @Nullable
    public String decideUrl(@NonNull String str, int i, int i2, @NonNull DXImageWidgetNode.ImageOption imageOption) {
        ImageStrategyConfig.Builder builderNewBuilderWithName;
        int i3;
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (!TextUtils.isEmpty(imageOption.module) && (i3 = imageOption.moduleId) > -1) {
                builderNewBuilderWithName = ImageStrategyConfig.newBuilderWithName(imageOption.module, i3);
            } else {
                builderNewBuilderWithName = ImageStrategyConfig.newBuilderWithName(imageOption.module);
            }
            if (imageOption.getDownloadType() == 2) {
                builderNewBuilderWithName.forceWebPOn(true);
            }
            if (imageOption.isNeedLimitSize() && "heightLimit".equals(imageOption.sizeType)) {
                builderNewBuilderWithName.setSizeLimitType(ImageStrategyConfig.SizeLimitType.HEIGHT_LIMIT);
            }
            builderNewBuilderWithName.setFinalImageQuality(AliDXNewImageViewImpl.getImageQuality(imageOption));
            return ImageStrategyDecider.decideUrl(str, Integer.valueOf(i), Integer.valueOf(i2), builderNewBuilderWithName.build());
        } catch (Throwable unused) {
            return null;
        }
    }
}
