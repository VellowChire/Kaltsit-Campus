package com.anythink.china.p098b;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.anythink.china.activity.TransparentActivity;
import com.luck.picture.lib.config.FileSizeUnit;
import java.util.Random;

/* JADX INFO: renamed from: com.anythink.china.b.c */
/* JADX INFO: loaded from: classes2.dex */
public final class C4426c {

    /* JADX INFO: renamed from: a */
    public static final String f10235a = "android.permission.READ_PHONE_STATE";

    /* JADX INFO: renamed from: b */
    public static final String f10236b = "android.permission.WRITE_EXTERNAL_STORAGE";

    /* JADX INFO: renamed from: com.anythink.china.b.c$a */
    public interface a {
        /* JADX INFO: renamed from: a */
        void m7183a();
    }

    /* JADX INFO: renamed from: a */
    private static void m7181a(Context context, a aVar, String... strArr) {
        if (context != null) {
            int iNextInt = new Random().nextInt(FileSizeUnit.ACCURATE_GB);
            if (aVar != null) {
                TransparentActivity.f10215e.put(Integer.valueOf(iNextInt), aVar);
            }
            Intent intent = new Intent(context, (Class<?>) TransparentActivity.class);
            intent.putExtra("type", 1000);
            intent.putExtra(TransparentActivity.f10212b, iNextInt);
            intent.putExtra(TransparentActivity.f10214d, strArr);
            intent.setFlags(268435456);
            context.startActivity(intent);
            return;
        }
        Log.i("PermissionManager", "Build.VERSION.SDK_INT below 23 does not require permission");
    }

    /* JADX INFO: renamed from: a */
    public static boolean m7182a(Context context, String str) {
        try {
            return ContextCompat.checkSelfPermission(context, str) == 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}
