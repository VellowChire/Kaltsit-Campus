package com.byazt.p761xb;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.content.FileProvider;
import com.anythink.core.common.p119f.C4582g;
import com.anythink.core.common.p119f.C4594s;
import com.byazt.evl.C7714t;
import com.byazt.p335du.C7565w;
import com.byazt.p675tg.InterfaceC10114vf;
import com.bykv.p828vk.openvk.api.proto.ValueSet;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.p1574uc.webview.internal.interfaces.IWebViewExtension;
import com.taobao.android.dinamic.DinamicConstant;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: renamed from: com.byazt.xb.t */
/* JADX INFO: loaded from: classes4.dex */
@InterfaceC10114vf(m49241vf = {0, 1, 162, 15})
public final class C10645t implements Function<SparseArray<Object>, Object> {
    public static final int CANCELED = -4;
    public static final int DOWNLOAD_COMPLETE_HANDLE = 11;
    public static final int FAILED = -1;
    public static final int START = 2;
    public static final int SUCCESSED = -3;
    public static final int TYPE_ACTIVE = 1;
    public static final int TYPE_COMPLETE = 3;
    public static final int TYPE_PREPARE = 4;
    public static final int TYPE_WAITING = 2;

    /* JADX INFO: renamed from: vf */
    public static volatile C10645t f48490vf;

    /* JADX INFO: renamed from: a */
    public final Context f48491a;

    /* JADX INFO: renamed from: t */
    public Function<SparseArray<Object>, Object> f48492t;

    private C10645t(Context context) {
        this.f48491a = context;
    }

    public static C10645t getInstance() {
        return f48490vf;
    }

    public static C10645t instance(Context context) {
        if (f48490vf == null) {
            synchronized (C10645t.class) {
                try {
                    if (f48490vf == null) {
                        f48490vf = new C10645t(context);
                    }
                } finally {
                }
            }
        }
        return f48490vf;
    }

    public <T> T callMethod(Class<T> cls, int i, Map<String, Object> map) {
        C7565w.m32350a("xgc_dl", "api:".concat(String.valueOf(i)));
        if (i == 0) {
            if (this.f48492t != null) {
                SparseArray<Object> sparseArray = new SparseArray<>();
                sparseArray.put(-99999987, 0);
                sparseArray.put(0, map);
                return (T) this.f48492t.apply(sparseArray);
            }
            return (T) Boolean.FALSE;
        }
        if (i == 159) {
            if (map != null) {
                Object obj = map.get("n");
                if (obj instanceof Function) {
                    this.f48492t = (Function) obj;
                }
            }
            return null;
        }
        if (i == 161) {
            return (T) m51910a(map);
        }
        if (i == 155) {
            return (T) getCustomUriForFile((String) map.get("custom_authority"), (String) map.get("custom_file_path"));
        }
        if (i != 156) {
            return null;
        }
        return (T) m51919vf(map);
    }

    /* JADX INFO: renamed from: vf */
    public void m51921vf(Map<String, Object> map, int i) {
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, Integer.valueOf(i));
        sparseArray.put(0, map);
        Function<SparseArray<Object>, Object> function = this.f48492t;
        if (function != null) {
            function.apply(sparseArray);
        }
    }

    /* JADX INFO: renamed from: vf */
    private NotificationCompat.Builder m51918vf(String str) {
        try {
            return new NotificationCompat.Builder(this.f48491a, str);
        } catch (NoSuchMethodError unused) {
            return new NotificationCompat.Builder(this.f48491a);
        }
    }

    /* JADX INFO: renamed from: vf */
    private Map<String, Object> m51919vf(Map<String, Object> map) {
        Map<String, Object> map2;
        if (map == null || (map2 = (Map) map.get("params")) == null) {
            return null;
        }
        Map<String, Object> mapM51912t = m51912t(map2);
        Object obj = mapM51912t.get("remote_views");
        Object obj2 = mapM51912t.get("builder_content_type");
        int iIntValue = ((Integer) map2.get(C4582g.a.f12061m)).intValue();
        String str = (String) map2.get("channel_id");
        int iIntValue2 = ((Integer) map2.get("download_status")).intValue();
        NotificationCompat.Builder builderM51918vf = m51918vf(str);
        builderM51918vf.setWhen(((Long) map2.get("first_time")).longValue());
        Object obj3 = map2.get("notification_group");
        if (obj3 != null && (obj3 instanceof String)) {
            builderM51918vf.setGroup((String) obj3);
            builderM51918vf.setGroupSummary(false);
        }
        builderM51918vf.setStyle(new NotificationCompat.DecoratedCustomViewStyle());
        if (iIntValue == 1 || iIntValue == 4 || iIntValue == 2) {
            builderM51918vf.setContentIntent((PendingIntent) mapM51912t.get("apa_click_content_intent"));
            builderM51918vf.setAutoCancel(false);
        } else if (iIntValue == 3) {
            builderM51918vf.setAutoCancel(true);
            if (iIntValue2 == -3) {
                Object obj4 = map2.get("auto_cancel");
                if ((obj4 instanceof Boolean) && ((Boolean) obj4).booleanValue()) {
                    builderM51918vf.setAutoCancel(false);
                }
            }
            builderM51918vf.setContentIntent((PendingIntent) mapM51912t.get("complete_click_content_intent"));
            builderM51918vf.setDeleteIntent((PendingIntent) mapM51912t.get("hide_click_content_intent"));
        }
        if (iIntValue == 3 && iIntValue2 == -3 && (obj2 instanceof String)) {
            builderM51918vf.setContentText((String) obj2);
        }
        Object obj5 = mapM51912t.get("builder_small_icon");
        if (obj5 instanceof Integer) {
            builderM51918vf.setSmallIcon(((Integer) obj5).intValue());
        }
        Notification notificationBuild = builderM51918vf.build();
        notificationBuild.contentView = (RemoteViews) obj;
        mapM51912t.put(RemoteMessageConst.NOTIFICATION, notificationBuild);
        return mapM51912t;
    }

    /* JADX INFO: renamed from: a */
    private Map<String, Object> m51910a(Map<String, Object> map) {
        String strConcat;
        String str;
        String str2;
        String str3;
        if (map == null) {
            return null;
        }
        HashMap map2 = new HashMap();
        String str4 = (String) map.get("install_app_name");
        Bitmap bitmap = (Bitmap) map.get("install_icon_bitmap");
        String str5 = (String) map.get("install_action_type");
        Object obj = map.get("install_click_type");
        String str6 = (String) map.get("install_package_name");
        String str7 = (String) map.get("install_tag");
        String str8 = (String) map.get("install_value");
        String str9 = (String) map.get("install_log_extra");
        int iIntValue = obj != null ? ((Integer) obj).intValue() : -1;
        Object obj2 = map.get("install_download_id");
        int iIntValue2 = obj2 != null ? ((Integer) obj2).intValue() : -1;
        Object obj3 = map.get("install_enable_target_34");
        boolean zBooleanValue = obj3 != null ? ((Boolean) obj3).booleanValue() : false;
        RemoteViews remoteViews = new RemoteViews(this.f48491a.getPackageName(), this.f48491a.getResources().getIdentifier("tt_install_notification_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE, this.f48491a.getPackageName()));
        int iM51933ju = C10646vf.m51933ju();
        int iM51934l = C10646vf.m51934l();
        int iM51930h = C10646vf.m51930h();
        int iM51935lg = C10646vf.m51935lg();
        int iM51940qa = C10646vf.m51940qa();
        if (iIntValue == 1) {
            strConcat = "打开".concat(String.valueOf(str4));
            str = "应用已安装完成";
            str2 = "去打开";
        } else {
            strConcat = "安装".concat(String.valueOf(str4));
            str = "应用已下载完成";
            str2 = "去安装";
        }
        String str10 = str;
        String str11 = strConcat;
        String str12 = str2;
        remoteViews.setTextViewText(iM51934l, str10);
        remoteViews.setTextViewText(iM51930h, str11);
        remoteViews.setTextViewText(iM51935lg, str12);
        int iM51939pw = C10646vf.m51939pw();
        if (iM51939pw == 0 && (iM51939pw = C10646vf.m51927e()) == 0) {
            iM51939pw = C10646vf.m51924cp();
        }
        int i = iM51939pw;
        remoteViews.setImageViewIcon(iM51933ju, Icon.createWithBitmap(bitmap));
        PendingIntent pendingIntentM51916vf = m51916vf(str5, iIntValue, iIntValue2, zBooleanValue, str6, str7, str8, str9);
        remoteViews.setOnClickPendingIntent(iM51940qa, pendingIntentM51916vf);
        remoteViews.setOnClickPendingIntent(iM51935lg, pendingIntentM51916vf);
        String str13 = "csj_" + this.f48491a.getPackageName();
        try {
            NotificationChannel notificationChannel = new NotificationChannel(str13, "csj_install", 4);
            notificationChannel.setShowBadge(true);
            notificationChannel.setBypassDnd(true);
            Context context = this.f48491a;
            str3 = RemoteMessageConst.NOTIFICATION;
            try {
                ((NotificationManager) context.getSystemService(str3)).createNotificationChannel(notificationChannel);
            } catch (Throwable th) {
                th = th;
                C7565w.m32366vf(th);
            }
        } catch (Throwable th2) {
            th = th2;
            str3 = RemoteMessageConst.NOTIFICATION;
        }
        NotificationCompat.Builder builderM51918vf = m51918vf(str13);
        builderM51918vf.setStyle(new NotificationCompat.DecoratedCustomViewStyle()).setContentIntent(pendingIntentM51916vf).setSmallIcon(i).setContentTitle(str10).setContentText(str11).setPriority(1).setDefaults(-1).setVisibility(1).setAutoCancel(true);
        Notification notificationBuild = builderM51918vf.build();
        notificationBuild.contentView = remoteViews;
        map2.put(str3, notificationBuild);
        return map2;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04e3  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x04ef  */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Map<String, Object> m51912t(Map<String, Object> map) {
        boolean z;
        int i;
        int iM51931i;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Object obj;
        boolean z2;
        Object obj2;
        Object obj3;
        String str7;
        String str8;
        String str9;
        int i2;
        String str10;
        int i3;
        int i4;
        RemoteViews remoteViews = new RemoteViews(this.f48491a.getPackageName(), this.f48491a.getResources().getIdentifier("tt_adl_notification_layout", DinamicConstant.DEFAULT_TEMPLATE_TYPE, this.f48491a.getPackageName()));
        HashMap map2 = new HashMap();
        Object obj4 = map.get("csj_enable_target_34");
        boolean zBooleanValue = obj4 != null ? ((Boolean) obj4).booleanValue() : false;
        int iM51928fo = C10646vf.m51928fo();
        Object obj5 = map.get(C4582g.a.f12061m);
        Object obj6 = map.get("notification_opt_2");
        int iM51939pw = C10646vf.m51939pw();
        int i5 = iM51939pw != 0 ? iM51939pw : 0;
        if ((obj5 instanceof Integer) && (obj6 instanceof Integer)) {
            int iM51913vf = m51913vf(((Integer) obj5).intValue(), ((Integer) obj6).intValue() == 1);
            remoteViews.setImageViewResource(iM51928fo, iM51913vf);
            if (iM51913vf != 0 && iM51939pw == 0) {
                i5 = iM51913vf;
            }
        }
        map2.put("builder_small_icon", Integer.valueOf(i5));
        Object obj7 = map.get("click_type");
        int iIntValue = obj7 instanceof Integer ? ((Integer) obj7).intValue() : 0;
        Object obj8 = map.get("click_download_id");
        int iIntValue2 = obj8 instanceof Integer ? ((Integer) obj8).intValue() : 0;
        int iM51929g = C10646vf.m51929g();
        boolean z3 = obj6 instanceof Integer;
        String str11 = null;
        if (!z3 || ((Integer) obj6).intValue() == 1) {
            z = z3;
            i = iM51929g;
        } else {
            Object obj9 = map.get("action_click_btn");
            z = z3;
            i = iM51929g;
            remoteViews.setOnClickPendingIntent(i, m51915vf(obj9 instanceof String ? (String) obj9 : null, iIntValue, iIntValue2, zBooleanValue, null));
        }
        Object obj10 = map.get("action_apa");
        if (obj10 instanceof String) {
            map2.put("apa_click_content_intent", m51915vf((String) obj10, iIntValue, iIntValue2, zBooleanValue, null));
        }
        Object obj11 = map.get("action_complete");
        if (obj11 instanceof String) {
            map2.put("complete_click_content_intent", m51915vf((String) obj11, iIntValue, iIntValue2, zBooleanValue, null));
        }
        Object obj12 = map.get("action_hide");
        if (obj12 instanceof String) {
            map2.put("hide_click_content_intent", m51915vf((String) obj12, iIntValue, iIntValue2, zBooleanValue, null));
        }
        Object obj13 = map.get("enable_notification_ui");
        if (m51920vf(obj13)) {
            remoteViews.setInt(i, "setBackgroundResource", C10646vf.m51937ot());
            remoteViews.setTextColor(i, -1);
        }
        Object obj14 = map.get("show_title");
        if (obj14 == null) {
            obj14 = "未命名";
        }
        if (obj14 instanceof String) {
            remoteViews.setTextViewText(C10646vf.m51946z(), (String) obj14);
        }
        if (m51920vf(obj13)) {
            iM51931i = C10646vf.m51944w();
        } else {
            iM51931i = C10646vf.m51931i();
        }
        remoteViews.setViewVisibility(i, 0);
        Object obj15 = map.get("percent");
        Object obj16 = map.get("indeterminate");
        if (obj15 != null && obj16 != null) {
            remoteViews.setProgressBar(iM51931i, 100, ((Integer) obj15).intValue(), ((Boolean) obj16).booleanValue());
        }
        if (m51920vf(obj13)) {
            Object obj17 = map.get(IWebViewExtension.SNAPSHOT_BUNDLE_KEY_BITMAP);
            if (obj17 != null) {
                remoteViews.setInt(iM51928fo, "setBackgroundColor", 0);
                remoteViews.setImageViewBitmap(iM51928fo, (Bitmap) obj17);
            } else {
                remoteViews.setInt(iM51928fo, "setBackgroundResource", C10646vf.m51937ot());
            }
        }
        int iM51945y = C10646vf.m51945y();
        int iM51936mj = C10646vf.m51936mj();
        int iM51932jq = C10646vf.m51932jq();
        Object obj18 = map.get("is_bind_app");
        boolean z4 = (obj18 instanceof Boolean) && ((Boolean) obj18).booleanValue();
        int iIntValue3 = ((Integer) obj5).intValue();
        str = "";
        if (iIntValue3 == 1 || iIntValue3 == 4) {
            Object obj19 = map.get(C4594s.a.f12188e);
            str2 = obj19 instanceof String ? (String) obj19 : "";
            if (iIntValue3 == 1) {
                Object obj20 = map.get("download_status");
                if (obj20 instanceof Integer) {
                    if (((Integer) obj20).intValue() == 11) {
                        str3 = "处理中";
                    } else {
                        str = "正在下载";
                    }
                }
                remoteViews.setViewVisibility(iM51931i, 0);
                remoteViews.setViewVisibility(iM51936mj, 8);
                remoteViews.setViewVisibility(iM51945y, 0);
                remoteViews.setViewVisibility(i, !z4 ? 8 : 0);
                if (m51911a(obj13)) {
                    remoteViews.setViewVisibility(i, 8);
                }
                str4 = "暂停";
                str5 = null;
                str6 = str;
            } else {
                str3 = "准备中";
            }
            str = str3;
            remoteViews.setViewVisibility(iM51931i, 0);
            remoteViews.setViewVisibility(iM51936mj, 8);
            remoteViews.setViewVisibility(iM51945y, 0);
            remoteViews.setViewVisibility(i, !z4 ? 8 : 0);
            if (m51911a(obj13)) {
            }
            str4 = "暂停";
            str5 = null;
            str6 = str;
        } else {
            if (iIntValue3 == 2) {
                Object obj21 = map.get(C4594s.a.f12188e);
                str = obj21 instanceof String ? (String) obj21 : "";
                if (z) {
                    if (((Integer) obj6).intValue() == 1) {
                        if (((Integer) obj15).intValue() >= ((Integer) map.get("progress_70")).intValue()) {
                            i4 = 0;
                            remoteViews.setViewVisibility(iM51931i, 0);
                            iM51931i = iM51945y;
                            i3 = 8;
                        } else {
                            remoteViews.setViewVisibility(iM51931i, 8);
                            remoteViews.setViewVisibility(iM51945y, 8);
                            remoteViews.setViewVisibility(iM51936mj, 0);
                            remoteViews.setViewVisibility(iM51932jq, 8);
                            str6 = "下载暂停中，点击继续。";
                            if (z4) {
                            }
                        }
                    } else {
                        i3 = 8;
                        remoteViews.setViewVisibility(iM51945y, 0);
                        i4 = m51911a(obj13) ? 0 : 8;
                    }
                    remoteViews.setViewVisibility(iM51931i, i4);
                    remoteViews.setViewVisibility(iM51936mj, i3);
                    str6 = "暂停中";
                    if (z4) {
                    }
                } else {
                    str6 = "暂停中";
                    if (z4) {
                        str2 = str;
                        str = "继续";
                        remoteViews.setViewVisibility(i, 8);
                    } else {
                        remoteViews.setViewVisibility(i, 0);
                        if (m51911a(obj13)) {
                            Object obj22 = map.get(C4594s.a.f12188e);
                            if (obj22 instanceof String) {
                                str = (String) obj22;
                            }
                        }
                        str5 = null;
                        str2 = str;
                        str4 = "继续";
                    }
                }
            } else if (iIntValue3 == 3) {
                Object obj23 = map.get("download_status");
                boolean z5 = obj23 instanceof Integer;
                if (z5) {
                    obj = obj23;
                    int iIntValue4 = ((Integer) obj23).intValue();
                    z2 = z5;
                    Object obj24 = map.get("is_network_error");
                    Object obj25 = map.get("is_insufficient_space_error");
                    obj2 = "is_insufficient_space_error";
                    if (iIntValue4 == -1 || iIntValue4 == -4) {
                        if (m51911a(obj13) && iIntValue4 == -1 && (((obj24 instanceof Boolean) && ((Boolean) obj24).booleanValue()) || ((obj25 instanceof Boolean) && ((Boolean) obj25).booleanValue()))) {
                            Object obj26 = map.get(C4594s.a.f12188e);
                            if (obj26 instanceof String) {
                                str = (String) obj26;
                            }
                        }
                        remoteViews.setViewVisibility(iM51932jq, 8);
                        Object obj27 = map.get("is_error_code_insufficient_space_error");
                        Object obj28 = map.get("is_need_show_wait_net_text");
                        if ((obj27 instanceof Boolean) && ((Boolean) obj27).booleanValue()) {
                            str8 = "SdCard空间不足, 下载失败。";
                        } else if ((obj28 instanceof Boolean) && ((Boolean) obj28).booleanValue()) {
                            Object obj29 = map.get("is_wait_wifi");
                            str8 = ((obj29 instanceof Boolean) && ((Boolean) obj29).booleanValue()) ? "等待wifi开始下载" : "等待网络继续下载";
                        } else {
                            str8 = "下载失败。";
                        }
                        remoteViews.setViewVisibility(i, 8);
                        if (m51911a(obj13) && iIntValue4 == -1) {
                            Object obj30 = map.get("is_net_work_error");
                            if ((obj30 instanceof Boolean) && ((Boolean) obj30).booleanValue()) {
                                Object obj31 = map.get("is_wait_wifi_and_in_net");
                                if ((obj31 instanceof Boolean) && ((Boolean) obj31).booleanValue()) {
                                    str7 = "无Wi-Fi 已暂停";
                                    str2 = str;
                                    str = "继续";
                                } else {
                                    str9 = "下载异常，请检查网络";
                                }
                            } else if ((obj25 instanceof Boolean) && ((Boolean) obj25).booleanValue()) {
                                Object obj32 = map.get("download_size_diff");
                                if (obj32 instanceof String) {
                                    str9 = String.format("空间不足 还需%s", (String) obj32);
                                }
                            }
                            str7 = str9;
                            str2 = str;
                            i2 = 8;
                            str = "重新下载";
                            remoteViews.setViewVisibility(iM51931i, i2);
                            remoteViews.setViewVisibility(iM51936mj, 0);
                            remoteViews.setViewVisibility(iM51945y, i2);
                            obj3 = "is_network_error";
                        } else {
                            str9 = str8;
                            str7 = str9;
                            str2 = str;
                            i2 = 8;
                            str = "重新下载";
                            remoteViews.setViewVisibility(iM51931i, i2);
                            remoteViews.setViewVisibility(iM51936mj, 0);
                            remoteViews.setViewVisibility(iM51945y, i2);
                            obj3 = "is_network_error";
                        }
                    } else if (iIntValue4 == -3) {
                        Object obj33 = map.get(C4594s.a.f12188e);
                        str2 = obj33 instanceof String ? (String) obj33 : "";
                        Object obj34 = map.get("is_mime_apk");
                        if ((obj34 instanceof Boolean) && ((Boolean) obj34).booleanValue()) {
                            Object obj35 = map.get("is_apk_installed");
                            if ((obj35 instanceof Boolean) && ((Boolean) obj35).booleanValue()) {
                                str10 = "安装完成，点击打开。";
                                str = "打开";
                            } else {
                                str10 = "下载完成，点击安装。";
                                str = "安装";
                            }
                        } else {
                            Object obj36 = map.get("is_have_notification_click_callback");
                            if ((obj36 instanceof Boolean) && ((Boolean) obj36).booleanValue()) {
                                str10 = "下载完成，点击打开。";
                            } else {
                                str10 = "下载完成";
                            }
                        }
                        str11 = str10;
                        String str12 = str;
                        if (((Integer) obj6).intValue() == 1) {
                            remoteViews.setTextViewText(i, str12);
                            remoteViews.setViewVisibility(iM51932jq, 8);
                        } else {
                            remoteViews.setViewVisibility(i, 8);
                        }
                        str = str12;
                        str7 = str11;
                    } else {
                        str2 = "";
                        str7 = str2;
                    }
                    i2 = 8;
                    remoteViews.setViewVisibility(iM51931i, i2);
                    remoteViews.setViewVisibility(iM51936mj, 0);
                    remoteViews.setViewVisibility(iM51945y, i2);
                    obj3 = "is_network_error";
                } else {
                    obj = obj23;
                    z2 = z5;
                    obj2 = "is_insufficient_space_error";
                    obj3 = "is_network_error";
                    str2 = "";
                    str7 = str2;
                }
                Object obj37 = map.get(obj3);
                Object obj38 = map.get(obj2);
                if (m51911a(obj13) && z2 && ((Integer) obj).intValue() == -1 && (((obj37 instanceof Boolean) && ((Boolean) obj37).booleanValue()) || ((obj38 instanceof Boolean) && ((Boolean) obj38).booleanValue()))) {
                    remoteViews.setViewVisibility(iM51931i, 0);
                    remoteViews.setViewVisibility(iM51936mj, 8);
                    remoteViews.setViewVisibility(iM51945y, 0);
                    Object obj39 = map.get("is_wait_wifi_and_in_net");
                    if ((obj39 instanceof Boolean) && ((Boolean) obj39).booleanValue()) {
                        remoteViews.setViewVisibility(i, 0);
                        Object obj40 = map.get(C4594s.a.f12188e);
                        str2 = obj40 instanceof String ? (String) obj40 : str2;
                    } else {
                        str6 = str7;
                        remoteViews.setViewVisibility(i, 8);
                    }
                }
                str6 = str7;
            } else {
                str5 = null;
                str6 = "";
                str4 = str6;
                str2 = str4;
            }
            str5 = str11;
            str4 = str;
        }
        remoteViews.setTextViewText(C10646vf.m51925cz(), str2);
        remoteViews.setTextViewText(C10646vf.m51942tn(), str6);
        remoteViews.setTextViewText(iM51932jq, str2);
        remoteViews.setTextViewText(C10646vf.m51923c(), str6);
        if (TextUtils.isEmpty(str4)) {
            remoteViews.setViewVisibility(i, 8);
        } else {
            remoteViews.setTextViewText(i, str4);
        }
        try {
            if (isMaterialNotification(this.f48491a)) {
                remoteViews.setInt(C10646vf.m51926dt(), "setBackgroundColor", Color.parseColor("#fffafafa"));
            }
        } catch (Throwable unused) {
        }
        map2.put("remote_views", remoteViews);
        map2.put("builder_content_type", str5);
        return map2;
    }

    /* JADX INFO: renamed from: vf */
    private Pair<Intent, Boolean> m51917vf(Context context, long j, boolean z) {
        if (z) {
            return new Pair<>(new Intent(context, (Class<?>) ApiDownloadHandleNotificationActivity.class), Boolean.TRUE);
        }
        return new Pair<>(new Intent(context, (Class<?>) ApiDownloadHandlerService.class), Boolean.FALSE);
    }

    /* JADX INFO: renamed from: vf */
    private PendingIntent m51915vf(String str, int i, int i2, boolean z, String str2) {
        Pair<Intent, Boolean> pairM51917vf = m51917vf(this.f48491a, i2, z);
        Intent intent = (Intent) pairM51917vf.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        intent.putExtra("extra_package_name", str2);
        return m51914vf(this.f48491a, pairM51917vf, i2);
    }

    /* JADX INFO: renamed from: vf */
    private PendingIntent m51916vf(String str, int i, int i2, boolean z, String str2, String str3, String str4, String str5) {
        Pair<Intent, Boolean> pairM51917vf = m51917vf(this.f48491a, i2, z);
        Intent intent = (Intent) pairM51917vf.first;
        intent.setAction(str);
        intent.putExtra("extra_click_download_ids", i2);
        intent.putExtra("extra_click_download_type", i);
        intent.putExtra("extra_from_notification", true);
        intent.putExtra("extra_package_name", str2);
        intent.putExtra("extra_tag", str3);
        intent.putExtra("extra_value", str4);
        intent.putExtra("extra_log_extra", str5);
        return m51914vf(this.f48491a, pairM51917vf, i2);
    }

    /* JADX INFO: renamed from: vf */
    private PendingIntent m51914vf(Context context, Pair<Intent, Boolean> pair, int i) {
        if (((Boolean) pair.second).booleanValue()) {
            return PendingIntent.getActivity(context, i, (Intent) pair.first, 201326592);
        }
        return PendingIntent.getService(context, i, (Intent) pair.first, 201326592);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(2:24|5)|(3:26|6|(3:22|8|9))|20|11|16) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean isMaterialNotification(Context context) {
        TypedArray typedArrayObtainStyledAttributes;
        int color;
        if (context == null) {
            return false;
        }
        try {
            color = Color.parseColor("#7f0b0198");
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(C10646vf.m51941t(), new int[]{C10646vf.m51943vf(), C10646vf.m51922a()});
        } catch (Throwable unused) {
            typedArrayObtainStyledAttributes = null;
        }
        try {
            if (color == typedArrayObtainStyledAttributes.getColor(0, 0)) {
                try {
                    typedArrayObtainStyledAttributes.recycle();
                    return true;
                } catch (Throwable unused2) {
                    return true;
                }
            }
        } catch (Throwable unused3) {
            if (typedArrayObtainStyledAttributes != null) {
            }
            return false;
        }
        typedArrayObtainStyledAttributes.recycle();
        return false;
    }

    /* JADX INFO: renamed from: vf */
    private boolean m51920vf(Object obj) {
        return (obj instanceof Integer) && ((Integer) obj).intValue() > 0;
    }

    /* JADX INFO: renamed from: a */
    private boolean m51911a(Object obj) {
        return (obj instanceof Integer) && ((Integer) obj).intValue() >= 2;
    }

    /* JADX INFO: renamed from: vf */
    private int m51913vf(int i, boolean z) {
        if (z) {
            return C10646vf.m51927e();
        }
        if (i == 1 || i == 4) {
            return C10646vf.m51924cp();
        }
        if (i == 2) {
            return C10646vf.m51938p();
        }
        if (i == 3) {
            return C10646vf.m51927e();
        }
        return 0;
    }

    public Uri getCustomUriForFile(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return FileProvider.getUriForFile(this.f48491a, str, new File(str2));
        }
        return Uri.fromFile(new File(str2));
    }

    @Override // java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        Map<String, Object> map;
        if (sparseArray == null) {
            return null;
        }
        ValueSet valueSetM33661a = C7714t.m33660vf(sparseArray).m33661a();
        int iIntValue = valueSetM33661a.intValue(-99999987);
        Class cls = (Class) valueSetM33661a.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return C7714t.m33658vf().m33664vf(10000, 3).m33661a().sparseArray();
        }
        if (valueSetM33661a.objectValue(0, Map.class) != null) {
            map = (Map) valueSetM33661a.objectValue(0, Map.class);
        } else {
            map = new HashMap<>();
        }
        return callMethod(cls, iIntValue, map);
    }
}
