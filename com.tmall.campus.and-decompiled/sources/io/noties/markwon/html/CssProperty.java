package io.noties.markwon.html;

import androidx.annotation.NonNull;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;

/* JADX INFO: loaded from: classes8.dex */
public class CssProperty {
    private String key;
    private String value;

    public void set(@NonNull String str, @NonNull String str2) {
        this.key = str;
        this.value = str2;
    }

    @NonNull
    public String key() {
        return this.key;
    }

    @NonNull
    public String value() {
        return this.value;
    }

    @NonNull
    public CssProperty mutate() {
        CssProperty cssProperty = new CssProperty();
        cssProperty.set(this.key, this.value);
        return cssProperty;
    }

    public String toString() {
        return "CssProperty{key='" + this.key + DinamicTokenizer.TokenSQ + ", value='" + this.value + DinamicTokenizer.TokenSQ + DinamicTokenizer.TokenRBR;
    }
}
