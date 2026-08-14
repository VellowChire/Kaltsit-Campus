package kotlin.reflect.jvm.internal.impl.platform;

import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: TargetPlatform.kt */
/* JADX INFO: loaded from: classes8.dex */
public abstract class SimplePlatform {

    @NotNull
    private final String platformName;

    @NotNull
    private final TargetPlatformVersion targetPlatformVersion;

    @NotNull
    public String toString() {
        String targetName = getTargetName();
        if (targetName.length() <= 0) {
            return this.platformName;
        }
        return this.platformName + " (" + targetName + DinamicTokenizer.TokenRPR;
    }

    @NotNull
    public String getTargetName() {
        return getTargetPlatformVersion().getDescription();
    }

    @NotNull
    public TargetPlatformVersion getTargetPlatformVersion() {
        return this.targetPlatformVersion;
    }
}
