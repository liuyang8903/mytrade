package net.metaquotes.metatrader4.ui.eula;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.ViewFlipper;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.f0;
import androidx.lifecycle.i;
import androidx.lifecycle.v;
import defpackage.ab1;
import defpackage.b83;
import defpackage.bf2;
import defpackage.bw0;
import defpackage.ci;
import defpackage.cz1;
import defpackage.ei3;
import defpackage.f4;
import defpackage.jg2;
import defpackage.k61;
import defpackage.kd2;
import defpackage.l61;
import defpackage.la0;
import defpackage.lt2;
import defpackage.lv0;
import defpackage.nr0;
import defpackage.nu2;
import defpackage.nw2;
import defpackage.ob1;
import defpackage.or0;
import defpackage.pb1;
import defpackage.r91;
import defpackage.ra1;
import defpackage.s80;
import defpackage.tc3;
import defpackage.up2;
import defpackage.uu0;
import defpackage.va1;
import defpackage.vh3;
import defpackage.vu2;
import defpackage.w90;
import defpackage.x60;
import defpackage.x91;
import defpackage.xb3;
import defpackage.yb3;
import defpackage.yt1;
import defpackage.yv1;
import java.util.Arrays;
import net.metaquotes.metatrader4.R;
import net.metaquotes.metatrader4.types.ServerRecord;
import net.metaquotes.metatrader4.ui.accounts.ServersListFragment;
import net.metaquotes.metatrader4.ui.eula.OpenAccountFragment;
import net.metaquotes.metatrader4.ui.eula.d;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class OpenAccountFragment extends net.metaquotes.metatrader4.ui.eula.c {
    private ViewFlipper K0;
    private TextView L0;
    private TextView M0;
    private TextView N0;
    private View O0;
    public jg2 P0;
    private final ra1 Q0;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class a extends Dialog {
        a(Context context) {
            super(context);
        }

        @Override // android.app.Dialog
        public void onBackPressed() {
            OpenAccountFragment.this.N2().k();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static final class b extends nw2 implements bw0 {
        int n;

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        static final class a extends nw2 implements bw0 {
            int n;
            private /* synthetic */ Object o;
            final /* synthetic */ OpenAccountFragment p;

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$a, reason: collision with other inner class name */
            static final class C0144a extends nw2 implements bw0 {
                int n;
                final /* synthetic */ OpenAccountFragment o;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$a$a, reason: collision with other inner class name */
                static final class C0145a implements or0 {
                    final /* synthetic */ OpenAccountFragment m;

                    C0145a(OpenAccountFragment openAccountFragment) {
                        this.m = openAccountFragment;
                    }

                    @Override // defpackage.or0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(ServerRecord serverRecord, s80 s80Var) {
                        this.m.V2(serverRecord);
                        return b83.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0144a(OpenAccountFragment openAccountFragment, s80 s80Var) {
                    super(2, s80Var);
                    this.o = openAccountFragment;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new C0144a(this.o, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        lt2 m = this.o.N2().m();
                        C0145a c0145a = new C0145a(this.o);
                        this.n = 1;
                        if (m.b(c0145a, this) == e) {
                            return e;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bf2.b(obj);
                    }
                    throw new r91();
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((C0144a) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$b, reason: collision with other inner class name */
            static final class C0146b extends nw2 implements bw0 {
                int n;
                final /* synthetic */ OpenAccountFragment o;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$b$a, reason: collision with other inner class name */
                static final class C0147a implements or0 {
                    final /* synthetic */ OpenAccountFragment m;

                    C0147a(OpenAccountFragment openAccountFragment) {
                        this.m = openAccountFragment;
                    }

                    @Override // defpackage.or0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(d.a aVar, s80 s80Var) {
                        this.m.O2(aVar);
                        return b83.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0146b(OpenAccountFragment openAccountFragment, s80 s80Var) {
                    super(2, s80Var);
                    this.o = openAccountFragment;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new C0146b(this.o, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        up2 l = this.o.N2().l();
                        C0147a c0147a = new C0147a(this.o);
                        this.n = 1;
                        if (l.b(c0147a, this) == e) {
                            return e;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bf2.b(obj);
                    }
                    throw new r91();
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((C0146b) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
            static final class c extends nw2 implements bw0 {
                int n;
                final /* synthetic */ OpenAccountFragment o;

                /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
                /* renamed from: net.metaquotes.metatrader4.ui.eula.OpenAccountFragment$b$a$c$a, reason: collision with other inner class name */
                static final class C0148a implements or0 {
                    final /* synthetic */ OpenAccountFragment m;

                    C0148a(OpenAccountFragment openAccountFragment) {
                        this.m = openAccountFragment;
                    }

                    @Override // defpackage.or0
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Object a(vh3 vh3Var, s80 s80Var) {
                        this.m.N2().p();
                        return b83.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                c(OpenAccountFragment openAccountFragment, s80 s80Var) {
                    super(2, s80Var);
                    this.o = openAccountFragment;
                }

                @Override // defpackage.hc
                public final s80 create(Object obj, s80 s80Var) {
                    return new c(this.o, s80Var);
                }

                @Override // defpackage.hc
                public final Object invokeSuspend(Object obj) {
                    Object e = l61.e();
                    int i = this.n;
                    if (i == 0) {
                        bf2.b(obj);
                        nr0 L2 = this.o.L2();
                        C0148a c0148a = new C0148a(this.o);
                        this.n = 1;
                        if (L2.b(c0148a, this) == e) {
                            return e;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bf2.b(obj);
                    }
                    return b83.a;
                }

                @Override // defpackage.bw0
                /* renamed from: o, reason: merged with bridge method [inline-methods] */
                public final Object invoke(w90 w90Var, s80 s80Var) {
                    return ((c) create(w90Var, s80Var)).invokeSuspend(b83.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(OpenAccountFragment openAccountFragment, s80 s80Var) {
                super(2, s80Var);
                this.p = openAccountFragment;
            }

            @Override // defpackage.hc
            public final s80 create(Object obj, s80 s80Var) {
                a aVar = new a(this.p, s80Var);
                aVar.o = obj;
                return aVar;
            }

            @Override // defpackage.hc
            public final Object invokeSuspend(Object obj) {
                w90 w90Var = (w90) this.o;
                l61.e();
                if (this.n != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
                ci.b(w90Var, null, null, new C0144a(this.p, null), 3, null);
                ci.b(w90Var, null, null, new C0146b(this.p, null), 3, null);
                ci.b(w90Var, null, null, new c(this.p, null), 3, null);
                return b83.a;
            }

            @Override // defpackage.bw0
            /* renamed from: o, reason: merged with bridge method [inline-methods] */
            public final Object invoke(w90 w90Var, s80 s80Var) {
                return ((a) create(w90Var, s80Var)).invokeSuspend(b83.a);
            }
        }

        b(s80 s80Var) {
            super(2, s80Var);
        }

        @Override // defpackage.hc
        public final s80 create(Object obj, s80 s80Var) {
            return OpenAccountFragment.this.new b(s80Var);
        }

        @Override // defpackage.hc
        public final Object invokeSuspend(Object obj) {
            Object e = l61.e();
            int i = this.n;
            if (i == 0) {
                bf2.b(obj);
                ob1 t0 = OpenAccountFragment.this.t0();
                k61.d(t0, "getViewLifecycleOwner(...)");
                i.b bVar = i.b.p;
                a aVar = new a(OpenAccountFragment.this, null);
                this.n = 1;
                if (v.a(t0, bVar, aVar, this) == e) {
                    return e;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                bf2.b(obj);
            }
            return b83.a;
        }

        @Override // defpackage.bw0
        /* renamed from: o, reason: merged with bridge method [inline-methods] */
        public final Object invoke(w90 w90Var, s80 s80Var) {
            return ((b) create(w90Var, s80Var)).invokeSuspend(b83.a);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class c extends x91 implements lv0 {
        final /* synthetic */ Fragment m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Fragment fragment) {
            super(0);
            this.m = fragment;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Fragment invoke() {
            return this.m;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class d extends x91 implements lv0 {
        final /* synthetic */ lv0 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(lv0 lv0Var) {
            super(0);
            this.m = lv0Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final yb3 invoke() {
            return (yb3) this.m.invoke();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class e extends x91 implements lv0 {
        final /* synthetic */ ra1 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ra1 ra1Var) {
            super(0);
            this.m = ra1Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final xb3 invoke() {
            yb3 c;
            c = uu0.c(this.m);
            return c.r();
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class f extends x91 implements lv0 {
        final /* synthetic */ lv0 m;
        final /* synthetic */ ra1 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(lv0 lv0Var, ra1 ra1Var) {
            super(0);
            this.m = lv0Var;
            this.n = ra1Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final la0 invoke() {
            yb3 c;
            la0 la0Var;
            lv0 lv0Var = this.m;
            if (lv0Var != null && (la0Var = (la0) lv0Var.invoke()) != null) {
                return la0Var;
            }
            c = uu0.c(this.n);
            androidx.lifecycle.g gVar = c instanceof androidx.lifecycle.g ? (androidx.lifecycle.g) c : null;
            return gVar != null ? gVar.j() : la0.b.c;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static final class g extends x91 implements lv0 {
        final /* synthetic */ Fragment m;
        final /* synthetic */ ra1 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Fragment fragment, ra1 ra1Var) {
            super(0);
            this.m = fragment;
            this.n = ra1Var;
        }

        @Override // defpackage.lv0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final f0.c invoke() {
            yb3 c;
            f0.c i;
            c = uu0.c(this.n);
            androidx.lifecycle.g gVar = c instanceof androidx.lifecycle.g ? (androidx.lifecycle.g) c : null;
            if (gVar != null && (i = gVar.i()) != null) {
                return i;
            }
            f0.c i2 = this.m.i();
            k61.d(i2, "defaultViewModelProviderFactory");
            return i2;
        }
    }

    public OpenAccountFragment() {
        ra1 b2 = va1.b(ab1.o, new d(new c(this)));
        this.Q0 = uu0.b(this, kd2.b(net.metaquotes.metatrader4.ui.eula.d.class), new e(b2), new f(null, b2), new g(this, b2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final nr0 L2() {
        ei3.a aVar = ei3.a;
        Context R1 = R1();
        k61.d(R1, "requireContext(...)");
        ei3 a2 = aVar.a(R1);
        cz1 cz1Var = (cz1) ((cz1.a) new cz1.a(CheckCampaignWorker.class).i(new x60.a().b(yt1.n).a())).a();
        a2.c(cz1Var);
        return a2.f(cz1Var.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void O2(d.a aVar) {
        if (aVar instanceof d.a.C0149a) {
            S2();
        } else {
            if (!(aVar instanceof d.a.b)) {
                throw new yv1();
            }
            U2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void P2(OpenAccountFragment openAccountFragment, View view) {
        openAccountFragment.N2().k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q2(OpenAccountFragment openAccountFragment, View view) {
        openAccountFragment.T2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void R2(OpenAccountFragment openAccountFragment, View view) {
        openAccountFragment.N2().q();
    }

    private final void S2() {
        n2();
        f4.N2(Q1());
    }

    private final void T2() {
        String o = N2().o();
        if (o == null) {
            return;
        }
        tc3.a(Q1(), o);
    }

    private final void U2() {
        t();
        n2();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void V2(ServerRecord serverRecord) {
        View view = this.O0;
        if (view != null) {
            view.setEnabled(serverRecord != null);
        }
        if (serverRecord == null) {
            return;
        }
        TextView textView = this.L0;
        if (textView != null) {
            textView.setText(serverRecord.n);
        }
        TextView textView2 = this.M0;
        if (textView2 != null) {
            textView2.setText(serverRecord.s);
        }
        TextView textView3 = this.M0;
        if (textView3 != null) {
            String str = serverRecord.s;
            textView3.setVisibility((str == null || vu2.W(str)) ? 8 : 0);
        }
        ViewFlipper viewFlipper = this.K0;
        if (viewFlipper != null) {
            viewFlipper.setDisplayedChild(1);
        }
        TextView textView4 = this.N0;
        if (textView4 != null) {
            nu2 nu2Var = nu2.a;
            String o0 = o0(R.string.eula_descr_main);
            k61.d(o0, "getString(...)");
            String format = String.format(o0, Arrays.copyOf(new Object[]{serverRecord.n}, 1));
            k61.d(format, "format(...)");
            textView4.setText(vu2.D(format, "..", ".", false, 4, null));
        }
    }

    private final void t() {
        ServersListFragment.V2(M2());
    }

    public final jg2 M2() {
        jg2 jg2Var = this.P0;
        if (jg2Var != null) {
            return jg2Var;
        }
        k61.r("router");
        return null;
    }

    public final net.metaquotes.metatrader4.ui.eula.d N2() {
        return (net.metaquotes.metatrader4.ui.eula.d) this.Q0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View S0(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        k61.e(layoutInflater, "inflater");
        View inflate = layoutInflater.inflate(R.layout.fragment_open_account, viewGroup, false);
        k61.d(inflate, "inflate(...)");
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void n1(View view, Bundle bundle) {
        k61.e(view, "view");
        super.n1(view, bundle);
        this.K0 = (ViewFlipper) view.findViewById(R.id.view_flipper);
        this.L0 = (TextView) view.findViewById(R.id.company_name);
        this.M0 = (TextView) view.findViewById(R.id.company_site);
        TextView textView = (TextView) view.findViewById(R.id.tv_descr_main);
        this.N0 = textView;
        if (textView != null) {
            nu2 nu2Var = nu2.a;
            String o0 = o0(R.string.eula_descr_main);
            k61.d(o0, "getString(...)");
            String format = String.format(o0, Arrays.copyOf(new Object[]{"?"}, 1));
            k61.d(format, "format(...)");
            textView.setText(format);
        }
        view.findViewById(R.id.button_cancel).setOnClickListener(new View.OnClickListener() { // from class: dz1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                OpenAccountFragment.P2(OpenAccountFragment.this, view2);
            }
        });
        TextView textView2 = this.M0;
        if (textView2 != null) {
            textView2.setOnClickListener(new View.OnClickListener() { // from class: ez1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OpenAccountFragment.Q2(OpenAccountFragment.this, view2);
                }
            });
        }
        View findViewById = view.findViewById(R.id.submit_button);
        this.O0 = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: fz1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    OpenAccountFragment.R2(OpenAccountFragment.this, view2);
                }
            });
        }
        ob1 t0 = t0();
        k61.d(t0, "getViewLifecycleOwner(...)");
        ci.b(pb1.a(t0), null, null, new b(null), 3, null);
    }

    @Override // androidx.fragment.app.f
    public Dialog s2(Bundle bundle) {
        a aVar = new a(R1());
        aVar.requestWindowFeature(1);
        aVar.setCanceledOnTouchOutside(false);
        aVar.setCancelable(false);
        return aVar;
    }
}
