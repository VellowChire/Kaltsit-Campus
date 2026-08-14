package android.taobao.windvane.jsbridge.api;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.provider.ContactsContract;
import android.taobao.windvane.config.WVCommonConfig;
import android.taobao.windvane.jsbridge.WVApiPlugin;
import android.taobao.windvane.jsbridge.WVCallBackContext;
import android.taobao.windvane.jsbridge.WVDeniedRunnable;
import android.taobao.windvane.jsbridge.WVResult;
import android.taobao.windvane.runtimepermission.PermissionProposer;
import android.taobao.windvane.service.WVEventService;
import android.taobao.windvane.thread.WVThreadPool;
import android.taobao.windvane.util.TaoLog;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.alibaba.fastjson.JSON;
import com.taobao.android.weex_framework.util.AtomString;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class WVContacts extends WVApiPlugin {
    public static final String[] PHONES_PROJECTION = {"display_name", "data1"};
    public WVCallBackContext mCallback = null;

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x009b -> B:49:0x00a3). Please report as a decompilation issue!!! */
    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public boolean execute(String str, final String str2, final WVCallBackContext wVCallBackContext) {
        Boolean bool;
        if ("choose".equals(str)) {
            try {
                bool = JSON.parseObject(str2).getBoolean("requestPermission");
            } catch (Exception unused) {
                bool = null;
            }
            if (bool == null || bool.equals(Boolean.TRUE)) {
                requestPermissionAndRun(wVCallBackContext, new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVContacts.1
                    @Override // java.lang.Runnable
                    public void run() {
                        WVContacts.this.choose(wVCallBackContext, 4003);
                    }
                });
            } else {
                choose(wVCallBackContext, 4004);
            }
        } else if (AtomString.ATOM_EXT_find.equals(str)) {
            requestPermissionAndRun(wVCallBackContext, new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVContacts.2
                @Override // java.lang.Runnable
                public void run() throws Throwable {
                    WVContacts.this.find(str2, wVCallBackContext);
                }
            });
        } else {
            if (!"authStatus".equals(str)) {
                return false;
            }
            try {
            } catch (JSONException unused2) {
                TaoLog.m19e("WVContacts", "authStatus when parse params to JSON error, params=" + str2);
            }
            if (!new JSONObject(str2).optBoolean("autoAskAuth", true)) {
                authStatus(wVCallBackContext);
            } else {
                try {
                    Runnable runnable = new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVContacts.3
                        @Override // java.lang.Runnable
                        public void run() {
                            WVContacts.this.authStatus(wVCallBackContext);
                        }
                    };
                    if (WVCommonConfig.commonConfig.authContact && Build.VERSION.SDK_INT >= 27 && ContextCompat.checkSelfPermission(this.mContext, "android.permission.READ_CONTACTS") == 0) {
                        authStatus(wVCallBackContext);
                    } else {
                        requestPermissionAndRun(wVCallBackContext, runnable, runnable);
                    }
                } catch (Exception e) {
                    TaoLog.m19e("WVContacts", "authStatus :");
                    e.printStackTrace();
                }
            }
            WVEventService.getInstance().onEvent(3014);
            return true;
        }
        WVEventService.getInstance().onEvent(3014);
        return true;
    }

    public final void requestPermissionAndRun(WVCallBackContext wVCallBackContext, Runnable runnable) {
        requestPermissionAndRun(wVCallBackContext, runnable, new WVDeniedRunnable(wVCallBackContext, "NO_PERMISSION"));
    }

    public final void requestPermissionAndRun(WVCallBackContext wVCallBackContext, final Runnable runnable, Runnable runnable2) {
        PermissionProposer.PermissionRequestTask taskOnPermissionDenied = PermissionProposer.buildPermissionTask(this.mContext, new String[]{"android.permission.READ_CONTACTS"}).setTaskOnPermissionGranted(new Runnable() { // from class: android.taobao.windvane.jsbridge.api.WVContacts.4
            @Override // java.lang.Runnable
            public void run() {
                WVThreadPool.getInstance().execute(runnable);
            }
        }).setTaskOnPermissionDenied(runnable2);
        WVCommonConfig.getInstance();
        if (WVCommonConfig.commonConfig.enableContactPermissionExplain) {
            taskOnPermissionDenied.setTitleStr("“淘宝”想要访问你的通讯录").setRationalStr("方便发现更多通讯录好友，与好友分享、互动、参与活动、购买宝贝和充值话费");
        }
        taskOnPermissionDenied.execute();
    }

    public final void choose(WVCallBackContext wVCallBackContext, int i) {
        this.mCallback = wVCallBackContext;
        Intent intent = new Intent("android.intent.action.PICK", ContactsContract.CommonDataKinds.Phone.CONTENT_URI);
        Context context = this.mContext;
        if (context instanceof Activity) {
            try {
                ((Activity) context).startActivityForResult(intent, i);
            } catch (Exception e) {
                TaoLog.m19e("WVContacts", "open pick activity fail, " + e.getMessage());
                wVCallBackContext.error();
            }
        }
    }

    public final void find(String str, WVCallBackContext wVCallBackContext) throws Throwable {
        String strOptString;
        String strOptString2;
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject(AtomString.ATOM_EXT_filter);
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("name");
                try {
                    strOptString2 = jSONObjectOptJSONObject.optString("phone");
                } catch (JSONException unused) {
                    TaoLog.m19e("WVContacts", "find contacts when parse params to JSON error, params=" + str);
                    strOptString2 = null;
                }
            } else {
                strOptString2 = null;
                strOptString = null;
            }
        } catch (JSONException unused2) {
            strOptString = null;
        }
        List<ContactInfo> phoneContacts = getPhoneContacts(null, strOptString, strOptString2);
        if (phoneContacts == null) {
            TaoLog.m25w("WVContacts", "find contacts failed");
            wVCallBackContext.error(new WVResult());
            return;
        }
        WVResult wVResult = new WVResult();
        JSONArray jSONArray = new JSONArray();
        try {
            for (ContactInfo contactInfo : phoneContacts) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("name", contactInfo.name);
                jSONObject.put("phone", contactInfo.number);
                jSONArray.put(jSONObject);
            }
        } catch (JSONException e) {
            TaoLog.m19e("WVContacts", "put contacts error, " + e.getMessage());
        }
        wVResult.addData("contacts", jSONArray);
        wVCallBackContext.success(wVResult);
    }

    public final void authStatus(final WVCallBackContext wVCallBackContext) {
        new AsyncTask<Void, Integer, Void>() { // from class: android.taobao.windvane.jsbridge.api.WVContacts.5
            @Override // android.os.AsyncTask
            public Void doInBackground(Void... voidArr) {
                Cursor cursorQuery;
                WVResult wVResult = new WVResult();
                try {
                    cursorQuery = ((WVApiPlugin) WVContacts.this).mContext.getContentResolver().query(Uri.parse("content://com.android.contacts/contacts"), new String[]{"_id"}, null, null, null);
                } catch (Exception unused) {
                    cursorQuery = null;
                }
                if (cursorQuery == null) {
                    wVResult.addData("isAuthed", "0");
                } else {
                    wVResult.addData("isAuthed", "1");
                }
                wVCallBackContext.success(wVResult);
                if (cursorQuery != null) {
                    try {
                        cursorQuery.close();
                    } catch (Exception unused2) {
                    }
                }
                return null;
            }
        }.execute(new Void[0]);
    }

    @Override // android.taobao.windvane.jsbridge.WVApiPlugin
    public void onActivityResult(int i, int i2, Intent intent) throws Throwable {
        Uri data;
        WVCallBackContext wVCallBackContext = this.mCallback;
        Cursor cursor = null;
        if (i != 4004 || wVCallBackContext == null) {
            if (i != 4003 || wVCallBackContext == null) {
                return;
            }
            if (i2 == -1) {
                if (intent == null || (data = intent.getData()) == null) {
                    TaoLog.m25w("WVContacts", "contact data is null");
                    return;
                }
                String lastPathSegment = data.getLastPathSegment();
                if (!TextUtils.isEmpty(lastPathSegment)) {
                    List<ContactInfo> phoneContacts = getPhoneContacts(lastPathSegment, null, null);
                    if (phoneContacts == null || phoneContacts.isEmpty()) {
                        TaoLog.m25w("WVContacts", "contact result is empty");
                        this.mCallback.error(new WVResult());
                        return;
                    }
                    ContactInfo contactInfo = phoneContacts.get(0);
                    if (!TextUtils.isEmpty(contactInfo.number)) {
                        WVResult wVResult = new WVResult();
                        wVResult.addData("name", contactInfo.name);
                        wVResult.addData("phone", contactInfo.number);
                        this.mCallback.success(wVResult);
                        return;
                    }
                }
            }
            if (TaoLog.getLogStatus()) {
                TaoLog.m17d("WVContacts", "choose contact failed");
            }
            this.mCallback.error(new WVResult());
            return;
        }
        if (i2 == -1 && intent != null) {
            try {
                Cursor cursorQuery = this.mContext.getContentResolver().query(intent.getData(), null, null, null, null);
                if (cursorQuery != null && cursorQuery.getCount() > 0) {
                    cursorQuery.moveToFirst();
                    String string = cursorQuery.getString(cursorQuery.getColumnIndex("data1"));
                    String string2 = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                    WVResult wVResult2 = new WVResult();
                    wVResult2.addData("name", string2);
                    wVResult2.addData("phone", string);
                    wVCallBackContext.success(wVResult2);
                    return;
                }
                wVCallBackContext.error(new WVResult("HY_NO_PERMISSION"));
                return;
            } catch (Exception e) {
                if (0 != 0) {
                    try {
                        cursor.close();
                    } catch (Exception unused) {
                    }
                }
                WVResult wVResult3 = new WVResult();
                wVResult3.addData("msg", "exception: " + e.getMessage());
                wVCallBackContext.error(wVResult3);
                return;
            }
        }
        WVResult wVResult4 = new WVResult();
        wVResult4.addData("msg", "denied by the user");
        wVCallBackContext.error(wVResult4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0184 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List<ContactInfo> getPhoneContacts(String str, String str2, String str3) throws Throwable {
        Cursor cursorQuery;
        String[] strArr;
        String str4;
        String[] strArr2;
        if (TaoLog.getLogStatus()) {
            TaoLog.m17d("WVContacts", "contactId: " + str + " filterName: " + str2 + " filterNumber: " + str3);
        }
        ArrayList arrayList = new ArrayList();
        ?? r6 = 0;
        ?? r62 = 0;
        try {
            try {
                if (!TextUtils.isEmpty(str)) {
                    str4 = "_id= ?";
                    strArr2 = new String[]{str};
                } else if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                    if (TextUtils.isEmpty(str2)) {
                        strArr = new String[]{"%" + str3 + "%"};
                        str4 = "data1 like ?";
                    } else {
                        strArr = new String[]{"%" + str2 + "%"};
                        str4 = "display_name like ?";
                    }
                    strArr2 = strArr;
                } else {
                    str4 = "display_name like ? AND data1 like ?";
                    strArr2 = new String[]{"%" + str2 + "%", "%" + str3 + "%"};
                }
                cursorQuery = this.mContext.getContentResolver().query(ContactsContract.CommonDataKinds.Phone.CONTENT_URI, PHONES_PROJECTION, str4, strArr2, null);
                try {
                    if (cursorQuery == null) {
                        Log.w("WVContacts", "cursor is null.");
                        if (cursorQuery != null) {
                            try {
                                cursorQuery.close();
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                        return null;
                    }
                    Log.d("WVContacts", "find contacts record " + cursorQuery.getCount());
                    while (cursorQuery.moveToNext()) {
                        String string = cursorQuery.getString(0);
                        String string2 = cursorQuery.getString(1);
                        if (!TextUtils.isEmpty(string) || !TextUtils.isEmpty(string2)) {
                            ContactInfo contactInfo = new ContactInfo();
                            contactInfo.name = string;
                            contactInfo.number = string2;
                            arrayList.add(contactInfo);
                        }
                        Log.d("WVContacts", "displayName: " + string + " phoneNumber: " + string2);
                    }
                    try {
                        cursorQuery.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return arrayList;
                } catch (Exception e3) {
                    e = e3;
                    TaoLog.m19e("WVContacts", "query phone error, " + e.getMessage());
                    if (cursorQuery != null) {
                        try {
                            cursorQuery.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                r6 = str3;
                Throwable th2 = th;
                if (r6 != 0) {
                    throw th2;
                }
                try {
                    r6.close();
                    throw th2;
                } catch (Exception e5) {
                    e5.printStackTrace();
                    throw th2;
                }
            }
        } catch (Exception e6) {
            e = e6;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            Throwable th22 = th;
            if (r6 != 0) {
            }
        }
    }

    public class ContactInfo {
        public String name;
        public String number;

        public ContactInfo() {
        }
    }
}
