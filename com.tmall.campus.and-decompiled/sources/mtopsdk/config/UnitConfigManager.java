package mtopsdk.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import mtopsdk.common.util.SymbolExpUtil;
import mtopsdk.mtop.global.SwitchConfig;

/* JADX INFO: loaded from: classes8.dex */
public class UnitConfigManager {
    private static final String SP_NAME = "MtopUnitConfig";
    private static final String TAG = "mtopsdk.UnitConfigManager";
    private SharedPreferences mPreferences;

    private UnitConfigManager() {
    }

    public static class InstanceHolder {
        private static final UnitConfigManager INSTANCE = new UnitConfigManager();

        private InstanceHolder() {
        }
    }

    public static UnitConfigManager getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public void initConfig(Context context) {
        if (context == null) {
            return;
        }
        this.mPreferences = context.getSharedPreferences(SP_NAME, 0);
    }

    public void storeConfig(String str, String str2) {
        if (TextUtils.isEmpty(str) || this.mPreferences == null || SwitchConfig.getInstance().getUnitCalibrationTTL() <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.mPreferences.edit().putString(str, str2 + SymbolExpUtil.SYMBOL_COMMA + jCurrentTimeMillis).apply();
    }

    public String getUnit(String str) {
        String[] strArrSplit;
        if (!TextUtils.isEmpty(str) && this.mPreferences != null) {
            long unitCalibrationTTL = SwitchConfig.getInstance().getUnitCalibrationTTL();
            if (unitCalibrationTTL <= 0) {
                return null;
            }
            String string = this.mPreferences.getString(str, null);
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(SymbolExpUtil.SYMBOL_COMMA)) != null && strArrSplit.length == 2) {
                String str2 = strArrSplit[0];
                if (System.currentTimeMillis() < Long.parseLong(strArrSplit[1]) + unitCalibrationTTL) {
                    return str2;
                }
                this.mPreferences.edit().remove(str).apply();
            }
        }
        return null;
    }
}
