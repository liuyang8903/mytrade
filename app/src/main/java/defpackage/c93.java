package defpackage;

import com.google.android.gms.common.api.Status;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class c93 implements Runnable {
    private static final f91 o = new f91("RevokeAccessOperation", new String[0]);
    private final String m;
    private final gi2 n = new gi2(null);

    public c93(String str) {
        this.m = kw1.f(str);
    }

    public static pt1 a(String str) {
        if (str == null) {
            return rt1.a(new Status(4), null);
        }
        c93 c93Var = new c93(str);
        new Thread(c93Var).start();
        return c93Var.n;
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
            int i = f93.a;
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                status = Status.r;
            } else {
                o.b("Unable to revoke access!", new Object[0]);
            }
            f91 f91Var = o;
            StringBuilder sb2 = new StringBuilder(String.valueOf(responseCode).length() + 15);
            sb2.append("Response Code: ");
            sb2.append(responseCode);
            f91Var.a(sb2.toString(), new Object[0]);
        } catch (IOException e) {
            o.b("IOException when revoking access: ".concat(String.valueOf(e.toString())), new Object[0]);
        } catch (Exception e2) {
            o.b("Exception when revoking access: ".concat(String.valueOf(e2.toString())), new Object[0]);
        }
        this.n.f(status);
    }
}
