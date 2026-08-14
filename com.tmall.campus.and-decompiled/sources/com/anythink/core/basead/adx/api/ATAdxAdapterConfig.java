package com.anythink.core.basead.adx.api;

import android.text.TextUtils;
import com.anythink.core.p215e.C5270i;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ATAdxAdapterConfig {
    public static final int RULE_TYPE_GROUP = 1;
    public static final int RULE_TYPE_NORMAL = 2;
    boolean isDefault;
    C5270i mAdapterStrategy;
    JSONObject mOriginJSONObject;

    private ATAdxAdapterConfig(C5270i c5270i, JSONObject jSONObject) {
        this.mAdapterStrategy = c5270i;
        this.mOriginJSONObject = jSONObject;
    }

    private ATAdxAdapterConfig(boolean z) {
        this.isDefault = z;
    }

    public int getRuleType() {
        C5270i c5270i = this.mAdapterStrategy;
        if (c5270i != null) {
            return c5270i.m15418a();
        }
        return 1;
    }

    public int getGroupCount() {
        C5270i.a aVarM15419b;
        C5270i c5270i = this.mAdapterStrategy;
        if (c5270i == null || (aVarM15419b = c5270i.m15419b()) == null) {
            return 3;
        }
        return aVarM15419b.f18461a;
    }

    public int getValuedTimes() {
        C5270i.a aVarM15419b;
        C5270i c5270i = this.mAdapterStrategy;
        if (c5270i == null || (aVarM15419b = c5270i.m15419b()) == null) {
            return 3;
        }
        return aVarM15419b.f18462b;
    }

    public int getCoolingTimes() {
        C5270i.a aVarM15419b;
        C5270i c5270i = this.mAdapterStrategy;
        if (c5270i == null || (aVarM15419b = c5270i.m15419b()) == null) {
            return 5;
        }
        return aVarM15419b.f18463c;
    }

    public JSONObject getOriginJSONObject() {
        return this.mOriginJSONObject;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public boolean isExpired() {
        C5270i c5270i = this.mAdapterStrategy;
        if (c5270i != null) {
            return c5270i.m15420c();
        }
        return true;
    }

    public static ATAdxAdapterConfig parse(JSONObject jSONObject) {
        C5270i c5270iM15409a = C5270i.m15409a(jSONObject);
        if (c5270iM15409a != null) {
            return new ATAdxAdapterConfig(c5270iM15409a, jSONObject);
        }
        return new ATAdxAdapterConfig(true);
    }

    public static ATAdxAdapterConfig parse(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return parse(new JSONObject(str));
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public String toString() {
        return "ATAdxAdapterConfig{isDefault=" + isDefault() + ", isExpired=" + isExpired() + ", getRuleType=" + getRuleType() + ", getGroupCount=" + getGroupCount() + ", getValuedTimes=" + getValuedTimes() + ", getCoolingTimes=" + getCoolingTimes() + ", getOriginJSONObject=" + this.mOriginJSONObject + DinamicTokenizer.TokenRBR;
    }
}
