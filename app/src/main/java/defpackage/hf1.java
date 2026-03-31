package defpackage;

import android.net.Uri;
import java.io.IOException;
import java.net.HttpURLConnection;
import net.metaquotes.channels.SocketChatEngine;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class hf1 {
    private final m13 a;
    private final f11 b;

    public hf1(m13 m13Var, f11 f11Var) {
        this.a = m13Var;
        this.b = f11Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void c(af2 af2Var) {
        HttpURLConnection c = this.b.c("https://www.mql5.com/api/users/delete_account", new Uri.Builder().appendQueryParameter("token", SocketChatEngine.nativeToken()).build().getEncodedQuery());
        try {
            if (c == null) {
                af2Var.b(new IOException("Can't send request. The connection is NULL."));
                return;
            }
            try {
                int responseCode = c.getResponseCode();
                if (responseCode == 200) {
                    af2Var.a(200);
                } else {
                    if (responseCode != 500 && responseCode != 404) {
                        if (responseCode == 403) {
                            af2Var.b(new qo2());
                        }
                    }
                    af2Var.b(new IOException("HTTP code: " + responseCode));
                }
                c.disconnect();
            } catch (IOException e) {
                af2Var.b(e);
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

    public void d(final af2 af2Var) {
        this.a.execute(new Runnable() { // from class: gf1
            @Override // java.lang.Runnable
            public final void run() {
                hf1.this.c(af2Var);
            }
        });
    }
}
