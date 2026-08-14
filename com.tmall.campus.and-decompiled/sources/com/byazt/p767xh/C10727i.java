package com.byazt.p767xh;

import android.content.SharedPreferences;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.plt.C9496a;
import com.byazt.xlh.InterfaceC10750mj;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.xh.i */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 118, 73})
public class C10727i implements InterfaceC10750mj {

    /* JADX INFO: renamed from: vf */
    public final InterfaceSharedPreferencesC9951i f49133vf;

    public C10727i(InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
        this.f49133vf = interfaceSharedPreferencesC9951i;
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, int i) {
        C9496a.m45419vf(str, Integer.valueOf(i), this.f49133vf);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, long j) {
        C9496a.m45419vf(str, Long.valueOf(j), this.f49133vf);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, float f) {
        C9496a.m45419vf(str, Float.valueOf(f), this.f49133vf);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, boolean z) {
        C9496a.m45419vf(str, Boolean.valueOf(z), this.f49133vf);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, String str2) {
        C9496a.m45419vf(str, str2, this.f49133vf);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, Set<String> set) {
        C9496a.m45419vf(str, set, this.f49133vf);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void remove(String str) {
        C9496a.m45409a(str, this.f49133vf);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public int get(String str, int i) {
        return C9496a.m45412vf(str, this.f49133vf, i);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public long get(String str, long j) {
        return C9496a.m45413vf(str, this.f49133vf, j);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public float get(String str, float f) {
        return C9496a.m45411vf(str, this.f49133vf, f);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public boolean get(String str, boolean z) {
        return C9496a.m45420vf(str, this.f49133vf, z);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public String get(String str, String str2) {
        return C9496a.m45416vf(str, this.f49133vf, str2);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public Set<String> get(String str, Set<String> set) {
        return C9496a.m45418vf(str, this.f49133vf, set);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return C9496a.m45416vf(str, this.f49133vf, str2);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return C9496a.m45418vf(str, this.f49133vf, set);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return C9496a.m45412vf(str, this.f49133vf, i);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return C9496a.m45413vf(str, this.f49133vf, j);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return C9496a.m45411vf(str, this.f49133vf, f);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return C9496a.m45420vf(str, this.f49133vf, z);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public Map<String, String> getAll() {
        HashMap map = new HashMap();
        for (Map.Entry entry : this.f49133vf.getAll().entrySet()) {
            map.put((String) entry.getKey(), C9496a.m45414vf((String) entry.getValue()));
        }
        return map;
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f49133vf.contains(str);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return new vf(this.f49133vf.edit(), this.f49133vf);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void clear() {
        this.f49133vf.clear();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void apply() {
        this.f49133vf.apply();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void applySync() {
        this.f49133vf.applySync();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f49133vf.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f49133vf.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    /* JADX INFO: renamed from: com.byazt.xh.i$vf */
    @InterfaceC10114vf(m49241vf = {0, 1, 118, 304})
    public static class vf implements SharedPreferences.Editor {

        /* JADX INFO: renamed from: a */
        public final InterfaceSharedPreferencesC9951i f49134a;

        /* JADX INFO: renamed from: vf */
        public final SharedPreferences.Editor f49135vf;

        public vf(SharedPreferences.Editor editor, InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
            this.f49135vf = editor;
            this.f49134a = interfaceSharedPreferencesC9951i;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            C9496a.m45419vf(str, Integer.valueOf(i), this.f49134a);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            C9496a.m45419vf(str, Long.valueOf(j), this.f49134a);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            C9496a.m45419vf(str, Float.valueOf(f), this.f49134a);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            C9496a.m45419vf(str, Boolean.valueOf(z), this.f49134a);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            C9496a.m45419vf(str, str2, this.f49134a);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            C9496a.m45419vf(str, set, this.f49134a);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            C9496a.m45409a(str, this.f49134a);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            this.f49135vf.clear();
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return this.f49135vf.commit();
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            this.f49135vf.apply();
        }
    }
}
