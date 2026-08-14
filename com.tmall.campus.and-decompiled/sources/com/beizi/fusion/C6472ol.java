package com.beizi.fusion;

import android.content.Context;
import android.text.TextUtils;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/* JADX INFO: renamed from: com.beizi.fusion.ol */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class C6472ol {

    /* JADX INFO: renamed from: a */
    private Properties f25599a;

    /* JADX INFO: renamed from: com.beizi.fusion.ol$b */
    /* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
    public static class b {

        /* JADX INFO: renamed from: a */
        private static C6472ol f25600a = new C6472ol();
    }

    /* JADX INFO: renamed from: a */
    public void m23535a(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        InputStream inputStreamOpen = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            Properties properties = new Properties();
            this.f25599a = properties;
            properties.load(inputStreamOpen);
            if (inputStreamOpen != null) {
                AbstractC6086be.m20134a((Closeable) inputStreamOpen);
            }
        } catch (IOException unused) {
            if (inputStreamOpen != null) {
                AbstractC6086be.m20134a((Closeable) inputStreamOpen);
            }
        } catch (Throwable th) {
            if (inputStreamOpen != null) {
                AbstractC6086be.m20134a((Closeable) inputStreamOpen);
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public int m23536b() {
        Properties properties = this.f25599a;
        if (properties == null || !properties.containsKey("logLevel")) {
            return 0;
        }
        return AbstractC6531qo.m24045i(this.f25599a.getProperty("logLevel", "0"));
    }

    private C6472ol() {
        if (b.f25600a != null) {
            throw new RuntimeException("Singleton ...");
        }
    }

    /* JADX INFO: renamed from: a */
    public static C6472ol m23534a() {
        return b.f25600a;
    }
}
