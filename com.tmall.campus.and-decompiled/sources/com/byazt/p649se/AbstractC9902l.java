package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.taobao.android.dinamicx.DXError;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.l */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_CHLO_COUNT})
public abstract class AbstractC9902l implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44644vf;

    public abstract double getDuration();

    public abstract int getHeight();

    public abstract String getImageUrl();

    public abstract int getWidth();

    public abstract boolean isValid();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44644vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47863vf = m47863vf();
        this.f44644vf = pluginValueSetM47863vf;
        return pluginValueSetM47863vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47863vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_ON_BINDHOLDER, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.l.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9902l.this.getHeight());
            }
        }));
        c7715vfM33669vf.m33677vf(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_ON_BEFORE_DATA, C11189dt.m54925vf(new Supplier<Integer>() { // from class: com.byazt.se.l.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(AbstractC9902l.this.getWidth());
            }
        }));
        c7715vfM33669vf.m33677vf(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230003, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.l.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9902l.this.getImageUrl();
            }
        }));
        c7715vfM33669vf.m33677vf(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230004, C11189dt.m54925vf(new Supplier<Double>() { // from class: com.byazt.se.l.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Double get() {
                return Double.valueOf(AbstractC9902l.this.getDuration());
            }
        }));
        c7715vfM33669vf.m33677vf(DXError.DX_ERROR_CODE_RECYCLER_LAYOUT_230005, C11189dt.m54925vf(new Supplier<Boolean>() { // from class: com.byazt.se.l.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(AbstractC9902l.this.isValid());
            }
        }));
        return c7715vfM33669vf.m33673a();
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray != null && C7715vf.m33671vf(sparseArray).m33673a().intValue(-99999987) == -99999986) {
            return values().sparseArray();
        }
        return null;
    }
}
