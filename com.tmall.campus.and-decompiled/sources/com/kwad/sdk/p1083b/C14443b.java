package com.kwad.sdk.p1083b;

import com.kuaishou.weapon.p887p0.IWeaponInitParams;
import com.kwad.framework.p1060a.C14250a;
import com.kwad.sdk.utils.C15579be;
import com.kwad.sdk.utils.C15594bt;

/* JADX INFO: renamed from: com.kwad.sdk.b.b */
/* JADX INFO: loaded from: classes5.dex */
public final class C14443b implements IWeaponInitParams {
    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final boolean getPrivacySwitch() {
        return true;
    }

    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final String getAppKey() {
        return "400000";
    }

    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final String getSecKey() {
        return "f12536c198aee4d8198aad2300827430";
    }

    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final String getUserId() {
        return "";
    }

    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final String getChannel() {
        return "";
    }

    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final String getDeviceId() {
        return C15594bt.getDeviceId();
    }

    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final String getProductName() {
        return "ksadsdk";
    }

    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final boolean getAPPLISTSwitch() {
        return !C15579be.readInstalledPackagesDisable();
    }

    @Override // com.kuaishou.weapon.p887p0.IWeaponInitParams
    public final boolean isLoadSo() {
        return C14250a.ayL.booleanValue();
    }
}
