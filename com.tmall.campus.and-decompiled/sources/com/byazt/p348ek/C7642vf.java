package com.byazt.p348ek;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.byazt.aze.C7142vf;
import com.byazt.p581pe.InterfaceC9449i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.p1274qq.p1275e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.byazt.ek.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_QUIC_PAD_HELLO, 16})
public class C7642vf {

    /* JADX INFO: renamed from: a */
    public InterfaceC9449i f32569a;

    /* JADX INFO: renamed from: t */
    public Map<String, Object> f32570t;

    /* JADX INFO: renamed from: vf */
    public Context f32571vf;

    public C7642vf(@NonNull Context context, @NonNull InterfaceC9449i interfaceC9449i) {
        this.f32571vf = context;
        this.f32569a = interfaceC9449i;
    }

    @Nullable
    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m33119vf() {
        Map<String, Object> mapMo41356vf = this.f32569a.mo41356vf();
        if (mapMo41356vf == null) {
            mapMo41356vf = new HashMap<>(4);
        }
        if (m33114vf(mapMo41356vf)) {
            try {
                PackageInfo packageInfo = this.f32571vf.getPackageManager().getPackageInfo(this.f32571vf.getPackageName(), 128);
                mapMo41356vf.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, packageInfo.versionName);
                mapMo41356vf.put("version_code", Integer.valueOf(packageInfo.versionCode));
                if (mapMo41356vf.get("update_version_code") == null) {
                    Bundle bundle = packageInfo.applicationInfo.metaData;
                    Object obj = bundle != null ? bundle.get("UPDATE_VERSION_CODE") : null;
                    if (obj == null) {
                        obj = mapMo41356vf.get("version_code");
                    }
                    mapMo41356vf.put("update_version_code", obj);
                }
            } catch (Throwable unused) {
                mapMo41356vf.put(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME, C7142vf.m29206i(this.f32571vf));
                mapMo41356vf.put("version_code", Integer.valueOf(C7142vf.m29215w(this.f32571vf)));
                if (mapMo41356vf.get("update_version_code") == null) {
                    mapMo41356vf.put("update_version_code", mapMo41356vf.get("version_code"));
                }
            }
        }
        return mapMo41356vf;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public Map<String, Object> m33115a() {
        if (this.f32570t == null) {
            this.f32570t = this.f32569a.mo41354mj();
        }
        return this.f32570t;
    }

    /* JADX INFO: renamed from: vf */
    public static boolean m33114vf(Map<String, Object> map) {
        if (map == null || map.isEmpty()) {
            return true;
        }
        return ((map.containsKey("app_version") || map.containsKey(NativeUnifiedADAppInfoImpl.Keys.VERSION_NAME)) && map.containsKey("version_code") && map.containsKey("update_version_code")) ? false : true;
    }

    @NonNull
    /* JADX INFO: renamed from: t */
    public InterfaceC9449i m33118t() {
        return this.f32569a;
    }

    /* JADX INFO: renamed from: dt */
    public String m33116dt() {
        return C7142vf.m29205dt(this.f32571vf);
    }

    /* JADX INFO: renamed from: i */
    public String m33117i() {
        return this.f32569a.mo41351a();
    }
}
