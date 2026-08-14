package com.kwad.sdk.crash;

import com.taobao.android.riverlogger.inspector.ChannelProtocol;
import java.util.regex.Pattern;

/* JADX INFO: renamed from: com.kwad.sdk.crash.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C15266d {
    public static final double bdZ = Runtime.getRuntime().maxMemory();
    public static final Pattern bea = Pattern.compile("/data/user");
    public static final Pattern beb = Pattern.compile("/data");
    public static final Pattern bec = Pattern.compile("/data/data/(.*)/data/.*");
    public static final Pattern bed = Pattern.compile("/data/user/.*/(.*)/data/.*");
    public static int bee = 10;
    public static String bef = ChannelProtocol.SessionId;
}
