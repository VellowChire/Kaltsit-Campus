package com.smartdigimkt.p1293b;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.luck.picture.lib.config.FileSizeUnit;
import com.smartdigimkt.china.activity.TransparentActivity;
import java.util.Random;

/* JADX INFO: renamed from: com.smartdigimkt.b.b */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC17518b {
    /* JADX INFO: renamed from: a */
    public static void m76497a(Context context, String... strArr) {
        if (context == null) {
            Log.i("PermissionManager", "Build.VERSION.SDK_INT below 23 does not require permission");
            return;
        }
        int iNextInt = new Random().nextInt(FileSizeUnit.ACCURATE_GB);
        Intent intent = new Intent(context, (Class<?>) TransparentActivity.class);
        intent.putExtra("type", 1000);
        intent.putExtra(com.anythink.china.activity.TransparentActivity.f10212b, iNextInt);
        intent.putExtra(com.anythink.china.activity.TransparentActivity.f10214d, strArr);
        intent.setFlags(268435456);
        context.startActivity(intent);
    }
}
