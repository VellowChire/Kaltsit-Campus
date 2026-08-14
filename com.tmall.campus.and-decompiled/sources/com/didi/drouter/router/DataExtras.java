package com.didi.drouter.router;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import java.io.Serializable;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class DataExtras<T> {
    public Bundle extra = new Bundle();
    public Map<String, Object> addition = new ArrayMap();
    public final T self = this;

    @NonNull
    public Bundle getExtra() {
        return this.extra;
    }

    public T putExtra(String key, String value) {
        this.extra.putString(key, value);
        return this.self;
    }

    public T putExtra(String key, boolean value) {
        this.extra.putBoolean(key, value);
        return this.self;
    }

    public T putExtra(String key, int value) {
        this.extra.putInt(key, value);
        return this.self;
    }

    public T putExtra(String key, Parcelable value) {
        this.extra.putParcelable(key, value);
        return this.self;
    }

    public T putExtra(String key, Serializable value) {
        this.extra.putSerializable(key, value);
        return this.self;
    }

    public T putExtras(Bundle bundle) {
        this.extra.putAll(bundle);
        return this.self;
    }

    public int getInt(String key) {
        return this.extra.getInt(key);
    }

    public String getString(String key) {
        return this.extra.getString(key);
    }

    public <M extends Parcelable> M getParcelable(String str) {
        return (M) this.extra.getParcelable(str);
    }

    public Serializable getSerializable(String key) {
        return this.extra.getSerializable(key);
    }

    public int[] getIntArray(String key) {
        return this.extra.getIntArray(key);
    }
}
