package com.beizi.fusion;

import android.content.Context;
import android.os.AsyncTask;
import android.text.TextUtils;
import com.beizi.fusion.model.RequestInfo;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.beizi.fusion.i9 */
/* JADX INFO: compiled from: r8-map-id-d007a8eaf87895aaf1a06fd8d6d8b179a2300dc879fc547804d7e1b4ef0fea40 */
/* JADX INFO: loaded from: classes3.dex */
public class AsyncTaskC6277i9 extends AsyncTask {

    /* JADX INFO: renamed from: a */
    private Context f24573a;

    /* JADX INFO: renamed from: b */
    private C6249h9 f24574b;

    public AsyncTaskC6277i9(Context context, C6249h9 c6249h9) {
        try {
            this.f24573a = context;
            this.f24574b = c6249h9;
        } catch (Exception unused) {
        }
    }

    @Override // android.os.AsyncTask
    public C6221g9 doInBackground(String... strArr) {
        String strM21597a;
        try {
            if (!RequestInfo.getInstance(this.f24573a).isInit) {
                RequestInfo.getInstance(this.f24573a).init();
            }
            if (strArr == null || strArr.length <= 0) {
                strM21597a = AbstractC6243h3.m21597a("aHR0cDovL3Nkay5iZWl6aS5iaXovdjQvYXBpL3Nkay9jZi9wP2FwcElkPV9fQVBQSURfXyZwYWNrYWdlTmFtZT1fX1BBQ0tBR0VOQU1FX18maW5zdGFsbFRpbWU9X19JTlNUQUxMVElNRV9fJnVwZGF0ZVRpbWU9X19VUERBVEVUSU1FX18mbm93VGltZT1fX05PV1RJTUVfXyZhcHBWZXJzaW9uPV9fQVBQVkVSU0lPTl9fJmFwcFZlcnNpb25Db2RlPV9fQVBQVkVSU0lPTkNPREVfXyZzZGtWZXJzaW9uPV9fU0RLVkVSU0lPTl9fJlVzZXJBZ2VudD1fX1VTRVJBR0VOVF9fJnNka1VJRD1fX1NES1VJRF9fJmlkZmE9X19JREZBX18maWRmdj1fX0lERlZfXyZvcz1fX09TX18mcGxhdGZvcm09X19QTEFURk9STV9fJmRldlR5cGU9X19ERVZUWVBFX18mYnJhbmQ9X19CUkFORF9fJm1vZGVsPV9fTU9ERUxfXyZyZXNvbHV0aW9uPV9fUkVTT0xVVElPTl9fJnNjcmVlblNpemU9X19TQ1JFRU5TSVpFX18mbGFuZ3VhZ2U9X19MQU5HVUFHRV9fJmRlbnNpdHk9X19ERU5TSVRZX18mcm9vdD1fX1JPT1RfXyZuZXQ9X19ORVRfXyZpc3A9X19JU1BfXyZiYXR0ZXJ5PV9fQkFUVEVSWV9fJmRldmVsb3Blck1vZGU9X19ERVZFTE9QRVJNT0RFX18maXNVc2I9X19JU1VTQl9fJmlzRGVidWdBcGs9X19JU0RFQlVHQVBLX18maXNEZWJ1Z0Nvbm5lY3RlZD1fX0lTREVCVUdDT05ORUNURURfXyZkZWJ1Z1N5c3RlbT1fX0RFQlVHU1lTVEVNX18maXNXaWZpUHJveHk9X19JU1dJRklQUk9YWV9fJmlzQmx1ZXRvb3RoPV9fSVNCTFVFVE9PVEhfXyZpc0NhbWVyYT1fX0lTQ0FNRVJBX18maXNMb2NrU2NyZWVuPV9fSVNMT0NLU0NSRUVOX18mbmVpZ2hib3JpbmdMYWM9X19ORUlHSEJPUklOR0xBQ19fJmlzVnBuPV9fSVNWUE5fXyZpc1NpbXVsYXRvcj1fX0lTU0lNVUxBVE9SX18mY29uZmlnVmVyc2lvbj1fX0NPTkZJR1ZFUlNJT05fXyZjb25maWd1cmF0b3JDb25maWdWZXJzaW9uPV9fQ09ORklHVVJBVE9SQ09ORklHVkVSU0lPTl9fJm1lc3NlbmdlckNvbmZpZ1ZlcnNpb249X19NRVNTRU5HRVJDT05GSUdWRVJTSU9OX18mYmFubmVyRXhjdXRvckZvckxpZVlpbmdDb25maWdWZXJzaW9uPV9fQkFOTkVSRVhDVVRPUkZPUkxJRVlJTkdDT05GSUdWRVJTSU9OX18maHJDb25maWdWZXJzaW9uPV9fSFJDT05GSUdWRVJTSU9OX18mbWFuYWdlckNvbmZpZ1ZlcnNpb249X19NQU5BR0VSQ09ORklHVkVSU0lPTl9fJmxvZ1ZlcnNpb249X19MT0dWRVJTSU9OX18mZXZlbnRUaW1lPV9fRVZFTlRUSU1FX18mdXBsb2FkdGltZT1fX1VQTE9BRFRJTUVfXyZTZXNzaW9uSUQ9X19TRVNTSU9OSURfXyZldmVudElEPV9fRVZFTlRJRF9fJmV2ZW50Q29kZT1fX0VWRU5UQ09ERV9fJmFkVHlwZT1fX0FEVFlQRV9fJnJlc2VydmVUaW1lPV9fUkVTRVJWRVRJTUVfXyZhZHhJRD1fX0FEWElEX18mYWRQb3NpdGlvbklkPV9fQURQT1NJVElPTklEX18mT0FJRD1fX09BSURfXyZHQUlEPV9fR0FJRF9fJl9fRVJSSU5GT19fJmFwcFN0YXJ0PV9fQVBQU1RBUlRfXyZhcHBJbml0PV9fQVBQU0RLSU5JVF9fJmFwcFNwbGFzaFJlcXVlc3Q9X19BUFBTUExBU0hSRVFVRVNUX18=");
                if (TextUtils.isEmpty(strM21597a)) {
                    return null;
                }
                if (BeiZis.getTransferProtocol()) {
                    strM21597a = strM21597a.replace("http:", "https:");
                }
            } else {
                strM21597a = strArr[0];
            }
            int iIndexOf = strM21597a.indexOf("?");
            String strSubstring = strM21597a.substring(0, iIndexOf);
            String strM22200b = AbstractC6297j2.m22200b(AbstractC6606tg.m24640b(), AbstractC6654v8.m24969a(AbstractC6558ro.m24327a(this.f24573a, strM21597a.substring(iIndexOf + 1), null)));
            if (strM22200b != null) {
                String strM23494a = AbstractC6460o9.m23494a(strSubstring, strM22200b.getBytes());
                if (!TextUtils.isEmpty(strM23494a)) {
                    JSONObject jSONObject = new JSONObject(strM23494a);
                    if (jSONObject.optInt("code") == 200) {
                        AbstractC6236go.m21587b(this.f24573a, "lastUpdateTime", Long.valueOf(System.currentTimeMillis()));
                        String strOptString = jSONObject.optString("data");
                        if (!TextUtils.isEmpty(strOptString) && !strOptString.equalsIgnoreCase("null") && !strOptString.equals("{}")) {
                            return new C6221g9(this.f24573a, strOptString);
                        }
                    }
                }
            }
        } catch (Error e) {
            e.printStackTrace();
        } catch (RuntimeException e2) {
            e2.printStackTrace();
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return null;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(C6221g9 c6221g9) {
        if (c6221g9 != null && c6221g9.m21477a()) {
            this.f24574b.m21804a(c6221g9);
            return;
        }
        C6249h9 c6249h9 = this.f24574b;
        if (c6249h9 != null) {
            c6249h9.m21803a(1000);
        }
    }
}
