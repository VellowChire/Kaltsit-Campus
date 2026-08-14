package com.byazt.p511lx;

import android.text.TextUtils;
import android.util.SparseArray;
import com.byazt.hel.C8119vf;
import com.byazt.p562oh.C9289dt;
import com.byazt.p647sb.InterfaceC9886vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p709ux.AbstractC10288t;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.lx.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_END_TIME, 71})
public abstract class AbstractC8868dt extends AbstractC10288t {

    /* JADX INFO: renamed from: g */
    public InterfaceC9886vf f39265g;

    /* JADX INFO: renamed from: y */
    public Function<SparseArray<Object>, Object> f39266y;

    public abstract <T> T callMethod(int i, PluginValueSet pluginValueSet, Class<T> cls);

    public AbstractC8868dt(InterfaceC9886vf interfaceC9886vf) {
        this.f39265g = interfaceC9886vf;
    }

    public boolean isClientBidding() {
        InterfaceC9886vf interfaceC9886vf = this.f39265g;
        if (interfaceC9886vf != null) {
            return interfaceC9886vf.mo47786vf();
        }
        return false;
    }

    public static Integer isReadyStatus(Function<SparseArray<Object>, Object> function) {
        Integer numM36515vf;
        if (function == null || (numM36515vf = C8119vf.m36515vf(function.apply(C9289dt.m43885vf().m43888vf(8121).m43889vf(20068, 1).m43890vf(Object.class).m43887a()))) == null) {
            return 1;
        }
        return numM36515vf;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onResume() {
        super.onResume();
        if (this.f39266y != null) {
            this.f39266y.apply(C9289dt.m43885vf().m43888vf(8148).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onPause() {
        super.onPause();
        if (this.f39266y != null) {
            this.f39266y.apply(C9289dt.m43885vf().m43888vf(8149).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void onDestroy() {
        super.onDestroy();
        if (this.f39266y != null) {
            this.f39266y.apply(C9289dt.m43885vf().m43888vf(8109).m43890vf(Void.class).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public boolean hasDestroyed() {
        if (this.f39266y == null) {
            return false;
        }
        this.f39266y.apply(C9289dt.m43885vf().m43888vf(8120).m43890vf(Boolean.class).m43887a());
        return false;
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void bidWinNotify(Map<String, Object> map) {
        if (isClientBiddingAd() && this.f39266y != null) {
            this.f39266y.apply(C9289dt.m43885vf().m43888vf(8142).m43890vf(Void.class).m43889vf(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public void bidLoseNotify(Map<String, Object> map) {
        if (isClientBiddingAd() && this.f39266y != null) {
            this.f39266y.apply(C9289dt.m43885vf().m43888vf(8144).m43890vf(Void.class).m43889vf(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, map).m43887a());
        }
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public Map<String, Object> getMediaExtraInfo() {
        if (this.f39266y != null) {
            Object objApply = this.f39266y.apply(C9289dt.m43885vf().m43888vf(8239).m43890vf(Map.class).m43887a());
            setMediaExtraInfo(objApply instanceof Map ? (Map) objApply : null);
        }
        return super.getMediaExtraInfo();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public long getCreativeId() {
        if (this.f39266y != null) {
            Object objApply = this.f39266y.apply(C9289dt.m43885vf().m43888vf(8245).m43890vf(Long.class).m43887a());
            if (objApply instanceof Long) {
                return ((Long) objApply).longValue();
            }
            return 0L;
        }
        return super.getCreativeId();
    }

    @Override // com.byazt.p709ux.AbstractC10288t
    public long getAdId() {
        if (this.f39266y != null) {
            Object objApply = this.f39266y.apply(C9289dt.m43885vf().m43888vf(8246).m43890vf(Long.class).m43887a());
            if (objApply instanceof Long) {
                return ((Long) objApply).longValue();
            }
            return 0L;
        }
        return super.getAdId();
    }

    @Override // com.byazt.p709ux.AbstractC10288t, com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8128) {
            this.f39266y = (Function) pluginValueSet.objectValue(8035, Function.class);
        } else if (i == 8208) {
            String strStringValue = pluginValueSet.stringValue(8058);
            if (!TextUtils.isEmpty(strStringValue)) {
                setLevelTag(strStringValue);
            }
        } else if (i == 8209) {
            setImageMode(pluginValueSet.intValue(8060));
        } else if (i == 8140) {
            setInteractionType(pluginValueSet.intValue(8059));
        }
        return (T) callMethod(i, pluginValueSet, cls);
    }
}
