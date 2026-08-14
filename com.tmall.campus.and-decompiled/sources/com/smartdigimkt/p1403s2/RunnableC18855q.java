package com.smartdigimkt.p1403s2;

import android.text.TextUtils;
import com.alibaba.fastjson.asm.Opcodes;
import com.alibaba.wireless.security.SecExceptionCode;
import com.mxchip.nordicscanner.ScanResult;
import com.smartdigimkt.p1343i3.AbstractC18074c;
import com.smartdigimkt.p1419v.C19050b0;
import com.smartdigimkt.p1428w2.C19172a;
import com.smartdigimkt.p1448z4.AbstractC19310e;
import com.smartdigimkt.sdk.basead.webtemplet.WTWebView;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.smartdigimkt.s2.q */
/* JADX INFO: loaded from: classes6.dex */
public final class RunnableC18855q implements Runnable {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ int f68851a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Map f68852b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ WTWebView f68853c;

    public RunnableC18855q(WTWebView wTWebView, int i, Map map) {
        this.f68853c = wTWebView;
        this.f68851a = i;
        this.f68852b = map;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x004d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        AbstractC18074c abstractC18074c;
        int i;
        int i2;
        String str = "";
        String string = "";
        int i3 = this.f68851a;
        if (i3 != 101) {
            int i4 = 0;
            int i5 = 1;
            try {
                if (i3 == 301) {
                    str = "ad_event_render_layout";
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    String str2 = this.f68853c.f69901e.f66774f;
                    if (!TextUtils.isEmpty(str2)) {
                        AbstractC18074c abstractC18074c2 = this.f68853c.f69901e;
                        synchronized (abstractC18074c2) {
                            i2 = abstractC18074c2.f66747I;
                        }
                        if (i2 > 0 || this.f68853c.f69901e.m77076b() > 0) {
                            jSONObject2.put("image_width", this.f68853c.f69901e.m77079c());
                            jSONObject2.put("image_height", this.f68853c.f69901e.m77076b());
                        } else {
                            C19050b0.m77962a().getClass();
                            int[] iArrM78413a = AbstractC19310e.m78413a(C19050b0.m77963a(1, str2));
                            if (iArrM78413a != null) {
                                jSONObject2.put("image_width", iArrM78413a[0]);
                                jSONObject2.put("image_height", iArrM78413a[1]);
                            }
                        }
                    }
                    if (!TextUtils.isEmpty(this.f68853c.f69901e.f66777i) && (i = (abstractC18074c = this.f68853c.f69901e).f66749K) > 0 && abstractC18074c.f66750L > 0) {
                        jSONObject2.put("video_width", i);
                        jSONObject2.put("video_height", this.f68853c.f69901e.f66750L);
                    }
                    jSONObject.put("material_info", jSONObject2);
                    string = jSONObject.toString();
                } else if (i3 == 305) {
                    str = "ad_event_size_change";
                    if (this.f68852b != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        Object obj = this.f68852b.get("wt_view_width");
                        if (obj != null) {
                            jSONObject3.put("view_width", obj);
                        }
                        Object obj2 = this.f68852b.get("wt_view_height");
                        if (obj2 != null) {
                            jSONObject3.put("view_height", obj2);
                        }
                        string = jSONObject3.toString();
                    }
                } else if (i3 == 107) {
                    str = "player_completion";
                } else if (i3 != 108) {
                    switch (i3) {
                        case 110:
                            str = "ad_event_on_resume";
                            break;
                        case 111:
                            str = "ad_event_on_pause";
                            break;
                        case 112:
                            str = "ad_event_on_destroy";
                            break;
                        case 113:
                            str = "ad_event_click";
                            if (this.f68852b != null) {
                                JSONObject jSONObject4 = new JSONObject();
                                Object obj3 = this.f68852b.get("click_type");
                                if (obj3 != null) {
                                    jSONObject4.put("cl_s_type", obj3);
                                }
                                Object obj4 = this.f68852b.get("click_area");
                                if (obj3 != null) {
                                    jSONObject4.put("cl_area", obj4);
                                }
                                string = jSONObject4.toString();
                            }
                            break;
                        case 114:
                            str = "ad_event_impresion";
                            break;
                        case SecExceptionCode.SEC_ERROR_INIT_SOURCE_DIR_NOT_EXISTED /* 115 */:
                            str = "ad_event_close";
                            break;
                        default:
                            switch (i3) {
                                case SecExceptionCode.SEC_ERROR_INIT_DATA_FILE_MISMATCH /* 121 */:
                                    str = "ad_event_cta_update";
                                    if (this.f68852b != null) {
                                        JSONObject jSONObject5 = new JSONObject();
                                        Object obj5 = this.f68852b.get("cta_text");
                                        if (obj5 != null) {
                                            jSONObject5.put("cta_text", obj5);
                                        }
                                        string = jSONObject5.toString();
                                    }
                                    break;
                                case 122:
                                    str = "ad_event_feedback_dismiss";
                                    break;
                                case SecExceptionCode.SEC_ERROR_INIT_INCORRECT_DATA_FILE /* 123 */:
                                    str = "player_prepare";
                                    if (this.f68852b != null) {
                                        JSONObject jSONObject6 = new JSONObject();
                                        Object obj6 = this.f68852b.get("video_length");
                                        if (obj6 != null) {
                                            jSONObject6.put("duration", obj6);
                                        }
                                        string = jSONObject6.toString();
                                    }
                                    break;
                                case SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA /* 124 */:
                                    str = "player_stop";
                                    break;
                                case 125:
                                    str = "player_progress";
                                    if (this.f68852b != null) {
                                        JSONObject jSONObject7 = new JSONObject();
                                        Object obj7 = this.f68852b.get("video_progress");
                                        if (obj7 != null) {
                                            jSONObject7.put("progress", obj7);
                                        }
                                        string = jSONObject7.toString();
                                    }
                                    break;
                                case Opcodes.IAND /* 126 */:
                                case ScanResult.TX_POWER_NOT_PRESENT /* 127 */:
                                case 128:
                                case 131:
                                    str = "ad_event_data_fetch";
                                    if (i3 != 131) {
                                        switch (i3) {
                                            case Opcodes.IAND /* 126 */:
                                                i4 = 1;
                                                break;
                                            case ScanResult.TX_POWER_NOT_PRESENT /* 127 */:
                                                i4 = 2;
                                                break;
                                            case 128:
                                                i4 = 3;
                                                break;
                                        }
                                        JSONObject jSONObject8 = new JSONObject();
                                        jSONObject8.put("state", i4);
                                        string = jSONObject8.toString();
                                        break;
                                    }
                                    break;
                                case 129:
                                case 130:
                                    str = "ad_event_foreground_change";
                                    JSONObject jSONObject9 = new JSONObject();
                                    if (this.f68851a != 129) {
                                        i5 = 2;
                                    }
                                    jSONObject9.put("is_foreground", i5);
                                    string = jSONObject9.toString();
                                    break;
                            }
                            break;
                    }
                } else {
                    str = "player_show_fail";
                    if (this.f68852b != null) {
                        JSONObject jSONObject10 = new JSONObject();
                        Object obj8 = this.f68852b.get("video_play_fail_message");
                        if (obj8 != null) {
                            jSONObject10.put("error_message", obj8);
                        }
                        string = jSONObject10.toString();
                    }
                }
            } catch (Throwable unused) {
            }
        } else {
            str = "player_start";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C19172a.m78099a().m78101a(this.f68853c, str, string);
    }
}
