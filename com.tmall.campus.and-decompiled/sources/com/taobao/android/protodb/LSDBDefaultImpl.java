package com.taobao.android.protodb;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class LSDBDefaultImpl extends LSDB {
    private final SharedPreferences sharedPreferences;

    @Override // com.taobao.android.protodb.LSDB
    public boolean close() {
        return false;
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean forceCompact(int i) {
        return false;
    }

    @Override // com.taobao.android.protodb.LSDB
    public byte[] getBinary(Key key) {
        return null;
    }

    @Override // com.taobao.android.protodb.LSDB
    public int getDataSize(@NonNull Key key) {
        return 0;
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean insertBinary(Key key, byte[] bArr) {
        return false;
    }

    @Override // com.taobao.android.protodb.LSDB
    public Iterator<Key> keyIterator(Key key, Key key2) {
        return null;
    }

    public LSDBDefaultImpl(Context context) {
        super(0L, "", 0);
        this.sharedPreferences = context.getSharedPreferences("lsdb", 0);
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean contains(Key key) {
        return this.sharedPreferences.contains(key.getStringKey());
    }

    @Override // com.taobao.android.protodb.LSDB
    public Iterator<Key> keyIterator() {
        return new KeyIterator((String[]) this.sharedPreferences.getAll().keySet().toArray(new String[0]));
    }

    @Override // com.taobao.android.protodb.LSDB
    public String getString(Key key) {
        return this.sharedPreferences.getString(key.getStringKey(), "");
    }

    @Override // com.taobao.android.protodb.LSDB
    public int getInt(Key key) {
        return this.sharedPreferences.getInt(key.getStringKey(), 0);
    }

    @Override // com.taobao.android.protodb.LSDB
    public long getLong(Key key) {
        return this.sharedPreferences.getLong(key.getStringKey(), 0L);
    }

    @Override // com.taobao.android.protodb.LSDB
    public float getFloat(Key key) {
        return this.sharedPreferences.getFloat(key.getStringKey(), 0.0f);
    }

    @Override // com.taobao.android.protodb.LSDB
    public double getDouble(Key key) {
        return getFloat(key);
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean getBool(Key key) {
        return this.sharedPreferences.getBoolean(key.getStringKey(), false);
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean insertString(Key key, String str) {
        this.sharedPreferences.edit().putString(key.getStringKey(), str).apply();
        return true;
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean insertInt(Key key, int i) {
        this.sharedPreferences.edit().putInt(key.getStringKey(), i).apply();
        return true;
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean insertLong(Key key, long j) {
        this.sharedPreferences.edit().putLong(key.getStringKey(), j).apply();
        return true;
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean insertFloat(Key key, float f) {
        this.sharedPreferences.edit().putFloat(key.getStringKey(), f).apply();
        return true;
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean insertDouble(Key key, double d) {
        this.sharedPreferences.edit().putFloat(key.getStringKey(), (float) d).apply();
        return true;
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean insertBool(Key key, boolean z) {
        this.sharedPreferences.edit().putBoolean(key.getStringKey(), z).apply();
        return true;
    }

    @Override // com.taobao.android.protodb.LSDB
    public boolean delete(Key key) {
        this.sharedPreferences.edit().remove(key.getStringKey()).apply();
        return true;
    }
}
