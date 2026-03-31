package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.BaseBundle;
import android.os.SystemClock;
import android.text.TextUtils;
import net.metaquotes.channels.Publisher;
import net.metaquotes.channels.e2;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class pd2 {
    private final o23 a;
    private final im2 b;
    private final e2 c;
    private final yo2 d;
    private final l4 e;

    public pd2(o23 o23Var, im2 im2Var, e2 e2Var, yo2 yo2Var, l4 l4Var) {
        this.a = o23Var;
        this.b = im2Var;
        this.c = e2Var;
        this.d = yo2Var;
        this.e = l4Var;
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
                ((AlarmManager) context.getSystemService("alarm")).set(3, SystemClock.elapsedRealtime() + j, PendingIntent.getBroadcast(context, 0, intent, 67108864));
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
