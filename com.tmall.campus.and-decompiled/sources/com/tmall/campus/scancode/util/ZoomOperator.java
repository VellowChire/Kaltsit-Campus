package com.tmall.campus.scancode.util;

import android.os.Handler;
import android.os.Looper;
import com.tmall.campus.scancode.widget.CameraView;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ZoomOperator.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0013"}, m86443d2 = {"Lcom/tmall/campus/scancode/util/ZoomOperator;", "", "", "detachCameraView", "()V", "Lcom/tmall/campus/scancode/widget/CameraView;", "cameraView", "Lcom/tmall/campus/scancode/widget/CameraView;", "", "TAG", "Ljava/lang/String;", "Landroid/os/Handler;", "handler", "Landroid/os/Handler;", "", "MaxIndex", "I", "<init>", "(Lcom/tmall/campus/scancode/widget/CameraView;)V", "campus_scancode_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ZoomOperator {

    @Nullable
    public CameraView cameraView;

    @NotNull
    public final String TAG = "AutoZoomOperator";

    @NotNull
    public final Handler handler = new Handler(Looper.getMainLooper());
    public final int MaxIndex = 10;

    public ZoomOperator(@Nullable CameraView cameraView) {
        this.cameraView = cameraView;
    }

    public final void detachCameraView() {
        this.cameraView = null;
    }
}
