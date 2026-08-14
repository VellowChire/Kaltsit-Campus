package com.byazt.p767xh;

import android.content.SharedPreferences;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.InterfaceC10749i;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.xh.a */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 118, 63})
public class C10725a implements InterfaceC10749i {

    /* JADX INFO: renamed from: vf */
    public final InterfaceSharedPreferencesC9951i f49132vf;

    public C10725a(InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
        this.f49132vf = interfaceSharedPreferencesC9951i;
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, int i) {
        this.f49132vf.put(str, i);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, long j) {
        this.f49132vf.put(str, j);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, float f) {
        this.f49132vf.put(str, f);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, boolean z) {
        this.f49132vf.put(str, z);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, String str2) {
        this.f49132vf.put(str, str2);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, Set<String> set) {
        this.f49132vf.put(str, set);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void remove(String str) {
        this.f49132vf.remove(str);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void clear() {
        this.f49132vf.clear();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void apply() {
        this.f49132vf.apply();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void applySync() {
        this.f49132vf.applySync();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public int get(String str, int i) {
        return this.f49132vf.getInt(str, i);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public long get(String str, long j) {
        return this.f49132vf.getLong(str, j);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public float get(String str, float f) {
        return this.f49132vf.getFloat(str, f);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public boolean get(String str, boolean z) {
        return this.f49132vf.getBoolean(str, z);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public String get(String str, String str2) {
        return this.f49132vf.getString(str, str2);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public Set<String> get(String str, Set<String> set) {
        return this.f49132vf.getStringSet(str, set);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.f49132vf.getAll();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return this.f49132vf.getString(str, str2);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return this.f49132vf.getStringSet(str, set);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return this.f49132vf.getInt(str, i);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return this.f49132vf.getLong(str, j);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return this.f49132vf.getFloat(str, f);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return this.f49132vf.getBoolean(str, z);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f49132vf.contains(str);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this.f49132vf.edit();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f49132vf.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f49132vf.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
