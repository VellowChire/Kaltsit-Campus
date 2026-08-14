package com.didi.drouter.router;

import android.content.Intent;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public interface RouterCallback {

    @Deprecated
    public static abstract class ActivityCallback implements RouterCallback {
        public abstract void onActivityResult(int resultCode, @Nullable Intent data);

        @Override // com.didi.drouter.router.RouterCallback
        public void onResult(@NonNull Result result) {
        }
    }

    void onResult(@NonNull Result result);
}
