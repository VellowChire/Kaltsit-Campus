package com.taobao.android.abilitykit.ability;

import com.alibaba.fastjson.JSONObject;
import com.taobao.android.abilitykit.AKAbilityExecuteResult;
import com.taobao.android.abilitykit.AKAbilityFinishedResult;
import com.taobao.android.abilitykit.AKAbilityRuntimeContext;
import com.taobao.android.abilitykit.AKIAbilityCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class AbilityMsgCenter {
    public static final String KEY_ACTION = "action";
    static final String TAG_ON_RECEIVE = "onReceive";
    Map<String, HashSet<MsgReceiver>> mMap = new HashMap();

    public static class MsgReceiver {
        public AKIAbilityCallback callback;
        public boolean receiveOnce;
        public AKAbilityRuntimeContext runtimeContext;

        public MsgReceiver(AKIAbilityCallback aKIAbilityCallback, AKAbilityRuntimeContext aKAbilityRuntimeContext, boolean z) {
            this.callback = aKIAbilityCallback;
            this.runtimeContext = aKAbilityRuntimeContext;
            this.receiveOnce = z;
        }
    }

    public static abstract class NativeReceiver {
        String mAction;
        MsgReceiver mMsgReceiver = new MsgReceiver(new AKIAbilityCallback() { // from class: com.taobao.android.abilitykit.ability.AbilityMsgCenter.NativeReceiver.1
            @Override // com.taobao.android.abilitykit.AKIAbilityCallback
            public void callback(String str, AKAbilityExecuteResult aKAbilityExecuteResult) {
                if (AbilityMsgCenter.TAG_ON_RECEIVE.equals(str)) {
                    NativeReceiver.this.onReceive(aKAbilityExecuteResult.getResult() instanceof JSONObject ? (JSONObject) aKAbilityExecuteResult.getResult() : null);
                }
            }
        }, null, false);

        public abstract void onReceive(JSONObject jSONObject);

        public NativeReceiver(String str) {
            this.mAction = str;
        }
    }

    public void registerReceiver(String str, MsgReceiver msgReceiver) {
        if (str == null || msgReceiver == null) {
            return;
        }
        HashSet<MsgReceiver> hashSet = this.mMap.get(str);
        if (hashSet == null) {
            hashSet = new HashSet<>();
            this.mMap.put(str, hashSet);
        }
        hashSet.add(msgReceiver);
    }

    public void unregisterReceiver(String str) {
        if (str == null) {
            return;
        }
        this.mMap.remove(str);
    }

    public void registerNativeReceiver(NativeReceiver nativeReceiver) {
        String str;
        MsgReceiver msgReceiver = nativeReceiver.mMsgReceiver;
        if (msgReceiver == null || (str = nativeReceiver.mAction) == null) {
            return;
        }
        registerReceiver(str, msgReceiver);
    }

    public void unregisterNativeReceiver(NativeReceiver nativeReceiver) {
        String str;
        if (nativeReceiver == null || (str = nativeReceiver.mAction) == null || nativeReceiver.mMsgReceiver == null || this.mMap.get(str) == null) {
            return;
        }
        this.mMap.get(nativeReceiver.mAction).remove(nativeReceiver.mMsgReceiver);
    }

    public void sendMessage(String str, JSONObject jSONObject) {
        if (str == null || !this.mMap.containsKey(str)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet<MsgReceiver> hashSet = this.mMap.get(str);
        if (hashSet != null && !hashSet.isEmpty()) {
            for (MsgReceiver msgReceiver : hashSet) {
                if (msgReceiver.receiveOnce) {
                    arrayList.add(msgReceiver);
                }
                msgReceiver.callback.callback(TAG_ON_RECEIVE, new AKAbilityFinishedResult(jSONObject));
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.remove((MsgReceiver) it.next());
        }
    }
}
