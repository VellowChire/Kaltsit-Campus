package com.taobao.android.sopatch.transfer;

import android.text.TextUtils;
import com.taobao.android.sopatch.logger.Logger;
import com.taobao.android.sopatch.model.SoPatchConfigure;
import com.taobao.android.sopatch.model.SoPatchFactory;
import com.taobao.android.sopatch.model.SoPatchSoText;
import com.taobao.android.sopatch.model.SoPatchZipText;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class StringConfigureTransfer implements Transfer<String, SoPatchConfigure> {
    private static final String BASE_VERSION = "baseVersion";
    private static final String BETA = "beta";
    private static final String MD5 = "md5";
    private static final String PRIORITY = "priority";
    private static final String SO_LIST = "solist";
    private static final String TYPE = "type";
    private final JSON2ZipTexts json2ZipTexts = new JSON2ZipTexts();

    @Override // com.taobao.android.sopatch.transfer.Transfer
    public SoPatchConfigure transfer(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("baseVersion");
            boolean zOptBoolean = jSONObject.optBoolean("beta");
            int i = jSONObject.getInt("priority");
            String string2 = jSONObject.getString("type");
            List<SoPatchZipText> listTransfer = this.json2ZipTexts.transfer(jSONObject.getJSONArray(SO_LIST));
            SoPatchConfigure soPatchConfigure = new SoPatchConfigure(string, string2, i, zOptBoolean);
            soPatchConfigure.setZipTexts(listTransfer);
            String strOptString = jSONObject.optString("md5");
            if (!TextUtils.isEmpty(strOptString)) {
                soPatchConfigure.setMd5(strOptString.toLowerCase());
            }
            return soPatchConfigure;
        } catch (Exception e) {
            Logger.printThrowable(e);
            return null;
        }
    }

    @Override // com.taobao.android.sopatch.transfer.Transfer
    public String antiTransfer(SoPatchConfigure soPatchConfigure) {
        if (soPatchConfigure == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("baseVersion", soPatchConfigure.appVersion());
            jSONObject.put("beta", soPatchConfigure.isBeta());
            jSONObject.put("priority", soPatchConfigure.priority());
            jSONObject.put("type", soPatchConfigure.type());
            List<SoPatchZipText> zipTexts = soPatchConfigure.getZipTexts();
            if (zipTexts != null && zipTexts.size() > 0) {
                jSONObject.put(SO_LIST, this.json2ZipTexts.antiTransfer(soPatchConfigure.getZipTexts()));
            }
            jSONObject.put("md5", soPatchConfigure.md5());
        } catch (Exception e) {
            Logger.printThrowable(e);
        }
        return jSONObject.toString();
    }

    public static class JSON2ZipTexts implements Transfer<JSONArray, List<SoPatchZipText>> {
        private static final String MD5 = "md5";
        private static final String PATCH_URL = "patchUrl";
        private static final String PATCH_VERSION = "patchVersion";
        private static final String SIZE = "size";
        private static final String SO_LAST_VALID_PATCH = "soLastValidPatch";
        private JSON2SoTexts json2SoTexts;

        private JSON2ZipTexts() {
            this.json2SoTexts = new JSON2SoTexts();
        }

        @Override // com.taobao.android.sopatch.transfer.Transfer
        public List<SoPatchZipText> transfer(JSONArray jSONArray) {
            List<SoPatchSoText> listTransfer;
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    SoPatchZipText soPatchZipText = new SoPatchZipText(jSONObject.getString(PATCH_URL), jSONObject.getInt(PATCH_VERSION), jSONObject.getString("md5").toLowerCase(), jSONObject.getLong("size"));
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(SO_LAST_VALID_PATCH);
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0 && (listTransfer = this.json2SoTexts.transfer(jSONArrayOptJSONArray)) != null && listTransfer.size() > 0) {
                        soPatchZipText.setSoTexts(listTransfer);
                    }
                    arrayList.add(soPatchZipText);
                } catch (JSONException e) {
                    Logger.printThrowable(e);
                }
            }
            return arrayList;
        }

        @Override // com.taobao.android.sopatch.transfer.Transfer
        public JSONArray antiTransfer(List<SoPatchZipText> list) {
            JSONArray jSONArray = new JSONArray();
            for (SoPatchZipText soPatchZipText : list) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(PATCH_URL, soPatchZipText.url());
                    jSONObject.put("md5", soPatchZipText.md5());
                    jSONObject.put("size", soPatchZipText.size());
                    jSONObject.put(PATCH_VERSION, soPatchZipText.patchVersion());
                    List<SoPatchSoText> soTexts = soPatchZipText.getSoTexts();
                    if (soTexts != null && soTexts.size() > 0) {
                        jSONObject.put(SO_LAST_VALID_PATCH, this.json2SoTexts.antiTransfer(soTexts));
                    }
                    jSONArray.put(jSONObject);
                } catch (Exception e) {
                    Logger.printThrowable(e);
                }
            }
            return jSONArray;
        }
    }

    public static class JSON2SoTexts implements Transfer<JSONArray, List<SoPatchSoText>> {
        private static final String MD5 = "md5";
        private static final String NAME = "name";
        private static final String PATCH_VERSION = "patchVersion";
        private static final String SIZE = "size";

        private JSON2SoTexts() {
        }

        @Override // com.taobao.android.sopatch.transfer.Transfer
        public List<SoPatchSoText> transfer(JSONArray jSONArray) {
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                try {
                    JSONObject jSONObject = jSONArray.getJSONObject(i);
                    String string = jSONObject.getString("name");
                    String string2 = jSONObject.getString("md5");
                    arrayList.add(SoPatchFactory.createSoPatchSoText(string, string2.toLowerCase(), jSONObject.getLong("size"), jSONObject.getInt(PATCH_VERSION)));
                } catch (Exception e) {
                    Logger.printThrowable(e);
                }
            }
            return arrayList;
        }

        @Override // com.taobao.android.sopatch.transfer.Transfer
        public JSONArray antiTransfer(List<SoPatchSoText> list) {
            JSONArray jSONArray = new JSONArray();
            for (SoPatchSoText soPatchSoText : list) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("name", soPatchSoText.name());
                    jSONObject.put("md5", soPatchSoText.md5());
                    jSONObject.put("size", soPatchSoText.size());
                    jSONObject.put(PATCH_VERSION, soPatchSoText.patchVersion());
                    jSONArray.put(jSONObject);
                } catch (Exception e) {
                    Logger.printThrowable(e);
                }
            }
            return jSONArray;
        }
    }
}
