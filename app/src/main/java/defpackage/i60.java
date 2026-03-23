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

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class i60 {
    private final Context a;
    private final uv2 b;
    private boolean c;

    public i60(Context context, uv2 uv2Var) {
        this.a = context;
        this.b = uv2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(g60 g60Var, e52 e52Var) {
        e52 e52Var2;
        Exception exc;
        String b;
        String b2;
        String e;
        String str;
        AccountRecord t;
        String str2;
        String str3;
        try {
            b = ou2.b(this.a);
            b2 = CryptUtil.b(new ContactDevSignature().getSignature(ou2.a(b)));
            e = Settings.e();
            str = Build.BRAND + " " + Build.DEVICE;
            t = ug1.t();
            if (t != null) {
                try {
                    str2 = t.o;
                } catch (Exception e2) {
                    exc = e2;
                    e52Var2 = e52Var;
                    e52Var2.b(exc);
                }
            } else {
                str2 = null;
            }
            str3 = str2;
            if (g60Var.c.equals(u50.TRADING_ACCOUNT.b()) && str3 != null) {
                if (str3.equals("MetaQuotes-Demo")) {
                    e52Var.b(new da1());
                    return;
                } else if (!this.c) {
                    e52Var.b(new eh());
                    this.c = true;
                    return;
                }
            }
            this.c = false;
            e52Var2 = e52Var;
        } catch (Exception e3) {
            e = e3;
            e52Var2 = e52Var;
        }
        try {
            d(e52Var2, g60Var, b, b2, 1449, e, str, t, str3);
        } catch (Exception e4) {
            e = e4;
            exc = e;
            e52Var2.b(exc);
        }
    }

    private void d(e52 e52Var, g60 g60Var, String str, String str2, int i, String str3, String str4, AccountRecord accountRecord, String str5) {
        HttpURLConnection c = new jp0("https://support.metaquotes.net/public/servicedesk/send/developers").e(this.b.a()).b("Name", g60Var.a).b("Email", g60Var.b).b("Category", g60Var.c).b("Title", g60Var.d).b("Email", g60Var.b).b("Message", g60Var.e).b("Uniq", str).b("MqId", str3).b("Device", str4).b("Os", "Android").a("Version", 4).a("Build", i).b("AccountServer", str5).b("AccountLogin", String.valueOf(accountRecord.n)).b("Signature", str2).b("AttachedFileName", "logs.txt").b("AttachedFileContentBase64", new r31().c(new z81().c()).a()).c();
        int responseCode = c.getResponseCode();
        if (responseCode != 200) {
            e52Var.b(new v50("HTTP error. Code: " + responseCode));
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(xw0.b(c));
            if (!jSONObject.optString("result").equals("failed")) {
                e52Var.a(null);
                return;
            }
            String optString = jSONObject.optString("message");
            if (optString.isEmpty()) {
                optString = "Can't send report to developer.";
            }
            e52Var.b(new v50(optString));
        } catch (JSONException unused) {
            e52Var.b(new v50("Response format is invalid."));
        }
    }

    public void c(final e52 e52Var, final g60 g60Var) {
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: h60
            @Override // java.lang.Runnable
            public final void run() {
                i60.this.b(g60Var, e52Var);
            }
        });
    }
}
