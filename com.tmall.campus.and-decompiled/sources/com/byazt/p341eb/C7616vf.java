package com.byazt.p341eb;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.byazt.eb.vf */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 462, 16})
public class C7616vf implements InterfaceSharedPreferencesC9951i {

    /* JADX INFO: renamed from: a */
    public static final Map<String, InterfaceSharedPreferencesC9951i> f32453a = new ConcurrentHashMap();

    /* JADX INFO: renamed from: vf */
    public String f32454vf;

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
    public static InterfaceSharedPreferencesC9951i m32995vf(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "tt_ad_sdk_multi_sp";
        }
        Map<String, InterfaceSharedPreferencesC9951i> map = f32453a;
        InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i = map.get(str);
        if (interfaceSharedPreferencesC9951i != null) {
            return interfaceSharedPreferencesC9951i;
        }
        C7616vf c7616vf = new C7616vf(str);
        map.put(str, c7616vf);
        return c7616vf;
    }

    private C7616vf(String str) {
        this.f32454vf = str;
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, int i) {
        C7612a.m32969vf(this.f32454vf, str, Integer.valueOf(i));
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, long j) {
        C7612a.m32970vf(this.f32454vf, str, Long.valueOf(j));
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, float f) {
        C7612a.m32968vf(this.f32454vf, str, Float.valueOf(f));
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, boolean z) {
        C7612a.m32967vf(this.f32454vf, str, Boolean.valueOf(z));
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, String str2) {
        C7612a.m32971vf(this.f32454vf, str, str2);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, Set<String> set) {
        C7612a.m32972vf(this.f32454vf, str, set);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        return C7612a.m32957a(this.f32454vf);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public String getString(String str, String str2) {
        return C7612a.m32956a(this.f32454vf, str, str2);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        return C7612a.m32958a(this.f32454vf, str, set);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public int getInt(String str, int i) {
        return C7612a.m32964vf(this.f32454vf, str, i);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public long getLong(String str, long j) {
        return C7612a.m32965vf(this.f32454vf, str, j);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        return C7612a.m32963vf(this.f32454vf, str, f);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        return C7612a.m32975vf(this.f32454vf, str, z);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean contains(String str) {
        return C7612a.m32974vf(this.f32454vf, str);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void remove(String str) {
        C7612a.m32959a(this.f32454vf, str);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void clear() {
        C7612a.m32966vf(this.f32454vf);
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
}
