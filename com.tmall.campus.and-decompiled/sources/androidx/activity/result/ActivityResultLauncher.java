package androidx.activity.result;

import android.annotation.SuppressLint;
import androidx.activity.result.contract.ActivityResultContract;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.ActivityOptionsCompat;

/* JADX INFO: loaded from: classes.dex */
public abstract class ActivityResultLauncher<I> {
    @NonNull
    public abstract ActivityResultContract<I, ?> getContract();

    public abstract void launch(@SuppressLint({"UnknownNullness"}) I input, @Nullable ActivityOptionsCompat options);

    @MainThread
    public abstract void unregister();

    public void launch(@SuppressLint({"UnknownNullness"}) I input) {
        launch(input, null);
    }
}
