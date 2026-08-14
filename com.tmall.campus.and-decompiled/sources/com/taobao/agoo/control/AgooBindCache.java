package com.taobao.agoo.control;

import android.content.Context;
import android.text.TextUtils;
import com.taobao.accs.asp.APreferencesManager;
import com.taobao.accs.client.ClientManager;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.Utils;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class AgooBindCache {
    public long agooLastFlushTime;
    public ConcurrentMap<String, Integer> mAgooBindStatus = new ConcurrentHashMap();
    public String mAgooBindedAlias;
    public Context mContext;

    public AgooBindCache(Context context) {
        if (context == null) {
            throw new RuntimeException("Context is null!!");
        }
        this.mContext = context.getApplicationContext();
    }

    public void onAgooRegister(String str) {
        Integer num = this.mAgooBindStatus.get(str);
        if (num == null || num.intValue() != 2) {
            this.mAgooBindStatus.put(str, 2);
            ClientManager.saveClients(this.mContext, Utils.SP_AGOO_BIND_FILE_NAME, this.agooLastFlushTime, this.mAgooBindStatus);
        }
    }

    public boolean isAgooRegistered(String str) {
        if (this.mAgooBindStatus.isEmpty()) {
            restoreAgooClients();
        }
        Integer num = this.mAgooBindStatus.get(str);
        ALog.m78457i("AgooBindCache", "isAgooRegistered", "packageName", str, "appStatus", num, "agooBindStatus", this.mAgooBindStatus);
        return (UtilityImpl.utdidChanged("Agoo_AppStore", this.mContext) || num == null || num.intValue() != 2) ? false : true;
    }

    public void onAgooAliasBind(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mAgooBindedAlias = str;
    }

    public void onAgooAliasUnBind() {
        this.mAgooBindedAlias = null;
    }

    public boolean isAgooAliasBinded(String str) {
        String str2 = this.mAgooBindedAlias;
        return str2 != null && str2.equals(str);
    }

    public final void restoreAgooClients() {
        try {
            String string = APreferencesManager.getSharedPreferences(this.mContext, Utils.SP_AGOO_BIND_FILE_NAME, 0).getString("bind_status", null);
            if (TextUtils.isEmpty(string)) {
                ALog.m78460w("AgooBindCache", "restoreAgooClients packs null return", new Object[0]);
                return;
            }
            JSONArray jSONArray = new JSONArray(string);
            this.agooLastFlushTime = jSONArray.getLong(0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.agooLastFlushTime;
            if (jCurrentTimeMillis < 86400000 + j) {
                for (int i = 1; i < jSONArray.length(); i++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    this.mAgooBindStatus.put(jSONObject.getString("p"), Integer.valueOf(jSONObject.getInt("s")));
                }
                ALog.m78457i("AgooBindCache", "restoreAgooClients", "mAgooBindStatus", this.mAgooBindStatus);
                return;
            }
            ALog.m78457i("AgooBindCache", "restoreAgooClients expired", "agooLastFlushTime", Long.valueOf(j));
            this.agooLastFlushTime = 0L;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
