package com.tmall.campus.configcenter;

import android.content.Context;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: ResConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/configcenter/ResConfig;", "Lcom/tmall/campus/configcenter/IConfig;", "", "key", MUSEvent.ON_LOAD, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/configcenter/IConfigListener;", "configListener", "", "observe", "(Ljava/lang/String;Lcom/tmall/campus/configcenter/IConfigListener;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "Companion", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class ResConfig implements IConfig {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    public final Context context;

    @Override // com.tmall.campus.configcenter.IConfig
    public void observe(@NotNull String key, @NotNull IConfigListener configListener) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(configListener, "configListener");
    }

    public ResConfig(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    /* JADX INFO: compiled from: ResConfig.kt */
    @Metadata(m86442d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004¨\u0006\b"}, m86443d2 = {"Lcom/tmall/campus/configcenter/ResConfig$Companion;", "", "()V", "getString", "", AtomString.ATOM_EXT_context, "Landroid/content/Context;", "resName", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        @NotNull
        public final String getString(@NotNull Context context, @Nullable String resName) throws ConfigNotFoundException {
            Intrinsics.checkNotNullParameter(context, "context");
            int identifier = context.getResources().getIdentifier(resName, "string", context.getPackageName());
            if (identifier > 0) {
                String string = context.getResources().getString(identifier);
                Intrinsics.checkNotNull(string);
                return string;
            }
            throw new ConfigNotFoundException(null, 1, null);
        }
    }

    @Override // com.tmall.campus.configcenter.IConfig
    @NotNull
    public String load(@NotNull String key) throws ConfigNotFoundException {
        Intrinsics.checkNotNullParameter(key, "key");
        return INSTANCE.getString(this.context, key);
    }
}
