package com.alibaba.android.bindingx.core.internal;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ExpressionPair {
    public final JSONObject compiledTransformed;
    public final String origin;
    public final String transformed;

    public ExpressionPair(String str, String str2, JSONObject jSONObject) {
        this.origin = str;
        this.transformed = str2;
        this.compiledTransformed = jSONObject;
    }

    public static ExpressionPair createCompiled(@Nullable String str, @Nullable JSONObject jSONObject) {
        return new ExpressionPair(str, null, jSONObject);
    }

    public static ExpressionPair create(@Nullable String str, @Nullable String str2) {
        return new ExpressionPair(str, str2, null);
    }

    public static boolean isValid(@Nullable ExpressionPair expressionPair) {
        return (expressionPair == null || ((TextUtils.isEmpty(expressionPair.transformed) || "{}".equals(expressionPair.transformed)) && expressionPair.compiledTransformed == null)) ? false : true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        ExpressionPair expressionPair = (ExpressionPair) obj;
        String str = this.origin;
        if (str == null ? expressionPair.origin != null : !str.equals(expressionPair.origin)) {
            return false;
        }
        String str2 = this.transformed;
        String str3 = expressionPair.transformed;
        return str2 != null ? str2.equals(str3) : str3 == null;
    }

    public int hashCode() {
        String str = this.origin;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.transformed;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }
}
