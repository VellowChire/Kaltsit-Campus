package com.anythink.china.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.anythink.china.p098b.C4426c;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class TransparentActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public static final String f10211a = "type";

    /* JADX INFO: renamed from: b */
    public static final String f10212b = "request_code";

    /* JADX INFO: renamed from: c */
    public static final int f10213c = 1000;

    /* JADX INFO: renamed from: d */
    public static final String f10214d = "permission_list";

    /* JADX INFO: renamed from: e */
    public static final ConcurrentHashMap<Integer, C4426c.a> f10215e = new ConcurrentHashMap<>();

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent.getIntExtra("type", 0) == 1000) {
            ActivityCompat.requestPermissions(this, intent.getStringArrayExtra(f10214d), intent.getIntExtra(f10212b, 0));
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        ConcurrentHashMap<Integer, C4426c.a> concurrentHashMap = f10215e;
        if (concurrentHashMap.get(Integer.valueOf(i)) != null) {
            concurrentHashMap.remove(Integer.valueOf(i));
        }
        finish();
    }
}
