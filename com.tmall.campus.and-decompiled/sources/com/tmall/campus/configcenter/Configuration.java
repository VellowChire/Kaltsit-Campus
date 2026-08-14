package com.tmall.campus.configcenter;

import android.text.TextUtils;
import com.taobao.android.weex_ability.page.WeexContainerFragment;
import com.taobao.android.weex_framework.event.MUSEvent;
import com.tmall.campus.utils.AppInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: compiled from: Configuration.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m86442d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010%\n\u0002\u0010!\n\u0002\b\u0007\bÆ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00032\b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u000f\u0010\u0010R(\u0010\u0013\u001a\u0016\u0012\u0004\u0012\u00020\u0003\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00120\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, m86443d2 = {"Lcom/tmall/campus/configcenter/Configuration;", "Lcom/tmall/campus/configcenter/IConfig;", "Lcom/tmall/campus/configcenter/IConfigListener;", "", "key", MUSEvent.ON_LOAD, "(Ljava/lang/String;)Ljava/lang/String;", "configListener", "", "observe", "(Ljava/lang/String;Lcom/tmall/campus/configcenter/IConfigListener;)V", WeexContainerFragment.KEY_CONFIG, "value", "onConfigChanged", "(Ljava/lang/String;Ljava/lang/String;)V", "internalObserve", "(Ljava/lang/String;)V", "", "", "listenerListMap", "Ljava/util/Map;", "configSourceList", "Ljava/util/List;", "<init>", "()V", "campus_configcenter_release"}, m86444k = 1, m86445mv = {1, 9, 0})
public final class Configuration implements IConfig, IConfigListener {

    @NotNull
    public static final List<IConfig> configSourceList;

    @NotNull
    public static final Configuration INSTANCE = new Configuration();

    @NotNull
    public static final Map<String, List<IConfigListener>> listenerListMap = new ConcurrentHashMap();

    static {
        ArrayList arrayList = new ArrayList();
        configSourceList = arrayList;
        arrayList.add(new OrangeConfig("default_campus_group"));
        arrayList.add(new KVConfig());
        arrayList.add(new ResConfig(AppInfo.getAppContext()));
    }

    @Override // com.tmall.campus.configcenter.IConfig
    @Nullable
    public String load(@NotNull String key) throws ConfigNotFoundException {
        String strLoad;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<IConfig> it = configSourceList.iterator();
        do {
            strLoad = null;
            if (it.hasNext()) {
                try {
                    strLoad = it.next().load(key);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            } else {
                throw new ConfigNotFoundException(null, 1, null);
            }
        } while (TextUtils.isEmpty(strLoad));
        return strLoad;
    }

    @Override // com.tmall.campus.configcenter.IConfig
    public synchronized void observe(@NotNull String key, @NotNull IConfigListener configListener) {
        try {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(configListener, "configListener");
            Map<String, List<IConfigListener>> map = listenerListMap;
            List<IConfigListener> copyOnWriteArrayList = map.get(key);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                map.put(key, copyOnWriteArrayList);
                internalObserve(key);
            }
            if (copyOnWriteArrayList.contains(configListener)) {
                return;
            }
            copyOnWriteArrayList.add(configListener);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void internalObserve(String key) {
        Iterator<IConfig> it = configSourceList.iterator();
        while (it.hasNext()) {
            it.next().observe(key, this);
        }
    }

    @Override // com.tmall.campus.configcenter.IConfigListener
    public void onConfigChanged(@NotNull String config, @Nullable String value) {
        String strLoad;
        Intrinsics.checkNotNullParameter(config, "config");
        List<IConfigListener> list = listenerListMap.get(config);
        List<IConfigListener> list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        try {
            strLoad = load(config);
        } catch (ConfigNotFoundException unused) {
            strLoad = null;
        }
        Iterator<IConfigListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onConfigChanged(config, strLoad);
        }
    }
}
