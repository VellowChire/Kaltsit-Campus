package com.byazt.p649se;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.Bitmap;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.evl.C7715vf;
import com.byazt.fim.C7774dt;
import com.byazt.hqs.C8151vf;
import com.byazt.p627rh.AbstractC9758i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p821zr.C11178a;
import com.byazt.p821zr.C11179t;
import com.byazt.p821zr.C11180vf;
import com.byazt.zjs.C11075t;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.ju */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 3})
public abstract class AbstractC9901ju extends AbstractC9908y {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44625vf;

    public abstract void destroy();

    public abstract Bitmap getAdLogo();

    public abstract View getAdView();

    public abstract int getAppCommentNum();

    public abstract int getAppScore();

    public abstract int getAppSize();

    public abstract String getButtonText();

    public abstract AbstractC9905t getComplianceInfo();

    public abstract String getDescription();

    public abstract AbstractC9904mj getDislikeDialog(Activity activity);

    public abstract AbstractC9904mj getDislikeDialog(Dialog dialog, Integer[] numArr);

    public abstract AbstractC9896dt getDislikeInfo();

    public abstract AbstractC9900i getDownloadStatusController();

    public abstract AbstractC9902l getIcon();

    public abstract List<AbstractC9902l> getImageList();

    public abstract int getImageMode();

    public abstract int getInteractionType();

    public abstract String getLifecycleId();

    public abstract Map<String, Object> getMediaExtraInfo();

    public abstract AbstractC9758i getMediationManager();

    public abstract String getSource();

    public abstract String getTitle();

    public abstract AbstractC9902l getVideoCoverImage();

    public abstract void registerViewForInteraction(Activity activity, ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, C11180vf c11180vf, C7774dt c7774dt);

    public abstract void registerViewForInteraction(ViewGroup viewGroup, View view, C11180vf c11180vf);

    public abstract void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, View view, C11180vf c11180vf);

    public abstract void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, C11180vf c11180vf);

    public abstract void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, View view, C11180vf c11180vf);

    public abstract void registerViewForInteraction(ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, List<View> list4, View view, C11180vf c11180vf);

    public abstract void render();

    public abstract void setActivityForDownloadApp(Activity activity);

    public abstract void setDislikeCallback(Activity activity, C8151vf c8151vf);

    public abstract void setDislikeDialog(Dialog dialog, Integer[] numArr);

    public abstract void setDownloadListener(C11075t c11075t);

    public abstract void setEasyPlayWidgetListener(C11178a c11178a);

    public abstract void setExpressRenderListener(C11179t c11179t);

    public abstract void showInteractionExpressAd(Activity activity);

    public abstract void uploadDislikeEvent(String str);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44625vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47844vf = m47844vf();
        this.f44625vf = pluginValueSetM47844vf;
        return pluginValueSetM47844vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47844vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(140001, C11189dt.m54925vf(new Supplier<AbstractC9902l>() { // from class: com.byazt.se.ju.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public AbstractC9902l get() {
                return AbstractC9901ju.this.getVideoCoverImage();
            }
        }));
        c7715vfM33669vf.m33677vf(140002, C11189dt.m54925vf(new Supplier<Bitmap>() { // from class: com.byazt.se.ju.11
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Bitmap get() {
                return AbstractC9901ju.this.getAdLogo();
            }
        }));
        c7715vfM33669vf.m33677vf(140003, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.ju.12
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9901ju.this.getTitle();
            }
        }));
        c7715vfM33669vf.m33677vf(140004, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.ju.13
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9901ju.this.getDescription();
            }
        }));
        c7715vfM33669vf.m33677vf(140018, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.ju.14
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9901ju.this.getButtonText();
            }
        }));
        c7715vfM33669vf.m33677vf(140005, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.ju.15
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9901ju.this.getAppScore());
            }
        }));
        c7715vfM33669vf.m33677vf(140006, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.ju.16
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9901ju.this.getAppCommentNum());
            }
        }));
        c7715vfM33669vf.m33677vf(140007, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.ju.17
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9901ju.this.getAppSize());
            }
        }));
        c7715vfM33669vf.m33677vf(140008, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.ju.18
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9901ju.this.getSource();
            }
        }));
        c7715vfM33669vf.m33677vf(140009, C11189dt.m54925vf(new Supplier<AbstractC9902l>() { // from class: com.byazt.se.ju.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public AbstractC9902l get() {
                return AbstractC9901ju.this.getIcon();
            }
        }));
        c7715vfM33669vf.m33677vf(140010, C11189dt.m54925vf(new Supplier<List<AbstractC9902l>>() { // from class: com.byazt.se.ju.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public List<AbstractC9902l> get() {
                return AbstractC9901ju.this.getImageList();
            }
        }));
        c7715vfM33669vf.m33677vf(140011, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.ju.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9901ju.this.getInteractionType());
            }
        }));
        c7715vfM33669vf.m33677vf(140012, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.ju.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9901ju.this.getImageMode());
            }
        }));
        c7715vfM33669vf.m33677vf(140013, C11189dt.m54925vf(new Supplier<AbstractC9896dt>() { // from class: com.byazt.se.ju.6
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public AbstractC9896dt get() {
                return AbstractC9901ju.this.getDislikeInfo();
            }
        }));
        c7715vfM33669vf.m33677vf(140014, C11189dt.m54925vf(new Supplier<AbstractC9905t>() { // from class: com.byazt.se.ju.7
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public AbstractC9905t get() {
                return AbstractC9901ju.this.getComplianceInfo();
            }
        }));
        c7715vfM33669vf.m33677vf(140015, C11189dt.m54925vf(new Supplier<AbstractC9900i>() { // from class: com.byazt.se.ju.8
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public AbstractC9900i get() {
                return AbstractC9901ju.this.getDownloadStatusController();
            }
        }));
        c7715vfM33669vf.m33677vf(140016, C11189dt.m54925vf(new Supplier<View>() { // from class: com.byazt.se.ju.9
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public View get() {
                return AbstractC9901ju.this.getAdView();
            }
        }));
        c7715vfM33669vf.m33677vf(140017, C11189dt.m54925vf(new Supplier<Map<String, Object>>() { // from class: com.byazt.se.ju.10
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return AbstractC9901ju.this.getMediaExtraInfo();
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
                case 140101:
                    return getDislikeDialog((Activity) pluginValueSetM33673a.objectValue(0, Activity.class));
                case 140102:
                    Dialog dialog = (Dialog) pluginValueSetM33673a.objectValue(0, Dialog.class);
                    Integer[] numArr = (Integer[]) pluginValueSetM33673a.arrayValue(1, Integer.class);
                    if (numArr == null) {
                        numArr = new Integer[0];
                    }
                    return getDislikeDialog(dialog, numArr);
                case 140103:
                    registerViewForInteraction((ViewGroup) pluginValueSetM33673a.objectValue(0, ViewGroup.class), (View) pluginValueSetM33673a.objectValue(1, View.class), new C11180vf((Function) pluginValueSetM33673a.objectValue(2, Function.class)));
                    return null;
                case 140104:
                    registerViewForInteraction((ViewGroup) pluginValueSetM33673a.objectValue(0, ViewGroup.class), (List) pluginValueSetM33673a.objectValue(1, List.class), (List) pluginValueSetM33673a.objectValue(2, List.class), new C11180vf((Function) pluginValueSetM33673a.objectValue(3, Function.class)));
                    return null;
                case 140105:
                    registerViewForInteraction((ViewGroup) pluginValueSetM33673a.objectValue(0, ViewGroup.class), (List) pluginValueSetM33673a.objectValue(1, List.class), (List) pluginValueSetM33673a.objectValue(2, List.class), (View) pluginValueSetM33673a.objectValue(3, View.class), new C11180vf((Function) pluginValueSetM33673a.objectValue(4, Function.class)));
                    return null;
                case 140106:
                    registerViewForInteraction((ViewGroup) pluginValueSetM33673a.objectValue(0, ViewGroup.class), (List) pluginValueSetM33673a.objectValue(1, List.class), (List) pluginValueSetM33673a.objectValue(2, List.class), (List) pluginValueSetM33673a.objectValue(3, List.class), (View) pluginValueSetM33673a.objectValue(4, View.class), new C11180vf((Function) pluginValueSetM33673a.objectValue(5, Function.class)));
                    return null;
                case 140107:
                    registerViewForInteraction((ViewGroup) pluginValueSetM33673a.objectValue(0, ViewGroup.class), (List<View>) pluginValueSetM33673a.objectValue(1, List.class), (List<View>) pluginValueSetM33673a.objectValue(2, List.class), (List<View>) pluginValueSetM33673a.objectValue(3, List.class), (List<View>) pluginValueSetM33673a.objectValue(4, List.class), (View) pluginValueSetM33673a.objectValue(5, View.class), new C11180vf((Function) pluginValueSetM33673a.objectValue(6, Function.class)));
                    return null;
                case 140108:
                    setDownloadListener(new C11075t((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 140109:
                    setActivityForDownloadApp((Activity) pluginValueSetM33673a.objectValue(0, Activity.class));
                    return null;
                case 140110:
                    render();
                    return null;
                case 140111:
                    setExpressRenderListener(new C11179t((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 140112:
                    setDislikeCallback((Activity) pluginValueSetM33673a.objectValue(0, Activity.class), new C8151vf((Function) pluginValueSetM33673a.objectValue(1, Function.class)));
                    return null;
                case 140113:
                    Dialog dialog2 = (Dialog) pluginValueSetM33673a.objectValue(0, Dialog.class);
                    Integer[] numArr2 = (Integer[]) pluginValueSetM33673a.arrayValue(1, Integer.class);
                    if (numArr2 == null) {
                        numArr2 = new Integer[0];
                    }
                    setDislikeDialog(dialog2, numArr2);
                    return null;
                case 140114:
                    destroy();
                    return null;
                case 140115:
                    pluginValueSetM33673a.objectValue(0, Activity.class);
                    return null;
                case 140116:
                    return getMediationManager();
                case 140117:
                    registerViewForInteraction((Activity) pluginValueSetM33673a.objectValue(0, Activity.class), (ViewGroup) pluginValueSetM33673a.objectValue(1, ViewGroup.class), (List<View>) pluginValueSetM33673a.objectValue(2, List.class), (List<View>) pluginValueSetM33673a.objectValue(3, List.class), (List<View>) pluginValueSetM33673a.objectValue(4, List.class), new C11180vf((Function) pluginValueSetM33673a.objectValue(5, Function.class)), new C7774dt((Function) pluginValueSetM33673a.objectValue(6, Function.class)));
                    return null;
                case 140118:
                    uploadDislikeEvent((String) pluginValueSetM33673a.objectValue(0, String.class));
                    return null;
                case 140119:
                    setEasyPlayWidgetListener(new C11178a((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                default:
                    return super.apply(sparseArray);
            }
        }
        return values().sparseArray();
    }
}
