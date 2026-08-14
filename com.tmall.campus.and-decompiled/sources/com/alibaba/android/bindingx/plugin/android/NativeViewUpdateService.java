package com.alibaba.android.bindingx.plugin.android;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.alibaba.android.bindingx.core.LogProxy;
import com.alibaba.android.bindingx.core.PlatformManager;
import com.alibaba.android.bindingx.core.WeakRunnable;
import com.alibaba.android.bindingx.core.internal.Utils;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class NativeViewUpdateService {
    public static final NOpUpdater EMPTY_INVOKER;
    public static final LayoutUpdater sLayoutUpdater;
    public static final Map<String, INativeViewUpdater> sTransformPropertyUpdaterMap;
    public static final List<String> LAYOUT_PROPERTIES = Arrays.asList("width", "height", AtomString.ATOM_EXT_UDL_margin_left, AtomString.ATOM_EXT_UDL_margin_right, AtomString.ATOM_EXT_UDL_margin_top, AtomString.ATOM_EXT_UDL_margin_bottom, AtomString.ATOM_EXT_UDL_padding_left, AtomString.ATOM_EXT_UDL_padding_right, AtomString.ATOM_EXT_UDL_padding_top, AtomString.ATOM_EXT_UDL_padding_bottom);
    public static final Handler sUIHandler = new Handler(Looper.getMainLooper());

    static {
        sLayoutUpdater = new LayoutUpdater();
        EMPTY_INVOKER = new NOpUpdater();
        HashMap map = new HashMap();
        sTransformPropertyUpdaterMap = map;
        map.put("opacity", new OpacityUpdater());
        map.put("transform.translate", new TranslateUpdater());
        map.put("transform.translateX", new TranslateXUpdater());
        map.put("transform.translateY", new TranslateYUpdater());
        map.put("transform.scale", new ScaleUpdater());
        map.put("transform.scaleX", new ScaleXUpdater());
        map.put("transform.scaleY", new ScaleYUpdater());
        map.put("transform.rotate", new RotateUpdater());
        map.put("transform.rotateZ", new RotateUpdater());
        map.put("transform.rotateX", new RotateXUpdater());
        map.put("transform.rotateY", new RotateYUpdater());
        map.put("background-color", new BackgroundUpdater());
        map.put("color", new ColorUpdater());
        map.put("scroll.contentOffsetX", new ContentOffsetXUpdater());
        map.put("scroll.contentOffsetY", new ContentOffsetYUpdater());
    }

    @NonNull
    public static INativeViewUpdater findUpdater(@NonNull String str) {
        INativeViewUpdater iNativeViewUpdater = sTransformPropertyUpdaterMap.get(str);
        if (iNativeViewUpdater != null) {
            return iNativeViewUpdater;
        }
        if (LAYOUT_PROPERTIES.contains(str)) {
            LayoutUpdater layoutUpdater = sLayoutUpdater;
            layoutUpdater.setPropertyName(str);
            return layoutUpdater;
        }
        LogProxy.m1875e("unknown property [" + str + "]");
        return EMPTY_INVOKER;
    }

    public static final class NOpUpdater implements INativeViewUpdater {
        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull View view, @NonNull String str, @NonNull Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
        }

        public NOpUpdater() {
        }
    }

    public static void runOnUIThread(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            sUIHandler.post(new WeakRunnable(runnable));
        }
    }

    public static void clearCallbacks() {
        sUIHandler.removeCallbacksAndMessages(null);
    }

    public static final class OpacityUpdater implements INativeViewUpdater {
        public OpacityUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                final float fDoubleValue = (float) ((Double) obj).doubleValue();
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.OpacityUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        view.setAlpha(fDoubleValue);
                    }
                });
            }
        }
    }

    public static final class TranslateUpdater implements INativeViewUpdater {
        public TranslateUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull final PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            if (obj instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList.size() >= 2 && (arrayList.get(0) instanceof Double) && (arrayList.get(1) instanceof Double)) {
                    final double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
                    final double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.TranslateUpdater.1
                        @Override // java.lang.Runnable
                        public void run() {
                            view.setTranslationX((float) NativeViewUpdateService.getRealSize(dDoubleValue, iDeviceResolutionTranslator));
                            view.setTranslationY((float) NativeViewUpdateService.getRealSize(dDoubleValue2, iDeviceResolutionTranslator));
                        }
                    });
                }
            }
        }
    }

    public static final class TranslateXUpdater implements INativeViewUpdater {
        public TranslateXUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull final PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                final double dDoubleValue = ((Double) obj).doubleValue();
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.TranslateXUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        view.setTranslationX((float) NativeViewUpdateService.getRealSize(dDoubleValue, iDeviceResolutionTranslator));
                    }
                });
            }
        }
    }

    public static final class TranslateYUpdater implements INativeViewUpdater {
        public TranslateYUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull final PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                final double dDoubleValue = ((Double) obj).doubleValue();
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.TranslateYUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        view.setTranslationY((float) NativeViewUpdateService.getRealSize(dDoubleValue, iDeviceResolutionTranslator));
                    }
                });
            }
        }
    }

    public static final class ScaleUpdater implements INativeViewUpdater {
        public ScaleUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull final Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull final Map<String, Object> map) {
            NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.ScaleUpdater.1
                @Override // java.lang.Runnable
                public void run() {
                    Pair<Float, Float> transformOrigin = Utils.parseTransformOrigin(Utils.getStringValue(map, AtomString.ATOM_EXT_transformOrigin), view);
                    if (transformOrigin != null) {
                        view.setPivotX(((Float) transformOrigin.first).floatValue());
                        view.setPivotY(((Float) transformOrigin.second).floatValue());
                    }
                    Object obj2 = obj;
                    if (obj2 instanceof Double) {
                        float fDoubleValue = (float) ((Double) obj2).doubleValue();
                        view.setScaleX(fDoubleValue);
                        view.setScaleY(fDoubleValue);
                        return;
                    }
                    if (obj2 instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj2;
                        if (arrayList.size() >= 2 && (arrayList.get(0) instanceof Double) && (arrayList.get(1) instanceof Double)) {
                            double dDoubleValue = ((Double) arrayList.get(0)).doubleValue();
                            double dDoubleValue2 = ((Double) arrayList.get(1)).doubleValue();
                            view.setScaleX((float) dDoubleValue);
                            view.setScaleY((float) dDoubleValue2);
                        }
                    }
                }
            });
        }
    }

    public static final class ScaleXUpdater implements INativeViewUpdater {
        public ScaleXUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull final Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull final Map<String, Object> map) {
            if (obj instanceof Double) {
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.ScaleXUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Pair<Float, Float> transformOrigin = Utils.parseTransformOrigin(Utils.getStringValue(map, AtomString.ATOM_EXT_transformOrigin), view);
                        if (transformOrigin != null) {
                            view.setPivotX(((Float) transformOrigin.first).floatValue());
                            view.setPivotY(((Float) transformOrigin.second).floatValue());
                        }
                        view.setScaleX((float) ((Double) obj).doubleValue());
                    }
                });
            }
        }
    }

    public static final class ScaleYUpdater implements INativeViewUpdater {
        public ScaleYUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull final Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull final Map<String, Object> map) {
            if (obj instanceof Double) {
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.ScaleYUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Pair<Float, Float> transformOrigin = Utils.parseTransformOrigin(Utils.getStringValue(map, AtomString.ATOM_EXT_transformOrigin), view);
                        if (transformOrigin != null) {
                            view.setPivotX(((Float) transformOrigin.first).floatValue());
                            view.setPivotY(((Float) transformOrigin.second).floatValue());
                        }
                        view.setScaleY((float) ((Double) obj).doubleValue());
                    }
                });
            }
        }
    }

    public static final class RotateUpdater implements INativeViewUpdater {
        public RotateUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull final Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull final Map<String, Object> map) {
            if (obj instanceof Double) {
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.RotateUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int iNormalizedPerspectiveValue = Utils.normalizedPerspectiveValue(view.getContext(), NativeViewUpdateService.getIntValue(map, "perspective"));
                        Pair<Float, Float> transformOrigin = Utils.parseTransformOrigin(Utils.getStringValue(map, AtomString.ATOM_EXT_transformOrigin), view);
                        if (iNormalizedPerspectiveValue != 0) {
                            view.setCameraDistance(iNormalizedPerspectiveValue);
                        }
                        if (transformOrigin != null) {
                            view.setPivotX(((Float) transformOrigin.first).floatValue());
                            view.setPivotY(((Float) transformOrigin.second).floatValue());
                        }
                        view.setRotation((float) ((Double) obj).doubleValue());
                    }
                });
            }
        }
    }

    public static final class RotateXUpdater implements INativeViewUpdater {
        public RotateXUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull final Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull final Map<String, Object> map) {
            if (obj instanceof Double) {
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.RotateXUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int iNormalizedPerspectiveValue = Utils.normalizedPerspectiveValue(view.getContext(), NativeViewUpdateService.getIntValue(map, "perspective"));
                        Pair<Float, Float> transformOrigin = Utils.parseTransformOrigin(Utils.getStringValue(map, AtomString.ATOM_EXT_transformOrigin), view);
                        if (iNormalizedPerspectiveValue != 0) {
                            view.setCameraDistance(iNormalizedPerspectiveValue);
                        }
                        if (transformOrigin != null) {
                            view.setPivotX(((Float) transformOrigin.first).floatValue());
                            view.setPivotY(((Float) transformOrigin.second).floatValue());
                        }
                        view.setRotationX((float) ((Double) obj).doubleValue());
                    }
                });
            }
        }
    }

    public static final class RotateYUpdater implements INativeViewUpdater {
        public RotateYUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull final Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull final Map<String, Object> map) {
            if (obj instanceof Double) {
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.RotateYUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        int iNormalizedPerspectiveValue = Utils.normalizedPerspectiveValue(view.getContext(), NativeViewUpdateService.getIntValue(map, "perspective"));
                        Pair<Float, Float> transformOrigin = Utils.parseTransformOrigin(Utils.getStringValue(map, AtomString.ATOM_EXT_transformOrigin), view);
                        if (iNormalizedPerspectiveValue != 0) {
                            view.setCameraDistance(iNormalizedPerspectiveValue);
                        }
                        if (transformOrigin != null) {
                            view.setPivotX(((Float) transformOrigin.first).floatValue());
                            view.setPivotY(((Float) transformOrigin.second).floatValue());
                        }
                        view.setRotationY((float) ((Double) obj).doubleValue());
                    }
                });
            }
        }
    }

    public static final class BackgroundUpdater implements INativeViewUpdater {
        public BackgroundUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            if (obj instanceof Integer) {
                final int iIntValue = ((Integer) obj).intValue();
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.BackgroundUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Drawable background = view.getBackground();
                        if (background == null) {
                            view.setBackgroundColor(iIntValue);
                        } else if (background instanceof ColorDrawable) {
                            ((ColorDrawable) background).setColor(iIntValue);
                        }
                    }
                });
            }
        }
    }

    public static final class ColorUpdater implements INativeViewUpdater {
        public ColorUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            if (obj instanceof Integer) {
                final int iIntValue = ((Integer) obj).intValue();
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.ColorUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        View view2 = view;
                        if (view2 instanceof TextView) {
                            ((TextView) view2).setTextColor(iIntValue);
                        }
                    }
                });
            }
        }
    }

    public static final class ContentOffsetXUpdater implements INativeViewUpdater {
        public ContentOffsetXUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull final PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                final double dDoubleValue = ((Double) obj).doubleValue();
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.ContentOffsetXUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        view.setScrollX((int) NativeViewUpdateService.getRealSize(dDoubleValue, iDeviceResolutionTranslator));
                    }
                });
            }
        }
    }

    public static final class ContentOffsetYUpdater implements INativeViewUpdater {
        public ContentOffsetYUpdater() {
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull final PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            if (obj instanceof Double) {
                final double dDoubleValue = ((Double) obj).doubleValue();
                NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.ContentOffsetYUpdater.1
                    @Override // java.lang.Runnable
                    public void run() {
                        view.setScrollY((int) NativeViewUpdateService.getRealSize(dDoubleValue, iDeviceResolutionTranslator));
                    }
                });
            }
        }
    }

    public static double getRealSize(double d, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator) {
        return iDeviceResolutionTranslator.webToNative(d, new Object[0]);
    }

    public static int getIntValue(Map<String, Object> map, String str) {
        Object obj;
        if (map == null || TextUtils.isEmpty(str) || (obj = map.get(str)) == null) {
            return 0;
        }
        if (obj instanceof String) {
            return Integer.parseInt((String) obj);
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public static final class LayoutUpdater implements INativeViewUpdater {
        public String propertyName;

        public LayoutUpdater() {
        }

        public void setPropertyName(String str) {
            this.propertyName = str;
        }

        @Override // com.alibaba.android.bindingx.plugin.android.INativeViewUpdater
        public void update(@NonNull final View view, @NonNull String str, @NonNull Object obj, @NonNull PlatformManager.IDeviceResolutionTranslator iDeviceResolutionTranslator, @NonNull Map<String, Object> map) {
            final int realSize;
            if (!(obj instanceof Double) || TextUtils.isEmpty(this.propertyName)) {
                return;
            }
            realSize = (int) NativeViewUpdateService.getRealSize(((Double) obj).doubleValue(), iDeviceResolutionTranslator);
            String str2 = this.propertyName;
            str2.hashCode();
            switch (str2) {
                case "padding-top":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.9
                        @Override // java.lang.Runnable
                        public void run() {
                            View view2 = view;
                            view2.setPadding(view2.getPaddingLeft(), realSize, view.getPaddingRight(), view.getPaddingBottom());
                        }
                    });
                    break;
                case "height":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.2
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            layoutParams.height = realSize;
                            view.setLayoutParams(layoutParams);
                        }
                    });
                    break;
                case "margin-right":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.4
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = realSize;
                                view.setLayoutParams(layoutParams);
                                return;
                            }
                            LogProxy.m1875e("set margin right failed");
                        }
                    });
                    break;
                case "padding-right":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.8
                        @Override // java.lang.Runnable
                        public void run() {
                            View view2 = view;
                            view2.setPadding(view2.getPaddingLeft(), view.getPaddingTop(), realSize, view.getPaddingBottom());
                        }
                    });
                    break;
                case "width":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            layoutParams.width = realSize;
                            view.setLayoutParams(layoutParams);
                        }
                    });
                    break;
                case "padding-bottom":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.10
                        @Override // java.lang.Runnable
                        public void run() {
                            View view2 = view;
                            view2.setPadding(view2.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), realSize);
                        }
                    });
                    break;
                case "padding-left":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.7
                        @Override // java.lang.Runnable
                        public void run() {
                            View view2 = view;
                            view2.setPadding(realSize, view2.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom());
                        }
                    });
                    break;
                case "margin-left":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.3
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = realSize;
                                view.setLayoutParams(layoutParams);
                                return;
                            }
                            LogProxy.m1875e("set margin left failed");
                        }
                    });
                    break;
                case "margin-top":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.5
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = realSize;
                                view.setLayoutParams(layoutParams);
                                return;
                            }
                            LogProxy.m1875e("set margin top failed");
                        }
                    });
                    break;
                case "margin-bottom":
                    NativeViewUpdateService.runOnUIThread(new Runnable() { // from class: com.alibaba.android.bindingx.plugin.android.NativeViewUpdateService.LayoutUpdater.6
                        @Override // java.lang.Runnable
                        public void run() {
                            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                                ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = realSize;
                                view.setLayoutParams(layoutParams);
                                return;
                            }
                            LogProxy.m1875e("set margin bottom failed");
                        }
                    });
                    break;
            }
            this.propertyName = null;
        }
    }
}
