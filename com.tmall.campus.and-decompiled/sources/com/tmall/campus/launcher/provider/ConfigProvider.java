package com.tmall.campus.launcher.provider;

import com.didi.drouter.annotation.Service;
import com.tmall.campus.route.IConfigProvider;
import kotlin.Metadata;

/* JADX INFO: compiled from: ConfigProvider.kt */
/* JADX INFO: loaded from: classes7.dex */
@Service(function = {IConfigProvider.class})
@Metadata(m86442d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016¨\u0006\u0005"}, m86443d2 = {"Lcom/tmall/campus/launcher/provider/ConfigProvider;", "Lcom/tmall/campus/route/IConfigProvider;", "()V", "getGrandPromotionConfig", "", "campus_launcher_release"}, m86444k = 1, m86445mv = {1, 9, 0}, m86447xi = 48)
public final class ConfigProvider implements IConfigProvider {
    @Override // com.tmall.campus.route.IConfigProvider
    public void getGrandPromotionConfig() {
        GrandPromotionConfigProvider.INSTANCE.getGrandPromotionConfig();
    }
}
