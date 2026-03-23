package defpackage;

import android.content.res.Resources;
import android.os.AsyncTask;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import net.metaquotes.metatrader4.terminal.a;
import net.metaquotes.metatrader4.tools.ExceptionHandler;
import net.metaquotes.metatrader4.tools.Journal;
import net.metaquotes.metatrader4.tools.Settings;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class dg2 extends AsyncTask {
    private String a = "time.google.com";
    private WeakReference b;
    private a c;

    public dg2(Resources resources) {
        this.b = new WeakReference(resources);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Long doInBackground(Void... voidArr) {
        eg2 eg2Var = new eg2();
        eg2Var.d(this.a, 1000);
        long a = eg2Var.a();
        long currentTimeMillis = System.currentTimeMillis();
        if (a < 1440430036) {
            Journal.add("Time", "synchronization with server: \"" + this.a + "\" failed (incorrect time)");
            return Long.valueOf(currentTimeMillis);
        }
        if (this.c == null) {
            this.c = a.r0();
        }
        if (this.c != null) {
            long j = (currentTimeMillis - a) / 1000;
            Settings.p("OTP.TimeDelta", j);
            Settings.p("OTP.SyncTime", currentTimeMillis);
            this.c.setUnixTimeDelta(j);
            Journal.add("Time", "synchronization with server: \"" + this.a + "\", delta: " + j);
        } else {
            Journal.add("Time", "synchronization with server: \"" + this.a + "\", failed");
        }
        this.c = null;
        return Long.valueOf(currentTimeMillis);
    }

    @Override // android.os.AsyncTask
    protected void onPreExecute() {
        super.onPreExecute();
        try {
            String string = ((Resources) this.b.get()).getString(Resources.getSystem().getIdentifier("config_ntpServer", "string", "android"));
            if (!TextUtils.isEmpty(string)) {
                this.a = string;
            }
        } catch (Resources.NotFoundException unused) {
            this.a = "time.google.com";
        } catch (Exception e) {
            ExceptionHandler.d(e);
            cancel(false);
        }
        this.c = a.r0();
    }
}
