package com.taobao.android.dinamicx.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.taobao.android.dinamic.dinamic.DinamicAttr;
import com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor;
import com.taobao.android.dinamic.ext.component.view.TImageView;
import com.taobao.android.dinamic.model.DinamicParams;
import com.taobao.android.dinamic.property.DAttrConstant;
import com.taobao.android.dinamic.property.DAttrUtils;
import com.taobao.android.dinamic.property.ScreenTool;
import com.taobao.tao.image.ImageStrategyConfig;
import com.taobao.uikit.extend.feature.view.TUrlImageView;
import com.taobao.uikit.feature.features.ImageShapeFeature;
import com.taobao.uikit.feature.features.RatioFeature;

/* JADX INFO: loaded from: classes6.dex */
public class TImageViewConstructor extends DinamicViewAdvancedConstructor {
    private static final String IMAGEVIEW_ASPECT_RATIO = "tAspectRatio";
    private static final String IMAGEVIEW_IMAGE = "tImage";
    private static final String IMAGEVIEW_IMAGE_URL = "tImageUrl";
    private static final String IMAGEVIEW_LOCAL_IMAGE_NAME = "tLocalImageName";
    private static final String IMAGEVIEW_SCALE_TYPE = "tScaleType";
    private static final String IMAGEVIEW_SCALE_TYPE_CENTER_CROP = "centerCrop";
    private static final String IMAGEVIEW_SCALE_TYPE_FIT_CENTER = "fitCenter";
    private static final String IMAGEVIEW_SCALE_TYPE_FIT_XY = "fitXY";
    public static final String TAG = "TImageViewConstructor";

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public View initializeViewWithModule(String str, Context context, AttributeSet attributeSet, DinamicParams dinamicParams) {
        if ("guess".equals(dinamicParams.getModule())) {
            TImageView tImageView = new TImageView(context, attributeSet);
            tImageView.setStrategyConfig(ImageStrategyConfig.newBuilderWithName("guess", 5120).build());
            return tImageView;
        }
        return new TImageView(context, attributeSet);
    }

    @DinamicAttr(attrSet = {DAttrConstant.VIEW_WIDTH, DAttrConstant.VIEW_HEIGHT, IMAGEVIEW_ASPECT_RATIO})
    public void setAspectRatio(TUrlImageView tUrlImageView, String str, String str2, String str3) {
        boolean z = !TextUtils.equals(str, DAttrConstant.MATCH_CONTENT) && TextUtils.equals(str2, DAttrConstant.MATCH_CONTENT);
        if (z || (TextUtils.equals(str, DAttrConstant.MATCH_CONTENT) && !TextUtils.equals(str2, DAttrConstant.MATCH_CONTENT))) {
            double dDoubleValue = -1.0d;
            try {
                if (!TextUtils.isEmpty(str3)) {
                    dDoubleValue = Double.valueOf(str3).doubleValue();
                }
            } catch (Throwable unused) {
            }
            if (z) {
                if (dDoubleValue > 0.0d) {
                    RatioFeature ratioFeatureFindFeature = tUrlImageView.findFeature(RatioFeature.class);
                    if (ratioFeatureFindFeature == null) {
                        ratioFeatureFindFeature = new RatioFeature();
                        ratioFeatureFindFeature.setRatio((float) (1.0d / dDoubleValue));
                        tUrlImageView.addFeature(ratioFeatureFindFeature);
                    } else {
                        ratioFeatureFindFeature.setRatio((float) (1.0d / dDoubleValue));
                    }
                    ratioFeatureFindFeature.setOrientation(0);
                    return;
                }
                if (tUrlImageView.getLayoutParams() != null) {
                    tUrlImageView.removeFeature(RatioFeature.class);
                    tUrlImageView.getLayoutParams().height = 0;
                    return;
                }
                return;
            }
            if (dDoubleValue > 0.0d) {
                RatioFeature ratioFeatureFindFeature2 = tUrlImageView.findFeature(RatioFeature.class);
                if (ratioFeatureFindFeature2 == null) {
                    ratioFeatureFindFeature2 = new RatioFeature();
                    ratioFeatureFindFeature2.setRatio((float) dDoubleValue);
                    tUrlImageView.addFeature(ratioFeatureFindFeature2);
                } else {
                    ratioFeatureFindFeature2.setRatio((float) dDoubleValue);
                }
                ratioFeatureFindFeature2.setOrientation(1);
                return;
            }
            if (tUrlImageView.getLayoutParams() != null) {
                tUrlImageView.removeFeature(RatioFeature.class);
                tUrlImageView.getLayoutParams().width = 0;
            }
        }
    }

    @DinamicAttr(attrSet = {IMAGEVIEW_IMAGE_URL})
    public void setImageUrl(TImageView tImageView, String str) {
        tImageView.setImageUrl(str);
    }

    @DinamicAttr(attrSet = {IMAGEVIEW_LOCAL_IMAGE_NAME, IMAGEVIEW_IMAGE})
    public void setLocalRes(final TImageView tImageView, final String str, Drawable drawable) {
        if (str == null) {
            tImageView.setImageDrawable(drawable);
        } else {
            final Context context = tImageView.getContext();
            new AsyncTask<Void, Void, Drawable>() { // from class: com.taobao.android.dinamicx.component.TImageViewConstructor.1
                @Override // android.os.AsyncTask
                public Drawable doInBackground(Void... voidArr) {
                    int drawableId = TImageViewConstructor.this.getDrawableId(context, str);
                    if (drawableId == 0) {
                        return null;
                    }
                    try {
                        return context.getDrawable(drawableId);
                    } catch (Exception e) {
                        Log.e(TImageViewConstructor.TAG, "Get layout parser exception", e);
                        return null;
                    }
                }

                @Override // android.os.AsyncTask
                public void onPostExecute(Drawable drawable2) {
                    tImageView.setImageDrawable(drawable2);
                }
            }.executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getDrawableId(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return context.getResources().getIdentifier(str, "drawable", context.getPackageName());
        } catch (Exception e) {
            Log.e(TAG, "getDrawableId exception", e);
            return 0;
        }
    }

    @DinamicAttr(attrSet = {IMAGEVIEW_SCALE_TYPE})
    public void setImageScaleType(TImageView tImageView, String str) {
        if (TextUtils.isEmpty(str)) {
            tImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            return;
        }
        if (IMAGEVIEW_SCALE_TYPE_FIT_XY.equals(str)) {
            tImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            return;
        }
        if (IMAGEVIEW_SCALE_TYPE_FIT_CENTER.equals(str)) {
            tImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else if (IMAGEVIEW_SCALE_TYPE_CENTER_CROP.equals(str)) {
            tImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        } else {
            tImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }

    @Override // com.taobao.android.dinamic.dinamic.DinamicViewAdvancedConstructor
    public void setBackground(View view, String str, String str2, String str3, String str4) {
        view.setBackgroundColor(DAttrUtils.parseColor(str4, 0));
        TImageView tImageView = (TImageView) view;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            if (((ImageShapeFeature) tImageView.findFeature(ImageShapeFeature.class)) != null) {
                tImageView.removeFeature(ImageShapeFeature.class);
                return;
            }
            return;
        }
        int px = ScreenTool.getPx(tImageView.getContext(), str, 0);
        int px2 = ScreenTool.getPx(tImageView.getContext(), str3, 0);
        int color = DAttrUtils.parseColor(str2, 0);
        if (px > 0 || px2 > 0) {
            ImageShapeFeature imageShapeFeature = (ImageShapeFeature) tImageView.findFeature(ImageShapeFeature.class);
            if (imageShapeFeature == null) {
                imageShapeFeature = new ImageShapeFeature();
                tImageView.addFeature(imageShapeFeature);
            }
            imageShapeFeature.setShape(1);
            float f = px;
            imageShapeFeature.setCornerRadius(f, f, f, f);
            if (px2 > 0) {
                imageShapeFeature.setStrokeEnable(true);
                imageShapeFeature.setStrokeWidth(px2);
                imageShapeFeature.setStrokeColor(color);
                return;
            }
            return;
        }
        if (((ImageShapeFeature) tImageView.findFeature(ImageShapeFeature.class)) != null) {
            tImageView.removeFeature(ImageShapeFeature.class);
        }
    }
}
