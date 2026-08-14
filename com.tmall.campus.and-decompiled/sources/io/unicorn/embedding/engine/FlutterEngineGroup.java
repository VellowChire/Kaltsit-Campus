package io.unicorn.embedding.engine;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import io.unicorn.FlutterInjector;
import io.unicorn.embedding.engine.FlutterEngine;
import io.unicorn.embedding.engine.loader.FlutterLoader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public class FlutterEngineGroup {

    @VisibleForTesting
    final List<FlutterEngine> activeEngines;
    private String[] engineArgs;
    private String[] globalArgs;

    public FlutterEngineGroup(@NonNull Context context) {
        this(context, null);
    }

    public FlutterEngineGroup(Context context, String[] strArr, String[] strArr2) {
        this.activeEngines = new ArrayList();
        this.engineArgs = null;
        this.globalArgs = null;
        FlutterLoader flutterLoader = FlutterInjector.instance().flutterLoader();
        if (!flutterLoader.initialized()) {
            flutterLoader.ensureInitializationComplete(context, strArr);
        }
        this.globalArgs = strArr;
        this.engineArgs = strArr2;
    }

    public FlutterEngineGroup(@NonNull Context context, @Nullable String[] strArr) {
        this(context, strArr, null);
    }

    public FlutterEngine createAndRunEngine(@NonNull Context context, String[] strArr) {
        final FlutterEngine flutterEngineSpawn;
        if (this.activeEngines.size() == 0) {
            flutterEngineSpawn = createEngine(context);
        } else {
            flutterEngineSpawn = this.activeEngines.get(0).spawn(context, strArr);
        }
        this.activeEngines.add(flutterEngineSpawn);
        flutterEngineSpawn.addEngineLifecycleListener(new FlutterEngine.EngineLifecycleListener() { // from class: io.unicorn.embedding.engine.FlutterEngineGroup.1
            @Override // io.unicorn.embedding.engine.FlutterEngine.EngineLifecycleListener
            public void onPreEngineRestart() {
            }

            @Override // io.unicorn.embedding.engine.FlutterEngine.EngineLifecycleListener
            public void onEngineWillDestroy() {
                FlutterEngineGroup.this.activeEngines.remove(flutterEngineSpawn);
            }
        });
        return flutterEngineSpawn;
    }

    @VisibleForTesting
    public FlutterEngine createEngine(Context context) {
        return new FlutterEngine(context, this.globalArgs, this.engineArgs);
    }
}
