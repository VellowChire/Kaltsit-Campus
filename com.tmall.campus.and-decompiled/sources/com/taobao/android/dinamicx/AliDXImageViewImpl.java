package com.taobao.android.dinamicx;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import com.taobao.android.AliImageListener;
import com.taobao.android.AliImageOptions;
import com.taobao.android.AliImageServiceFetcher;
import com.taobao.android.AliImageStrategyConfigBuilderInterface;
import com.taobao.android.AliImageSuccEvent;
import com.taobao.android.AliUrlImageViewInterface;
import com.taobao.android.dinamicx.widget.DXImageWidgetNode;
import com.taobao.android.dinamicx.widget.IDXWebImageInterface;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliDXImageViewImpl implements IDXWebImageInterface {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.dinamicx.widget.IDXWebImageInterface
    public ImageView buildView(Context context) {
        AliUrlImageViewInterface aliUrlImageViewInterface = (AliUrlImageViewInterface) AliImageServiceFetcher.getImageService().newUrlImageView(context);
        aliUrlImageViewInterface.setReusableImageShape(true);
        return (ImageView) aliUrlImageViewInterface;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.taobao.android.dinamicx.widget.IDXWebImageInterface
    public void setImage(ImageView imageView, String str, final DXImageWidgetNode.ImageOption imageOption) {
        AliImageStrategyConfigBuilderInterface aliImageStrategyConfigBuilderInterfaceNewImageStrategyConfigBuilder;
        int i;
        AliUrlImageViewInterface aliUrlImageViewInterface = (AliUrlImageViewInterface) imageView;
        aliUrlImageViewInterface.setSkipAutoSize(imageOption.isAnimated() || imageOption.isForceOriginal());
        aliUrlImageViewInterface.setAutoRelease(imageOption.isAutoRelease());
        aliUrlImageViewInterface.setPlaceHoldForeground(imageOption.placeHolder);
        aliUrlImageViewInterface.setPlaceHoldImageResId(imageOption.placeHolderResId);
        aliUrlImageViewInterface.setDarkModeOverlay(imageOption.isNeedDarkModeOverlay(), (int) (imageOption.getDarkModeOverlayOpacity() * 255.0d));
        if (imageOption.isNeedClipRadius()) {
            int[] iArr = imageOption.cornerRadii;
            aliUrlImageViewInterface.setCornerRadius(iArr[0], iArr[1], iArr[3], iArr[2]);
            aliUrlImageViewInterface.setShape(1);
        }
        if (imageOption.isNeedBorderWidth()) {
            aliUrlImageViewInterface.setStrokeWidth(imageOption.borderWidth);
        }
        if (imageOption.isNeedBorderColor()) {
            aliUrlImageViewInterface.setStrokeColor(imageOption.borderColor);
        }
        if (!TextUtils.isEmpty(imageOption.module) && (i = imageOption.moduleId) > -1) {
            aliImageStrategyConfigBuilderInterfaceNewImageStrategyConfigBuilder = aliUrlImageViewInterface.newImageStrategyConfigBuilder(imageOption.module, i);
        } else {
            aliImageStrategyConfigBuilderInterfaceNewImageStrategyConfigBuilder = aliUrlImageViewInterface.newImageStrategyConfigBuilder(imageOption.module);
        }
        if (imageOption.isNeedLimitSize() && "heightLimit".equals(imageOption.sizeType)) {
            aliImageStrategyConfigBuilderInterfaceNewImageStrategyConfigBuilder.setSizeLimitType(AliImageStrategyConfigBuilderInterface.AliSizeLimitType.HEIGHT_LIMIT);
        }
        aliUrlImageViewInterface.setStrategyConfig(aliImageStrategyConfigBuilderInterfaceNewImageStrategyConfigBuilder.build());
        if (imageOption.listener != null) {
            aliUrlImageViewInterface.succListener(new AliImageListener<AliImageSuccEvent>() { // from class: com.taobao.android.dinamicx.AliDXImageViewImpl.1
                @Override // com.taobao.android.AliImageListener
                public boolean onHappen(AliImageSuccEvent aliImageSuccEvent) {
                    DXImageWidgetNode.ImageResult imageResult = new DXImageWidgetNode.ImageResult();
                    imageResult.drawable = aliImageSuccEvent.getDrawable();
                    imageOption.listener.onHappen(imageResult);
                    return false;
                }
            });
        } else {
            aliUrlImageViewInterface.succListener(null);
        }
        setImageUrl(str, aliUrlImageViewInterface, imageOption);
    }

    private void setImageUrl(String str, AliUrlImageViewInterface aliUrlImageViewInterface, DXImageWidgetNode.ImageOption imageOption) {
        if (imageOption.isNeedSetImageUrl()) {
            AliImageOptions aliImageOptions = new AliImageOptions();
            if (imageOption.getExtendParams() != null) {
                for (Map.Entry<String, String> entry : imageOption.getExtendParams().entrySet()) {
                    aliImageOptions.addLoaderExtra(entry.getKey(), entry.getValue());
                }
            }
            if (imageOption.getOpenTraceContext() != null) {
                aliImageOptions.setOpenTraceContext(imageOption.getOpenTraceContext());
            }
            aliUrlImageViewInterface.setEnableSizeInLayoutParams(imageOption.isEnableSizeInLayoutParams());
            aliUrlImageViewInterface.setImageUrl(str, aliImageOptions);
        }
    }
}
