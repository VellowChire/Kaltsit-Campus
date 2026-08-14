package com.byazt.p639ru;

import android.app.Activity;
import android.app.Dialog;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.evl.C7715vf;
import com.byazt.fim.C7774dt;
import com.byazt.hqs.C8151vf;
import com.byazt.p649se.AbstractC9896dt;
import com.byazt.p649se.AbstractC9904mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.ru.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 779, 16})
public abstract class AbstractC9847vf implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44210vf;

    public abstract String getActionText();

    public abstract int getAdImageMode();

    public abstract String getDescription();

    public abstract AbstractC9846t getDislikeDialog(Activity activity);

    public abstract AbstractC9846t getDislikeDialog(Activity activity, Map<String, Object> map);

    public abstract AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr);

    public abstract AbstractC9904mj getDislikeDialog2(Activity activity);

    public abstract AbstractC9896dt getDislikeInfo();

    public abstract String getIconUrl();

    public abstract List<String> getImageList();

    public abstract String getImageUrl();

    public abstract int getInteractionType();

    public abstract AbstractC9845dt getNativeAdAppInfo();

    public abstract String getSource();

    public abstract double getStarRating();

    public abstract String getTitle();

    public abstract boolean hasDislike();

    public abstract void registerView(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C7774dt c7774dt);

    public abstract void setDislikeCallback(Activity activity, C8151vf c8151vf);

    public abstract void setDislikeDialog(Dialog dialog, Integer[] numArr);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44210vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47323vf = m47323vf();
        this.f44210vf = pluginValueSetM47323vf;
        return pluginValueSetM47323vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47323vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(268101, C11189dt.m54925vf(new Supplier<AbstractC9845dt>() { // from class: com.byazt.ru.vf.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public AbstractC9845dt get() {
                return AbstractC9847vf.this.getNativeAdAppInfo();
            }
        }));
        return c7715vfM33669vf.m33673a();
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            switch (iIntValue) {
                case 268001:
                    return getTitle();
                case 268002:
                    return getDescription();
                case 268003:
                    return getIconUrl();
                case 268004:
                    return getImageUrl();
                case 268005:
                    return getActionText();
                case 268006:
                    return Double.class.cast(Double.valueOf(getStarRating()));
                case 268007:
                    return getImageList();
                case 268008:
                    return getSource();
                case 268009:
                    return Integer.class.cast(Integer.valueOf(getAdImageMode()));
                case 268010:
                    return Integer.class.cast(Integer.valueOf(getInteractionType()));
                case 268011:
                    registerView((Activity) pluginValueSetM33673a.objectValue(0, Activity.class), (ViewGroup) pluginValueSetM33673a.objectValue(1, ViewGroup.class), (List) pluginValueSetM33673a.objectValue(2, List.class), (List) pluginValueSetM33673a.objectValue(3, List.class), (List) pluginValueSetM33673a.objectValue(4, List.class), new C7774dt((Function) pluginValueSetM33673a.objectValue(5, Function.class)));
                    return null;
                case 268012:
                    return Boolean.class.cast(Boolean.valueOf(hasDislike()));
                default:
                    switch (iIntValue) {
                        case 268016:
                            setDislikeCallback((Activity) pluginValueSetM33673a.objectValue(0, Activity.class), new C8151vf((Function) pluginValueSetM33673a.objectValue(1, Function.class)));
                            return null;
                        case 268017:
                            setDislikeDialog((Dialog) pluginValueSetM33673a.objectValue(0, Dialog.class), (Integer[]) pluginValueSetM33673a.arrayValue(1, Integer.class));
                            return null;
                        case 268018:
                            return getDislikeDialog2((Activity) pluginValueSetM33673a.objectValue(0, Activity.class));
                        case 268019:
                            return getDislikeDialog((Dialog) pluginValueSetM33673a.objectValue(0, Dialog.class), (Integer[]) pluginValueSetM33673a.arrayValue(1, Integer.class));
                        case 268020:
                            return getDislikeInfo();
                        default:
                            switch (iIntValue) {
                                case 268102:
                                    return getDislikeDialog((Activity) pluginValueSetM33673a.objectValue(0, Activity.class));
                                case 268103:
                                    return getDislikeDialog((Activity) pluginValueSetM33673a.objectValue(0, Activity.class), (Map<String, Object>) pluginValueSetM33673a.objectValue(1, Map.class));
                                default:
                                    return null;
                            }
                    }
            }
        }
        return values().sparseArray();
    }
}
