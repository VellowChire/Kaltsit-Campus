package com.byazt.p649se;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.byazt.evl.C7715vf;
import com.byazt.p627rh.AbstractC9759mj;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.szf.C10078a;
import com.byazt.szf.C10079vf;
import com.byazt.zjs.C11075t;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.taobao.android.dinamicx.DXError;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 63})
public abstract class AbstractC9895a extends AbstractC9908y {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44605vf;

    public abstract int getInteractionType();

    public abstract String getLifecycleId();

    public abstract Map<String, Object> getMediaExtraInfo();

    public abstract AbstractC9759mj getMediationManager();

    public abstract View getSplashCardView();

    public abstract View getSplashView();

    public abstract void hideSkipButton();

    public abstract void setDownloadListener(C11075t c11075t);

    public abstract void setSplashAdListener(C10079vf c10079vf);

    public abstract void setSplashCardListener(C10078a c10078a);

    public abstract void showSplashCardView(ViewGroup viewGroup, Activity activity);

    public abstract void showSplashView(ViewGroup viewGroup);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44605vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47824vf = m47824vf();
        this.f44605vf = pluginValueSetM47824vf;
        return pluginValueSetM47824vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47824vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(DXError.DX_ERROR_CODE_SIGNAL_EXCEPTION_CRASH, C11189dt.m54925vf(new Supplier<View>() { // from class: com.byazt.se.a.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public View get() {
                return AbstractC9895a.this.getSplashView();
            }
        }));
        c7715vfM33669vf.m33677vf(110003, C11189dt.m54925vf(new Supplier<View>() { // from class: com.byazt.se.a.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public View get() {
                return AbstractC9895a.this.getSplashCardView();
            }
        }));
        c7715vfM33669vf.m33677vf(110004, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.a.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9895a.this.getInteractionType());
            }
        }));
        c7715vfM33669vf.m33677vf(110005, C11189dt.m54925vf(new Supplier<Map<String, Object>>() { // from class: com.byazt.se.a.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return AbstractC9895a.this.getMediaExtraInfo();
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
        switch (iIntValue) {
            case -99999986:
                return values().sparseArray();
            case 110101:
                hideSkipButton();
                return null;
            case 110102:
                setDownloadListener(new C11075t((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                return null;
            case 110103:
                setSplashAdListener(new C10079vf((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                return null;
            case 110106:
                setSplashCardListener(new C10078a((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                return null;
            case 110108:
                showSplashView((ViewGroup) pluginValueSetM33673a.objectValue(0, ViewGroup.class));
                return null;
            case 110109:
                showSplashCardView((ViewGroup) pluginValueSetM33673a.objectValue(0, ViewGroup.class), (Activity) pluginValueSetM33673a.objectValue(1, Activity.class));
                return null;
            case 110110:
                return getMediationManager();
            default:
                return super.apply(sparseArray);
        }
    }
}
