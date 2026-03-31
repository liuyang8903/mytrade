package net.metaquotes.metatrader4.ui.otp;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.jg2;
import defpackage.k61;
import defpackage.l61;
import defpackage.nw2;
import defpackage.ob1;
import defpackage.p71;
import defpackage.pb1;
import defpackage.s80;
import defpackage.tw1;
import defpackage.w90;
import defpackage.x90;
import defpackage.yv1;
import defpackage.zd0;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.otp.c;
import net.metaquotes.metatrader4.ui.widgets.OTPCounter;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class OTPFragment extends net.metaquotes.metatrader4.ui.otp.a implements View.OnClickListener {
    public jg2 J0;
    private OTPCounter K0;
    private TextView L0;
    private p71 M0;
    private boolean N0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class a extends nw2 implements bw0 {
        int n;
        private /* synthetic */ Object o;

        a(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            a aVar = OTPFragment.this.new a(s80Var);
            aVar.o = obj;
            return aVar;
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            w90 w90Var = (w90) this.o;
            Object e = l61.e();
            int i = this.n;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bf2.b(obj);
            while (x90.f(w90Var)) {
                OTPFragment.this.N2();
                this.o = w90Var;
                this.n = 1;
                if (zd0.b(30L, this) == e) {
                    return e;
                }
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return OTPFragment.this.new b(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            b bVar;
            Throwable th;
            c cVar;
            Resources i0;
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                try {
                    cVar = c.a;
                    i0 = OTPFragment.this.i0();
                    k61.d(i0, "getResources(...)");
                    this.n = 1;
                    bVar = this;
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                }
                try {
                    obj = c.j(cVar, i0, 0, bVar, 2, null);
                    if (obj == e) {
                        return e;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    th = th;
                    OTPFragment.this.N0 = false;
                    throw th;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                try {
                    bf2.b(obj);
                    bVar = this;
                } catch (Throwable th4) {
                    th = th4;
                    bVar = this;
                    OTPFragment.this.N0 = false;
                    throw th;
                }
            }
            c.a aVar = (c.a) obj;
            if (aVar instanceof c.a.b) {
                OTPFragment.this.O2();
            } else if (!(aVar instanceof c.a.C0153a)) {
                throw new yv1();
            }
            OTPFragment.this.N0 = false;
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    private final void L2() {
        p71 b2;
        ob1 t0 = t0();
        k61.d(t0, "getViewLifecycleOwner(...)");
        b2 = ci.b(pb1.a(t0), null, null, new a(null), 3, null);
        this.M0 = b2;
    }

    private final void M2() {
        if (this.N0) {
            return;
        }
        this.N0 = true;
        ob1 t0 = t0();
        k61.d(t0, "getViewLifecycleOwner(...)");
        ci.b(pb1.a(t0), null, null, new b(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void N2() {
        OTPCounter oTPCounter = this.K0;
        if (oTPCounter == null) {
            return;
        }
        long j = 30000;
        oTPCounter.a(1000.0f - ((r1.d() % j) / 30.0f), 1000 - ((c.a.g() % j) / 30));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O2() {
        TextView textView = this.L0;
        if (textView == null) {
            return;
        }
        Long e = c.a.e();
        if (e == null || e.longValue() == -1) {
            textView.setVisibility(8);
            return;
        }
        Date date = new Date(e.longValue());
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.clear(12);
        calendar.clear(14);
        if (date.before(calendar.getTime())) {
            textView.setVisibility(8);
            return;
        }
        textView.setText("Last in " + new SimpleDateFormat("HH:mm", Locale.getDefault()).format(date));
        textView.setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k61.e(layoutInflater, "inflater");
        return layoutInflater.inflate(R.layout.fragment_otp, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        D2();
        A2(R.string.otp_title);
        O2();
        L2();
        if (c.a.h()) {
            M2();
        }
        O2();
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        p71 p71Var = this.M0;
        if (p71Var != null) {
            p71.a.a(p71Var, null, 1, null);
        }
        this.M0 = null;
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        k61.e(view, "view");
        super.n1(view, bundle);
        view.findViewById(R.id.otp_sync_time).setOnClickListener(this);
        view.findViewById(R.id.otp_bind_account).setOnClickListener(this);
        view.findViewById(R.id.otp_change_password).setOnClickListener(this);
        this.L0 = (TextView) view.findViewById(R.id.otp_sync_last);
        OTPCounter oTPCounter = (OTPCounter) view.findViewById(R.id.otp_widget);
        this.K0 = oTPCounter;
        if (oTPCounter != null) {
            oTPCounter.c();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k61.e(view, "v");
        int id = view.getId();
        if (id == R.id.otp_bind_account) {
            androidx.navigation.fragment.a.a(this).J(R.id.nav_otp_bind);
            return;
        }
        if (id == R.id.otp_change_password) {
            androidx.navigation.fragment.a.a(this).K(R.id.nav_otp_password, new tw1(true).b());
        } else {
            if (id != R.id.otp_sync_time) {
                return;
            }
            M2();
        }
    }
}
