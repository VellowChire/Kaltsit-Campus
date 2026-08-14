package com.taobao.themis.kernel.initializer;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import com.taobao.themis.kernel.ability.register.TMSAbilityRegister;
import com.taobao.themis.kernel.basic.TMSLogger;
import com.taobao.themis.kernel.initializer.ITMSManifest;
import com.taobao.themis.kernel.manager.TMSAdapterManager;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes7.dex */
public class TMSInitializer {
    public static String MANIFEST_META_KEY = "tms_manifest";
    public static AtomicBoolean hasRegisterAbility = new AtomicBoolean(false);
    public static AtomicBoolean hasRegisterAdapter = new AtomicBoolean(false);

    public static void initAbilityAndAdapter(Context context) {
        ITMSManifest iTMSManifestFindManifestClass = findManifestClass(context);
        registerAdapter(context);
        registerAbilities(iTMSManifestFindManifestClass);
    }

    public static void registerAdapter(Context context) {
        if (hasRegisterAdapter.get()) {
            return;
        }
        registerAdapters(findManifestClass(context));
    }

    public static ITMSManifest findManifestClass(Context context) {
        try {
            ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null || !bundle.containsKey(MANIFEST_META_KEY)) {
                return null;
            }
            return (ITMSManifest) Class.forName(applicationInfo.metaData.getString(MANIFEST_META_KEY)).newInstance();
        } catch (Throwable th) {
            TMSLogger.m78604e("TMSInitializer!", "findManifestClass exception ", th);
            return null;
        }
    }

    public static void registerAbility(Context context) {
        registerAbilities(findManifestClass(context));
    }

    public static void registerAdapters(ITMSManifest iTMSManifest) {
        if (iTMSManifest == null) {
            TMSLogger.m78603e("TMSInitializer", "registerAdapters but mainManifest is null!");
            return;
        }
        List<ITMSManifest.IAdapterRegister> adapters = iTMSManifest.getAdapters();
        if (adapters == null || adapters.isEmpty()) {
            TMSLogger.m78603e("TMSInitializer", "registerAdapters but adapterList is empty!");
            return;
        }
        for (ITMSManifest.IAdapterRegister iAdapterRegister : adapters) {
            if (iAdapterRegister instanceof ITMSManifest.AdapterRegister) {
                ITMSManifest.AdapterRegister adapterRegister = (ITMSManifest.AdapterRegister) iAdapterRegister;
                TMSAdapterManager.register(adapterRegister.clazz, adapterRegister.adapterImpl);
            } else if (iAdapterRegister instanceof ITMSManifest.AdapterFactoryRegister) {
                ITMSManifest.AdapterFactoryRegister adapterFactoryRegister = (ITMSManifest.AdapterFactoryRegister) iAdapterRegister;
                TMSAdapterManager.lazyRegister(adapterFactoryRegister.clazz, adapterFactoryRegister.adapterFactory);
            }
        }
        hasRegisterAdapter.set(true);
    }

    public static void registerAbilities(ITMSManifest iTMSManifest) {
        if (iTMSManifest == null) {
            TMSLogger.m78603e("TMSInitializer", "registerAbilities but mainManifest is null!");
            return;
        }
        List<ITMSManifest.IAbilityRegister> abilities = iTMSManifest.getAbilities();
        if (abilities == null || abilities.isEmpty()) {
            TMSLogger.m78603e("TMSInitializer", "registerAbilities but abilityList is empty!");
            return;
        }
        for (ITMSManifest.IAbilityRegister iAbilityRegister : abilities) {
            if (iAbilityRegister instanceof ITMSManifest.AbilityRegister) {
                ITMSManifest.AbilityRegister abilityRegister = (ITMSManifest.AbilityRegister) iAbilityRegister;
                TMSAbilityRegister.registerAbility(abilityRegister.clazz, abilityRegister.abilityType);
            } else if (iAbilityRegister instanceof ITMSManifest.AbilityRawRegister) {
                ITMSManifest.AbilityRawRegister abilityRawRegister = (ITMSManifest.AbilityRawRegister) iAbilityRegister;
                TMSAbilityRegister.registerAbility(abilityRawRegister.clazzName, abilityRawRegister.apiMethods, abilityRawRegister.abilityType);
            }
        }
        hasRegisterAbility.set(true);
    }
}
