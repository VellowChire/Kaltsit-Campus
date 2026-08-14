package io.unicorn.embedding.android;

import androidx.annotation.NonNull;
import io.unicorn.embedding.engine.FlutterEngine;

/* JADX INFO: loaded from: classes8.dex */
public interface FlutterEngineConfigurator {
    void cleanUpFlutterEngine(@NonNull FlutterEngine flutterEngine);

    void configureFlutterEngine(@NonNull FlutterEngine flutterEngine);
}
