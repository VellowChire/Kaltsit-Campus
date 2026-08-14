package com.taobao.android.abilitykit.ability.pop.render;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.ability.pop.model.AKPopParams;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes6.dex */
public interface IAKPopRender<PARAMS extends AKPopParams, ABILITY_CONTEXT extends AKAbilityRuntimeContext> {
    public static final String BLOCK_CLOSE_TYPE = "type";

    @Retention(RetentionPolicy.SOURCE)
    public @interface CloseType {
        public static final String CLICK_OUT = "tapToDismiss";
        public static final String ERROR_CLOSE = "errorToDismiss";
        public static final String NATIVE_CLOSE = "nativeCloseToDismiss";
        public static final String PAN_CLOSE = "panToDismiss";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface LifecycleType {
        public static final String ANIMATION_POSITION_CHANGE = "std_pop_did_anim_change_position";
        public static final String BEFORE_CLOSE = "std_pop_did_close";
        public static final String BLOCK_CLOSE = "std_pop_should_close";
        public static final String CHANGE_POSITION = "std_pop_did_change_position";
        public static final String CHANGE_SIZE_END = "std_pop_change_size_end";
        public static final String CHANGE_SIZE_START = "std_pop_change_size_start";
        public static final String IN_ANIMATION_END = "std_pop_in_animation_end";
        public static final String IN_ANIMATION_START = "std_pop_in_animation_start";
        public static final String OFFSET_DISABLE = "std_pop_offset_disable";
        public static final String OFFSET_ENABLE = "std_pop_offset_enable";
        public static final String OUT_ANIMATION_END = "std_pop_out_animation_end";
        public static final String OUT_ANIMATION_START = "std_pop_out_animation_start";
        public static final String PAN_ANIMATION_RECOVER_END = "std_pop_recover_animation_end";
        public static final String PAN_ANIMATION_RECOVER_START = "std_pop_recover_animation_start";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RenderType {

        /* JADX INFO: renamed from: DX */
        public static final String f71211DX = "dx";
        public static final String FRAGMENT = "fragment";

        /* JADX INFO: renamed from: H5 */
        public static final String f71212H5 = "h5";
        public static final String NATIVE = "native";
        public static final String ULTRON = "ultron";
        public static final String VIEW = "view";
        public static final String WEEX1 = "weex1";
        public static final String WEEX2 = "weex2";
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface WindowState {
        public static final String STD_POP_FULL_SCREEN = "std_pop_full_screen";
        public static final String STD_POP_HALF = "std_pop_half";
        public static final String STD_POP_UNDEFINED = "std_pop_undefined";
    }

    boolean canContentViewScrollVertically(@NonNull View view, int i);

    void onCreateView(@NonNull ABILITY_CONTEXT ability_context, @NonNull PARAMS params, @Nullable View view, @NonNull IAKPopRenderCallback iAKPopRenderCallback);

    void onDestroyView();

    void onLifecycleCallback(@NonNull String str, @Nullable JSONObject jSONObject);

    void onSizeChanged(int i, int i2);

    void onViewAttached(@Nullable View view);

    void onViewDetached(@Nullable View view);

    void onWindowStateChanged(@NonNull String str, @Nullable JSONObject jSONObject);

    @Nullable
    String renderType(@Nullable String str);
}
