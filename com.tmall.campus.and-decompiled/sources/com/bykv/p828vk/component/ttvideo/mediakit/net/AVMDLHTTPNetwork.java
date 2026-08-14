package com.bykv.p828vk.component.ttvideo.mediakit.net;

import com.byazt.p378fv.AbstractC7890cz;
import com.byazt.p378fv.AbstractC7894h;
import com.byazt.p378fv.AbstractC7901qa;
import com.byazt.p378fv.C7892fo;
import com.byazt.p378fv.C7898l;
import com.byazt.p378fv.C7899lg;
import com.byazt.p378fv.InterfaceC7889a;
import com.byazt.p378fv.InterfaceC7902t;
import com.byazt.p505ln.C8826qa;
import com.bykv.p828vk.component.ttvideo.mediakit.net.AVMDLNetClient;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class AVMDLHTTPNetwork extends AVMDLNetClient {
    private static final int HTTP_TIME_OUT = 10;
    public static final C7892fo JSON = C7892fo.m34904vf("application/json");
    private static C7898l mClient;
    private InterfaceC7889a mCall;

    @Override // com.bykv.p828vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            try {
                if (mClient == null) {
                    C7898l.vf vfVarM34933a = new C7898l().m34933a();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    mClient = vfVarM34933a.m34938vf(10L, timeUnit).m34937t(10L, timeUnit).m34936a(10L, timeUnit).m34944vf();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC7894h.vf vfVarM34927vf = new AbstractC7894h.vf().m34927vf(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                vfVarM34927vf.m34929vf(str2, map.get(str2));
            }
        }
        InterfaceC7889a interfaceC7889aMo34934vf = mClient.mo34934vf(vfVarM34927vf.m34920a());
        this.mCall = interfaceC7889aMo34934vf;
        interfaceC7889aMo34934vf.mo34894vf(new InterfaceC7902t() { // from class: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLHTTPNetwork.1
            @Override // com.byazt.p378fv.InterfaceC7902t
            public void onFailure(InterfaceC7889a interfaceC7889a, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // com.byazt.p378fv.InterfaceC7902t
            public void onResponse(InterfaceC7889a interfaceC7889a, AbstractC7901qa abstractC7901qa) throws Throwable {
                AbstractC7890cz abstractC7890czMo34997w;
                Throwable th2;
                JSONObject jSONObject;
                try {
                    abstractC7890czMo34997w = abstractC7901qa.mo34997w();
                    try {
                        try {
                            jSONObject = new JSONObject(abstractC7890czMo34997w.mo34895a());
                            e = null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (abstractC7890czMo34997w != null) {
                                try {
                                    abstractC7890czMo34997w.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th2;
                        }
                    } catch (Exception e) {
                        e = e;
                        C8826qa.m41139vf(e);
                        jSONObject = null;
                    }
                    if (e == null && !abstractC7901qa.mo34990dt()) {
                        e = new Exception("http fail");
                        abstractC7901qa.mo34993t();
                    }
                    if (abstractC7890czMo34997w != null) {
                        try {
                            abstractC7890czMo34997w.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (e == null) {
                        completionListener.onCompletion(jSONObject, null);
                    } else {
                        completionListener.onCompletion(jSONObject, new Error(0, null, null, e.toString()));
                    }
                } catch (Throwable th4) {
                    abstractC7890czMo34997w = null;
                    th2 = th4;
                }
            }
        });
    }

    @Override // com.bykv.p828vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            try {
                if (mClient == null) {
                    C7898l.vf vfVarM34933a = new C7898l().m34933a();
                    TimeUnit timeUnit = TimeUnit.SECONDS;
                    mClient = vfVarM34933a.m34938vf(10L, timeUnit).m34937t(10L, timeUnit).m34936a(10L, timeUnit).m34944vf();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        AbstractC7894h.vf vfVarM34927vf = new AbstractC7894h.vf().m34927vf(str);
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                vfVarM34927vf.m34919a(str2, map.get(str2));
            }
        }
        if (i == 1) {
            vfVarM34927vf.m34922vf(C7899lg.m34945vf(JSON, String.valueOf(jSONObject)));
        }
        InterfaceC7889a interfaceC7889aMo34934vf = mClient.mo34934vf(vfVarM34927vf.m34920a());
        this.mCall = interfaceC7889aMo34934vf;
        interfaceC7889aMo34934vf.mo34894vf(new InterfaceC7902t() { // from class: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLHTTPNetwork.2
            @Override // com.byazt.p378fv.InterfaceC7902t
            public void onFailure(InterfaceC7889a interfaceC7889a, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // com.byazt.p378fv.InterfaceC7902t
            public void onResponse(InterfaceC7889a interfaceC7889a, AbstractC7901qa abstractC7901qa) throws Throwable {
                AbstractC7890cz abstractC7890czMo34997w;
                Throwable th2;
                String string;
                JSONObject jSONObject2;
                try {
                    abstractC7890czMo34997w = abstractC7901qa.mo34997w();
                    try {
                        try {
                            jSONObject2 = new JSONObject(abstractC7890czMo34997w.mo34895a());
                            string = null;
                        } catch (Throwable th3) {
                            th2 = th3;
                            if (abstractC7890czMo34997w != null) {
                                try {
                                    abstractC7890czMo34997w.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th2;
                        }
                    } catch (Exception e) {
                        string = e.toString();
                        C8826qa.m41139vf(e);
                        jSONObject2 = null;
                    }
                    if (!abstractC7901qa.mo34990dt()) {
                        string = abstractC7901qa.mo34991i();
                        abstractC7901qa.mo34993t();
                    }
                    if (abstractC7890czMo34997w != null) {
                        try {
                            abstractC7890czMo34997w.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (string == null) {
                        completionListener.onCompletion(jSONObject2, null);
                    } else {
                        completionListener.onCompletion(jSONObject2, new Error(0, null, null, string));
                    }
                } catch (Throwable th4) {
                    abstractC7890czMo34997w = null;
                    th2 = th4;
                }
            }
        });
    }

    @Override // com.bykv.p828vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void cancel() {
        InterfaceC7889a interfaceC7889a = this.mCall;
        if (interfaceC7889a == null || interfaceC7889a.mo34891dt()) {
            return;
        }
        this.mCall.mo34892t();
    }
}
