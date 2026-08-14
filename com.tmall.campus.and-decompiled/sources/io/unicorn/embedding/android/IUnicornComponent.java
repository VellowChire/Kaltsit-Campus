package io.unicorn.embedding.android;

import android.content.Context;
import android.view.View;
import androidx.annotation.NonNull;
import com.taobao.android.weex.WeexInstanceImpl;

/* JADX INFO: loaded from: classes8.dex */
public interface IUnicornComponent {
    void clearImageCache();

    void invalidGlContext();

    void invalidRenderSurface();

    void onActivityCreated();

    void onAttach(@NonNull Context context, WeexInstanceImpl weexInstanceImpl);

    View onCreateView();

    void onDestroyView();

    void onDetach();

    void onPause();

    void onResume();

    void onStart();

    void onStop();

    void onTrimMemory(int i);

    void recoverImages();

    void updateViewport();

    void validRenderSurface();
}
