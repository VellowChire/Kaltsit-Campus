package com.byazt.p322df;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.keva.Keva;
import com.bytedance.keva.KevaBuilder;
import com.bytedance.keva.KevaMonitor;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.df.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_RTC_ANSWER_RECV_TIME, 16})
public class C7502vf implements InterfaceSharedPreferencesC9951i {

    /* JADX INFO: renamed from: vf */
    public Keva f31830vf;

    /* JADX INFO: renamed from: a */
    public static final Map<String, InterfaceSharedPreferencesC9951i> f31827a = new HashMap();

    /* JADX INFO: renamed from: t */
    public static volatile boolean f31829t = false;

    /* JADX INFO: renamed from: dt */
    public static volatile boolean f31828dt = true;

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void apply() {
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void applySync() {
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return null;
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    /* JADX INFO: renamed from: vf */
    public static InterfaceSharedPreferencesC9951i m32096vf(Context context, String str, boolean z, int i) {
        if (!f31828dt) {
            return null;
        }
        try {
            if (!f31829t) {
                f31829t = m32098vf(context);
            }
            if (TextUtils.isEmpty(str)) {
                str = "tt_ad_sdk_keva";
            }
            if (!f31828dt) {
                return null;
            }
            Map<String, InterfaceSharedPreferencesC9951i> map = f31827a;
            InterfaceSharedPreferencesC9951i c7502vf = map.get(str);
            if (c7502vf == null) {
                c7502vf = new C7502vf(str, z, i);
                if (f31828dt) {
                    map.put(str, c7502vf);
                }
            }
            if (f31828dt) {
                return c7502vf;
            }
            return null;
        } catch (Throwable unused) {
            f31828dt = false;
            return null;
        }
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m32098vf(Context context) {
        if (context == null) {
            return false;
        }
        KevaBuilder kevaBuilder = KevaBuilder.getInstance();
        kevaBuilder.setMonitor(new KevaMonitor() { // from class: com.byazt.df.vf.1
        });
        kevaBuilder.setContext(context);
        return true;
    }

    private C7502vf(String str, boolean z, int i) {
        if (i == 1) {
            m32097vf(str, z);
        } else {
            m32095a(str, z);
        }
    }

    /* JADX INFO: renamed from: vf */
    private void m32097vf(String str, boolean z) {
        if (z) {
            this.f31830vf = Keva.getRepo(str, 1);
        } else {
            this.f31830vf = Keva.getRepo(str, 0);
        }
    }

    /* JADX INFO: renamed from: a */
    private void m32095a(String str, boolean z) {
        if (z) {
            this.f31830vf = Keva.getRepoSync(str, 1);
        } else {
            this.f31830vf = Keva.getRepoSync(str, 0);
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, int i) {
        this.f31830vf.storeInt(str, i);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, long j) {
        this.f31830vf.storeLong(str, j);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, float f) {
        this.f31830vf.storeFloat(str, f);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, boolean z) {
        this.f31830vf.storeBoolean(str, z);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, String str2) {
        this.f31830vf.storeString(str, str2);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, Set<String> set) {
        this.f31830vf.getStringSet(str, set);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void remove(String str) {
        this.f31830vf.erase(str);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void clear() {
        this.f31830vf.clear();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public int get(String str, int i) {
        return getInt(str, i);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public long get(String str, long j) {
        return getLong(str, j);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public float get(String str, float f) {
        return getFloat(str, f);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public boolean get(String str, boolean z) {
        return getBoolean(str, z);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public String get(String str, String str2) {
        return getString(str, str2);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public Set<String> get(String str, Set<String> set) {
        return getStringSet(str, set);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.f31830vf.getAll();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return this.f31830vf.getString(str, str2);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return this.f31830vf.getStringSet(str, set);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return this.f31830vf.getInt(str, i);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return this.f31830vf.getLong(str, j);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return this.f31830vf.getFloat(str, f);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return this.f31830vf.getBoolean(str, z);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f31830vf.contains(str);
    }
}
