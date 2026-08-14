package com.kwad.sdk.core.response.model;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.InterfaceC14555b;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class HttpDnsInfo extends C15131a implements InterfaceC14555b, Serializable {
    private static final long serialVersionUID = -6943205584670122267L;
    public List<IpInfo> recommendList = new ArrayList();
    public List<IpInfo> backUpList = new ArrayList();
    public List<IpInfo> otherList = new ArrayList();

    @KsJson
    public static class IpInfo extends C15131a implements InterfaceC14555b, Serializable {
        private static final long serialVersionUID = -6943205584670122266L;

        /* JADX INFO: renamed from: ip */
        public String f59645ip = "";
        public int weight;

        @Override // com.kwad.sdk.core.response.p1125a.C15131a
        public String toString() {
            try {
                return toJson().toString();
            } catch (Exception unused) {
                return "";
            }
        }
    }

    @Override // com.kwad.sdk.core.response.p1125a.C15131a
    public String toString() {
        try {
            return toJson().toString();
        } catch (Exception unused) {
            return "";
        }
    }
}
