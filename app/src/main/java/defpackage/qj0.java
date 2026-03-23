package defpackage;

import android.text.TextUtils;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.MT4Application;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class qj0 {
    private static volatile boolean a = false;

    private static Map a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("value", str);
        hashMap.put("unit", "srv");
        return hashMap;
    }

    private static String b() {
        AccountRecord accountRecord;
        AccountRecord accountsGet;
        a r0 = a.r0();
        if (r0 != null) {
            long d = Settings.d("Main.LastAccount", 0L);
            if (d > 0 && (accountsGet = r0.accountsGet(d)) != null && !TextUtils.isEmpty(accountsGet.o)) {
                return accountsGet.o;
            }
            LinkedList linkedList = new LinkedList();
            r0.accountsGet(linkedList);
            if (!linkedList.isEmpty() && (accountRecord = linkedList.get(0)) != null && !TextUtils.isEmpty(accountRecord.o)) {
                return accountRecord.o;
            }
        }
        List<String> d2 = uw1.d();
        if (d2 == null || d2.isEmpty()) {
            return "MetaQuotes-Demo";
        }
        for (String str : d2) {
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return "MetaQuotes-Demo";
    }

    public static void c(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("unit", "name");
        hashMap.put("value", str);
        FintezaConnect.pushEventOur("Indicator Add", hashMap);
    }

    public static void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        HashMap hashMap = new HashMap();
        hashMap.put("unit", "name");
        hashMap.put("value", str);
        FintezaConnect.pushEventOur("Indicator Delete", hashMap);
    }

    public static void e(String str, String str2) {
        f(str, str2, null);
    }

    public static void g() {
        FintezaConnect.pushEventOur("Account Delete");
    }

    public static void h() {
        FintezaConnect.pushEventOur("Account Demo");
    }

    public static void i() {
        FintezaConnect.pushEventOur("Community Click");
    }

    public static void j(String str, String str2, List list) {
        synchronized (ug1.class) {
            if (a) {
                return;
            }
            boolean z = true;
            a = true;
            StringBuilder sb = new StringBuilder();
            if (list != null) {
                for (int i = 0; i < list.size(); i++) {
                    String str3 = (String) list.get(i);
                    if (str3 != null) {
                        if (sb.length() != 0) {
                            sb.append(",");
                        }
                        sb.append(URLEncoder.encode(str3));
                    }
                }
            }
            HashMap hashMap = new HashMap();
            hashMap.put("servers", sb.toString());
            if (sb.length() <= 0 && TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
                z = false;
            }
            boolean isUniqConfirmed = FintezaConnect.isUniqConfirmed();
            if (z && isUniqConfirmed) {
                FintezaConnect.pushEventOur("Confirm", hashMap);
            } else {
                FintezaConnect.pushEventOur("Confirm Fail");
            }
            if (isUniqConfirmed) {
                return;
            }
            ou2.f(MT4Application.d());
        }
    }

    public static void k() {
        FintezaConnect.pushEventOur("Install Tradays");
    }

    public static void l() {
        FintezaConnect.pushEventOur("Open Tradays");
    }

    public static void m() {
        FintezaConnect.pushEventOur("OTP Link");
    }

    public static void n() {
        FintezaConnect.pushEventOur("OTP Unlink");
    }

    public static void o(long j, int i, long j2) {
        FintezaConnect.pushEventOur("Review Techsupport", "&usage=" + j + "&sessions=" + i + "&update=" + j2);
    }

    public static void p(long j, int i, long j2) {
        FintezaConnect.pushEventOur("Review AppStore", "&usage=" + j + "&sessions=" + i + "&update=" + j2);
    }

    public static void q(long j, int i, long j2) {
        FintezaConnect.pushEventOur("Review Ignore", "&usage=" + j + "&sessions=" + i + "&update=" + j2);
    }

    public static void r(long j, int i, long j2) {
        FintezaConnect.pushEventOur("Review Reject", "&usage=" + j + "&sessions=" + i + "&update=" + j2);
    }

    public static void s() {
        FintezaConnect.pushEventOur("Run MT5");
    }

    public static void t(String str) {
        if (TextUtils.isEmpty(str)) {
            str = b();
        }
        long d = Settings.d("Preferential.DaySession", 0L);
        long currentTimeMillis = System.currentTimeMillis() / 86400000;
        if (currentTimeMillis != d) {
            Map a2 = a(str);
            if (x52.f()) {
                FintezaConnect.pushEventOur("Run Start Root", (Map<String, String>) a2);
            } else {
                FintezaConnect.pushEventOur("Run Start", (Map<String, String>) a2);
            }
            Settings.p("Preferential.DaySession", currentTimeMillis);
        }
    }

    public static void f(String str, String str2, String str3) {
    }
}
