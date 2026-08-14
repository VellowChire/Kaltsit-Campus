package com.byazt.p623rd;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.ali.user.mobile.rpc.ApiConstants;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.alibaba.wireless.security.securitybodysdk.BuildConfig;
import com.byazt.evl.C7715vf;
import com.byazt.ezw.AbstractC7729dt;
import com.byazt.p259aj.C6984dt;
import com.byazt.p259aj.DeepLink;
import com.byazt.p278bf.C7173i;
import com.byazt.p295cb.C7325vf;
import com.byazt.p347ei.DownloadController;
import com.byazt.p347ei.DownloadEventConfig;
import com.byazt.p347ei.DownloadModel;
import com.byazt.p347ei.DownloadStatusChangeListener;
import com.byazt.p347ei.InterfaceC7633a;
import com.byazt.p359ez.AdDownloadController;
import com.byazt.p359ez.AdDownloadEventConfig;
import com.byazt.p359ez.AdDownloadModel;
import com.byazt.p425hx.C8187vf;
import com.byazt.p432ie.C8270dt;
import com.byazt.p505ln.C8826qa;
import com.byazt.p528ms.C8991a;
import com.byazt.p532mx.C9018t;
import com.byazt.p533my.C9028g;
import com.byazt.p535n.IDownloadFileUriProvider;
import com.byazt.p562oh.C9289dt;
import com.byazt.p575oy.C9390c;
import com.byazt.p575oy.C9414td;
import com.byazt.p575oy.C9420y;
import com.byazt.p620r.C9693dt;
import com.byazt.p620r.DownloadHandlerService;
import com.byazt.p623rd.InterfaceC9730t;
import com.byazt.p675tg.InterfaceC10114vf;
import com.byazt.p756ww.DownloadMarketInterceptor;
import com.byazt.p756ww.IDownloadButtonClickListener;
import com.byazt.p756ww.OnItemClickListener;
import com.byazt.p794yq.C10944h;
import com.byazt.p817zn.C11136po;
import com.byazt.rzt.C9871vf;
import com.byazt.zjs.C11074a;
import com.byazt.zjs.C11076vf;
import com.bykv.p828vk.component.ttvideo.player.MediaPlayer;
import com.bykv.p828vk.openvk.api.proto.PluginValueSet;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.mxchip.nordicscanner.ScanResult;
import com.taobao.android.abilitykit.AKBaseAbility;
import com.taobao.android.dinamicx.widget.XQRichTextView;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.byazt.rd.qa */
/* JADX INFO: loaded from: classes.dex */
@InterfaceC10114vf(m49241vf = {0, 1, MediaPlayer.MEDIA_PLAYER_OPTION_UPDATE_TIMESTAMP_MODE, 50})
public final class C9729qa extends AbstractC7729dt {

    /* JADX INFO: renamed from: vf */
    public static volatile C9729qa f43781vf;

    /* JADX INFO: renamed from: a */
    public final Context f43782a;

    /* JADX INFO: renamed from: g */
    public Function<SparseArray<Object>, Object> f43784g;

    /* JADX INFO: renamed from: t */
    public Map<Integer, AdDownloadModel.Builder> f43787t = new ConcurrentHashMap();

    /* JADX INFO: renamed from: dt */
    public Map<Integer, AdDownloadModel> f43783dt = new ConcurrentHashMap();

    /* JADX INFO: renamed from: i */
    public Map<Integer, AdDownloadController.Builder> f43785i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: w */
    public Map<Integer, AdDownloadController> f43788w = new ConcurrentHashMap();

    /* JADX INFO: renamed from: mj */
    public Map<Integer, AdDownloadEventConfig.Builder> f43786mj = new ConcurrentHashMap();

    /* JADX INFO: renamed from: y */
    public Map<Integer, AdDownloadEventConfig> f43789y = new ConcurrentHashMap();

    /* JADX INFO: renamed from: w */
    private int m46933w(int i) {
        return i + 1;
    }

    /* JADX INFO: renamed from: vf */
    private Function<SparseArray<Object>, Object> m46922vf() {
        Function<SparseArray<Object>, Object> function = this.f43784g;
        if (function != null) {
            return function;
        }
        Function<SparseArray<Object>, Object> functionM44958w = C9420y.m44864qa().m44958w(3);
        this.f43784g = functionM44958w;
        if (functionM44958w == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("n", C9420y.m44864qa().m44927po());
        this.f43784g.apply(C9289dt.m43885vf().m43888vf(159).m43890vf(Map.class).m43889vf(0, map).m43887a());
        return this.f43784g;
    }

    /* JADX INFO: renamed from: vf */
    private void m46923vf(int i) {
        this.f43787t.remove(Integer.valueOf(i));
        this.f43783dt.remove(Integer.valueOf(i));
        this.f43785i.remove(Integer.valueOf(i));
        this.f43788w.remove(Integer.valueOf(i));
        this.f43786mj.remove(Integer.valueOf(i));
        this.f43789y.remove(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: a */
    private AdDownloadModel.Builder m46904a(int i) {
        return this.f43787t.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: t */
    private AdDownloadModel m46918t(int i) {
        return this.f43783dt.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: dt */
    private AdDownloadController m46908dt(int i) {
        return this.f43788w.get(Integer.valueOf(i));
    }

    /* JADX INFO: renamed from: i */
    private AdDownloadEventConfig m46913i(int i) {
        return this.f43789y.get(Integer.valueOf(i));
    }

    private C9729qa(Context context) {
        this.f43782a = context;
    }

    public static C9729qa instance(Context context) {
        if (f43781vf == null) {
            synchronized (C9729qa.class) {
                try {
                    if (f43781vf == null) {
                        f43781vf = new C9729qa(context);
                    }
                } finally {
                }
            }
        }
        return f43781vf;
    }

    public <T> T callMethod(Class<T> cls, int i, Map<String, Object> map) {
        Object obj = map.get("hashCode");
        int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        DownloadModel downloadModelM46918t = m46918t(iIntValue);
        switch (i) {
            case 3:
                C9727lg.m46869vf(((Integer) map.get(ApiConstants.ApiField.HID)).intValue());
                break;
            case 4:
                C9727lg.m46853a().m37749vf(downloadModelM46918t == null ? (String) map.get("downloadUrl") : downloadModelM46918t.getDownloadUrl(), iIntValue);
                m46923vf(iIntValue);
                break;
            case 5:
                if (downloadModelM46918t == null) {
                    downloadModelM46918t = m46907dt(map.get("downloadModel"));
                }
                DownloadStatusChangeListener downloadStatusChangeListenerM46903a = m46903a(map.get("downloadStatusChangeListener"));
                DownloadController downloadControllerM46908dt = m46908dt(iIntValue);
                if (downloadControllerM46908dt == null) {
                    downloadControllerM46908dt = m46934w(map.get("downloadController"));
                }
                InterfaceC7633a interfaceC7633aM46917t = m46917t(map.get("marketStatusChangeListener"));
                if (interfaceC7633aM46917t != null && (downloadControllerM46908dt instanceof AdDownloadController)) {
                    ((AdDownloadController) downloadControllerM46908dt).setMarketStatusChangeListener(interfaceC7633aM46917t);
                }
                C9727lg.m46853a().m37747vf(this.f43782a, iIntValue, downloadStatusChangeListenerM46903a, downloadModelM46918t);
                break;
            case 6:
                break;
            case 7:
                C9727lg.m46862t();
                break;
            case 8:
                C9727lg.m46853a().m37753vf(downloadModelM46918t == null ? (String) map.get("downloadUrl") : downloadModelM46918t.getDownloadUrl(), ((Boolean) map.get("force")).booleanValue());
                break;
            case 9:
                C9727lg.m46870vf(((Integer) map.get(ApiConstants.ApiField.HID)).intValue(), (InterfaceC9730t.vf) map.get("onEventLogHandler"));
                break;
            case 10:
                C9727lg.m46874vf((String) map.get("downloadPath"));
                break;
            case 12:
                Uri uri = (Uri) map.get(ContentProviderManager.PROVIDER_URI);
                if (downloadModelM46918t == null) {
                    downloadModelM46918t = m46907dt(map.get("downloadModel"));
                }
                DownloadModel downloadModel = downloadModelM46918t;
                DownloadEventConfig downloadEventConfigM46913i = m46913i(iIntValue);
                if (downloadEventConfigM46913i == null) {
                    downloadEventConfigM46913i = m46912i(map.get("downloadEventConfig"));
                }
                DownloadEventConfig downloadEventConfig = downloadEventConfigM46913i;
                DownloadController downloadControllerM46908dt2 = m46908dt(iIntValue);
                if (downloadControllerM46908dt2 == null) {
                    downloadControllerM46908dt2 = m46934w(map.get("downloadController"));
                }
                DownloadController downloadController = downloadControllerM46908dt2;
                Activity activity = getActivity(map.get("activity"));
                Context context = ((downloadController instanceof AdDownloadController) && activity != null && m46916mj(map.get("open_market_in_app"))) ? activity : this.f43782a;
                IDownloadButtonClickListener iDownloadButtonClickListenerM46936z = m46936z(map.get("downloadButtonClickListener"));
                if (!m46932vf(iDownloadButtonClickListenerM46936z)) {
                }
                break;
            case 13:
                boolean zBooleanValue = ((Boolean) map.get("isDisableDialog")).booleanValue();
                String str = (String) map.get("userAgent");
                if (downloadModelM46918t == null) {
                    downloadModelM46918t = m46907dt(map.get("downloadModel"));
                }
                DownloadModel downloadModel2 = downloadModelM46918t;
                DownloadEventConfig downloadEventConfigM46913i2 = m46913i(iIntValue);
                if (downloadEventConfigM46913i2 == null) {
                    downloadEventConfigM46913i2 = m46912i(map.get("downloadEventConfig"));
                }
                DownloadEventConfig downloadEventConfig2 = downloadEventConfigM46913i2;
                DownloadController downloadControllerM46908dt3 = m46908dt(iIntValue);
                if (downloadControllerM46908dt3 == null) {
                    downloadControllerM46908dt3 = m46934w(map.get("downloadController"));
                }
                DownloadController downloadController2 = downloadControllerM46908dt3;
                DownloadStatusChangeListener downloadStatusChangeListenerM46903a2 = m46903a(map.get("downloadStatusChangeListener"));
                IDownloadButtonClickListener iDownloadButtonClickListenerM46936z2 = m46936z(map.get("downloadButtonClickListener"));
                if (m46932vf(iDownloadButtonClickListenerM46936z2)) {
                    C9727lg.m46853a().m37741i().mo37722vf(this.f43782a, str, zBooleanValue, downloadModel2, downloadEventConfig2, downloadController2, downloadStatusChangeListenerM46903a2, iIntValue, iDownloadButtonClickListenerM46936z2);
                } else {
                    C9727lg.m46853a().m37741i().mo37721vf(this.f43782a, str, zBooleanValue, downloadModel2, downloadEventConfig2, downloadController2, downloadStatusChangeListenerM46903a2, iIntValue);
                }
                break;
            case 14:
                break;
            case 16:
                String downloadUrl = downloadModelM46918t == null ? (String) map.get("downloadUrl") : downloadModelM46918t.getDownloadUrl();
                long jLongValue = downloadModelM46918t == null ? ((Long) map.get("id")).longValue() : downloadModelM46918t.getId();
                int iIntValue2 = ((Integer) map.get("action_type_button")).intValue();
                DownloadEventConfig downloadEventConfigM46913i3 = m46913i(iIntValue);
                if (downloadEventConfigM46913i3 == null) {
                    downloadEventConfigM46913i3 = m46912i(map.get("downloadEventConfig"));
                }
                DownloadEventConfig downloadEventConfig3 = downloadEventConfigM46913i3;
                DownloadController downloadControllerM46908dt4 = m46908dt(iIntValue);
                if (downloadControllerM46908dt4 == null) {
                    downloadControllerM46908dt4 = m46934w(map.get("downloadController"));
                }
                Activity activity2 = getActivity(map.get("activity"));
                boolean zM46916mj = m46916mj(map.get("open_market_in_app"));
                if ((downloadControllerM46908dt4 instanceof AdDownloadController) && activity2 != null && zM46916mj) {
                    ((AdDownloadController) downloadControllerM46908dt4).setWeakActivity(activity2);
                }
                C9727lg.m46853a().m37750vf(downloadUrl, jLongValue, iIntValue2, downloadEventConfig3, downloadControllerM46908dt4);
                break;
            case 17:
                String downloadUrl2 = downloadModelM46918t == null ? (String) map.get("downloadUrl") : downloadModelM46918t.getDownloadUrl();
                long jLongValue2 = ((Long) map.get("id")).longValue();
                int iIntValue3 = ((Integer) map.get("action_type_button")).intValue();
                DownloadEventConfig downloadEventConfigM46913i4 = m46913i(iIntValue);
                if (downloadEventConfigM46913i4 == null) {
                    downloadEventConfigM46913i4 = m46912i(map.get("downloadEventConfig"));
                }
                DownloadEventConfig downloadEventConfig4 = downloadEventConfigM46913i4;
                DownloadController downloadControllerM46908dt5 = m46908dt(iIntValue);
                if (downloadControllerM46908dt5 == null) {
                    downloadControllerM46908dt5 = m46934w(map.get("downloadController"));
                }
                OnItemClickListener onItemClickListenerM46910fo = m46910fo(map.get("itemClickListener"));
                IDownloadButtonClickListener iDownloadButtonClickListenerM46936z3 = m46936z(map.get("downloadButtonClickListener"));
                Activity activity3 = getActivity(map.get("activity"));
                boolean zM46916mj2 = m46916mj(map.get("open_market_in_app"));
                if ((downloadControllerM46908dt5 instanceof AdDownloadController) && activity3 != null && zM46916mj2) {
                    ((AdDownloadController) downloadControllerM46908dt5).setWeakActivity(activity3);
                }
                C9727lg.m46853a().m37752vf(downloadUrl2, jLongValue2, iIntValue3, downloadEventConfig4, downloadControllerM46908dt5, onItemClickListenerM46910fo, iDownloadButtonClickListenerM46936z3);
                break;
            case 18:
                T t = (T) Boolean.valueOf(C9727lg.m46853a().m37741i().mo37727vf(downloadModelM46918t == null ? ((Long) map.get("id")).longValue() : downloadModelM46918t.getId(), iIntValue));
                m46923vf(iIntValue);
                break;
            case 19:
                break;
            case 23:
                if (((Boolean) map.get("mateIsEmpty")).booleanValue()) {
                    AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
                    this.f43787t.put(Integer.valueOf(iIntValue), builder);
                    this.f43783dt.put(Integer.valueOf(iIntValue), builder.build());
                } else {
                    m46928vf(iIntValue, map);
                }
                break;
            case 24:
                m46927vf(iIntValue, (String) map.get("appIcon"), (String) map.get("appName"), (String) map.get("packageName"));
                break;
            case 25:
                m46925vf(iIntValue, ((Integer) map.get("autoOpen")).intValue(), ((Integer) map.get("downloadMode")).intValue(), ((Boolean) map.get("isHaveDownloadSdkConfig")).booleanValue(), ((Boolean) map.get("isEnableAH")).booleanValue(), ((Boolean) map.get("isEnableAM")).booleanValue());
                break;
            case 26:
                m46924vf(iIntValue, ((Integer) map.get("downloadMode")).intValue());
                break;
            case 28:
                m46929vf(iIntValue, ((Boolean) map.get("isEnableOppoAutoDownload")).booleanValue(), m46911g(map.get("downloadMarketInterceptor")));
                break;
            case 29:
                m46919t(iIntValue, map);
                break;
            case 30:
                setDownloadScene(iIntValue, ((Integer) map.get("downloadScene")).intValue());
                break;
            case 31:
                setIsShowToast(iIntValue, ((Boolean) map.get("isShowToast")).booleanValue());
                break;
            case 32:
                m46905a(iIntValue, map);
                break;
            case 44:
                setLinkMode(iIntValue, ((Integer) map.get("linkMode")).intValue());
                break;
            case 46:
                setEnableShowComplianceDialog(iIntValue, ((Boolean) map.get("enableShowComplianceDialog")).booleanValue());
                break;
            case 49:
                setIsAutoDownloadOnCardShow(iIntValue, ((Boolean) map.get("isAutoDownloadOnCardShow")).booleanValue());
                break;
            case 50:
                setEnableNewActivity(iIntValue, ((Boolean) map.get("enableNewActivity")).booleanValue());
                break;
            case 53:
                setExtraObject(iIntValue, map.get("extraObject"));
                break;
            case 54:
                setExtraJson(iIntValue, (JSONObject) map.get("extraJson"));
                break;
            case 56:
                m46909dt(iIntValue, map);
                break;
            case 72:
                setExtraEventObject(iIntValue, map.get("extraEventObject"));
                break;
            case 73:
                setClickButtonTag(iIntValue, (String) map.get("clickButtonTag"));
                break;
            case 74:
                setEventConfigExtraJson(iIntValue, (JSONObject) map.get("eventConfigExtraJson"));
                break;
            case 75:
                setParamsJson(iIntValue, (JSONObject) map.get("paramsJson"));
                break;
            case 76:
                setClickItemTag(iIntValue, (String) map.get("clickItemTag"));
                break;
            case 78:
                setRefer(iIntValue, (String) map.get("refer"));
                break;
            case 79:
                setQuickAppEventTag(iIntValue, (String) map.get("quickAppEventTag"));
                break;
            case 80:
                m46914i(iIntValue, map);
                break;
            case 98:
                forceWifi(iIntValue);
                break;
            case 100:
                forceHideToast(iIntValue);
                break;
            case 101:
                forceHideNotification(iIntValue);
                break;
            case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                setMd5(iIntValue, (String) map.get("md5"));
                break;
            case SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA /* 124 */:
                setExpectFileLength(iIntValue, ((Long) map.get("expectFileLength")).longValue());
                break;
            case 125:
                setNeedWifi(iIntValue, ((Boolean) map.get("needWifi")).booleanValue());
                break;
            case ScanResult.TX_POWER_NOT_PRESENT /* 127 */:
                setExtraValue(iIntValue, ((Long) map.get("extraValue")).longValue());
                break;
            case 128:
                setAppName(iIntValue, (String) map.get("appName"));
                break;
            case 129:
                setExtra(iIntValue, (JSONObject) map.get("extraJson"));
                break;
            case 130:
                setStartToast(iIntValue, (String) map.get("startToast"));
                break;
            case 131:
                setSdkMonitorScene(iIntValue, (String) map.get("sdkMonitorScene"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_MEDIA_CODEC_SIDE_DATA /* 132 */:
                setId(iIntValue, ((Long) map.get("id")).longValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_DISABLE_ACCURATE_START /* 133 */:
                setIsAd(iIntValue, ((Boolean) map.get("isAd")).booleanValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_MAX_FPS /* 134 */:
                setModelType(iIntValue, ((Integer) map.get("modelType")).intValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_START_OFFSET /* 135 */:
                setLogExtra(iIntValue, (String) map.get("logExtra"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SET_PIPE_DECLARE_LENGTH /* 136 */:
                setPackageName(iIntValue, (String) map.get("packageName"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LOOP_START_TIME /* 137 */:
                setAppIcon(iIntValue, (String) map.get("appIcon"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_RENDER_DEVICE /* 139 */:
                setClickTrackUrl(iIntValue, (List) map.get("clickTrackUrl"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_AUDIO_CODEC_ID /* 140 */:
                setDownloadUrl(iIntValue, (String) map.get("downloadUrl"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_VIDEO_CODEC_ID /* 141 */:
                setBackupUrls(iIntValue, (List) map.get("backupUrls"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_META_DATA_INFO /* 142 */:
                setNotificationJumpUrl(iIntValue, (String) map.get("notificationJumpUrl"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SEEK_END_ENABLE /* 143 */:
                setMimeType(iIntValue, (String) map.get("mimeType"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SPADE /* 144 */:
                setHeaders(iIntValue, (Map) map.get("headers"));
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_SINGLE_PLAY_DOWNLOAD_BYTES /* 145 */:
                setIsShowNotification(iIntValue, ((Boolean) map.get("isShowNotification")).booleanValue());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_LAZY_SEEK /* 146 */:
                setFilePath(iIntValue, (String) map.get("filePath"));
                break;
            case 147:
                setFileName(iIntValue, (String) map.get("fileName"));
                break;
            case 148:
                setNeedIndependentProcess(iIntValue, ((Boolean) map.get("isNeedIndependentProcess")).booleanValue());
                break;
            case Opcodes.FCMPL /* 149 */:
                setVersionCode(iIntValue, ((Integer) map.get("versionCode")).intValue());
                break;
            case 150:
                setVersionName(iIntValue, (String) map.get("versionName"));
                break;
            case 151:
                setQuickAppModel(iIntValue, new C6984dt.vf().m26766vf((String) map.get("quickAppModelOpenUrl")).m26765a((String) map.get("quickAppModelExtraData")).m26767vf());
                break;
            case MediaPlayer.MEDIA_PLAYER_OPTION_GET_CLOCK_DIFF /* 152 */:
                setAutoInstallWithoutNotification(iIntValue, ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue());
                break;
            case 153:
                setFunnelType(iIntValue, ((Integer) map.get("funnelType")).intValue());
                break;
            case 154:
                m46926vf(iIntValue, m46911g(map.get("downloadMarketInterceptor")));
                break;
            case 157:
                Object obj2 = map.get("s");
                if (obj2 instanceof Service) {
                    C9018t.m42271vf((Context) obj2);
                }
                break;
            case 158:
                try {
                    Object obj3 = map.get("i");
                    map.get("c");
                    if (obj3 instanceof Intent) {
                        if (TextUtils.equals(((Intent) obj3).getAction(), "com.csj.install")) {
                            m46930vf((Intent) obj3);
                        } else {
                            ((Intent) obj3).setComponent(new ComponentName(C9018t.m42238k(), (Class<?>) DownloadHandlerService.class));
                            C9018t.m42238k().startService((Intent) obj3);
                        }
                    }
                } catch (Exception e) {
                    C10944h.m53426vf().m53487vf("start_service", e);
                }
                break;
            case 160:
                m46931vf(map);
                break;
            case 162:
                Object obj4 = map.get("listener");
                if (obj4 instanceof C11074a) {
                    C9727lg.m46873vf((C11074a) obj4);
                }
                break;
        }
        return null;
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private void m46930vf(Intent intent) {
        String str;
        intent.getAction();
        int intExtra = intent.getIntExtra("extra_click_download_ids", -1);
        intent.getIntExtra("extra_click_download_type", -1);
        intent.getStringExtra("extra_tag");
        String stringExtra = intent.getStringExtra("extra_value");
        String stringExtra2 = intent.getStringExtra("extra_log_extra");
        String stringExtra3 = intent.getStringExtra("extra_package_name");
        boolean zM54478a = C11136po.m54478a(stringExtra3);
        NotificationManager notificationManager = (NotificationManager) this.f43782a.getSystemService(RemoteMessageConst.NOTIFICATION);
        C9871vf c9871vf = new C9871vf();
        c9871vf.m47453mj(stringExtra);
        c9871vf.m47446dt(stringExtra2);
        c9871vf.m47455t(stringExtra3);
        String str2 = "success";
        if (zM54478a) {
            C9028g.m42359vf(stringExtra3);
            str = "open";
        } else {
            if (!C9693dt.m46295vf(this.f43782a, intExtra)) {
                str2 = AKBaseAbility.CALLBACK_FAILURE;
            }
            str = "install";
        }
        C7173i.m29395vf(RemoteMessageConst.NOTIFICATION, c9871vf, str, "click_other", null, str2);
        notificationManager.cancel(m46933w(intExtra));
    }

    /* JADX INFO: renamed from: vf */
    private void m46926vf(int i, DownloadMarketInterceptor downloadMarketInterceptor) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return;
        }
        adDownloadControllerM46908dt.setDownloadMarketInterceptor(downloadMarketInterceptor);
    }

    /* JADX INFO: renamed from: vf */
    private static boolean m46932vf(IDownloadButtonClickListener iDownloadButtonClickListener) {
        if (iDownloadButtonClickListener == null) {
            return false;
        }
        if (TextUtils.equals(C9414td.f41937y, BuildConfig.FLAVOR)) {
            return m46906a();
        }
        return true;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m46906a() {
        Field declaredField;
        try {
            try {
                declaredField = C8270dt.class.getDeclaredField("a");
                declaredField.setAccessible(true);
            } catch (Exception unused) {
                Field declaredField2 = C8270dt.class.getDeclaredField(C7325vf.f30915vf);
                declaredField2.setAccessible(true);
                Object obj = declaredField2.get(null);
                if (obj instanceof Integer) {
                    int iIntValue = ((Integer) obj).intValue();
                    return iIntValue > 107000925 || (iIntValue <= 4061200 && iIntValue > 3000000);
                }
            }
        } catch (Exception unused2) {
        }
        return declaredField.get(null) instanceof Integer;
    }

    public void init(Bundle bundle) {
        C9727lg.m46871vf(this.f43782a);
        m46922vf();
    }

    /* JADX INFO: renamed from: a */
    private DownloadStatusChangeListener m46903a(Object obj) {
        if (obj instanceof DownloadStatusChangeListener) {
            return (DownloadStatusChangeListener) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private InterfaceC7633a m46917t(Object obj) {
        if (obj instanceof InterfaceC7633a) {
            return (InterfaceC7633a) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: dt */
    private DownloadModel m46907dt(Object obj) {
        if (obj instanceof DownloadModel) {
            return (DownloadModel) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private DownloadEventConfig m46912i(Object obj) {
        if (obj instanceof DownloadEventConfig) {
            return (DownloadEventConfig) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    private DownloadController m46934w(Object obj) {
        if (obj instanceof DownloadController) {
            return (DownloadController) obj;
        }
        return null;
    }

    private Activity getActivity(Object obj) {
        if (obj instanceof Activity) {
            return (Activity) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: mj */
    private boolean m46916mj(Object obj) {
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: y */
    private C11076vf m46935y(Object obj) {
        if (obj instanceof Function) {
            return new C11076vf(obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private DownloadMarketInterceptor m46911g(Object obj) {
        if (obj instanceof DownloadMarketInterceptor) {
            return (DownloadMarketInterceptor) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: fo */
    private OnItemClickListener m46910fo(Object obj) {
        if (obj instanceof OnItemClickListener) {
            return (OnItemClickListener) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: z */
    private IDownloadButtonClickListener m46936z(Object obj) {
        if (obj instanceof IDownloadButtonClickListener) {
            return (IDownloadButtonClickListener) obj;
        }
        return null;
    }

    /* JADX INFO: renamed from: vf */
    private AdDownloadModel.Builder m46921vf(long j, String str, boolean z, boolean z2, String str2, JSONObject jSONObject, JSONObject jSONObject2, String str3, String str4, String str5, String str6, boolean z3, String str7, String str8, String str9) {
        AdDownloadModel.Builder fileUriProvider = new AdDownloadModel.Builder().setAdId(j).setAppIcon(str).setIsShowNotification(z).setAutoInstallWithoutNotification(z2).setLogExtra(str2).setExtra(jSONObject).setDistinctDir(true).setIsAd(true).setFileUriProvider(new IDownloadFileUriProvider() { // from class: com.byazt.rd.qa.1
            @Override // com.byazt.p535n.IDownloadFileUriProvider
            public Uri getUriForFile(String str10, String str11) {
                return C9729qa.this.m46937vf(str10, str11);
            }
        });
        if (jSONObject2 != null) {
            fileUriProvider.setDownloadSettings(jSONObject2);
        }
        if (!TextUtils.isEmpty(str3)) {
            fileUriProvider.setFilePath(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            fileUriProvider.setDownloadUrl(str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            fileUriProvider.setAppName(str5);
        }
        if (!TextUtils.isEmpty(str6)) {
            fileUriProvider.setPackageName(str6);
        }
        fileUriProvider.setNeedIndependentProcess(z3);
        fileUriProvider.setDeepLink(m46920vf(j, str7, str8, str9));
        return fileUriProvider;
    }

    /* JADX INFO: renamed from: vf */
    private void m46931vf(Map<String, Object> map) {
        Function<SparseArray<Object>, Object> functionM46922vf = m46922vf();
        if (functionM46922vf == null) {
            C8826qa.m41125dt("xgc_dl", "false");
            return;
        }
        try {
            Map map2 = (Map) functionM46922vf.apply(C9289dt.m43885vf().m43888vf(161).m43890vf(Map.class).m43889vf(0, map).m43887a());
            if (map2 != null) {
                Notification notification = (Notification) map2.get(RemoteMessageConst.NOTIFICATION);
                NotificationManager notificationManager = (NotificationManager) C9390c.getContext().getSystemService(RemoteMessageConst.NOTIFICATION);
                Object obj = map.get("install_download_id");
                notificationManager.notify(m46933w(obj instanceof Integer ? ((Integer) obj).intValue() : 0), notification);
            }
        } catch (Throwable th) {
            C8826qa.m41125dt("xgc_dl", "e:" + th.getMessage());
            C10944h.m53426vf().m53487vf("csj_install_notification", th);
        }
    }

    /* JADX INFO: renamed from: vf */
    public Map<String, Object> m46938vf(Object obj) {
        HashMap map = new HashMap();
        map.put("params", obj);
        Function<SparseArray<Object>, Object> functionM46922vf = m46922vf();
        if (functionM46922vf == null) {
            return null;
        }
        return (Map) functionM46922vf.apply(C9289dt.m43885vf().m43888vf(156).m43890vf(Map.class).m43889vf(0, map).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    public Uri m46937vf(String str, String str2) {
        HashMap map = new HashMap();
        map.put("custom_authority", str);
        map.put("custom_file_path", str2);
        Function<SparseArray<Object>, Object> functionM46922vf = m46922vf();
        if (functionM46922vf == null) {
            return null;
        }
        return (Uri) functionM46922vf.apply(C9289dt.m43885vf().m43888vf(155).m43890vf(Uri.class).m43889vf(0, map).m43887a());
    }

    /* JADX INFO: renamed from: vf */
    private DeepLink m46920vf(long j, String str, String str2, String str3) {
        DeepLink deepLink = new DeepLink();
        deepLink.setId(j);
        deepLink.setOpenUrl(str);
        deepLink.setWebTitle(str2);
        deepLink.setWebUrl(str3);
        return deepLink;
    }

    /* JADX INFO: renamed from: vf */
    private void m46927vf(int i, String str, String str2, String str3) {
        AdDownloadModel.Builder builderM46904a = m46904a(i);
        if (builderM46904a == null) {
            return;
        }
        this.f43783dt.put(Integer.valueOf(i), builderM46904a.setAppIcon(str).setAppName(str2).setPackageName(str3).build());
    }

    /* JADX INFO: renamed from: vf */
    private void m46928vf(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        AdDownloadModel.Builder builderM46921vf = m46921vf(((Long) map.get("id")).longValue(), (String) map.get("appIcon"), ((Boolean) map.get("isShowNotification")).booleanValue(), ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue(), (String) map.get("logExtra"), (JSONObject) map.get("extraJson"), (JSONObject) map.get("downloadSettings"), (String) map.get("filePath"), (String) map.get("downloadUrl"), (String) map.get("appName"), (String) map.get("packageName"), ((Boolean) map.get("isNeedIndependentProcess")).booleanValue(), (String) map.get(XQRichTextView.E_OPEN_URL), (String) map.get("webTitle"), (String) map.get("webUrl"));
        this.f43787t.put(Integer.valueOf(i), builderM46921vf);
        this.f43783dt.put(Integer.valueOf(i), builderM46921vf.build());
    }

    /* JADX INFO: renamed from: vf */
    private void m46925vf(int i, int i2, int i3, boolean z, boolean z2, boolean z3) {
        AdDownloadController.Builder isAddToDownloadManage = new AdDownloadController.Builder().setLinkMode(i2).setDownloadMode(i3).setIsEnableBackDialog(true).setIsAddToDownloadManage(false);
        this.f43785i.put(Integer.valueOf(i), isAddToDownloadManage);
        if (z) {
            isAddToDownloadManage.setEnableAH(z2);
            isAddToDownloadManage.setEnableAM(z3);
        }
        this.f43788w.put(Integer.valueOf(i), isAddToDownloadManage.build());
    }

    /* JADX INFO: renamed from: a */
    private void m46905a(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        int iIntValue = ((Integer) map.get("linkMode")).intValue();
        int iIntValue2 = ((Integer) map.get("downloadMode")).intValue();
        boolean zBooleanValue = ((Boolean) map.get("isEnableBackDialog")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) map.get("isAddToDownloadManage")).booleanValue();
        map.get("extraOperation");
        boolean zBooleanValue3 = ((Boolean) map.get("shouldUseNewWebView")).booleanValue();
        int iIntValue3 = ((Integer) map.get("interceptFlag")).intValue();
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        Object obj = map.get("extraObject");
        boolean zBooleanValue4 = ((Boolean) map.get("enableShowComplianceDialog")).booleanValue();
        boolean zBooleanValue5 = ((Boolean) map.get("isAutoDownloadOnCardShow")).booleanValue();
        boolean zBooleanValue6 = ((Boolean) map.get("enableNewActivity")).booleanValue();
        boolean zBooleanValue7 = ((Boolean) map.get("isEnableAH")).booleanValue();
        boolean zBooleanValue8 = ((Boolean) map.get("isEnableAM")).booleanValue();
        AdDownloadController.Builder enableOppoAutoDownload = new AdDownloadController.Builder().setLinkMode(iIntValue).setDownloadMode(iIntValue2).setIsEnableBackDialog(zBooleanValue).setIsAddToDownloadManage(zBooleanValue2).setShouldUseNewWebView(zBooleanValue3).setInterceptFlag(iIntValue3).setExtraJson(jSONObject).setExtraObject(obj).setEnableShowComplianceDialog(zBooleanValue4).setIsAutoDownloadOnCardShow(zBooleanValue5).setEnableNewActivity(zBooleanValue6).setEnableAH(zBooleanValue7).setEnableAM(zBooleanValue8).setEnableOppoAutoDownload(((Boolean) map.get("isEnableOppoAutoDownload")).booleanValue());
        this.f43785i.put(Integer.valueOf(i), enableOppoAutoDownload);
        this.f43788w.put(Integer.valueOf(i), enableOppoAutoDownload.build());
    }

    /* JADX INFO: renamed from: vf */
    private void m46924vf(int i, int i2) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return;
        }
        adDownloadControllerM46908dt.setDownloadMode(i2);
    }

    /* JADX INFO: renamed from: mj */
    private int m46915mj(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return 0;
        }
        return adDownloadControllerM46908dt.getDownloadMode();
    }

    /* JADX INFO: renamed from: t */
    private void m46919t(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = (String) map.get("clickButtonTag");
        String str2 = (String) map.get("clickItemTag");
        String str3 = (String) map.get("clickStartLabel");
        String str4 = (String) map.get("clickContinueLabel");
        String str5 = (String) map.get("clickPauseLabel");
        String str6 = (String) map.get("storageDenyLabel");
        String str7 = (String) map.get("clickInstallLabel");
        boolean zBooleanValue = ((Boolean) map.get("isEnableClickEvent")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) map.get("isEnableV3Event")).booleanValue();
        JSONObject jSONObject = (JSONObject) map.get("extraEventObject");
        AdDownloadEventConfig.Builder isEnableV3Event = new AdDownloadEventConfig.Builder().setClickButtonTag(str).setClickItemTag(str2).setClickStartLabel(str3).setClickContinueLabel(str4).setClickPauseLabel(str5).setStorageDenyLabel(str6).setClickInstallLabel(str7).setIsEnableClickEvent(zBooleanValue).setIsEnableV3Event(zBooleanValue2);
        this.f43786mj.put(Integer.valueOf(i), isEnableV3Event);
        if (jSONObject != null) {
            isEnableV3Event.setExtraEventObject(jSONObject);
        }
        this.f43789y.put(Integer.valueOf(i), isEnableV3Event.build());
    }

    /* JADX INFO: renamed from: dt */
    private void m46909dt(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = (String) map.get("clickButtonTag");
        String str2 = (String) map.get("clickItemTag");
        String str3 = (String) map.get("clickLabel");
        int iIntValue = ((Integer) map.get("downloadScene")).intValue();
        String str4 = (String) map.get("refer");
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        JSONObject jSONObject2 = (JSONObject) map.get("paramsJson");
        String str5 = (String) map.get("clickStartLabel");
        String str6 = (String) map.get("clickContinueLabel");
        String str7 = (String) map.get("clickPauseLabel");
        String str8 = (String) map.get("storageDenyLabel");
        String str9 = (String) map.get("clickInstallLabel");
        boolean zBooleanValue = ((Boolean) map.get("isEnableClickEvent")).booleanValue();
        boolean zBooleanValue2 = ((Boolean) map.get("isEnableV3Event")).booleanValue();
        JSONObject jSONObject3 = (JSONObject) map.get("extraEventObject");
        AdDownloadEventConfig.Builder paramsJson = new AdDownloadEventConfig.Builder().setClickButtonTag(str).setClickItemTag(str2).setClickLabel(str3).setClickStartLabel(str5).setClickContinueLabel(str6).setClickPauseLabel(str7).setStorageDenyLabel(str8).setClickInstallLabel(str9).setIsEnableClickEvent(zBooleanValue).setDownloadScene(iIntValue).setIsEnableV3Event(zBooleanValue2).setRefer(str4).setExtraJson(jSONObject).setParamsJson(jSONObject2);
        this.f43786mj.put(Integer.valueOf(i), paramsJson);
        if (jSONObject3 != null) {
            paramsJson.setExtraEventObject(jSONObject3);
        }
        this.f43789y.put(Integer.valueOf(i), paramsJson.build());
    }

    public int getLinkMode(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return 0;
        }
        return adDownloadControllerM46908dt.getLinkMode();
    }

    public boolean isEnableBackDialog(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.isEnableBackDialog();
    }

    public boolean isAddToDownloadManage(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.isAddToDownloadManage();
    }

    public Object getExtraClickOperation(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return null;
        }
        return adDownloadControllerM46908dt.getExtraClickOperation();
    }

    public boolean isEnableMultipleDownload(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.isEnableMultipleDownload();
    }

    public int getDownloadChunkCount(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return 1;
        }
        return adDownloadControllerM46908dt.getDowloadChunkCount();
    }

    public boolean shouldUseNewWebView(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.shouldUseNewWebView();
    }

    public int getInterceptFlag(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return 0;
        }
        return adDownloadControllerM46908dt.getInterceptFlag();
    }

    public JSONObject getExtraJson(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return null;
        }
        return adDownloadControllerM46908dt.getExtraJson();
    }

    public Object getExtraObject(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return null;
        }
        return adDownloadControllerM46908dt.getExtraObject();
    }

    public void setLinkMode(int i, int i2) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return;
        }
        adDownloadControllerM46908dt.setLinkMode(i2);
    }

    public boolean enableShowComplianceDialog(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.enableShowComplianceDialog();
    }

    public void setEnableShowComplianceDialog(int i, boolean z) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return;
        }
        adDownloadControllerM46908dt.setEnableShowComplianceDialog(z);
    }

    public boolean isAutoDownloadOnCardShow(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.isAutoDownloadOnCardShow();
    }

    public boolean enableNewActivity(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.enableNewActivity();
    }

    public void setIsAutoDownloadOnCardShow(int i, boolean z) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return;
        }
        adDownloadControllerM46908dt.setIsAutoDownloadOnCardShow(z);
    }

    public void setEnableNewActivity(int i, boolean z) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (this.f43788w == null) {
            return;
        }
        adDownloadControllerM46908dt.setEnableNewActivity(z);
    }

    public boolean enableAH(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.enableAH();
    }

    public boolean enableAM(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.enableAM();
    }

    public void setExtraObject(int i, Object obj) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return;
        }
        adDownloadControllerM46908dt.setExtraObject(obj);
    }

    public void setExtraJson(int i, JSONObject jSONObject) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return;
        }
        adDownloadControllerM46908dt.setExtraJson(jSONObject);
    }

    public boolean enableOppoAutoDownload(int i) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return false;
        }
        return adDownloadControllerM46908dt.enableOppoAutoDownload();
    }

    /* JADX INFO: renamed from: vf */
    private void m46929vf(int i, boolean z, DownloadMarketInterceptor downloadMarketInterceptor) {
        AdDownloadController adDownloadControllerM46908dt = m46908dt(i);
        if (adDownloadControllerM46908dt == null) {
            return;
        }
        try {
            adDownloadControllerM46908dt.setDownloadMarketInterceptor(downloadMarketInterceptor);
            adDownloadControllerM46908dt.setEnableOppoAutoDownload(z);
        } catch (Throwable unused) {
        }
    }

    public String getRefer(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getRefer();
    }

    public String getClickButtonTag(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getClickButtonTag();
    }

    public String getClickItemTag(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getClickItemTag();
    }

    public String getClickLabel(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getClickLabel();
    }

    public String getClickStartLabel(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getClickStartLabel();
    }

    public String getClickPauseLabel(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getClickPauseLabel();
    }

    public String getClickContinueLabel(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getClickPauseLabel();
    }

    public String getClickInstallLabel(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getClickInstallLabel();
    }

    public String getStorageDenyLabel(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return "";
        }
        return adDownloadEventConfigM46913i.getStorageDenyLabel();
    }

    public Object getExtraEventObject(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return null;
        }
        return adDownloadEventConfigM46913i.getExtraEventObject();
    }

    public int getDownloadScene(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return 0;
        }
        return adDownloadEventConfigM46913i.getDownloadScene();
    }

    public boolean isEnableClickEvent(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return true;
        }
        return adDownloadEventConfigM46913i.isEnableClickEvent();
    }

    public boolean isEnableV3Event(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return false;
        }
        return adDownloadEventConfigM46913i.isEnableV3Event();
    }

    public JSONObject getEventConfigExtraJson(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return null;
        }
        return adDownloadEventConfigM46913i.getExtraJson();
    }

    public JSONObject getParamsJson(int i) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return null;
        }
        return adDownloadEventConfigM46913i.getParamsJson();
    }

    public void setExtraEventObject(int i, Object obj) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return;
        }
        adDownloadEventConfigM46913i.setExtraEventObject(obj);
    }

    public void setClickButtonTag(int i, String str) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return;
        }
        adDownloadEventConfigM46913i.setClickButtonTag(str);
    }

    public void setEventConfigExtraJson(int i, JSONObject jSONObject) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return;
        }
        adDownloadEventConfigM46913i.setExtraJson(jSONObject);
    }

    public void setParamsJson(int i, JSONObject jSONObject) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return;
        }
        adDownloadEventConfigM46913i.setParamsJson(jSONObject);
    }

    public void setClickItemTag(int i, String str) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return;
        }
        adDownloadEventConfigM46913i.setClickItemTag(str);
    }

    public void setDownloadScene(int i, int i2) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return;
        }
        adDownloadEventConfigM46913i.setDownloadScene(i2);
    }

    public void setRefer(int i, String str) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return;
        }
        adDownloadEventConfigM46913i.setRefer(str);
    }

    public void setQuickAppEventTag(int i, String str) {
        AdDownloadEventConfig adDownloadEventConfigM46913i = m46913i(i);
        if (adDownloadEventConfigM46913i == null) {
            return;
        }
        adDownloadEventConfigM46913i.setQuickAppEventTag(str);
    }

    /* JADX INFO: renamed from: i */
    private void m46914i(int i, Map<String, Object> map) {
        if (map == null || map.size() <= 0) {
            return;
        }
        long jLongValue = ((Long) map.get("expectFileLength")).longValue();
        String str = (String) map.get("md5");
        long jLongValue2 = ((Long) map.get("extraValue")).longValue();
        boolean zBooleanValue = ((Boolean) map.get("isAd")).booleanValue();
        int iIntValue = ((Integer) map.get("modelType")).intValue();
        List<String> list = (List) map.get("clickTrackUrl");
        List<String> list2 = (List) map.get("backupUrls");
        String str2 = (String) map.get("notificationJumpUrl");
        String str3 = (String) map.get("mimeType");
        Map<String, String> map2 = (Map) map.get("headers");
        boolean zBooleanValue2 = ((Boolean) map.get("isShowToast")).booleanValue();
        boolean zBooleanValue3 = ((Boolean) map.get("needWifi")).booleanValue();
        String str4 = (String) map.get("fileName");
        int iIntValue2 = ((Integer) map.get("versionCode")).intValue();
        String str5 = (String) map.get("versionName");
        String str6 = (String) map.get("quickAppModelOpenUrl");
        C6984dt c6984dtM26767vf = new C6984dt.vf().m26766vf(str6).m26765a((String) map.get("quickAppModelExtraData")).m26767vf();
        int iIntValue3 = ((Integer) map.get("executorGroup")).intValue();
        String str7 = (String) map.get("startToast");
        String str8 = (String) map.get("sdkMonitorScene");
        boolean zBooleanValue4 = ((Boolean) map.get("autoInstall")).booleanValue();
        boolean zBooleanValue5 = ((Boolean) map.get("distinctDir")).booleanValue();
        boolean zBooleanValue6 = ((Boolean) map.get("enablePause")).booleanValue();
        long jLongValue3 = ((Long) map.get("id")).longValue();
        String str9 = (String) map.get("appIcon");
        boolean zBooleanValue7 = ((Boolean) map.get("isShowNotification")).booleanValue();
        boolean zBooleanValue8 = ((Boolean) map.get("isAutoInstallWithoutNotification")).booleanValue();
        String str10 = (String) map.get("logExtra");
        JSONObject jSONObject = (JSONObject) map.get("extraJson");
        JSONObject jSONObject2 = (JSONObject) map.get("downloadSettings");
        String str11 = (String) map.get("filePath");
        String str12 = (String) map.get("downloadUrl");
        String str13 = (String) map.get("appName");
        String str14 = (String) map.get("packageName");
        boolean zBooleanValue9 = ((Boolean) map.get("isNeedIndependentProcess")).booleanValue();
        String str15 = (String) map.get(XQRichTextView.E_OPEN_URL);
        String str16 = (String) map.get("webTitle");
        String str17 = (String) map.get("webUrl");
        AdDownloadModel.Builder fileUriProvider = new AdDownloadModel.Builder().setExpectFileLength(jLongValue).setMd5(str).setId(jLongValue3).setExtraValue(jLongValue2).setIsAd(zBooleanValue).setModelType(iIntValue).setLogExtra(str10).setAppIcon(str9).setBackupUrls(list2).setNotificationJumpUrl(str2).setClickTrackUrl(list).setMimeType(str3).setHeaders(map2).setIsShowToast(zBooleanValue2).setIsShowNotification(zBooleanValue7).setNeedWifi(zBooleanValue3).setFileName(str4).setVersionCode(iIntValue2).setVersionName(str5).setQuickAppModel(c6984dtM26767vf).setAutoInstallWithoutNotification(zBooleanValue8).setExecutorGroup(iIntValue3).setStartToast(str7).setSdkMonitorScene(str8).setAutoInstall(zBooleanValue4).setDistinctDir(zBooleanValue5).setEnablePause(zBooleanValue6).setExtra(jSONObject).setFileUriProvider(new IDownloadFileUriProvider() { // from class: com.byazt.rd.qa.2
            @Override // com.byazt.p535n.IDownloadFileUriProvider
            public Uri getUriForFile(String str18, String str19) {
                return C9729qa.this.m46937vf(str18, str19);
            }
        });
        if (jSONObject2 != null) {
            fileUriProvider.setDownloadSettings(jSONObject2);
        }
        if (!TextUtils.isEmpty(str11)) {
            fileUriProvider.setFilePath(str11);
        }
        if (!TextUtils.isEmpty(str12)) {
            fileUriProvider.setDownloadUrl(str12);
        }
        if (!TextUtils.isEmpty(str13)) {
            fileUriProvider.setAppName(str13);
        }
        if (!TextUtils.isEmpty(str14)) {
            fileUriProvider.setPackageName(str14);
        }
        fileUriProvider.setNeedIndependentProcess(zBooleanValue9);
        fileUriProvider.setDeepLink(m46920vf(jLongValue3, str15, str16, str17));
        this.f43787t.put(Integer.valueOf(i), fileUriProvider);
        this.f43783dt.put(Integer.valueOf(i), fileUriProvider.build());
    }

    public long getId(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return 0L;
        }
        return adDownloadModelM46918t.getId();
    }

    public String getMd5(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getMd5();
    }

    public long getExpectFileLength(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return 0L;
        }
        return adDownloadModelM46918t.getExpectFileLength();
    }

    public long getExtraValue(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return 0L;
        }
        return adDownloadModelM46918t.getExtraValue();
    }

    public String getDownloadUrl(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getDownloadUrl();
    }

    public List<String> getBackupUrls(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.getBackupUrls();
    }

    public String getNotificationJumpUrl(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getNotificationJumpUrl();
    }

    public String getName(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getName();
    }

    public String getMimeType(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getMimeType();
    }

    public Map<String, String> getHeaders(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.getHeaders();
    }

    public boolean isShowToast(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return true;
        }
        return adDownloadModelM46918t.isShowToast();
    }

    public boolean isShowNotification(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return true;
        }
        return adDownloadModelM46918t.isShowNotification();
    }

    public boolean isNeedWifi(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return false;
        }
        return adDownloadModelM46918t.isNeedWifi();
    }

    public boolean isInExternalPublicDir(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return false;
        }
        return adDownloadModelM46918t.isInExternalPublicDir();
    }

    public boolean isVisibleInDownloadsUi(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return false;
        }
        return adDownloadModelM46918t.isInExternalPublicDir();
    }

    public String getFilePath(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getFilePath();
    }

    public String getFileName(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getFileName();
    }

    public void forceWifi(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.forceWifi();
    }

    public JSONObject getDownloadSettings(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.getDownloadSettings();
    }

    public void forceHideToast(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.forceHideToast();
    }

    public void forceHideNotification(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.forceHideNotification();
    }

    public boolean needIndependentProcess(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return false;
        }
        return adDownloadModelM46918t.needIndependentProcess();
    }

    public int getVersionCode(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return 0;
        }
        return adDownloadModelM46918t.getVersionCode();
    }

    public String getVersionName(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getVersionName();
    }

    public boolean isAd(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return true;
        }
        return adDownloadModelM46918t.isAd();
    }

    public String getLogExtra(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getLogExtra();
    }

    public String getPackageName(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getPackageName();
    }

    public String getAppIcon(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getAppIcon();
    }

    public DeepLink getDeepLink(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.getDeepLink();
    }

    public List<String> getClickTrackUrl(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.getClickTrackUrl();
    }

    public JSONObject getExtra(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.getExtra();
    }

    public int getModelType(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return 0;
        }
        return adDownloadModelM46918t.getModelType();
    }

    public C6984dt getQuickAppModel(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.getQuickAppModel();
    }

    public boolean autoInstallWithoutNotification(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return false;
        }
        return adDownloadModelM46918t.autoInstallWithoutNotification();
    }

    public boolean shouldDownloadWithPatchApply(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return C8991a.m42084vf(C8187vf.m37105vf(getDownloadSettings(i)), getMimeType(i));
        }
        return adDownloadModelM46918t.shouldDownloadWithPatchApply();
    }

    public int getExecutorGroup(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return 2;
        }
        return adDownloadModelM46918t.getExecutorGroup();
    }

    public int getFunnelType(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return 1;
        }
        return adDownloadModelM46918t.getFunnelType();
    }

    public String getStartToast(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getStartToast();
    }

    public String getSdkMonitorScene(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return "";
        }
        return adDownloadModelM46918t.getStartToast();
    }

    public boolean isAutoInstall(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return true;
        }
        return adDownloadModelM46918t.isAutoInstall();
    }

    public boolean distinctDir(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return false;
        }
        return adDownloadModelM46918t.distinctDir();
    }

    public boolean enablePause(int i) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return true;
        }
        return adDownloadModelM46918t.enablePause();
    }

    public void setMd5(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setMd5(str);
    }

    public void setExpectFileLength(int i, long j) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setExpectFileLength(j);
    }

    public void setNeedWifi(int i, boolean z) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setNeedWifi(z);
    }

    public void setIsShowToast(int i, boolean z) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setIsShowToast(z);
    }

    public void setExtraValue(int i, long j) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setExtraValue(j);
    }

    public void setAppName(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setAppName(str);
    }

    public void setExtra(int i, JSONObject jSONObject) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setExtra(jSONObject);
    }

    public void setStartToast(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setStartToast(str);
    }

    public void setSdkMonitorScene(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return;
        }
        adDownloadModelM46918t.setSdkMonitorScene(str);
    }

    @Deprecated
    public AdDownloadModel setAdId(int i, long j) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setAdId(j);
    }

    public AdDownloadModel setId(int i, long j) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setId(j);
    }

    public AdDownloadModel setIsAd(int i, boolean z) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setIsAd(z);
    }

    public AdDownloadModel setModelType(int i, int i2) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setModelType(i2);
    }

    public AdDownloadModel setLogExtra(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setLogExtra(str);
    }

    public AdDownloadModel setPackageName(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setPackageName(str);
    }

    public AdDownloadModel setAppIcon(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setAppIcon(str);
    }

    public AdDownloadModel setDeepLink(int i, DeepLink deepLink) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setDeepLink(deepLink);
    }

    public AdDownloadModel setClickTrackUrl(int i, List<String> list) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setClickTrackUrl(list);
    }

    public AdDownloadModel setDownloadUrl(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setDownloadUrl(str);
    }

    public AdDownloadModel setBackupUrls(int i, List<String> list) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setBackupUrls(list);
    }

    public AdDownloadModel setNotificationJumpUrl(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setNotificationJumpUrl(str);
    }

    public AdDownloadModel setMimeType(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setMimeType(str);
    }

    public AdDownloadModel setHeaders(int i, Map<String, String> map) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setHeaders(map);
    }

    public AdDownloadModel setIsShowNotification(int i, boolean z) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setIsShowNotification(z);
    }

    public AdDownloadModel setFilePath(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setFilePath(str);
    }

    public AdDownloadModel setFileName(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setFileName(str);
    }

    public AdDownloadModel setNeedIndependentProcess(int i, boolean z) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setNeedIndependentProcess(z);
    }

    public AdDownloadModel setVersionCode(int i, int i2) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setVersionCode(i2);
    }

    public AdDownloadModel setVersionName(int i, String str) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setVersionName(str);
    }

    public AdDownloadModel setQuickAppModel(int i, C6984dt c6984dt) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setQuickAppModel(c6984dt);
    }

    public AdDownloadModel setAutoInstallWithoutNotification(int i, boolean z) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setAutoInstallWithoutNotification(z);
    }

    public AdDownloadModel setFileUriProvider(int i, IDownloadFileUriProvider iDownloadFileUriProvider) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setFileUriProvider(iDownloadFileUriProvider);
    }

    public AdDownloadModel setFunnelType(int i, int i2) {
        AdDownloadModel adDownloadModelM46918t = m46918t(i);
        if (adDownloadModelM46918t == null) {
            return null;
        }
        return adDownloadModelM46918t.setFunnelType(i2);
    }

    @Override // com.byazt.ezw.AbstractC7729dt
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) values().sparseArray();
        }
        return (T) call(i, pluginValueSet, cls);
    }

    public PluginValueSet values() {
        return C7715vf.m33669vf().m33678vf(0, C9727lg.f43761vf).m33677vf(1, Boolean.valueOf(C9727lg.f43755a)).m33676vf(10000, 3).m33673a();
    }

    public <T> T call(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        Map<String, Object> map;
        if (i == 20) {
            init((Bundle) pluginValueSet.objectValue(0, Bundle.class));
            return null;
        }
        if (pluginValueSet != null && pluginValueSet.objectValue(0, Map.class) != null) {
            map = (Map) pluginValueSet.objectValue(0, Map.class);
        } else {
            map = new HashMap<>();
        }
        return (T) callMethod(cls, i, map);
    }
}
