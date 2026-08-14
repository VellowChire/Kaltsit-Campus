package com.taobao.uikit.feature.features;

import android.content.Context;
import android.content.res.TypedArray;
import android.view.View;
import com.alibaba.android.ultron.trade.event.OpenSimplePopupSubscriber;
import com.taobao.uikit.base.R$styleable;
import com.taobao.uikit.utils.UIKITLog;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class FeatureFactory {
    public static final HashMap<String, AttachInfo> featureMap;
    public static FeatureFactory mSelf;

    static {
        HashMap<String, AttachInfo> map = new HashMap<>();
        featureMap = map;
        mSelf = new FeatureFactory();
        map.put("com.taobao.uikit.feature.features.ClickDrawableMaskFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_clickDrawableMaskFeature, 750));
        map.put("com.taobao.uikit.feature.features.RatioFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_ratioFeature, 500));
        map.put("com.taobao.uikit.feature.features.RoundRectFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_roundRectFeature, 500));
        map.put("com.taobao.uikit.feature.features.RoundFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_roundFeature, 500));
        map.put("com.taobao.uikit.feature.features.ClickViewMaskFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_clickViewMaskFeature, 250));
        map.put("com.taobao.uikit.feature.features.BinaryPageFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_binaryPageFeature, 500));
        map.put("com.taobao.uikit.feature.features.PinnedHeaderFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_pinnedHeaderFeature, 500));
        map.put("com.taobao.uikit.feature.features.PullToRefreshFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_pullToRefreshFeature, 500));
        map.put("com.taobao.uikit.feature.features.StickyScrollFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_stickyScrollFeature, 500));
        map.put("com.taobao.uikit.feature.features.ParallaxScrollFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_parallaxScrollFeature, 500));
        map.put("com.taobao.uikit.feature.features.BounceScrollFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_bounceScrollFeature, 500));
        map.put("com.taobao.uikit.feature.features.PencilShapeFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_pencilShapeFeature, 500));
        map.put("com.taobao.uikit.feature.features.AutoScaleFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_autoScaleFeature, 500));
        map.put("com.taobao.uikit.feature.features.RotateFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_rotateFeature, 500));
        map.put("com.taobao.uikit.feature.features.ImageSaveFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_imagesavefeature, 500));
        map.put("com.taobao.uikit.feature.features.CellAnimatorFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_cellAnimatorFeature, 500));
        map.put("com.taobao.uikit.feature.features.RecyclerCellAnimatorFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_recyclerCellAnimatorFeature, 500));
        map.put("com.taobao.uikit.feature.features.DragToRefreshFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_dragToRefreshFeature, 500));
        map.put("com.taobao.uikit.feature.features.ImageShapeFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_imageShapeFeature, 500));
        map.put("com.taobao.uikit.extend.feature.features.SmoothScrollFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_smoothScrollFeature, 500));
        map.put("com.taobao.uikit.extend.feature.features.SmoothRecyclerScrollFeature", new AttachInfo(R$styleable.FeatureNameSpace_uik_smoothRecyclerScrollFeature, 500));
    }

    public static class AttachInfo {

        /* JADX INFO: renamed from: id */
        public int f71332id;
        public int priority;

        public AttachInfo(int i, int i2) {
            this.f71332id = i;
            this.priority = i2;
        }
    }

    public static <T extends View> ArrayList<AbsFeature<? super T>> creator(Context context, TypedArray typedArray) {
        OpenSimplePopupSubscriber.C33503 c33503 = (ArrayList<AbsFeature<? super T>>) new ArrayList();
        for (Map.Entry<String, AttachInfo> entry : featureMap.entrySet()) {
            String key = entry.getKey();
            int i = entry.getValue().f71332id;
            if (i >= 0 && typedArray.getBoolean(i, false)) {
                try {
                    c33503.add(Class.forName(key).newInstance());
                } catch (ClassNotFoundException e) {
                    UIKITLog.m78619e("Android UiKit", "can't find feature by id", new Object[0]);
                    e.printStackTrace();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return c33503;
    }

    public static int getFeaturePriority(String str) {
        HashMap<String, AttachInfo> map = featureMap;
        if (map.containsKey(str)) {
            return map.get(str).priority;
        }
        return 0;
    }
}
