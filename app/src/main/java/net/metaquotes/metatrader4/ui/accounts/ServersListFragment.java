package net.metaquotes.metatrader4.ui.accounts;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.DialogInterface;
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
import defpackage.ad2;
import defpackage.e62;
import defpackage.hh;
import defpackage.ij1;
import defpackage.n1;
import defpackage.of1;
import defpackage.oq1;
import defpackage.pq1;
import defpackage.sy1;
import defpackage.ug1;
import defpackage.yc2;
import defpackage.yg;
import defpackage.yp1;
import java.util.List;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.terminal.Publisher;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.accounts.ServersListFragment;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class ServersListFragment extends r {
    private boolean J0 = false;
    private final sy1 K0 = new a();
    private final TextWatcher L0 = new b();
    private final s M0 = new s();
    private ad2 N0;
    private ViewFlipper O0;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class a implements sy1 {
        a() {
        }

        @Override // defpackage.sy1
        public void a(int i, int i2, Object obj) {
            if (ServersListFragment.this.M0 != null) {
                ServersListFragment.this.M0.n();
            }
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class c implements pq1 {
        c() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(yc2 yc2Var) {
            ServersListFragment.this.T2(yc2Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class d implements pq1 {
        d() {
        }

        @Override // defpackage.pq1
        public /* synthetic */ void a(Object obj) {
            oq1.b(this, obj);
        }

        @Override // defpackage.pq1
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public void b(yc2 yc2Var) {
            ServersListFragment.this.Q2(yc2Var);
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class e extends androidx.fragment.app.f {
        @Override // androidx.fragment.app.f
        public Dialog s2(Bundle bundle) {
            AlertDialog.Builder builder = new AlertDialog.Builder(H());
            builder.setTitle(R.string.cant_find_brocker);
            builder.setMessage(R.string.ask_brocker_for_support);
            builder.setPositiveButton("Ok", (DialogInterface.OnClickListener) null);
            builder.setCancelable(true);
            return builder.create();
        }
    }

    private void N2(hh hhVar) {
        net.metaquotes.metatrader4.terminal.a r0 = net.metaquotes.metatrader4.terminal.a.r0();
        if (r0 == null) {
            return;
        }
        if (r0.serversGet(hhVar.c()) == null) {
            r0.v(hhVar.a(), hhVar.d(), hhVar.b(), hhVar.e());
        } else {
            r0.C(hhVar.a(), hhVar.d(), hhVar.b(), hhVar.e());
        }
    }

    private boolean O2() {
        Bundle L = L();
        if (L == null) {
            return false;
        }
        return L.getBoolean("is_demo", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P2(View view) {
        new e().B2(M(), "broker_dialog");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q2(yc2 yc2Var) {
        NavHostFragment.o2(this).K(R.id.nav_broker_info, new yg(!TextUtils.isEmpty(yc2Var.c()) ? yc2Var.c() : yc2Var.a()).b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R2(List list) {
        this.M0.S(list);
        ViewFlipper viewFlipper = this.O0;
        if (viewFlipper != null) {
            viewFlipper.setDisplayedChild(list.isEmpty() ? 2 : 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S2(boolean z) {
        ViewFlipper viewFlipper = this.O0;
        if (viewFlipper == null || !z) {
            return;
        }
        viewFlipper.setDisplayedChild(1);
    }

    public static void U2(e62 e62Var) {
        if (e62Var == null) {
            return;
        }
        e62Var.d(of1.j() ? R.id.content_dialog : R.id.content, R.id.nav_server_list, new Bundle());
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void O0(Bundle bundle) {
        super.O0(bundle);
        ad2 ad2Var = (ad2) new f0(this).b(ad2.class);
        this.N0 = ad2Var;
        ad2Var.t().j(this, new yp1() { // from class: hd2
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ServersListFragment.this.R2((List) obj);
            }
        });
        this.N0.y().j(this, new yp1() { // from class: id2
            @Override // defpackage.yp1
            public final void d(Object obj) {
                ServersListFragment.this.S2(((Boolean) obj).booleanValue());
            }
        });
        this.N0.A();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_servers, viewGroup, false);
    }

    public void T2(yc2 yc2Var) {
        net.metaquotes.metatrader4.terminal.a r0;
        Bundle L = L();
        if (L == null || yc2Var == null || (r0 = net.metaquotes.metatrader4.terminal.a.r0()) == null) {
            return;
        }
        if (yc2Var instanceof hh) {
            N2((hh) yc2Var);
        }
        ServerRecord serversGet = r0.serversGet(yc2Var.c());
        if (serversGet == null) {
            return;
        }
        n1 w = n1.w();
        if (!O2() || w.C(serversGet)) {
            ij1 o2 = NavHostFragment.o2(this);
            L.putParcelable("label", serversGet);
            L.putParcelable("label", serversGet);
            if (O2()) {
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

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void l1() {
        super.l1();
        C2();
        boolean O2 = O2();
        this.J0 = O2;
        if (O2) {
            z2(R.string.open_demo_account_title);
        } else {
            z2(R.string.login_with_existing_account_short_title);
        }
        y2(o0(R.string.choose_server));
    }

    @Override // androidx.fragment.app.Fragment
    public void m1() {
        super.m1();
        ug1.w().p();
    }

    @Override // defpackage.jc, androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        super.n1(view, bundle);
        this.O0 = (ViewFlipper) view.findViewById(R.id.view_flipper);
        this.J0 = O2();
        this.M0.c0(new c());
        this.M0.b0(new d());
        this.N0.C(O2());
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
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: jd2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ServersListFragment.this.P2(view2);
                }
            });
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    class b implements TextWatcher {
        b() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            if (editable == null) {
                return;
            }
            ServersListFragment.this.N0.D(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }
}
