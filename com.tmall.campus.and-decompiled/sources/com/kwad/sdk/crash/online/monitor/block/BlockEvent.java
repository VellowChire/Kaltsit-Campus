package com.kwad.sdk.crash.online.monitor.block;

import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.response.p1125a.C15131a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
@KsJson
public class BlockEvent extends C15131a {
    public long blockTimeThreshold;
    public long blockDuration = 0;
    public long blockLoopInterval = 100;
    public long calcBlockOverhead = 0;
    public String currentActivity = "";
    public String processName = "";
    public List<C15293a> stackTraceSample = new ArrayList();

    /* JADX INFO: renamed from: com.kwad.sdk.crash.online.monitor.block.BlockEvent$a */
    @KsJson
    public static class C15293a extends C15131a {
        public long beX;
        public boolean beY = false;
        public String beZ;
        public long bfa;
        public int repeatCount;
    }
}
