package com.meishu.sdk.core.utils;

import android.content.Context;
import com.google.gson.Gson;
import com.meishu.sdk.core.domain.LayoutBean;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;

/* JADX INFO: renamed from: com.meishu.sdk.core.utils.c */
/* JADX INFO: compiled from: CacheUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class C16069c {

    /* JADX INFO: renamed from: a */
    public LayoutBean f60134a;

    /* JADX INFO: renamed from: com.meishu.sdk.core.utils.c$a */
    /* JADX INFO: compiled from: CacheUtil.java */
    public static class a {

        /* JADX INFO: renamed from: a */
        public static final C16069c f60135a = new C16069c();
    }

    /* JADX INFO: renamed from: a */
    public LayoutBean m71837a(Context context) {
        LayoutBean layoutBean = this.f60134a;
        if (layoutBean != null) {
            return layoutBean;
        }
        try {
            File file = new File(context.getExternalCacheDir().getAbsolutePath() + "/ms_cache", "ms_temp.json");
            if (!file.exists()) {
                return null;
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(file));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                stringBuffer.append(line);
            }
            bufferedReader.close();
            if (stringBuffer.toString().isEmpty()) {
                return null;
            }
            return (LayoutBean) new Gson().fromJson(stringBuffer.toString(), LayoutBean.class);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
