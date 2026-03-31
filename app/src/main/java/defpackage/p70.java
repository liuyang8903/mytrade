package defpackage;

import android.content.Context;
import android.os.Build;
import java.net.HttpURLConnection;
import java.util.concurrent.Executors;
import net.metaquotes.channels.CryptUtil;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.types.AccountRecord;
import net.metaquotes.tools.ContactDevSignature;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class p70 {
    private final Context a;
    private final k93 b;
    private boolean c;

    public p70(Context context, k93 k93Var) {
        this.a = context;
        this.b = k93Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(n70 n70Var, ze2 ze2Var) {
        ze2 ze2Var2;
        Exception exc;
        String b;
        String b2;
        String e;
        String str;
        AccountRecord t;
        String str2;
        String str3;
        try {
            b = z73.b(this.a);
            b2 = CryptUtil.b(new ContactDevSignature().getSignature(z73.a(b)));
            e = Settings.e();
            str = Build.BRAND + " " + Build.DEVICE;
            t = vm1.t();
            if (t != null) {
                try {
                    str2 = t.o;
                } catch (Exception e2) {
                    exc = e2;
                    ze2Var2 = ze2Var;
                    ze2Var2.b(exc);
                }
            } else {
                str2 = null;
            }
            str3 = str2;
            if (n70Var.c.equals(b70.TRADING_ACCOUNT.e()) && str3 != null) {
                if (str3.equals("MetaQuotes-Demo")) {
                    ze2Var.b(new ff1());
                    return;
                } else if (!this.c) {
                    ze2Var.b(new oh());
                    this.c = true;
                    return;
                }
            }
            this.c = false;
            ze2Var2 = ze2Var;
        } catch (Exception e3) {
            e = e3;
            ze2Var2 = ze2Var;
        }
        try {
            d(ze2Var2, n70Var, b, b2, 1460, e, str, t, str3);
        } catch (Exception e4) {
            e = e4;
            exc = e;
            ze2Var2.b(exc);
        }
    }

    private void d(ze2 ze2Var, n70 n70Var, String str, String str2, int i, String str3, String str4, AccountRecord accountRecord, String str5) {
        HttpURLConnection c = new ht0("https://support.metaquotes.net/public/servicedesk/send/developers").e(this.b.a()).b("Name", n70Var.a).b("Email", n70Var.b).b("Category", n70Var.c).b("Title", n70Var.d).b("Email", n70Var.b).b("Message", n70Var.e).b("Uniq", str).b("MqId", str3).b("Device", str4).b("Os", "Android").a("Version", 4).a("Build", i).b("AccountServer", str5).b("AccountLogin", String.valueOf(accountRecord.n)).b("Signature", str2).b("AttachedFileName", "logs.txt").b("AttachedFileContentBase64", new l81().c(new be1().c()).a()).c();
        int responseCode = c.getResponseCode();
        if (responseCode != 200) {
            ze2Var.b(new c70("HTTP error. Code: " + responseCode));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(k11.b(c));
            if (!jSONObject.optString("result").equals("failed")) {
                ze2Var.a(null);
                return;
            }
            String optString = jSONObject.optString("message");
            if (optString.isEmpty()) {
                optString = "Can't send report to developer.";
            }
            ze2Var.b(new c70(optString));
        } catch (JSONException unused) {
            ze2Var.b(new c70("Response format is invalid."));
        }
    }

    public void c(final ze2 ze2Var, final n70 n70Var) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: o70
            @Override // java.lang.Runnable
            public final void run() {
                p70.this.b(n70Var, ze2Var);
            }
        });
    }
}
