package defpackage;

import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class gp3 implements Runnable {
    private static final he1 o = new he1("RevokeAccessOperation", new String[0]);
    private final String m;
    private final xt2 n = new xt2(null);

    public gp3(String str) {
        this.m = x42.f(str);
    }

    public static x12 a(String str) {
        if (str == null) {
            return z12.a(new Status(4), null);
        }
        gp3 gp3Var = new gp3(str);
        new Thread(gp3Var).start();
        return gp3Var.n;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Status status = Status.t;
        try {
            String str = this.m;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 50);
            sb.append("https://accounts.google.com/o/oauth2/revoke?token=");
            sb.append(str);
            URL url = new URL(sb.toString());
            int i = jp3.a;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.r;
            } else {
                o.b("Unable to revoke access!", new Object[0]);
            }
            he1 he1Var = o;
            StringBuilder sb2 = new StringBuilder(String.valueOf(responseCode).length() + 15);
            sb2.append("Response Code: ");
            sb2.append(responseCode);
            he1Var.a(sb2.toString(), new Object[0]);
        } catch (IOException e) {
            o.b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]);
        } catch (Exception e2) {
            o.b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]);
        }
        this.n.f(status);
    }
}
