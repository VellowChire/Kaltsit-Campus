package com.kwad.components.p890ad.reward.retryReward;

import android.content.SharedPreferences;
import com.kwad.sdk.core.p1100a.C14537c;
import com.kwad.sdk.core.p1107d.C14994c;
import com.kwad.sdk.core.response.helper.C15132a;
import com.kwad.sdk.core.response.helper.C15136e;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.service.p1169a.InterfaceC15528f;
import com.kwad.sdk.utils.AbstractRunnableC15583bi;
import com.kwad.sdk.utils.C15553ah;
import com.kwad.sdk.utils.C15554ai;
import com.kwad.sdk.utils.C15591bq;
import com.kwad.sdk.utils.C15600bz;
import com.kwad.sdk.utils.C15621i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C13457d {

    /* JADX INFO: renamed from: BB */
    private final Map<String, C13459f> f57666BB = new HashMap();

    /* JADX INFO: renamed from: BC */
    private final ArrayList<String> f57667BC = new ArrayList<>();
    private final Object lock = new Object();

    /* JADX INFO: renamed from: com.kwad.components.ad.reward.retryReward.d$a */
    public static class a {

        /* JADX INFO: renamed from: BG */
        private static final C13457d f57672BG = new C13457d();
    }

    /* JADX INFO: renamed from: kF */
    public static C13457d m62142kF() {
        return a.f57672BG;
    }

    /* JADX INFO: renamed from: kG */
    public final void m62145kG() {
        if (C15600bz.m71285aE(((InterfaceC15528f) ServiceProvider.get(InterfaceC15528f.class)).getApiVersion(), "4.9.20.1")) {
            C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.retryReward.d.1
                @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
                public final void doTask() {
                    SharedPreferences sharedPreferencesM71207if;
                    try {
                        synchronized (C13457d.this.lock) {
                            try {
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                Map<String, ?> mapM70952hO = C15554ai.m70952hO("ksadsdk_reward_task_cache");
                                C14994c.m68247d("RewardRetryTaskCacheManager", "initRewardTaskAsync map cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                                boolean zM70863hN = C15553ah.m70863hN("ksadsdk_reward_task_cache");
                                if (mapM70952hO != null && !mapM70952hO.isEmpty()) {
                                    for (Map.Entry<String, ?> entry : mapM70952hO.entrySet()) {
                                        if (entry != null) {
                                            Object value = entry.getValue();
                                            if (value instanceof String) {
                                                String strDecodeKsSdk = (String) value;
                                                if (C14537c.isEncodeKsSdk(strDecodeKsSdk)) {
                                                    strDecodeKsSdk = C14537c.decodeKsSdk(strDecodeKsSdk);
                                                }
                                                if (!strDecodeKsSdk.trim().isEmpty()) {
                                                    JSONObject jSONObject = new JSONObject(strDecodeKsSdk);
                                                    C13459f c13459f = new C13459f();
                                                    c13459f.parseJson(jSONObject);
                                                    C14994c.m68247d("RewardRetryTaskCacheManager", "json parse " + entry.getKey() + C15132a.m68794aD(C15136e.m69168eO(c13459f.mAdTemplate)) + " cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                                                    if (c13459f.f57675BO * 1000 > jCurrentTimeMillis - c13459f.f57676BP) {
                                                        C13457d.this.f57666BB.put(entry.getKey(), c13459f);
                                                    } else {
                                                        if (zM70863hN) {
                                                            C13457d.this.f57667BC.add(entry.getKey());
                                                        } else {
                                                            C15554ai.m70918az("ksadsdk_reward_task_cache", entry.getKey());
                                                        }
                                                        C14994c.m68247d("RewardRetryTaskCacheManager", "remove task: " + entry.getKey() + C15132a.m68794aD(C15136e.m69168eO(c13459f.mAdTemplate)) + " out time: " + ((jCurrentTimeMillis - c13459f.f57676BP) - (c13459f.f57675BO * 1000)));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                    if (zM70863hN && (sharedPreferencesM71207if = C15591bq.m71207if("ksadsdk_reward_task_cache")) != null) {
                                        SharedPreferences.Editor editorEdit = sharedPreferencesM71207if.edit();
                                        Iterator it = C13457d.this.f57667BC.iterator();
                                        while (it.hasNext()) {
                                            editorEdit.remove((String) it.next());
                                        }
                                        editorEdit.apply();
                                    }
                                }
                                C14994c.m68247d("RewardRetryTaskCacheManager", " all items: " + C13457d.this.f57666BB.size() + " cost time: " + (System.currentTimeMillis() - jCurrentTimeMillis));
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        ServiceProvider.reportSdkCaughtException(th2);
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m62144a(final String str, final C13459f c13459f) {
        if (this.f57666BB.containsKey(str)) {
            C14994c.m68247d("RewardRetryTaskCacheManager", "addTask key: " + str + C15132a.m68794aD(C15136e.m69168eO(c13459f.mAdTemplate)) + " already exist");
            return;
        }
        this.f57666BB.put(str, c13459f);
        C15621i.execute(new AbstractRunnableC15583bi() { // from class: com.kwad.components.ad.reward.retryReward.d.2
            @Override // com.kwad.sdk.utils.AbstractRunnableC15583bi
            public final void doTask() {
                synchronized (C13457d.this.lock) {
                    C15554ai.m70917ay(str, c13459f.toJson().toString());
                    C14994c.m68247d("RewardRetryTaskCacheManager", "addTask key: " + str + C15132a.m68794aD(C15136e.m69168eO(c13459f.mAdTemplate)) + " save success");
                }
            }
        });
    }

    /* JADX INFO: renamed from: Z */
    public final C13459f m62143Z(String str) {
        return this.f57666BB.get(str);
    }
}
