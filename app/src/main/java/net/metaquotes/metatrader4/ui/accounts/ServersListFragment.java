package net.metaquotes.metatrader4.ui.accounts;

import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ViewFlipper;
import androidx.lifecycle.f0;
import androidx.navigation.fragment.NavHostFragment;
import androidx.recyclerview.widget.RecyclerView;
import defpackage.ao2;
import defpackage.co2;
import defpackage.d82;
import defpackage.g1;
import defpackage.gh;
import defpackage.jg2;
import defpackage.ml1;
import defpackage.py1;
import defpackage.qp1;
import defpackage.qy1;
import defpackage.rh;
import defpackage.vm1;
import defpackage.zh1;
import defpackage.zx1;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.accounts.ServersListFragment;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ServersListFragment extends r {
    private boolean J0 = false;
    private final d82 K0 = new a();
    private final TextWatcher L0 = new b();
    private final s M0 = new s();
    private co2 N0;
    private ViewFlipper O0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class a implements d82 {
        a() {
        }

        @Override // defpackage.d82
        public void a(int i, int i2, Object obj) {
            if (ServersListFragment.this.M0 != null) {
                ServersListFragment.this.M0.n();
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class c implements qy1 {
        c() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(ao2 ao2Var) {
            ServersListFragment.this.U2(ao2Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class d implements qy1 {
        d() {
        }

        @Override // defpackage.qy1
        public /* synthetic */ void a(Object obj) {
            py1.b(this, obj);
        }

        @Override // defpackage.qy1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(ao2 ao2Var) {
            ServersListFragment.this.R2(ao2Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class e extends androidx.fragment.app.f {
        @Override // androidx.fragment.app.f
        public Dialog s2(Bundle bundle) {
            zh1 zh1Var = new zh1(R1());
            zh1Var.R(R.string.cant_find_brocker);
            zh1Var.F(R.string.ask_brocker_for_support);
            zh1Var.N("Ok", null);
            zh1Var.B(true);
            return zh1Var.a();
        }
    }

    private void O2(rh rhVar) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        if (r0.serversGet(rhVar.c()) == null) {
            r0.v(rhVar.a(), rhVar.d(), rhVar.b(), rhVar.e());
        } else {
            r0.C(rhVar.a(), rhVar.d(), rhVar.b(), rhVar.e());
        }
    }

    private boolean P2() {
        Bundle L = L();
        if (L == null) {
            return false;
        }
        return L.getBoolean("is_demo", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q2(View view) {
        new e().A2(M(), "broker_dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R2(ao2 ao2Var) {
        NavHostFragment.o2(this).K(R.id.nav_broker_info, new gh(!TextUtils.isEmpty(ao2Var.c()) ? ao2Var.c() : ao2Var.a()).b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S2(List list) {
        this.M0.S(list);
        ViewFlipper viewFlipper = this.O0;
        if (viewFlipper != null) {
            viewFlipper.setDisplayedChild(list.isEmpty() ? 2 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T2(boolean z) {
        ViewFlipper viewFlipper = this.O0;
        if (viewFlipper == null || !z) {
            return;
        }
        viewFlipper.setDisplayedChild(1);
    }

    public static void V2(jg2 jg2Var) {
        if (jg2Var == null) {
            return;
        }
        jg2Var.d(ml1.j() ? R.id.content_dialog : R.id.content, R.id.nav_server_list, new Bundle());
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        co2 co2Var = (co2) new f0(this).b(co2.class);
        this.N0 = co2Var;
        co2Var.m().j(this, new zx1() { // from class: jo2
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ServersListFragment.this.S2((List) obj);
            }
        });
        this.N0.r().j(this, new zx1() { // from class: ko2
            @Override // defpackage.zx1
            public final void d(Object obj) {
                ServersListFragment.this.T2(((Boolean) obj).booleanValue());
            }
        });
        this.N0.t();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_servers, viewGroup, false);
    }

    public void U2(ao2 ao2Var) {
        net.metaquotes.metatrader4.terminal.a r0;
        Bundle L = L();
        if (L == null || ao2Var == null || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null) {
            return;
        }
        if (ao2Var instanceof rh) {
            O2((rh) ao2Var);
        }
        ServerRecord serversGet = r0.serversGet(ao2Var.c());
        if (serversGet == null) {
            return;
        }
        g1 w = g1.w();
        if (!P2() || w.C(serversGet)) {
            qp1 o2 = NavHostFragment.o2(this);
            L.putParcelable("label", serversGet);
            L.putParcelable("label", serversGet);
            if (P2()) {
                o2.K(R.id.nav_account_params, L);
            } else {
                o2.K(R.id.nav_login, L);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void e1() {
        super.e1();
        Publisher.unsubscribe(32759, this.K0);
    }

    @Override // androidx.fragment.app.Fragment
    public void j1() {
        super.j1();
        Publisher.subscribe(32759, this.K0);
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        D2();
        boolean P2 = P2();
        this.J0 = P2;
        if (P2) {
            A2(R.string.open_demo_account_title);
        } else {
            A2(R.string.login_with_existing_account_short_title);
        }
        z2(o0(R.string.choose_server));
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        vm1.w().p();
    }

    @Override // defpackage.oc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.O0 = (ViewFlipper) view.findViewById(R.id.view_flipper);
        this.J0 = P2();
        this.M0.c0(new c());
        this.M0.b0(new d());
        this.N0.v(P2());
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.servers);
        if (recyclerView != null) {
            recyclerView.setAdapter(this.M0);
            recyclerView.setItemAnimator(null);
        }
        EditText editText = (EditText) view.findViewById(R.id.filter);
        if (editText != null) {
            editText.addTextChangedListener(this.L0);
        }
        View findViewById = view.findViewById(R.id.ask_brocker_button);
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: lo2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ServersListFragment.this.Q2(view2);
                }
            });
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable == null) {
                return;
            }
            ServersListFragment.this.N0.w(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
