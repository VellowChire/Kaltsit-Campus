package com.byazt.p767xh;

import android.content.SharedPreferences;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.xlh.InterfaceC10751t;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.xh.vf */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 118, 16})
public class C10729vf implements InterfaceC10751t {

    /* JADX INFO: renamed from: vf */
    public final InterfaceSharedPreferencesC9951i f49141vf;

    public C10729vf(InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
        this.f49141vf = interfaceSharedPreferencesC9951i;
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, int i) {
        this.f49141vf.put(str, i);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, long j) {
        this.f49141vf.put(str, j);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, float f) {
        this.f49141vf.put(str, f);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, boolean z) {
        this.f49141vf.put(str, z);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, String str2) {
        this.f49141vf.put(str, str2);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void put(String str, Set<String> set) {
        this.f49141vf.put(str, set);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void remove(String str) {
        this.f49141vf.remove(str);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void clear() {
        this.f49141vf.clear();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void apply() {
        this.f49141vf.apply();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public void applySync() {
        this.f49141vf.applySync();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public int get(String str, int i) {
        return this.f49141vf.getInt(str, i);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public long get(String str, long j) {
        return this.f49141vf.getLong(str, j);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public float get(String str, float f) {
        return this.f49141vf.getFloat(str, f);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public boolean get(String str, boolean z) {
        return this.f49141vf.getBoolean(str, z);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public String get(String str, String str2) {
        return this.f49141vf.getString(str, str2);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf
    public Set<String> get(String str, Set<String> set) {
        return this.f49141vf.getStringSet(str, set);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return this.f49141vf.getAll();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return this.f49141vf.getString(str, str2);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return this.f49141vf.getStringSet(str, set);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return this.f49141vf.getInt(str, i);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return this.f49141vf.getLong(str, j);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return this.f49141vf.getFloat(str, f);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return this.f49141vf.getBoolean(str, z);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f49141vf.contains(str);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this.f49141vf.edit();
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f49141vf.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.byazt.xlh.InterfaceSharedPreferencesC10752vf, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f49141vf.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
