package com.heytap.msp.push;

import android.content.Context;
import com.heytap.mcssdk.C12355d;
import com.heytap.msp.push.callback.ICallBackResultService;
import com.heytap.msp.push.mode.MessageStat;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class HeytapPushManager {
    public static final String EVENT_ID_APP_BLACK_LIST = "app_black_list";
    public static final String EVENT_ID_PUSH_ADD_MESSAGE_NO_DISTURBING = "add_message_no_disturbing";
    public static final String EVENT_ID_PUSH_ADD_MESSAGE_TOP = "add_message_top";
    public static final String EVENT_ID_PUSH_CLICK = "push_click";
    public static final String EVENT_ID_PUSH_DELETE = "push_delete";
    public static final String EVENT_ID_PUSH_EXCEPTION = "push_exception";
    public static final String EVENT_ID_PUSH_MESSAGE_REPEAT = "message_repeat";
    public static final String EVENT_ID_PUSH_NO_IMSI = "imsi_not_exist";
    public static final String EVENT_ID_PUSH_NO_SHOW = "push_no_show";
    public static final String EVENT_ID_PUSH_REVOKE = "push_revoke";
    public static final String EVENT_ID_PUSH_REVOKE_DELETE = "push_revoke_delete";
    public static final String EVENT_ID_PUSH_SHOW = "push_show";
    public static final String EVENT_ID_READ_MESSAGE = "push_read_message";

    public static void clearNotificationType() {
        clearNotificationType(null);
    }

    public static void clearNotificationType(JSONObject jSONObject) {
        C12355d.m55946k().m55968d(jSONObject);
    }

    public static void clearNotifications() {
        clearNotifications(null);
    }

    public static void clearNotifications(JSONObject jSONObject) {
        C12355d.m55946k().m55968d(jSONObject);
    }

    public static String getMcsPackageName() {
        return C12355d.m55946k().m55973l();
    }

    public static void getNotificationStatus() {
        getNotificationStatus(null);
    }

    public static void getNotificationStatus(JSONObject jSONObject) {
        C12355d.m55946k().m55967c(jSONObject);
    }

    public static ICallBackResultService getPushCallback() {
        return C12355d.m55946k().m55978q();
    }

    public static void getPushStatus() {
        C12355d.m55946k().m55979r();
    }

    public static int getPushVersionCode() {
        return C12355d.m55946k().m55981u();
    }

    public static String getPushVersionName() {
        return C12355d.m55946k().m55980t();
    }

    public static String getReceiveSdkAction() {
        return C12355d.m55946k().m55974m();
    }

    public static void getRegister() {
        getRegister(null);
    }

    public static void getRegister(JSONObject jSONObject) {
        C12355d.m55946k().m55961a(jSONObject);
    }

    public static String getRegisterID() {
        return C12355d.m55946k().m55949a();
    }

    public static String getSDKVersion() {
        return C12355d.m55947s();
    }

    public static void init(Context context, boolean z) {
        C12355d.m55946k().m55948a(context, z);
    }

    public static boolean isSupportPush() {
        return C12355d.m55946k().m55975n();
    }

    public static void openNotificationSettings() {
        openNotificationSettings(null);
    }

    public static void openNotificationSettings(JSONObject jSONObject) {
        C12355d.m55946k().m55969f(jSONObject);
    }

    public static void pausePush() {
        pausePush(null);
    }

    public static void pausePush(JSONObject jSONObject) {
        C12355d.m55946k().m55970g(jSONObject);
    }

    public static void register(Context context, String str, String str2, ICallBackResultService iCallBackResultService) {
        register(context, str, str2, null, iCallBackResultService);
    }

    public static void register(Context context, String str, String str2, JSONObject jSONObject, ICallBackResultService iCallBackResultService) {
        C12355d.m55946k().m55953a(context, str, str2, jSONObject, iCallBackResultService);
    }

    public static void requestNotificationPermission() {
        C12355d.m55946k().m55972j();
    }

    public static void resumePush() {
        resumePush(null);
    }

    public static void resumePush(JSONObject jSONObject) {
        C12355d.m55946k().m55971h(jSONObject);
    }

    public static void setAppKeySecret(String str, String str2) {
        C12355d.m55946k().m55959a(str, str2);
    }

    public static void setNotificationType(int i) {
        setNotificationType(i, null);
    }

    public static void setNotificationType(int i, JSONObject jSONObject) {
        C12355d.m55946k().m55952a(i, jSONObject);
    }

    public static void setPushCallback(ICallBackResultService iCallBackResultService) {
        C12355d.m55946k().m55956a(iCallBackResultService);
    }

    public static void setPushTime(List<Integer> list, int i, int i2, int i3, int i4) {
        setPushTime(list, i, i2, i3, i4, null);
    }

    public static void setPushTime(List<Integer> list, int i, int i2, int i3, int i4, JSONObject jSONObject) {
        C12355d.m55946k().m55960a(list, i, i2, i3, i4, jSONObject);
    }

    public static void setRegisterID(String str) {
        C12355d.m55946k().m55958a(str);
    }

    public static void statisticMessage(Context context, MessageStat messageStat) {
        C12355d.m55944a(context, messageStat);
    }

    public static void statisticMessage(Context context, List<MessageStat> list) {
        C12355d.m55945a(context, list);
    }

    public static void unRegister() {
        unRegister(null);
    }

    public static void unRegister(Context context, String str, String str2, JSONObject jSONObject, ICallBackResultService iCallBackResultService) {
        C12355d.m55946k().m55965b(context, str, str2, jSONObject, iCallBackResultService);
    }

    public static void unRegister(JSONObject jSONObject) {
        C12355d.m55946k().m55966b(jSONObject);
    }
}
