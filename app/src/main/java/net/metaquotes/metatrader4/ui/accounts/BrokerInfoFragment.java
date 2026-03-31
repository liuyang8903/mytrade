package net.metaquotes.metatrader4.ui.accounts;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.lifecycle.f0;
import defpackage.fd1;
import defpackage.gh;
import defpackage.td3;
import defpackage.zx1;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.ui.accounts.BrokerInfoFragment;
import net.metaquotes.metatrader4.ui.accounts.h;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class BrokerInfoFragment extends o {
    private ViewFlipper J0;
    private View K0;
    private TextView L0;
    private View M0;
    private TextView N0;
    private View O0;
    private TextView P0;
    private View Q0;
    private TextView R0;
    private View S0;
    private TextView T0;
    private View U0;
    private TextView V0;
    private View W0;
    private TextView X0;
    private View Y0;
    private TextView Z0;
    private TextView a1;
    private Button b1;
    private h c1;
    td3 d1;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[h.c.values().length];
            a = iArr;
            try {
                iArr[h.c.NOT_FOUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[h.c.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[h.c.SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[h.c.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U2(View view) {
        String w = this.c1.w();
        if (TextUtils.isEmpty(w)) {
            return;
        }
        this.d1.a(N(), w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V2(boolean z) {
        Button button = this.b1;
        if (button != null) {
            button.setVisibility(z ? 0 : 8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void W2(String str) {
        this.W0.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.X0.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X2(String str) {
        this.M0.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.N0.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y2(String str) {
        this.U0.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.V0.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z2(String str) {
        this.Q0.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.R0.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a3(String str) {
        this.Y0.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.Z0.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b3(String str) {
        this.O0.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.P0.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c3(String str) {
        this.K0.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.L0.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d3(h.b bVar) {
        if (bVar == null || TextUtils.isEmpty(bVar.f()) || TextUtils.isEmpty(bVar.e())) {
            this.a1.setText(o0(R.string.non_regulated));
            return;
        }
        String b = fd1.b(bVar.e());
        if (bVar.d()) {
            this.a1.setText(p0(R.string.regulated_in, b));
        } else if (bVar.c()) {
            this.a1.setText(p0(R.string.authorized_in, b));
        } else {
            this.a1.setText(o0(R.string.non_regulated));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e3(h.c cVar) {
        if (this.J0 == null) {
            return;
        }
        int i = a.a[cVar.ordinal()];
        if (i == 1) {
            this.J0.setDisplayedChild(2);
            return;
        }
        if (i == 2) {
            this.J0.setDisplayedChild(1);
        } else if (i == 3 || i == 4) {
            this.J0.setDisplayedChild(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f3(String str) {
        this.S0.setVisibility(TextUtils.isEmpty(str) ? 8 : 0);
        this.T0.setText(str);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        this.c1 = (h) new f0(this).b(h.class);
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_broker_info, viewGroup, false);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        A2(R.string.broker_info);
        D2();
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.J0 = (ViewFlipper) view.findViewById(R.id.view_flipper);
        this.K0 = view.findViewById(R.id.reg_number_line);
        this.L0 = (TextView) view.findViewById(R.id.reg_number_value);
        this.M0 = view.findViewById(R.id.company_name_line);
        this.N0 = (TextView) view.findViewById(R.id.company_name_value);
        this.O0 = view.findViewById(R.id.reg_addr_line);
        this.P0 = (TextView) view.findViewById(R.id.reg_addr_value);
        this.Q0 = view.findViewById(R.id.office_addr_line);
        this.R0 = (TextView) view.findViewById(R.id.office_addr_value);
        this.S0 = view.findViewById(R.id.website_line);
        this.T0 = (TextView) view.findViewById(R.id.website_value);
        this.U0 = view.findViewById(R.id.generic_email_line);
        this.V0 = (TextView) view.findViewById(R.id.generic_email_value);
        this.W0 = view.findViewById(R.id.abuse_email_line);
        this.X0 = (TextView) view.findViewById(R.id.abuse_email_value);
        this.Y0 = view.findViewById(R.id.phone_line);
        this.Z0 = (TextView) view.findViewById(R.id.phone_value);
        this.O0 = view.findViewById(R.id.regulation_line);
        this.a1 = (TextView) view.findViewById(R.id.regulation_value);
        Button button = (Button) view.findViewById(R.id.broker_report_button);
        this.b1 = button;
        button.setOnClickListener(new View.OnClickListener() { // from class: tg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                BrokerInfoFragment.this.U2(view2);
            }
        });
        this.c1.E().j(t0(), new zx1() { // from class: yg
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.e3((h.c) obj);
            }
        });
        this.c1.C().j(t0(), new zx1() { // from class: zg
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.c3((String) obj);
            }
        });
        this.c1.x().j(t0(), new zx1() { // from class: ah
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.X2((String) obj);
            }
        });
        this.c1.B().j(t0(), new zx1() { // from class: bh
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.b3((String) obj);
            }
        });
        this.c1.z().j(t0(), new zx1() { // from class: ch
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.Z2((String) obj);
            }
        });
        this.c1.F().j(t0(), new zx1() { // from class: dh
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.f3((String) obj);
            }
        });
        this.c1.y().j(t0(), new zx1() { // from class: eh
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.Y2((String) obj);
            }
        });
        this.c1.v().j(t0(), new zx1() { // from class: ug
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.W2((String) obj);
            }
        });
        this.c1.A().j(t0(), new zx1() { // from class: vg
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.a3((String) obj);
            }
        });
        this.c1.D().j(t0(), new zx1() { // from class: wg
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.d3((h.b) obj);
            }
        });
        this.c1.G().j(t0(), new zx1() { // from class: xg
            @Override // defpackage.zx1
            public final void d(Object obj) {
                BrokerInfoFragment.this.V2(((Boolean) obj).booleanValue());
            }
        });
        this.c1.I(new gh(L()).k());
    }
}
