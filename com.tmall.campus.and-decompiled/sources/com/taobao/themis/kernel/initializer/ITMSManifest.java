package com.taobao.themis.kernel.initializer;

import com.taobao.themis.kernel.ability.base.TMSAbility;
import com.taobao.themis.kernel.ability.register.AbilityType;
import com.taobao.themis.kernel.basic.TMSAdapter;
import com.taobao.themis.kernel.basic.TMSAdapterFactory;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface ITMSManifest {

    public static class AbilityRawRegister implements IAbilityRegister {
        public AbilityType abilityType;
        public List<String> apiMethods;
        public String clazzName;
    }

    public static class AbilityRegister implements IAbilityRegister {
        public AbilityType abilityType;
        public Class<? extends TMSAbility> clazz;
    }

    public static class AdapterFactoryRegister<T extends TMSAdapter> implements IAdapterRegister {
        public TMSAdapterFactory<T> adapterFactory;
        public Class<T> clazz;
    }

    public static class AdapterRegister implements IAdapterRegister {
        public TMSAdapter adapterImpl;
        public Class<? extends TMSAdapter> clazz;
    }

    public interface IAbilityRegister {
    }

    public interface IAdapterRegister {
    }

    List<IAbilityRegister> getAbilities();

    List<IAdapterRegister> getAdapters();
}
