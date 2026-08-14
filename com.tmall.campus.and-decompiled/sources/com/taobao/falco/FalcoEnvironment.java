package com.taobao.falco;

/* JADX INFO: loaded from: classes6.dex */
public interface FalcoEnvironment {

    public interface EnvironmentType {
    }

    public interface OnEnvChangeListener {
        void onChange(EnvironmentType... environmentTypeArr);
    }

    void addOnChangeListener(OnEnvChangeListener onEnvChangeListener);

    void removeOnChangeListener(OnEnvChangeListener onEnvChangeListener);
}
