package com.taobao.android.abilitykit.ability.pop.model;

import androidx.annotation.NonNull;
import com.taobao.android.abilitykit.ability.pop.animation.IAKPopAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopBottomInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopFadeInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopLeftInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopRightInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.AKPopTopInOutAnimation;
import com.taobao.android.abilitykit.ability.pop.animation.impl.ActivityTransitionBottomInOut;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AKTransitionAnimations {
    public static String KEY_ACT_TRANS_BOTTOM_IN_OUT = "actTransBottomInOut";
    public static String KEY_BOTTOM_IN_OUT = "bottomInOut";
    public static String KEY_FADE_IN_OUT = "fadeInOut";
    public static String KEY_LEFT_IN_OUT = "leftInOut";
    public static String KEY_RIGHT_IN_OUT = "rightInOut";
    public static String KEY_TOP_IN_OUT = "topInOut";

    @NonNull
    private static final Map<String, Class<? extends IAKPopAnimation>> sPopAnimClasses;

    static {
        HashMap map = new HashMap(5);
        sPopAnimClasses = map;
        map.put(KEY_FADE_IN_OUT, AKPopFadeInOutAnimation.class);
        map.put(KEY_TOP_IN_OUT, AKPopTopInOutAnimation.class);
        map.put(KEY_BOTTOM_IN_OUT, AKPopBottomInOutAnimation.class);
        map.put(KEY_LEFT_IN_OUT, AKPopLeftInOutAnimation.class);
        map.put(KEY_RIGHT_IN_OUT, AKPopRightInOutAnimation.class);
        map.put(KEY_ACT_TRANS_BOTTOM_IN_OUT, ActivityTransitionBottomInOut.class);
    }

    public static IAKPopAnimation getAnimation(String str) {
        Class<? extends IAKPopAnimation> cls;
        if (str == null || (cls = sPopAnimClasses.get(str)) == null) {
            return null;
        }
        try {
            return cls.newInstance();
        } catch (IllegalAccessException | InstantiationException unused) {
            return null;
        }
    }
}
