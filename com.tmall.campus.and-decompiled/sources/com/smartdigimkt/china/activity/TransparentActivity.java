package com.smartdigimkt.china.activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.core.app.ActivityCompat;
import com.smartdigimkt.p1286a.AbstractC17458a;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes6.dex */
public class TransparentActivity extends Activity {

    /* JADX INFO: renamed from: a */
    public static final ConcurrentHashMap f65346a = new ConcurrentHashMap();

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent.getIntExtra("type", 0) == 1000) {
            ActivityCompat.requestPermissions(this, intent.getStringArrayExtra(com.anythink.china.activity.TransparentActivity.f10214d), intent.getIntExtra(com.anythink.china.activity.TransparentActivity.f10212b, 0));
        } else {
            finish();
        }
    }

    @Override // android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        AbstractC17458a.m76463a(f65346a.get(Integer.valueOf(i)));
        finish();
    }
}
