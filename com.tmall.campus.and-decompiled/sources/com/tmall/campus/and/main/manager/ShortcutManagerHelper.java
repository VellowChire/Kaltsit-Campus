package com.tmall.campus.and.main.manager;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.annotation.Keep;
import androidx.core.content.p004pm.ShortcutInfoCompat;
import androidx.core.content.p004pm.ShortcutManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.asm.Opcodes;
import com.bumptech.glide.Glide;
import com.taobao.android.dinamic.expressionv2.DinamicTokenizer;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.logger.Logger;
import com.tmall.campus.push.R$drawable;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.extensions.CoroutineExtensionsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p007cj.mobile.p015wm.permission.androidsupport.FileProvider;

/* JADX INFO: compiled from: ShortcutManagerHelper.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u0001:\u0002\u001b\u001cB\t\b\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u000b\u0010\fJ \u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0082@¢\u0006\u0004\b\u000f\u0010\u0010J \u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\u0013\u0010\fJ\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u001d"}, m86443d2 = {"Lcom/tmall/campus/and/main/manager/ShortcutManagerHelper;", "", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "", "createDynamicShortcuts", "(Landroid/content/Context;)V", "", "configJson", "", "Landroidx/core/content/pm/ShortcutInfoCompat;", "parseShortcutConfig", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/tmall/campus/and/main/manager/ShortcutManagerHelper$ShortcutConfigItem;", "item", "createShortcutFromConfig", "(Landroid/content/Context;Lcom/tmall/campus/and/main/manager/ShortcutManagerHelper$ShortcutConfigItem;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "iconUrl", "Landroidx/core/graphics/drawable/IconCompat;", "loadNetworkIcon", AtomString.ATOM_EXT_current, "target", "", "compareVersion", "(Ljava/lang/String;Ljava/lang/String;)I", "<init>", "()V", "ShortcutConfigData", "ShortcutConfigItem", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nShortcutManagerHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShortcutManagerHelper.kt\ncom/tmall/campus/and/main/manager/ShortcutManagerHelper\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,191:1\n1855#2,2:192\n29#3:194\n29#3:195\n29#3:196\n*S KotlinDebug\n*F\n+ 1 ShortcutManagerHelper.kt\ncom/tmall/campus/and/main/manager/ShortcutManagerHelper\n*L\n53#1:192,2\n78#1:194\n99#1:195\n114#1:196\n*E\n"})
public final class ShortcutManagerHelper {

    @NotNull
    public static final ShortcutManagerHelper INSTANCE = new ShortcutManagerHelper();

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.ShortcutManagerHelper$createShortcutFromConfig$1 */
    /* JADX INFO: compiled from: ShortcutManagerHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.ShortcutManagerHelper", m86453f = "ShortcutManagerHelper.kt", m86454i = {0}, m86455l = {88}, m86456m = "createShortcutFromConfig", m86457n = {"builder"}, m86458s = {"L$0"})
    public static final class C212801 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C212801(Continuation<? super C212801> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutManagerHelper.this.createShortcutFromConfig(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.ShortcutManagerHelper$loadNetworkIcon$1 */
    /* JADX INFO: compiled from: ShortcutManagerHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.ShortcutManagerHelper", m86453f = "ShortcutManagerHelper.kt", m86454i = {}, m86455l = {Opcodes.IAND}, m86456m = "loadNetworkIcon", m86457n = {}, m86458s = {})
    public static final class C212811 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public C212811(Continuation<? super C212811> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutManagerHelper.this.loadNetworkIcon(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.ShortcutManagerHelper$parseShortcutConfig$1 */
    /* JADX INFO: compiled from: ShortcutManagerHelper.kt */
    @Metadata(m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.ShortcutManagerHelper", m86453f = "ShortcutManagerHelper.kt", m86454i = {0, 0}, m86455l = {63}, m86456m = "parseShortcutConfig", m86457n = {AtomString.ATOM_EXT_context, "shortcuts"}, m86458s = {"L$0", "L$1"})
    public static final class C212831 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public C212831(Continuation<? super C212831> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ShortcutManagerHelper.this.parseShortcutConfig(null, null, this);
        }
    }

    public final void createDynamicShortcuts(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (ShortcutManagerCompat.isRequestPinShortcutSupported(context)) {
            CoroutineExtensionsKt.launch$default(context, (CoroutineContext) null, (CoroutineStart) null, new C212791(context, null), 3, (Object) null);
        }
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.ShortcutManagerHelper$createDynamicShortcuts$1 */
    /* JADX INFO: compiled from: ShortcutManagerHelper.kt */
    @Metadata(m86442d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m86443d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.ShortcutManagerHelper$createDynamicShortcuts$1", m86453f = "ShortcutManagerHelper.kt", m86454i = {}, m86455l = {40}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212791 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212791(Context context, Continuation<? super C212791> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212791(this.$context, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((C212791) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String stringConfig = ConfigUtils.readStringConfig("shortcut_config", "");
                ShortcutManagerHelper shortcutManagerHelper = ShortcutManagerHelper.INSTANCE;
                Context context = this.$context;
                this.label = 1;
                obj = shortcutManagerHelper.parseShortcutConfig(context, stringConfig, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ShortcutManagerCompat.setDynamicShortcuts(this.$context, (List) obj);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006e A[Catch: Exception -> 0x00b1, TryCatch #1 {Exception -> 0x00b1, blocks: (B:26:0x0068, B:28:0x006e, B:31:0x0077, B:33:0x007d, B:36:0x0084, B:38:0x008a, B:41:0x0091, B:43:0x0097, B:46:0x009e, B:51:0x00b4, B:19:0x0049, B:21:0x004f, B:23:0x0059, B:25:0x005f), top: B:61:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:54:0x00c5 -> B:55:0x00c9). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object parseShortcutConfig(Context context, String str, Continuation<? super List<? extends ShortcutInfoCompat>> continuation) {
        C212831 c212831;
        List arrayList;
        ShortcutConfigData shortcutConfigData;
        List<ShortcutConfigItem> shortcuts;
        Context context2;
        Iterator it;
        List list;
        if (continuation instanceof C212831) {
            c212831 = (C212831) continuation;
            int i = c212831.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212831.label = i - Integer.MIN_VALUE;
            } else {
                c212831 = new C212831(continuation);
            }
        }
        Object obj = c212831.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212831.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            arrayList = new ArrayList();
            try {
                if (str.length() <= 0 || (shortcutConfigData = (ShortcutConfigData) JSON.parseObject(str, ShortcutConfigData.class)) == null || (shortcuts = shortcutConfigData.getShortcuts()) == null) {
                    return arrayList;
                }
                Iterator it2 = shortcuts.iterator();
                context2 = context;
                it = it2;
                while (it.hasNext()) {
                }
                return arrayList;
            } catch (Exception e) {
                e = e;
                list = arrayList;
                Logger.e$default(Logger.INSTANCE, "ShortcutManagerHelper", "Parse shortcut config error: " + e.getMessage(), null, 4, null);
                return list;
            }
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        it = (Iterator) c212831.L$2;
        list = (List) c212831.L$1;
        Context context3 = (Context) c212831.L$0;
        try {
            ResultKt.throwOnFailure(obj);
            list.add((ShortcutInfoCompat) obj);
            arrayList = list;
            context2 = context3;
            while (it.hasNext()) {
                ShortcutConfigItem shortcutConfigItem = (ShortcutConfigItem) it.next();
                if (shortcutConfigItem != null) {
                    String path = shortcutConfigItem.getPath();
                    if (path == null) {
                        continue;
                    } else if (!StringsKt__StringsJVMKt.isBlank(path)) {
                        String label = shortcutConfigItem.getLabel();
                        if (label == null) {
                            continue;
                        } else if (!StringsKt__StringsJVMKt.isBlank(label)) {
                            String minVersion = shortcutConfigItem.getMinVersion();
                            if (minVersion != null && !StringsKt__StringsJVMKt.isBlank(minVersion) && INSTANCE.compareVersion(AppInfo.INSTANCE.getVersionName(), shortcutConfigItem.getMinVersion()) < 0) {
                            }
                            ShortcutManagerHelper shortcutManagerHelper = INSTANCE;
                            c212831.L$0 = context2;
                            c212831.L$1 = arrayList;
                            c212831.L$2 = it;
                            c212831.label = 1;
                            Object objCreateShortcutFromConfig = shortcutManagerHelper.createShortcutFromConfig(context2, shortcutConfigItem, c212831);
                            if (objCreateShortcutFromConfig == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            context3 = context2;
                            list = arrayList;
                            obj = objCreateShortcutFromConfig;
                            list.add((ShortcutInfoCompat) obj);
                            arrayList = list;
                            context2 = context3;
                            while (it.hasNext()) {
                            }
                        }
                    }
                }
            }
            return arrayList;
        } catch (Exception e2) {
            e = e2;
            Logger.e$default(Logger.INSTANCE, "ShortcutManagerHelper", "Parse shortcut config error: " + e.getMessage(), null, 4, null);
            return list;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createShortcutFromConfig(Context context, ShortcutConfigItem shortcutConfigItem, Continuation<? super ShortcutInfoCompat> continuation) {
        C212801 c212801;
        ShortcutInfoCompat.Builder intent;
        ShortcutInfoCompat.Builder builder;
        Uri.Builder builderBuildUpon;
        Uri.Builder builderAppendQueryParameter;
        if (continuation instanceof C212801) {
            c212801 = (C212801) continuation;
            int i = c212801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212801.label = i - Integer.MIN_VALUE;
            } else {
                c212801 = new C212801(continuation);
            }
        }
        Object obj = c212801.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212801.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Intent intent2 = new Intent("android.intent.action.VIEW");
            String path = shortcutConfigItem.getPath();
            if (path != null) {
                Uri uri = Uri.parse(path);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
                Uri uriBuild = (uri == null || (builderBuildUpon = uri.buildUpon()) == null || (builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("source_from", "KEY_SHORTCUT")) == null) ? null : builderAppendQueryParameter.build();
                intent2.setData(uriBuild);
                String path2 = shortcutConfigItem.getPath();
                if (path2 == null) {
                    path2 = "";
                }
                ShortcutInfoCompat.Builder builder2 = new ShortcutInfoCompat.Builder(context, path2);
                String label = shortcutConfigItem.getLabel();
                intent = builder2.setShortLabel(label != null ? label : "").setIntent(intent2);
                Intrinsics.checkNotNullExpressionValue(intent, "setIntent(...)");
                String iconUrl = shortcutConfigItem.getIconUrl();
                if (iconUrl != null && !StringsKt__StringsJVMKt.isBlank(iconUrl)) {
                    String iconUrl2 = shortcutConfigItem.getIconUrl();
                    c212801.L$0 = intent;
                    c212801.label = 1;
                    Object objLoadNetworkIcon = loadNetworkIcon(context, iconUrl2, c212801);
                    if (objLoadNetworkIcon == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    obj = objLoadNetworkIcon;
                    builder = intent;
                }
            }
            ShortcutInfoCompat shortcutInfoCompatBuild = intent.build();
            Intrinsics.checkNotNullExpressionValue(shortcutInfoCompatBuild, "build(...)");
            return shortcutInfoCompatBuild;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        builder = (ShortcutInfoCompat.Builder) c212801.L$0;
        ResultKt.throwOnFailure(obj);
        builder.setIcon((IconCompat) obj);
        intent = builder;
        ShortcutInfoCompat shortcutInfoCompatBuild2 = intent.build();
        Intrinsics.checkNotNullExpressionValue(shortcutInfoCompatBuild2, "build(...)");
        return shortcutInfoCompatBuild2;
    }

    /* JADX INFO: renamed from: com.tmall.campus.and.main.manager.ShortcutManagerHelper$loadNetworkIcon$2 */
    /* JADX INFO: compiled from: ShortcutManagerHelper.kt */
    @Metadata(m86442d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0003H\u008a@"}, m86443d2 = {"<anonymous>", "Landroidx/core/graphics/drawable/IconCompat;", "kotlin.jvm.PlatformType", "Lkotlinx/coroutines/CoroutineScope;"}, m86444k = 3, m86445mv = {1, 9, 0}, m86447xi = 48)
    @DebugMetadata(m86452c = "com.tmall.campus.and.main.manager.ShortcutManagerHelper$loadNetworkIcon$2", m86453f = "ShortcutManagerHelper.kt", m86454i = {}, m86455l = {}, m86456m = "invokeSuspend", m86457n = {}, m86458s = {})
    public static final class C212822 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super IconCompat>, Object> {
        final /* synthetic */ Context $context;
        final /* synthetic */ String $iconUrl;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C212822(Context context, String str, Continuation<? super C212822> continuation) {
            super(2, continuation);
            this.$context = context;
            this.$iconUrl = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new C212822(this.$context, this.$iconUrl, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        @Nullable
        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
        public final Object mo86887invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super IconCompat> continuation) {
            return ((C212822) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            try {
                return IconCompat.createWithBitmap(Glide.with(this.$context).asBitmap().load(this.$iconUrl).submit().get());
            } catch (Exception unused) {
                return IconCompat.createWithResource(this.$context, R$drawable.ic_launcher);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object loadNetworkIcon(Context context, String str, Continuation<? super IconCompat> continuation) {
        C212811 c212811;
        if (continuation instanceof C212811) {
            c212811 = (C212811) continuation;
            int i = c212811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c212811.label = i - Integer.MIN_VALUE;
            } else {
                c212811 = new C212811(continuation);
            }
        }
        Object objWithContext = c212811.result;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c212811.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher io2 = Dispatchers.getIO();
            C212822 c212822 = new C212822(context, str, null);
            c212811.label = 1;
            objWithContext = BuildersKt.withContext(io2, c212822, c212811);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objWithContext);
        }
        Intrinsics.checkNotNullExpressionValue(objWithContext, "withContext(...)");
        return objWithContext;
    }

    public final int compareVersion(String current, String target) {
        Integer intOrNull;
        Integer intOrNull2;
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) current, new String[]{"."}, false, 0, 6, (Object) null);
        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) target, new String[]{"."}, false, 0, 6, (Object) null);
        int iMax = Math.max(listSplit$default.size(), listSplit$default2.size());
        for (int i = 0; i < iMax; i++) {
            String str = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default, i);
            int iIntValue = (str == null || (intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) ? 0 : intOrNull2.intValue();
            String str2 = (String) CollectionsKt___CollectionsKt.getOrNull(listSplit$default2, i);
            int iIntValue2 = (str2 == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str2)) == null) ? 0 : intOrNull.intValue();
            if (iIntValue != iIntValue2) {
                return iIntValue - iIntValue2;
            }
        }
        return 0;
    }

    /* JADX INFO: compiled from: ShortcutManagerHelper.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0083\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0010\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0013\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\t\u001a\u00020\u00002\u0012\b\u0002\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001b\u0010\u0002\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m86443d2 = {"Lcom/tmall/campus/and/main/manager/ShortcutManagerHelper$ShortcutConfigData;", "", "shortcuts", "", "Lcom/tmall/campus/and/main/manager/ShortcutManagerHelper$ShortcutConfigItem;", "(Ljava/util/List;)V", "getShortcuts", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "", "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ShortcutConfigData {

        @Nullable
        private final List<ShortcutConfigItem> shortcuts;

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ ShortcutConfigData copy$default(ShortcutConfigData shortcutConfigData, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                list = shortcutConfigData.shortcuts;
            }
            return shortcutConfigData.copy(list);
        }

        @Nullable
        public final List<ShortcutConfigItem> component1() {
            return this.shortcuts;
        }

        @NotNull
        public final ShortcutConfigData copy(@Nullable List<ShortcutConfigItem> shortcuts) {
            return new ShortcutConfigData(shortcuts);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ShortcutConfigData) && Intrinsics.areEqual(this.shortcuts, ((ShortcutConfigData) other).shortcuts);
        }

        public int hashCode() {
            List<ShortcutConfigItem> list = this.shortcuts;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShortcutConfigData(shortcuts=" + this.shortcuts + DinamicTokenizer.TokenRPR;
        }

        public ShortcutConfigData(@Nullable List<ShortcutConfigItem> list) {
            this.shortcuts = list;
        }

        @Nullable
        public final List<ShortcutConfigItem> getShortcuts() {
            return this.shortcuts;
        }
    }

    /* JADX INFO: compiled from: ShortcutManagerHelper.kt */
    @Keep
    @Metadata(m86442d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0083\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, m86443d2 = {"Lcom/tmall/campus/and/main/manager/ShortcutManagerHelper$ShortcutConfigItem;", "", "label", "", "iconUrl", FileProvider.ATTR_PATH, "minVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIconUrl", "()Ljava/lang/String;", "getLabel", "getMinVersion", "getPath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", AtomString.ATOM_toString, "app_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
    public static final /* data */ class ShortcutConfigItem {

        @Nullable
        private final String iconUrl;

        @Nullable
        private final String label;

        @Nullable
        private final String minVersion;

        @Nullable
        private final String path;

        public static /* synthetic */ ShortcutConfigItem copy$default(ShortcutConfigItem shortcutConfigItem, String str, String str2, String str3, String str4, int i, Object obj) {
            if ((i & 1) != 0) {
                str = shortcutConfigItem.label;
            }
            if ((i & 2) != 0) {
                str2 = shortcutConfigItem.iconUrl;
            }
            if ((i & 4) != 0) {
                str3 = shortcutConfigItem.path;
            }
            if ((i & 8) != 0) {
                str4 = shortcutConfigItem.minVersion;
            }
            return shortcutConfigItem.copy(str, str2, str3, str4);
        }

        @Nullable
        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        @Nullable
        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getPath() {
            return this.path;
        }

        @Nullable
        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getMinVersion() {
            return this.minVersion;
        }

        @NotNull
        public final ShortcutConfigItem copy(@Nullable String label, @Nullable String iconUrl, @Nullable String path, @Nullable String minVersion) {
            return new ShortcutConfigItem(label, iconUrl, path, minVersion);
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ShortcutConfigItem)) {
                return false;
            }
            ShortcutConfigItem shortcutConfigItem = (ShortcutConfigItem) other;
            return Intrinsics.areEqual(this.label, shortcutConfigItem.label) && Intrinsics.areEqual(this.iconUrl, shortcutConfigItem.iconUrl) && Intrinsics.areEqual(this.path, shortcutConfigItem.path) && Intrinsics.areEqual(this.minVersion, shortcutConfigItem.minVersion);
        }

        public int hashCode() {
            String str = this.label;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.iconUrl;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.path;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.minVersion;
            return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ShortcutConfigItem(label=" + this.label + ", iconUrl=" + this.iconUrl + ", path=" + this.path + ", minVersion=" + this.minVersion + DinamicTokenizer.TokenRPR;
        }

        public ShortcutConfigItem(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
            this.label = str;
            this.iconUrl = str2;
            this.path = str3;
            this.minVersion = str4;
        }

        @Nullable
        public final String getLabel() {
            return this.label;
        }

        @Nullable
        public final String getIconUrl() {
            return this.iconUrl;
        }

        @Nullable
        public final String getPath() {
            return this.path;
        }

        @Nullable
        public final String getMinVersion() {
            return this.minVersion;
        }
    }
}
