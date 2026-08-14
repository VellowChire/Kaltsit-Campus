package com.taobao.analysis.monitor;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import anet.channel.appmonitor.AppMonitor;
import anet.channel.util.ALog;
import com.taobao.android.weex_framework.common.MUSConstants;
import com.ubixnow.ooooo.oOO000o;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class MultiPathFlowDb {
    public SQLiteDatabase mSQLiteDb;

    public MultiPathFlowDb() {
    }

    public static class Holder {
        public static final MultiPathFlowDb INSTANCE = new MultiPathFlowDb();
    }

    public static MultiPathFlowDb getInstance() {
        return Holder.INSTANCE;
    }

    public void initialize(Context context) {
        SQLiteDatabase writableDatabase = new MultiPathFlowSQLiteOpenHelper(context, "network_analysis_flow_monitor.db").getWritableDatabase();
        this.mSQLiteDb = writableDatabase;
        if (writableDatabase != null) {
            dbStatistic();
        }
    }

    public final void dbStatistic() {
        for (int i = 0; i <= 2; i++) {
            Cursor cursorQuery = this.mSQLiteDb.query("multi_path_flow_task", null, "flowType = ?", new String[]{String.valueOf(i)}, null, null, null);
            if (cursorQuery != null && cursorQuery.getCount() > 0) {
                try {
                    try {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(oOO000o.OooO00o);
                        String str = simpleDateFormat.format(new Date());
                        int columnIndex = cursorQuery.getColumnIndex(MUSConstants.DATE);
                        int columnIndex2 = cursorQuery.getColumnIndex("useFlowSize");
                        int columnIndex3 = cursorQuery.getColumnIndex(AgooConstants.MESSAGE_FLAG);
                        HashMap<String, HashMap<String, Double>> map = new HashMap<>();
                        while (cursorQuery.moveToNext()) {
                            String string = cursorQuery.getString(columnIndex);
                            Calendar calendar = Calendar.getInstance();
                            calendar.setTime(new Date());
                            int i2 = columnIndex;
                            calendar.add(5, -8);
                            if (string.compareTo(simpleDateFormat.format(calendar.getTime())) <= 0 && this.mSQLiteDb.delete("multi_path_flow_task", "date = ?", new String[]{string}) <= 0) {
                                ALog.m357i("falco.MultiPathFlowDb", "delete table flag failed", null, MUSConstants.DATE, string);
                            }
                            if (str.equals(string) || (!str.equals(string) && 1 == cursorQuery.getInt(columnIndex3))) {
                                columnIndex = i2;
                            } else {
                                String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("host"));
                                HashMap<String, Double> map2 = new HashMap<>();
                                boolean z = false;
                                for (String str2 : map.keySet()) {
                                    SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
                                    if (str2.equals(string)) {
                                        map2 = map.get(str2);
                                        map2.put(string2, Double.valueOf(cursorQuery.getDouble(columnIndex2)));
                                        map.put(string, map2);
                                        z = true;
                                    }
                                    simpleDateFormat = simpleDateFormat2;
                                }
                                SimpleDateFormat simpleDateFormat3 = simpleDateFormat;
                                if (!z) {
                                    map2.put(string2, Double.valueOf(cursorQuery.getDouble(columnIndex2)));
                                    map.put(string, map2);
                                }
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(AgooConstants.MESSAGE_FLAG, (Integer) 1);
                                if (this.mSQLiteDb.update("multi_path_flow_task", contentValues, "date = ? and host = ?", new String[]{string, string2}) <= 0 && ALog.isPrintLog(2)) {
                                    ALog.m357i("falco.MultiPathFlowDb", "update table flag failed", null, MUSConstants.DATE, string);
                                }
                                columnIndex = i2;
                                simpleDateFormat = simpleDateFormat3;
                            }
                        }
                        commitUserFlowDistribute(map, i);
                        cursorQuery.close();
                    } catch (Exception e) {
                        ALog.m355e("falco.MultiPathFlowDb", "dbStatistic failed", null, e, new Object[0]);
                        cursorQuery.close();
                    }
                } catch (Throwable th) {
                    cursorQuery.close();
                    throw th;
                }
            }
        }
    }

    public void updateData(double d, String str, int i) {
        ALog.m354d("falco.MultiPathFlowDb", "start update db data", null, new Object[0]);
        String str2 = new SimpleDateFormat(oOO000o.OooO00o).format(new Date());
        Cursor cursorQuery = this.mSQLiteDb.query("multi_path_flow_task", null, "date = ? and host = ? and flowType = ?", new String[]{str2, str, String.valueOf(i)}, null, null, null);
        char c = 1;
        if (cursorQuery != null && cursorQuery.getCount() > 0) {
            try {
                try {
                    int columnIndex = cursorQuery.getColumnIndex(MUSConstants.DATE);
                    int columnIndex2 = cursorQuery.getColumnIndex("useFlowSize");
                    while (cursorQuery.moveToNext()) {
                        if (str2.equals(cursorQuery.getString(columnIndex))) {
                            double d2 = cursorQuery.getDouble(columnIndex2) + d;
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("useFlowSize", Double.valueOf(d2));
                            String[] strArr = new String[3];
                            strArr[0] = str2;
                            strArr[c] = str;
                            strArr[2] = String.valueOf(i);
                            if (this.mSQLiteDb.update("multi_path_flow_task", contentValues, "date = ? and host = ? and flowType = ?", strArr) <= 0 && ALog.isPrintLog(2)) {
                                ALog.m357i("falco.MultiPathFlowDb", "update table failed", null, MUSConstants.DATE, str2);
                            }
                            ALog.m354d("falco.MultiPathFlowDb", "update db data success", null, new Object[0]);
                            c = 1;
                        }
                    }
                } catch (Exception e) {
                    ALog.m355e("falco.MultiPathFlowDb", "no first insert utdid, doOperation failed", null, e, new Object[0]);
                }
                cursorQuery.close();
                return;
            } catch (Throwable th) {
                cursorQuery.close();
                throw th;
            }
        }
        try {
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("flowType", Integer.valueOf(i));
            contentValues2.put(MUSConstants.DATE, str2);
            contentValues2.put("useFlowSize", Double.valueOf(d));
            contentValues2.put("host", str);
            contentValues2.put(AgooConstants.MESSAGE_FLAG, (Integer) 0);
            if (this.mSQLiteDb.insert("multi_path_flow_task", null, contentValues2) == -1 && ALog.isPrintLog(2)) {
                ALog.m357i("falco.MultiPathFlowDb", "insert table failed", null, MUSConstants.DATE, str2);
            }
            ALog.m354d("falco.MultiPathFlowDb", "insert db data success", null, new Object[0]);
        } catch (Exception e2) {
            ALog.m355e("falco.MultiPathFlowDb", "first insert utdid, doOperation failed", null, e2, new Object[0]);
        }
    }

    public final void commitUserFlowDistribute(HashMap<String, HashMap<String, Double>> map, int i) throws JSONException {
        for (String str : map.keySet()) {
            MultiPathFlowStatistic multiPathFlowStatistic = new MultiPathFlowStatistic();
            multiPathFlowStatistic.date = str;
            HashMap<String, Double> map2 = map.get(str);
            JSONObject jSONObject = new JSONObject();
            double d = 0.0d;
            for (String str2 : map2.keySet()) {
                double dDoubleValue = map2.get(str2).doubleValue();
                jSONObject.put(str2, dDoubleValue);
                d += dDoubleValue;
            }
            multiPathFlowStatistic.ipList = jSONObject.toString();
            multiPathFlowStatistic.dayFlowSize = d;
            multiPathFlowStatistic.flowType = i;
            AppMonitor.getInstance().commitStat(multiPathFlowStatistic);
        }
    }
}
