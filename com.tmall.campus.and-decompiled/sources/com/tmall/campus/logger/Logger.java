package com.tmall.campus.logger;

import android.content.Context;
import android.util.Log;
import android.view.View;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.JSON;
import com.anythink.core.common.p115b.C4541e;
import com.nirvana.tools.logger.cache.p1216db.DBHelpTool;
import com.p1580ut.mini.UTAnalytics;
import com.p1580ut.mini.UTHitBuilders;
import com.p1580ut.mini.internal.UTOriginalCustomHitBuilder;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.util.AtomString;
import com.tmall.campus.configcenter.ConfigUtils;
import com.tmall.campus.configcenter.Configuration;
import com.tmall.campus.configcenter.IConfigListener;
import com.tmall.campus.messager.chat.bean.ErrorMessageInfo;
import com.tmall.campus.utils.ResourceUtils;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010#\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\bL\u0010MJ\u0019\u0010\u0006\u001a\u00020\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ3\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0007¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0007¢\u0006\u0004\b\u0012\u0010\u0011JK\u0010\u0018\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00032\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001a\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u001a\u0010\u000bJ1\u0010\u001b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003¢\u0006\u0004\b\u001b\u0010\u0011JC\u0010\u001b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJC\u0010\u0010\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0016¢\u0006\u0004\b\u0010\u0010\u001cJ1\u0010\u001d\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003¢\u0006\u0004\b\u001d\u0010\u0011JC\u0010\u001d\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0016¢\u0006\u0004\b\u001d\u0010\u001cJC\u0010\u001e\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0016¢\u0006\u0004\b\u001e\u0010\u001cJ9\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u001fJC\u0010\u0012\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00030\u000e\"\u00020\u0003H\u0016¢\u0006\u0004\b\u0012\u0010\u001cJ'\u0010\"\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b\"\u0010#J'\u0010$\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b$\u0010#J'\u0010%\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b%\u0010#J'\u0010&\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u0003¢\u0006\u0004\b&\u0010#J!\u0010)\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010\u00032\b\u0010(\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b)\u0010*J\u0017\u0010,\u001a\u00020\u00052\b\u0010+\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b,\u0010\u0007JI\u00100\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032*\u0010\u000f\u001a\u0016\u0012\u0012\b\u0001\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030/0\u000e\"\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030/¢\u0006\u0004\b0\u00101J7\u00100\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00032\u0006\u0010.\u001a\u00020\u00032\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u000102¢\u0006\u0004\b0\u00103J7\u00106\u001a\u00020\u00052\u0006\u00104\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u00032\u0018\b\u0002\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u000102¢\u0006\u0004\b6\u00103J=\u0010;\u001a\u00020\u00052\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00032\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u000102¢\u0006\u0004\b;\u0010<J=\u0010=\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00032\u0006\u00109\u001a\u00020\u00032\u0006\u0010:\u001a\u00020\u00032\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u000102¢\u0006\u0004\b=\u0010>J%\u0010A\u001a\u00020\u00052\u0006\u0010-\u001a\u00020\u00032\u0006\u0010?\u001a\u00020\u00032\u0006\u0010@\u001a\u00020\u0003¢\u0006\u0004\bA\u0010#J!\u0010C\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010B\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\bC\u0010*R\u001a\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00010D8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bE\u0010FR\u0016\u0010G\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010HR\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00030I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006N"}, m86443d2 = {"Lcom/tmall/campus/logger/Logger;", "Lcom/tmall/campus/logger/ILog;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", WeexContainerFragment.KEY_CONFIG, "", "parseBlackRule", "(Ljava/lang/String;)V", "Landroid/content/Context;", AtomString.ATOM_EXT_context, "initLogImpl", "(Landroid/content/Context;)V", "module", "point", "", "args", "error", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V", ApiConstants.ApiField.INFO, "", "eventId", "", "isSuccess", DBHelpTool.RecordEntry.COLUMN_NAME_LEVEL, "logImpl", "(Ljava/lang/String;Ljava/lang/String;IZLjava/lang/String;[Ljava/lang/String;)V", "init", "debug", "(Ljava/lang/String;Ljava/lang/String;IZ[Ljava/lang/String;)V", "warn", "verbose", "(Ljava/lang/String;Ljava/lang/String;Z[Ljava/lang/String;)V", "tag", "message", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", C4541e.f11120a, "i", "w", "userid", "phone", "updateUserInfo", "(Ljava/lang/String;Ljava/lang/String;)V", "nickName", "updateNickNameField", "pageName", "viewName", "Lkotlin/Pair;", "viewClick", "(Ljava/lang/String;Ljava/lang/String;[Lkotlin/Pair;)V", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "eventName", "eventPage", "customEvent", "Landroid/view/View;", "view", AtomString.ATOM_EXT_block, "viewId", "bindExposureTag", "(Landroid/view/View;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "customExposure", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "apiName", ErrorMessageInfo.KEY, "hitCache", "value", "onConfigChanged", "", "logImplList", "Ljava/util/Set;", "logFlag", "I", "Ljava/util/concurrent/CopyOnWriteArrayList;", "blackRuleList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "<init>", "()V", "campus_logger_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/tmall/campus/logger/Logger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 5 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,287:1\n1#2:288\n1855#3,2:289\n13309#4,2:291\n13309#4,2:295\n215#5,2:293\n215#5,2:297\n*S KotlinDebug\n*F\n+ 1 Logger.kt\ncom/tmall/campus/logger/Logger\n*L\n161#1:289,2\n210#1:291,2\n233#1:295,2\n218#1:293,2\n242#1:297,2\n*E\n"})
public final class Logger implements ILog, IConfigListener {

    @NotNull
    public static final Logger INSTANCE = new Logger();

    @NotNull
    public static final Set<ILog> logImplList = new LinkedHashSet();
    public static int logFlag = 1;

    @NotNull
    public static final CopyOnWriteArrayList<String> blackRuleList = new CopyOnWriteArrayList<>();

    public final void init(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LogGlobalData.INSTANCE.init(context);
        initLogImpl(context);
        parseBlackRule(ConfigUtils.readStringConfig("sls_black_rule", ""));
        Configuration.INSTANCE.observe("sls_black_rule", this);
    }

    public final void parseBlackRule(String config) {
        if (config == null) {
            return;
        }
        try {
            List array = JSON.parseArray(config, String.class);
            CopyOnWriteArrayList<String> copyOnWriteArrayList = blackRuleList;
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList.addAll(array);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public final void initLogImpl(Context context) {
        Integer intOrNull;
        String config = ResourceUtils.INSTANCE.getConfig(context, "config_log_flag");
        int iIntValue = (config == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(config)) == null) ? 1 : intOrNull.intValue();
        logFlag = iIntValue;
        if ((iIntValue & 1) == 1) {
            logImplList.add(TLog.INSTANCE);
        }
        if ((logFlag & 2) == 2) {
            logImplList.add(SLSLog.INSTANCE);
        }
    }

    public final void debug(@NotNull String module, @NotNull String point, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        debug(module, point, 0, true, (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void debug(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        logImpl(module, point, eventId, isSuccess, "debug", (String[]) Arrays.copyOf(args, args.length));
    }

    @JvmStatic
    public static final void error(@NotNull String module, @NotNull String point, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        INSTANCE.error(module, point, 0, true, (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void error(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        logImpl(module, point, eventId, isSuccess, "error", (String[]) Arrays.copyOf(args, args.length));
    }

    public final void warn(@NotNull String module, @NotNull String point, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        warn(module, point, 0, true, (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void warn(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        logImpl(module, point, eventId, isSuccess, "warn", (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void verbose(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        logImpl(module, point, eventId, isSuccess, "verbose", (String[]) Arrays.copyOf(args, args.length));
    }

    @JvmStatic
    public static final void info(@NotNull String module, @NotNull String point, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        INSTANCE.info(module, point, 0, true, (String[]) Arrays.copyOf(args, args.length));
    }

    public final void info(@NotNull String module, @NotNull String point, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        info(module, point, 0, isSuccess, (String[]) Arrays.copyOf(args, args.length));
    }

    @Override // com.tmall.campus.logger.ILog
    public void info(@NotNull String module, @NotNull String point, int eventId, boolean isSuccess, @NotNull String... args) {
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(point, "point");
        Intrinsics.checkNotNullParameter(args, "args");
        logImpl(module, point, eventId, isSuccess, ApiConstants.ApiField.INFO, (String[]) Arrays.copyOf(args, args.length));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void logImpl(String module, String point, int eventId, boolean isSuccess, String level, String... args) {
        Object obj;
        String str = module + ':' + point;
        Iterator<T> it = blackRuleList.iterator();
        while (true) {
            obj = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String str2 = (String) next;
            Intrinsics.checkNotNull(str2);
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                obj = next;
                break;
            }
        }
        if (((String) obj) != null) {
            Log.d("Logger", str + " has been filtered");
            return;
        }
        for (ILog iLog : logImplList) {
            switch (level.hashCode()) {
                case 3237038:
                    if (level.equals(ApiConstants.ApiField.INFO)) {
                        iLog.info(module, point, eventId, isSuccess, (String[]) Arrays.copyOf(args, args.length));
                    }
                    break;
                case 3641990:
                    if (level.equals("warn")) {
                        iLog.warn(module, point, eventId, isSuccess, (String[]) Arrays.copyOf(args, args.length));
                    }
                    break;
                case 95458899:
                    if (level.equals("debug")) {
                        iLog.debug(module, point, eventId, isSuccess, (String[]) Arrays.copyOf(args, args.length));
                    }
                    break;
                case 96784904:
                    if (level.equals("error")) {
                        iLog.error(module, point, eventId, isSuccess, (String[]) Arrays.copyOf(args, args.length));
                    }
                    break;
                case 351107458:
                    if (level.equals("verbose")) {
                        iLog.verbose(module, point, eventId, isSuccess, (String[]) Arrays.copyOf(args, args.length));
                    }
                    break;
            }
        }
    }

    public static /* synthetic */ void d$default(Logger logger, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "tmall_campus";
        }
        logger.m78658d(str, str2, str3);
    }

    /* JADX INFO: renamed from: d */
    public final void m78658d(@NotNull String tag, @NotNull String message, @NotNull String module) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(module, "module");
        com.taobao.tao.log.TLog.logd(module, tag, message);
    }

    public static /* synthetic */ void e$default(Logger logger, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "tmall_campus";
        }
        logger.m78659e(str, str2, str3);
    }

    /* JADX INFO: renamed from: e */
    public final void m78659e(@NotNull String tag, @NotNull String message, @NotNull String module) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(module, "module");
        com.taobao.tao.log.TLog.loge(module, tag, message);
    }

    public static /* synthetic */ void i$default(Logger logger, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "tmall_campus";
        }
        logger.m78660i(str, str2, str3);
    }

    /* JADX INFO: renamed from: i */
    public final void m78660i(@NotNull String tag, @NotNull String message, @NotNull String module) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(module, "module");
        com.taobao.tao.log.TLog.logi(module, tag, message);
    }

    public static /* synthetic */ void w$default(Logger logger, String str, String str2, String str3, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "tmall_campus";
        }
        logger.m78661w(str, str2, str3);
    }

    /* JADX INFO: renamed from: w */
    public final void m78661w(@NotNull String tag, @NotNull String message, @NotNull String module) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(module, "module");
        com.taobao.tao.log.TLog.logw(module, tag, message);
    }

    public final void updateUserInfo(@Nullable String userid, @Nullable String phone) {
        LogGlobalData logGlobalData = LogGlobalData.INSTANCE;
        logGlobalData.setUserid(userid);
        logGlobalData.setPhone(phone);
    }

    public final void updateNickNameField(@Nullable String nickName) {
        LogGlobalData.INSTANCE.setNickname(nickName);
    }

    public final void viewClick(@NotNull String pageName, @NotNull String viewName, @NotNull Pair<String, String>... args) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        Intrinsics.checkNotNullParameter(args, "args");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = pageName.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        UTHitBuilders.UTControlHitBuilder uTControlHitBuilder = new UTHitBuilders.UTControlHitBuilder(lowerCase, viewName);
        for (Pair<String, String> pair : args) {
            uTControlHitBuilder.setProperty(pair.getFirst(), pair.getSecond());
        }
        UTAnalytics.getInstance().getDefaultTracker().send(uTControlHitBuilder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void viewClick$default(Logger logger, String str, String str2, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        logger.viewClick(str, str2, (Map<String, String>) map);
    }

    public final void viewClick(@NotNull String pageName, @NotNull String viewName, @Nullable Map<String, String> args) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(viewName, "viewName");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = pageName.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        UTHitBuilders.UTControlHitBuilder uTControlHitBuilder = new UTHitBuilders.UTControlHitBuilder(lowerCase, viewName);
        if (args != null) {
            for (Map.Entry<String, String> entry : args.entrySet()) {
                uTControlHitBuilder.setProperty(entry.getKey(), entry.getValue());
            }
        }
        UTAnalytics.getInstance().getDefaultTracker().send(uTControlHitBuilder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void customEvent$default(Logger logger, String str, String str2, Map map, int i, Object obj) {
        if ((i & 4) != 0) {
            map = null;
        }
        logger.customEvent(str, str2, map);
    }

    public final void customEvent(@NotNull String eventName, @NotNull String eventPage, @Nullable Map<String, String> args) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventPage, "eventPage");
        UTHitBuilders.UTCustomHitBuilder uTCustomHitBuilder = new UTHitBuilders.UTCustomHitBuilder(eventName);
        uTCustomHitBuilder.setEventPage(eventPage);
        if (args != null) {
            for (Map.Entry<String, String> entry : args.entrySet()) {
                uTCustomHitBuilder.setProperty(entry.getKey(), entry.getValue());
            }
        }
        UTAnalytics.getInstance().getDefaultTracker().send(uTCustomHitBuilder.build());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void bindExposureTag$default(Logger logger, View view, String str, String str2, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            map = null;
        }
        logger.bindExposureTag(view, str, str2, map);
    }

    public final void bindExposureTag(@NotNull View view, @NotNull String block, @NotNull String viewId, @Nullable Map<String, String> args) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        UTAnalytics.getInstance().getDefaultTracker().setExposureTag(view, block, viewId, args);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void customExposure$default(Logger logger, String str, String str2, String str3, Map map, int i, Object obj) {
        if ((i & 8) != 0) {
            map = null;
        }
        logger.customExposure(str, str2, str3, map);
    }

    public final void customExposure(@NotNull String pageName, @NotNull String block, @NotNull String viewId, @Nullable Map<String, String> args) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = pageName.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        UTAnalytics.getInstance().getDefaultTracker().send(new UTOriginalCustomHitBuilder(lowerCase, 2201, block, viewId, "", args).build());
    }

    public final void hitCache(@NotNull String pageName, @NotNull String apiName, @NotNull String errorMessage) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(apiName, "apiName");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = pageName.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        warn("hitCache", lowerCase, apiName, errorMessage);
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (Intrinsics.areEqual(config, "sls_black_rule")) {
            parseBlackRule(value);
        }
    }
}
