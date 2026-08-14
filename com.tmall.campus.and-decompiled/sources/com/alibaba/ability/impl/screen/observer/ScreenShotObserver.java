package com.alibaba.ability.impl.screen.observer;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.MediaStore;
import com.taobao.application.common.ApmManager;
import com.taobao.application.common.IApmEventListener;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ScreenShotObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class ScreenShotObserver {
    public final IApmEventListener apmEventListener;
    public final ScreenShotObserver$contentObserver$1 contentObserver;
    public final ContentResolver contentResolver;
    public final Uri contentUri;
    public final Set<String> contentUris;

    @Nullable
    public Function0<Unit> onScreenCapture;
    public boolean started;

    /* JADX WARN: Type inference failed for: r2v3, types: [com.alibaba.ability.impl.screen.observer.ScreenShotObserver$contentObserver$1] */
    public ScreenShotObserver(@NotNull ContentResolver contentResolver) {
        Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
        this.contentResolver = contentResolver;
        this.contentUri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        this.contentUris = new LinkedHashSet();
        final Handler handler = null;
        this.contentObserver = new ContentObserver(handler) { // from class: com.alibaba.ability.impl.screen.observer.ScreenShotObserver$contentObserver$1
            public final Regex contentUriRegex;

            {
                this.contentUriRegex = new Regex(this.this$0.contentUri + "/[0-9]+");
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z, @Nullable Uri uri) {
                String uriStr;
                Function0<Unit> onScreenCapture;
                if (uri == null || (uriStr = uri.toString()) == null) {
                    return;
                }
                Intrinsics.checkNotNullExpressionValue(uriStr, "uriStr");
                if (this.contentUriRegex.matches(uriStr) && this.this$0.contentUris.add(uriStr) && (onScreenCapture = this.this$0.getOnScreenCapture()) != null) {
                    onScreenCapture.invoke();
                }
            }
        };
        this.apmEventListener = new IApmEventListener() { // from class: com.alibaba.ability.impl.screen.observer.ScreenShotObserver$apmEventListener$1
            @Override // com.taobao.application.common.IApmEventListener
            public final void onEvent(int i) {
                if (i == 1) {
                    this.this$0.unregisterContentObserver();
                } else {
                    if (i != 2) {
                        return;
                    }
                    this.this$0.registerContentObserver();
                }
            }
        };
    }

    @Nullable
    public final Function0<Unit> getOnScreenCapture() {
        return this.onScreenCapture;
    }

    public final void setOnScreenCapture(@Nullable Function0<Unit> function0) {
        this.onScreenCapture = function0;
    }

    public final synchronized void start() {
        if (this.started) {
            return;
        }
        registerContentObserver();
        ApmManager.addApmEventListener(this.apmEventListener);
        this.started = true;
    }

    public final synchronized void stop() {
        if (this.started) {
            ApmManager.removeApmEventListener(this.apmEventListener);
            unregisterContentObserver();
            this.contentUris.clear();
            this.started = false;
        }
    }

    public final void registerContentObserver() {
        this.contentResolver.registerContentObserver(this.contentUri, true, this.contentObserver);
    }

    public final void unregisterContentObserver() {
        this.contentResolver.unregisterContentObserver(this.contentObserver);
    }
}
