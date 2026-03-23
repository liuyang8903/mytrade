package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.HttpURLConnection;
import net.metaquotes.channels.SocketChatEngine;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class fa1 {
    private final dp2 a;
    private final sw0 b;

    public fa1(dp2 dp2Var, sw0 sw0Var) {
        this.a = dp2Var;
        this.b = sw0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(f52 f52Var) {
        HttpURLConnection c = this.b.c("https://www.mql5.com/api/users/delete_account", new Uri.Builder().appendQueryParameter("token", SocketChatEngine.nativeToken()).build().getEncodedQuery());
        try {
            if (c == null) {
                f52Var.b(new IOException("Can't send request. The connection is NULL."));
                return;
            }
            try {
                int responseCode = c.getResponseCode();
                if (responseCode == 200) {
                    f52Var.a(200);
                } else {
                    if (responseCode != 500 && responseCode != 404) {
                        if (responseCode == 403) {
                            f52Var.b(new od2());
                        }
                    }
                    f52Var.b(new IOException("HTTP code: " + responseCode));
                }
                c.disconnect();
            } catch (IOException e) {
                f52Var.b(e);
                c.disconnect();
            }
        } catch (Throwable th) {
            c.disconnect();
            throw th;
        }
    }

    public String b(String str, String str2, String str3) {
        return "https://www.mql5.com/{lang}/users/{login}/servicedesk/enter?iAuth=".replace("{lang}", str).replace("{login}", str2) + str3;
    }

    public void d(final f52 f52Var) {
        this.a.execute(new Runnable() { // from class: ea1
            @Override // java.lang.Runnable
            public final void run() {
                fa1.this.c(f52Var);
            }
        });
    }
}
