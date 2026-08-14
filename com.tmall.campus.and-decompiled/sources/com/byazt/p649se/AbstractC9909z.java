package com.byazt.p649se;

import android.app.Activity;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p310cs.C7417a;
import com.byazt.p627rh.AbstractC9757dt;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.ygc.C10905vf;
import com.byazt.zjs.C11075t;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.z */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_OPEN_RESULT})
public abstract class AbstractC9909z extends AbstractC9908y {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44669vf;

    public abstract long getExpirationTimestamp();

    public abstract int getFullVideoAdType();

    public abstract int getInteractionType();

    public abstract Map<String, Object> getMediaExtraInfo();

    public abstract AbstractC9757dt getMediationManager();

    public abstract void setDownloadListener(C11075t c11075t);

    public abstract void setFullScreenVideoAdInteractionListener(C10905vf c10905vf);

    public abstract void showFullScreenVideoAd(Activity activity);

    public abstract void showFullScreenVideoAd(Activity activity, Object obj, String str);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44669vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47887vf = m47887vf();
        this.f44669vf = pluginValueSetM47887vf;
        return pluginValueSetM47887vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47887vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(130001, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.z.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9909z.this.getInteractionType());
            }
        }));
        c7715vfM33669vf.m33677vf(130002, C11189dt.m54925vf(new Supplier<Map<String, Object>>() { // from class: com.byazt.se.z.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return AbstractC9909z.this.getMediaExtraInfo();
            }
        }));
        c7715vfM33669vf.m33677vf(130003, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.z.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9909z.this.getFullVideoAdType());
            }
        }));
        c7715vfM33669vf.m33677vf(130004, C11189dt.m54925vf(new Supplier<Long>() { // from class: com.byazt.se.z.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Long get() {
                return Long.valueOf(AbstractC9909z.this.getExpirationTimestamp());
            }
        }));
        return c7715vfM33669vf.m33673a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.byazt.p649se.AbstractC9908y, java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        C10905vf c10905vf;
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetM33673a = C7715vf.m33671vf(sparseArray).m33673a();
        int iIntValue = pluginValueSetM33673a.intValue(-99999987);
        if (iIntValue == -99999986) {
            return values().sparseArray();
        }
        if (iIntValue != 130106) {
            switch (iIntValue) {
                case 130101:
                    Function function = (Function) pluginValueSetM33673a.objectValue(0, Function.class);
                    if (pluginValueSetM33673a.intValue(1) == 1) {
                        c10905vf = new C7417a(function);
                    } else {
                        c10905vf = new C10905vf(function);
                    }
                    setFullScreenVideoAdInteractionListener(c10905vf);
                    return null;
                case 130102:
                    setDownloadListener(new C11075t((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 130103:
                    showFullScreenVideoAd((Activity) pluginValueSetM33673a.objectValue(0, Activity.class));
                    return null;
                case 130104:
                    showFullScreenVideoAd((Activity) pluginValueSetM33673a.objectValue(0, Activity.class), pluginValueSetM33673a.objectValue(1, Object.class), (String) pluginValueSetM33673a.objectValue(2, String.class));
                    return null;
                default:
                    return super.apply(sparseArray);
            }
        }
        return getMediationManager();
    }
}
