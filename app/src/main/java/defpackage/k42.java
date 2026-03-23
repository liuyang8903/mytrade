package defpackage;

import android.net.UrlQuerySanitizer;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.net.HttpCookie;
import java.util.HashMap;
import java.util.Map;
import net.metaquotes.channels.ChatMessage;
import net.metaquotes.finteza.FintezaConnect;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class k42 {
    public static final String[] a = new String[0];

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class a extends c {
        private String[] a;

        @Override // k42.c
        public boolean b(String str, String str2) {
            boolean r = str.equals("uniq") ? k42.r(str2) : str.equals("tid") ? k42.q(str2) : str.equals("mqid") ? k42.n(str2) : str.equals("utm_android_referrer") ? k42.t(str2) : str.equals("referrer_install") ? k42.p(str2) : str.equals("referrer_click") ? k42.o(str2) : str.equals("build") ? k42.k(str2) : false;
            if (!r) {
                k42.x("Check failed for Finteza Cookie param: " + str + " value: " + str2);
            }
            return r;
        }

        @Override // k42.c
        public String[] d() {
            return this.a;
        }

        private a() {
            super();
            this.a = new String[]{"tid", "uniq", "build", "utm_android_referrer", "referrer_install", "referrer_click"};
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static class b extends c {
        private static String[] a = {"event", "utm_campaign", "utm_source", "utm_company", "utm_website", "signature", "model", "model_device", "model_vendor", "elapsed", "cpu", "memory", "scr_res"};

        private boolean f(String str) {
            return Integer.valueOf(str).intValue() > 0;
        }

        private boolean g(String str) {
            return k42.m(str);
        }

        private boolean h(String str) {
            str.startsWith("MetaTrader%204%20Android%20");
            return true;
        }

        private boolean i(String str) {
            if (Integer.valueOf(str).intValue() % ChatMessage.NOT_SENT == 0) {
                return true;
            }
            k42.x("Check memory param failed. Granulize memory size for 256MB incorrect value: " + str);
            return false;
        }

        private boolean j(String str) {
            return true;
        }

        private boolean k(String str) {
            return true;
        }

        private boolean l(String str) {
            return true;
        }

        private boolean m(String str) {
            String[] split = str.split("x");
            if (split.length == 2) {
                String str2 = split[0];
                String str3 = split[1];
                if (k42.m(str2) && k42.m(str3)) {
                    return true;
                }
            }
            return false;
        }

        private boolean n(String str) {
            return true;
        }

        private boolean o(String str) {
            return true;
        }

        private boolean p(String str) {
            return true;
        }

        private boolean q(String str) {
            return true;
        }

        @Override // k42.c
        boolean b(String str, String str2) {
            if (str.equals("event")) {
                return h(str2);
            }
            if (str.equals("utm_campaign")) {
                return n(str2);
            }
            if (str.equals("utm_source")) {
                return p(str2);
            }
            if (str.equals("utm_company")) {
                return o(str2);
            }
            if (str.equals("utm_website")) {
                return q(str2);
            }
            if (str.equals("signature")) {
                return true;
            }
            if (str.equals("model")) {
                return j(str2);
            }
            if (str.equals("model_device")) {
                return k(str2);
            }
            if (str.equals("model_vendor")) {
                return l(str2);
            }
            if (str.equals("elapsed")) {
                return g(str2);
            }
            if (str.equals("cpu")) {
                return f(str2);
            }
            if (str.equals("memory")) {
                return i(str2);
            }
            if (str.equals("scr_res")) {
                return m(str2);
            }
            return false;
        }

        @Override // k42.c
        String[] d() {
            return a;
        }

        private b() {
            super();
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    private static abstract class c {
        private boolean c(String str) {
            return str.contains(" ");
        }

        private boolean e(String str, String[] strArr) {
            for (String str2 : strArr) {
                if (str2.equals(str)) {
                    return true;
                }
            }
            return false;
        }

        public boolean a(Map map) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (TextUtils.isEmpty(str2)) {
                    k42.x("Required param: " + str + " is empty");
                }
                if (c(str2)) {
                    k42.x("Value contains not encoded whitespaces in param name: " + str + " value: " + str2);
                }
                if (e(str, d()) && !b(str, str2)) {
                    k42.x("Checking failed in method for required param name: " + str + " value: " + str2);
                }
            }
            return true;
        }

        abstract boolean b(String str, String str2);

        abstract String[] d();

        private c() {
        }
    }

    private static boolean j(String str, String str2, String str3) {
        if (!w()) {
            return true;
        }
        if (TextUtils.isEmpty(str)) {
            x("URL is empty");
        }
        for (String str4 : a) {
            str.contains(str4);
        }
        if (TextUtils.isEmpty(str2)) {
            x("Cookies header empty");
        }
        if (!s(str3)) {
            x("User-Agent incorrect");
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean k(String str) {
        String valueOf = String.valueOf(1449);
        if (valueOf.equals(str)) {
            return true;
        }
        x("Build number not match with App versionCode: " + valueOf + ". Checked build: " + str);
        return true;
    }

    public static boolean l() {
        if (!w()) {
            return true;
        }
        try {
            String signature = FintezaConnect.getSignature(new char[]{'1', '8', '2', '5', '6'}, 1596204334775L, "f4CNRGjyeB4Q8d7T5CURPQTh", "MetaTrader 4 Android", "Connect", "external-apk", "external", "MetaQuotes Software Corp.", "install.metatrader4.com");
            if (signature != null && !signature.equals("fd3bb649f82764e04e8e73ae9e006221182561596204334775")) {
                x("Incorrect signature will be create for requests");
            }
        } catch (UnsupportedEncodingException e) {
            x("Exception on get signature: " + e.getMessage());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean m(String str) {
        for (char c2 : str.toCharArray()) {
            if (!Character.isDigit(c2)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean n(String str) {
        if (str.length() != 8) {
            x("MQID format incorrect. Lengh must be 8. Checked mqid: " + str);
        }
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                return true;
            }
            char c2 = charArray[i];
            boolean z = Character.isAlphabetic(c2) && Character.isUpperCase(c2);
            if (!Character.isDigit(c2) && !z) {
                x("MQID format incorrect. Just uppercase letter and alphabet. Checked mqid: " + str);
            }
            i++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean o(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean p(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean q(String str) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean r(String str) {
        if (m(str)) {
            return true;
        }
        x("Uniq must just be number symbol. Checked uniq: " + str);
        return true;
    }

    private static boolean s(String str) {
        if (str == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            x("User-Agent is empty");
        }
        if (str.matches("MetaTrader 4 Android (Mobile|Tablet)\\/\\d.\\d+ (.+)")) {
            return true;
        }
        x("User-Agent incorrect format");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean t(String str) {
        try {
            UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
            urlQuerySanitizer.setAllowUnregisteredParamaters(true);
            urlQuerySanitizer.parseQuery(str);
        } catch (Exception unused) {
            x("Incorrect format of URL Android Referer. Checked utm_android_referrer" + str);
        }
        return true;
    }

    private static Map u(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split(";")) {
            for (HttpCookie httpCookie : HttpCookie.parse(str2)) {
                hashMap.put(httpCookie.getName(), httpCookie.getValue());
            }
        }
        return hashMap;
    }

    private static Map v(String str) {
        HashMap hashMap = new HashMap();
        UrlQuerySanitizer urlQuerySanitizer = new UrlQuerySanitizer();
        urlQuerySanitizer.setAllowUnregisteredParamaters(true);
        urlQuerySanitizer.parseQuery(str);
        for (UrlQuerySanitizer.ParameterValuePair parameterValuePair : urlQuerySanitizer.getParameterList()) {
            String str2 = parameterValuePair.mParameter;
            String str3 = parameterValuePair.mValue;
            if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                hashMap.put(str2, str3);
            }
        }
        return hashMap;
    }

    private static boolean w() {
        return false;
    }

    public static boolean y(String str, String str2, String str3) {
        if (!w()) {
            return true;
        }
        if (!j(str, str2, str3)) {
            return false;
        }
        a aVar = new a();
        if (str2 == null) {
            return false;
        }
        aVar.a(u(str2));
        new b().a(v(str));
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void x(String str) {
    }
}
