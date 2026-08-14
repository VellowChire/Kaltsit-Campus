package com.taobao.android.weex_ability.page;

import androidx.annotation.Nullable;
import androidx.collection.ArrayMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AliMSNavigationError {
    public static final String ERROR_ICON_TYPE = "icon only supports http(s) or base64";
    public static final String ERROR_NAVIGATION_ADAPTER = "navigation adapter is not set";
    public static final String RESULT_ERROR = "MUS_FAILED";

    @Nullable
    private Map<String, Object> extra;
    private String message;
    private String result;

    public AliMSNavigationError(String str, String str2) {
        this.result = str;
        this.message = str2;
    }

    public AliMSNavigationError() {
        this("MUS_FAILED", "");
    }

    public String getResult() {
        return this.result;
    }

    public String getMessage() {
        return this.message;
    }

    public void addExtra(String str, Object obj) {
        if (this.extra == null) {
            this.extra = new ArrayMap();
        }
        this.extra.put(str, obj);
    }

    @Nullable
    public Map<String, Object> getExtra() {
        return this.extra;
    }
}
