package com.taobao.android.dinamicx;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.taobao.android.nav.NavContext;
import com.taobao.android.nav.NavProcessor;

/* JADX INFO: loaded from: classes6.dex */
public class DXRealTimeDebugProcessor implements NavProcessor {
    static final String DEVTOOLS_ENTRY_CLASS = "com.taobao.android.dinamicx.devtools.DevtoolsInitializer";
    private static final String QUERY = "dx_debugger";

    @Override // com.taobao.android.nav.NavProcessor
    public boolean skip() {
        return false;
    }

    @Override // com.taobao.android.nav.NavProcessor
    public boolean process(Intent intent, NavContext navContext) {
        if (intent != null && intent.getData() != null) {
            try {
                Uri data = intent.getData();
                if (data.isHierarchical() && !TextUtils.isEmpty(data.getQueryParameter(QUERY))) {
                    launchDevToolsIfExists(data.toString());
                }
            } catch (Throwable unused) {
            }
        }
        return true;
    }

    @Override // com.taobao.android.nav.NavProcessor
    public String name() {
        return "DXRealTimeDebugProcessor";
    }

    private static void launchDevToolsIfExists(@NonNull String str) {
        try {
            Class<?> cls = Class.forName(DEVTOOLS_ENTRY_CLASS);
            Context applicationContext = DinamicXEngine.getApplicationContext();
            if (applicationContext != null) {
                cls.getMethod("launch", Context.class, String.class).invoke(null, applicationContext, str);
            }
        } catch (Throwable unused) {
        }
    }
}
