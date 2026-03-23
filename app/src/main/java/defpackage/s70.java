package defpackage;

import android.net.Uri;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import net.metaquotes.finteza.FintezaConnect;
import net.metaquotes.metatrader4.ReferralDetails;
import net.metaquotes.metatrader4.terminal.TerminalNative;
import net.metaquotes.metatrader4.terminal.TerminalNetwork;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class s70 {
    private static final Map b = new HashMap();
    private final Map a = new HashMap();

    public static void b(String str, String str2) {
        b.put(str, str2);
    }

    public s70 a(String str, String str2) {
        this.a.put(str, str2);
        return this;
    }

    public String c() {
        HashMap hashMap = new HashMap(b);
        hashMap.putAll(this.a);
        hashMap.put("tid", TerminalNative.getDeviceID());
        hashMap.put("mqid", Settings.e());
        String r = TerminalNetwork.r();
        hashMap.put("srvid", r);
        if (!TextUtils.isEmpty(r)) {
            hashMap.put("srvlast", TerminalNetwork.q());
        }
        hashMap.put("_fz_uniq", FintezaConnect.getUniq());
        Object f = Settings.f("Referral");
        if (f instanceof ReferralDetails) {
            ReferralDetails referralDetails = (ReferralDetails) f;
            if (referralDetails.a()) {
                hashMap.put("utm_android_referrer", Uri.encode(referralDetails.m));
                hashMap.put("referrer_install", String.valueOf(referralDetails.o));
                hashMap.put("referrer_click", String.valueOf(referralDetails.n));
            }
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getValue())) {
                if (sb.length() > 0) {
                    sb.append(";");
                }
                sb.append((String) entry.getKey());
                sb.append("=");
                sb.append((String) entry.getValue());
            }
        }
        return sb.toString();
    }
}
