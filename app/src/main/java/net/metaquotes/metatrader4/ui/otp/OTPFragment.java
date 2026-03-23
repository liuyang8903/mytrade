package net.metaquotes.metatrader4.ui.otp;

import android.os.AsyncTask;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.navigation.fragment.NavHostFragment;
import defpackage.dg2;
import defpackage.e62;
import defpackage.uo1;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.Timer;
import java.util.TimerTask;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.tools.Settings;
import net.metaquotes.metatrader4.ui.otp.OTPFragment;
import net.metaquotes.metatrader4.ui.widgets.OTPCounter;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class OTPFragment extends net.metaquotes.metatrader4.ui.otp.a implements View.OnClickListener {
    b J0;
    e62 K0;
    private Timer L0;
    OTPCounter M0;
    TextView N0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a extends TimerTask {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void b() {
            if (OTPFragment.this.M0 != null) {
                long d = Settings.d("OTP.TimeDelta", 0L) * 1000;
                float currentTimeMillis = 1000.0f - (((System.currentTimeMillis() - d) % 30000) / 30.0f);
                OTPFragment.this.M0.a(currentTimeMillis, 1000 - ((OTPFragment.this.J2() % 30000) / 30));
            }
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            FragmentActivity H = OTPFragment.this.H();
            if (H == null) {
                return;
            }
            H.runOnUiThread(new Runnable() { // from class: net.metaquotes.metatrader4.ui.otp.c
                @Override // java.lang.Runnable
                public final void run() {
                    OTPFragment.a.this.b();
                }
            });
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b extends dg2 {
        public b() {
            super(OTPFragment.this.i0());
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onPostExecute(Long l) {
            super.onPostExecute(l);
            OTPFragment.this.L2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long J2() {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return 0L;
        }
        return r0.getSyncTime() * 1000;
    }

    private void K2() {
        b bVar = this.J0;
        if (bVar == null || bVar.getStatus() == AsyncTask.Status.FINISHED) {
            this.J0 = new b();
        }
        if (this.J0.getStatus() == AsyncTask.Status.PENDING) {
            this.J0.execute(new Void[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L2() {
        if (this.N0 == null) {
            return;
        }
        long d = Settings.d("OTP.SyncTime", -1L);
        if (d == -1) {
            this.N0.setVisibility(8);
            return;
        }
        Date date = new Date(d);
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.clear(12);
        calendar.clear(14);
        if (date.before(calendar.getTime())) {
            this.N0.setVisibility(8);
            return;
        }
        String format = new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date);
        this.N0.setText("Last in " + format);
        this.N0.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_otp, viewGroup, false);
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        z2(R.string.otp_title);
        L2();
        Timer timer = new Timer();
        this.L0 = timer;
        timer.scheduleAtFixedRate(new a(), 0L, 30L);
        if (System.currentTimeMillis() - Settings.d("OTP.SyncTime", 0L) > 86400000) {
            K2();
        }
        L2();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        Timer timer = this.L0;
        if (timer != null) {
            timer.cancel();
        }
        this.L0 = null;
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        view.findViewById(R.id.otp_sync_time).setOnClickListener(this);
        view.findViewById(R.id.otp_bind_account).setOnClickListener(this);
        view.findViewById(R.id.otp_change_password).setOnClickListener(this);
        this.N0 = (TextView) view.findViewById(R.id.otp_sync_last);
        OTPCounter oTPCounter = (OTPCounter) view.findViewById(R.id.otp_widget);
        this.M0 = oTPCounter;
        if (oTPCounter != null) {
            oTPCounter.c();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.otp_sync_time) {
            K2();
            return;
        }
        if (id == R.id.otp_bind_account) {
            NavHostFragment.o2(this).J(R.id.nav_otp_bind);
        } else if (id == R.id.otp_change_password) {
            NavHostFragment.o2(this).K(R.id.nav_otp_password, new uo1(true).b());
        }
    }
}
