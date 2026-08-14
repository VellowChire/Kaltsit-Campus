package com.byazt.p649se;

import android.util.SparseArray;
import com.byazt.evl.C7715vf;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.zsh.C11189dt;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.taobao.android.dinamicx.DXError;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: renamed from: com.byazt.se.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_NO_AV_SYNC, 15})
public abstract class AbstractC9905t implements Function<SparseArray<Object>, Object> {

    /* JADX INFO: renamed from: vf */
    public PluginValueSet f44655vf;

    public abstract String getAppName();

    public abstract String getAppVersion();

    public abstract String getDeveloperName();

    public abstract String getFunctionDescUrl();

    public abstract String getPermissionUrl();

    public abstract Map<String, String> getPermissionsMap();

    public abstract String getPrivacyUrl();

    public abstract String getRegNumber();

    public abstract String getRegUrl();

    public PluginValueSet values() {
        PluginValueSet pluginValueSet = this.f44655vf;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetM47874vf = m47874vf();
        this.f44655vf = pluginValueSetM47874vf;
        return pluginValueSetM47874vf;
    }

    /* JADX INFO: renamed from: vf */
    private PluginValueSet m47874vf() {
        C7715vf c7715vfM33669vf = C7715vf.m33669vf();
        c7715vfM33669vf.m33677vf(DXError.DX_LIFECYCLE_MONITOR, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.t.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9905t.this.getAppName();
            }
        }));
        c7715vfM33669vf.m33677vf(250002, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.t.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9905t.this.getAppVersion();
            }
        }));
        c7715vfM33669vf.m33677vf(250003, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.t.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9905t.this.getDeveloperName();
            }
        }));
        c7715vfM33669vf.m33677vf(250004, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.t.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9905t.this.getPrivacyUrl();
            }
        }));
        c7715vfM33669vf.m33677vf(250006, C11189dt.m54925vf(new Supplier<Map<String, String>>() { // from class: com.byazt.se.t.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public Map<String, String> get() {
                return AbstractC9905t.this.getPermissionsMap();
            }
        }));
        c7715vfM33669vf.m33677vf(250005, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.t.6
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9905t.this.getPermissionUrl();
            }
        }));
        c7715vfM33669vf.m33677vf(250007, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.t.7
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9905t.this.getFunctionDescUrl();
            }
        }));
        c7715vfM33669vf.m33677vf(250008, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.t.8
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9905t.this.getRegNumber();
            }
        }));
        c7715vfM33669vf.m33677vf(250009, C11189dt.m54925vf(new Supplier<String>() { // from class: com.byazt.se.t.9
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: vf, reason: merged with bridge method [inline-methods] */
            public String get() {
                return AbstractC9905t.this.getRegUrl();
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
            return null;
        }
        return values().sparseArray();
    }
}
