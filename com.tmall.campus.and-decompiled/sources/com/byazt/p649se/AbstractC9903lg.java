package com.byazt.p649se;

import android.app.Activity;
import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p627rh.AbstractC9762w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p746wm.C10473a;
import com.byazt.p746wm.C10474vf;
import com.byazt.zjs.C11075t;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.taobao.android.dinamicx.DXError;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.lg */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 68})
public abstract class AbstractC9903lg extends AbstractC9908y {
    public static final String REWARD_EXTRA_KEY_ERROR_CODE = "reward_extra_key_error_code";
    public static final String REWARD_EXTRA_KEY_ERROR_MSG = "reward_extra_key_error_msg";
    public static final String REWARD_EXTRA_KEY_HAS_VIDEO_COMPLETE_REWARD = "reward_extra_key_has_video_complete_reward";
    public static final String REWARD_EXTRA_KEY_IS_SERVER_VERIFY = "reward_extra_key_is_server_verify";
    public static final String REWARD_EXTRA_KEY_REWARD_AMOUNT = "reward_extra_key_reward_amount";
    public static final String REWARD_EXTRA_KEY_REWARD_NAME = "reward_extra_key_reward_name";
    public static final String REWARD_EXTRA_KEY_REWARD_PROPOSE = "reward_extra_key_reward_propose";
    public static final int REWARD_TYPE_CLICK_LANDING = 4;
    public static final int REWARD_TYPE_DEFAULT = 0;
    public static final int REWARD_TYPE_INTERACT = 1;
    public static final int REWARD_TYPE_PLAYABLE = 3;
    public static final int REWARD_TYPE_VIDEO_COMPLETE = 2;

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44650vf;

    public abstract long getExpirationTimestamp();

    public abstract int getInteractionType();

    public abstract Map<String, Object> getMediaExtraInfo();

    public abstract AbstractC9762w getMediationManager();

    public abstract int getRewardVideoAdType();

    public abstract void setDownloadListener(C11075t c11075t);

    public abstract void setRewardAdInteractionListener(C10474vf c10474vf);

    public abstract void setRewardPlayAgainController(C10473a c10473a);

    public abstract void setRewardPlayAgainInteractionListener(C10474vf c10474vf);

    public abstract void showRewardVideoAd(Activity activity);

    public abstract void showRewardVideoAd(Activity activity, Object obj, String str);

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44650vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47869vf = m47869vf();
        this.f44650vf = pluginValueSetM47869vf;
        return pluginValueSetM47869vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47869vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(DXError.V2_PRE_RENDER_FAIL, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.lg.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9903lg.this.getInteractionType());
            }
        }));
        c7715vfM33669vf.m33677vf(DXError.V2_PRE_RENDER_CRASH, C11189dt.m54925vf(new Supplier<Map<String, Object>>() { // from class: com.byazt.se.lg.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, Object> get() {
                return AbstractC9903lg.this.getMediaExtraInfo();
            }
        }));
        c7715vfM33669vf.m33677vf(DXError.V3_PRE_RENDER_CRASH, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.lg.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9903lg.this.getRewardVideoAdType());
            }
        }));
        c7715vfM33669vf.m33677vf(DXError.V3_ASYNC_RENDER_INIT_CRASH, C11189dt.m54925vf(new Supplier<Long>() { // from class: com.byazt.se.lg.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Long get() {
                return Long.valueOf(AbstractC9903lg.this.getExpirationTimestamp());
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
        if (iIntValue == -99999986) {
            return values().sparseArray();
        }
        if (iIntValue != 121109) {
            switch (iIntValue) {
                case 120101:
                    setRewardAdInteractionListener(new C10474vf((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 120102:
                    setRewardPlayAgainInteractionListener(new C10474vf((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 120103:
                    setRewardPlayAgainController(new C10473a((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 120104:
                    setDownloadListener(new C11075t((Function) pluginValueSetM33673a.objectValue(0, Function.class)));
                    return null;
                case 120105:
                    showRewardVideoAd((Activity) pluginValueSetM33673a.objectValue(0, Activity.class));
                    return null;
                case 120106:
                    showRewardVideoAd((Activity) pluginValueSetM33673a.objectValue(0, Activity.class), pluginValueSetM33673a.objectValue(1, Object.class), (String) pluginValueSetM33673a.objectValue(2, String.class));
                    return null;
                default:
                    return super.apply(sparseArray);
            }
        }
        return getMediationManager();
    }
}
