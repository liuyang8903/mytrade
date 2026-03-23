package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.d2;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class x32 {
    private final cq2 a;
    private final jb2 b;
    private final d2 c;
    private final wd2 d;
    private final r4 e;

    public x32(cq2 cq2Var, jb2 jb2Var, d2 d2Var, wd2 wd2Var, r4 r4Var) {
        this.a = cq2Var;
        this.b = jb2Var;
        this.c = d2Var;
        this.d = wd2Var;
        this.e = r4Var;
    }

    public void a(BaseBundle baseBundle, Context context) {
        String string = baseBundle.getString("registration_id");
        String string2 = baseBundle.getString("error");
        if (!TextUtils.isEmpty(string)) {
            b(context, string);
        }
        if (string2 != null) {
            if ("SERVICE_NOT_AVAILABLE".equals(string2)) {
                long j = this.d.getLong("GCM.Backoff", 2000L);
                Intent intent = new Intent("net.metaquotes.channels.intent.REGISTRATION");
                ((AlarmManager) context.getSystemService("alarm")).set(3, SystemClock.elapsedRealtime() + j, PendingIntent.getBroadcast(context, 0, intent, Build.VERSION.SDK_INT >= 23 ? 67108864 : 0));
                this.d.putLong("GCM.Backoff", j * 2);
                return;
            }
            if ("PHONE_REGISTRATION_ERROR".equals(string2) || "INVALID_PARAMETERS".equals(string2)) {
                this.d.putInt("GCM.Status", 1);
                this.e.a("MQID Failed");
            } else if ("ACCOUNT_MISSING".equals(string2)) {
                this.d.putInt("GCM.Status", 2);
                this.e.a("MQID Failed");
            } else if ("AUTHENTICATION_FAILED".equals(string2)) {
                this.d.putInt("GCM.Status", 3);
                this.e.a("MQID Failed");
            }
        }
    }

    public void b(Context context, String str) {
        if (!TextUtils.equals(this.a.b(), str)) {
            this.c.L0();
        }
        this.a.a(str);
        this.d.putLong("GCM.Backoff", 2000L);
        this.d.putInt("GCM.Status", 0);
        Publisher.publish(1009);
        this.b.b(context, false);
    }
}
