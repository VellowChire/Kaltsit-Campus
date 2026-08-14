package com.tmall.campus.p1499ui;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.libpag.PAGView;

/* JADX INFO: compiled from: PAGViewExtensions.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0004"}, m86443d2 = {"safePlay", "", "Lorg/libpag/PAGView;", "stopAndReset", "campus_ui_release"}, m86444k = 2, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class PAGViewExtensionsKt {
    public static final void stopAndReset(@NotNull PAGView pAGView) {
        Intrinsics.checkNotNullParameter(pAGView, "<this>");
        try {
            pAGView.setProgress(0.0d);
            pAGView.stop();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static final void safePlay(@NotNull PAGView pAGView) {
        Intrinsics.checkNotNullParameter(pAGView, "<this>");
        try {
            stopAndReset(pAGView);
            pAGView.play();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
