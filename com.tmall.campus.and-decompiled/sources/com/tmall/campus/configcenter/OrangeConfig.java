package com.tmall.campus.configcenter;

import android.util.Log;
import com.taobao.android.AliConfigListener;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.taobao.android.weex_framework.util.AtomString;
import com.taobao.orange.OConfigListener;
import com.tmall.campus.utils.AppInfo;
import com.tmall.campus.utils.ToastUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt__StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: OrangeConfig.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001aB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0019\u0010\u0013J+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0006\u0010\n\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0014R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00038\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0014R(\u0010\u0017\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m86443d2 = {"Lcom/tmall/campus/configcenter/OrangeConfig;", "Lcom/tmall/campus/configcenter/IConfig;", "Lcom/taobao/orange/OConfigListener;", "", "group", "", AtomString.ATOM_EXT_map, "", "onConfigUpdate", "(Ljava/lang/String;Ljava/util/Map;)V", "key", MUSEvent.ON_LOAD, "(Ljava/lang/String;)Ljava/lang/String;", "Lcom/tmall/campus/configcenter/IConfigListener;", "configListener", "observe", "(Ljava/lang/String;Lcom/tmall/campus/configcenter/IConfigListener;)V", "version", "syncAllConfigs2KV", "(Ljava/lang/String;)V", "Ljava/lang/String;", "", "", "listMap", "Ljava/util/Map;", "<init>", "Companion", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
@SourceDebugExtension({"SMAP\nOrangeConfig.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrangeConfig.kt\ncom/tmall/campus/configcenter/OrangeConfig\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,121:1\n215#2,2:122\n*S KotlinDebug\n*F\n+ 1 OrangeConfig.kt\ncom/tmall/campus/configcenter/OrangeConfig\n*L\n70#1:122,2\n*E\n"})
public final class OrangeConfig implements IConfig, OConfigListener {

    @NotNull
    public final String group;

    @NotNull
    public final Map<String, List<IConfigListener>> listMap;

    @Nullable
    public String version;

    public OrangeConfig(@NotNull String group) {
        Intrinsics.checkNotNullParameter(group, "group");
        this.group = group;
        this.listMap = new ConcurrentHashMap();
        com.taobao.orange.OrangeConfig.getInstance().registerListener(new String[]{group}, this, true);
    }

    @Override // com.taobao.orange.OConfigListener
    public void onConfigUpdate(@NotNull String group, @NotNull Map<String, String> map) {
        String str;
        String strLoad;
        Boolean booleanStrictOrNull;
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(map, "map");
        if (!Intrinsics.areEqual(group, this.group) || map.isEmpty() || (str = map.get(AliConfigListener.CONFIG_VERSION)) == null || str.length() == 0) {
            return;
        }
        if (!Intrinsics.areEqual(ConfigKV.INSTANCE.getVersion(), str)) {
            syncAllConfigs2KV(str);
        }
        String str2 = map.get(AliConfigListener.FROM_CACHE);
        if ((str2 == null || (booleanStrictOrNull = StringsKt__StringsKt.toBooleanStrictOrNull(str2)) == null || !booleanStrictOrNull.booleanValue()) && !Intrinsics.areEqual(str, this.version)) {
            this.version = str;
            if (this.listMap.isEmpty()) {
                return;
            }
            for (String str3 : this.listMap.keySet()) {
                List<IConfigListener> list = this.listMap.get(str3);
                if (list != null && !list.isEmpty()) {
                    try {
                        strLoad = Configuration.INSTANCE.load(str3);
                    } catch (ConfigNotFoundException unused) {
                        strLoad = null;
                    }
                    for (IConfigListener iConfigListener : list) {
                        Intrinsics.checkNotNull(iConfigListener);
                        iConfigListener.onConfigChanged(str3, strLoad);
                    }
                }
            }
        }
    }

    public final void syncAllConfigs2KV(String version) {
        ConfigKV.INSTANCE.clear();
        Map<String, String> configs = com.taobao.orange.OrangeConfig.getInstance().getConfigs(this.group);
        if (configs == null || configs.isEmpty()) {
            return;
        }
        Intrinsics.checkNotNull(configs);
        for (Map.Entry<String, String> entry : configs.entrySet()) {
            ConfigKV configKV = ConfigKV.INSTANCE;
            String key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "<get-key>(...)");
            configKV.put(key, entry.getValue());
        }
        ConfigKV.INSTANCE.setVersion(version);
        Log.d("OrangeConfig", "syncAllConfigs2KV: " + configs);
        if (AppInfo.INSTANCE.isDebug()) {
            ToastUtils.showToast$default("syncAllConfigs2KV", 0, 2, null);
        }
    }

    @Override // com.tmall.campus.configcenter.IConfig
    @Nullable
    public String load(@NotNull String key) throws ConfigNotFoundException {
        Intrinsics.checkNotNullParameter(key, "key");
        return com.taobao.orange.OrangeConfig.getInstance().getConfig(this.group, key, null);
    }

    @Override // com.tmall.campus.configcenter.IConfig
    public synchronized void observe(@NotNull String key, @NotNull IConfigListener configListener) {
        try {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(configListener, "configListener");
            List<IConfigListener> arrayList = this.listMap.get(key);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.listMap.put(key, arrayList);
            }
            if (arrayList.contains(configListener)) {
                return;
            }
            arrayList.add(configListener);
        } catch (Throwable th) {
            throw th;
        }
    }
}
