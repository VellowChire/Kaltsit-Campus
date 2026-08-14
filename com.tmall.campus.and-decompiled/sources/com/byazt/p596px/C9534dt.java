package com.byazt.p596px;

import android.content.SharedPreferences;
import com.byazt.p657sn.InterfaceSharedPreferencesC9951i;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Collections;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.byazt.px.dt */
/* JADX INFO: loaded from: classes3.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 706, 71})
public class C9534dt implements InterfaceSharedPreferencesC9951i {

    /* JADX INFO: renamed from: vf */
    public SharedPreferences f42816vf;

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void apply() {
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void applySync() {
    }

    public C9534dt(SharedPreferences sharedPreferences) {
        this.f42816vf = sharedPreferences;
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, int i) {
        try {
            this.f42816vf.edit().putInt(str, i).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, long j) {
        try {
            this.f42816vf.edit().putLong(str, j).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, float f) {
        try {
            this.f42816vf.edit().putFloat(str, f).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, boolean z) {
        try {
            this.f42816vf.edit().putBoolean(str, z).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, String str2) {
        try {
            this.f42816vf.edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, Set<String> set) {
        try {
            this.f42816vf.edit().putStringSet(str, set).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void remove(String str) {
        try {
            this.f42816vf.edit().remove(str).apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void clear() {
        try {
            this.f42816vf.edit().clear().apply();
        } catch (Throwable unused) {
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public int get(String str, int i) {
        try {
            return this.f42816vf.getInt(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public long get(String str, long j) {
        try {
            return this.f42816vf.getLong(str, j);
        } catch (Exception unused) {
            return j;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public float get(String str, float f) {
        try {
            return this.f42816vf.getFloat(str, f);
        } catch (Exception unused) {
            return f;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public boolean get(String str, boolean z) {
        try {
            return this.f42816vf.getBoolean(str, z);
        } catch (Exception unused) {
            return z;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public String get(String str, String str2) {
        try {
            return this.f42816vf.getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public Set<String> get(String str, Set<String> set) {
        try {
            return this.f42816vf.getStringSet(str, set);
        } catch (Exception unused) {
            return set;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Map<String, ?> getAll() {
        try {
            return this.f42816vf.getAll();
        } catch (Exception unused) {
            return Collections.emptyMap();
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public String getString(String str, String str2) {
        try {
            return this.f42816vf.getString(str, str2);
        } catch (Exception unused) {
            return str2;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        try {
            return this.f42816vf.getStringSet(str, set);
        } catch (Exception unused) {
            return set;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public int getInt(String str, int i) {
        try {
            return this.f42816vf.getInt(str, i);
        } catch (Exception unused) {
            return i;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public long getLong(String str, long j) {
        try {
            return this.f42816vf.getLong(str, j);
        } catch (Exception unused) {
            return j;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        try {
            return this.f42816vf.getFloat(str, f);
        } catch (Exception unused) {
            return f;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        try {
            return this.f42816vf.getBoolean(str, z);
        } catch (Exception unused) {
            return z;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean contains(String str) {
        return this.f42816vf.contains(str);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        return this.f42816vf.edit();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f42816vf.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f42816vf.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }
}
