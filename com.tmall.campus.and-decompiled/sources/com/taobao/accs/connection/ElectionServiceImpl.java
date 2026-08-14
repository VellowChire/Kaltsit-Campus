package com.taobao.accs.connection;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.base.IBaseService;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.net.BaseConnection;
import com.taobao.accs.net.InAppConnection;
import com.taobao.accs.net.SpdyConnection;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.OrangeAdapter;
import com.taobao.accs.utl.UtilityImpl;
import com.taobao.accs.utl.Utils;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.util.SymbolExpUtil;

/* JADX INFO: loaded from: classes6.dex */
public abstract class ElectionServiceImpl implements IBaseService {
    private static final String TAG = "ElectionServiceImpl";
    private Service mBaseService;
    private Context mContext;
    protected static ConcurrentHashMap<String, BaseConnection> mConnections = new ConcurrentHashMap<>(2);
    private static AtomicBoolean isInit = new AtomicBoolean();

    @Override // com.taobao.accs.base.IBaseService
    public IBinder onBind(Intent intent) {
        return null;
    }

    public abstract int onHostStartCommand(Intent intent, int i, int i2);

    @Override // com.taobao.accs.base.IBaseService
    public boolean onUnbind(Intent intent) {
        return false;
    }

    public abstract void onVotedHost();

    public ElectionServiceImpl(Service service) {
        this.mBaseService = service;
        this.mContext = service.getApplicationContext();
    }

    @Override // com.taobao.accs.base.IBaseService
    public void onCreate() {
        ALog.m78457i(TAG, "onCreate,", "sdkVersion", 221);
    }

    @Override // com.taobao.accs.base.IBaseService
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            return 2;
        }
        String action = intent.getAction();
        ALog.m78457i(TAG, "onStartCommand begin", "action", action);
        if (TextUtils.equals(action, Constants.ACTION_START_SERVICE)) {
            handleStartCommand(intent);
        }
        return onHostStartCommand(intent, i, i2);
    }

    @Override // com.taobao.accs.base.IBaseService
    public void onDestroy() {
        ALog.m78456e(TAG, "Service onDestroy", new Object[0]);
        this.mContext = null;
        this.mBaseService = null;
    }

    private void handleStartCommand(Intent intent) {
        try {
            String stringExtra = intent.getStringExtra("packageName");
            String stringExtra2 = intent.getStringExtra("appKey");
            String stringExtra3 = intent.getStringExtra("ttid");
            String stringExtra4 = intent.getStringExtra("app_sercet");
            String stringExtra5 = intent.getStringExtra(Constants.KEY_CONFIG_TAG);
            boolean booleanExtra = intent.getBooleanExtra("start", false);
            int intExtra = intent.getIntExtra(Constants.KEY_MODE, 0);
            ALog.m78457i(TAG, "handleStartCommand", Constants.KEY_CONFIG_TAG, stringExtra5, "appkey", stringExtra2, "appSecret", stringExtra4, "ttid", stringExtra3, "pkg", stringExtra);
            if (TextUtils.isEmpty(stringExtra) || TextUtils.isEmpty(stringExtra2) || !stringExtra.equals(this.mContext.getPackageName())) {
                return;
            }
            Utils.setMode(this.mContext, intExtra);
            BaseConnection connection = getConnection(this.mContext, stringExtra5, booleanExtra, -1);
            if (connection != null) {
                connection.mTtid = stringExtra3;
            } else {
                ALog.m78456e(TAG, "handleStartCommand start action, no connection", Constants.KEY_CONFIG_TAG, stringExtra5);
            }
            UtilityImpl.saveAppKey(this.mContext, stringExtra2);
        } catch (Throwable th) {
            ALog.m78455e(TAG, "handleStartCommand", th, new Object[0]);
        }
    }

    public static BaseConnection getConnection(final Context context, String str, boolean z, int i, int i2) {
        AccsClientConfig configByTag;
        if (!isInit.getAndSet(true) && ConnectionServiceManager.getInstance().isAllWeather()) {
            ThreadPoolExecutorFactory.execute(new Runnable() { // from class: com.taobao.accs.connection.ElectionServiceImpl.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        ALog.preTag = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).getString(Constants.KEY_LOG_TAG, ALog.preTag);
                        ALog.m78456e(ElectionServiceImpl.TAG, "add preTag", new Object[0]);
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            });
        }
        BaseConnection spdyConnection = null;
        try {
        } catch (Throwable th) {
            ALog.m78455e(TAG, "getConnection", th, new Object[0]);
        }
        if (TextUtils.isEmpty(str)) {
            ALog.m78460w(TAG, "getConnection configTag null or env invalid", "conns.size", Integer.valueOf(mConnections.size()));
            if (mConnections.size() > 0) {
                return mConnections.elements().nextElement();
            }
            return null;
        }
        ALog.m78457i(TAG, "getConnection", Constants.KEY_CONFIG_TAG, str, "start", Boolean.valueOf(z));
        if (!OrangeAdapter.isChannelModeEnable() && (configByTag = AccsClientConfig.getConfigByTag(str)) != null && configByTag.getDisableChannel()) {
            ALog.m78456e(TAG, "getConnection channel disabled!", Constants.KEY_CONFIG_TAG, str);
            return null;
        }
        int mode = Utils.getMode(context);
        String str2 = str + "|" + mode;
        synchronized (ElectionServiceImpl.class) {
            try {
                BaseConnection baseConnection = mConnections.get(str2);
                if (baseConnection == null) {
                    try {
                        ALog.m78456e(TAG, "new app connection", "key", str2);
                        AccsClientConfig.mEnv = mode;
                        if (OrangeAdapter.isChannelModeEnable()) {
                            spdyConnection = new InAppConnection(context, 1, str, i2);
                        } else {
                            spdyConnection = new SpdyConnection(context, 0, str);
                        }
                        mConnections.put(str2, spdyConnection);
                    } catch (Throwable th2) {
                        th = th2;
                        throw th;
                    }
                } else {
                    spdyConnection = baseConnection;
                }
                if (z) {
                    spdyConnection.start();
                }
                return spdyConnection;
            } catch (Throwable th3) {
                th = th3;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static BaseConnection getConnection(Context context, String str, boolean z, int i) {
        boolean zIsForeground = UtilityImpl.isForeground(context);
        ?? r0 = zIsForeground;
        if (zIsForeground) {
            r0 = zIsForeground;
            if (UtilityImpl.isChannelProcess(context)) {
                r0 = zIsForeground;
                if (!UtilityImpl.isMainProcessAlive(context)) {
                    r0 = 0;
                }
            }
        }
        return getConnection(context, str, z, i, r0);
    }

    public static synchronized void resetAllConnections(Context context) {
        try {
            try {
                HashSet hashSet = new HashSet();
                for (Map.Entry<String, BaseConnection> entry : mConnections.entrySet()) {
                    hashSet.add(entry.getKey().split(SymbolExpUtil.SYMBOL_VERTICALBAR)[0]);
                    entry.getValue().shutdown();
                }
                mConnections.clear();
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    getConnection(context, (String) it.next(), false, 0).start();
                }
            } catch (Exception e) {
                ALog.m78455e(TAG, "resetAllConnections", e, new Object[0]);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
