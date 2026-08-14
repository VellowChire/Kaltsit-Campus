package com.ubixnow.core.common.p1573ui;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.view.WindowInsets;
import androidx.annotation.Nullable;
import com.bykv.p828vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.ubixnow.ooooo.o0O00O0o;
import com.ubixnow.ooooo.o0OoO00O;
import java.util.HashMap;

/* JADX INFO: loaded from: classes7.dex */
public class UMNAdActivity extends Activity {
    private static final String OooO00o = "UbixAdActivity";

    public class OooO00o implements o0OoO00O {
        public OooO00o() {
        }

        @Override // com.ubixnow.ooooo.o0OoO00O
        public void OooO00o(int i, String str) {
            UMNAdActivity.this.finish();
        }

        @Override // com.ubixnow.ooooo.o0OoO00O
        public void OooO00o() {
            UMNAdActivity.this.finish();
        }
    }

    private void OooO00o() {
        o0O00O0o o0o00o0o = new o0O00O0o(this);
        o0o00o0o.setTrackingInfo((HashMap) getIntent().getSerializableExtra("trackInfo"));
        o0o00o0o.setDislikeCallback(new OooO00o());
        setContentView(o0o00o0o);
    }

    private void OooO0O0() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            getWindow().getAttributes().layoutInDisplayCutoutMode = 1;
        }
        if (i < 30) {
            getWindow().getDecorView().setSystemUiVisibility(3846);
            return;
        }
        getWindow().setDecorFitsSystemWindows(false);
        getWindow().getInsetsController().hide(WindowInsets.Type.statusBars() | WindowInsets.Type.navigationBars());
        getWindow().getInsetsController().setSystemBarsBehavior(2);
        getWindow().getDecorView().setSystemUiVisibility(AVMDLDataLoader.KeyIsLoaderCacheSize);
    }

    @Override // android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        OooO00o();
    }
}
