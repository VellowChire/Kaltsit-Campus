package com.taobao.android.launcher;

import android.app.Application;
import androidx.annotation.Keep;
import com.taobao.android.dinamicx.DXABGlobalManager;
import java.io.Serializable;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
@Keep
public class DinamicXLauncherAB implements Serializable {
    public static void init(Application application, HashMap<String, Object> map) {
        DXABGlobalManager.initImageABForLauncher();
    }
}
