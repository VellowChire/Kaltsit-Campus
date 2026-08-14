package p007cj.mobile.utils;

/* JADX INFO: loaded from: classes.dex */
public class HttpCommon {
    public static String Http = "";
    public static String HttpContent = "";
    public static String Http_getAd = getHttp() + getContent("/qazdf/amdacp");
    public static String Http_init = getHttp() + getContent("/zaspfpg/gmsazp");
    public static String Http_service_reward = getHttp() + getContent("/eraefwaasrgdasv/gchaslhljbkalcck");
    public static String Http_task_request = getHttp() + getContent("/drsefpg/hsztdasrgt");
    public static String Http_task_success = getHttp() + getContent("/grsezpf/gshujckclecsbs");
    public static String Http_task_show = getHttp() + getContent("/grtezpf/hsjhkolw");
    public static String Http_task_click = getHttp() + getContent("/vrseapz/hcrlvidcsk");
    public static String Http_task_error = getHttp() + getContent("/drfespf/eewrarwoqr");
    public static String Http_task_init = getHttp() + getContent("/qreespz/fisngijt");
    public static String supMat = getHttp() + getContent("/eawda/zmdaft");
    public static String supShow = getHttp() + getContent("/fagphij/jrsedpwoerrtt/ysuhiocw");
    public static String supClick = getHttp() + getContent("/easpzif/grhejpkolrctb/dcelritcyk");
    public static String Cons = getHTTPContent() + getContent("/addastzax/fceownqs");
    public static String News = getHTTPContent() + getContent("/edwaqtdax/fnseewws");
    public static String OilPrice = getHTTPContent() + getContent("/edwaqtdax/ftsoqdearyt?ytuyipoep=[1");
    public static String History = getHTTPContent() + getContent("/edsaztdaf/wtqoedratyy?utuyipieo=o2");
    public static String MBTIQuestion = getHTTPContent() + getContent("/sdaastcaf/aqdufeeswtqigobn");
    public static String MBTIResult = getHTTPContent() + getContent("/edrattxaf/gahnjskwlemr");
    public static String ShortVideo = getHTTPContent() + getContent("/zddaetwaq/dvsicdfego");
    public static String DelVideo = getHTTPContent() + getContent("/sdwaqtvaa/gdweel");
    public static String WebGameIdiom = getHTTPGame() + "/";
    public static String Games = getHTTPGames();

    public static String getContent(String str) {
        char[] charArray = str.toCharArray();
        String str2 = "";
        for (int i = 0; i < charArray.length; i++) {
            if (i % 2 == 0) {
                str2 = str2 + charArray[i];
            }
        }
        return str2;
    }

    public static String getHTTPContent() {
        String str = "";
        if (HttpContent.equals("")) {
            char[] charArray = "ueseeere.awdxsczjfggga.fczn".toCharArray();
            for (int i = 0; i < charArray.length; i++) {
                if (i % 2 == 0) {
                    str = str + charArray[i];
                }
            }
            HttpContent = "https://" + str;
        }
        return HttpContent;
    }

    public static String getHTTPGame() {
        char[] charArray = "gzadmsea.ewaxdcfjggggz.fczn".toCharArray();
        String str = "";
        for (int i = 0; i < charArray.length; i++) {
            if (i % 2 == 0) {
                str = str + charArray[i];
            }
        }
        return "https://" + str;
    }

    public static String getHTTPGames() {
        char[] charArray = "giadmfeasz.swwxscfjggzgf.gczn".toCharArray();
        String str = "";
        for (int i = 0; i < charArray.length; i++) {
            if (i % 2 == 0) {
                str = str + charArray[i];
            }
        }
        return "https://" + str;
    }

    public static String getHttp() {
        String str = "";
        if (Http.equals("")) {
            char[] charArray = "aqpeir.qsahdasnegrhdafiglhijnkglyzew.acdn".toCharArray();
            for (int i = 0; i < charArray.length; i++) {
                if (i % 2 == 0) {
                    str = str + charArray[i];
                }
            }
            Http = "https://" + str;
        }
        return Http;
    }
}
