package com.kwad.sdk.core.config.item;

import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.kwad.sdk.core.config.C14966b;
import com.kwad.sdk.core.p1100a.C14537c;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.sdk.core.config.item.b */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC14971b<T> {
    private T aQX;
    private T aQY;
    private String mKey;

    /* JADX INFO: renamed from: a */
    public abstract void mo68220a(SharedPreferences sharedPreferences);

    /* JADX INFO: renamed from: b */
    public abstract void mo68221b(SharedPreferences.Editor editor);

    /* JADX INFO: renamed from: l */
    public abstract void mo68222l(JSONObject jSONObject);

    public AbstractC14971b(String str, T t) {
        this(str, t, t);
    }

    private AbstractC14971b(String str, T t, T t2) {
        this.mKey = str;
        this.aQY = t;
        this.aQX = t2;
        C14966b.m68073a(this);
    }

    public final String getKey() {
        return this.mKey;
    }

    @Nullable
    public T getValue() {
        return this.aQY;
    }

    /* JADX INFO: renamed from: Lc */
    public final T m68224Lc() {
        return this.aQX;
    }

    public void setValue(T t) {
        this.aQY = t;
    }

    /* JADX INFO: renamed from: ej */
    public static String m68223ej(String str) {
        return !TextUtils.isEmpty(str) ? C14537c.encodeKsSdk(str) : str;
    }

    public static String getDecodeString(String str) {
        return (TextUtils.isEmpty(str) || !C14537c.isEncodeKsSdk(str)) ? str : C14537c.decodeKsSdk(str);
    }
}
