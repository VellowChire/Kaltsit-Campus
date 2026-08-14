package com.byazt.p649se;

import android.app.Activity;
import android.app.Dialog;
import android.util.SparseArray;
import android.view.View;
import com.byazt.evl.C7715vf;
import com.byazt.hqs.C8151vf;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p730vw.C10373a;
import com.byazt.p730vw.C10374t;
import com.byazt.p730vw.C10375vf;
import com.byazt.zjs.C11075t;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.se.h */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 417})
public abstract class AbstractC9899h extends AbstractC9908y {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44618vf;

    public abstract void destroy();

    public abstract AbstractC9904mj getDislikeDialog(Activity activity);

    public abstract AbstractC9896dt getDislikeInfo();

    public abstract View getExpressAdView();

    public abstract int getImageMode();

    public abstract int getInteractionType();

    public abstract String getLifecycleId();

    public abstract Map<String, Object> getMediaExtraInfo();

    public abstract AbstractC9758i getMediationManager();

    public abstract void registerClickableRects(JSONObject jSONObject);

    public abstract void render();

    public abstract void setCanInterruptVideoPlay(boolean z);

    public abstract void setDislikeCallback(Activity activity, C8151vf c8151vf);

    public abstract void setDislikeDialog(Dialog dialog, Integer[] numArr);

    public abstract void setDownloadListener(C11075t c11075t);

    public abstract void setExpressInteractionListener(C10373a c10373a);

    public abstract void setExpressInteractionListener(C10375vf c10375vf);

    public abstract void setSlideIntervalTime(int i);

    public abstract void setVideoAdListener(C10374t c10374t);

    public abstract void showInteractionExpressAd(Activity activity);

    public abstract void unRegisterRects();

    public abstract void uploadDislikeEvent(String str);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44618vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47837vf = m47837vf();
        this.f44618vf = pluginValueSetM47837vf;
        return pluginValueSetM47837vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47837vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(150001, C11189dt.m54925vf(new Supplier<View>() { // from class: com.byazt.se.h.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public View get() {
                return AbstractC9899h.this.getExpressAdView();
            }
        }));
        c7715vfM33669vf.m33677vf(150002, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.h.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9899h.this.getImageMode());
            }
        }));
        c7715vfM33669vf.m33677vf(150003, C11189dt.m54925vf(new Supplier<AbstractC9896dt>() { // from class: com.byazt.se.h.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public AbstractC9896dt get() {
                return AbstractC9899h.this.getDislikeInfo();
            }
        }));
        c7715vfM33669vf.m33677vf(150004, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.h.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9899h.this.getInteractionType());
            }
        }));
        c7715vfM33669vf.m33677vf(150005, C11189dt.m54925vf(new Supplier<Map<String, Object>>() { // from class: com.byazt.se.h.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return AbstractC9899h.this.getMediaExtraInfo();
            }
        }));
        return c7715vfM33669vf.m33673a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.p649se.AbstractC9908y, java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        pluginValueSetM33673a.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            switch (iIntValue) {
                case 150101:
                    setExpressInteractionListener(new C10373a((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 150102:
                    setExpressInteractionListener(new C10375vf((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 150103:
                    setDownloadListener(new C11075t((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 150104:
                    render();
                    return null;
                case 150105:
                    destroy();
                    return null;
                case 150106:
                    setDislikeCallback((Activity) pluginValueSetM33673a.objectValue(0, Activity.class), new C8151vf((Function) pluginValueSetM33673a.objectValue(1, Function.class)));
                    return null;
                case 150107:
                    Dialog dialog = (Dialog) pluginValueSetM33673a.objectValue(0, Dialog.class);
                    Integer[] numArr = (Integer[]) pluginValueSetM33673a.arrayValue(1, Integer.class);
                    if (numArr == null) {
                        numArr = new Integer[0];
                    }
                    setDislikeDialog(dialog, numArr);
                    return null;
                case 150108:
                    return getDislikeDialog((Activity) pluginValueSetM33673a.objectValue(0, Activity.class));
                case 150109:
                    pluginValueSetM33673a.objectValue(0, Activity.class);
                    return null;
                case 150110:
                    setSlideIntervalTime(pluginValueSetM33673a.intValue(0));
                    return null;
                case 150111:
                    setVideoAdListener(new C10374t((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 150112:
                    setCanInterruptVideoPlay(pluginValueSetM33673a.booleanValue(0));
                    return null;
                case 150113:
                    return getMediationManager();
                case 150114:
                    uploadDislikeEvent((String) pluginValueSetM33673a.objectValue(0, String.class));
                    return null;
                case 150115:
                    registerClickableRects((JSONObject) pluginValueSetM33673a.objectValue(0, JSONObject.class));
                    return null;
                case 150116:
                    unRegisterRects();
                    return null;
                default:
                    return super.apply(sparseArray);
            }
        }
        return values().sparseArray();
    }
}
