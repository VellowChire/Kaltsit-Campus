package com.byazt.p657sn;

import android.content.SharedPreferences;
import android.util.SparseArray;
import com.byazt.p610qo.ATSKeep;
import com.byazt.p675tg.InterfaceC10114vf;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.sn.w */
/* JADX INFO: loaded from: classes4.dex */
@ATSKeep
@InterfaceC10114vf(m49241vf = {0, 1, 1277, 80})
public class C9954w implements InterfaceSharedPreferencesC9951i, Function {

    /* JADX INFO: renamed from: a */
    public volatile InterfaceSharedPreferencesC9951i f44811a;

    /* JADX INFO: renamed from: vf */
    public volatile Function f44812vf;

    public C9954w(InterfaceSharedPreferencesC9951i interfaceSharedPreferencesC9951i) {
        this.f44811a = interfaceSharedPreferencesC9951i;
    }

    public C9954w(Function function) {
        this.f44812vf = function;
    }

    @Override // java.util.function.Function
    public Object apply(Object obj) {
        SparseArray sparseArray = (SparseArray) obj;
        switch (((Integer) sparseArray.get(0)).intValue()) {
            case 1:
                this.f44811a.put((String) sparseArray.get(1), ((Integer) sparseArray.get(2)).intValue());
                return null;
            case 2:
                this.f44811a.put((String) sparseArray.get(1), ((Long) sparseArray.get(2)).longValue());
                return null;
            case 3:
                this.f44811a.put((String) sparseArray.get(1), ((Float) sparseArray.get(2)).floatValue());
                return null;
            case 4:
                this.f44811a.put((String) sparseArray.get(1), ((Boolean) sparseArray.get(2)).booleanValue());
                return null;
            case 5:
                this.f44811a.put((String) sparseArray.get(1), (String) sparseArray.get(2));
                return null;
            case 6:
                this.f44811a.put((String) sparseArray.get(1), (Set<String>) sparseArray.get(2));
                return null;
            case 7:
                this.f44811a.remove((String) sparseArray.get(1));
                return null;
            case 8:
                this.f44811a.clear();
                return null;
            case 9:
                this.f44811a.apply();
                return null;
            case 10:
                this.f44811a.applySync();
                return null;
            case 11:
                return Integer.valueOf(this.f44811a.get((String) sparseArray.get(1), ((Integer) sparseArray.get(2)).intValue()));
            case 12:
                return Long.valueOf(this.f44811a.get((String) sparseArray.get(1), ((Long) sparseArray.get(2)).longValue()));
            case 13:
                return Float.valueOf(this.f44811a.get((String) sparseArray.get(1), ((Float) sparseArray.get(2)).floatValue()));
            case 14:
                return Boolean.valueOf(this.f44811a.get((String) sparseArray.get(1), ((Boolean) sparseArray.get(2)).booleanValue()));
            case 15:
                return this.f44811a.get((String) sparseArray.get(1), (String) sparseArray.get(2));
            case 16:
                return this.f44811a.get((String) sparseArray.get(1), (Set<String>) sparseArray.get(2));
            case 17:
                return this.f44811a.getAll();
            case 18:
                return this.f44811a.getString((String) sparseArray.get(1), (String) sparseArray.get(2));
            case 19:
                return this.f44811a.getStringSet((String) sparseArray.get(1), (Set) sparseArray.get(2));
            case 20:
                return Integer.valueOf(this.f44811a.getInt((String) sparseArray.get(1), ((Integer) sparseArray.get(2)).intValue()));
            case 21:
                return Long.valueOf(this.f44811a.getLong((String) sparseArray.get(1), ((Long) sparseArray.get(2)).longValue()));
            case 22:
                return Float.valueOf(this.f44811a.getFloat((String) sparseArray.get(1), ((Float) sparseArray.get(2)).floatValue()));
            case 23:
                return Boolean.valueOf(this.f44811a.getBoolean((String) sparseArray.get(1), ((Boolean) sparseArray.get(2)).booleanValue()));
            case 24:
                return Boolean.valueOf(this.f44811a.contains((String) sparseArray.get(1)));
            case 25:
                return this.f44811a.edit();
            case 26:
                this.f44811a.registerOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) sparseArray.get(1));
                return null;
            case 27:
                this.f44811a.unregisterOnSharedPreferenceChangeListener((SharedPreferences.OnSharedPreferenceChangeListener) sparseArray.get(1));
                return null;
            default:
                return null;
        }
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void apply() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 9);
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void applySync() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 10);
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void clear() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 8);
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean contains(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 24);
        sparseArray.put(1, str);
        return ((Boolean) this.f44812vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public SharedPreferences.Editor edit() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 25);
        return (SharedPreferences.Editor) this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public float get(String str, float f) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 13);
        sparseArray.put(1, str);
        sparseArray.put(2, Float.valueOf(f));
        return ((Float) this.f44812vf.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public int get(String str, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 11);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        return ((Integer) this.f44812vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public long get(String str, long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 12);
        sparseArray.put(1, str);
        sparseArray.put(2, Long.valueOf(j));
        return ((Long) this.f44812vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public String get(String str, String str2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 15);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        return (String) this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public Set get(String str, Set set) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 16);
        sparseArray.put(1, str);
        sparseArray.put(2, set);
        return (Set) this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public boolean get(String str, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 14);
        sparseArray.put(1, str);
        sparseArray.put(2, Boolean.valueOf(z));
        return ((Boolean) this.f44812vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Map getAll() {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 17);
        return (Map) this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 23);
        sparseArray.put(1, str);
        sparseArray.put(2, Boolean.valueOf(z));
        return ((Boolean) this.f44812vf.apply(sparseArray)).booleanValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public float getFloat(String str, float f) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 22);
        sparseArray.put(1, str);
        sparseArray.put(2, Float.valueOf(f));
        return ((Float) this.f44812vf.apply(sparseArray)).floatValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public int getInt(String str, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 20);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        return ((Integer) this.f44812vf.apply(sparseArray)).intValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public long getLong(String str, long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 21);
        sparseArray.put(1, str);
        sparseArray.put(2, Long.valueOf(j));
        return ((Long) this.f44812vf.apply(sparseArray)).longValue();
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public String getString(String str, String str2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 18);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        return (String) this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public Set getStringSet(String str, Set set) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 19);
        sparseArray.put(1, str);
        sparseArray.put(2, set);
        return (Set) this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, float f) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 3);
        sparseArray.put(1, str);
        sparseArray.put(2, Float.valueOf(f));
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, int i) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 1);
        sparseArray.put(1, str);
        sparseArray.put(2, Integer.valueOf(i));
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, long j) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 2);
        sparseArray.put(1, str);
        sparseArray.put(2, Long.valueOf(j));
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, String str2) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 5);
        sparseArray.put(1, str);
        sparseArray.put(2, str2);
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, Set set) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 6);
        sparseArray.put(1, str);
        sparseArray.put(2, set);
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void put(String str, boolean z) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 4);
        sparseArray.put(1, str);
        sparseArray.put(2, Boolean.valueOf(z));
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 26);
        sparseArray.put(1, onSharedPreferenceChangeListener);
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i
    public void remove(String str) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 7);
        sparseArray.put(1, str);
        this.f44812vf.apply(sparseArray);
    }

    @Override // com.byazt.p657sn.InterfaceSharedPreferencesC9951i, android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        SparseArray sparseArray = new SparseArray();
        sparseArray.put(0, 27);
        sparseArray.put(1, onSharedPreferenceChangeListener);
        this.f44812vf.apply(sparseArray);
    }
}
