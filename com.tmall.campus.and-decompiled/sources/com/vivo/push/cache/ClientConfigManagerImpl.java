package com.vivo.push.cache;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.model.C24054a;
import com.vivo.push.util.C24077o;
import com.vivo.push.util.ContextDelegate;
import java.util.HashSet;
import java.util.Set;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes8.dex */
public class ClientConfigManagerImpl implements InterfaceC24041d {
    private static final String TAG = "ClientConfigManager";
    private static volatile ClientConfigManagerImpl sClientConfigManagerImpl;
    private C24038a mAppConfigSettings;
    private Context mContext;
    private C24042e mPushConfigSettings;

    public Set<String> getBlackEventList() {
        return null;
    }

    private ClientConfigManagerImpl(Context context) {
        this.mContext = ContextDelegate.getContext(context);
        this.mAppConfigSettings = new C24038a(this.mContext);
        this.mPushConfigSettings = new C24042e(this.mContext);
    }

    public static synchronized ClientConfigManagerImpl getInstance(Context context) {
        try {
            if (sClientConfigManagerImpl == null) {
                sClientConfigManagerImpl = new ClientConfigManagerImpl(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return sClientConfigManagerImpl;
    }

    public boolean isEnablePush() {
        prepareAppConfig();
        C24054a c24054aM83482c = this.mAppConfigSettings.m83482c(this.mContext.getPackageName());
        if (c24054aM83482c != null) {
            return "1".equals(c24054aM83482c.m83551b());
        }
        return true;
    }

    private void prepareAppConfig() {
        C24038a c24038a = this.mAppConfigSettings;
        if (c24038a == null) {
            this.mAppConfigSettings = new C24038a(this.mContext);
        } else {
            c24038a.m83488c();
        }
    }

    public void clearPush() {
        this.mAppConfigSettings.m83489d();
    }

    @Override // com.vivo.push.cache.InterfaceC24041d
    public boolean isInBlackList(long j) {
        String strM83492c = preparePushConfigSettings().m83492c("BL");
        if (!TextUtils.isEmpty(strM83492c)) {
            for (String str : strM83492c.split(SymbolExpUtil.SYMBOL_COMMA)) {
                try {
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                }
                if (!TextUtils.isEmpty(str) && Long.parseLong(str) == j) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getNotifyStyle() {
        try {
            String strM83492c = preparePushConfigSettings().m83492c("DPL");
            if (!TextUtils.isEmpty(strM83492c)) {
                try {
                    return Integer.parseInt(strM83492c);
                } catch (NumberFormatException e) {
                    e.printStackTrace();
                    return 0;
                }
            }
        } catch (NumberFormatException e2) {
            e2.printStackTrace();
        }
        return 0;
    }

    public boolean isCancleBroadcastReceiver() {
        int i;
        String strM83492c = preparePushConfigSettings().m83492c("PSM");
        if (TextUtils.isEmpty(strM83492c)) {
            i = 0;
        } else {
            try {
                i = Integer.parseInt(strM83492c);
            } catch (NumberFormatException e) {
                e.printStackTrace();
                i = 0;
            }
        }
        return (i & 4) != 0;
    }

    private C24042e preparePushConfigSettings() {
        C24042e c24042e = this.mPushConfigSettings;
        if (c24042e == null) {
            this.mPushConfigSettings = new C24042e(this.mContext);
        } else {
            c24042e.m83488c();
        }
        return this.mPushConfigSettings;
    }

    public String getSuitTag() {
        return preparePushConfigSettings().m83492c("CSPT");
    }

    public boolean isDebug() {
        this.mAppConfigSettings.m83488c();
        return C24038a.m83477a(this.mAppConfigSettings.m83480b());
    }

    public boolean isDebug(int i) {
        return C24038a.m83477a(i);
    }

    public String getValueByKey(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        this.mPushConfigSettings.m83488c();
        return this.mPushConfigSettings.m83492c(str);
    }

    public Set<Long> getWhiteLogList() {
        HashSet hashSet = new HashSet();
        String valueByKey = getValueByKey("WLL");
        if (!TextUtils.isEmpty(valueByKey)) {
            for (String str : valueByKey.split(SymbolExpUtil.SYMBOL_COMMA)) {
                try {
                    hashSet.add(Long.valueOf(Long.parseLong(str)));
                } catch (Exception unused) {
                }
            }
        }
        C24077o.m83645d(TAG, " initWhiteLogList ".concat(String.valueOf(hashSet)));
        return hashSet;
    }
}
