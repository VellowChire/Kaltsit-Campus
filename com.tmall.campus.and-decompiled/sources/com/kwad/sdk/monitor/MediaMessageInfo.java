package com.kwad.sdk.monitor;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.commercial.p1090c.AbstractC14472a;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class MediaMessageInfo extends AbstractC14472a {

    /* JADX INFO: renamed from: Nq */
    public String f59697Nq;
    public String bjd;
    public String bje;
    public int bjf;

    @KsJson
    public static class MediaPermissionInfo extends C15131a implements Serializable {
        private static final long serialVersionUID = 2237785211846936343L;
        public int canReadICCID;
        public int canReadInstalledPackages;
        public int canReadLocation;
        public int canReadMacAddress;
        public int canReadNearbyWifiList;
        public int canUseMacAddress;
        public int canUseNetworkState;
        public int canUseOaid;
        public int canUsePhoneState;
        public int canUseStoragePermission;
        public int getAndroidId;
        public int getImei;
        public int getImeis;
        public int getInstalledPackages;
        public int getKsLocation;
        public int getLocation;
        public int getMacAddress;
        public int getOaid;
    }

    /* JADX INFO: renamed from: Sw */
    public static MediaMessageInfo m70382Sw() {
        return new MediaMessageInfo();
    }

    /* JADX INFO: renamed from: hh */
    public final MediaMessageInfo m70384hh(String str) {
        this.f59697Nq = str;
        return this;
    }

    /* JADX INFO: renamed from: hi */
    public final MediaMessageInfo m70385hi(String str) {
        this.bjd = str;
        return this;
    }

    /* JADX INFO: renamed from: hj */
    public final MediaMessageInfo m70386hj(String str) {
        this.bje = str;
        return this;
    }

    /* JADX INFO: renamed from: fi */
    public final MediaMessageInfo m70383fi(int i) {
        this.bjf = 2;
        return this;
    }
}
