package com.taobao.themis.kernel.metaInfo.manifest.preset;

import com.taobao.themis.kernel.metaInfo.manifest.AppManifest;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ManifestPresetManager.kt */
/* JADX INFO: loaded from: classes7.dex */
public final class ManifestPresetManager implements IPresetProvider {

    @NotNull
    public static final ManifestPresetManager INSTANCE = new ManifestPresetManager();

    @NotNull
    public static final List<IPresetProvider> presetProviders = CollectionsKt__CollectionsJVMKt.listOf(ActManifestPreset.INSTANCE);

    @Override // com.taobao.themis.kernel.metaInfo.manifest.preset.IPresetProvider
    @Nullable
    public AppManifest getManifestPreset(@NotNull PresetBaseInfo baseInfo) {
        AppManifest appManifest;
        Object objM87511constructorimpl;
        Intrinsics.checkNotNullParameter(baseInfo, "baseInfo");
        Iterator<IPresetProvider> it = presetProviders.iterator();
        while (true) {
            appManifest = null;
            if (!it.hasNext()) {
                break;
            }
            IPresetProvider next = it.next();
            try {
                Result.Companion companion = Result.INSTANCE;
                objM87511constructorimpl = Result.m87511constructorimpl(next.getManifestPreset(baseInfo));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM87511constructorimpl = Result.m87511constructorimpl(ResultKt.createFailure(th));
            }
            appManifest = (AppManifest) (Result.m87517isFailureimpl(objM87511constructorimpl) ? null : objM87511constructorimpl);
            if (appManifest != null) {
                appManifest.setPreset(true);
                break;
            }
        }
        return appManifest;
    }
}
