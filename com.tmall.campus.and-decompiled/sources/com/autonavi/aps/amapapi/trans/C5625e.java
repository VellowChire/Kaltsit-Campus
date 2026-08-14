package com.autonavi.aps.amapapi.trans;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.ali.user.mobile.rpc.ApiConstants;
import com.amap.api.col.p0933l.C3945fg;
import com.amap.api.col.p0933l.C4021ib;
import com.amap.api.location.AMapLocationClientOption;
import com.amap.api.services.district.DistrictSearchQuery;
import com.autonavi.aps.amapapi.C5601a;
import com.autonavi.aps.amapapi.model.C5607a;
import com.autonavi.aps.amapapi.utils.C5628b;
import com.autonavi.aps.amapapi.utils.C5633g;
import com.autonavi.aps.amapapi.utils.C5635i;
import com.taobao.android.dinamicx.view.richtext.node.TextNode;
import java.nio.ByteBuffer;
import org.json.JSONArray;
import org.json.JSONObject;
import p007cj.mobile.adsdk.lib.constants.BiddingConst;

/* JADX INFO: renamed from: com.autonavi.aps.amapapi.trans.e */
/* JADX INFO: compiled from: Parser.java */
/* JADX INFO: loaded from: classes2.dex */
public final class C5625e {

    /* JADX INFO: renamed from: a */
    private StringBuilder f20767a = new StringBuilder();

    /* JADX INFO: renamed from: b */
    private AMapLocationClientOption f20768b = new AMapLocationClientOption();

    /* JADX INFO: renamed from: a */
    public final void m17596a(AMapLocationClientOption aMapLocationClientOption) {
        if (aMapLocationClientOption == null) {
            this.f20768b = new AMapLocationClientOption();
        } else {
            this.f20768b = aMapLocationClientOption;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0291 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x029d  */
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final C5607a m17593a(C5607a c5607a, byte[] bArr, C5601a c5601a) {
        ByteBuffer byteBufferWrap;
        ByteBuffer byteBuffer;
        ByteBuffer byteBuffer2;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        byte b;
        C5607a c5607a2 = c5607a;
        ByteBuffer byteBuffer3 = null;
        try {
            if (bArr == null) {
                try {
                    c5607a2.setErrorCode(5);
                    c5601a.m17247f("#0504");
                    this.f20767a.append("binaryResult is null#0504");
                    c5607a2.setLocationDetail(this.f20767a.toString());
                    StringBuilder sb = this.f20767a;
                    sb.delete(0, sb.length());
                    return c5607a2;
                } catch (Throwable th) {
                    th = th;
                }
            } else {
                try {
                    byteBufferWrap = ByteBuffer.wrap(bArr);
                    try {
                    } catch (Throwable th2) {
                        th = th2;
                        byteBuffer = byteBufferWrap;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    byteBuffer3 = null;
                }
                if (byteBufferWrap.get() != 0) {
                    c5607a2.setLongitude(C5635i.m17735a(((double) byteBufferWrap.getInt()) / 1000000.0d));
                    c5607a2.setLatitude(C5635i.m17735a(((double) byteBufferWrap.getInt()) / 1000000.0d));
                    c5607a2.setAccuracy(byteBufferWrap.getShort());
                    c5607a2.m17342c(String.valueOf((int) byteBufferWrap.get()));
                    c5607a2.m17344d(String.valueOf((int) byteBufferWrap.get()));
                    if (byteBufferWrap.get() == 1) {
                        try {
                            byte[] bArr2 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr2);
                            try {
                                c5607a2.setCountry(new String(bArr2, "UTF-8"));
                            } catch (Throwable unused) {
                            }
                            byte[] bArr3 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr3);
                            try {
                                str = new String(bArr3, "UTF-8");
                                try {
                                    c5607a2.setProvince(str);
                                } catch (Throwable unused2) {
                                }
                            } catch (Throwable unused3) {
                                str = "";
                            }
                            String str9 = str;
                            byte[] bArr4 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr4);
                            try {
                                str2 = new String(bArr4, "UTF-8");
                                try {
                                    c5607a2.setCity(str2);
                                } catch (Throwable unused4) {
                                }
                            } catch (Throwable unused5) {
                                str2 = "";
                            }
                            String str10 = str2;
                            byte[] bArr5 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr5);
                            try {
                                str3 = new String(bArr5, "UTF-8");
                                try {
                                    c5607a2.setDistrict(str3);
                                } catch (Throwable unused6) {
                                }
                            } catch (Throwable unused7) {
                                str3 = "";
                            }
                            String str11 = str3;
                            byte[] bArr6 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr6);
                            try {
                                str4 = new String(bArr6, "UTF-8");
                                try {
                                    c5607a2.setStreet(str4);
                                    c5607a2.setRoad(str4);
                                } catch (Throwable unused8) {
                                }
                            } catch (Throwable unused9) {
                                str4 = "";
                            }
                            String str12 = str4;
                            byte[] bArr7 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr7);
                            try {
                                str5 = new String(bArr7, "UTF-8");
                                try {
                                    c5607a2.setNumber(str5);
                                } catch (Throwable unused10) {
                                }
                            } catch (Throwable unused11) {
                                str5 = "";
                            }
                            String str13 = str5;
                            byte[] bArr8 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr8);
                            try {
                                str6 = new String(bArr8, "UTF-8");
                                try {
                                    c5607a2.setPoiName(str6);
                                } catch (Throwable unused12) {
                                }
                            } catch (Throwable unused13) {
                                str6 = "";
                            }
                            String str14 = str6;
                            byte[] bArr9 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr9);
                            try {
                                c5607a2.setAoiName(new String(bArr9, "UTF-8"));
                            } catch (Throwable unused14) {
                            }
                            byte[] bArr10 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr10);
                            try {
                                str7 = new String(bArr10, "UTF-8");
                                try {
                                    c5607a2.setAdCode(str7);
                                } catch (Throwable unused15) {
                                }
                            } catch (Throwable unused16) {
                                str7 = "";
                            }
                            String str15 = str7;
                            byte[] bArr11 = new byte[byteBufferWrap.get() & 255];
                            byteBufferWrap.get(bArr11);
                            try {
                                c5607a2.setCityCode(new String(bArr11, "UTF-8"));
                            } catch (Throwable unused17) {
                            }
                            str8 = "UTF-8";
                            b = 1;
                            byteBuffer2 = byteBufferWrap;
                            try {
                                m17588a(c5607a, str9, str10, str11, str12, str13, str14, str15);
                            } catch (Throwable th4) {
                                th = th4;
                                byteBuffer3 = byteBuffer2;
                                C5607a c5607a3 = new C5607a("");
                                c5607a3.setErrorCode(5);
                                c5601a.m17247f("#0505");
                                this.f20767a.append("parser data error:" + th.getMessage() + "#0505");
                                C5633g.m17710a((String) null, 2054);
                                c5607a3.setLocationDetail(this.f20767a.toString());
                                c5607a2 = c5607a3;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            byteBuffer2 = byteBufferWrap;
                        }
                    } else {
                        str8 = "UTF-8";
                        b = 1;
                        byteBuffer2 = byteBufferWrap;
                    }
                    try {
                        byteBuffer = byteBuffer2;
                        try {
                            byteBuffer.get(new byte[byteBuffer2.get() & 255]);
                            if (byteBuffer.get() == b) {
                                byteBuffer.getInt();
                                byteBuffer.getInt();
                                byteBuffer.getShort();
                            }
                            if (byteBuffer.get() == b) {
                                byte[] bArr12 = new byte[byteBuffer.get() & 255];
                                byteBuffer.get(bArr12);
                                try {
                                    c5607a2.setBuildingId(new String(bArr12, str8));
                                } catch (Throwable unused18) {
                                }
                                byte[] bArr13 = new byte[byteBuffer.get() & 255];
                                byteBuffer.get(bArr13);
                                try {
                                    c5607a2.setFloor(new String(bArr13, str8));
                                } catch (Throwable unused19) {
                                }
                            }
                            if (byteBuffer.get() == b) {
                                byteBuffer.get();
                                byteBuffer.getInt();
                                byteBuffer.get();
                            }
                            if (byteBuffer.get() == b) {
                                c5607a2.setTime(byteBuffer.getLong());
                            }
                            int i = byteBuffer.getShort();
                            if (i > 0) {
                                byte[] bArr14 = new byte[i];
                                byteBuffer.get(bArr14);
                                if (i > 0) {
                                    try {
                                        c5607a2.m17335a(new String(Base64.decode(bArr14, 0), str8));
                                    } catch (Throwable unused20) {
                                    }
                                }
                            }
                            int i2 = byteBuffer.getShort();
                            if (i2 > 0) {
                                byteBuffer.get(new byte[i2]);
                            }
                            if (Double.valueOf(C5628b.f20856a).doubleValue() >= 5.1d) {
                                m17589a(c5607a2, byteBuffer.getShort());
                                c5607a2.m17334a(byteBuffer.get());
                            }
                            byteBuffer.clear();
                        } catch (Throwable th6) {
                            th = th6;
                            byteBuffer3 = byteBuffer;
                            C5607a c5607a32 = new C5607a("");
                            c5607a32.setErrorCode(5);
                            c5601a.m17247f("#0505");
                            this.f20767a.append("parser data error:" + th.getMessage() + "#0505");
                            C5633g.m17710a((String) null, 2054);
                            c5607a32.setLocationDetail(this.f20767a.toString());
                            c5607a2 = c5607a32;
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        byteBuffer = byteBuffer2;
                    }
                    if (this.f20767a.length() > 0) {
                        StringBuilder sb2 = this.f20767a;
                        sb2.delete(0, sb2.length());
                    }
                    return c5607a2;
                }
                try {
                    c5607a2.m17339b(String.valueOf((int) byteBufferWrap.getShort()));
                    byteBufferWrap.clear();
                    byteBufferWrap.clear();
                    return c5607a2;
                } catch (Throwable th8) {
                    th = th8;
                    byteBuffer3 = byteBufferWrap;
                }
            }
            C5607a c5607a322 = new C5607a("");
            c5607a322.setErrorCode(5);
            c5601a.m17247f("#0505");
            this.f20767a.append("parser data error:" + th.getMessage() + "#0505");
            C5633g.m17710a((String) null, 2054);
            c5607a322.setLocationDetail(this.f20767a.toString());
            c5607a2 = c5607a322;
            if (this.f20767a.length() > 0) {
            }
            return c5607a2;
        } finally {
            if (byteBuffer3 != null) {
                byteBuffer3.clear();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17588a(C5607a c5607a, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            sb.append(TextNode.PADDING_TEXT);
        }
        if (!TextUtils.isEmpty(str2)) {
            m17590a(str, str2, sb);
        }
        if (!TextUtils.isEmpty(str3)) {
            sb.append(str3);
            sb.append(TextNode.PADDING_TEXT);
        }
        if (!TextUtils.isEmpty(str4)) {
            sb.append(str4);
            sb.append(TextNode.PADDING_TEXT);
        }
        if (!TextUtils.isEmpty(str5)) {
            sb.append(str5);
            sb.append(TextNode.PADDING_TEXT);
        }
        if (!TextUtils.isEmpty(str6)) {
            m17591a(str7, str6, sb, c5607a);
        }
        Bundle bundle = new Bundle();
        bundle.putString("citycode", c5607a.getCityCode());
        bundle.putString("desc", sb.toString());
        bundle.putString("adcode", c5607a.getAdCode());
        c5607a.setExtras(bundle);
        c5607a.m17350g(sb.toString());
        String adCode = c5607a.getAdCode();
        if (adCode != null && adCode.trim().length() > 0 && this.f20768b.getGeoLanguage() != AMapLocationClientOption.GeoLanguage.EN) {
            c5607a.setAddress(sb.toString().replace(TextNode.PADDING_TEXT, ""));
        } else {
            c5607a.setAddress(sb.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m17590a(String str, String str2, StringBuilder sb) {
        if (this.f20768b.getGeoLanguage() == AMapLocationClientOption.GeoLanguage.EN) {
            if (str2.equals(str)) {
                return;
            }
            sb.append(str2);
            sb.append(TextNode.PADDING_TEXT);
            return;
        }
        if (str.contains("市") && str.equals(str2)) {
            return;
        }
        sb.append(str2);
        sb.append(TextNode.PADDING_TEXT);
    }

    /* JADX INFO: renamed from: a */
    private void m17591a(String str, String str2, StringBuilder sb, C5607a c5607a) {
        if (!TextUtils.isEmpty(str) && this.f20768b.getGeoLanguage() != AMapLocationClientOption.GeoLanguage.EN) {
            sb.append("靠近");
            sb.append(str2);
            sb.append(TextNode.PADDING_TEXT);
            c5607a.setDescription("在" + str2 + "附近");
            return;
        }
        sb.append("Near ".concat(String.valueOf(str2)));
        c5607a.setDescription("Near ".concat(String.valueOf(str2)));
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17594a(String str) {
        String str2;
        try {
            C5607a c5607a = new C5607a("");
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("regeocode");
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("addressComponent");
            c5607a.setCountry(m17592b(jSONObjectOptJSONObject2.optString(DistrictSearchQuery.KEYWORDS_COUNTRY)));
            String strM17592b = m17592b(jSONObjectOptJSONObject2.optString(DistrictSearchQuery.KEYWORDS_PROVINCE));
            c5607a.setProvince(strM17592b);
            String strM17592b2 = m17592b(jSONObjectOptJSONObject2.optString("citycode"));
            c5607a.setCityCode(strM17592b2);
            String strOptString = jSONObjectOptJSONObject2.optString(DistrictSearchQuery.KEYWORDS_CITY);
            if (strM17592b2.endsWith("010") || strM17592b2.endsWith("021") || strM17592b2.endsWith("022") || strM17592b2.endsWith("023")) {
                if (strM17592b != null && strM17592b.length() > 0) {
                    c5607a.setCity(strM17592b);
                    strOptString = strM17592b;
                }
            } else {
                strOptString = m17592b(strOptString);
                c5607a.setCity(strOptString);
            }
            if (TextUtils.isEmpty(strOptString)) {
                c5607a.setCity(strM17592b);
                strOptString = strM17592b;
            }
            String strM17592b3 = m17592b(jSONObjectOptJSONObject2.optString(DistrictSearchQuery.KEYWORDS_DISTRICT));
            c5607a.setDistrict(strM17592b3);
            String strM17592b4 = m17592b(jSONObjectOptJSONObject2.optString("adcode"));
            c5607a.setAdCode(strM17592b4);
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("streetNumber");
            String strM17592b5 = m17592b(jSONObjectOptJSONObject3.optString("street"));
            c5607a.setStreet(strM17592b5);
            c5607a.setRoad(strM17592b5);
            String strM17592b6 = m17592b(jSONObjectOptJSONObject3.optString("number"));
            c5607a.setNumber(strM17592b6);
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("pois");
            if (jSONArrayOptJSONArray.length() > 0) {
                String strM17592b7 = m17592b(jSONArrayOptJSONArray.getJSONObject(0).optString("name"));
                c5607a.setPoiName(strM17592b7);
                str2 = strM17592b7;
            } else {
                str2 = null;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray("aois");
            if (jSONArrayOptJSONArray2.length() > 0) {
                c5607a.setAoiName(m17592b(jSONArrayOptJSONArray2.getJSONObject(0).optString("name")));
            }
            m17588a(c5607a, strM17592b, strOptString, strM17592b3, strM17592b5, strM17592b6, str2, strM17592b4);
            return c5607a;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    private static String m17592b(String str) {
        return "[]".equals(str) ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    public final C5607a m17595a(String str, Context context, C4021ib c4021ib, C5601a c5601a) {
        C5607a c5607a = new C5607a("");
        c5607a.setErrorCode(7);
        StringBuffer stringBuffer = new StringBuffer();
        try {
            stringBuffer.append("#SHA1AndPackage#");
            stringBuffer.append(C3945fg.m4292e(context));
            String str2 = c4021ib.f7382b.get("gsid").get(0);
            if (!TextUtils.isEmpty(str2)) {
                stringBuffer.append("#gsid#");
                stringBuffer.append(str2);
            }
            String str3 = c4021ib.f7383c;
            if (!TextUtils.isEmpty(str3)) {
                stringBuffer.append("#csid#".concat(String.valueOf(str3)));
            }
        } catch (Throwable unused) {
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status") || !jSONObject.has(ApiConstants.ApiField.INFO)) {
                c5601a.m17247f("#0702");
                StringBuilder sb = this.f20767a;
                sb.append("json is error:");
                sb.append(str);
                sb.append(stringBuffer);
                sb.append("#0702");
            }
            String string = jSONObject.getString("status");
            String string2 = jSONObject.getString(ApiConstants.ApiField.INFO);
            String string3 = jSONObject.getString("infocode");
            if ("0".equals(string)) {
                c5601a.m17247f("#0701");
                StringBuilder sb2 = this.f20767a;
                sb2.append("auth fail:");
                sb2.append(string2);
                sb2.append(stringBuffer);
                sb2.append("#0701");
                C5633g.m17712a(c4021ib.f7384d, string3, string2);
            }
        } catch (Throwable th) {
            c5601a.m17247f("#0703");
            StringBuilder sb3 = this.f20767a;
            sb3.append("json exception error:");
            sb3.append(th.getMessage());
            sb3.append(stringBuffer);
            sb3.append("#0703");
            C5628b.m17647a(th, "parser", "paseAuthFailurJson");
        }
        c5607a.setLocationDetail(this.f20767a.toString());
        if (this.f20767a.length() > 0) {
            StringBuilder sb4 = this.f20767a;
            sb4.delete(0, sb4.length());
        }
        return c5607a;
    }

    /* JADX INFO: renamed from: a */
    private static void m17589a(C5607a c5607a, short s) {
        if (!BiddingConst.ADN_ID.OTHER.equals(c5607a.m17343d())) {
            if (s == -1) {
                s = 0;
            } else if (s == 0) {
                s = -1;
            }
            c5607a.setConScenario(s);
            return;
        }
        if (s == 101) {
            s = 100;
        }
        c5607a.setConScenario(s);
    }
}
