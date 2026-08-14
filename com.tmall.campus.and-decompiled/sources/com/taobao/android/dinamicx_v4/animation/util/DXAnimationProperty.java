package com.taobao.android.dinamicx_v4.animation.util;

import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewPropertyAnimator;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.taobao.android.dinamicx.widget.DXWidgetNode;
import com.taobao.android.dinamicx.widget.utils.DXUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public abstract class DXAnimationProperty<T> {
    public final int animationFlag;
    public final FloatPropertyCompat<View> dynamicAnimationProperty;
    public final Property<View, T> property;
    public static final DXAnimationProperty<Float> ALPHA = new DXAnimationProperty<Float>(1, View.ALPHA, DynamicAnimation.ALPHA) { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.1
        @Override // com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty
        public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull Float f) {
            return view.animate().alpha(f.floatValue());
        }
    };
    public static final DXAnimationProperty<Float> SCALE_X = new DXAnimationProperty<Float>(8, View.SCALE_X, DynamicAnimation.SCALE_X) { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.2
        @Override // com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty
        public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull Float f) {
            return view.animate().scaleX(f.floatValue());
        }
    };
    public static final DXAnimationProperty<Float> SCALE_Y = new DXAnimationProperty<Float>(16, View.SCALE_Y, DynamicAnimation.SCALE_Y) { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.3
        @Override // com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty
        public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull Float f) {
            return view.animate().scaleY(f.floatValue());
        }
    };
    public static final DXAnimationProperty<Float> TRANSLATION_X = new DXAnimationProperty<Float>(32, View.TRANSLATION_X, DynamicAnimation.TRANSLATION_X) { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.4
        @Override // com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty
        public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull Float f) {
            return view.animate().translationX(f.floatValue());
        }
    };
    public static final DXAnimationProperty<Float> TRANSLATION_Y = new DXAnimationProperty<Float>(64, View.TRANSLATION_Y, DynamicAnimation.TRANSLATION_Y) { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.5
        @Override // com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty
        public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull Float f) {
            return view.animate().translationY(f.floatValue());
        }
    };
    public static final DXAnimationProperty<Float> ROTATION_X = new DXAnimationProperty<Float>(256, View.ROTATION_X, DynamicAnimation.ROTATION_X) { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.6
        @Override // com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty
        public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull Float f) {
            return view.animate().rotationX(f.floatValue());
        }
    };
    public static final DXAnimationProperty<Float> ROTATION_Y = new DXAnimationProperty<Float>(512, View.ROTATION_Y, DynamicAnimation.ROTATION_Y) { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.7
        @Override // com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty
        public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull Float f) {
            return view.animate().rotationY(f.floatValue());
        }
    };
    public static final DXAnimationProperty<Float> ROTATION_Z = new DXAnimationProperty<Float>(1024, View.ROTATION, DynamicAnimation.ROTATION) { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.8
        @Override // com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty
        public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull Float f) {
            return view.animate().rotation(f.floatValue());
        }
    };
    static final Map<String, DXAnimationProperty> sProperties = new HashMap<String, DXAnimationProperty>() { // from class: com.taobao.android.dinamicx_v4.animation.util.DXAnimationProperty.9
        {
            DXAnimationProperty<Float> dXAnimationProperty = DXAnimationProperty.ALPHA;
            put(dXAnimationProperty.getName(), dXAnimationProperty);
            DXAnimationProperty<Float> dXAnimationProperty2 = DXAnimationProperty.SCALE_X;
            put(dXAnimationProperty2.getName(), dXAnimationProperty2);
            DXAnimationProperty<Float> dXAnimationProperty3 = DXAnimationProperty.SCALE_Y;
            put(dXAnimationProperty3.getName(), dXAnimationProperty3);
            DXAnimationProperty<Float> dXAnimationProperty4 = DXAnimationProperty.TRANSLATION_X;
            put(dXAnimationProperty4.getName(), dXAnimationProperty4);
            DXAnimationProperty<Float> dXAnimationProperty5 = DXAnimationProperty.TRANSLATION_Y;
            put(dXAnimationProperty5.getName(), dXAnimationProperty5);
            DXAnimationProperty<Float> dXAnimationProperty6 = DXAnimationProperty.ROTATION_X;
            put(dXAnimationProperty6.getName(), dXAnimationProperty6);
            DXAnimationProperty<Float> dXAnimationProperty7 = DXAnimationProperty.ROTATION_Y;
            put(dXAnimationProperty7.getName(), dXAnimationProperty7);
            DXAnimationProperty<Float> dXAnimationProperty8 = DXAnimationProperty.ROTATION_Z;
            put(dXAnimationProperty8.getName(), dXAnimationProperty8);
        }
    };

    public ViewPropertyAnimator animateProperty(@NonNull View view, @NonNull T t) {
        return null;
    }

    @Nullable
    public static DXAnimationProperty get(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return sProperties.get(str);
    }

    @Nullable
    public static <T> DXAnimationProperty<T> get(String str, Class<T> cls) {
        DXAnimationProperty<T> dXAnimationProperty = get(str);
        if (dXAnimationProperty == null || dXAnimationProperty.getType() != cls) {
            return null;
        }
        return dXAnimationProperty;
    }

    public DXAnimationProperty(int i, @NonNull Property<View, T> property, @NonNull FloatPropertyCompat<View> floatPropertyCompat) {
        this.animationFlag = i;
        this.property = property;
        this.dynamicAnimationProperty = floatPropertyCompat;
    }

    @NonNull
    public String getName() {
        return this.property.getName();
    }

    public Class<T> getType() {
        return this.property.getType();
    }

    public void changeAnimationFlag(@NonNull View view, boolean z) {
        DXWidgetNode referenceNode;
        DXWidgetNode nodeFromTagWidgetNodeOnView = DXUtils.getNodeFromTagWidgetNodeOnView(view);
        if ((nodeFromTagWidgetNodeOnView instanceof DXWidgetNode) && (referenceNode = nodeFromTagWidgetNodeOnView.getReferenceNode()) != null) {
            if (z) {
                referenceNode.unsetStatAnimationFlag(this.animationFlag);
            } else {
                referenceNode.setStatAnimationFlag(this.animationFlag);
            }
        }
    }
}
